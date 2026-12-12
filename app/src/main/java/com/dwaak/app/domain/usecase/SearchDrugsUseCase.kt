package com.dwaak.app.domain.usecase

import com.dwaak.app.data.repository.DrugRepository
import com.dwaak.app.domain.model.Drug
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchDrugsUseCase @Inject constructor(
    private val drugRepository: DrugRepository
) {
    operator fun invoke(query: String): Flow<List<Drug>> {
        return drugRepository.searchDrugs(query)
    }
}
