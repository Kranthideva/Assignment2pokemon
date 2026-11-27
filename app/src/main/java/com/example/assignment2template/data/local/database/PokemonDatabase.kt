package com.example.assignment2template.data.local.database

// TODO: Students will add the Room Database abstract class here.
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.assignment2template.data.local.PokemonConverters
import com.example.assignment2template.data.local.dao.PokemonDao
import com.example.assignment2template.data.local.entity.PokemonEntity

@Database(
    
    entities = [PokemonEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(PokemonConverters::class)

abstract class PokemonDatabase : RoomDatabase() {

    abstract fun pokemonDao(): PokemonDao

    companion object {

        @Volatile
        private var INSTANCE: PokemonDatabase? = null

        fun getDatabase(context: Context): PokemonDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PokemonDatabase::class.java,
                    "pokemon_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}