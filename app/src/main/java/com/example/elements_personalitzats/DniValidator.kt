package com.example.elements_personalitzats

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern

class DniValidator (context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs), TextWatcher{
    var successColor: Int
    var errorColor: Int

    lateinit var etdni : EditText
    lateinit var tvdniErrorCode : TextView
    init {
        inflate(context, R.layout.dni_validator, this)
        etdni = findViewById<EditText>(R.id.etdni)
        tvdniErrorCode = findViewById<TextView>(R.id.tvdniErrorCode)
        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DNIValidator)
        tvdniErrorCode.text = attributes.getString(R.styleable.DNIValidator_dnitextError)
        errorColor = attributes.getColor(R.styleable.DNIValidator_dniunderlineErrorColor, ContextCompat.getColor(context, R.color.purple))
        successColor = attributes.getColor(R.styleable.DNIValidator_dniunderlineSuccessColor, ContextCompat.getColor(context, R.color.green))
        attributes.recycle()
        etdni.addTextChangedListener(this)
    }
    override fun afterTextChanged(s: Editable?) {
    }
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val pattern = Pattern.compile("\\b\\d{8}[A-Za-z]\\b")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()
        if (valid) {
            tvdniErrorCode.visibility = View.INVISIBLE
            etdni.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvdniErrorCode.visibility = View.VISIBLE
            etdni.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
}