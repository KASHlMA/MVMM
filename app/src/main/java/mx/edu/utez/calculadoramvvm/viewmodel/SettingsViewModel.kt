package mx.edu.utez.calculadoramvvm.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import mx.edu.utez.calculadoramvvm.data.model.SettingsCustom
import mx.edu.utez.calculadoramvvm.data.repository.SettingsDataStore

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    val context = application.applicationContext
    val dataStore = SettingsDataStore(context)
    private val _uiState = MutableStateFlow(SettingsCustom(false, 0.5f, 0.5f, "Normal"))
    val uiState: StateFlow<SettingsCustom> = _uiState

    init {
        viewModelScope.launch {
            dataStore.getFromDataStore().collectLatest { settings ->
                _uiState.value = settings
            }
        }
    }

    fun setDarkMode(state: Boolean) {
        val newSettings = _uiState.value.copy(isDarkMode = state)
        updateSettings(newSettings)
    }

    fun setVolume(value: Float) {
        val newSettings = _uiState.value.copy(volume = value)
        updateSettings(newSettings)
    }

    fun setBrightness(value: Float) {
        val newSettings = _uiState.value.copy(brightness = value)
        updateSettings(newSettings)
    }

    fun setDifficulty(value: String) {
        val newSettings = _uiState.value.copy(difficulty = value)
        updateSettings(newSettings)
    }

    private fun updateSettings(newSettings: SettingsCustom) {
        _uiState.value = newSettings
        viewModelScope.launch {
            dataStore.saveToDataStore(newSettings)
        }
    }
}