package com.qiniu.io;

import android.content.Context;
import android.net.Uri;
import com.qiniu.auth.b;
import com.qiniu.utils.QiniuException;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: IO.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f94452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.qiniu.auth.b f94453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f94454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f94455d;

    /* JADX INFO: renamed from: com.qiniu.io.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IO.java */
    class C1029a implements com.qiniu.utils.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.a f94456a;

        C1029a(b.a aVar) {
            this.f94456a = aVar;
        }

        @Override // com.qiniu.utils.e
        public void a(long j10, long j11) {
            this.f94456a.c(j10, j11);
        }

        @Override // com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            this.f94456a.a(qiniuException);
        }
    }

    /* JADX INFO: compiled from: IO.java */
    class b extends com.qiniu.utils.h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.f f94459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.b f94460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.g f94461e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.qiniu.auth.a aVar, com.qiniu.auth.d dVar, com.qiniu.utils.f fVar, com.qiniu.auth.b bVar, com.qiniu.utils.g gVar) {
            super(aVar);
            this.f94458b = dVar;
            this.f94459c = fVar;
            this.f94460d = bVar;
            this.f94461e = gVar;
        }

        @Override // com.qiniu.utils.h, com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            if (com.qiniu.utils.h.f(qiniuException)) {
                this.f94458b.b(qiniuException);
                return;
            }
            this.f94459c.reset();
            this.f94460d.b(this.f94460d.i(), j8.a.f103994c, this.f94461e, this.f94458b);
        }
    }

    /* JADX INFO: compiled from: IO.java */
    class c extends com.qiniu.auth.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.f f94463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94464c;

        c(com.qiniu.utils.f fVar, com.qiniu.auth.d dVar) {
            this.f94463b = fVar;
            this.f94464c = dVar;
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            this.f94464c.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            this.f94463b.close();
            this.f94464c.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            this.f94464c.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            this.f94463b.close();
            this.f94464c.f(jSONObject);
        }
    }

    public a(com.qiniu.auth.b bVar, String str) {
        f94453b = bVar;
        f94454c = str;
    }

    private static com.qiniu.utils.g a(String str, com.qiniu.utils.f fVar, h hVar) throws IOException {
        com.qiniu.utils.g gVar = new com.qiniu.utils.g();
        if (str != null) {
            gVar.g("key", str);
        }
        if (hVar.f94511d == 1) {
            hVar.f94510c = fVar.c();
        }
        if (hVar.f94511d != 0) {
            gVar.g("crc32", android.support.v4.media.session.b.a(new StringBuilder(), hVar.f94510c, ""));
        }
        for (Map.Entry<String, String> entry : hVar.f94508a.entrySet()) {
            gVar.g(entry.getKey(), entry.getValue());
        }
        gVar.g("token", f94454c);
        String str2 = hVar.f94509b;
        if (str == null) {
            str = "?";
        }
        gVar.h("file", str2, str, fVar);
        return gVar;
    }

    private static com.qiniu.auth.b b() {
        if (f94453b != null && System.currentTimeMillis() - f94455d > 180000) {
            f94453b.c();
            f94453b = null;
        }
        if (f94453b == null) {
            f94453b = com.qiniu.auth.b.d();
        }
        f94455d = System.currentTimeMillis();
        return f94453b;
    }

    public static void d(String str, String str2, com.qiniu.utils.f fVar, h hVar, com.qiniu.auth.d dVar) {
        new a(b(), str).c(str2, fVar, hVar, dVar);
    }

    private void e(String str, com.qiniu.utils.f fVar, h hVar, com.qiniu.auth.d dVar) {
        c(str, fVar, hVar, new c(fVar, dVar));
    }

    public static void g(Context context, String str, String str2, Uri uri, h hVar, com.qiniu.auth.d dVar) {
        new a(b(), str).f(context, str2, uri, hVar, dVar);
    }

    public static void i(String str, String str2, File file, h hVar, com.qiniu.auth.d dVar) {
        new a(b(), str).h(str2, file, hVar, dVar);
    }

    public void c(String str, com.qiniu.utils.f fVar, h hVar, com.qiniu.auth.d dVar) {
        try {
            com.qiniu.utils.g gVarA = a(str, fVar, hVar);
            com.qiniu.auth.b bVarB = b();
            b.a aVarI = bVarB.i();
            gVarA.j(new C1029a(aVarI));
            bVarB.b(aVarI, j8.a.f103993b, gVarA, new b(dVar, dVar, fVar, bVarB, gVarA));
        } catch (IOException e10) {
            dVar.b(new QiniuException(-2, "build multipart", e10));
        }
    }

    public void f(Context context, String str, Uri uri, h hVar, com.qiniu.auth.d dVar) {
        File fileB = com.qiniu.utils.c.b(context, uri);
        if (fileB.exists()) {
            h(str, fileB, hVar, dVar);
        } else {
            dVar.b(QiniuException.b(uri.toString()));
        }
    }

    public void h(String str, File file, h hVar, com.qiniu.auth.d dVar) {
        e(str, com.qiniu.utils.f.e(file), hVar, dVar);
    }
}