package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedLongUnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e0 {

    /* JADX INFO: compiled from: IndexedLongUnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedLongUnaryOperator.java */
        static class C0747a implements e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v0 f73040a;

            C0747a(v0 v0Var) {
                this.f73040a = v0Var;
            }

            @Override // com.annimon.stream.function.e0
            public long a(int i10, long j10) {
                return this.f73040a.a(j10);
            }
        }

        private a() {
        }

        public static e0 a(v0 v0Var) {
            v0Var.getClass();
            return new C0747a(v0Var);
        }
    }

    long a(int i10, long j10);
}