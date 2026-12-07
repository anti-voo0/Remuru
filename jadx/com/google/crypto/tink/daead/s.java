package com.google.crypto.tink.daead;

import com.google.crypto.tink.daead.h;
import com.google.crypto.tink.internal.TinkBugException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PredefinedDeterministicAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f85624a = (h) TinkBugException.a(new r());

    private s() {
    }

    public static /* synthetic */ h a() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(64);
        bVarB.c(h.c.f85594b);
        return bVarB.a();
    }
}