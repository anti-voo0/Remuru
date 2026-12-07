package com.qiniu.resumableio;

import android.util.Base64;
import androidx.camera.camera2.internal.u;
import androidx.camera.core.processing.util.e;
import com.qiniu.auth.b;
import com.qiniu.resumableio.a;
import com.qiniu.utils.QiniuException;
import com.qiniu.utils.f;
import com.qiniu.utils.h;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.entity.StringEntity;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResumableClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends com.qiniu.auth.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f94522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f94523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f94524d;

    /* JADX INFO: compiled from: ResumableClient.java */
    class a extends com.qiniu.auth.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f94525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f94526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f94527d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.qiniu.resumableio.b f94528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f94529f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f94530g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f94531h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.d[] f94532i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ com.qiniu.resumableio.a f94533j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94534k;

        a(com.qiniu.resumableio.b bVar, int i10, f fVar, long j10, com.qiniu.utils.d[] dVarArr, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
            this.f94528e = bVar;
            this.f94529f = i10;
            this.f94530g = fVar;
            this.f94531h = j10;
            this.f94532i = dVarArr;
            this.f94533j = aVar;
            this.f94534k = dVar;
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            this.f94527d = j10;
            this.f94534k.a(this.f94526c + j10, this.f94529f);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            this.f94534k.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void c(int i10) {
            boolean zA = this.f94528e.a();
            boolean z10 = !zA;
            if (zA) {
                g();
            }
            if (z10) {
                h();
            }
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            if (this.f94525b != new com.qiniu.resumableio.b(jSONObject).f94519c) {
                c(-1);
                return;
            }
            this.f94528e.b(jSONObject);
            com.qiniu.resumableio.a aVar = this.f94533j;
            a.InterfaceC1031a interfaceC1031a = aVar.f94515d;
            if (interfaceC1031a != null) {
                interfaceC1031a.a(aVar);
            }
            this.f94526c += this.f94527d;
            if (this.f94528e.f94521e == this.f94529f) {
                this.f94534k.f(jSONObject);
            } else {
                h();
            }
        }

        public void g() {
            int iMin = Math.min(this.f94529f, c.this.f94523c);
            try {
                this.f94525b = this.f94530g.i(this.f94531h, iMin);
                this.f94532i[0] = c.this.m(this.f94530g, this.f94531h, this.f94529f, iMin, this);
            } catch (IOException e10) {
                b(new QiniuException(-2, "crc IOException", e10));
            }
        }

        public void h() {
            this.f94526c = this.f94528e.f94521e;
            int iMin = Math.min((int) ((this.f94530g.h() - this.f94531h) - ((long) this.f94528e.f94521e)), c.this.f94523c);
            try {
                this.f94525b = this.f94530g.i(this.f94531h + ((long) this.f94528e.f94521e), iMin);
                com.qiniu.utils.d[] dVarArr = this.f94532i;
                c cVar = c.this;
                com.qiniu.resumableio.b bVar = this.f94528e;
                dVarArr[0] = cVar.l(bVar.f94518b, this.f94530g, bVar.f94517a, this.f94531h, bVar.f94521e, iMin, this);
            } catch (IOException e10) {
                b(new QiniuException(-2, "next crc IOException", e10));
            }
        }
    }

    /* JADX INFO: compiled from: ResumableClient.java */
    class b extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.a f94536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f94537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f94538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f94539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f94540f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.qiniu.auth.a aVar, com.qiniu.auth.a aVar2, int i10, f fVar, long j10, int i11) {
            super(aVar);
            this.f94536b = aVar2;
            this.f94537c = i10;
            this.f94538d = fVar;
            this.f94539e = j10;
            this.f94540f = i11;
        }

        @Override // com.qiniu.utils.h, com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            if (h.f(qiniuException)) {
                this.f94536b.b(qiniuException);
                return;
            }
            b.a aVarI = c.this.i();
            c.this.b(aVarI, j8.a.f103994c + "/mkblk/" + this.f94537c, this.f94538d.p(this.f94539e, this.f94540f, aVarI), this.f94536b);
        }
    }

    /* JADX INFO: renamed from: com.qiniu.resumableio.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResumableClient.java */
    class C1032c extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.a f94542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f94543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f94544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f94545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Map f94546f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f94547g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1032c(com.qiniu.auth.a aVar, com.qiniu.auth.a aVar2, String str, long j10, String str2, Map map, String str3) {
            super(aVar);
            this.f94542b = aVar2;
            this.f94543c = str;
            this.f94544d = j10;
            this.f94545e = str2;
            this.f94546f = map;
            this.f94547g = str3;
        }

        @Override // com.qiniu.utils.h, com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            StringEntity stringEntity;
            if (h.f(qiniuException)) {
                this.f94542b.b(qiniuException);
                return;
            }
            String str = j8.a.f103994c + c.o(this.f94543c, this.f94544d, this.f94545e, this.f94546f);
            try {
                stringEntity = new StringEntity(this.f94547g);
            } catch (UnsupportedEncodingException unused) {
                stringEntity = null;
            }
            c cVar = c.this;
            cVar.b(cVar.i(), str, stringEntity, this.f94542b);
        }
    }

    public c(HttpClient httpClient, String str) {
        super(httpClient);
        this.f94523c = 262144;
        this.f94524d = 4194304;
        this.f94522b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String o(String str, long j10, String str2, Map<String, String> map) {
        String strA = u.a("/mkfile/", j10);
        if (str2 != null && str2.length() > 0) {
            StringBuilder sbA = e.a(strA, "/mimeType/");
            sbA.append(Base64.encodeToString(str2.getBytes(), 10));
            strA = sbA.toString();
        }
        if (str != null && str.length() > 0) {
            StringBuilder sbA2 = e.a(strA, "/key/");
            sbA2.append(Base64.encodeToString(str.getBytes(), 10));
            strA = sbA2.toString();
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sbA3 = e.a(strA, "/");
                sbA3.append(entry.getKey());
                sbA3.append("/");
                sbA3.append(com.qiniu.utils.a.a(entry.getValue()));
                strA = sbA3.toString();
            }
        }
        return strA;
    }

    @Override // com.qiniu.auth.b
    protected HttpResponse j(HttpRequestBase httpRequestBase) throws IOException {
        if (this.f94522b != null) {
            httpRequestBase.setHeader("Authorization", "UpToken " + this.f94522b);
        }
        return super.j(httpRequestBase);
    }

    public com.qiniu.utils.d l(String str, f fVar, String str2, long j10, long j11, int i10, com.qiniu.auth.a aVar) {
        String str3 = str + "/bput/" + str2 + "/" + j11;
        b.a aVarI = i();
        b(aVarI, str3, fVar.p(j10 + j11, i10, aVarI), aVar);
        return aVarI;
    }

    public com.qiniu.utils.d m(f fVar, long j10, int i10, int i11, com.qiniu.auth.a aVar) {
        String str = j8.a.f103993b + "/mkblk/" + i10;
        b.a aVarI = i();
        b(aVarI, str, fVar.p(j10, i11, aVarI), new b(aVar, aVar, i10, fVar, j10, i11));
        return aVarI;
    }

    public com.qiniu.utils.d n(String str, long j10, String str2, Map<String, String> map, String str3, com.qiniu.auth.a aVar) {
        try {
            return b(i(), j8.a.f103993b + o(str, j10, str2, map), new StringEntity(str3), new C1032c(aVar, aVar, str, j10, str2, map, str3));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            aVar.b(new QiniuException(-5, "mkfile", e10));
            return null;
        }
    }

    public com.qiniu.utils.d[] p(f fVar, com.qiniu.resumableio.a aVar, com.qiniu.resumableio.b bVar, long j10, com.qiniu.auth.d dVar) {
        com.qiniu.utils.d[] dVarArr = {null};
        new a(bVar, (int) Math.min(fVar.h() - j10, this.f94524d), fVar, j10, dVarArr, aVar, dVar).c(-1);
        return dVarArr;
    }
}