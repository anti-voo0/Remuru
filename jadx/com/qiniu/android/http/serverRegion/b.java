package com.qiniu.android.http.serverRegion;

import com.qiniu.android.common.g;
import com.qiniu.android.http.dns.k;
import com.qiniu.android.http.request.i;
import com.qiniu.android.utils.o;
import com.qiniu.android.utils.q;
import com.qiniu.android.utils.s;
import com.qiniu.android.utils.w;
import com.qiniu.android.utils.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: UploadDomainRegion.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements com.qiniu.android.http.request.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f93984o = 86400;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f93988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.qiniu.android.http.serverRegion.d f93989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.qiniu.android.http.serverRegion.d f93990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<String> f93992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, d> f93993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<String> f93994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private HashMap<String, d> f93995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<String> f93996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<String, d> f93997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f93998n;

    /* JADX INFO: compiled from: UploadDomainRegion.java */
    class a implements d.a {
        a() {
        }

        @Override // com.qiniu.android.http.serverRegion.b.d.a
        public boolean a(String str, com.qiniu.android.http.serverRegion.c cVar, com.qiniu.android.http.serverRegion.c cVar2) {
            String strD = cVar2 == null ? null : cVar2.d();
            if ((b.this.f93986b || !z.p(strD)) && !f.d(f.a(str, strD), new com.qiniu.android.http.serverRegion.d[]{b.this.f93990f, f.c()}) && com.qiniu.android.http.serverRegion.a.b().d(str, strD)) {
                return com.qiniu.android.http.networkStatus.c.b(cVar2, cVar);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.http.serverRegion.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UploadDomainRegion.java */
    class C1017b implements d.a {
        C1017b() {
        }

        @Override // com.qiniu.android.http.serverRegion.b.d.a
        public boolean a(String str, com.qiniu.android.http.serverRegion.c cVar, com.qiniu.android.http.serverRegion.c cVar2) {
            String strD = cVar2 == null ? null : cVar2.d();
            if ((b.this.f93986b || !z.p(strD)) && !f.d(f.a(str, strD), new com.qiniu.android.http.serverRegion.d[]{b.this.f93989e, f.b()})) {
                return com.qiniu.android.http.networkStatus.c.b(cVar2, cVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadDomainRegion.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f94001a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f94002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<k> f94003c;

        protected c(String str, ArrayList<k> arrayList) {
            this.f94002b = str;
            this.f94003c = arrayList;
        }

        protected k a() {
            ArrayList<k> arrayList = this.f94003c;
            if (arrayList == null || arrayList.size() == 0) {
                return null;
            }
            int i10 = this.f94001a;
            if (i10 < 0 || i10 > this.f94003c.size() - 1) {
                this.f94001a = (int) (Math.random() * ((double) this.f94003c.size()));
            }
            return this.f94003c.get(this.f94001a);
        }
    }

    /* JADX INFO: compiled from: UploadDomainRegion.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f94004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected ArrayList<c> f94005b = new ArrayList<>();

        /* JADX INFO: compiled from: UploadDomainRegion.java */
        protected interface a {
            boolean a(String str, com.qiniu.android.http.serverRegion.c cVar, com.qiniu.android.http.serverRegion.c cVar2);
        }

        protected d(String str) {
            this.f94004a = str;
        }

        private void b() {
            List<k> listN;
            String strM;
            ArrayList<c> arrayList = this.f94005b;
            if ((arrayList != null && arrayList.size() > 0) || (listN = com.qiniu.android.http.dns.g.o().n(this.f94004a)) == null || listN.size() == 0) {
                return;
            }
            HashMap map = new HashMap();
            for (k kVar : listN) {
                String strC = kVar.c();
                if (strC != null && (strM = z.m(strC, this.f94004a)) != null) {
                    ArrayList arrayList2 = (ArrayList) map.get(strM);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(kVar);
                    map.put(strM, arrayList2);
                }
            }
            ArrayList<c> arrayList3 = new ArrayList<>();
            for (String str : map.keySet()) {
                arrayList3.add(new c(str, (ArrayList) map.get(str)));
            }
            this.f94005b = arrayList3;
        }

        synchronized void a() {
            this.f94005b = null;
        }

        protected com.qiniu.android.http.serverRegion.c c() {
            ArrayList<c> arrayList;
            String str = this.f94004a;
            if (str == null || str.length() == 0) {
                return null;
            }
            synchronized (this) {
                arrayList = this.f94005b;
            }
            if (arrayList == null || arrayList.size() <= 0) {
                String str2 = this.f94004a;
                return new com.qiniu.android.http.serverRegion.c(str2, str2, null, null, null);
            }
            k kVarA = arrayList.get((int) (Math.random() * ((double) arrayList.size()))).a();
            String str3 = this.f94004a;
            return new com.qiniu.android.http.serverRegion.c(str3, str3, kVarA.c(), kVarA.d(), kVarA.a());
        }

        protected com.qiniu.android.http.serverRegion.c d(a aVar) {
            ArrayList<c> arrayList;
            String str = this.f94004a;
            com.qiniu.android.http.serverRegion.c cVar = null;
            if (str != null && str.length() != 0) {
                synchronized (this) {
                    try {
                        ArrayList<c> arrayList2 = this.f94005b;
                        if (arrayList2 == null || arrayList2.size() == 0) {
                            b();
                        }
                        arrayList = this.f94005b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (arrayList != null && arrayList.size() > 0) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        c cVar2 = arrayList.get(i10);
                        i10++;
                        k kVarA = cVar2.a();
                        String str2 = this.f94004a;
                        com.qiniu.android.http.serverRegion.c cVar3 = new com.qiniu.android.http.serverRegion.c(str2, str2, kVarA.c(), kVarA.d(), kVarA.a());
                        if (aVar == null || aVar.a(this.f94004a, cVar, cVar3)) {
                            cVar = cVar3;
                        }
                        if (aVar == null) {
                            break;
                        }
                    }
                    return cVar;
                }
                String str3 = this.f94004a;
                com.qiniu.android.http.serverRegion.c cVar4 = new com.qiniu.android.http.serverRegion.c(str3, str3, null, null, null);
                if (aVar == null || aVar.a(str3, null, cVar4)) {
                    return cVar4;
                }
            }
            return null;
        }
    }

    @Deprecated
    public b() {
        this(null);
    }

    private boolean i() {
        return com.qiniu.android.storage.g.d().f94140s;
    }

    private HashMap<String, d> j(List<String> list) {
        HashMap<String, d> map = new HashMap<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            map.put(str, new d(str));
        }
        return map;
    }

    private void k(com.qiniu.android.http.e eVar, com.qiniu.android.http.request.e eVar2) {
        if (eVar == null || eVar2 == null || eVar2.f() == null) {
            return;
        }
        String strA = f.a(eVar2.a(), eVar2.d());
        if (eVar2.i()) {
            if (eVar.r() || !eVar.a() || eVar.p()) {
                this.f93987c = true;
                this.f93990f.a(strA, com.qiniu.android.storage.g.d().f94136o);
            }
            if (com.qiniu.android.http.request.e.f93853c.equals(eVar.f93758b) || eVar.p()) {
                this.f93987c = true;
                f.c().a(strA, com.qiniu.android.storage.g.d().f94135n);
                return;
            }
            return;
        }
        if (eVar.r() || !eVar.a() || eVar.p()) {
            this.f93987c = true;
            q.k("partial freeze server host:" + w.k(eVar2.a()) + " ip:" + w.k(eVar2.d()));
            this.f93989e.a(strA, com.qiniu.android.storage.g.d().f94136o);
        }
        if (eVar.p()) {
            this.f93987c = true;
            q.k("global freeze server host:" + w.k(eVar2.a()) + " ip:" + w.k(eVar2.d()));
            f.b().a(strA, com.qiniu.android.storage.g.d().f94135n);
        }
    }

    private void l(com.qiniu.android.http.request.e eVar) {
        if (eVar == null || eVar.f() == null) {
            return;
        }
        String strA = f.a(eVar.a(), eVar.d());
        this.f93989e.d(strA);
        this.f93990f.d(strA);
    }

    @Override // com.qiniu.android.http.request.d
    public g a() {
        return this.f93998n;
    }

    @Override // com.qiniu.android.http.request.d
    public void b(g gVar) {
        if (gVar == null) {
            return;
        }
        this.f93998n = gVar;
        this.f93988d = false;
        this.f93986b = gVar.f93545c;
        ArrayList<String> arrayList = new ArrayList<>();
        List list = gVar.f93547e;
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f93996l = arrayList;
        this.f93997m = j(arrayList);
        ArrayList<String> arrayList2 = new ArrayList<>();
        List list2 = gVar.f93546d;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        this.f93992h = arrayList2;
        this.f93993i = j(arrayList2);
        ArrayList<String> arrayList3 = new ArrayList<>();
        List list3 = gVar.f93548f;
        if (list3 != null) {
            arrayList3.addAll(list3);
        }
        this.f93994j = arrayList3;
        this.f93995k = j(arrayList3);
        q.k("region :" + w.k(arrayList2));
        q.k("region old:" + w.k(arrayList3));
    }

    @Override // com.qiniu.android.http.request.d
    public boolean c(com.qiniu.android.http.request.d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.a() == null && a() == null) {
            return true;
        }
        if (dVar.a() == null || a() == null) {
            return false;
        }
        if (dVar.a().e() == null && a().e() == null) {
            return true;
        }
        return (dVar.a().e() == null || a().e() == null || !dVar.a().e().equals(a().e())) ? false : true;
    }

    @Override // com.qiniu.android.http.request.d
    public void d(String str) {
        d dVar;
        d dVar2;
        if (str == null) {
            return;
        }
        HashMap<String, d> map = this.f93993i;
        if (map != null && map.get(str) != null && (dVar2 = this.f93993i.get(str)) != null) {
            dVar2.a();
        }
        HashMap<String, d> map2 = this.f93995k;
        if (map2 == null || map2.get(str) == null || (dVar = this.f93995k.get(str)) == null) {
            return;
        }
        dVar.a();
    }

    @Override // com.qiniu.android.http.request.d
    public com.qiniu.android.http.request.e e(i iVar, com.qiniu.android.http.e eVar, com.qiniu.android.http.request.e eVar2) {
        int i10;
        boolean z10;
        com.qiniu.android.http.serverRegion.c cVar;
        com.qiniu.android.http.serverRegion.c cVar2 = null;
        if (!this.f93988d && iVar != null) {
            k(eVar, eVar2);
            synchronized (this) {
                try {
                    i10 = 0;
                    if (this.f93991g && eVar != null && eVar.x()) {
                        this.f93991g = false;
                    }
                    z10 = this.f93991g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            if (!iVar.c()) {
                if (z10 && !o.a(this.f93996l) && !s.a(this.f93997m)) {
                    arrayList.addAll(this.f93996l);
                    map.putAll(this.f93997m);
                }
                if (!o.a(this.f93992h) && !s.a(this.f93993i)) {
                    arrayList.addAll(this.f93992h);
                    map.putAll(this.f93993i);
                }
            } else if (!o.a(this.f93994j) && !s.a(this.f93995k)) {
                arrayList.addAll(this.f93994j);
                map.putAll(this.f93995k);
            }
            if (!o.a(arrayList) && !s.a(map)) {
                if (i() && iVar.b()) {
                    int size = arrayList.size();
                    int i11 = 0;
                    cVar = null;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        d dVar = (d) map.get((String) obj);
                        if (dVar != null) {
                            com.qiniu.android.http.serverRegion.c cVarD = dVar.d(new a());
                            if (cVarD != null) {
                                cVarD.j(com.qiniu.android.http.request.e.f93853c);
                            }
                            cVar = (com.qiniu.android.http.serverRegion.c) com.qiniu.android.http.networkStatus.c.a(cVarD, cVar);
                            if (cVar != null) {
                                break;
                            }
                        }
                    }
                } else {
                    cVar = null;
                }
                int size2 = arrayList.size();
                while (i10 < size2) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    d dVar2 = (d) map.get((String) obj2);
                    if (dVar2 != null) {
                        com.qiniu.android.http.serverRegion.c cVarD2 = dVar2.d(new C1017b());
                        if (cVarD2 != null) {
                            cVarD2.j(com.qiniu.android.http.request.e.f93852b);
                        }
                        cVar2 = (com.qiniu.android.http.serverRegion.c) com.qiniu.android.http.networkStatus.c.a(cVarD2, cVar2);
                        if (cVar2 != null) {
                            break;
                        }
                    }
                }
                com.qiniu.android.http.serverRegion.c cVarC = (com.qiniu.android.http.serverRegion.c) com.qiniu.android.http.networkStatus.c.a(cVar, cVar2);
                if (cVarC == null && !this.f93987c && !arrayList.isEmpty()) {
                    d dVar3 = (d) map.get((String) arrayList.get((int) (Math.random() * ((double) arrayList.size()))));
                    if (dVar3 != null && (cVarC = dVar3.c()) != null) {
                        cVarC.j(com.qiniu.android.http.request.e.f93852b);
                    }
                    l(cVarC);
                }
                if (cVarC == null) {
                    this.f93988d = true;
                    q.k("get server host:null ip:null");
                    return cVarC;
                }
                q.k("get server host:" + w.k(cVarC.a()) + " ip:" + w.k(cVarC.d()));
                return cVarC;
            }
        }
        return null;
    }

    @Override // com.qiniu.android.http.request.d
    public boolean isValid() {
        if (this.f93988d) {
            return false;
        }
        if (this.f93992h.isEmpty() && this.f93994j.isEmpty()) {
            return this.f93991g && !this.f93996l.isEmpty();
        }
        return true;
    }

    public b(com.qiniu.android.storage.c cVar) {
        this.f93989e = new com.qiniu.android.http.serverRegion.d();
        this.f93990f = new com.qiniu.android.http.serverRegion.d();
        this.f93991g = false;
        if (cVar != null) {
            this.f93991g = cVar.f94069m;
        }
    }
}