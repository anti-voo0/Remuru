package com.squareup.okhttp.internal.http;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public final class RouteException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f95025b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f95026a;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        f95025b = declaredMethod;
    }

    public RouteException(IOException iOException) {
        super(iOException);
        this.f95026a = iOException;
    }

    private void b(IOException iOException, IOException iOException2) {
        Method method = f95025b;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    public void a(IOException iOException) {
        b(iOException, this.f95026a);
        this.f95026a = iOException;
    }

    public IOException c() {
        return this.f95026a;
    }
}