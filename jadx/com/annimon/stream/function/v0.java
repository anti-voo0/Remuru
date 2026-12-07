package com.annimon.stream.function;

/* JADX INFO: compiled from: LongUnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface v0 {

    /* JADX INFO: compiled from: LongUnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongUnaryOperator.java */
        static class C0771a implements v0 {
            C0771a() {
            }

            @Override // com.annimon.stream.function.v0
            public long a(long j10) {
                return j10;
            }
        }

        private a() {
        }

        public static v0 a() {
            return new C0771a();
        }
    }

    long a(long j10);
}