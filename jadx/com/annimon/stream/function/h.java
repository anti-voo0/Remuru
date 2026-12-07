package com.annimon.stream.function;

/* JADX INFO: compiled from: Consumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface h<T> {

    /* JADX INFO: compiled from: Consumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Consumer.java */
        static class C0750a implements h<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f73049a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f73050b;

            C0750a(h hVar, h hVar2) {
                this.f73049a = hVar;
                this.f73050b = hVar2;
            }

            @Override // com.annimon.stream.function.h
            public void accept(T t10) {
                this.f73049a.accept(t10);
                this.f73050b.accept(t10);
            }
        }

        /* JADX INFO: compiled from: Consumer.java */
        static class b implements h<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f73051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f73052b;

            b(b1 b1Var, h hVar) {
                this.f73051a = b1Var;
                this.f73052b = hVar;
            }

            @Override // com.annimon.stream.function.h
            public void accept(T t10) {
                this.f73051a.getClass();
                try {
                    this.f73051a.accept(t10);
                } catch (Throwable unused) {
                    h hVar = this.f73052b;
                    if (hVar != null) {
                        hVar.accept(t10);
                    }
                }
            }
        }

        private a() {
        }

        public static <T> h<T> a(h<? super T> hVar, h<? super T> hVar2) {
            return new C0750a(hVar, hVar2);
        }

        public static <T> h<T> b(b1<? super T, Throwable> b1Var) {
            return new b(b1Var, null);
        }

        public static <T> h<T> c(b1<? super T, Throwable> b1Var, h<? super T> hVar) {
            return new b(b1Var, hVar);
        }
    }

    void accept(T t10);
}