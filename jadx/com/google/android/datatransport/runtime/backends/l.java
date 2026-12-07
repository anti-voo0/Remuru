package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import androidx.annotation.q0;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MetadataBackendRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
@wb.f
class l implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f77445d = "BackendRegistry";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f77446e = "backend:";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f77447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f77448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, n> f77449c;

    /* JADX INFO: compiled from: MetadataBackendRegistry.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f77450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, String> f77451b = null;

        a(Context context) {
            this.f77450a = context;
        }

        private Map<String, String> a(Context context) {
            Bundle bundleD = d(context);
            if (bundleD == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleD.keySet()) {
                Object obj = bundleD.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        private Map<String, String> c() {
            if (this.f77451b == null) {
                this.f77451b = a(this.f77450a);
            }
            return this.f77451b;
        }

        private static Bundle d(Context context) {
            ServiceInfo serviceInfo;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) {
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @q0
        d b(String str) {
            String str2 = c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (d) Class.forName(str2).asSubclass(d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException unused) {
                String.format("Class %s is not found.", str2);
                return null;
            } catch (IllegalAccessException unused2) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (InstantiationException unused3) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (NoSuchMethodException unused4) {
                String.format("Could not instantiate %s", str2);
                return null;
            } catch (InvocationTargetException unused5) {
                String.format("Could not instantiate %s", str2);
                return null;
            }
        }
    }

    @wb.a
    l(Context context, j jVar) {
        this(new a(context), jVar);
    }

    @Override // com.google.android.datatransport.runtime.backends.e
    @q0
    public synchronized n get(String str) {
        if (this.f77449c.containsKey(str)) {
            return this.f77449c.get(str);
        }
        d dVarB = this.f77447a.b(str);
        if (dVarB == null) {
            return null;
        }
        n nVarCreate = dVarB.create(this.f77448b.a(str));
        this.f77449c.put(str, nVarCreate);
        return nVarCreate;
    }

    l(a aVar, j jVar) {
        this.f77449c = new HashMap();
        this.f77447a = aVar;
        this.f77448b = jVar;
    }
}