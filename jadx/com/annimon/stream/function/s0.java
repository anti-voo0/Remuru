package com.annimon.stream.function;

/* JADX INFO: compiled from: LongSupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public interface s0 {

    /* JADX INFO: compiled from: LongSupplier.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.s0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongSupplier.java */
        static class C0767a implements s0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o1 f73110a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f73111b;

            C0767a(o1 o1Var, long j10) {
                this.f73110a = o1Var;
                this.f73111b = j10;
            }

            @Override // com.annimon.stream.function.s0
            public long a() {
                try {
                    return this.f73110a.a();
                } catch (Throwable unused) {
                    return this.f73111b;
                }
            }
        }

        private a() {
        }

        public static s0 a(o1<Throwable> o1Var) {
            return new C0767a(o1Var, 0L);
        }

        public static s0 b(o1<Throwable> o1Var, long j10) {
            return new C0767a(o1Var, j10);
        }
    }

    long a();
}