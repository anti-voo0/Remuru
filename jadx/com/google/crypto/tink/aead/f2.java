package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.aead.r2;
import com.google.crypto.tink.aead.y0;
import com.google.crypto.tink.aead.z;
import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PredefinedAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f85244a = (i0) TinkBugException.a(new w1());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f85245b = (i0) TinkBugException.a(new x1());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f85246c = (z) TinkBugException.a(new y1());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f85247d = (z) TinkBugException.a(new z1());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f85248e = (r) TinkBugException.a(new a2());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f85249f = (r) TinkBugException.a(new b2());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y0 f85250g = y0.c(y0.a.f85552b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r2 f85251h = r2.c(r2.a.f85511b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j2 f85252i = (j2) TinkBugException.a(new c2());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j2 f85253j = (j2) TinkBugException.a(new d2());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final j2 f85254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public static final j2 f85255l;

    static {
        j2 j2Var = (j2) TinkBugException.a(new e2());
        f85254k = j2Var;
        f85255l = j2Var;
    }

    private f2() {
    }

    public static /* synthetic */ r a() throws GeneralSecurityException {
        r.b bVarB = r.b();
        bVarB.b(32);
        bVarB.d(32);
        bVarB.f(32);
        bVarB.e(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85498b);
        return bVarB.a();
    }

    public static /* synthetic */ z b() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(z.c.f85564b);
        return bVarB.a();
    }

    public static /* synthetic */ i0 e() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85289b);
        return bVarB.a();
    }

    public static /* synthetic */ z g() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(z.c.f85564b);
        return bVarB.a();
    }

    public static /* synthetic */ r h() throws GeneralSecurityException {
        r.b bVarB = r.b();
        bVarB.b(16);
        bVarB.d(32);
        bVarB.f(16);
        bVarB.e(16);
        bVarB.c(r.c.f85494d);
        bVarB.g(r.d.f85498b);
        return bVarB.a();
    }

    public static /* synthetic */ i0 i() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(i0.c.f85289b);
        return bVarB.a();
    }
}