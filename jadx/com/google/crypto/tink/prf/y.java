package com.google.crypto.tink.prf;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.prf.m;
import com.google.crypto.tink.prf.t;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PredefinedPrfParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f86578a = (m) TinkBugException.a(new u());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f86579b = (t) TinkBugException.a(new v());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f86580c = (t) TinkBugException.a(new w());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f86581d = (f) TinkBugException.a(new x());

    private y() {
    }

    public static /* synthetic */ t a() throws GeneralSecurityException {
        t.b bVarB = t.b();
        bVarB.c(32);
        bVarB.b(t.c.f86574d);
        return bVarB.a();
    }

    public static /* synthetic */ t b() throws GeneralSecurityException {
        t.b bVarB = t.b();
        bVarB.c(64);
        bVarB.b(t.c.f86576f);
        return bVarB.a();
    }

    public static /* synthetic */ m c() throws GeneralSecurityException {
        m.b bVarB = m.b();
        bVarB.c(32);
        bVarB.b(m.c.f86554d);
        return bVarB.a();
    }
}