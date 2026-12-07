package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: TypefaceEmojiRasterizer.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
@x0(19)
public class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    static final int f45700d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    static final int f45701e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    static final int f45702f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<androidx.emoji2.text.flatbuffer.n> f45703g = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final q f45705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f45706c = 0;

    /* JADX INFO: compiled from: TypefaceEmojiRasterizer.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @c1({c1.a.LIBRARY})
    s(@o0 q qVar, @g0(from = 0) int i10) {
        this.f45705b = qVar;
        this.f45704a = i10;
    }

    private androidx.emoji2.text.flatbuffer.n h() {
        ThreadLocal<androidx.emoji2.text.flatbuffer.n> threadLocal = f45703g;
        androidx.emoji2.text.flatbuffer.n nVar = threadLocal.get();
        if (nVar == null) {
            nVar = new androidx.emoji2.text.flatbuffer.n();
            threadLocal.set(nVar);
        }
        this.f45705b.g().J(nVar, this.f45704a);
        return nVar;
    }

    public void a(@o0 Canvas canvas, float f10, float f11, @o0 Paint paint) {
        Typeface typefaceJ = this.f45705b.j();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceJ);
        canvas.drawText(this.f45705b.f(), this.f45704a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return h().F(i10);
    }

    public int c() {
        return h().I();
    }

    @c1({c1.a.LIBRARY})
    public short d() {
        return h().L();
    }

    @c1({c1.a.LIBRARY})
    @SuppressLint({"KotlinPropertyAccess"})
    public int e() {
        return this.f45706c & 3;
    }

    public int f() {
        return h().S();
    }

    @c1({c1.a.LIBRARY})
    public int g() {
        return h().T();
    }

    @c1({c1.a.LIBRARY})
    public short i() {
        return h().U();
    }

    @o0
    public Typeface j() {
        return this.f45705b.j();
    }

    public int k() {
        return h().X();
    }

    public boolean l() {
        return h().O();
    }

    public boolean m() {
        return (this.f45706c & 4) > 0;
    }

    @c1({c1.a.LIBRARY})
    @m1
    public void n() {
        if (m()) {
            this.f45706c = 4;
        } else {
            this.f45706c = 0;
        }
    }

    @c1({c1.a.LIBRARY})
    public void o(boolean z10) {
        int iE = e();
        if (z10) {
            this.f45706c = iE | 4;
        } else {
            this.f45706c = iE;
        }
    }

    @c1({c1.a.LIBRARY})
    @SuppressLint({"KotlinPropertyAccess"})
    public void p(boolean z10) {
        int i10 = this.f45706c & 4;
        this.f45706c = z10 ? i10 | 2 : i10 | 1;
    }

    @o0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(g()));
        sb2.append(", codepoints:");
        int iC = c();
        for (int i10 = 0; i10 < iC; i10++) {
            sb2.append(Integer.toHexString(b(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}