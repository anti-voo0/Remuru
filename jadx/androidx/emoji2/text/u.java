package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
/* JADX INFO: loaded from: classes2.dex */
class u implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f45709a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private Spannable f45710b;

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    @x0(24)
    private static class a {
        private a() {
        }

        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return charSequence instanceof androidx.core.text.p;
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    @x0(28)
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.u.b
        boolean a(CharSequence charSequence) {
            return androidx.core.text.h.a(charSequence) || (charSequence instanceof androidx.core.text.p);
        }
    }

    u(@o0 Spannable spannable) {
        this.f45710b = spannable;
    }

    private void a() {
        Spannable spannable = this.f45710b;
        if (!this.f45709a && c().a(spannable)) {
            this.f45710b = new SpannableString(spannable);
        }
        this.f45709a = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    Spannable b() {
        return this.f45710b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f45710b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    @o0
    @x0(api = 24)
    public IntStream chars() {
        return this.f45710b.chars();
    }

    @Override // java.lang.CharSequence
    @o0
    @x0(api = 24)
    public IntStream codePoints() {
        return this.f45710b.codePoints();
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f45710b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f45710b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f45710b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f45710b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f45710b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f45710b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f45710b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f45710b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @o0
    public CharSequence subSequence(int i10, int i11) {
        return this.f45710b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @o0
    public String toString() {
        return this.f45710b.toString();
    }

    u(@o0 Spanned spanned) {
        this.f45710b = new SpannableString(spanned);
    }

    u(@o0 CharSequence charSequence) {
        this.f45710b = new SpannableString(charSequence);
    }
}