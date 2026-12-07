package com.qiniu.android.utils;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: ContextGetter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f94386a = a();

    private g() {
    }

    public static Context a() {
        Context context = f94386a;
        if (context != null) {
            return context;
        }
        Context context2 = com.qiniu.android.storage.g.f94115t;
        if (context2 != null) {
            return context2;
        }
        Application applicationB = b();
        if (applicationB != null) {
            f94386a = applicationB.getApplicationContext();
        }
        return f94386a;
    }

    private static Application b() {
        Application application;
        Exception e10;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            application = (Application) cls.getMethod("currentApplication", null).invoke(null, null);
            if (application != null) {
                return application;
            }
            try {
                return (Application) cls.getMethod("getApplication", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
            } catch (Exception e11) {
                e10 = e11;
                e10.printStackTrace();
                return application;
            }
        } catch (Exception e12) {
            application = null;
            e10 = e12;
        }
    }
}