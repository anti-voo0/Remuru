package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.util.t;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f45711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45713c;

    /* JADX INFO: renamed from: androidx.emoji2.viewsintegration.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    @x0(19)
    private static class C0398a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f45714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f45715b;

        C0398a(@o0 EditText editText, boolean z10) {
            this.f45714a = editText;
            g gVar = new g(editText, z10);
            this.f45715b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(androidx.emoji2.viewsintegration.b.getInstance());
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        KeyListener a(@q0 KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        boolean b() {
            return this.f45715b.d();
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        InputConnection c(@o0 InputConnection inputConnection, @o0 EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f45714a, inputConnection, editorInfo);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        void d(int i10) {
            this.f45715b.f(i10);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        void e(boolean z10) {
            this.f45715b.g(z10);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        void f(int i10) {
            this.f45715b.h(i10);
        }
    }

    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    static class b {
        b() {
        }

        @q0
        KeyListener a(@q0 KeyListener keyListener) {
            return keyListener;
        }

        boolean b() {
            return false;
        }

        InputConnection c(@o0 InputConnection inputConnection, @o0 EditorInfo editorInfo) {
            return inputConnection;
        }

        void d(int i10) {
        }

        void e(boolean z10) {
        }

        void f(int i10) {
        }
    }

    public a(@o0 EditText editText) {
        this(editText, true);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int a() {
        return this.f45713c;
    }

    @q0
    public KeyListener b(@q0 KeyListener keyListener) {
        return this.f45711a.a(keyListener);
    }

    public int c() {
        return this.f45712b;
    }

    public boolean d() {
        return this.f45711a.b();
    }

    @q0
    public InputConnection e(@q0 InputConnection inputConnection, @o0 EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f45711a.c(inputConnection, editorInfo);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void f(int i10) {
        this.f45713c = i10;
        this.f45711a.d(i10);
    }

    public void g(boolean z10) {
        this.f45711a.e(z10);
    }

    public void h(@g0(from = 0) int i10) {
        t.j(i10, "maxEmojiCount should be greater than 0");
        this.f45712b = i10;
        this.f45711a.f(i10);
    }

    public a(@o0 EditText editText, boolean z10) {
        this.f45712b = Integer.MAX_VALUE;
        this.f45713c = 0;
        t.m(editText, "editText cannot be null");
        this.f45711a = new C0398a(editText, z10);
    }
}