package com.qiniu.android.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f94368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f94369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f94370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f94371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f94372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentHashMap<String, c> f94373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.qiniu.android.storage.e f94374g;

    /* JADX INFO: compiled from: Cache.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f94375a;

        a(Map map) {
            this.f94375a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.h(this.f94375a);
        }
    }

    /* JADX INFO: compiled from: Cache.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f94377a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f94378b = "v1.0.0";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f94379c;

        public b(Class<?> cls) {
            this.f94379c = cls;
        }

        public d a() {
            return new d(this.f94379c, this.f94377a, this.f94378b);
        }

        public b b(int i10) {
            this.f94377a = i10;
            return this;
        }

        public b c(String str) {
            this.f94378b = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: Cache.java */
    public interface c {
        JSONObject a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Map<String, c> map) {
        if (this.f94374g == null || map == null || map.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            c cVar = map.get(str);
            if (cVar != null) {
                try {
                    JSONObject jSONObjectA = cVar.a();
                    if (jSONObjectA != null) {
                        jSONObject.put(str, jSONObjectA);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        byte[] bytes = jSONObject.toString().getBytes();
        if (bytes == null || bytes.length == 0) {
            return;
        }
        this.f94374g.b(this.f94369b, bytes);
        synchronized (this) {
            this.f94371d = false;
        }
    }

    private void i() {
        byte[] bArr;
        com.qiniu.android.storage.e eVar = this.f94374g;
        if (eVar == null || this.f94370c == null || (bArr = eVar.get(this.f94369b)) == null || bArr.length == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.f94373f.put(next, (c) this.f94370c.getConstructor(JSONObject.class).newInstance(jSONObject.getJSONObject(next)));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public Map<String, c> b() {
        return new HashMap(this.f94373f);
    }

    public void c(String str, c cVar, boolean z10) {
        int i10;
        if (w.d(str) || cVar == null) {
            return;
        }
        this.f94373f.put(str, cVar);
        synchronized (this) {
            i10 = this.f94372e + 1;
            this.f94372e = i10;
        }
        if (i10 >= this.f94368a) {
            g(z10);
        }
    }

    public c d(String str) {
        return this.f94373f.get(str);
    }

    public void e() {
        this.f94374g.c();
    }

    public void f() {
        this.f94373f.clear();
    }

    public void g(boolean z10) {
        synchronized (this) {
            try {
                if (this.f94371d) {
                    return;
                }
                this.f94371d = true;
                this.f94372e = 0;
                HashMap map = new HashMap(this.f94373f);
                if (z10) {
                    h(map);
                } else {
                    com.qiniu.android.utils.b.e(new a(map));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private d(Class<?> cls, int i10, String str) {
        this.f94371d = false;
        this.f94372e = 0;
        this.f94373f = new ConcurrentHashMap<>();
        this.f94370c = cls;
        this.f94368a = i10;
        this.f94369b = str;
        com.qiniu.android.storage.e eVar = null;
        if (cls != null) {
            try {
                eVar = new com.qiniu.android.storage.e(z.q() + "/" + cls.getName());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f94374g = eVar;
        i();
    }
}