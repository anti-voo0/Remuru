package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedBiFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface r<T, U, R> {

    /* JADX INFO: compiled from: IndexedBiFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedBiFunction.java */
        static class C0764a implements r<T, U, R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f73097a;

            C0764a(b bVar) {
                this.f73097a = bVar;
            }

            @Override // com.annimon.stream.function.r
            public R a(int i10, T t10, U u10) {
                return (R) this.f73097a.apply(t10, u10);
            }
        }

        private a() {
        }

        public static <T, U, R> r<T, U, R> a(b<? super T, ? super U, ? extends R> bVar) {
            bVar.getClass();
            return new C0764a(bVar);
        }
    }

    R a(int i10, T t10, U u10);
}