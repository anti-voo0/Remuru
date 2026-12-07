package com.google.android.datatransport.runtime;

import android.annotation.SuppressLint;
import androidx.annotation.n1;

/* JADX INFO: compiled from: ForcedSender.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f77550a = "ForcedSender";

    private n() {
    }

    @n1
    @SuppressLint({"DiscouragedApi"})
    public static void a(com.google.android.datatransport.l<?> lVar, com.google.android.datatransport.h hVar) {
        if (!(lVar instanceof v)) {
            g5.a.i("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", lVar);
        } else {
            x.c().e().l(((v) lVar).d().f(hVar), 1);
        }
    }
}