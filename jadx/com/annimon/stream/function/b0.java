package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedLongConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b0 {

    /* JADX INFO: compiled from: IndexedLongConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedLongConsumer.java */
        static class C0742a implements b0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b0 f73030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b0 f73031b;

            C0742a(b0 b0Var, b0 b0Var2) {
                this.f73030a = b0Var;
                this.f73031b = b0Var2;
            }

            @Override // com.annimon.stream.function.b0
            public void a(int i10, long j10) {
                this.f73030a.a(i10, j10);
                this.f73031b.a(i10, j10);
            }
        }

        /* JADX INFO: compiled from: IndexedLongConsumer.java */
        static class b implements b0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f73032a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f73033b;

            b(h0 h0Var, p0 p0Var) {
                this.f73032a = h0Var;
                this.f73033b = p0Var;
            }

            @Override // com.annimon.stream.function.b0
            public void a(int i10, long j10) {
                h0 h0Var = this.f73032a;
                if (h0Var != null) {
                    h0Var.accept(i10);
                }
                p0 p0Var = this.f73033b;
                if (p0Var != null) {
                    p0Var.b(j10);
                }
            }
        }

        private a() {
        }

        public static b0 a(h0 h0Var, p0 p0Var) {
            return new b(h0Var, p0Var);
        }

        public static b0 b(b0 b0Var, b0 b0Var2) {
            return new C0742a(b0Var, b0Var2);
        }
    }

    void a(int i10, long j10);
}