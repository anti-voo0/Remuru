package org.tensorflow.lite;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Tensor.java */
/* JADX INFO: loaded from: classes7.dex */
public interface l {

    /* JADX INFO: compiled from: Tensor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f117999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118000b;

        public a(final float scale, final int zeroPoint) {
            this.f117999a = scale;
            this.f118000b = zeroPoint;
        }

        public float a() {
            return this.f117999a;
        }

        public int b() {
            return this.f118000b;
        }
    }

    ByteBuffer a();

    int[] b();

    int c();

    org.tensorflow.lite.a d();

    int e();

    a f();

    int g();

    int[] h();

    int index();

    String name();
}