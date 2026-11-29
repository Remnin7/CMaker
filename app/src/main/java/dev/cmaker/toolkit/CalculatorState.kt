package dev.cmaker.toolkit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.cmaker.core.EnglishOrdinal
import dev.cmaker.core.OrdinalResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CalculatorState : ViewModel() {
    var draft by mutableStateOf("")
        private set
    var result by mutableStateOf<OrdinalResult?>(EnglishOrdinal.calculate(""))
        private set
    private var pending: Job? = null

    fun edit(text: String) {
        pending?.cancel()
        draft = text
        if (text.length <= 4096) {
            result = EnglishOrdinal.calculate(text)
            return
        }
        result = null
        pending = viewModelScope.launch {
            result = withContext(Dispatchers.Default) {
                EnglishOrdinal.calculate(text) { ensureActive() }
            }
        }
    }
}
