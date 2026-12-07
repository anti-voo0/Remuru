package com.qiniu.resumableio;

import android.content.Context;
import android.net.Uri;
import androidx.camera.core.processing.util.e;
import com.qiniu.utils.QiniuException;
import com.qiniu.utils.f;
import java.io.File;
import java.lang.reflect.Array;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResumableIO.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f94549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static HashMap<Integer, com.qiniu.utils.d> f94550d = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.qiniu.resumableio.c f94551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f94552b = 4194304;

    /* JADX INFO: compiled from: ResumableIO.java */
    class a extends com.qiniu.auth.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f94553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94554c;

        a(f fVar, com.qiniu.auth.d dVar) {
            this.f94553b = fVar;
            this.f94554c = dVar;
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            this.f94554c.a(j10, j11);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            this.f94553b.close();
            this.f94554c.b(qiniuException);
        }

        @Override // com.qiniu.auth.a
        public void d(Object obj) {
            this.f94554c.d(obj);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            this.f94553b.close();
            this.f94554c.f(jSONObject);
        }
    }

    /* JADX INFO: compiled from: ResumableIO.java */
    class b implements com.qiniu.utils.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.d[][] f94556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean[] f94557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.qiniu.resumableio.a f94559d;

        b(com.qiniu.utils.d[][] dVarArr, boolean[] zArr, com.qiniu.auth.d dVar, com.qiniu.resumableio.a aVar) {
            this.f94556a = dVarArr;
            this.f94557b = zArr;
            this.f94558c = dVar;
            this.f94559d = aVar;
        }

        @Override // com.qiniu.utils.d
        public boolean cancel(boolean z10) {
            com.qiniu.utils.d dVar;
            for (com.qiniu.utils.d[] dVarArr : this.f94556a) {
                if (dVarArr != null && (dVar = dVarArr[0]) != null) {
                    dVar.cancel(true);
                }
            }
            this.f94557b[0] = true;
            this.f94558c.d(this.f94559d);
            return false;
        }
    }

    /* JADX INFO: compiled from: ResumableIO.java */
    class c extends com.qiniu.auth.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f94561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.qiniu.resumableio.a f94562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f94563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f94564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f94565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ com.qiniu.auth.d f94566g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean[] f94567h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int[] f94568i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f94569j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ long[] f94570k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ com.qiniu.utils.d[][] f94571l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f94572m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, com.qiniu.resumableio.a aVar, int i11, String str, f fVar, com.qiniu.auth.d dVar, boolean[] zArr, int[] iArr, int i12, long[] jArr, com.qiniu.utils.d[][] dVarArr, long j10) {
            super(i10);
            this.f94562c = aVar;
            this.f94563d = i11;
            this.f94564e = str;
            this.f94565f = fVar;
            this.f94566g = dVar;
            this.f94567h = zArr;
            this.f94568i = iArr;
            this.f94569j = i12;
            this.f94570k = jArr;
            this.f94571l = dVarArr;
            this.f94572m = j10;
            this.f94561b = 5;
        }

        private void g() {
            String strSubstring = "";
            for (com.qiniu.resumableio.b bVar : this.f94562c.f94513b) {
                StringBuilder sbA = e.a(strSubstring, ",");
                sbA.append(bVar.f94517a);
                strSubstring = sbA.toString();
            }
            if (strSubstring.length() > 0) {
                strSubstring = strSubstring.substring(1);
            }
            d.this.l(Integer.valueOf(this.f94563d));
            com.qiniu.resumableio.c cVar = d.this.f94551a;
            String str = this.f94564e;
            long jH = this.f94565f.h();
            com.qiniu.resumableio.a aVar = this.f94562c;
            cVar.n(str, jH, aVar.f94514c, aVar.f94512a, strSubstring, this.f94566g);
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void a(long j10, long j11) {
            if (this.f94567h[0]) {
                return;
            }
            long[] jArr = this.f94570k;
            jArr[this.f94451a] = j10;
            long j12 = 0;
            for (long j13 : jArr) {
                j12 += j13;
            }
            this.f94566g.a(j12, this.f94565f.h());
        }

        @Override // com.qiniu.auth.a, com.qiniu.utils.e
        public void b(QiniuException qiniuException) {
            if (this.f94567h[0]) {
                qiniuException.printStackTrace();
                return;
            }
            int i10 = this.f94561b - 1;
            this.f94561b = i10;
            if (i10 <= 0 || (qiniuException.getMessage() != null && qiniuException.getMessage().contains("Unauthorized"))) {
                d.this.l(Integer.valueOf(this.f94563d));
                this.f94567h[0] = true;
                this.f94566g.b(qiniuException);
                return;
            }
            if (qiniuException.getMessage() != null && qiniuException.getMessage().contains("invalid BlockCtx")) {
                long[] jArr = this.f94570k;
                int i11 = this.f94451a;
                jArr[i11] = 0;
                this.f94562c.f94513b[i11] = new com.qiniu.resumableio.b();
            }
            com.qiniu.utils.d[][] dVarArr = this.f94571l;
            int i12 = this.f94451a;
            com.qiniu.resumableio.c cVar = d.this.f94551a;
            f fVar = this.f94565f;
            com.qiniu.resumableio.a aVar = this.f94562c;
            dVarArr[i12] = cVar.p(fVar, aVar, aVar.f94513b[i12], this.f94572m, this);
        }

        @Override // com.qiniu.auth.d
        public void f(JSONObject jSONObject) {
            if (this.f94567h[0]) {
                return;
            }
            int[] iArr = this.f94568i;
            int i10 = iArr[0] + 1;
            iArr[0] = i10;
            if (i10 != this.f94569j) {
                return;
            }
            g();
        }
    }

    public d(String str) {
        this.f94551a = new com.qiniu.resumableio.c(com.qiniu.auth.b.h(), str);
    }

    public static d b(String str) {
        return new d(new com.qiniu.resumableio.c(com.qiniu.auth.b.h(), str));
    }

    private synchronized Integer c(com.qiniu.utils.d dVar) {
        int i10;
        f94550d.put(Integer.valueOf(f94549c), dVar);
        i10 = f94549c;
        f94549c = i10 + 1;
        return Integer.valueOf(i10);
    }

    public static int e(String str, String str2, f fVar, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        return b(str).d(str2, fVar, aVar, dVar);
    }

    private int f(String str, f fVar, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        return d(str, fVar, aVar, new a(fVar, dVar));
    }

    public static int g(String str, String str2, f fVar, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        b(str);
        return g(str, str2, fVar, aVar, dVar);
    }

    public static int i(Context context, String str, String str2, Uri uri, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        return b(str).h(context, str2, uri, aVar, dVar);
    }

    public static int k(String str, String str2, File file, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        return b(str).j(str2, file, aVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l(Integer num) {
        f94550d.remove(num);
    }

    public static synchronized void m(int i10) {
        com.qiniu.utils.d dVar = f94550d.get(Integer.valueOf(i10));
        if (dVar == null) {
            return;
        }
        dVar.cancel(true);
        f94550d.remove(Integer.valueOf(i10));
    }

    public int d(String str, f fVar, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        boolean z10;
        com.qiniu.resumableio.b bVar;
        boolean[] zArr;
        boolean z11;
        int i10;
        int i11;
        d dVar2 = this;
        boolean z12 = true;
        long jH = fVar.h();
        long j10 = dVar2.f94552b;
        int i12 = (int) (((jH + j10) - 1) / j10);
        if (aVar.f94513b == null) {
            aVar.f94513b = new com.qiniu.resumableio.b[i12];
        }
        aVar.f94516e = fVar.h();
        int[] iArr = {0};
        long[] jArr = new long[i12];
        com.qiniu.utils.d[][] dVarArr = (com.qiniu.utils.d[][]) Array.newInstance((Class<?>) com.qiniu.utils.d.class, i12, 1);
        boolean[] zArr2 = {false};
        com.qiniu.resumableio.a aVar2 = aVar;
        int iIntValue = dVar2.c(dVar2.new b(dVarArr, zArr2, dVar, aVar)).intValue();
        int i13 = 0;
        while (i13 < i12) {
            com.qiniu.resumableio.b[] bVarArr = aVar2.f94513b;
            com.qiniu.resumableio.b bVar2 = bVarArr[i13];
            if (bVar2 != null) {
                long j11 = bVar2.f94521e;
                jArr[i13] = j11;
                z10 = z12;
                bVar = bVar2;
                if (j11 == dVar2.f94552b) {
                    iArr[0] = iArr[0] + 1;
                    i11 = i13;
                    zArr = zArr2;
                    i10 = iIntValue;
                    z11 = z10;
                }
                i13 = i11 + 1;
                dVar2 = this;
                aVar2 = aVar;
                iIntValue = i10;
                zArr2 = zArr;
                z12 = z11;
            } else {
                z10 = z12;
                bVar = bVar2;
            }
            if (bVar == null) {
                bVarArr[i13] = new com.qiniu.resumableio.b();
            }
            long j12 = dVar2.f94552b * i13;
            com.qiniu.resumableio.c cVar = dVar2.f94551a;
            com.qiniu.resumableio.b bVar3 = bVarArr[i13];
            int i14 = i13;
            zArr = zArr2;
            z11 = z10;
            c cVar2 = dVar2.new c(i14, aVar, iIntValue, str, fVar, dVar, zArr, iArr, i12, jArr, dVarArr, j12);
            i10 = iIntValue;
            i11 = i14;
            dVarArr[i11] = cVar.p(fVar, aVar, bVar3, j12, cVar2);
            i13 = i11 + 1;
            dVar2 = this;
            aVar2 = aVar;
            iIntValue = i10;
            zArr2 = zArr;
            z12 = z11;
        }
        return iIntValue;
    }

    public int h(Context context, String str, Uri uri, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        File fileB = com.qiniu.utils.c.b(context, uri);
        if (fileB.exists()) {
            return f(str, f.e(fileB), aVar, dVar);
        }
        dVar.b(QiniuException.b(uri.toString()));
        return -1;
    }

    public int j(String str, File file, com.qiniu.resumableio.a aVar, com.qiniu.auth.d dVar) {
        return f(str, f.e(file), aVar, dVar);
    }

    public d(com.qiniu.resumableio.c cVar) {
        this.f94551a = cVar;
    }
}