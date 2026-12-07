package com.qiniu.android.http.dns;

import com.qiniu.android.common.f;
import com.qiniu.android.storage.t;
import com.qiniu.android.utils.a0;
import com.qiniu.android.utils.o;
import com.qiniu.android.utils.z;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DnsPrefetcher.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final g f93716i = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f93717a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f93723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f93724h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93719c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f93720d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashSet<String> f93721e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ConcurrentHashMap<String, List<k>> f93722f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f93718b = new l(com.qiniu.android.storage.g.d().f94124c);

    /* JADX INFO: compiled from: DnsPrefetcher.java */
    class a implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.common.h[] f93725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f93726b;

        a(com.qiniu.android.common.h[] hVarArr, a0 a0Var) {
            this.f93725a = hVarArr;
            this.f93726b = a0Var;
        }

        @Override // com.qiniu.android.common.f.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, com.qiniu.android.common.h hVar) {
            this.f93725a[0] = hVar;
            this.f93726b.b();
        }
    }

    private g() {
    }

    private boolean A() {
        c cVarL = l();
        if (cVarL == null) {
            return false;
        }
        String str = z.c() + "";
        String strA = com.qiniu.android.utils.a.a();
        if (strA == null) {
            return false;
        }
        d dVar = new d(str, strA, this.f93722f);
        D(dVar);
        byte[] bArrI = dVar.i();
        if (bArrI == null) {
            return false;
        }
        cVarL.b(dVar.a(), bArrI);
        return true;
    }

    private boolean C(byte[] bArr) {
        d dVarB = d.b(bArr);
        if (dVarB != null && dVarB.d() != null && dVarB.d().size() != 0) {
            this.f93722f.putAll(dVarB.d());
            dVarB.g(this.f93722f);
            D(dVarB);
        }
        return false;
    }

    private synchronized void D(d dVar) {
        this.f93720d = dVar;
    }

    private synchronized void E(boolean z10) {
        this.f93719c = z10;
    }

    private void h() {
        E(false);
    }

    private String[] i() {
        return (String[]) this.f93721e.toArray(new String[0]);
    }

    private String[] j(com.qiniu.android.storage.c cVar, com.qiniu.android.common.f fVar, t tVar) {
        List<String> list;
        if (fVar == null || tVar == null) {
            return null;
        }
        a0 a0Var = new a0();
        com.qiniu.android.common.h[] hVarArr = {null};
        fVar.c(cVar, tVar, new a(hVarArr, a0Var));
        a0Var.a();
        com.qiniu.android.common.h hVar = hVarArr[0];
        if (hVar == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        if (!o.a(hVar.f93558b)) {
            ArrayList<com.qiniu.android.common.g> arrayList2 = hVar.f93558b;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                com.qiniu.android.common.g gVar = arrayList2.get(i10);
                i10++;
                com.qiniu.android.common.g gVar2 = gVar;
                if (gVar2 != null && (list = gVar2.f93550h) != null) {
                    arrayList.addAll(list);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private synchronized b k() {
        try {
            if (this.f93717a == null) {
                this.f93717a = com.qiniu.android.storage.g.d().f94127f;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f93717a;
    }

    private synchronized c l() {
        if (this.f93723g == null) {
            try {
                this.f93723g = new c(com.qiniu.android.storage.g.d().f94128g);
            } catch (Exception unused) {
                this.f93723g = null;
            }
        }
        return this.f93723g;
    }

    private synchronized d m() {
        return this.f93720d;
    }

    public static g o() {
        return f93716i;
    }

    private String[] p() {
        return new String[]{"uplog.qbox.me"};
    }

    private void r(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f93722f.remove(str);
    }

    private boolean w(String str, b bVar) throws UnknownHostException {
        UnknownHostException unknownHostException;
        if (str != null && str.length() != 0) {
            List<k> list = this.f93722f.get(str);
            if (list != null && list.size() > 0 && !((e) list.get(0)).h()) {
                return true;
            }
            boolean z10 = bVar == k();
            ArrayList arrayList = new ArrayList();
            try {
                List<k> listLookup = bVar.lookup(str);
                if (listLookup != null && listLookup.size() > 0) {
                    for (k kVar : listLookup) {
                        arrayList.add(new e(kVar.b(), kVar.c(), Long.valueOf(kVar.e() != null ? kVar.e().longValue() : com.qiniu.android.storage.g.d().f94125d), z10 ? "customized" : kVar.d(), kVar.a()));
                    }
                }
                unknownHostException = null;
            } catch (UnknownHostException e10) {
                unknownHostException = e10;
            }
            if (arrayList.size() > 0) {
                this.f93722f.put(str, arrayList);
                return true;
            }
            if (unknownHostException != null) {
                throw unknownHostException;
            }
        }
        return false;
    }

    private void x(String[] strArr) {
        String[] strArrY;
        String[] strArrY2;
        int i10 = com.qiniu.android.storage.g.d().f94124c;
        String[] strArrY3 = y(strArr, k());
        if (strArrY3 == null || strArrY3.length == 0 || (strArrY = y(strArrY3, this.f93718b)) == null || strArrY.length == 0 || (strArrY2 = y(strArrY, new j(i10))) == null || strArrY2.length == 0) {
            return;
        }
        y(strArrY2, new m(i10));
        A();
    }

    private String[] y(String[] strArr, b bVar) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        if (bVar == null) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            boolean zW = false;
            for (int i10 = 0; i10 < com.qiniu.android.storage.g.d().f94123b; i10++) {
                try {
                    zW = w(str, bVar);
                } catch (UnknownHostException e10) {
                    this.f93724h = e10.toString();
                }
                if (zW) {
                    break;
                }
            }
            if (!zW) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private synchronized boolean z() {
        try {
            if (!s()) {
                return false;
            }
            if (t()) {
                return false;
            }
            String strA = com.qiniu.android.utils.a.a();
            if (strA == null || m() == null || !strA.equals(m().e())) {
                g();
            }
            E(true);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean B() {
        byte[] bArr;
        c cVarL = l();
        if (cVarL == null) {
            return false;
        }
        String strA = com.qiniu.android.utils.a.a();
        if (strA == null || strA.length() == 0 || (bArr = cVarL.get(strA)) == null) {
            return true;
        }
        return C(bArr);
    }

    public boolean a(String[] strArr) {
        boolean z10;
        if (strArr == null) {
            return false;
        }
        synchronized (this) {
            int size = this.f93721e.size();
            this.f93721e.addAll(Arrays.asList(strArr));
            z10 = this.f93721e.size() <= size;
        }
        if (z10) {
            return false;
        }
        d();
        return true;
    }

    @Deprecated
    public boolean b(com.qiniu.android.common.f fVar, t tVar) {
        return c(null, fVar, tVar);
    }

    public boolean c(com.qiniu.android.storage.c cVar, com.qiniu.android.common.f fVar, t tVar) {
        return a(j(cVar, fVar, tVar));
    }

    public void d() {
        String[] strArrI;
        if (z()) {
            synchronized (this) {
                strArrI = i();
            }
            x(strArrI);
            h();
        }
    }

    public void e() throws IOException {
        c cVarL = l();
        if (cVarL == null) {
            return;
        }
        cVarL.c();
    }

    public void f() throws IOException {
        g();
        e();
    }

    public void g() {
        this.f93722f.clear();
    }

    public List<k> n(String str) {
        List<k> list;
        if (s() && (list = this.f93722f.get(str)) != null && list.size() > 0 && ((e) list.get(0)).g()) {
            return list;
        }
        return null;
    }

    public void q(k kVar) {
        String strB;
        List<k> list;
        if (kVar == null || kVar.b() == null || (list = this.f93722f.get((strB = kVar.b()))) == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (k kVar2 : list) {
            if (!kVar2.c().equals(kVar2.c())) {
                arrayList.add(kVar2);
            }
        }
        this.f93722f.put(strB, arrayList);
    }

    public boolean s() {
        return com.qiniu.android.storage.g.d().f94122a;
    }

    public synchronized boolean t() {
        return this.f93719c;
    }

    public void u() {
        a(p());
    }

    public String v(String str) throws UnknownHostException {
        List<k> listN;
        List<k> listN2;
        if (str == null || str.length() == 0) {
            return null;
        }
        r(str);
        int i10 = com.qiniu.android.storage.g.d().f94124c;
        String[] strArrY = y(new String[]{str}, k());
        if ((strArrY == null || strArrY.length == 0) && (listN = n(str)) != null && listN.size() > 0) {
            return listN.get(0).d();
        }
        String[] strArrY2 = y(strArrY, new j(i10));
        if ((strArrY2 == null || strArrY2.length == 0) && (listN2 = n(str)) != null && listN2.size() > 0) {
            return listN2.get(0).d();
        }
        return null;
    }
}