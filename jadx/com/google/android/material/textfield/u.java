package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f81244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t f81245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f81246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final CheckableImageButton f81247d;

    u(@o0 t tVar) {
        this.f81244a = tVar.f81214a;
        this.f81245b = tVar;
        this.f81246c = tVar.getContext();
        this.f81247d = tVar.v();
    }

    void a(Editable editable) {
    }

    void b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @g1
    int c() {
        return 0;
    }

    @androidx.annotation.v
    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    AccessibilityManager.TouchExplorationStateChangeListener h() {
        return null;
    }

    boolean i(int i10) {
        return true;
    }

    boolean j() {
        return this instanceof p;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return this instanceof p;
    }

    boolean m() {
        return false;
    }

    void n(@q0 EditText editText) {
    }

    void o(View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
    }

    void p(View view, @o0 AccessibilityEvent accessibilityEvent) {
    }

    void q(boolean z10) {
    }

    final void r() {
        this.f81245b.R(false);
    }

    void s() {
    }

    boolean t() {
        return this instanceof p;
    }

    void u() {
    }
}