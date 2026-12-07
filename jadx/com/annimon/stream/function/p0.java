package com.annimon.stream.function;

/* JADX INFO: compiled from: LongConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface p0 {

    /* JADX INFO: compiled from: LongConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongConsumer.java */
        static class C0761a implements p0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p0 f73087a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f73088b;

            C0761a(p0 p0Var, p0 p0Var2) {
                this.f73087a = p0Var;
                this.f73088b = p0Var2;
            }

            @Override // com.annimon.stream.function.p0
            public void b(long j10) {
                this.f73087a.b(j10);
                this.f73088b.b(j10);
            }
        }

        /* JADX INFO: compiled from: LongConsumer.java */
        static class b implements p0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l1 f73089a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f73090b;

            b(l1 l1Var, p0 p0Var) {
                this.f73089a = l1Var;
                this.f73090b = p0Var;
            }

            @Override // com.annimon.stream.function.p0
            public void b(long j10) {
                try {
                    this.f73089a.b(j10);
                } catch (Throwable unused) {
                    p0 p0Var = this.f73090b;
                    if (p0Var != null) {
                        p0Var.b(j10);
                    }
                }
            }
        }

        private a() {
        }

        public static p0 a(p0 p0Var, p0 p0Var2) {
            return new C0761a(p0Var, p0Var2);
        }

        public static p0 b(l1<Throwable> l1Var) {
            return new b(l1Var, null);
        }

        public static p0 c(l1<Throwable> l1Var, p0 p0Var) {
            return new b(l1Var, p0Var);
        }
    }

    void b(long j10);
}