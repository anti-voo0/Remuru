package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedIntFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface z<R> {

    /* JADX INFO: compiled from: IndexedIntFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedIntFunction.java */
        static class C0776a implements z<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i0 f73124a;

            C0776a(i0 i0Var) {
                this.f73124a = i0Var;
            }

            @Override // com.annimon.stream.function.z
            public R a(int i10, int i11) {
                return (R) this.f73124a.apply(i11);
            }
        }

        private a() {
        }

        public static <R> z<R> a(i0<? extends R> i0Var) {
            i0Var.getClass();
            return new C0776a(i0Var);
        }
    }

    R a(int i10, int i11);
}