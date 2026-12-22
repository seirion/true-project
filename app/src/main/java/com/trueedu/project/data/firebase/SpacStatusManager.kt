package com.trueedu.project.data.firebase

import com.google.firebase.database.GenericTypeIndicator
import com.trueedu.project.data.GoogleAccount
import com.trueedu.project.data.log.logD
import com.trueedu.project.model.dto.firebase.SpacSchedule
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * FirebaseRealtimeDatabase 에서 spac/schedule 데이터 처리
 */
@Singleton
class SpacStatusManager @Inject constructor(
    googleAccount: GoogleAccount,
): FirebaseDatabaseBase(googleAccount) {
    companion object {
        private const val SNAPSHOT_KEY = "spac"
    }

    private var spacScheduleList: Map<String, SpacSchedule> = emptyMap()

    suspend fun loadSpacSchedule(force: Boolean = false): Map<String, SpacSchedule> {
        logD("loadSpacSchedule()")
        if (spacScheduleList.isNotEmpty() && !force) {
            return spacScheduleList
        }

        val currentUser = firebaseCurrentUser()
        if (currentUser == null) {
            logD("load() failed: currentUser null")
            return spacScheduleList
        }
        val ref = database.getReference(SNAPSHOT_KEY) // spac 데이터
        val snapshot = ref.child("schedule")
        val m = snapshot.get().await()
            .getValue(object : GenericTypeIndicator<Map<String, SpacSchedule>>() {})
        if (m != null) spacScheduleList = m
        return spacScheduleList
    }

    suspend fun writeSpacSchedule(
        list: List<Pair<String, SpacSchedule>>,
        onSuccess: () -> Unit,
        onFail: () -> Unit,
    ) {
        val currentUser = firebaseCurrentUser()
        if (currentUser == null) {
            logD("write() failed: currentUser null")
            onFail()
            return
        }
        val ref = database.getReference(SNAPSHOT_KEY)
        val snapshot = ref.child("schedule")
        val m = list.associate { (date, schedule) -> date to schedule }

        snapshot.setValue(m)
            .addOnSuccessListener {
                spacScheduleList = m
                onSuccess()
            }
            .addOnFailureListener {
                onFail()
            }
    }
}
