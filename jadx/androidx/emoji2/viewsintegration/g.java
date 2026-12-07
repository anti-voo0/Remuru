package androidx.emoji2.viewsintegration;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.c1;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.emoji2.text.g;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
@x0(19)
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f45732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g.AbstractC0397g f45734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45735d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45736e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45737f = true;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    @c1({c1.a.LIBRARY})
    @x0(19)
    static class a extends g.AbstractC0397g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f45738a;

        a(EditText editText) {
            this.f45738a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void b() {
            Handler handler;
            EditText editText = this.f45738a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.e(this.f45738a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f45732a = editText;
        this.f45733b = z10;
    }

    static void e(@q0 EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.g.c().x(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean i() {
        if (this.f45737f) {
            return (this.f45733b || androidx.emoji2.text.g.q()) ? false : true;
        }
        return true;
    }

    int a() {
        return this.f45736e;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @c1({c1.a.LIBRARY})
    g.AbstractC0397g b() {
        if (this.f45734c == null) {
            this.f45734c = new a(this.f45732a);
        }
        return this.f45734c;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    int c() {
        return this.f45735d;
    }

    public boolean d() {
        return this.f45737f;
    }

    void f(int i10) {
        this.f45736e = i10;
    }

    public void g(boolean z10) {
        if (this.f45737f != z10) {
            if (this.f45734c != null) {
                androidx.emoji2.text.g.c().F(this.f45734c);
            }
            this.f45737f = z10;
            if (z10) {
                e(this.f45732a, androidx.emoji2.text.g.c().i());
            }
        }
    }

    void h(int i10) {
        this.f45735d = i10;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f45732a.isInEditMode() || i() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int i13 = androidx.emoji2.text.g.c().i();
        if (i13 != 0) {
            if (i13 == 1) {
                androidx.emoji2.text.g.c().A((Spannable) charSequence, i10, i10 + i12, this.f45735d, this.f45736e);
                return;
            } else if (i13 != 3) {
                return;
            }
        }
        androidx.emoji2.text.g.c().B(b());
    }
}