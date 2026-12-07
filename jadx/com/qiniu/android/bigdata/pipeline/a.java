package com.qiniu.android.bigdata.pipeline;

import com.qiniu.android.bigdata.client.c;
import com.qiniu.android.http.e;
import com.qiniu.android.utils.v;
import com.qiniu.android.utils.w;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: Pipeline.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f93414c = "Authorization";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93415d = "text/plain";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h8.a f93416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.qiniu.android.bigdata.client.a f93417b;

    /* JADX INFO: renamed from: com.qiniu.android.bigdata.pipeline.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Pipeline.java */
    class C0998a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f93418a;

        C0998a(b bVar) {
            this.f93418a = bVar;
        }

        @Override // com.qiniu.android.bigdata.client.c
        public void a(e eVar, JSONObject jSONObject) {
            this.f93418a.a(eVar);
        }
    }

    /* JADX INFO: compiled from: Pipeline.java */
    public interface b {
        void a(e eVar);
    }

    public a(h8.a aVar) {
        h8.a aVarB = h8.a.b(aVar);
        this.f93416a = aVarB;
        this.f93417b = new com.qiniu.android.bigdata.client.a(aVarB.f98360b, aVarB.f98361c, aVarB.f98362d, null, null);
    }

    private void g(String str, StringBuilder sb2, String str2, b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("no CompletionHandler");
        }
        if (w.c(str2)) {
            throw new IllegalArgumentException("no token");
        }
        if (w.c(str)) {
            throw new IllegalArgumentException("no repo");
        }
        byte[] bytes = sb2.toString().getBytes();
        v vVar = new v();
        vVar.e("Authorization", str2);
        vVar.e("Content-Type", "text/plain");
        com.qiniu.android.bigdata.client.a aVar = this.f93417b;
        String strH = h(str);
        long length = bytes.length;
        C0998a c0998a = new C0998a(bVar);
        aVar.getClass();
        aVar.e(strH, bytes, 0, bytes.length, vVar, null, length, null, c0998a, null);
    }

    private String h(String str) {
        return androidx.fragment.app.c.a(new StringBuilder(), this.f93416a.f98359a, "/v2/repos/", str, "/data");
    }

    public void a(String str, Object obj, String str2, b bVar) {
        StringBuilder sb2 = new StringBuilder();
        com.qiniu.android.bigdata.pipeline.b.b(obj, sb2);
        g(str, sb2, str2, bVar);
    }

    public <V> void b(String str, Map<String, V> map, String str2, b bVar) {
        StringBuilder sb2 = new StringBuilder();
        com.qiniu.android.bigdata.pipeline.b.c(map, sb2);
        g(str, sb2, str2, bVar);
    }

    public <V> void c(String str, List<Map<String, V>> list, String str2, b bVar) {
        g(str, com.qiniu.android.bigdata.pipeline.b.d(list), str2, bVar);
    }

    public <V> void d(String str, Map<String, V>[] mapArr, String str2, b bVar) {
        g(str, com.qiniu.android.bigdata.pipeline.b.f(mapArr), str2, bVar);
    }

    public <V> void e(String str, List<V> list, String str2, b bVar) {
        g(str, com.qiniu.android.bigdata.pipeline.b.g(list), str2, bVar);
    }

    public void f(String str, Object[] objArr, String str2, b bVar) {
        g(str, com.qiniu.android.bigdata.pipeline.b.e(objArr), str2, bVar);
    }
}