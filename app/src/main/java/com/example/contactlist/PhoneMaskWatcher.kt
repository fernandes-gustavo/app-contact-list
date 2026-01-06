package com.example.contactlist

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText

class PhoneMaskWatcher(private val editText: EditText) : TextWatcher {

    private var isUpdating = false
    private var oldString = ""

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

    override fun afterTextChanged(s: Editable?) {}

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val str = s.toString().replace("[^\\d]".toRegex(), "") // Remove tudo que não é número
        val mask: String
        val defaultMask = "(##) #####-####"
        val landlineMask = "(##) ####-####"

        if (isUpdating) {
            oldString = str
            isUpdating = false
            return
        }

        mask = if (str.length > 10) defaultMask else landlineMask

        var mascara = ""
        var i = 0

        for (m in mask.toCharArray()) {
            if (m != '#' && str.length > oldString.length) {
                mascara += m
                continue
            }
            try {
                mascara += str[i]
            } catch (e: Exception) {
                break
            }
            i++
        }

        isUpdating = true
        editText.setText(mascara)
        editText.setSelection(mascara.length)
    }
}