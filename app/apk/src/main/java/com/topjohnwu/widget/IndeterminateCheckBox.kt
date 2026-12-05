package com.topjohnwu.widget

import android.content.Context
import android.os.Parcel
import android.os.Parcelable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatCheckBox
import androidx.core.content.ContextCompat
import su.android.R

class IndeterminateCheckBox @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.checkboxStyle
) : AppCompatCheckBox(context, attrs, defStyleAttr) {

    fun interface OnStateChangedListener {
        fun onStateChanged(view: IndeterminateCheckBox, state: Boolean?)
    }

    private var indeterminate = false
    private var broadcasting = false
    private var listener: OnStateChangedListener? = null

    init {
        buttonTintList = null
        super.setButtonDrawable(ContextCompat.getDrawable(context, R.drawable.bg_checkbox_cupertino))
    }

    override fun toggle() {
        if (indeterminate) state = true else super.toggle()
    }

    override fun setChecked(checked: Boolean) {
        if (broadcasting) return
        broadcasting = true
        if (indeterminate) {
            indeterminate = false
            refreshDrawableState()
        }
        super.setChecked(checked)
        broadcasting = false
        notifyStateListener()
    }

    fun isIndeterminate() = indeterminate

    fun setIndeterminate(value: Boolean) {
        if (indeterminate == value) return
        indeterminate = value
        if (value) {
            broadcasting = true
            super.setChecked(false)
            broadcasting = false
        }
        refreshDrawableState()
        notifyStateListener()
    }

    var state: Boolean?
        get() = if (indeterminate) null else isChecked
        set(value) {
            if (value == null) {
                setIndeterminate(true)
            } else {
                setIndeterminate(false)
                isChecked = value
            }
        }

    fun setOnStateChangedListener(listener: OnStateChangedListener?) {
        this.listener = listener
    }

    override fun getAccessibilityClassName(): CharSequence = IndeterminateCheckBox::class.java.name

    override fun onCreateDrawableState(extraSpace: Int): IntArray {
        val drawableState = super.onCreateDrawableState(extraSpace + 1)
        if (indeterminate) {
            mergeDrawableStates(drawableState, intArrayOf(R.attr.state_indeterminate))
        }
        return drawableState
    }

    override fun onSaveInstanceState(): Parcelable =
        SavedState(super.onSaveInstanceState(), indeterminate)

    override fun onRestoreInstanceState(state: Parcelable?) {
        if (state is SavedState) {
            super.onRestoreInstanceState(state.superState)
            indeterminate = state.indeterminate
            refreshDrawableState()
        } else {
            super.onRestoreInstanceState(state)
        }
    }

    override fun setButtonDrawable(resId: Int) {
        super.setButtonDrawable(resId)
    }

    private fun notifyStateListener() {
        listener?.onStateChanged(this, state)
    }

    private class SavedState : BaseSavedState {
        var indeterminate = false

        constructor(superState: Parcelable?, indeterminate: Boolean) : super(superState) {
            this.indeterminate = indeterminate
        }

        private constructor(source: Parcel) : super(source) {
            indeterminate = source.readInt() != 0
        }

        override fun writeToParcel(out: Parcel, flags: Int) {
            super.writeToParcel(out, flags)
            out.writeInt(if (indeterminate) 1 else 0)
        }

        companion object {
            @JvmField
            val CREATOR = object : Parcelable.Creator<SavedState> {
                override fun createFromParcel(source: Parcel) = SavedState(source)
                override fun newArray(size: Int) = arrayOfNulls<SavedState>(size)
            }
        }
    }
}
