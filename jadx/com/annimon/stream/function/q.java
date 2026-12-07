package com.annimon.stream.function;

/* JADX INFO: compiled from: Function.java */
/* JADX INFO: loaded from: classes3.dex */
public interface q<T, R> {

    /* JADX INFO: compiled from: Function.java */
    public static class a {

        /* JADX INFO: Add missing generic type declarations: [V] */
        /* JADX INFO: renamed from: com.annimon.stream.function.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Function.java */
        static class C0762a<V> implements q<T, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f73091a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f73092b;

            C0762a(q qVar, q qVar2) {
                this.f73091a = qVar;
                this.f73092b = qVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.annimon.stream.function.q
            public V apply(T t10) {
                return (V) this.f73091a.apply(this.f73092b.apply(t10));
            }
        }

        /* JADX INFO: compiled from: Function.java */
        static class b implements q<T, R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g1 f73093a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f73094b;

            b(g1 g1Var, Object obj) {
                this.f73093a = g1Var;
                this.f73094b = obj;
            }

            @Override // com.annimon.stream.function.q
            public R apply(T t10) {
                try {
                    return (R) this.f73093a.apply(t10);
                } catch (Throwable unused) {
                    return (R) this.f73094b;
                }
            }
        }

        private a() {
        }

        public static <T, R, V> q<T, V> a(q<? super T, ? extends R> qVar, q<? super R, ? extends V> qVar2) {
            return new C0762a(qVar2, qVar);
        }

        public static <V, T, R> q<V, R> b(q<? super T, ? extends R> qVar, q<? super V, ? extends T> qVar2) {
            return new C0762a(qVar, qVar2);
        }

        public static <T, R> q<T, R> c(g1<? super T, ? extends R, Throwable> g1Var) {
            return new b(g1Var, null);
        }

        public static <T, R> q<T, R> d(g1<? super T, ? extends R, Throwable> g1Var, R r10) {
            return new b(g1Var, r10);
        }
    }

    R apply(T t10);
}