package com.qiniu.io;

import com.qiniu.utils.QiniuException;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: IOSelf2.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.qiniu.auth.c f94499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.qiniu.utils.f f94500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.qiniu.auth.d f94501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.qiniu.auth.d f94502d = new b();

    /* JADX INFO: compiled from: IOSelf2.java */
    class a implements com.qiniu.utils.e {
        a() {
        }

        @Override // com.qiniu.utils.e
        public void a(long j10, long j11) {
            g.this.f94502d.a(j10, j11);
        }

        @Override // com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            g.this.f94502d.b(qiniuException);
        }
    }

    /* JADX INFO: compiled from: IOSelf2.java */
    class b extends com.qiniu.auth.d {
        b() {
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            g.this.f94501c.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            g.this.f();
            g.this.f94501c.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            g.this.f94501c.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            g.this.f();
            g.this.f94501c.f(jSONObject);
        }
    }

    private com.qiniu.utils.g c(String str, com.qiniu.utils.f fVar, h hVar) throws IOException {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.qiniu.utils.f fVar = this.f94500b;
        if (fVar != null) {
            fVar.close();
            this.f94500b = null;
        }
        com.qiniu.auth.c cVar = this.f94499a;
        if (cVar != null) {
            cVar.b();
            this.f94499a = null;
        }
    }

    public void d() {
        f();
    }

    public void e(String str, File file, h hVar, com.qiniu.auth.d dVar) {
        this.f94500b = com.qiniu.utils.f.e(file);
        this.f94501c = dVar;
        try {
            com.qiniu.utils.g gVarC = c(file.getName(), this.f94500b, hVar);
            this.f94499a = com.qiniu.auth.c.c();
            gVarC.j(new a());
            this.f94499a.a(str, gVarC, this.f94502d);
        } catch (IOException e10) {
            this.f94502d.b(new QiniuException(-2, "build multipart", e10));
        }
    }
}