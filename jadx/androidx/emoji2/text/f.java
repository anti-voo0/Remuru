package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.emoji2.text.g;

/* JADX INFO: compiled from: DefaultGlyphChecker.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
@c1({c1.a.LIBRARY})
class f implements g.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f45460b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f45461c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f45462a;

    f() {
        TextPaint textPaint = new TextPaint();
        this.f45462a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal<StringBuilder> threadLocal = f45461c;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.g.f
    public boolean a(@o0 CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i10 < i11) {
            sbB.append(charSequence.charAt(i10));
            i10++;
        }
        return androidx.core.graphics.o.a(this.f45462a, sbB.toString());
    }
}