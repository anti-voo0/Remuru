package androidx.media3.common;

import androidx.media3.common.f1;
import com.google.common.collect.k6;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[] f47987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47988b;

    /* JADX INFO: compiled from: Metadata.java */
    public interface a {
        @androidx.annotation.q0
        default byte[] a() {
            return null;
        }

        @androidx.annotation.q0
        default m0 b() {
            return null;
        }

        default void c(f1.b bVar) {
        }
    }

    public g1(a... aVarArr) {
        this(z.f49203b, aVarArr);
    }

    @androidx.annotation.q0
    private <T extends a> T d(a aVar, Class<T> cls, com.google.common.base.k0<T> k0Var) {
        if (!cls.isAssignableFrom(aVar.getClass())) {
            return null;
        }
        T tCast = cls.cast(aVar);
        if (k0Var.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public g1 a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new g1(this.f47988b, (a[]) androidx.media3.common.util.r1.S1(this.f47987a, aVarArr));
    }

    public g1 b(@androidx.annotation.q0 g1 g1Var) {
        return g1Var == null ? this : a(g1Var.f47987a);
    }

    public g1 c(long j10) {
        return this.f47988b == j10 ? this : new g1(j10, this.f47987a);
    }

    public a e(int i10) {
        return this.f47987a[i10];
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g1.class == obj.getClass()) {
            g1 g1Var = (g1) obj;
            if (Arrays.equals(this.f47987a, g1Var.f47987a) && this.f47988b == g1Var.f47988b) {
                return true;
            }
        }
        return false;
    }

    public <T extends a> k6<T> f(Class<T> cls) {
        k6.a aVarS = k6.s();
        for (a aVar : this.f47987a) {
            if (cls.isAssignableFrom(aVar.getClass())) {
                aVarS.j(cls.cast(aVar));
            }
        }
        return aVarS.e();
    }

    @androidx.annotation.q0
    public <T extends a> T g(Class<T> cls) {
        return (T) h(cls, com.google.common.base.l0.c());
    }

    @androidx.annotation.q0
    public <T extends a> T h(Class<T> cls, com.google.common.base.k0<T> k0Var) {
        for (a aVar : this.f47987a) {
            T t10 = (T) d(aVar, cls, k0Var);
            if (t10 != null) {
                return t10;
            }
        }
        return null;
    }

    public int hashCode() {
        return com.google.common.primitives.n.l(this.f47988b) + (Arrays.hashCode(this.f47987a) * 31);
    }

    public <T extends a> k6<T> i(Class<T> cls, com.google.common.base.k0<T> k0Var) {
        k6.a aVarS = k6.s();
        for (a aVar : this.f47987a) {
            a aVarD = d(aVar, cls, k0Var);
            if (aVarD != null) {
                aVarS.j(aVarD);
            }
        }
        return aVarS.e();
    }

    public int j() {
        return this.f47987a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f47987a));
        if (this.f47988b == z.f49203b) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f47988b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public g1(long j10, a... aVarArr) {
        this.f47988b = j10;
        this.f47987a = aVarArr;
    }

    public g1(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    public g1(long j10, List<? extends a> list) {
        this(j10, (a[]) list.toArray(new a[0]));
    }
}