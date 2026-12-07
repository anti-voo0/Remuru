package com.google.firebase.components;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import androidx.annotation.m1;
import androidx.annotation.q0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ComponentDiscovery.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f88240c = "ComponentDiscovery";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88241d = "com.google.firebase.components.ComponentRegistrar";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f88242e = "com.google.firebase.components:";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f88243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<T> f88244b;

    /* JADX INFO: compiled from: ComponentDiscovery.java */
    private static class b implements c<Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends Service> f88245a;

        private Bundle b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, this.f88245a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Objects.toString(this.f88245a);
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @Override // com.google.firebase.components.f.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<String> a(Context context) {
            Bundle bundleB = b(context);
            if (bundleB == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleB.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleB.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        private b(Class<? extends Service> cls) {
            this.f88245a = cls;
        }
    }

    /* JADX INFO: compiled from: ComponentDiscovery.java */
    @m1
    interface c<T> {
        List<String> a(T t10);
    }

    @m1
    f(T t10, c<T> cVar) {
        this.f88243a = t10;
        this.f88244b = cVar;
    }

    public static f<Context> d(Context context, Class<? extends Service> cls) {
        return new f<>(context, new b(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @q0
    public static ComponentRegistrar e(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            String.format("Class %s is not an found.", str);
            return null;
        } catch (IllegalAccessException e10) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e10);
        } catch (InstantiationException e11) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e11);
        } catch (NoSuchMethodException e12) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e12);
        } catch (InvocationTargetException e13) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e13);
        }
    }

    @Deprecated
    public List<ComponentRegistrar> b() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f88244b.a(this.f88243a).iterator();
        while (it.hasNext()) {
            try {
                ComponentRegistrar componentRegistrarE = e(it.next());
                if (componentRegistrarE != null) {
                    arrayList.add(componentRegistrarE);
                }
            } catch (InvalidRegistrarException unused) {
            }
        }
        return arrayList;
    }

    public List<r6.b<ComponentRegistrar>> c() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f88244b.a(this.f88243a)) {
            arrayList.add(new r6.b() { // from class: com.google.firebase.components.e
                @Override // r6.b
                public final Object get() {
                    return f.e(str);
                }
            });
        }
        return arrayList;
    }
}