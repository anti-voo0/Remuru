package com.qiniu.android.http.dns;

import com.qiniu.android.dns.a;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: HappyDns.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class i implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f93736c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f93735b = new l(com.qiniu.android.storage.g.d().f94124c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f93734a = com.qiniu.android.storage.g.d().f94127f;

    /* JADX INFO: compiled from: HappyDns.java */
    interface a extends a.c {
    }

    private void a(IOException iOException, String str) {
        a aVar = this.f93736c;
        if (aVar != null) {
            aVar.a(iOException, str);
        }
    }

    void b(a aVar) {
        this.f93736c = aVar;
    }

    @Override // com.qiniu.android.http.dns.b
    public List<k> lookup(String str) throws UnknownHostException {
        int i10 = com.qiniu.android.storage.g.d().f94124c;
        b bVar = this.f93734a;
        List<k> listLookup = null;
        if (bVar != null) {
            try {
                listLookup = bVar.lookup(str);
            } catch (IOException e10) {
                a(e10, str);
            }
            if (listLookup != null && listLookup.size() > 0) {
                return listLookup;
            }
        }
        try {
            listLookup = this.f93735b.lookup(str);
        } catch (IOException e11) {
            a(e11, str);
        }
        if (listLookup != null && listLookup.size() > 0) {
            return listLookup;
        }
        try {
            listLookup = new j(i10).lookup(str);
        } catch (IOException e12) {
            a(e12, str);
        }
        if (listLookup != null && listLookup.size() > 0) {
            return listLookup;
        }
        try {
            return new m(i10).lookup(str);
        } catch (IOException e13) {
            a(e13, str);
            return listLookup;
        }
    }
}