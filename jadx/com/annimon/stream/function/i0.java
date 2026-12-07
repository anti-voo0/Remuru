package com.annimon.stream.function;

/* JADX INFO: compiled from: IntFunction.java */
/* JADX INFO: loaded from: classes3.dex */
public interface i0<R> {

    /* JADX INFO: compiled from: IntFunction.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntFunction.java */
        static class C0752a implements i0<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i1 f73057a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f73058b;

            C0752a(i1 i1Var, Object obj) {
                this.f73057a = i1Var;
                this.f73058b = obj;
            }

            @Override // com.annimon.stream.function.i0
            public R apply(int i10) {
                try {
                    return (R) this.f73057a.apply(i10);
                } catch (Throwable unused) {
                    return (R) this.f73058b;
                }
            }
        }

        private a() {
        }

        public static <R> i0<R> a(i1<? extends R, Throwable> i1Var) {
            return new C0752a(i1Var, null);
        }

        public static <R> i0<R> b(i1<? extends R, Throwable> i1Var, R r10) {
            return new C0752a(i1Var, r10);
        }
    }

    R apply(int i10);
}