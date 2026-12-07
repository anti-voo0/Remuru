package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.c1;
import androidx.annotation.x0;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f43019e = new m(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43023d;

    /* JADX INFO: compiled from: Insets.java */
    @x0(29)
    static class a {
        private a() {
        }

        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private m(int i10, int i11, int i12, int i13) {
        this.f43020a = i10;
        this.f43021b = i11;
        this.f43022c = i12;
        this.f43023d = i13;
    }

    public static m a(m mVar, m mVar2) {
        return d(mVar.f43020a + mVar2.f43020a, mVar.f43021b + mVar2.f43021b, mVar.f43022c + mVar2.f43022c, mVar.f43023d + mVar2.f43023d);
    }

    public static m b(m mVar, m mVar2) {
        return d(Math.max(mVar.f43020a, mVar2.f43020a), Math.max(mVar.f43021b, mVar2.f43021b), Math.max(mVar.f43022c, mVar2.f43022c), Math.max(mVar.f43023d, mVar2.f43023d));
    }

    public static m c(m mVar, m mVar2) {
        return d(Math.min(mVar.f43020a, mVar2.f43020a), Math.min(mVar.f43021b, mVar2.f43021b), Math.min(mVar.f43022c, mVar2.f43022c), Math.min(mVar.f43023d, mVar2.f43023d));
    }

    public static m d(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f43019e : new m(i10, i11, i12, i13);
    }

    public static m e(Rect rect) {
        return d(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static m f(m mVar, m mVar2) {
        return d(mVar.f43020a - mVar2.f43020a, mVar.f43021b - mVar2.f43021b, mVar.f43022c - mVar2.f43022c, mVar.f43023d - mVar2.f43023d);
    }

    @x0(api = 29)
    public static m g(Insets insets) {
        return d(insets.left, insets.top, insets.right, insets.bottom);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(api = 29)
    @Deprecated
    public static m i(Insets insets) {
        return g(insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f43023d == mVar.f43023d && this.f43020a == mVar.f43020a && this.f43022c == mVar.f43022c && this.f43021b == mVar.f43021b;
    }

    @x0(29)
    public Insets h() {
        return a.a(this.f43020a, this.f43021b, this.f43022c, this.f43023d);
    }

    public int hashCode() {
        return (((((this.f43020a * 31) + this.f43021b) * 31) + this.f43022c) * 31) + this.f43023d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f43020a);
        sb2.append(", top=");
        sb2.append(this.f43021b);
        sb2.append(", right=");
        sb2.append(this.f43022c);
        sb2.append(", bottom=");
        return androidx.collection.j0.a(sb2, this.f43023d, '}');
    }
}