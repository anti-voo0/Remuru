package com.google.common.base;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class j0 {
    private j0() {
    }

    public static void A(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32, @tb.a Object p42) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, p22, p32, p42));
        }
    }

    public static void A0(boolean expression, String errorMessageTemplate, @tb.a Object p12, long p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, Long.valueOf(p22)));
        }
    }

    public static void B(boolean expression, String errorMessageTemplate, @tb.a Object... errorMessageArgs) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, errorMessageArgs));
        }
    }

    public static void B0(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, p22));
        }
    }

    @y5.a
    public static int C(int index, int size) {
        D(index, size, "index");
        return index;
    }

    public static void C0(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, p22, p32));
        }
    }

    @y5.a
    public static int D(int index, int size, String desc) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(a(index, size, desc));
        }
        return index;
    }

    public static void D0(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32, @tb.a Object p42) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, p22, p32, p42));
        }
    }

    @y5.a
    public static <T> T E(@tb.a T reference) {
        reference.getClass();
        return reference;
    }

    public static void E0(boolean expression, @tb.a String errorMessageTemplate, @tb.a Object... errorMessageArgs) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, errorMessageArgs));
        }
    }

    @y5.a
    public static <T> T F(@tb.a T reference, @tb.a Object errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(String.valueOf(errorMessage));
    }

    @y5.a
    public static <T> T G(@tb.a T reference, String errorMessageTemplate, char p12) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Character.valueOf(p12)));
    }

    @y5.a
    public static <T> T H(@tb.a T reference, String errorMessageTemplate, char p12, char p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Character.valueOf(p12), Character.valueOf(p22)));
    }

    @y5.a
    public static <T> T I(@tb.a T reference, String errorMessageTemplate, char p12, int p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Character.valueOf(p12), Integer.valueOf(p22)));
    }

    @y5.a
    public static <T> T J(@tb.a T reference, String errorMessageTemplate, char p12, long p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Character.valueOf(p12), Long.valueOf(p22)));
    }

    @y5.a
    public static <T> T K(@tb.a T reference, String errorMessageTemplate, char p12, @tb.a Object p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Character.valueOf(p12), p22));
    }

    @y5.a
    public static <T> T L(@tb.a T reference, String errorMessageTemplate, int p12) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Integer.valueOf(p12)));
    }

    @y5.a
    public static <T> T M(@tb.a T reference, String errorMessageTemplate, int p12, char p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Character.valueOf(p22)));
    }

    @y5.a
    public static <T> T N(@tb.a T reference, String errorMessageTemplate, int p12, int p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Integer.valueOf(p22)));
    }

    @y5.a
    public static <T> T O(@tb.a T reference, String errorMessageTemplate, int p12, long p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Long.valueOf(p22)));
    }

    @y5.a
    public static <T> T P(@tb.a T reference, String errorMessageTemplate, int p12, @tb.a Object p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Integer.valueOf(p12), p22));
    }

    @y5.a
    public static <T> T Q(@tb.a T reference, String errorMessageTemplate, long p12) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Long.valueOf(p12)));
    }

    @y5.a
    public static <T> T R(@tb.a T reference, String errorMessageTemplate, long p12, char p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Long.valueOf(p12), Character.valueOf(p22)));
    }

    @y5.a
    public static <T> T S(@tb.a T reference, String errorMessageTemplate, long p12, int p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Long.valueOf(p12), Integer.valueOf(p22)));
    }

    @y5.a
    public static <T> T T(@tb.a T reference, String errorMessageTemplate, long p12, long p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Long.valueOf(p12), Long.valueOf(p22)));
    }

    @y5.a
    public static <T> T U(@tb.a T reference, String errorMessageTemplate, long p12, @tb.a Object p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, Long.valueOf(p12), p22));
    }

    @y5.a
    public static <T> T V(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12));
    }

    @y5.a
    public static <T> T W(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, char p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, Character.valueOf(p22)));
    }

    @y5.a
    public static <T> T X(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, int p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, Integer.valueOf(p22)));
    }

    @y5.a
    public static <T> T Y(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, long p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, Long.valueOf(p22)));
    }

    @y5.a
    public static <T> T Z(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, p22));
    }

    private static String a(int index, int size, String desc) {
        if (index < 0) {
            return r0.e("%s (%s) must not be negative", desc, Integer.valueOf(index));
        }
        if (size >= 0) {
            return r0.e("%s (%s) must be less than size (%s)", desc, Integer.valueOf(index), Integer.valueOf(size));
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("negative size: ", size));
    }

    @y5.a
    public static <T> T a0(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, p22, p32));
    }

    private static String b(int index, int size, String desc) {
        if (index < 0) {
            return r0.e("%s (%s) must not be negative", desc, Integer.valueOf(index));
        }
        if (size >= 0) {
            return r0.e("%s (%s) must not be greater than size (%s)", desc, Integer.valueOf(index), Integer.valueOf(size));
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("negative size: ", size));
    }

    @y5.a
    public static <T> T b0(@tb.a T reference, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32, @tb.a Object p42) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, p12, p22, p32, p42));
    }

    private static String c(int start, int end, int size) {
        return (start < 0 || start > size) ? b(start, size, "start index") : (end < 0 || end > size) ? b(end, size, "end index") : r0.e("end index (%s) must not be less than start index (%s)", Integer.valueOf(end), Integer.valueOf(start));
    }

    @y5.a
    public static <T> T c0(@tb.a T reference, String errorMessageTemplate, @tb.a Object... errorMessageArgs) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(r0.e(errorMessageTemplate, errorMessageArgs));
    }

    public static void d(boolean expression) {
        if (!expression) {
            throw new IllegalArgumentException();
        }
    }

    @y5.a
    public static int d0(int index, int size) {
        e0(index, size, "index");
        return index;
    }

    public static void e(boolean expression, @tb.a Object errorMessage) {
        if (!expression) {
            throw new IllegalArgumentException(String.valueOf(errorMessage));
        }
    }

    @y5.a
    public static int e0(int index, int size, String desc) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(b(index, size, desc));
        }
        return index;
    }

    public static void f(boolean expression, String errorMessageTemplate, char p12) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Character.valueOf(p12)));
        }
    }

    public static void f0(int start, int end, int size) {
        if (start < 0 || end < start || end > size) {
            throw new IndexOutOfBoundsException(c(start, end, size));
        }
    }

    public static void g(boolean expression, String errorMessageTemplate, char p12, char p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Character.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void g0(boolean expression) {
        if (!expression) {
            throw new IllegalStateException();
        }
    }

    public static void h(boolean expression, String errorMessageTemplate, char p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Character.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void h0(boolean expression, @tb.a Object errorMessage) {
        if (!expression) {
            throw new IllegalStateException(String.valueOf(errorMessage));
        }
    }

    public static void i(boolean expression, String errorMessageTemplate, char p12, long p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Character.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void i0(boolean expression, String errorMessageTemplate, char p12) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Character.valueOf(p12)));
        }
    }

    public static void j(boolean expression, String errorMessageTemplate, char p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Character.valueOf(p12), p22));
        }
    }

    public static void j0(boolean expression, String errorMessageTemplate, char p12, char p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Character.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void k(boolean expression, String errorMessageTemplate, int p12) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Integer.valueOf(p12)));
        }
    }

    public static void k0(boolean expression, String errorMessageTemplate, char p12, int p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Character.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void l(boolean expression, String errorMessageTemplate, int p12, char p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void l0(boolean expression, String errorMessageTemplate, char p12, long p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Character.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void m(boolean expression, String errorMessageTemplate, int p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void m0(boolean expression, String errorMessageTemplate, char p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Character.valueOf(p12), p22));
        }
    }

    public static void n(boolean expression, String errorMessageTemplate, int p12, long p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void n0(boolean expression, String errorMessageTemplate, int p12) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Integer.valueOf(p12)));
        }
    }

    public static void o(boolean expression, String errorMessageTemplate, int p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Integer.valueOf(p12), p22));
        }
    }

    public static void o0(boolean expression, String errorMessageTemplate, int p12, char p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void p(boolean expression, String errorMessageTemplate, long p12) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Long.valueOf(p12)));
        }
    }

    public static void p0(boolean expression, String errorMessageTemplate, int p12, int p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void q(boolean expression, String errorMessageTemplate, long p12, char p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Long.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void q0(boolean expression, String errorMessageTemplate, int p12, long p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void r(boolean expression, String errorMessageTemplate, long p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Long.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void r0(boolean expression, String errorMessageTemplate, int p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Integer.valueOf(p12), p22));
        }
    }

    public static void s(boolean expression, String errorMessageTemplate, long p12, long p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Long.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void s0(boolean expression, String errorMessageTemplate, long p12) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Long.valueOf(p12)));
        }
    }

    public static void t(boolean expression, String errorMessageTemplate, long p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, Long.valueOf(p12), p22));
        }
    }

    public static void t0(boolean expression, String errorMessageTemplate, long p12, char p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Long.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void u(boolean expression, String errorMessageTemplate, @tb.a Object p12) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12));
        }
    }

    public static void u0(boolean expression, String errorMessageTemplate, long p12, int p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Long.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void v(boolean expression, String errorMessageTemplate, @tb.a Object p12, char p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, Character.valueOf(p22)));
        }
    }

    public static void v0(boolean expression, String errorMessageTemplate, long p12, long p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Long.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void w(boolean expression, String errorMessageTemplate, @tb.a Object p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, Integer.valueOf(p22)));
        }
    }

    public static void w0(boolean expression, String errorMessageTemplate, long p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, Long.valueOf(p12), p22));
        }
    }

    public static void x(boolean expression, String errorMessageTemplate, @tb.a Object p12, long p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, Long.valueOf(p22)));
        }
    }

    public static void x0(boolean expression, String errorMessageTemplate, @tb.a Object p12) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12));
        }
    }

    public static void y(boolean expression, @tb.a String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, p22));
        }
    }

    public static void y0(boolean expression, String errorMessageTemplate, @tb.a Object p12, char p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, Character.valueOf(p22)));
        }
    }

    public static void z(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32) {
        if (!expression) {
            throw new IllegalArgumentException(r0.e(errorMessageTemplate, p12, p22, p32));
        }
    }

    public static void z0(boolean expression, String errorMessageTemplate, @tb.a Object p12, int p22) {
        if (!expression) {
            throw new IllegalStateException(r0.e(errorMessageTemplate, p12, Integer.valueOf(p22)));
        }
    }
}