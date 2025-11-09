package mx.edu.utez.calculadoramvvm.data.model

data class SettingsCustom (
    val isDarkMode: Boolean = false,
    val volume: Float = 0.5f,
    val brightness: Float = 0.5f,
    val difficulty: String = "Normal"
)