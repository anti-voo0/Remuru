package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.mac.u;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PredefinedMacParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f86443a = (u) TinkBugException.a(new f0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f86444b = (u) TinkBugException.a(new g0());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f86445c = (u) TinkBugException.a(new h0());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f86446d = (u) TinkBugException.a(new i0());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f86447e = (h) TinkBugException.a(new j0());

    private k0() {
    }

    public static /* synthetic */ h a() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(32);
        bVarB.c(16);
        bVarB.d(h.c.f86394b);
        return bVarB.a();
    }

    public static /* synthetic */ u b() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(64);
        bVarB.d(32);
        bVarB.e(u.d.f86479b);
        bVarB.b(u.c.f86477f);
        return bVarB.a();
    }

    public static /* synthetic */ u c() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(u.d.f86479b);
        bVarB.b(u.c.f86475d);
        return bVarB.a();
    }

    public static /* synthetic */ u d() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(32);
        bVarB.d(32);
        bVarB.e(u.d.f86479b);
        bVarB.b(u.c.f86475d);
        return bVarB.a();
    }

    public static /* synthetic */ u e() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(64);
        bVarB.d(64);
        bVarB.e(u.d.f86479b);
        bVarB.b(u.c.f86477f);
        return bVarB.a();
    }
}