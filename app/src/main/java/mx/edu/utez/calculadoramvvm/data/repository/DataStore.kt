package mx.edu.utez.calculadoramvvm.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import mx.edu.utez.calculadoramvvm.data.model.SettingsCustom

const val USER_DATA_STORE = "user_data"

val Context.preferencesDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsDataStore(val context: Context) {
    companion object {
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        val VOLUME = floatPreferencesKey("volume")
        val BRIGHTNESS = floatPreferencesKey("brightness")
        val DIFFICULTY = stringPreferencesKey("difficulty")
    }

    suspend fun saveToDataStore(settings: SettingsCustom) {
        context.preferencesDataStore.edit {
            it[IS_DARK_MODE] = settings.isDarkMode
            it[VOLUME] = settings.volume
            it[BRIGHTNESS] = settings.brightness
            it[DIFFICULTY] = settings.difficulty
        }
    }

    fun getFromDataStore() =context.preferencesDataStore.data.map {
        SettingsCustom(
            it[IS_DARK_MODE]?:false,
            it[VOLUME]?:0.5f,
            it[BRIGHTNESS]?:0.5f,
            it[DIFFICULTY]?:"Normal"
        )
    }
}