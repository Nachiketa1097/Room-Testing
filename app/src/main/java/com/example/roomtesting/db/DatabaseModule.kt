package com.example.roomtesting.db

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Create new table with required schema
                db.execSQL(
                    """
            CREATE TABLE notes_table (
                id INTEGER PRIMARY KEY NOT NULL,
                title TEXT NOT NULL,
                note TEXT NOT NULL,
                date TEXT NOT NULL,
                bgColor TEXT NOT NULL
            )
        """
                )

                // If you want to copy some data (example: map old 'name' to 'title', 'email' to 'note')
                db.execSQL(
                    """
            INSERT INTO notes_table (id, title, note, date, bgColor)
            SELECT id, name, email, '', ''
            FROM users
        """
                )

                // Drop old users table
                db.execSQL("DROP TABLE users")
            }
        }

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        ).addMigrations(MIGRATION_1_2)
            .build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): NoteDao {
        return database.noteDao()
    }
}