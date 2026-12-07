package com.qiniu.android.http.request;

import org.json.JSONObject;

/* JADX INFO: compiled from: IRequestClient.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: compiled from: IRequestClient.java */
    public interface a {
        void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.c cVar, JSONObject jSONObject);
    }

    /* JADX INFO: compiled from: IRequestClient.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f93848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f93849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.qiniu.android.http.d f93850c;

        public b(e eVar, boolean z10, com.qiniu.android.http.d dVar) {
            this.f93848a = eVar;
            this.f93849b = z10;
            this.f93850c = dVar;
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.http.request.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IRequestClient.java */
    public interface InterfaceC1012c {
        void a(long j10, long j11);
    }

    protected c() {
    }

    public abstract void a();

    public String b() {
        return "customized";
    }

    public abstract void c(f fVar, b bVar, InterfaceC1012c interfaceC1012c, a aVar);
}