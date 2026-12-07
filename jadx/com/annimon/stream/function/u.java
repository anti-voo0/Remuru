package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedDoubleFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface u<R> {

    /* JADX INFO: compiled from: IndexedDoubleFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedDoubleFunction.java */
        static class C0769a implements u<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k f73116a;

            C0769a(k kVar) {
                this.f73116a = kVar;
            }

            @Override // com.annimon.stream.function.u
            public R a(int i10, double d10) {
                return (R) this.f73116a.a(d10);
            }
        }

        private a() {
        }

        public static <R> u<R> a(k<? extends R> kVar) {
            kVar.getClass();
            return new C0769a(kVar);
        }
    }

    R a(int i10, double d10);
}