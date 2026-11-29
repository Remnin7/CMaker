package dev.cmaker.toolkit

import android.content.ClipData
import android.content.ClipboardManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val calculator = ViewModelProvider(this)[CalculatorState::class.java]
        setContent {
            MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                var calculatorOpen by rememberSaveable { mutableStateOf(false) }
                BackHandler(calculatorOpen) { calculatorOpen = false }
                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(Modifier.safeDrawingPadding().imePadding().fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                        if (calculatorOpen) CalculatorScreen(calculator) { calculatorOpen = false }
                        else HomeScreen { calculatorOpen = true }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(open: () -> Unit) {
    LazyColumn(
        modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        item { Heading("Cipher Toolkit") }
        item {
            ElevatedCard(onClick = open, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Letter Value Calculator", style = MaterialTheme.typography.titleLarge)
                    Text("Calculate letter and word values using English Ordinal (A1Z26).")
                }
            }
        }
    }
}

@Composable
private fun Heading(title: String) {
    Text(title, modifier = Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineMedium)
}

@Composable
private fun CalculatorScreen(state: CalculatorState, back: () -> Unit) {
    val context = LocalContext.current
    var showRules by rememberSaveable { mutableStateOf(false) }
    var showLetters by rememberSaveable { mutableStateOf(true) }
    val result = state.result

    fun message(text: String) = Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
    fun copy(label: String, text: String) {
        // Leave room for metadata in Android's shared Binder transaction buffer.
        if (text.length > 250_000) {
            message("This text is too large for the Android clipboard. Copy a shorter passage.")
            return
        }
        try {
            context.getSystemService(ClipboardManager::class.java)
                .setPrimaryClip(ClipData.newPlainText(label, text))
            if (Build.VERSION.SDK_INT < 33) message("Copied")
        } catch (e: RuntimeException) {
            message("Android could not copy this text.")
        }
    }

    LazyColumn(
        modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item { TextButton(onClick = back) { Text("Back to tools") } }
        item { Heading("Letter Value Calculator") }
        item {
            Column {
                Text("English Ordinal (A1Z26)", style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = { showRules = !showRules }) {
                    Text(if (showRules) "Hide calculation rules" else "Show calculation rules")
                }
                if (showRules) Text(
                    "A = 1 through Z = 26. Uppercase and lowercase have equal values. " +
                        "Each run of A–Z letters is a word. Spaces, punctuation, digits, accented letters " +
                        "and other characters split words and add zero. Text is read as typed, without " +
                        "removing accents or translating alphabets. FINCH = 6 + 9 + 14 + 3 + 8 = 40.",
                )
            }
        }
        item {
            OutlinedTextField(
                value = state.draft, onValueChange = state::edit,
                label = { Text("Word, name or passage") }, minLines = 2, maxLines = 5,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        item {
            TextButton(onClick = { state.edit("") }, enabled = state.draft.isNotEmpty()) { Text("Clear input") }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text("Combined value", style = MaterialTheme.typography.titleMedium)
                    if (result == null) Text("Calculating…")
                    else {
                        Text(result.total.toString(), style = MaterialTheme.typography.displayMedium)
                        Text(if (result.letterCount == 1) "1 letter" else "${result.letterCount} letters")
                        TextButton(onClick = { copy("Combined value", result.total.toString()) }) { Text("Copy total") }
                    }
                }
            }
        }
        if (result != null && result.letterCount > 0) {
            item {
                Column {
                    Text("Breakdown", style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
                    PrimaryTabRow(selectedTabIndex = if (showLetters) 0 else 1) {
                        Tab(selected = showLetters, onClick = { showLetters = true }, text = { Text("Letters") })
                        Tab(selected = !showLetters, onClick = { showLetters = false }, text = { Text("Words") })
                    }
                    TextButton(onClick = {
                        // The full text needs at least six characters per letter.
                        if (result.letterCount > 250_000 / 6) message("The full breakdown is too large for the clipboard.")
                        else copy("Letter-value breakdown", result.breakdown())
                    }) { Text("Copy full breakdown") }
                }
            }
            if (showLetters) {
                val perRow = 4
                items(1 + (result.letterCount - 1) / perRow) { row ->
                    val first = row * perRow
                    Text(result.letterLine(first, minOf(perRow, result.letterCount - first)))
                }
            } else {
                items(result.words.size) { index ->
                    val word = result.words[index]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(result.wordText(word), modifier = Modifier.weight(1f))
                        Text(word.value.toString(), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        } else if (result != null && state.draft.isNotEmpty()) {
            item { Text("No A–Z letters in this input.") }
        }
    }
}
