package com.annimon.stream.function;

/* JADX INFO: compiled from: DoubleUnaryOperator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface p {

    /* JADX INFO: compiled from: DoubleUnaryOperator.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleUnaryOperator.java */
        static class C0760a implements p {
            C0760a() {
            }

            @Override // com.annimon.stream.function.p
            public double applyAsDouble(double d10) {
                return d10;
            }
        }

        private a() {
        }

        public static p a() {
            return new C0760a();
        }
    }

    double applyAsDouble(double d10);
}