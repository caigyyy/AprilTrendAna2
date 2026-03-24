package com.example.apriltrendana.data.repository

import com.example.apriltrendana.data.local.HistoryDao
import com.example.apriltrendana.data.local.mockSeedHistory
import com.example.apriltrendana.data.local.toDomain
import com.example.apriltrendana.data.local.toEntity
import com.example.apriltrendana.data.mock.CampaignTitleResolver
import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.domain.model.HistoryItem
import com.example.apriltrendana.domain.repository.HistoryRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HistoryRepositoryImpl(
    private val dao: HistoryDao,
    appScope: CoroutineScope,
) : HistoryRepository {

    init {
        appScope.launch(Dispatchers.IO) {
            if (dao.count() == 0) {
                dao.insertAll(mockSeedHistory().map { it.toEntity() })
            }
        }
    }

    override fun observeHistory(): Flow<List<HistoryItem>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun appendFromAnalysis(result: AnalysisResult, sourceUrl: String) {
        val platform = CampaignTitleResolver.platformKey(sourceUrl)
        dao.insert(result.toEntity(sourceUrl, platform))
    }
}
