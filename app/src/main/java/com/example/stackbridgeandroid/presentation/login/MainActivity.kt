package com.example.stackbridgeandroid.presentation.login

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputFilter
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import com.example.stackbridgeandroid.R
import com.example.stackbridgeandroid.presentation.home.HomeActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private val viewModel: LoginViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<Button>(R.id.loginButton)

        emailInput.filters = arrayOf(InputFilter { source, start, end, _, _, _ ->
            val accepted = buildString {
                for (index in start until end) {
                    val character = source[index]
                    if (!character.isCyrillic()) append(character)
                }
            }
            if (accepted.length == end - start) null else accepted
        })

        emailInput.doAfterTextChanged { viewModel.changeEmail(it.toString()) }
        passwordInput.doAfterTextChanged { viewModel.changePassword(it.toString()) }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { loginButton.isEnabled = it.loginEnabled }
            }
        }

        loginButton.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        passwordInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE && loginButton.isEnabled) {
                loginButton.performClick()
                true
            } else false
        }

        findViewById<View>(R.id.vkButton).setOnClickListener { openUrl("https://vk.com/") }
        findViewById<View>(R.id.okButton).setOnClickListener { openUrl("https://ok.ru/") }
    }

    private fun openUrl(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    private fun Char.isCyrillic(): Boolean =
        Character.UnicodeBlock.of(this) in setOf(
            Character.UnicodeBlock.CYRILLIC,
            Character.UnicodeBlock.CYRILLIC_SUPPLEMENTARY,
            Character.UnicodeBlock.CYRILLIC_EXTENDED_A,
            Character.UnicodeBlock.CYRILLIC_EXTENDED_B
        )
}
