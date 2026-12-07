package com.loc;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: CellAgeEstimator.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fb extends ez<fc> {
    public fb(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    private static String a(fc fcVar) {
        return fcVar == null ? "" : fcVar.b();
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    private static int b2(fc fcVar) {
        if (fcVar == null) {
            return 99;
        }
        return fcVar.f92271s;
    }

    @Override // com.loc.ez
    final /* synthetic */ int c(fc fcVar) {
        return b2(fcVar);
    }

    @Override // com.loc.ez
    final /* synthetic */ long d(fc fcVar) {
        return c2(fcVar);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(fc fcVar, long j10) {
        if (fcVar != null) {
            fcVar.f92272t = j10;
        }
    }

    @Override // com.loc.ez
    final long b() {
        return ew.f92193g;
    }

    @Override // com.loc.ez
    final long c() {
        return ew.f92194h;
    }

    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    private static long c2(fc fcVar) {
        if (fcVar == null) {
            return 0L;
        }
        return fcVar.f92272t;
    }

    @Override // com.loc.ez
    final /* bridge */ /* synthetic */ void a(fc fcVar, long j10) {
        a2(fcVar, j10);
    }

    @Override // com.loc.ez
    public final /* synthetic */ String b(fc fcVar) {
        return a(fcVar);
    }
}