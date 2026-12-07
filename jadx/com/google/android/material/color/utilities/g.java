package com.google.android.material.color.utilities;

import androidx.annotation.c1;

/* JADX INFO: compiled from: DislikeAnalyzer.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class g {
    private g() {
        throw new UnsupportedOperationException();
    }

    public static l a(l lVar) {
        return b(lVar) ? l.a(lVar.d(), lVar.c(), 70.0d) : lVar;
    }

    public static boolean b(l lVar) {
        return ((((double) Math.round(lVar.d())) > 90.0d ? 1 : (((double) Math.round(lVar.d())) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(lVar.d())) > 111.0d ? 1 : (((double) Math.round(lVar.d())) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(lVar.c())) > 16.0d ? 1 : (((double) Math.round(lVar.c())) == 16.0d ? 0 : -1)) > 0) && ((((double) Math.round(lVar.e())) > 65.0d ? 1 : (((double) Math.round(lVar.e())) == 65.0d ? 0 : -1)) < 0);
    }
}