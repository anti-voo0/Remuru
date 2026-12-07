package com.qiniu.android.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StringMap.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f94439a;

    /* JADX INFO: compiled from: StringMap.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f94440a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f94441b;

        a(StringBuilder sb2) {
            this.f94441b = sb2;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            if (this.f94440a) {
                this.f94441b.append("&");
            }
            try {
                StringBuilder sb2 = this.f94441b;
                sb2.append(URLEncoder.encode(str, "UTF-8"));
                sb2.append(org.objectweb.asm.signature.b.f117579d);
                sb2.append(URLEncoder.encode(obj.toString(), "UTF-8"));
                this.f94440a = true;
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: compiled from: StringMap.java */
    public interface b {
        void a(String str, Object obj);
    }

    public v() {
        this(new HashMap());
    }

    public void a(b bVar) {
        for (Map.Entry<String, Object> entry : this.f94439a.entrySet()) {
            bVar.a(entry.getKey(), entry.getValue());
        }
    }

    public String b() {
        StringBuilder sb2 = new StringBuilder();
        a(new a(sb2));
        return sb2.toString();
    }

    public Object c(String str) {
        return this.f94439a.get(str);
    }

    public Map<String, Object> d() {
        return this.f94439a;
    }

    public v e(String str, Object obj) {
        this.f94439a.put(str, obj);
        return this;
    }

    public v f(v vVar) {
        this.f94439a.putAll(vVar.f94439a);
        return this;
    }

    public v g(Map<String, Object> map) {
        this.f94439a.putAll(map);
        return this;
    }

    public v h(Map<String, String> map) {
        this.f94439a.putAll(map);
        return this;
    }

    public v i(String str, String str2) {
        if (!w.d(str2)) {
            this.f94439a.put(str, str2);
        }
        return this;
    }

    public v j(String str, Object obj) {
        if (obj != null) {
            this.f94439a.put(str, obj);
        }
        return this;
    }

    public v k(String str, Object obj, boolean z10) {
        if (z10) {
            this.f94439a.put(str, obj);
        }
        return this;
    }

    public int l() {
        return this.f94439a.size();
    }

    public v(Map<String, Object> map) {
        this.f94439a = map;
    }
}