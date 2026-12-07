package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedDoubleUnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface w {

    /* JADX INFO: compiled from: IndexedDoubleUnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedDoubleUnaryOperator.java */
        static class C0773a implements w {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p f73118a;

            C0773a(p pVar) {
                this.f73118a = pVar;
            }

            @Override // com.annimon.stream.function.w
            public double a(int i10, double d10) {
                return this.f73118a.applyAsDouble(d10);
            }
        }

        private a() {
        }

        public static w a(p pVar) {
            pVar.getClass();
            return new C0773a(pVar);
        }
    }

    double a(int i10, double d10);
}