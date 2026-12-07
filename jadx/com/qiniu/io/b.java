package com.qiniu.io;

import com.qiniu.auth.b;
import com.qiniu.auth.b.a;
import com.qiniu.utils.QiniuException;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: IOAmazon.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b.a f94466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.qiniu.auth.b f94467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.qiniu.utils.f f94468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.qiniu.auth.d f94469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.qiniu.auth.d f94470e = new C1030b();

    /* JADX INFO: compiled from: IOAmazon.java */
    class a implements com.qiniu.utils.e {
        a() {
        }

        @Override // com.qiniu.utils.e
        public void a(long j10, long j11) {
            b.this.f94466a.c(j10, j11);
        }

        @Override // com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            b.this.f94466a.a(qiniuException);
        }
    }

    /* JADX INFO: renamed from: com.qiniu.io.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IOAmazon.java */
    class C1030b extends com.qiniu.auth.d {
        C1030b() {
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            b.this.f94469d.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            b.this.f94468c.close();
            b.this.f94467b.c();
            b.this.f94467b = null;
            b.this.f94469d.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            b.this.f94469d.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            b.this.f94468c.close();
            b.this.f94467b.c();
            b.this.f94467b = null;
            b.this.f94469d.f(jSONObject);
        }
    }

    private com.qiniu.utils.g f(String str, com.qiniu.utils.f fVar, h hVar) throws IOException {
        com.qiniu.utils.g gVar = new com.qiniu.utils.g();
        for (Map.Entry<String, String> entry : hVar.f94508a.entrySet()) {
            gVar.g(entry.getKey(), entry.getValue());
        }
        String str2 = hVar.f94509b;
        if (str == null) {
            str = "?";
        }
        gVar.h("file", str2, str, fVar);
        return gVar;
    }

    public void g() {
        b.a aVar = this.f94466a;
        if (aVar != null) {
            aVar.cancel(true);
        }
        com.qiniu.auth.b bVar = this.f94467b;
        if (bVar != null) {
            bVar.c();
            this.f94467b = null;
        }
    }

    public void h(String str, File file, h hVar, com.qiniu.auth.d dVar) {
        this.f94468c = com.qiniu.utils.f.e(file);
        this.f94469d = dVar;
        try {
            com.qiniu.utils.g gVarF = f(file.getName(), this.f94468c, hVar);
            com.qiniu.auth.b bVarD = com.qiniu.auth.b.d();
            this.f94467b = bVarD;
            this.f94466a = bVarD.new a();
            gVarF.j(new a());
            this.f94467b.b(this.f94466a, str, gVarF, this.f94470e);
        } catch (IOException e10) {
            this.f94469d.b(new QiniuException(-2, "build multipart", e10));
        }
    }
}