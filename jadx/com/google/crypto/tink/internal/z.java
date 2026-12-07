package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableKeyDerivationRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f86059b = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends o1>, a<? extends o1>> f86060a = new HashMap();

    /* JADX INFO: compiled from: MutableKeyDerivationRegistry.java */
    public interface a<ParametersT extends o1> {
        x0 a(ParametersT parameters, InputStream inputStream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException;
    }

    private synchronized <ParametersT extends o1> x0 c(ParametersT parameters, InputStream inputStream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        a<? extends o1> aVar;
        aVar = this.f86060a.get(parameters.getClass());
        if (aVar == null) {
            throw new GeneralSecurityException("Cannot use key derivation to derive key for parameters " + parameters + ": no key creator for this class was registered.");
        }
        return aVar.a(parameters, inputStream, idRequirement, access);
    }

    public static z d() {
        return f86059b;
    }

    public synchronized <ParametersT extends o1> void a(a<ParametersT> creator, Class<ParametersT> parametersClass) throws GeneralSecurityException {
        try {
            a<? extends o1> aVar = this.f86060a.get(parametersClass);
            if (aVar != null && !aVar.equals(creator)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.f86060a.put(parametersClass, creator);
        } catch (Throwable th) {
            throw th;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x0 b(o1 parameters, InputStream inputStream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        return c(parameters, inputStream, idRequirement, access);
    }
}