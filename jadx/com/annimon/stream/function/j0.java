package com.annimon.stream.function;

/* JADX INFO: compiled from: IntPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j0 {

    /* JADX INFO: compiled from: IntPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntPredicate.java */
        static class C0754a implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f73063a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j0 f73064b;

            C0754a(j0 j0Var, j0 j0Var2) {
                this.f73063a = j0Var;
                this.f73064b = j0Var2;
            }

            @Override // com.annimon.stream.function.j0
            public boolean a(int i10) {
                return this.f73063a.a(i10) && this.f73064b.a(i10);
            }
        }

        /* JADX INFO: compiled from: IntPredicate.java */
        static class b implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f73065a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j0 f73066b;

            b(j0 j0Var, j0 j0Var2) {
                this.f73065a = j0Var;
                this.f73066b = j0Var2;
            }

            @Override // com.annimon.stream.function.j0
            public boolean a(int i10) {
                return this.f73065a.a(i10) || this.f73066b.a(i10);
            }
        }

        /* JADX INFO: compiled from: IntPredicate.java */
        static class c implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f73067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j0 f73068b;

            c(j0 j0Var, j0 j0Var2) {
                this.f73067a = j0Var;
                this.f73068b = j0Var2;
            }

            @Override // com.annimon.stream.function.j0
            public boolean a(int i10) {
                return this.f73068b.a(i10) ^ this.f73067a.a(i10);
            }
        }

        /* JADX INFO: compiled from: IntPredicate.java */
        static class d implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f73069a;

            d(j0 j0Var) {
                this.f73069a = j0Var;
            }

            @Override // com.annimon.stream.function.j0
            public boolean a(int i10) {
                return !this.f73069a.a(i10);
            }
        }

        /* JADX INFO: compiled from: IntPredicate.java */
        static class e implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j1 f73070a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f73071b;

            e(j1 j1Var, boolean z10) {
                this.f73070a = j1Var;
                this.f73071b = z10;
            }

            @Override // com.annimon.stream.function.j0
            public boolean a(int i10) {
                try {
                    return this.f73070a.a(i10);
                } catch (Throwable unused) {
                    return this.f73071b;
                }
            }
        }

        private a() {
        }

        public static j0 a(j0 j0Var, j0 j0Var2) {
            return new C0754a(j0Var, j0Var2);
        }

        public static j0 b(j0 j0Var) {
            return new d(j0Var);
        }

        public static j0 c(j0 j0Var, j0 j0Var2) {
            return new b(j0Var, j0Var2);
        }

        public static j0 d(j1<Throwable> j1Var) {
            return new e(j1Var, false);
        }

        public static j0 e(j1<Throwable> j1Var, boolean z10) {
            return new e(j1Var, z10);
        }

        public static j0 f(j0 j0Var, j0 j0Var2) {
            return new c(j0Var, j0Var2);
        }
    }

    boolean a(int i10);
}