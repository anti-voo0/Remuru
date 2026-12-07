package com.annimon.stream.function;

/* JADX INFO: compiled from: IntConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface h0 {

    /* JADX INFO: compiled from: IntConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntConsumer.java */
        static class C0751a implements h0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f73053a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f73054b;

            C0751a(h0 h0Var, h0 h0Var2) {
                this.f73053a = h0Var;
                this.f73054b = h0Var2;
            }

            @Override // com.annimon.stream.function.h0
            public void accept(int i10) {
                this.f73053a.accept(i10);
                this.f73054b.accept(i10);
            }
        }

        /* JADX INFO: compiled from: IntConsumer.java */
        static class b implements h0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h1 f73055a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f73056b;

            b(h1 h1Var, h0 h0Var) {
                this.f73055a = h1Var;
                this.f73056b = h0Var;
            }

            @Override // com.annimon.stream.function.h0
            public void accept(int i10) {
                try {
                    this.f73055a.accept(i10);
                } catch (Throwable unused) {
                    h0 h0Var = this.f73056b;
                    if (h0Var != null) {
                        h0Var.accept(i10);
                    }
                }
            }
        }

        private a() {
        }

        public static h0 a(h0 h0Var, h0 h0Var2) {
            return new C0751a(h0Var, h0Var2);
        }

        public static h0 b(h1<Throwable> h1Var) {
            return new b(h1Var, null);
        }

        public static h0 c(h1<Throwable> h1Var, h0 h0Var) {
            return new b(h1Var, h0Var);
        }
    }

    void accept(int i10);
}