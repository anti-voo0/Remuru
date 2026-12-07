package com.google.common.net;

import androidx.camera.camera2.internal.q2;
import com.google.common.base.j0;
import java.net.InetAddress;
import java.text.ParseException;

/* JADX INFO: compiled from: HostSpecifier.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@a
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84364a;

    private c(String canonicalForm) {
        this.f84364a = canonicalForm;
    }

    @y5.a
    public static c a(String specifier) throws ParseException {
        try {
            return b(specifier);
        } catch (IllegalArgumentException e10) {
            ParseException parseException = new ParseException(q2.a("Invalid host specifier: ", specifier), 0);
            parseException.initCause(e10);
            throw parseException;
        }
    }

    public static c b(String specifier) {
        InetAddress inetAddressG;
        b bVarC = b.c(specifier);
        j0.d(!bVarC.h());
        String strD = bVarC.d();
        try {
            inetAddressG = e.g(strD);
        } catch (IllegalArgumentException unused) {
            inetAddressG = null;
        }
        if (inetAddressG != null) {
            return new c(e.P(inetAddressG));
        }
        f fVarD = f.d(strD);
        if (fVarD.f()) {
            return new c(fVarD.toString());
        }
        throw new IllegalArgumentException("Domain name does not have a recognized public suffix: ".concat(strD));
    }

    public static boolean c(String specifier) {
        try {
            b(specifier);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public boolean equals(@tb.a Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof c) {
            return this.f84364a.equals(((c) other).f84364a);
        }
        return false;
    }

    public int hashCode() {
        return this.f84364a.hashCode();
    }

    public String toString() {
        return this.f84364a;
    }
}