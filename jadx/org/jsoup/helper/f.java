package org.jsoup.helper;

import java.lang.reflect.Constructor;
import org.jsoup.helper.d;

/* JADX INFO: compiled from: RequestDispatch.java */
/* JADX INFO: loaded from: classes7.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Constructor<g> f116795a;

    static {
        try {
            f116795a = Class.forName("org.jsoup.helper.HttpClientExecutor").getConstructor(d.C1282d.class, d.e.class);
        } catch (Exception unused) {
        }
    }

    f() {
    }

    static g a(d.C1282d c1282d, d.e eVar) {
        Constructor<g> constructor;
        if (!Boolean.parseBoolean(System.getProperty("jsoup.useHttpClient", "true")) || (constructor = f116795a) == null) {
            return new j(c1282d, eVar);
        }
        try {
            return constructor.newInstance(c1282d, eVar);
        } catch (Exception unused) {
            return new j(c1282d, eVar);
        }
    }
}