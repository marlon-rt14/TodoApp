package com.example.tasklistwithroom.di

import android.content.Context
import androidx.room.Room
import com.example.tasklistwithroom.data.database.TaskListDatabase
import com.example.tasklistwithroom.data.database.dao.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {

    private const val DATABASE_NAME = "tasklist_database"

    @Singleton
    @Provides
    fun provideRoom(@ApplicationContext context: Context) = Room.databaseBuilder(
        context,
        TaskListDatabase::class.java,
        DATABASE_NAME
    ).build()

    @Provides
    fun provideTaskDao(db: TaskListDatabase) = db.getTaskDao()

}