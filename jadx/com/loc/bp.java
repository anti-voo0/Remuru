package com.loc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.loc.bu;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* JADX INFO: compiled from: BaseNetManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f91692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f91693b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<String, String> f91694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap<String, String> f91695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashMap<String, String> f91696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static bp f91697f;

    /* JADX INFO: compiled from: BaseNetManager.java */
    public interface a {
        URLConnection a();
    }

    public bp() {
        n.e();
    }

    private static int a(bu buVar, long j10) {
        try {
            d(buVar);
            long jElapsedRealtime = 0;
            if (j10 != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
            }
            int iN = buVar.n();
            if (buVar.p() != bu.a.FIX && buVar.p() != bu.a.SINGLE) {
                long j11 = iN;
                if (jElapsedRealtime < j11) {
                    long j12 = j11 - jElapsedRealtime;
                    if (j12 >= 1000) {
                        return (int) j12;
                    }
                }
                return Math.min(1000, buVar.n());
            }
            return iN;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    private static bu.b b(bu buVar, boolean z10) {
        if (buVar.p() == bu.a.FIX) {
            return bu.b.FIX_NONDEGRADE;
        }
        if (buVar.p() != bu.a.SINGLE && z10) {
            return bu.b.FIRST_NONDEGRADE;
        }
        return bu.b.NEVER_GRADE;
    }

    private static bu.b c(bu buVar, boolean z10) {
        return buVar.p() == bu.a.FIX ? z10 ? bu.b.FIX_DEGRADE_BYERROR : bu.b.FIX_DEGRADE_ONLY : z10 ? bu.b.DEGRADE_BYERROR : bu.b.DEGRADE_ONLY;
    }

    private static int d(bu buVar, boolean z10) {
        try {
            d(buVar);
            int iN = buVar.n();
            int i10 = n.f92649e;
            if (buVar.p() != bu.a.FIX) {
                if (buVar.p() != bu.a.SINGLE && iN >= i10 && z10) {
                    return i10;
                }
            }
            return iN;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static bp a() {
        if (f91697f == null) {
            f91697f = new bp();
        }
        return f91697f;
    }

    private static boolean b(bu buVar) throws l {
        d(buVar);
        try {
            String strC = buVar.c();
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            String host = new URL(strC).getHost();
            if (!TextUtils.isEmpty(buVar.g())) {
                host = buVar.g();
            }
            return n.g(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    private static boolean c(bu buVar) throws l {
        d(buVar);
        try {
            if (!b(buVar)) {
                return true;
            }
            if (buVar.b().equals(buVar.c()) || buVar.p() == bu.a.SINGLE) {
                return false;
            }
            if (!n.f92652h) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    private static void d(bu buVar) throws l {
        if (buVar == null) {
            throw new l("requeust is null");
        }
        if (buVar.b() == null || "".equals(buVar.b())) {
            throw new l("request url is empty");
        }
    }

    public static bv a(bu buVar) throws l {
        return a(buVar, buVar.s());
    }

    private static bv a(bu buVar, bu.b bVar, int i10) throws l {
        try {
            d(buVar);
            buVar.a(bVar);
            buVar.c(i10);
            return new bs().a(buVar);
        } catch (l e10) {
            throw e10;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new l("未知的错误");
        }
    }

    @Deprecated
    private static bv a(bu buVar, boolean z10) throws l {
        byte[] bArr;
        d(buVar);
        buVar.a(z10 ? bu.c.HTTPS : bu.c.HTTP);
        bv bvVarA = null;
        long jElapsedRealtime = 0;
        boolean z11 = false;
        if (b(buVar)) {
            boolean zC = c(buVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                bvVarA = a(buVar, b(buVar, zC), d(buVar, zC));
            } catch (l e10) {
                if ((e10.f() == 21 && buVar.p() == bu.a.INTERRUPT_IO) || !zC) {
                    throw e10;
                }
                z11 = true;
            }
        }
        return (bvVarA == null || (bArr = bvVarA.f91808a) == null || bArr.length <= 0) ? a(buVar, c(buVar, z11), a(buVar, jElapsedRealtime)) : bvVarA;
    }
}