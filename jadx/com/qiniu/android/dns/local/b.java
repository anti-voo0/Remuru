package com.qiniu.android.dns.local;

import com.qiniu.android.dns.dns.e;
import com.qiniu.android.dns.f;
import java.io.IOException;

/* JADX INFO: compiled from: HijackingDetectWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.qiniu.android.dns.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f93662b;

    public b(e eVar) {
        this.f93662b = eVar;
    }

    @Override // com.qiniu.android.dns.c
    public f[] a(com.qiniu.android.dns.b bVar, com.qiniu.android.dns.e eVar) throws IOException {
        String str;
        boolean z10;
        f[] fVarArrA = this.f93662b.a(bVar, eVar);
        if (bVar.f93571b) {
            int length = fVarArrA.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    str = null;
                    z10 = false;
                    break;
                }
                f fVar = fVarArrA[i10];
                if (fVar.c()) {
                    str = fVar.f93651f;
                    z10 = true;
                    break;
                }
                i10++;
            }
            if (!z10) {
                throw new DnshijackingException(bVar.f93570a, str);
            }
        }
        if (bVar.f93572c != 0) {
            for (f fVar2 : fVarArrA) {
                if (!fVar2.c() && fVar2.f93648c > bVar.f93572c) {
                    throw new DnshijackingException(bVar.f93570a, fVar2.f93651f, fVar2.f93648c);
                }
            }
        }
        return fVarArrA;
    }
}