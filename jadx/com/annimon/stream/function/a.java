package com.annimon.stream.function;

/* JADX INFO: compiled from: BiConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a<T, U> {

    /* JADX INFO: renamed from: com.annimon.stream.function.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BiConsumer.java */
    public static class C0736a {

        /* JADX INFO: renamed from: com.annimon.stream.function.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BiConsumer.java */
        static class C0737a implements a<T, U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f73022a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f73023b;

            C0737a(a aVar, a aVar2) {
                this.f73022a = aVar;
                this.f73023b = aVar2;
            }

            @Override // com.annimon.stream.function.a
            public void accept(T t10, U u10) {
                this.f73022a.accept(t10, u10);
                this.f73023b.accept(t10, u10);
            }
        }

        private C0736a() {
        }

        public static <T, U> a<T, U> a(a<? super T, ? super U> aVar, a<? super T, ? super U> aVar2) {
            return new C0737a(aVar, aVar2);
        }
    }

    void accept(T t10, U u10);
}