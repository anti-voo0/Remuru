package com.annimon.stream.function;

/* JADX INFO: compiled from: LongFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface q0<R> {

    /* JADX INFO: compiled from: LongFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.q0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongFunction.java */
        static class C0763a implements q0<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m1 f73095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f73096b;

            C0763a(m1 m1Var, Object obj) {
                this.f73095a = m1Var;
                this.f73096b = obj;
            }

            @Override // com.annimon.stream.function.q0
            public R a(long j10) {
                try {
                    return (R) this.f73095a.a(j10);
                } catch (Throwable unused) {
                    return (R) this.f73096b;
                }
            }
        }

        private a() {
        }

        public static <R> q0<R> a(m1<? extends R, Throwable> m1Var) {
            return new C0763a(m1Var, null);
        }

        public static <R> q0<R> b(m1<? extends R, Throwable> m1Var, R r10) {
            return new C0763a(m1Var, r10);
        }
    }

    R a(long j10);
}