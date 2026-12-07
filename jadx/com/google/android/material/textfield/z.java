package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: PasswordToggleEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class z extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private EditText f81281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnClickListener f81282g;

    z(@o0 t tVar, @androidx.annotation.v int i10) {
        super(tVar);
        this.f81280e = a.g.f105587f;
        this.f81282g = new View.OnClickListener() { // from class: com.google.android.material.textfield.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z.v(this.f81279a, view);
            }
        };
        if (i10 != 0) {
            this.f81280e = i10;
        }
    }

    public static /* synthetic */ void v(z zVar, View view) {
        EditText editText = zVar.f81281f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (zVar.w()) {
            zVar.f81281f.setTransformationMethod(null);
        } else {
            zVar.f81281f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            zVar.f81281f.setSelection(selectionEnd);
        }
        zVar.r();
    }

    private boolean w() {
        EditText editText = this.f81281f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.u
    void b(CharSequence charSequence, int i10, int i11, int i12) {
        r();
    }

    @Override // com.google.android.material.textfield.u
    @g1
    int c() {
        return a.m.O1;
    }

    @Override // com.google.android.material.textfield.u
    @androidx.annotation.v
    int d() {
        return this.f81280e;
    }

    @Override // com.google.android.material.textfield.u
    View.OnClickListener f() {
        return this.f81282g;
    }

    @Override // com.google.android.material.textfield.u
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.u
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.u
    void n(@q0 EditText editText) {
        this.f81281f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.u
    void s() {
        if (x(this.f81281f)) {
            this.f81281f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.u
    void u() {
        EditText editText = this.f81281f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}