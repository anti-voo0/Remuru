package com.annimon.stream.function;

import java.util.Comparator;

/* JADX INFO: compiled from: BinaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c<T> extends b<T, T, T> {

    /* JADX INFO: compiled from: BinaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryOperator.java */
        static class C0743a implements c<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Comparator f73034a;

            C0743a(Comparator comparator) {
                this.f73034a = comparator;
            }

            @Override // com.annimon.stream.function.b
            public T apply(T t10, T t11) {
                return this.f73034a.compare(t10, t11) <= 0 ? t10 : t11;
            }
        }

        /* JADX INFO: compiled from: BinaryOperator.java */
        static class b implements c<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Comparator f73035a;

            b(Comparator comparator) {
                this.f73035a = comparator;
            }

            @Override // com.annimon.stream.function.b
            public T apply(T t10, T t11) {
                return this.f73035a.compare(t10, t11) >= 0 ? t10 : t11;
            }
        }

        private a() {
        }

        public static <T> c<T> a(Comparator<? super T> comparator) {
            comparator.getClass();
            return new b(comparator);
        }

        public static <T> c<T> b(Comparator<? super T> comparator) {
            comparator.getClass();
            return new C0743a(comparator);
        }
    }
}