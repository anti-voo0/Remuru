package com.amap.api.col.s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.s.b2;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: BaseNetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f71498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f71499b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static v1 f71500c;

    /* JADX INFO: compiled from: BaseNetManager.java */
    public interface a {
        URLConnection a();
    }

    public v1() {
        l0.G();
    }

    protected static int a(b2 b2Var, long j10) {
        try {
            k(b2Var);
            long jElapsedRealtime = 0;
            if (j10 != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
            }
            int i10 = b2Var.f70916a;
            if (b2Var.u() != b2.a.FIX && b2Var.u() != b2.a.SINGLE) {
                long j11 = i10;
                if (jElapsedRealtime < j11) {
                    long j12 = j11 - jElapsedRealtime;
                    if (j12 >= 1000) {
                        return (int) j12;
                    }
                }
                return Math.min(1000, b2Var.f70916a);
            }
            return i10;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static v1 b() {
        if (f71500c == null) {
            f71500c = new v1();
        }
        return f71500c;
    }

    protected static b2.b c(b2 b2Var, boolean z10) {
        return b2Var.u() == b2.a.FIX ? b2.b.FIX_NONDEGRADE : b2Var.u() == b2.a.SINGLE ? b2.b.NEVER_GRADE : z10 ? b2.b.FIRST_NONDEGRADE : b2.b.NEVER_GRADE;
    }

    public static c2 d(b2 b2Var) throws bh {
        return j(b2Var, b2Var.x());
    }

    private static c2 e(b2 b2Var, b2.b bVar, int i10) throws bh {
        try {
            k(b2Var);
            b2Var.f(bVar);
            b2Var.l(i10);
            return new y1().m(b2Var);
        } catch (bh e10) {
            throw e10;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bh("未知的错误");
        }
    }

    protected static b2.b f(b2 b2Var, boolean z10) {
        return b2Var.u() == b2.a.FIX ? z10 ? b2.b.FIX_DEGRADE_BYERROR : b2.b.FIX_DEGRADE_ONLY : z10 ? b2.b.DEGRADE_BYERROR : b2.b.DEGRADE_ONLY;
    }

    protected static boolean g(b2 b2Var) throws bh {
        k(b2Var);
        try {
            String strA = b2Var.a();
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            String host = new URL(strA).getHost();
            if (!TextUtils.isEmpty(b2Var.r())) {
                host = b2Var.r();
            }
            return l0.I(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    protected static int h(b2 b2Var, boolean z10) {
        try {
            k(b2Var);
            int i10 = b2Var.f70916a;
            int i11 = l0.f71222r;
            if (b2Var.u() != b2.a.FIX) {
                if (b2Var.u() != b2.a.SINGLE && i10 >= i11 && z10) {
                    return i11;
                }
            }
            return i10;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    protected static boolean i(b2 b2Var) throws bh {
        k(b2Var);
        try {
            if (!g(b2Var)) {
                return true;
            }
            if (b2Var.q().equals(b2Var.a()) || b2Var.u() == b2.a.SINGLE) {
                return false;
            }
            if (!l0.f71226v) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @Deprecated
    private static c2 j(b2 b2Var, boolean z10) throws bh {
        byte[] bArr;
        k(b2Var);
        b2Var.g(z10 ? b2.c.HTTPS : b2.c.HTTP);
        c2 c2VarE = null;
        long jElapsedRealtime = 0;
        boolean z11 = false;
        if (g(b2Var)) {
            boolean zI = i(b2Var);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c2VarE = e(b2Var, c(b2Var, zI), h(b2Var, zI));
            } catch (bh e10) {
                if ((e10.h() == 21 && b2Var.u() == b2.a.INTERRUPT_IO) || !zI) {
                    throw e10;
                }
                z11 = true;
            }
        }
        return (c2VarE == null || (bArr = c2VarE.f70961a) == null || bArr.length <= 0) ? e(b2Var, f(b2Var, z11), a(b2Var, jElapsedRealtime)) : c2VarE;
    }

    protected static void k(b2 b2Var) throws bh {
        if (b2Var == null) {
            throw new bh("requeust is null");
        }
        if (b2Var.q() == null || "".equals(b2Var.q())) {
            throw new bh("request url is empty");
        }
    }
}