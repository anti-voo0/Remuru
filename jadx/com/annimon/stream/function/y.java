package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedIntConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface y {

    /* JADX INFO: compiled from: IndexedIntConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedIntConsumer.java */
        static class C0775a implements y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ y f73120a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ y f73121b;

            C0775a(y yVar, y yVar2) {
                this.f73120a = yVar;
                this.f73121b = yVar2;
            }

            @Override // com.annimon.stream.function.y
            public void a(int i10, int i11) {
                this.f73120a.a(i10, i11);
                this.f73121b.a(i10, i11);
            }
        }

        /* JADX INFO: compiled from: IndexedIntConsumer.java */
        static class b implements y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f73122a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f73123b;

            b(h0 h0Var, h0 h0Var2) {
                this.f73122a = h0Var;
                this.f73123b = h0Var2;
            }

            @Override // com.annimon.stream.function.y
            public void a(int i10, int i11) {
                h0 h0Var = this.f73122a;
                if (h0Var != null) {
                    h0Var.accept(i10);
                }
                h0 h0Var2 = this.f73123b;
                if (h0Var2 != null) {
                    h0Var2.accept(i11);
                }
            }
        }

        private a() {
        }

        public static y a(h0 h0Var, h0 h0Var2) {
            return new b(h0Var, h0Var2);
        }

        public static y b(y yVar, y yVar2) {
            return new C0775a(yVar, yVar2);
        }
    }

    void a(int i10, int i11);
}