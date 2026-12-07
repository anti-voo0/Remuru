package com.qiniu.io;

import com.qiniu.auth.b;
import com.qiniu.auth.b.a;
import com.qiniu.utils.QiniuException;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: IOSelf.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b.a f94492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.qiniu.auth.b f94493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.qiniu.utils.f f94494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.qiniu.auth.d f94495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.qiniu.auth.d f94496e = new b();

    /* JADX INFO: compiled from: IOSelf.java */
    class a implements com.qiniu.utils.e {
        a() {
        }

        @Override // com.qiniu.utils.e
        public void a(long j10, long j11) {
            f.this.f94492a.c(j10, j11);
        }

        @Override // com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            f.this.f94492a.a(qiniuException);
        }
    }

    /* JADX INFO: compiled from: IOSelf.java */
    class b extends com.qiniu.auth.d {
        b() {
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            f.this.f94495d.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            f.this.f94494c.close();
            f.this.f94493b.c();
            f.this.f94493b = null;
            f.this.f94495d.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            f.this.f94495d.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            f.this.f94494c.close();
            f.this.f94493b.c();
            f.this.f94493b = null;
            f.this.f94495d.f(jSONObject);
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
        b.a aVar = this.f94492a;
        if (aVar != null) {
            aVar.cancel(true);
        }
        com.qiniu.auth.b bVar = this.f94493b;
        if (bVar != null) {
            bVar.c();
            this.f94493b = null;
        }
    }

    public void h(String str, File file, h hVar, com.qiniu.auth.d dVar) {
        this.f94494c = com.qiniu.utils.f.e(file);
        this.f94495d = dVar;
        try {
            com.qiniu.utils.g gVarF = f(file.getName(), this.f94494c, hVar);
            com.qiniu.auth.b bVarD = com.qiniu.auth.b.d();
            this.f94493b = bVarD;
            this.f94492a = bVarD.new a();
            gVarF.j(new a());
            this.f94493b.b(this.f94492a, str, gVarF, this.f94496e);
        } catch (IOException e10) {
            this.f94495d.b(new QiniuException(-2, "build multipart", e10));
        }
    }
}