package androidx.recyclerview.widget;

import androidx.annotation.o0;
import androidx.collection.i1;

/* JADX INFO: compiled from: StableIdStorage.java */
/* JADX INFO: loaded from: classes3.dex */
interface h0 {

    /* JADX INFO: compiled from: StableIdStorage.java */
    public static class a implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f61657a = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StableIdStorage.java */
        class C0573a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final i1<Long> f61658a = new i1<>();

            C0573a() {
            }

            @Override // androidx.recyclerview.widget.h0.d
            public long a(long j10) {
                Long lValueOf = (Long) this.f61658a.g(j10);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(a.this.b());
                    this.f61658a.m(j10, lValueOf);
                }
                return lValueOf.longValue();
            }
        }

        @Override // androidx.recyclerview.widget.h0
        @o0
        public d a() {
            return new C0573a();
        }

        long b() {
            long j10 = this.f61657a;
            this.f61657a = 1 + j10;
            return j10;
        }
    }

    /* JADX INFO: compiled from: StableIdStorage.java */
    public static class b implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f61660a = new a();

        /* JADX INFO: compiled from: StableIdStorage.java */
        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.h0.d
            public long a(long j10) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.h0
        @o0
        public d a() {
            return this.f61660a;
        }
    }

    /* JADX INFO: compiled from: StableIdStorage.java */
    public static class c implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f61662a = new a();

        /* JADX INFO: compiled from: StableIdStorage.java */
        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.h0.d
            public long a(long j10) {
                return j10;
            }
        }

        @Override // androidx.recyclerview.widget.h0
        @o0
        public d a() {
            return this.f61662a;
        }
    }

    /* JADX INFO: compiled from: StableIdStorage.java */
    public interface d {
        long a(long j10);
    }

    @o0
    d a();
}