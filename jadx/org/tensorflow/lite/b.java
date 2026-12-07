package org.tensorflow.lite;

import androidx.camera.camera2.internal.y4;

/* JADX INFO: compiled from: DataTypeUtils.java */
/* JADX INFO: loaded from: classes7.dex */
class b {

    /* JADX INFO: compiled from: DataTypeUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f117985a;

        static {
            int[] iArr = new int[org.tensorflow.lite.a.values().length];
            f117985a = iArr;
            try {
                iArr[org.tensorflow.lite.a.FLOAT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f117985a[org.tensorflow.lite.a.INT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f117985a[org.tensorflow.lite.a.INT16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f117985a[org.tensorflow.lite.a.INT8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f117985a[org.tensorflow.lite.a.UINT8.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f117985a[org.tensorflow.lite.a.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f117985a[org.tensorflow.lite.a.BOOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f117985a[org.tensorflow.lite.a.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private b() {
    }

    static org.tensorflow.lite.a a(int c10) {
        switch (c10) {
            case 1:
                return org.tensorflow.lite.a.FLOAT32;
            case 2:
                return org.tensorflow.lite.a.INT32;
            case 3:
                return org.tensorflow.lite.a.UINT8;
            case 4:
                return org.tensorflow.lite.a.INT64;
            case 5:
                return org.tensorflow.lite.a.STRING;
            case 6:
                return org.tensorflow.lite.a.BOOL;
            case 7:
                return org.tensorflow.lite.a.INT16;
            case 8:
            default:
                throw new IllegalArgumentException(y4.a("DataType error: DataType ", c10, " is not recognized in Java."));
            case 9:
                return org.tensorflow.lite.a.INT8;
        }
    }

    static String b(org.tensorflow.lite.a dataType) {
        switch (a.f117985a[dataType.ordinal()]) {
            case 1:
                return "float";
            case 2:
                return "int";
            case 3:
                return "short";
            case 4:
            case 5:
                return "byte";
            case 6:
                return "long";
            case 7:
                return "bool";
            case 8:
                return "string";
            default:
                throw new IllegalArgumentException("DataType error: DataType " + dataType + " is not supported yet");
        }
    }
}