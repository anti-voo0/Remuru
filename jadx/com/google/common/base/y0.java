package com.google.common.base;

/* JADX INFO: compiled from: Verify.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class y0 {
    private y0() {
    }

    public static void a(boolean expression) {
        if (!expression) {
            throw new VerifyException();
        }
    }

    public static void b(boolean expression, String errorMessageTemplate, char p12) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Character.valueOf(p12)));
        }
    }

    public static void c(boolean expression, String errorMessageTemplate, char p12, char p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Character.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void d(boolean expression, String errorMessageTemplate, char p12, int p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Character.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void e(boolean expression, String errorMessageTemplate, char p12, long p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Character.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void f(boolean expression, String errorMessageTemplate, char p12, @tb.a Object p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Character.valueOf(p12), p22));
        }
    }

    public static void g(boolean expression, String errorMessageTemplate, int p12) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Integer.valueOf(p12)));
        }
    }

    public static void h(boolean expression, String errorMessageTemplate, int p12, char p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void i(boolean expression, String errorMessageTemplate, int p12, int p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void j(boolean expression, String errorMessageTemplate, int p12, long p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Integer.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void k(boolean expression, String errorMessageTemplate, int p12, @tb.a Object p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Integer.valueOf(p12), p22));
        }
    }

    public static void l(boolean expression, String errorMessageTemplate, long p12) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Long.valueOf(p12)));
        }
    }

    public static void m(boolean expression, String errorMessageTemplate, long p12, char p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Long.valueOf(p12), Character.valueOf(p22)));
        }
    }

    public static void n(boolean expression, String errorMessageTemplate, long p12, int p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Long.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void o(boolean expression, String errorMessageTemplate, long p12, long p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Long.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void p(boolean expression, String errorMessageTemplate, long p12, @tb.a Object p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, Long.valueOf(p12), p22));
        }
    }

    public static void q(boolean expression, String errorMessageTemplate, @tb.a Object p12) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12));
        }
    }

    public static void r(boolean expression, String errorMessageTemplate, @tb.a Object p12, char p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, Character.valueOf(p22)));
        }
    }

    public static void s(boolean expression, String errorMessageTemplate, @tb.a Object p12, int p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, Integer.valueOf(p22)));
        }
    }

    public static void t(boolean expression, String errorMessageTemplate, @tb.a Object p12, long p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, Long.valueOf(p22)));
        }
    }

    public static void u(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, p22));
        }
    }

    public static void v(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, p22, p32));
        }
    }

    public static void w(boolean expression, String errorMessageTemplate, @tb.a Object p12, @tb.a Object p22, @tb.a Object p32, @tb.a Object p42) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, p12, p22, p32, p42));
        }
    }

    public static void x(boolean expression, String errorMessageTemplate, @tb.a Object... errorMessageArgs) {
        if (!expression) {
            throw new VerifyException(r0.e(errorMessageTemplate, errorMessageArgs));
        }
    }

    @y5.a
    public static <T> T y(@tb.a T reference) {
        z(reference, "expected a non-null reference", new Object[0]);
        return reference;
    }

    @y5.a
    public static <T> T z(@tb.a T reference, String errorMessageTemplate, @tb.a Object... errorMessageArgs) {
        if (reference != null) {
            return reference;
        }
        throw new VerifyException(r0.e(errorMessageTemplate, errorMessageArgs));
    }
}