package com.annimon.stream.function;

/* JADX INFO: compiled from: DoubleFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface k<R> {

    /* JADX INFO: compiled from: DoubleFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleFunction.java */
        static class C0755a implements k<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d1 f73072a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f73073b;

            C0755a(d1 d1Var, Object obj) {
                this.f73072a = d1Var;
                this.f73073b = obj;
            }

            @Override // com.annimon.stream.function.k
            public R a(double d10) {
                try {
                    return (R) this.f73072a.a(d10);
                } catch (Throwable unused) {
                    return (R) this.f73073b;
                }
            }
        }

        private a() {
        }

        public static <R> k<R> a(d1<? extends R, Throwable> d1Var) {
            return new C0755a(d1Var, null);
        }

        public static <R> k<R> b(d1<? extends R, Throwable> d1Var, R r10) {
            return new C0755a(d1Var, r10);
        }
    }

    R a(double d10);
}