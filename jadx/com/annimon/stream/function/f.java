package com.annimon.stream.function;

/* JADX INFO: compiled from: BooleanPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f {

    /* JADX INFO: compiled from: BooleanPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BooleanPredicate.java */
        static class C0748a implements f {
            C0748a() {
            }

            @Override // com.annimon.stream.function.f
            public boolean a(boolean z10) {
                return z10;
            }
        }

        /* JADX INFO: compiled from: BooleanPredicate.java */
        static class b implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f73041a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f73042b;

            b(f fVar, f fVar2) {
                this.f73041a = fVar;
                this.f73042b = fVar2;
            }

            @Override // com.annimon.stream.function.f
            public boolean a(boolean z10) {
                return this.f73041a.a(z10) && this.f73042b.a(z10);
            }
        }

        /* JADX INFO: compiled from: BooleanPredicate.java */
        static class c implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f73043a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f73044b;

            c(f fVar, f fVar2) {
                this.f73043a = fVar;
                this.f73044b = fVar2;
            }

            @Override // com.annimon.stream.function.f
            public boolean a(boolean z10) {
                return this.f73043a.a(z10) || this.f73044b.a(z10);
            }
        }

        /* JADX INFO: compiled from: BooleanPredicate.java */
        static class d implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f73045a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f73046b;

            d(f fVar, f fVar2) {
                this.f73045a = fVar;
                this.f73046b = fVar2;
            }

            @Override // com.annimon.stream.function.f
            public boolean a(boolean z10) {
                return this.f73046b.a(z10) ^ this.f73045a.a(z10);
            }
        }

        /* JADX INFO: compiled from: BooleanPredicate.java */
        static class e implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f73047a;

            e(f fVar) {
                this.f73047a = fVar;
            }

            @Override // com.annimon.stream.function.f
            public boolean a(boolean z10) {
                return !this.f73047a.a(z10);
            }
        }

        private a() {
        }

        public static f a(f fVar, f fVar2) {
            return new b(fVar, fVar2);
        }

        public static f b() {
            return new C0748a();
        }

        public static f c(f fVar) {
            return new e(fVar);
        }

        public static f d(f fVar, f fVar2) {
            return new c(fVar, fVar2);
        }

        public static f e(f fVar, f fVar2) {
            return new d(fVar, fVar2);
        }
    }

    boolean a(boolean z10);
}