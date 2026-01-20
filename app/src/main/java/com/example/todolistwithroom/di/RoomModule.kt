package com.example.todolistwithroom.di

import android.content.Context
import androidx.room.Room
import com.example.todolistwithroom.data.database.TodoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {

    private const val TODO_DATABASE_NAME = "todo_database"

    @Singleton
    @Provides
    fun provideRoom(@ApplicationContext context: Context): TodoDatabase =
        Room.databaseBuilder(
            context,
            TodoDatabase::class.java,
            TODO_DATABASE_NAME
        ).build()

    @Provides
    fun provideTaskDao(db: TodoDatabase) = db.getTaskDao()
}