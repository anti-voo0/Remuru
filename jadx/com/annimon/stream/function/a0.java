package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedIntPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a0 {

    /* JADX INFO: compiled from: IndexedIntPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedIntPredicate.java */
        static class C0738a implements a0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f73024a;

            C0738a(j0 j0Var) {
                this.f73024a = j0Var;
            }

            @Override // com.annimon.stream.function.a0
            public boolean a(int i10, int i11) {
                return this.f73024a.a(i11);
            }
        }

        private a() {
        }

        public static a0 a(j0 j0Var) {
            j0Var.getClass();
            return new C0738a(j0Var);
        }
    }

    boolean a(int i10, int i11);
}