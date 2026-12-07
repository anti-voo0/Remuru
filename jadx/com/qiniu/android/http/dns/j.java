package com.qiniu.android.http.dns;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HttpDns.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.qiniu.android.dns.c f93737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.qiniu.android.dns.c f93738d;

    public j(int i10) {
        String[] strArrB = com.qiniu.android.storage.g.d().b();
        if (strArrB != null && strArrB.length > 0) {
            this.f93737c = new com.qiniu.android.dns.dns.f(strArrB, 1, i10, a.f93699b);
        }
        String[] strArrC = com.qiniu.android.storage.g.d().c();
        if (strArrC == null || strArrC.length <= 0) {
            return;
        }
        this.f93738d = new com.qiniu.android.dns.dns.f(strArrC, 1, i10, a.f93699b);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    @Override // com.qiniu.android.http.dns.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<k> lookup(String str) throws UnknownHostException {
        com.qiniu.android.dns.f[] fVarArrA;
        com.qiniu.android.dns.c cVar;
        int length;
        String str2;
        ArrayList arrayList = null;
        if (com.qiniu.android.storage.g.d().f94132k) {
            com.qiniu.android.dns.c cVar2 = this.f93737c;
            if (cVar2 == null && this.f93738d == null) {
                throw new UnknownHostException("resolver server is invalid");
            }
            int i10 = 0;
            if (cVar2 != null) {
                try {
                    fVarArrA = cVar2.a(new com.qiniu.android.dns.b(str, false, false, 0), null);
                } catch (IOException unused) {
                    fVarArrA = null;
                }
                if ((fVarArrA != null || fVarArrA.length == 0) && (cVar = this.f93738d) != null) {
                    try {
                        fVarArrA = cVar.a(new com.qiniu.android.dns.b(str, false, false, 0), null);
                    } catch (IOException unused2) {
                    }
                }
                if (fVarArrA != null && fVarArrA.length != 0) {
                    arrayList = new ArrayList();
                    length = fVarArrA.length;
                    while (i10 < length) {
                        com.qiniu.android.dns.f fVar = fVarArrA[i10];
                        if (fVar.a() || fVar.b()) {
                            str2 = str;
                            arrayList.add(new e(str2, fVar.f93646a, Long.valueOf(fVar.f93649d), android.support.v4.media.c.a(new StringBuilder("doh:<"), fVar.f93651f, ">"), Long.valueOf(fVar.f93649d)));
                        } else {
                            str2 = str;
                        }
                        i10++;
                        str = str2;
                    }
                }
            } else {
                fVarArrA = null;
                if (fVarArrA != null) {
                    fVarArrA = cVar.a(new com.qiniu.android.dns.b(str, false, false, 0), null);
                    if (fVarArrA != null) {
                        arrayList = new ArrayList();
                        length = fVarArrA.length;
                        while (i10 < length) {
                        }
                    }
                } else {
                    fVarArrA = cVar.a(new com.qiniu.android.dns.b(str, false, false, 0), null);
                    if (fVarArrA != null) {
                    }
                }
            }
        }
        return arrayList;
    }
}