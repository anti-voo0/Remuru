package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedDoubleConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface t {

    /* JADX INFO: compiled from: IndexedDoubleConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedDoubleConsumer.java */
        static class C0768a implements t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t f73112a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t f73113b;

            C0768a(t tVar, t tVar2) {
                this.f73112a = tVar;
                this.f73113b = tVar2;
            }

            @Override // com.annimon.stream.function.t
            public void a(int i10, double d10) {
                this.f73112a.a(i10, d10);
                this.f73113b.a(i10, d10);
            }
        }

        /* JADX INFO: compiled from: IndexedDoubleConsumer.java */
        static class b implements t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f73114a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f73115b;

            b(h0 h0Var, j jVar) {
                this.f73114a = h0Var;
                this.f73115b = jVar;
            }

            @Override // com.annimon.stream.function.t
            public void a(int i10, double d10) {
                h0 h0Var = this.f73114a;
                if (h0Var != null) {
                    h0Var.accept(i10);
                }
                j jVar = this.f73115b;
                if (jVar != null) {
                    jVar.c(d10);
                }
            }
        }

        private a() {
        }

        public static t a(h0 h0Var, j jVar) {
            return new b(h0Var, jVar);
        }

        public static t b(t tVar, t tVar2) {
            return new C0768a(tVar, tVar2);
        }
    }

    void a(int i10, double d10);
}