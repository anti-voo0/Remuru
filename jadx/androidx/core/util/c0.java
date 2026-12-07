package androidx.core.util;

import android.util.SizeF;
import androidx.annotation.x0;

/* JADX INFO: compiled from: SizeFCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f43621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f43622b;

    /* JADX INFO: compiled from: SizeFCompat.java */
    @x0(21)
    private static final class a {
        private a() {
        }

        static SizeF a(c0 c0Var) {
            c0Var.getClass();
            return new SizeF(c0Var.b(), c0Var.a());
        }

        static c0 b(SizeF sizeF) {
            sizeF.getClass();
            return new c0(sizeF.getWidth(), sizeF.getHeight());
        }
    }

    public c0(float f10, float f11) {
        t.d(f10, "width");
        this.f43621a = f10;
        t.d(f11, "height");
        this.f43622b = f11;
    }

    @x0(21)
    public static c0 d(SizeF sizeF) {
        return a.b(sizeF);
    }

    public float a() {
        return this.f43622b;
    }

    public float b() {
        return this.f43621a;
    }

    @x0(21)
    public SizeF c() {
        return a.a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return c0Var.f43621a == this.f43621a && c0Var.f43622b == this.f43622b;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f43621a) ^ Float.floatToIntBits(this.f43622b);
    }

    public String toString() {
        return this.f43621a + "x" + this.f43622b;
    }
}