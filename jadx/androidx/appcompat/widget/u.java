package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import d.a;

/* JADX INFO: compiled from: AppCompatEmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final EditText f3045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.emoji2.viewsintegration.a f3046b;

    u(@androidx.annotation.o0 EditText editText) {
        this.f3045a = editText;
        this.f3046b = new androidx.emoji2.viewsintegration.a(editText, false);
    }

    @androidx.annotation.q0
    KeyListener a(@androidx.annotation.q0 KeyListener keyListener) {
        return b(keyListener) ? this.f3046b.b(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f3046b.d();
    }

    void d(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f3045a.getContext().obtainStyledAttributes(attributeSet, a.m.f96284v0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(a.m.K0) ? typedArrayObtainStyledAttributes.getBoolean(a.m.K0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @androidx.annotation.q0
    InputConnection e(@androidx.annotation.q0 InputConnection inputConnection, @androidx.annotation.o0 EditorInfo editorInfo) {
        return this.f3046b.e(inputConnection, editorInfo);
    }

    void f(boolean z10) {
        this.f3046b.g(z10);
    }
}