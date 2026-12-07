package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: TimePickerTextInputKeyController.java */
/* JADX INFO: loaded from: classes4.dex */
class m implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ChipTextInputComboView f81407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ChipTextInputComboView f81408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeModel f81409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81410d = false;

    m(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, TimeModel timeModel) {
        this.f81407a = chipTextInputComboView;
        this.f81408b = chipTextInputComboView2;
        this.f81409c = timeModel;
    }

    private void b(EditText editText) {
        if (editText.getSelectionStart() == 0 && editText.length() == 2) {
            editText.getText().clear();
        }
    }

    private void c(int i10) {
        this.f81408b.setChecked(i10 == 12);
        this.f81407a.setChecked(i10 == 10);
        this.f81409c.f81337d = i10;
    }

    private boolean d(int i10, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text != null) {
            if (i10 >= 7 && i10 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2 && !this.f81407a.j()) {
                c(12);
                return true;
            }
            if (i10 >= 7 && i10 <= 16) {
                b(editText);
            }
        }
        return false;
    }

    private boolean e(int i10, KeyEvent keyEvent, EditText editText) {
        if (i10 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            c(10);
            return true;
        }
        if (i10 < 7 || i10 > 16) {
            return false;
        }
        b(editText);
        return false;
    }

    public void a() {
        TextInputLayout textInputLayoutI = this.f81407a.i();
        TextInputLayout textInputLayoutI2 = this.f81408b.i();
        EditText editTextF0 = textInputLayoutI.f0();
        EditText editTextF02 = textInputLayoutI2.f0();
        editTextF0.setImeOptions(268435461);
        editTextF02.setImeOptions(268435462);
        editTextF0.setOnEditorActionListener(this);
        editTextF0.setOnKeyListener(this);
        editTextF02.setOnKeyListener(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        boolean z10 = i10 == 5;
        if (z10) {
            c(12);
        }
        return z10;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (this.f81410d) {
            return false;
        }
        this.f81410d = true;
        EditText editText = (EditText) view;
        boolean zE = this.f81409c.f81337d == 12 ? e(i10, keyEvent, editText) : d(i10, keyEvent, editText);
        this.f81410d = false;
        return zE;
    }
}