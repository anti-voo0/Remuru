package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.x0;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableKeyCreationRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a<t> f86056b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y f86057c = g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends o1>, a<? extends o1>> f86058a = new HashMap();

    /* JADX INFO: compiled from: MutableKeyCreationRegistry.java */
    public interface a<ParametersT extends o1> {
        x0 a(ParametersT parameters, @tb.h Integer idRequirement) throws GeneralSecurityException;
    }

    private synchronized <ParametersT extends o1> x0 d(ParametersT parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        a<? extends o1> aVar;
        aVar = this.f86058a.get(parameters.getClass());
        if (aVar == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + parameters + ": no key creator for this class was registered.");
        }
        return aVar.a(parameters, idRequirement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s e(t parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        m5 m5VarE = parameters.b().e();
        z0<?> z0VarC = l.d().c(m5VarE.r());
        if (!l.d().g(m5VarE.r())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        j5 j5VarE = z0VarC.e(m5VarE.getValue());
        return new s(q0.b(j5VarE.r(), j5VarE.getValue(), j5VarE.h6(), m5VarE.e0(), idRequirement), com.google.crypto.tink.u0.a());
    }

    public static y f() {
        return f86057c;
    }

    private static y g() {
        y yVar = new y();
        try {
            yVar.b(f86056b, t.class);
            return yVar;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public synchronized <ParametersT extends o1> void b(a<ParametersT> creator, Class<ParametersT> parametersClass) throws GeneralSecurityException {
        try {
            a<? extends o1> aVar = this.f86058a.get(parametersClass);
            if (aVar != null && !aVar.equals(creator)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + parametersClass + " already inserted");
            }
            this.f86058a.put(parametersClass, creator);
        } catch (Throwable th) {
            throw th;
        }
    }

    public x0 c(o1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return d(parameters, idRequirement);
    }
}