package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedLongFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c0<R> {

    /* JADX INFO: compiled from: IndexedLongFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedLongFunction.java */
        static class C0744a implements c0<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q0 f73036a;

            C0744a(q0 q0Var) {
                this.f73036a = q0Var;
            }

            @Override // com.annimon.stream.function.c0
            public R a(int i10, long j10) {
                return (R) this.f73036a.a(j10);
            }
        }

        private a() {
        }

        public static <R> c0<R> a(q0<? extends R> q0Var) {
            q0Var.getClass();
            return new C0744a(q0Var);
        }
    }

    R a(int i10, long j10);
}