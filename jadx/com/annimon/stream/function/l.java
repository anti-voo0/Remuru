package com.annimon.stream.function;

/* JADX INFO: compiled from: DoublePredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: compiled from: DoublePredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoublePredicate.java */
        static class C0757a implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f73076a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f73077b;

            C0757a(l lVar, l lVar2) {
                this.f73076a = lVar;
                this.f73077b = lVar2;
            }

            @Override // com.annimon.stream.function.l
            public boolean a(double d10) {
                return this.f73076a.a(d10) && this.f73077b.a(d10);
            }
        }

        /* JADX INFO: compiled from: DoublePredicate.java */
        static class b implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f73078a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f73079b;

            b(l lVar, l lVar2) {
                this.f73078a = lVar;
                this.f73079b = lVar2;
            }

            @Override // com.annimon.stream.function.l
            public boolean a(double d10) {
                return this.f73078a.a(d10) || this.f73079b.a(d10);
            }
        }

        /* JADX INFO: compiled from: DoublePredicate.java */
        static class c implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f73080a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f73081b;

            c(l lVar, l lVar2) {
                this.f73080a = lVar;
                this.f73081b = lVar2;
            }

            @Override // com.annimon.stream.function.l
            public boolean a(double d10) {
                return this.f73081b.a(d10) ^ this.f73080a.a(d10);
            }
        }

        /* JADX INFO: compiled from: DoublePredicate.java */
        static class d implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f73082a;

            d(l lVar) {
                this.f73082a = lVar;
            }

            @Override // com.annimon.stream.function.l
            public boolean a(double d10) {
                return !this.f73082a.a(d10);
            }
        }

        /* JADX INFO: compiled from: DoublePredicate.java */
        static class e implements l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e1 f73083a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f73084b;

            e(e1 e1Var, boolean z10) {
                this.f73083a = e1Var;
                this.f73084b = z10;
            }

            @Override // com.annimon.stream.function.l
            public boolean a(double d10) {
                try {
                    return this.f73083a.a(d10);
                } catch (Throwable unused) {
                    return this.f73084b;
                }
            }
        }

        private a() {
        }

        public static l a(l lVar, l lVar2) {
            return new C0757a(lVar, lVar2);
        }

        public static l b(l lVar) {
            return new d(lVar);
        }

        public static l c(l lVar, l lVar2) {
            return new b(lVar, lVar2);
        }

        public static l d(e1<Throwable> e1Var) {
            return new e(e1Var, false);
        }

        public static l e(e1<Throwable> e1Var, boolean z10) {
            return new e(e1Var, z10);
        }

        public static l f(l lVar, l lVar2) {
            return new c(lVar, lVar2);
        }
    }

    boolean a(double d10);
}