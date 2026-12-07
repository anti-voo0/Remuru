package com.qiniu.android.dns;

import com.qiniu.android.dns.http.DomainNotOwn;
import com.qiniu.android.dns.local.c;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DnsManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.dns.c[] f93562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.qiniu.android.dns.util.a<String, f[]> f93563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.qiniu.android.dns.local.c f93564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f93565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile e f93566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile int f93567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f93568g;

    /* JADX INFO: compiled from: DnsManager.java */
    private static class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f93569a;

        private b() {
            this.f93569a = new AtomicInteger();
        }

        @Override // com.qiniu.android.dns.g
        public f[] a(f[] fVarArr) {
            return fVarArr;
        }
    }

    /* JADX INFO: compiled from: DnsManager.java */
    public interface c {
        void a(Exception exc, String str);
    }

    public a(e eVar, com.qiniu.android.dns.c[] cVarArr) {
        this(eVar, cVarArr, null);
    }

    private void a() {
        synchronized (this.f93563b) {
            this.f93563b.clear();
        }
    }

    private static f[] b(f[] fVarArr) {
        String str;
        if (fVarArr == null || fVarArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            if (fVar != null && (str = fVar.f93646a) != null && str.length() > 0 && !fVar.d()) {
                arrayList.add(fVar);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }

    public static boolean c() {
        try {
            String id2 = TimeZone.getDefault().getID();
            if (!"Asia/Shanghai".equals(id2) && !"Asia/Chongqing".equals(id2) && !"Asia/Harbin".equals(id2)) {
                if (!"Asia/Urumqi".equals(id2)) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private f[] j(com.qiniu.android.dns.b bVar) throws IOException {
        f[] fVarArrB;
        f[] fVarArrB2;
        if (bVar.f93573d && (fVarArrB2 = b(this.f93564c.d(bVar, this.f93566e))) != null && fVarArrB2.length > 0) {
            return fVarArrB2;
        }
        synchronized (this.f93563b) {
            try {
                if (this.f93566e.equals(e.f93637l) && d.b()) {
                    this.f93563b.clear();
                    synchronized (this.f93562a) {
                        this.f93567f = 0;
                    }
                } else {
                    f[] fVarArrB3 = b(this.f93563b.get(bVar.f93570a));
                    if (fVarArrB3 != null && fVarArrB3.length > 0) {
                        return fVarArrB3;
                    }
                }
                int i10 = this.f93567f;
                f[] fVarArrA = null;
                IOException e10 = null;
                int i11 = 0;
                while (true) {
                    com.qiniu.android.dns.c[] cVarArr = this.f93562a;
                    if (i11 >= cVarArr.length) {
                        break;
                    }
                    int length = (i10 + i11) % cVarArr.length;
                    e eVar = this.f93566e;
                    String strA = d.a();
                    try {
                        fVarArrA = this.f93562a[length].a(bVar, this.f93566e);
                    } catch (DomainNotOwn unused) {
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        c cVar = this.f93568g;
                        if (cVar != null) {
                            cVar.a(e10, bVar.f93570a);
                        }
                    } catch (Exception e12) {
                        IOException iOException = new IOException(e12);
                        e12.printStackTrace();
                        c cVar2 = this.f93568g;
                        if (cVar2 != null) {
                            cVar2.a(e12, bVar.f93570a);
                        }
                        e10 = iOException;
                    }
                    String strA2 = d.a();
                    if (this.f93566e != eVar || ((fVarArrA != null && fVarArrA.length != 0) || !strA.equals(strA2))) {
                        break;
                    }
                    synchronized (this.f93562a) {
                        try {
                            if (this.f93567f == i10) {
                                this.f93567f++;
                                if (this.f93567f == this.f93562a.length) {
                                    this.f93567f = 0;
                                }
                            }
                        } finally {
                        }
                    }
                    i11++;
                }
                if (fVarArrA != null && fVarArrA.length != 0) {
                    f[] fVarArrN = n(fVarArrA);
                    if (fVarArrN.length == 0) {
                        throw new UnknownHostException("no A/AAAA records");
                    }
                    synchronized (this.f93563b) {
                        this.f93563b.put(bVar.f93570a, fVarArrN);
                    }
                    return fVarArrN;
                }
                if (!bVar.f93573d && (fVarArrB = b(this.f93564c.d(bVar, this.f93566e))) != null && fVarArrB.length != 0) {
                    return fVarArrB;
                }
                if (e10 != null) {
                    throw e10;
                }
                UnknownHostException unknownHostException = new UnknownHostException(bVar.f93570a);
                c cVar3 = this.f93568g;
                if (cVar3 == null) {
                    throw unknownHostException;
                }
                cVar3.a(unknownHostException, bVar.f93570a);
                throw unknownHostException;
            } finally {
            }
        }
    }

    private static String[] m(f[] fVarArr) {
        if (fVarArr == null || fVarArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            arrayList.add(fVar.f93646a);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static f[] n(f[] fVarArr) {
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            if (fVar != null && (fVar.a() || fVar.b())) {
                arrayList.add(fVar);
            }
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }

    public static boolean o(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || str.contains("-")) {
            return false;
        }
        try {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf != -1 && Integer.parseInt(str.substring(0, iIndexOf)) > 255) {
                return false;
            }
            int i10 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(46, i10);
            if (iIndexOf2 != -1 && Integer.parseInt(str.substring(i10, iIndexOf2)) > 255) {
                return false;
            }
            int i11 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(46, i11);
            if (iIndexOf3 != -1 && Integer.parseInt(str.substring(i11, iIndexOf3)) > 255 && Integer.parseInt(str.substring(iIndexOf3 + 1, str.length() - 1)) > 255) {
                if (str.charAt(str.length() - 1) != '.') {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public void d(e eVar) {
        a();
        if (eVar == null) {
            eVar = e.f93637l;
        }
        this.f93566e = eVar;
        synchronized (this.f93562a) {
            this.f93567f = 0;
        }
    }

    public a e(String str, int i10, String str2) {
        f(str, i10, str2, 0);
        return this;
    }

    public a f(String str, int i10, String str2, int i11) {
        g(str, new f(str2, i10, -1, new Date().getTime() / 1000, 1), i11);
        return this;
    }

    public a g(String str, f fVar, int i10) {
        this.f93564c.c(str, new c.a(new f(fVar.f93646a, fVar.f93647b, fVar.f93648c, fVar.f93649d, 1, fVar.f93651f), i10));
        return this;
    }

    public a h(String str, String str2) {
        f(str, 1, str2, 0);
        return this;
    }

    public InetAddress[] i(com.qiniu.android.dns.b bVar) throws IOException {
        String[] strArrM = m(k(bVar));
        if (strArrM == null || strArrM.length == 0) {
            return null;
        }
        InetAddress[] inetAddressArr = new InetAddress[strArrM.length];
        for (int i10 = 0; i10 < strArrM.length; i10++) {
            inetAddressArr[i10] = InetAddress.getByName(strArrM[i10]);
        }
        return inetAddressArr;
    }

    public f[] k(com.qiniu.android.dns.b bVar) throws IOException {
        if (bVar == null) {
            throw new IOException("null domain");
        }
        String str = bVar.f93570a;
        if (str == null || str.trim().length() == 0) {
            throw new IOException("empty domain " + bVar.f93570a);
        }
        if (o(bVar.f93570a)) {
            return new f[]{new f(bVar.f93570a, 1, -1, new Date().getTime(), 0)};
        }
        return this.f93565d.a(j(bVar));
    }

    public f[] l(String str) throws IOException {
        return k(new com.qiniu.android.dns.b(str, false, false, 0));
    }

    public a(e eVar, com.qiniu.android.dns.c[] cVarArr, g gVar) {
        this.f93564c = new com.qiniu.android.dns.local.c();
        this.f93566e = null;
        this.f93567f = 0;
        this.f93566e = eVar == null ? e.f93637l : eVar;
        this.f93562a = (com.qiniu.android.dns.c[]) cVarArr.clone();
        this.f93563b = new com.qiniu.android.dns.util.a<>();
        this.f93565d = gVar == null ? new b() : gVar;
    }
}