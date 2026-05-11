package gbcorp.c362.gemnest.official.data.repository

import gbcorp.c362.gemnest.official.data.datastore.GMNSTOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class GMNSTOnboardingRepo(
    private val gmnstOnboardingStoreManager: GMNSTOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return gmnstOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            gmnstOnboardingStoreManager.setOnboardedState(state)
        }
    }
}