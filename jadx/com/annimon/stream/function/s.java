package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface s<T> {

    /* JADX INFO: compiled from: IndexedConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedConsumer.java */
        static class C0766a implements s<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f73107a;

            C0766a(h hVar) {
                this.f73107a = hVar;
            }

            @Override // com.annimon.stream.function.s
            public void a(int i10, T t10) {
                this.f73107a.accept(t10);
            }
        }

        /* JADX INFO: compiled from: IndexedConsumer.java */
        static class b implements s<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f73108a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f73109b;

            b(h0 h0Var, h hVar) {
                this.f73108a = h0Var;
                this.f73109b = hVar;
            }

            @Override // com.annimon.stream.function.s
            public void a(int i10, T t10) {
                h0 h0Var = this.f73108a;
                if (h0Var != null) {
                    h0Var.accept(i10);
                }
                h hVar = this.f73109b;
                if (hVar != null) {
                    hVar.accept(t10);
                }
            }
        }

        private a() {
        }

        public static <T> s<T> a(h0 h0Var, h<? super T> hVar) {
            return new b(h0Var, hVar);
        }

        public static <T> s<T> b(h<? super T> hVar) {
            hVar.getClass();
            return new C0766a(hVar);
        }
    }

    void a(int i10, T t10);
}