package com.loc;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: WifiAgeEstimator.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fh extends ez<ei> {
    public fh(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    private static String a(ei eiVar) {
        return eiVar == null ? "" : eiVar.a();
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    private static int b2(ei eiVar) {
        if (eiVar == null) {
            return -113;
        }
        return eiVar.f92083c;
    }

    @Override // com.loc.ez
    final /* synthetic */ int c(ei eiVar) {
        return b2(eiVar);
    }

    @Override // com.loc.ez
    final /* synthetic */ long d(ei eiVar) {
        return c2(eiVar);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(ei eiVar, long j10) {
        if (eiVar != null) {
            eiVar.f92086f = j10;
        }
    }

    @Override // com.loc.ez
    final long b() {
        return ew.f92191e;
    }

    @Override // com.loc.ez
    final long c() {
        return ew.f92192f;
    }

    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    private static long c2(ei eiVar) {
        if (eiVar == null) {
            return 0L;
        }
        return eiVar.f92086f;
    }

    @Override // com.loc.ez
    final /* bridge */ /* synthetic */ void a(ei eiVar, long j10) {
        a2(eiVar, j10);
    }

    @Override // com.loc.ez
    public final /* synthetic */ String b(ei eiVar) {
        return a(eiVar);
    }
}