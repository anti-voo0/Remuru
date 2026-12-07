package com.annimon.stream.function;

/* JADX INFO: compiled from: UnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface v1<T> extends q<T, T> {

    /* JADX INFO: compiled from: UnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.v1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UnaryOperator.java */
        static class C0772a implements v1<T> {
            C0772a() {
            }

            @Override // com.annimon.stream.function.q
            public T apply(T t10) {
                return t10;
            }
        }

        private a() {
        }

        public static <T> v1<T> a() {
            return new C0772a();
        }
    }
}