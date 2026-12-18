package com.voicepoco.app

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

object Ui {
    // Palette: deep petrol field + warm bone + celadon signal. Restrained, no gradient/glow spam.
    const val INK = 0xFF0B1211.toInt()
    const val SURFACE = 0xFF121A18.toInt()
    const val RAISED = 0xFF182321.toInt()
    const val BONE = 0xFFF2EEE6.toInt()
    const val MUTED = 0xFF93A39D.toInt()
    const val LINE = 0xFF24312E.toInt()
    const val BORDER = 0xFF4E6660.toInt()
    const val ACCENT = 0xFF8FD6C2.toInt()
    const val DANGER = 0xFFE06A5F.toInt()
    const val WARN = 0xFFE7C66A.toInt()

    fun dp(c: Context, v: Int): Int = (v * c.resources.displayMetrics.density).toInt()

    fun withAlpha(color: Int, alpha: Int): Int =
        (color and 0x00FFFFFF) or ((alpha and 0xFF) shl 24)

    fun rounded(color: Int, radius: Int, stroke: Int = 0, strokeColor: Int = 0): GradientDrawable =
        GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setColor(color)
            cornerRadius = radius.toFloat()
            if (stroke > 0) setStroke(stroke, strokeColor)
        }

    fun text(c: Context, value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(c).apply {
            text = value
            textSize = size
            setTextColor(color)
            typeface = if (bold) Typeface.create("sans-serif-medium", Typeface.NORMAL) else Typeface.create("sans-serif", Typeface.NORMAL)
            includeFontPadding = false
            letterSpacing = if (bold && size <= 13f) 0.04f else 0f
        }

    fun label(c: Context, value: String, color: Int = MUTED): TextView =
        text(c, value.uppercase(), 11f, color, true).apply { letterSpacing = 0.12f }

    fun pressable(v: View, color: Int = withAlpha(BONE, 0x1F)): View {
        val bg = v.background
        v.background = RippleDrawable(ColorStateList.valueOf(color), bg, if (bg == null) rounded(Color.TRANSPARENT, 0) else null)
        v.isClickable = true
        v.isFocusable = true
        return v
    }

    fun pill(c: Context, label: String, active: Boolean, onClick: () -> Unit): TextView {
        return text(c, label, 13f, if (active) INK else BONE, true).apply {
            setPadding(dp(c, 14), dp(c, 10), dp(c, 14), dp(c, 10))
            background = rounded(
                if (active) ACCENT else RAISED,
                dp(c, 18),
                if (active) 0 else dp(c, 1),
                if (active) Color.TRANSPARENT else LINE
            )
            isClickable = true
            isFocusable = true
            foreground = RippleDrawable(ColorStateList.valueOf(withAlpha(BONE, 0x1A)), null, rounded(Color.WHITE, dp(c, 18)))
            setOnClickListener { onClick() }
        }
    }

    fun row(c: Context, title: String, sub: String, action: String, active: Boolean, dot: Boolean = false, onClick: () -> Unit): LinearLayout {
        val row = LinearLayout(c).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(c, 2), dp(c, 14), dp(c, 2), dp(c, 14))
            isClickable = true
            isFocusable = true
        }
        val left = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL }
        left.addView(text(c, title, 15f, BONE, true))
        left.addView(text(c, sub, 12f, MUTED).apply {
            setPadding(0, dp(c, 4), dp(c, 12), 0)
            setLineSpacing(dp(c, 2).toFloat(), 1f)
        })
        row.addView(left, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        if (dot && active) {
            row.addView(View(c).apply {
                background = rounded(ACCENT, dp(c, 4))
                contentDescription = "$title, on"
            }, LinearLayout.LayoutParams(dp(c, 8), dp(c, 8)).apply { marginEnd = dp(c, 6) })
        } else {
            val tag = text(c, action, 12f, if (active) MUTED else BONE, true).apply {
                setPadding(dp(c, 12), dp(c, 8), dp(c, 12), dp(c, 8))
                background = rounded(if (active) Color.TRANSPARENT else RAISED, dp(c, 14), dp(c, 1), if (active) Color.TRANSPARENT else LINE)
            }
            row.addView(tag)
        }
        row.foreground = RippleDrawable(ColorStateList.valueOf(withAlpha(BONE, 0x18)), null, null)
        row.setOnClickListener { onClick() }
        return row
    }

    fun divider(c: Context): View = View(c).apply {
        setBackgroundColor(LINE)
        layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(c, 1))
    }
}
