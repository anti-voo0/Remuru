package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface x<T, R> {

    /* JADX INFO: compiled from: IndexedFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedFunction.java */
        static class C0774a implements x<T, R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f73119a;

            C0774a(q qVar) {
                this.f73119a = qVar;
            }

            @Override // com.annimon.stream.function.x
            public R a(int i10, T t10) {
                return (R) this.f73119a.apply(t10);
            }
        }

        private a() {
        }

        public static <T, R> x<T, R> a(q<? super T, ? extends R> qVar) {
            qVar.getClass();
            return new C0774a(qVar);
        }
    }

    R a(int i10, T t10);
}