package com.qiniu.android.storage;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.net.Uri;
import com.qiniu.android.storage.a;
import com.qiniu.android.storage.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.storage.c f94324a;

    /* JADX INFO: compiled from: UploadManager.java */
    class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f94325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.utils.a0 f94326b;

        a(ArrayList arrayList, com.qiniu.android.utils.a0 a0Var) {
            this.f94325a = arrayList;
            this.f94326b = a0Var;
        }

        @Override // com.qiniu.android.storage.p
        public void a(String str, com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            if (eVar != null) {
                this.f94325a.add(eVar);
            }
            this.f94326b.b();
        }
    }

    /* JADX INFO: compiled from: UploadManager.java */
    class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f94328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.utils.a0 f94329b;

        b(ArrayList arrayList, com.qiniu.android.utils.a0 a0Var) {
            this.f94328a = arrayList;
            this.f94329b = a0Var;
        }

        @Override // com.qiniu.android.storage.p
        public void a(String str, com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            if (eVar != null) {
                this.f94328a.add(eVar);
            }
            this.f94329b.b();
        }
    }

    /* JADX INFO: compiled from: UploadManager.java */
    class c implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f94331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f94332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f94333c;

        c(String str, byte[] bArr, p pVar) {
            this.f94331a = str;
            this.f94332b = bArr;
            this.f94333c = pVar;
        }

        @Override // com.qiniu.android.storage.a.b
        public void a(com.qiniu.android.http.e eVar, String str, com.qiniu.android.http.metrics.d dVar, JSONObject jSONObject) {
            z.this.c(this.f94331a, str, this.f94332b, eVar, jSONObject, dVar, this.f94333c);
        }
    }

    /* JADX INFO: compiled from: UploadManager.java */
    class d implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f94335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f94336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f94337c;

        d(String str, b0 b0Var, p pVar) {
            this.f94335a = str;
            this.f94336b = b0Var;
            this.f94337c = pVar;
        }

        @Override // com.qiniu.android.storage.a.b
        public void a(com.qiniu.android.http.e eVar, String str, com.qiniu.android.http.metrics.d dVar, JSONObject jSONObject) {
            z.this.c(this.f94335a, str, this.f94336b, eVar, jSONObject, dVar, this.f94337c);
        }
    }

    /* JADX INFO: compiled from: UploadManager.java */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f94339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f94340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.e f94341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSONObject f94342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.utils.a0 f94343e;

        e(p pVar, String str, com.qiniu.android.http.e eVar, JSONObject jSONObject, com.qiniu.android.utils.a0 a0Var) {
            this.f94339a = pVar;
            this.f94340b = str;
            this.f94341c = eVar;
            this.f94342d = jSONObject;
            this.f94343e = a0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f94339a.a(this.f94340b, this.f94341c, this.f94342d);
            this.f94343e.b();
        }
    }

    public z(n nVar) {
        this(nVar, null);
    }

    private boolean b(String str, String str2, Object obj, p pVar) {
        if (pVar == null) {
            throw new NullPointerException("complete handler is null");
        }
        com.qiniu.android.http.e eVarI = obj == null ? com.qiniu.android.http.e.I("no input data") : ((obj instanceof byte[]) && ((byte[]) obj).length == 0) ? com.qiniu.android.http.e.I("no input data") : (str2 == null || str2.length() == 0) ? com.qiniu.android.http.e.i(-5, "no token") : null;
        if (eVarI == null) {
            return false;
        }
        c(str2, str, null, eVarI, eVarI.f93768l, null, pVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2, Object obj, com.qiniu.android.http.e eVar, JSONObject jSONObject, com.qiniu.android.http.metrics.d dVar, p pVar) {
        k(str2, obj, eVar, dVar, str);
        if (pVar != null) {
            com.qiniu.android.utils.a0 a0Var = new com.qiniu.android.utils.a0();
            com.qiniu.android.utils.b.g(new e(pVar, str2, eVar, jSONObject, a0Var));
            a0Var.a();
        }
    }

    private void i(byte[] bArr, String str, String str2, String str3, a0 a0Var, p pVar) {
        t tVarJ = t.j(str3);
        if (tVarJ == null || !tVarJ.f()) {
            c(str3, str2, bArr, com.qiniu.android.http.e.i(-5, "invalid token"), null, null, pVar);
            return;
        }
        com.qiniu.android.storage.c cVar = this.f94324a;
        com.qiniu.android.http.dns.f.b(cVar, cVar.f94057a, tVarJ);
        com.qiniu.android.storage.serverConfig.c.m(str3);
        com.qiniu.android.utils.b.e(new f(bArr, str2, str, tVarJ, a0Var, this.f94324a, new c(str3, bArr, pVar)));
    }

    private void j(b0 b0Var, String str, String str2, a0 a0Var, p pVar) {
        byte[] bArrG;
        h hVar;
        if (b(str, str2, b0Var, pVar)) {
            return;
        }
        t tVarJ = t.j(str2);
        if (tVarJ == null || !tVarJ.f()) {
            c(str2, str, b0Var, com.qiniu.android.http.e.i(-5, "invalid token"), null, null, pVar);
            return;
        }
        com.qiniu.android.storage.c cVar = this.f94324a;
        com.qiniu.android.http.dns.f.b(cVar, cVar.f94057a, tVarJ);
        com.qiniu.android.storage.serverConfig.c.m(str2);
        if (b0Var.e() != 0 && (b0Var.e() <= 0 || b0Var.e() > this.f94324a.f94059c)) {
            com.qiniu.android.storage.c cVar2 = this.f94324a;
            String strB = (cVar2.f94071o == null || (hVar = cVar2.f94072p) == null) ? str : hVar.b(str, b0Var.d());
            d dVar = new d(str2, b0Var, pVar);
            com.qiniu.android.storage.c cVar3 = this.f94324a;
            if (cVar3.f94066j) {
                com.qiniu.android.utils.b.e(new com.qiniu.android.storage.b(b0Var, str, tVarJ, a0Var, cVar3, cVar3.f94071o, strB, dVar));
                return;
            } else {
                com.qiniu.android.utils.b.e(new j(b0Var, str, tVarJ, a0Var, cVar3, cVar3.f94071o, strB, dVar));
                return;
            }
        }
        com.qiniu.android.http.e eVar = null;
        try {
            try {
                bArrG = b0Var.g((int) b0Var.e(), 0L);
            } catch (IOException e10) {
                com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-7, "get upload file data error:" + e10.getMessage());
                b0Var.a();
                eVar = eVarI;
                bArrG = null;
            }
            if (eVar == null) {
                i(bArrG, b0Var.c(), str, str2, a0Var, pVar);
            } else {
                c(str2, str, b0Var, eVar, null, null, pVar);
            }
        } finally {
            b0Var.a();
        }
    }

    private void k(String str, Object obj, com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.d dVar, String str2) {
        com.qiniu.android.http.metrics.c cVarH;
        t tVarJ = t.j(str2);
        if (tVarJ == null || !tVarJ.f()) {
            return;
        }
        com.qiniu.android.http.metrics.d dVar2 = dVar != null ? dVar : new com.qiniu.android.http.metrics.d(null);
        com.qiniu.android.collect.b bVar = new com.qiniu.android.collect.b();
        bVar.e("quality", "log_type");
        bVar.e(dVar2.h(), "up_type");
        bVar.e(Long.valueOf(com.qiniu.android.utils.z.c() / 1000), "up_time");
        bVar.e(com.qiniu.android.collect.b.a(eVar), "result");
        bVar.e(str, "target_key");
        bVar.e(tVarJ.f94257c, "target_bucket");
        bVar.e(Long.valueOf(dVar2.d()), "total_elapsed_time");
        if (dVar2.g() != null) {
            bVar.e(Long.valueOf(dVar2.g().d()), "uc_query_elapsed_time");
        }
        bVar.e(dVar2.k(), "requests_count");
        bVar.e(dVar2.j(), "regions_count");
        bVar.e(dVar2.f(), "bytes_sent");
        bVar.e(com.qiniu.android.utils.z.t(), "os_name");
        bVar.e(com.qiniu.android.utils.z.u(), "os_version");
        bVar.e("Android", "sdk_name");
        bVar.e("8.8.0", "sdk_version");
        com.qiniu.android.http.metrics.b bVarI = dVar2.i();
        if (bVarI != null && (cVarH = bVarI.h()) != null) {
            bVar.e(cVarH.r(), "hijacking");
        }
        String strC = com.qiniu.android.collect.b.c(eVar);
        bVar.e(strC, "error_type");
        if (eVar != null && strC != null) {
            String str3 = eVar.f93763g;
            if (str3 == null) {
                str3 = eVar.f93759c;
            }
            bVar.e(str3, "error_description");
        }
        long jE = obj instanceof b0 ? ((b0) obj).e() : obj instanceof byte[] ? ((byte[]) obj).length : 0L;
        bVar.e(Long.valueOf(jE), "file_size");
        if (obj != null && eVar.s() && dVar.d() > 0 && jE > 0) {
            bVar.e(com.qiniu.android.utils.z.a(Long.valueOf(jE), Long.valueOf(dVar.d())), "perceptive_speed");
        }
        com.qiniu.android.collect.c.o().q(bVar, str2);
    }

    private com.qiniu.android.http.e m(b0 b0Var, String str, String str2, a0 a0Var) {
        com.qiniu.android.utils.a0 a0Var2 = new com.qiniu.android.utils.a0();
        ArrayList arrayList = new ArrayList();
        b bVar = new b(arrayList, a0Var2);
        if (!b(str, str2, b0Var, bVar)) {
            j(b0Var, str, str2, a0Var, bVar);
        }
        a0Var2.a();
        if (arrayList.size() > 0) {
            return (com.qiniu.android.http.e) arrayList.get(0);
        }
        return null;
    }

    @TargetApi(19)
    public void d(Uri uri, ContentResolver contentResolver, String str, String str2, p pVar, a0 a0Var) {
        if (b(str, str2, uri, pVar)) {
            return;
        }
        j(new e0(uri, contentResolver), str, str2, a0Var, pVar);
    }

    public void e(File file, String str, String str2, p pVar, a0 a0Var) {
        if (b(str, str2, file, pVar)) {
            return;
        }
        j(new c0(file), str, str2, a0Var, pVar);
    }

    public void f(InputStream inputStream, String str, long j10, String str2, String str3, String str4, p pVar, a0 a0Var) {
        if (b(str3, str4, inputStream, pVar)) {
            return;
        }
        d0 d0Var = new d0(inputStream);
        d0Var.k(str);
        d0Var.m(j10);
        d0Var.j(str2);
        j(d0Var, str3, str4, a0Var, pVar);
    }

    public void g(String str, String str2, String str3, p pVar, a0 a0Var) {
        if (b(str2, str3, str, pVar)) {
            return;
        }
        e(new File(str), str2, str3, pVar, a0Var);
    }

    public void h(byte[] bArr, String str, String str2, p pVar, a0 a0Var) {
        if (b(str, str2, bArr, pVar)) {
            return;
        }
        i(bArr, null, str, str2, a0Var, pVar);
    }

    @TargetApi(19)
    public com.qiniu.android.http.e l(Uri uri, ContentResolver contentResolver, String str, String str2, a0 a0Var) {
        return m(new e0(uri, contentResolver), str, str2, a0Var);
    }

    public com.qiniu.android.http.e n(File file, String str, String str2, a0 a0Var) {
        return m(new c0(file), str, str2, a0Var);
    }

    public com.qiniu.android.http.e o(InputStream inputStream, String str, long j10, String str2, String str3, String str4, a0 a0Var) {
        d0 d0Var = new d0(inputStream);
        d0Var.k(str);
        d0Var.m(j10);
        d0Var.j(str2);
        return m(d0Var, str3, str4, a0Var);
    }

    public com.qiniu.android.http.e p(String str, String str2, String str3, a0 a0Var) {
        return n(new File(str), str2, str3, a0Var);
    }

    public com.qiniu.android.http.e q(byte[] bArr, String str, String str2, a0 a0Var) {
        com.qiniu.android.utils.a0 a0Var2 = new com.qiniu.android.utils.a0();
        ArrayList arrayList = new ArrayList();
        a aVar = new a(arrayList, a0Var2);
        if (!b(str, str2, bArr, aVar)) {
            i(bArr, null, str, str2, a0Var, aVar);
        }
        a0Var2.a();
        if (arrayList.size() > 0) {
            return (com.qiniu.android.http.e) arrayList.get(0);
        }
        return null;
    }

    public z(n nVar, h hVar) {
        c.b bVar = new c.b();
        bVar.D(nVar, hVar);
        this(bVar.w());
    }

    public z() {
        this(new c.b().w());
    }

    public z(com.qiniu.android.storage.c cVar) {
        this.f94324a = cVar == null ? new c.b().w() : cVar;
        com.qiniu.android.http.dns.f.d();
        com.qiniu.android.http.dns.f.e();
        com.qiniu.android.storage.serverConfig.c.n();
    }
}