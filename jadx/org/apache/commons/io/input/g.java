package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: ClassLoaderObjectInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends ObjectInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f116167a;

    public g(ClassLoader classLoader, InputStream inputStream) throws IOException {
        super(inputStream);
        this.f116167a = classLoader;
    }

    @Override // java.io.ObjectInputStream
    protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        Class<?> cls = Class.forName(objectStreamClass.getName(), false, this.f116167a);
        return cls != null ? cls : super.resolveClass(objectStreamClass);
    }

    @Override // java.io.ObjectInputStream
    protected Class<?> resolveProxyClass(String[] strArr) throws IOException, ClassNotFoundException {
        Class[] clsArr = new Class[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            clsArr[i10] = Class.forName(strArr[i10], false, this.f116167a);
        }
        try {
            return Proxy.getProxyClass(this.f116167a, clsArr);
        } catch (IllegalArgumentException unused) {
            return super.resolveProxyClass(strArr);
        }
    }
}