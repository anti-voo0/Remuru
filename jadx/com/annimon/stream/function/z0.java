package com.annimon.stream.function;

import java.util.Arrays;

/* JADX INFO: compiled from: Predicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface z0<T> {

    /* JADX INFO: compiled from: Predicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.z0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Predicate.java */
        static class C0777a implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73125a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z0 f73126b;

            C0777a(z0 z0Var, z0 z0Var2) {
                this.f73125a = z0Var;
                this.f73126b = z0Var2;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                return this.f73125a.test(t10) && this.f73126b.test(t10);
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class b implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73127a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z0 f73128b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z0[] f73129c;

            b(z0 z0Var, z0 z0Var2, z0[] z0VarArr) {
                this.f73127a = z0Var;
                this.f73128b = z0Var2;
                this.f73129c = z0VarArr;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                if (!this.f73127a.test(t10) || !this.f73128b.test(t10)) {
                    return false;
                }
                for (z0 z0Var : this.f73129c) {
                    if (!z0Var.test(t10)) {
                        return false;
                    }
                }
                return true;
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class c implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z0 f73131b;

            c(z0 z0Var, z0 z0Var2) {
                this.f73130a = z0Var;
                this.f73131b = z0Var2;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                return this.f73130a.test(t10) || this.f73131b.test(t10);
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class d implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73132a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z0 f73133b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z0[] f73134c;

            d(z0 z0Var, z0 z0Var2, z0[] z0VarArr) {
                this.f73132a = z0Var;
                this.f73133b = z0Var2;
                this.f73134c = z0VarArr;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                if (this.f73132a.test(t10) || this.f73133b.test(t10)) {
                    return true;
                }
                for (z0 z0Var : this.f73134c) {
                    if (z0Var.test(t10)) {
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class e implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73135a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z0 f73136b;

            e(z0 z0Var, z0 z0Var2) {
                this.f73135a = z0Var;
                this.f73136b = z0Var2;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                return this.f73136b.test(t10) ^ this.f73135a.test(t10);
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class f implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z0 f73137a;

            f(z0 z0Var) {
                this.f73137a = z0Var;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                return !this.f73137a.test(t10);
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class g implements z0<T> {
            g() {
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                return t10 != null;
            }
        }

        /* JADX INFO: compiled from: Predicate.java */
        static class h implements z0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p1 f73138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f73139b;

            h(p1 p1Var, boolean z10) {
                this.f73138a = p1Var;
                this.f73139b = z10;
            }

            @Override // com.annimon.stream.function.z0
            public boolean test(T t10) {
                try {
                    return this.f73138a.test(t10);
                } catch (Throwable unused) {
                    return this.f73139b;
                }
            }
        }

        private a() {
        }

        public static <T> z0<T> a(z0<? super T> z0Var, z0<? super T> z0Var2) {
            return new C0777a(z0Var, z0Var2);
        }

        public static <T> z0<T> b(z0<? super T> z0Var, z0<? super T> z0Var2, z0<? super T>... z0VarArr) {
            z0Var.getClass();
            z0Var2.getClass();
            z0VarArr.getClass();
            com.annimon.stream.i.m(Arrays.asList(z0VarArr));
            return new b(z0Var, z0Var2, z0VarArr);
        }

        public static <T> z0<T> c(z0<? super T> z0Var) {
            return new f(z0Var);
        }

        public static <T> z0<T> d() {
            return new g();
        }

        public static <T> z0<T> e(z0<? super T> z0Var, z0<? super T> z0Var2) {
            return new c(z0Var, z0Var2);
        }

        public static <T> z0<T> f(z0<? super T> z0Var, z0<? super T> z0Var2, z0<? super T>... z0VarArr) {
            z0Var.getClass();
            z0Var2.getClass();
            z0VarArr.getClass();
            com.annimon.stream.i.m(Arrays.asList(z0VarArr));
            return new d(z0Var, z0Var2, z0VarArr);
        }

        public static <T> z0<T> g(p1<? super T, Throwable> p1Var) {
            return new h(p1Var, false);
        }

        public static <T> z0<T> h(p1<? super T, Throwable> p1Var, boolean z10) {
            return new h(p1Var, z10);
        }

        public static <T> z0<T> i(z0<? super T> z0Var, z0<? super T> z0Var2) {
            return new e(z0Var, z0Var2);
        }
    }

    boolean test(T t10);
}