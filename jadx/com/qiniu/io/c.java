package com.qiniu.io;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.qiniu.utils.QiniuException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: IOAmazon2.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.qiniu.auth.c f94473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.qiniu.utils.f f94474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.qiniu.auth.d f94475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.qiniu.auth.d f94476d = new b();

    /* JADX INFO: compiled from: IOAmazon2.java */
    class a implements com.qiniu.utils.e {
        a() {
        }

        @Override // com.qiniu.utils.e
        public void a(long j10, long j11) {
            c.this.f94476d.a(j10, j11);
        }

        @Override // com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            c.this.f94476d.b(qiniuException);
        }
    }

    /* JADX INFO: compiled from: IOAmazon2.java */
    class b extends com.qiniu.auth.d {
        b() {
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            c.this.f94475c.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            c.this.h();
            c.this.f94475c.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            c.this.f94475c.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            c.this.h();
            c.this.f94475c.f(jSONObject);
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

    private void e(String str, String str2, h hVar, com.qiniu.auth.d dVar) {
        this.f94475c = dVar;
        try {
            com.qiniu.utils.g gVarC = c(str2, this.f94474b, hVar);
            this.f94473a = com.qiniu.auth.c.c();
            gVarC.j(new a());
            this.f94473a.a(str, gVarC, this.f94476d);
        } catch (IOException e10) {
            this.f94476d.b(new QiniuException(-2, "build multipart", e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        com.qiniu.utils.f fVar = this.f94474b;
        if (fVar != null) {
            fVar.close();
            this.f94474b = null;
        }
        com.qiniu.auth.c cVar = this.f94473a;
        if (cVar != null) {
            cVar.b();
            this.f94473a = null;
        }
    }

    public void d() {
        h();
    }

    public void f(String str, File file, h hVar, com.qiniu.auth.d dVar) {
        this.f94474b = com.qiniu.utils.f.e(file);
        e(str, file.getName(), hVar, dVar);
    }

    public void g(Context context, String str, Uri uri, h hVar, com.qiniu.auth.d dVar) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        this.f94474b = com.qiniu.utils.f.f(context, new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
        e(str, uri.getLastPathSegment(), hVar, dVar);
        parcelFileDescriptorOpenFileDescriptor.close();
    }
}