package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface s0 {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t0 f56486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t0 f56487b;

        public a(t0 t0Var) {
            this(t0Var, t0Var);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f56486a.equals(aVar.f56486a) && this.f56487b.equals(aVar.f56487b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f56487b.hashCode() + (this.f56486a.hashCode() * 31);
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f56486a);
            if (this.f56486a.equals(this.f56487b)) {
                str = "";
            } else {
                str = ", " + this.f56487b;
            }
            return android.support.v4.media.c.a(sb2, str, "]");
        }

        public a(t0 t0Var, t0 t0Var2) {
            t0Var.getClass();
            this.f56486a = t0Var;
            t0Var2.getClass();
            this.f56487b = t0Var2;
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f56489b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // androidx.media3.extractor.s0
        public a b(long j10) {
            return this.f56489b;
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return false;
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return this.f56488a;
        }

        public b(long j10, long j11) {
            this.f56488a = j10;
            t0 t0Var = j11 == 0 ? t0.f56490c : new t0(0L, j11);
            this.f56489b = new a(t0Var, t0Var);
        }
    }

    a b(long j10);

    boolean d();

    default boolean g() {
        return false;
    }

    long k();
}