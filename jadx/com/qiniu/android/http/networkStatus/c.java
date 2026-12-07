package com.qiniu.android.http.networkStatus;

import com.qiniu.android.http.networkStatus.a;
import com.qiniu.android.http.request.e;
import com.qiniu.android.utils.z;

/* JADX INFO: compiled from: UploadServerNetworkStatus.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private c() {
    }

    public static e a(e eVar, e eVar2) {
        return b(eVar, eVar2) ? eVar : eVar2;
    }

    public static boolean b(e eVar, e eVar2) {
        if (eVar == null) {
            return false;
        }
        if (eVar2 == null) {
            return true;
        }
        String strD = a.d(eVar.b(), eVar.a(), eVar.d());
        String strN = z.n(eVar2.b(), eVar2.d(), eVar2.a());
        if (strD == null || strD.length() == 0) {
            return false;
        }
        if (strN == null || strN.length() == 0) {
            return true;
        }
        a.C1009a c1009aB = a.a().b(strD);
        a.C1009a c1009aB2 = a.a().b(strN);
        int iC = c1009aB.c();
        int iC2 = c1009aB2.c();
        String strB = eVar.b();
        String strB2 = eVar2.b();
        if (strB == null) {
            strB = "";
        }
        if (strB2 == null) {
            strB2 = "";
        }
        if (!strB.equals(e.f93853c) || strB.equals(strB2)) {
            if (strB2.equals(e.f93853c) && !strB.equals(strB2)) {
                if (iC2 < 200 && iC == 600) {
                    return false;
                }
                if (iC2 > 600 && iC > 400) {
                    return true;
                }
            }
        } else {
            if (iC < 200 && iC2 == 600) {
                return true;
            }
            if (iC > 600 && iC2 > 400) {
                return false;
            }
        }
        return iC2 <= iC;
    }
}