package io.horizontalsystems.solanakit.database.transaction.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object Migration_8_9 : Migration(8, 9) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("DELETE FROM `Transaction` WHERE NOT pending")
    }

}
