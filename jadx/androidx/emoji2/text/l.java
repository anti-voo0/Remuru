package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(19)
public abstract class l extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final s f45654b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f45653a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f45655c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f45656d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f45657e = 1.0f;

    @c1({c1.a.LIBRARY})
    l(@o0 s sVar) {
        androidx.core.util.t.m(sVar, "rasterizer cannot be null");
        this.f45654b = sVar;
    }

    @c1({c1.a.LIBRARY})
    @m1
    public final int a() {
        return this.f45656d;
    }

    @c1({c1.a.LIBRARY})
    @m1
    public final int b() {
        return this.f45654b.g();
    }

    @c1({c1.a.LIBRARY})
    final float c() {
        return this.f45657e;
    }

    @o0
    public final s d() {
        return this.f45654b;
    }

    @c1({c1.a.LIBRARY})
    final int e() {
        return this.f45655c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@o0 Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, @q0 Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f45653a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f45653a;
        this.f45657e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f45654b.f();
        this.f45656d = (short) (this.f45654b.f() * this.f45657e);
        short sK = (short) (this.f45654b.k() * this.f45657e);
        this.f45655c = sK;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f45653a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sK;
    }
}