package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.amap.api.col.s.b2;

/* JADX INFO: compiled from: NetManger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a2 extends v1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a2 f70912e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f70913d;

    /* JADX INFO: compiled from: NetManger.java */
    static class a extends Handler {
        private a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i10 = message.what;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        a(Looper looper, byte b10) {
            super(looper);
        }

        public a() {
        }
    }

    private a2() {
        try {
            if (Looper.myLooper() == null) {
                this.f70913d = new a(Looper.getMainLooper());
            } else {
                this.f70913d = new a();
            }
        } catch (Throwable th) {
            i1.o(th, "NetManger", "NetManger1");
            th.printStackTrace();
        }
    }

    private static c2 e(b2 b2Var, b2.b bVar, int i10) throws bh {
        try {
            v1.k(b2Var);
            b2Var.f(bVar);
            b2Var.l(i10);
            return new y1().d(b2Var);
        } catch (bh e10) {
            throw e10;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bh("未知的错误");
        }
    }

    @Deprecated
    private static c2 j(b2 b2Var, boolean z10) throws bh {
        byte[] bArr;
        v1.k(b2Var);
        b2Var.g(z10 ? b2.c.HTTPS : b2.c.HTTP);
        c2 c2VarE = null;
        long jElapsedRealtime = 0;
        boolean z11 = false;
        if (v1.g(b2Var)) {
            boolean zI = v1.i(b2Var);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c2VarE = e(b2Var, v1.c(b2Var, zI), v1.h(b2Var, zI));
            } catch (bh e10) {
                if ((e10.h() == 21 && b2Var.u() == b2.a.INTERRUPT_IO) || !zI) {
                    throw e10;
                }
                z11 = true;
            }
        }
        return (c2VarE == null || (bArr = c2VarE.f70961a) == null || bArr.length <= 0) ? e(b2Var, v1.f(b2Var, z11), v1.a(b2Var, jElapsedRealtime)) : c2VarE;
    }

    public static a2 l() {
        return m();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:10:0x0013, B:12:0x0017), top: B:22:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized a2 m() {
        try {
        } finally {
        }
        if (f70912e == null) {
            f70912e = new a2();
            try {
                if (o0.f71349i == null) {
                    o0.u(z0.a());
                }
            } catch (Throwable unused) {
            }
        } else {
            if (o0.f71349i == null) {
            }
        }
        return f70912e;
    }

    public static c2 n(b2 b2Var) throws bh {
        return j(b2Var, b2Var.x());
    }
}