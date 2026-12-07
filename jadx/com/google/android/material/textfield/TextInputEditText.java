package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.camera.camera2.internal.q2;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class TextInputEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f81088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f81089h;

    public TextInputEditText(@o0 Context context) {
        this(context, null);
    }

    @o0
    private String h(@o0 TextInputLayout textInputLayout) {
        Editable text = getText();
        CharSequence charSequenceV0 = textInputLayout.v0();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        String string = !TextUtils.isEmpty(charSequenceV0) ? charSequenceV0.toString() : "";
        if (zIsEmpty) {
            return !TextUtils.isEmpty(string) ? string : "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) text);
        sb2.append(TextUtils.isEmpty(string) ? "" : q2.a(", ", string));
        return sb2.toString();
    }

    @q0
    private CharSequence l() {
        TextInputLayout textInputLayoutN = n();
        if (textInputLayoutN != null) {
            return textInputLayoutN.v0();
        }
        return null;
    }

    @q0
    private TextInputLayout n() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean u(@q0 TextInputLayout textInputLayout) {
        return textInputLayout != null && this.f81089h;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@q0 Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayoutN = n();
        if (!u(textInputLayoutN) || rect == null) {
            return;
        }
        textInputLayoutN.getFocusedRect(this.f81088g);
        rect.bottom = this.f81088g.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(@q0 Rect rect, @q0 Point point) {
        TextInputLayout textInputLayoutN = n();
        if (!u(textInputLayoutN)) {
            return super.getGlobalVisibleRect(rect, point);
        }
        boolean globalVisibleRect = textInputLayoutN.getGlobalVisibleRect(rect, point);
        if (globalVisibleRect && point != null) {
            point.offset(-getScrollX(), -getScrollY());
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    @q0
    public CharSequence getHint() {
        TextInputLayout textInputLayoutN = n();
        return (textInputLayoutN == null || !textInputLayoutN.p1()) ? super.getHint() : textInputLayoutN.v0();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutN = n();
        if (textInputLayoutN != null && textInputLayoutN.p1() && super.getHint() == null && com.google.android.material.internal.l.d()) {
            setHint("");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    @q0
    public InputConnection onCreateInputConnection(@o0 EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = l();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        n();
    }

    public boolean q() {
        return this.f81089h;
    }

    public void r(boolean z10) {
        this.f81089h = z10;
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(@q0 Rect rect) {
        TextInputLayout textInputLayoutN = n();
        if (!u(textInputLayoutN) || rect == null) {
            return super.requestRectangleOnScreen(rect);
        }
        this.f81088g.set(rect.left, rect.top, rect.right, rect.bottom + (textInputLayoutN.getHeight() - getHeight()));
        return super.requestRectangleOnScreen(this.f81088g);
    }

    public TextInputEditText(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f95615t1);
    }

    public TextInputEditText(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, 0), attributeSet, i10);
        this.f81088g = new Rect();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context, attributeSet, a.o.f106391de, i10, a.n.f106123ld, new int[0]);
        r(typedArrayK.getBoolean(a.o.ee, false));
        typedArrayK.recycle();
    }
}