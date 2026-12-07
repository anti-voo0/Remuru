package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import okio.h1;

/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static w f45574a;

    /* JADX INFO: compiled from: Utf8.java */
    static class a {
        a() {
        }

        static void a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws IllegalArgumentException {
            if (!f(b11)) {
                if ((((b11 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && !f(b12) && !f(b13)) {
                    int i11 = ((b10 & 7) << 18) | ((b11 & h1.f115764a) << 12) | ((b12 & h1.f115764a) << 6) | (b13 & h1.f115764a);
                    cArr[i10] = e(i11);
                    cArr[i10 + 1] = j(i11);
                    return;
                }
            }
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        static void b(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        static void c(byte b10, byte b11, byte b12, char[] cArr, int i10) throws IllegalArgumentException {
            if (f(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || f(b12)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i10] = (char) (((b10 & com.google.common.base.c.f81826q) << 12) | ((b11 & h1.f115764a) << 6) | (b12 & h1.f115764a));
        }

        static void d(byte b10, byte b11, char[] cArr, int i10) throws IllegalArgumentException {
            if (b10 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (f(b11)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i10] = (char) (((b10 & com.google.common.base.c.I) << 6) | (b11 & h1.f115764a));
        }

        private static char e(int i10) {
            return (char) ((i10 >>> 10) + h1.f115767d);
        }

        private static boolean f(byte b10) {
            return b10 > -65;
        }

        static boolean g(byte b10) {
            return b10 >= 0;
        }

        static boolean h(byte b10) {
            return b10 < -16;
        }

        static boolean i(byte b10) {
            return b10 < -32;
        }

        private static char j(int i10) {
            return (char) ((i10 & 1023) + h1.f115768e);
        }

        private static int k(byte b10) {
            return b10 & h1.f115764a;
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static class b extends IllegalArgumentException {
        b(int i10, int i11) {
            super(androidx.compose.foundation.text.input.j.a("Unpaired surrogate at index ", i10, " of ", i11));
        }
    }

    public static w d() {
        if (f45574a == null) {
            f45574a = new z();
        }
        return f45574a;
    }

    public static void e(w wVar) {
        f45574a = wVar;
    }

    public abstract String a(ByteBuffer byteBuffer, int i10, int i11);

    public abstract void b(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int c(CharSequence charSequence);
}