package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f0<T> {

    /* JADX INFO: compiled from: IndexedPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedPredicate.java */
        static class C0749a implements f0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73048a;

            C0749a(z0 z0Var) {
                this.f73048a = z0Var;
            }

            @Override // com.annimon.stream.function.f0
            public boolean a(int i10, T t10) {
                return this.f73048a.test(t10);
            }
        }

        private a() {
        }

        public static <T> f0<T> a(z0<? super T> z0Var) {
            z0Var.getClass();
            return new C0749a(z0Var);
        }
    }

    boolean a(int i10, T t10);
}