package com.example.zd7_v8.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@Database(
    entities = [
        FurnitureType::class,
        FurnitureItem::class,
        PartType::class,
        Part::class,
        Supplier::class,
        SupplierPart::class,
        FurniturePart::class,
        Client::class,
        OrderEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dao(): AppDao

    companion object {

        private const val DB_NAME = "mebel_plus.db"

        @Volatile
        private var instance: AppDatabase? = null

        val IO: ExecutorService = Executors.newSingleThreadExecutor()

        fun get(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DB_NAME
                )
                    .fallbackToDestructiveMigration(false)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
