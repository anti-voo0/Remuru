package com.annimon.stream.function;

/* JADX INFO: compiled from: LongPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface r0 {

    /* JADX INFO: compiled from: LongPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.r0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongPredicate.java */
        static class C0765a implements r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r0 f73098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f73099b;

            C0765a(r0 r0Var, r0 r0Var2) {
                this.f73098a = r0Var;
                this.f73099b = r0Var2;
            }

            @Override // com.annimon.stream.function.r0
            public boolean a(long j10) {
                return this.f73098a.a(j10) && this.f73099b.a(j10);
            }
        }

        /* JADX INFO: compiled from: LongPredicate.java */
        static class b implements r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r0 f73100a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f73101b;

            b(r0 r0Var, r0 r0Var2) {
                this.f73100a = r0Var;
                this.f73101b = r0Var2;
            }

            @Override // com.annimon.stream.function.r0
            public boolean a(long j10) {
                return this.f73100a.a(j10) || this.f73101b.a(j10);
            }
        }

        /* JADX INFO: compiled from: LongPredicate.java */
        static class c implements r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r0 f73102a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f73103b;

            c(r0 r0Var, r0 r0Var2) {
                this.f73102a = r0Var;
                this.f73103b = r0Var2;
            }

            @Override // com.annimon.stream.function.r0
            public boolean a(long j10) {
                return this.f73103b.a(j10) ^ this.f73102a.a(j10);
            }
        }

        /* JADX INFO: compiled from: LongPredicate.java */
        static class d implements r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r0 f73104a;

            d(r0 r0Var) {
                this.f73104a = r0Var;
            }

            @Override // com.annimon.stream.function.r0
            public boolean a(long j10) {
                return !this.f73104a.a(j10);
            }
        }

        /* JADX INFO: compiled from: LongPredicate.java */
        static class e implements r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n1 f73105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f73106b;

            e(n1 n1Var, boolean z10) {
                this.f73105a = n1Var;
                this.f73106b = z10;
            }

            @Override // com.annimon.stream.function.r0
            public boolean a(long j10) {
                try {
                    return this.f73105a.a(j10);
                } catch (Throwable unused) {
                    return this.f73106b;
                }
            }
        }

        private a() {
        }

        public static r0 a(r0 r0Var, r0 r0Var2) {
            return new C0765a(r0Var, r0Var2);
        }

        public static r0 b(r0 r0Var) {
            return new d(r0Var);
        }

        public static r0 c(r0 r0Var, r0 r0Var2) {
            return new b(r0Var, r0Var2);
        }

        public static r0 d(n1<Throwable> n1Var) {
            return new e(n1Var, false);
        }

        public static r0 e(n1<Throwable> n1Var, boolean z10) {
            return new e(n1Var, z10);
        }

        public static r0 f(r0 r0Var, r0 r0Var2) {
            return new c(r0Var, r0Var2);
        }
    }

    boolean a(long j10);
}