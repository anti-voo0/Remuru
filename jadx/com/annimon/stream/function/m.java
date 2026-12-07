package com.annimon.stream.function;

/* JADX INFO: compiled from: DoubleSupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public interface m {

    /* JADX INFO: compiled from: DoubleSupplier.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleSupplier.java */
        static class C0758a implements m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f1 f73085a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ double f73086b;

            C0758a(f1 f1Var, double d10) {
                this.f73085a = f1Var;
                this.f73086b = d10;
            }

            @Override // com.annimon.stream.function.m
            public double a() {
                try {
                    return this.f73085a.a();
                } catch (Throwable unused) {
                    return this.f73086b;
                }
            }
        }

        private a() {
        }

        public static m a(f1<Throwable> f1Var) {
            return new C0758a(f1Var, 0.0d);
        }

        public static m b(f1<Throwable> f1Var, double d10) {
            return new C0758a(f1Var, d10);
        }
    }

    double a();
}