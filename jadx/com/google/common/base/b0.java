package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public final class b0 {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f81802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0848b f81803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0848b f81804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f81805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f81806e;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a extends C0848b {
            private a() {
            }

            a(a aVar) {
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.b0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        static class C0848b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @tb.a
            String f81807a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @tb.a
            Object f81808b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @tb.a
            C0848b f81809c;

            C0848b() {
            }
        }

        private C0848b h() {
            C0848b c0848b = new C0848b();
            this.f81804c.f81809c = c0848b;
            this.f81804c = c0848b;
            return c0848b;
        }

        @y5.a
        private b i(@tb.a Object value) {
            h().f81808b = value;
            return this;
        }

        @y5.a
        private b j(String name, @tb.a Object value) {
            C0848b c0848bH = h();
            c0848bH.f81808b = value;
            name.getClass();
            c0848bH.f81807a = name;
            return this;
        }

        private a k() {
            a aVar = new a();
            this.f81804c.f81809c = aVar;
            this.f81804c = aVar;
            return aVar;
        }

        @y5.a
        private b l(Object value) {
            k().f81808b = value;
            return this;
        }

        @y5.a
        private b m(String name, Object value) {
            a aVarK = k();
            aVarK.f81808b = value;
            name.getClass();
            aVarK.f81807a = name;
            return this;
        }

        private static boolean u(Object value) {
            if (value instanceof CharSequence) {
                if (((CharSequence) value).length() != 0) {
                    return false;
                }
            } else {
                if (value instanceof Collection) {
                    return ((Collection) value).isEmpty();
                }
                if (value instanceof Map) {
                    return ((Map) value).isEmpty();
                }
                if (value instanceof e0) {
                    return !((e0) value).e();
                }
                if (!value.getClass().isArray() || Array.getLength(value) != 0) {
                    return false;
                }
            }
            return true;
        }

        @y5.a
        public b a(String name, char value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b b(String name, double value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b c(String name, float value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b d(String name, int value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b e(String name, long value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b f(String name, @tb.a Object value) {
            j(name, value);
            return this;
        }

        @y5.a
        public b g(String name, boolean value) {
            m(name, String.valueOf(value));
            return this;
        }

        @y5.a
        public b n(char value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        @y5.a
        public b o(double value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        @y5.a
        public b p(float value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        @y5.a
        public b q(int value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        @y5.a
        public b r(long value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        @y5.a
        public b s(@tb.a Object value) {
            h().f81808b = value;
            return this;
        }

        @y5.a
        public b t(boolean value) {
            k().f81808b = String.valueOf(value);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            boolean z10 = this.f81805d;
            boolean z11 = this.f81806e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f81802a);
            sb2.append('{');
            String str = "";
            for (C0848b c0848b = this.f81803b.f81809c; c0848b != null; c0848b = c0848b.f81809c) {
                Object obj = c0848b.f81808b;
                if (c0848b instanceof a) {
                    sb2.append(str);
                    String str2 = c0848b.f81807a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append(org.objectweb.asm.signature.b.f117579d);
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                } else if (obj == null) {
                    if (!z10) {
                    }
                } else if (!z11 || !u(obj)) {
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        @y5.a
        public b v() {
            this.f81805d = true;
            return this;
        }

        private b(String className) {
            C0848b c0848b = new C0848b();
            this.f81803b = c0848b;
            this.f81804c = c0848b;
            this.f81805d = false;
            this.f81806e = false;
            className.getClass();
            this.f81802a = className;
        }
    }

    private b0() {
    }

    public static <T> T a(@tb.a T first, @tb.a T second) {
        if (first != null) {
            return first;
        }
        if (second != null) {
            return second;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Class<?> clazz) {
        return new b(clazz.getSimpleName());
    }

    public static b c(Object self) {
        return new b(self.getClass().getSimpleName());
    }

    public static b d(String className) {
        return new b(className);
    }
}