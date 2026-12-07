package net.time4j.android.spi;

import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.time4j.base.c;
import net.time4j.scale.e;

/* JADX INFO: compiled from: AndroidTickerSPI.java */
/* JADX INFO: loaded from: classes7.dex */
class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class[] f112599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f112600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f112601c;

    static {
        Class[] clsArr = new Class[0];
        f112599a = clsArr;
        Object[] objArr = new Object[0];
        f112600b = objArr;
        Method method = null;
        try {
            Method method2 = SystemClock.class.getMethod("elapsedRealtimeNanos", clsArr);
            method2.invoke(null, objArr);
            method = method2;
        } catch (IllegalAccessException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
        }
        f112601c = method;
    }

    a() {
    }

    @Override // net.time4j.scale.e
    public long D() {
        Method method = f112601c;
        if (method != null) {
            try {
                return ((Long) method.invoke(null, f112600b)).longValue();
            } catch (IllegalAccessException e10) {
                e10.printStackTrace(System.err);
            } catch (InvocationTargetException e11) {
                e11.printStackTrace(System.err);
            }
        }
        return c.i(SystemClock.elapsedRealtime(), 1000000L);
    }

    @Override // net.time4j.scale.e
    public String a() {
        return "Dalvik";
    }
}