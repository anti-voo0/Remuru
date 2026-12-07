package com.qiniu.android.storage;

import android.os.Looper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UploadOptions.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f94036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f94037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f94038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f94039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f94040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f94041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f94042g;

    /* JADX INFO: compiled from: UploadOptions.java */
    class a implements s {
        a() {
        }

        @Override // com.qiniu.android.storage.s
        public void b(String str, double d10) {
            com.qiniu.android.utils.q.a("" + d10);
        }
    }

    /* JADX INFO: compiled from: UploadOptions.java */
    class b implements o {
        b() {
        }

        @Override // com.qiniu.android.http.CancellationHandler
        public boolean isCancelled() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadOptions.java */
    class c implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f94045a;

        c(int i10) {
            this.f94045a = i10;
        }

        @Override // com.qiniu.android.storage.i
        public void a() {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                return;
            }
            for (int i10 = 0; i10 < this.f94045a; i10++) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                if (com.qiniu.android.utils.a.c()) {
                    return;
                }
            }
        }
    }

    public a0(Map<String, String> map, String str, boolean z10, s sVar, o oVar) {
        this(map, null, str, z10, sVar, oVar, null);
    }

    public static a0 a() {
        return new a0(null, null, false, null, null);
    }

    private static Map<String, String> b(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().startsWith("x-qn-meta-") && entry.getValue() != null && !entry.getValue().equals("")) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map2;
    }

    private static Map<String, String> c(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().startsWith("x:") && entry.getValue() != null && !entry.getValue().equals("")) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map2;
    }

    private static String d(String str) {
        return (str == null || str.equals("")) ? "application/octet-stream" : str;
    }

    public a0(Map<String, String> map, String str, boolean z10, s sVar, o oVar, i iVar) {
        this(map, null, str, z10, sVar, oVar, iVar);
    }

    public a0(Map<String, String> map, Map<String, String> map2, String str, boolean z10, s sVar, o oVar, i iVar) {
        int i10 = 6;
        try {
            String str2 = map.get("netCheckTime");
            if (str2 != null) {
                i10 = Integer.parseInt(str2);
            }
        } catch (Exception unused) {
        }
        this.f94036a = c(map);
        this.f94037b = b(map2);
        this.f94038c = d(str);
        this.f94039d = z10;
        this.f94040e = sVar == null ? new a() : sVar;
        this.f94041f = oVar == null ? new b() : oVar;
        this.f94042g = iVar == null ? new c(i10) : iVar;
    }
}