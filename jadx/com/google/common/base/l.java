package com.google.common.base;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Enums.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@k
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.common.annotations.c
    private static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> f81910a = new WeakHashMap();

    /* JADX INFO: compiled from: Enums.java */
    @com.google.common.annotations.c
    private static final class a<T extends Enum<T>> extends i<String, T> implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f81911d = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<T> f81912c;

        a(Class<T> enumClass) {
            enumClass.getClass();
            this.f81912c = enumClass;
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof a) {
                return this.f81912c.equals(((a) object).f81912c);
            }
            return false;
        }

        @Override // com.google.common.base.i
        protected String h(Object enumValue) {
            return ((Enum) enumValue).name();
        }

        public int hashCode() {
            return this.f81912c.hashCode();
        }

        @Override // com.google.common.base.i
        protected Object i(String value) {
            return Enum.valueOf(this.f81912c, value);
        }

        protected String o(T enumValue) {
            return enumValue.name();
        }

        protected T p(String str) {
            return (T) Enum.valueOf(this.f81912c, str);
        }

        public String toString() {
            return "Enums.stringConverter(" + this.f81912c.getName() + ".class)";
        }
    }

    private l() {
    }

    @com.google.common.annotations.c
    static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> a(Class<T> enumClass) {
        Map<String, WeakReference<? extends Enum<?>>> mapD;
        Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> map = f81910a;
        synchronized (map) {
            try {
                mapD = map.get(enumClass);
                if (mapD == null) {
                    mapD = d(enumClass);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapD;
    }

    @com.google.common.annotations.c
    public static Field b(Enum<?> enumValue) {
        try {
            return enumValue.getDeclaringClass().getDeclaredField(enumValue.name());
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    public static <T extends Enum<T>> e0<T> c(Class<T> enumClass, String value) {
        enumClass.getClass();
        value.getClass();
        return i0.d(enumClass, value);
    }

    @com.google.common.annotations.c
    private static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> d(Class<T> enumClass) {
        HashMap map = new HashMap();
        for (Enum r22 : EnumSet.allOf(enumClass)) {
            map.put(r22.name(), new WeakReference(r22));
        }
        f81910a.put(enumClass, map);
        return map;
    }

    @com.google.common.annotations.c
    public static <T extends Enum<T>> i<String, T> e(Class<T> enumClass) {
        return new a(enumClass);
    }
}