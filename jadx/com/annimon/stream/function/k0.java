package com.annimon.stream.function;

/* JADX INFO: compiled from: IntSupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public interface k0 {

    /* JADX INFO: compiled from: IntSupplier.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.k0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntSupplier.java */
        static class C0756a implements k0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k1 f73074a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f73075b;

            C0756a(k1 k1Var, int i10) {
                this.f73074a = k1Var;
                this.f73075b = i10;
            }

            @Override // com.annimon.stream.function.k0
            public int a() {
                try {
                    return this.f73074a.a();
                } catch (Throwable unused) {
                    return this.f73075b;
                }
            }
        }

        private a() {
        }

        public static k0 a(k1<Throwable> k1Var) {
            return new C0756a(k1Var, 0);
        }

        public static k0 b(k1<Throwable> k1Var, int i10) {
            return new C0756a(k1Var, i10);
        }
    }

    int a();
}