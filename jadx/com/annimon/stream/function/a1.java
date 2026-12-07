package com.annimon.stream.function;

/* JADX INFO: compiled from: Supplier.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a1<T> {

    /* JADX INFO: compiled from: Supplier.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.a1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Supplier.java */
        static class C0739a implements a1<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q1 f73025a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f73026b;

            C0739a(q1 q1Var, Object obj) {
                this.f73025a = q1Var;
                this.f73026b = obj;
            }

            @Override // com.annimon.stream.function.a1
            public T get() {
                try {
                    return (T) this.f73025a.get();
                } catch (Throwable unused) {
                    return (T) this.f73026b;
                }
            }
        }

        private a() {
        }

        public static <T> a1<T> a(q1<? extends T, Throwable> q1Var) {
            return new C0739a(q1Var, null);
        }

        public static <T> a1<T> b(q1<? extends T, Throwable> q1Var, T t10) {
            return new C0739a(q1Var, t10);
        }
    }

    T get();
}