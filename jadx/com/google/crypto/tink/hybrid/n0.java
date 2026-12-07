package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PredefinedHybridParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f85823a = (i) TinkBugException.a(new k0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f85824b = (i) TinkBugException.a(new l0());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f85825c = (i) TinkBugException.a(new m0());

    private n0() {
    }

    public static /* synthetic */ i a() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85694c);
        bVarD.g(i.f.f85697b);
        r.b bVarB = com.google.crypto.tink.aead.r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.f(16);
        bVarB.e(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85500d);
        bVarD.c(bVarB.a());
        return bVarD.a();
    }

    public static /* synthetic */ i b() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85694c);
        bVarD.g(i.f.f85697b);
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        bVarD.c(bVarB.a());
        return bVarD.a();
    }

    public static /* synthetic */ i c() throws GeneralSecurityException {
        i.b bVarD = i.d();
        bVarD.b(i.c.f85682b);
        bVarD.d(i.d.f85689d);
        bVarD.e(i.e.f85693b);
        bVarD.g(i.f.f85699d);
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        bVarD.c(bVarB.a());
        return bVarD.a();
    }
}