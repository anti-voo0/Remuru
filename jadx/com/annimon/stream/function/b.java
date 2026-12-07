package com.annimon.stream.function;

/* JADX INFO: compiled from: BiFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b<T, U, R> {

    /* JADX INFO: compiled from: BiFunction.java */
    public static class a {

        /* JADX INFO: Add missing generic type declarations: [V] */
        /* JADX INFO: renamed from: com.annimon.stream.function.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BiFunction.java */
        static class C0740a<V> implements b<T, U, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f73027a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f73028b;

            C0740a(q qVar, b bVar) {
                this.f73027a = qVar;
                this.f73028b = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.annimon.stream.function.b
            public V apply(T t10, U u10) {
                return (V) this.f73027a.apply(this.f73028b.apply(t10, u10));
            }
        }

        /* JADX INFO: renamed from: com.annimon.stream.function.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BiFunction.java */
        static class C0741b implements b<U, T, R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f73029a;

            C0741b(b bVar) {
                this.f73029a = bVar;
            }

            @Override // com.annimon.stream.function.b
            public R apply(U u10, T t10) {
                return (R) this.f73029a.apply(t10, u10);
            }
        }

        private a() {
        }

        public static <T, U, R, V> b<T, U, V> a(b<? super T, ? super U, ? extends R> bVar, q<? super R, ? extends V> qVar) {
            return new C0740a(qVar, bVar);
        }

        public static <T, U, R> b<U, T, R> b(b<? super T, ? super U, ? extends R> bVar) {
            bVar.getClass();
            return new C0741b(bVar);
        }
    }

    R apply(T t10, U u10);
}