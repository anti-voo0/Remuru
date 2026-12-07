package com.annimon.stream.function;

/* JADX INFO: compiled from: IntUnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface n0 {

    /* JADX INFO: compiled from: IntUnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntUnaryOperator.java */
        static class C0759a implements n0 {
            C0759a() {
            }

            @Override // com.annimon.stream.function.n0
            public int applyAsInt(int i10) {
                return i10;
            }
        }

        private a() {
        }

        public static n0 a() {
            return new C0759a();
        }
    }

    int applyAsInt(int i10);
}