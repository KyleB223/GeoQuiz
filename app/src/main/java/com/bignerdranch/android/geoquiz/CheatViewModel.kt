package com.bignerdranch.android.geoquiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

const val EXTRA_ANSWER_SHOWN_KEY = "EXTRA_ANSWER_SHOWN_KEY"

class CheatViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    var isAnswerShown: Boolean
        get() = savedStateHandle.get(EXTRA_ANSWER_SHOWN_KEY) ?: false
        set(value) = savedStateHandle.set(EXTRA_ANSWER_SHOWN_KEY, value)
}