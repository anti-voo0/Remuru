package net.minidev.asm;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: DynamicClassLoader.java */
/* JADX INFO: loaded from: classes7.dex */
class i extends ClassLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f112342a = d.class.getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f112343b;

    static {
        Class cls = Integer.TYPE;
        f112343b = new Class[]{String.class, byte[].class, cls, cls};
    }

    i(ClassLoader classLoader) {
        super(classLoader);
    }

    public static <T> T b(Class<? extends T> cls, String str, byte[] bArr) throws IllegalAccessException, InstantiationException {
        return (T) c(cls, str, bArr).newInstance();
    }

    public static <T> Class<T> c(Class<? extends T> cls, String str, byte[] bArr) {
        return (Class<T>) new i(cls.getClassLoader()).a(str, bArr);
    }

    Class<?> a(String str, byte[] bArr) throws ClassFormatError {
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", f112343b);
            declaredMethod.setAccessible(true);
            return (Class) declaredMethod.invoke(getParent(), str, bArr, 0, Integer.valueOf(bArr.length));
        } catch (Exception unused) {
            return defineClass(str, bArr, 0, bArr.length);
        }
    }

    @Override // java.lang.ClassLoader
    protected synchronized Class<?> loadClass(String str, boolean z10) throws ClassNotFoundException {
        if (str.equals(f112342a)) {
            return d.class;
        }
        return super.loadClass(str, z10);
    }
}