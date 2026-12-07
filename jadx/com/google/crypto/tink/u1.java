package com.google.crypto.tink;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f88051a = Logger.getLogger(u1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<String, e<?>> f88052b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<Class<?>> f88053c = Collections.unmodifiableSet(b());

    private u1() {
    }

    @Deprecated
    public static synchronized void a(String catalogueName, e<?> catalogue) throws GeneralSecurityException {
        try {
            if (catalogueName == null) {
                throw new IllegalArgumentException("catalogueName must be non-null.");
            }
            if (catalogue == null) {
                throw new IllegalArgumentException("catalogue must be non-null.");
            }
            ConcurrentMap<String, e<?>> concurrentMap = f88052b;
            Locale locale = Locale.US;
            if (concurrentMap.containsKey(catalogueName.toLowerCase(locale))) {
                if (!catalogue.getClass().getName().equals(concurrentMap.get(catalogueName.toLowerCase(locale)).getClass().getName())) {
                    f88051a.warning("Attempted overwrite of a catalogueName catalogue for name ".concat(catalogueName));
                    throw new GeneralSecurityException("catalogue for name " + catalogueName + " has been already registered");
                }
            }
            concurrentMap.put(catalogueName.toLowerCase(locale), catalogue);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static Set<Class<?>> b() {
        HashSet hashSet = new HashSet();
        hashSet.add(b.class);
        hashSet.add(r0.class);
        hashSet.add(x1.class);
        hashSet.add(t0.class);
        hashSet.add(s0.class);
        hashSet.add(m1.class);
        hashSet.add(com.google.crypto.tink.prf.z.class);
        hashSet.add(s1.class);
        hashSet.add(t1.class);
        return hashSet;
    }

    @Deprecated
    public static e<?> c(String catalogueName) throws GeneralSecurityException {
        if (catalogueName == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        ConcurrentMap<String, e<?>> concurrentMap = f88052b;
        Locale locale = Locale.US;
        e<?> eVar = concurrentMap.get(catalogueName.toLowerCase(locale));
        if (eVar != null) {
            return eVar;
        }
        String strA = String.format("no catalogue found for %s. ", catalogueName);
        if (catalogueName.toLowerCase(locale).startsWith("tinkaead")) {
            strA = strA.concat("Maybe call AeadConfig.register().");
        }
        if (catalogueName.toLowerCase(locale).startsWith("tinkdeterministicaead")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call DeterministicAeadConfig.register().");
        } else if (catalogueName.toLowerCase(locale).startsWith("tinkstreamingaead")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call StreamingAeadConfig.register().");
        } else if (catalogueName.toLowerCase(locale).startsWith("tinkhybriddecrypt") || catalogueName.toLowerCase(locale).startsWith("tinkhybridencrypt")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call HybridConfig.register().");
        } else if (catalogueName.toLowerCase(locale).startsWith("tinkmac")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call MacConfig.register().");
        } else if (catalogueName.toLowerCase(locale).startsWith("tinkpublickeysign") || catalogueName.toLowerCase(locale).startsWith("tinkpublickeyverify")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call SignatureConfig.register().");
        } else if (catalogueName.toLowerCase(locale).startsWith("tink")) {
            strA = androidx.camera.core.k.a(strA, "Maybe call TinkConfig.register().");
        }
        throw new GeneralSecurityException(strA);
    }

    static <KeyT extends x0, P> P d(KeyT keyt, Class<P> cls) throws GeneralSecurityException {
        return (P) com.google.crypto.tink.internal.c0.c().b(keyt, cls);
    }

    @tb.h
    public static Class<?> e(Class<?> wrappedPrimitive) {
        try {
            return com.google.crypto.tink.internal.c0.c().a(wrappedPrimitive);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    @Deprecated
    public static <P> z0<P> f(String typeUrl, Class<P> primitiveClass) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.l.d().a(typeUrl, primitiveClass);
    }

    public static <P> P g(j5 j5Var, Class<P> cls) throws GeneralSecurityException {
        return (P) h(j5Var.r(), j5Var.getValue(), cls);
    }

    public static <P> P h(String typeUrl, com.google.crypto.tink.shaded.protobuf.u serializedKey, Class<P> primitiveClass) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.l.d().a(typeUrl, primitiveClass).f(serializedKey);
    }

    @Deprecated
    public static <P> P i(String typeUrl, o2 key, Class<P> primitiveClass) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.l.d().a(typeUrl, primitiveClass).f(key.z1());
    }

    public static <P> P j(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) h(str, com.google.crypto.tink.shaded.protobuf.u.w(bArr), cls);
    }

    @Deprecated
    public static j5 k(String typeUrl, com.google.crypto.tink.shaded.protobuf.u serializedPrivateKey) throws GeneralSecurityException {
        z0<?> z0VarL = l(typeUrl);
        if (z0VarL instanceof r1) {
            return ((r1) z0VarL).i(serializedPrivateKey);
        }
        throw new GeneralSecurityException(android.support.v4.media.d.a("manager for key type ", typeUrl, " is not a PrivateKeyManager"));
    }

    @Deprecated
    public static z0<?> l(String typeUrl) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.l.d().c(typeUrl);
    }

    public static synchronized List<String> m() {
        return com.google.crypto.tink.internal.b0.c().b();
    }

    @Deprecated
    public static synchronized o2 n(m5 keyTemplate) throws GeneralSecurityException {
        z0<?> z0VarL;
        z0VarL = l(keyTemplate.r());
        if (!com.google.crypto.tink.internal.l.d().g(keyTemplate.r())) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate.r());
        }
        return z0VarL.g(keyTemplate.getValue());
    }

    @Deprecated
    public static synchronized o2 o(String typeUrl, o2 format) throws GeneralSecurityException {
        z0<?> z0VarL;
        z0VarL = l(typeUrl);
        if (!com.google.crypto.tink.internal.l.d().g(typeUrl)) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + typeUrl);
        }
        return z0VarL.d(format);
    }

    @Deprecated
    public static synchronized j5 p(b1 keyTemplate) throws GeneralSecurityException {
        try {
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failed to parse serialized parameters", e10);
        }
        return q(m5.pa(a2.b(keyTemplate.i()), com.google.crypto.tink.shaded.protobuf.u0.d()));
    }

    @Deprecated
    public static synchronized j5 q(m5 keyTemplate) throws GeneralSecurityException {
        z0<?> z0VarC;
        z0VarC = com.google.crypto.tink.internal.l.d().c(keyTemplate.r());
        if (!com.google.crypto.tink.internal.l.d().g(keyTemplate.r())) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate.r());
        }
        return z0VarC.e(keyTemplate.getValue());
    }

    public static synchronized <P> void r(final z0<P> manager) throws GeneralSecurityException {
        s(manager, true);
    }

    public static synchronized <P> void s(final z0<P> manager, boolean newKeyAllowed) throws GeneralSecurityException {
        if (manager == null) {
            throw new IllegalArgumentException("key manager must be non-null.");
        }
        if (!f88053c.contains(manager.b())) {
            throw new GeneralSecurityException("Registration of key managers for class " + manager.b() + " has been disabled. Please file an issue on https://github.com/tink-crypto/tink-java");
        }
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering key managers is not supported in FIPS mode");
        }
        com.google.crypto.tink.internal.l.d().h(manager, newKeyAllowed);
    }

    @Deprecated
    public static synchronized <P> void t(String typeUrl, final z0<P> manager) throws GeneralSecurityException {
        u(typeUrl, manager, true);
    }

    @Deprecated
    public static synchronized <P> void u(String typeUrl, final z0<P> manager, boolean newKeyAllowed) throws GeneralSecurityException {
        if (manager == null) {
            throw new IllegalArgumentException("key manager must be non-null.");
        }
        if (!typeUrl.equals(manager.h())) {
            throw new GeneralSecurityException("Manager does not support key type " + typeUrl + ".");
        }
        s(manager, newKeyAllowed);
    }

    static synchronized void v() {
        com.google.crypto.tink.internal.l.j();
        com.google.crypto.tink.internal.c0.f();
        f88052b.clear();
    }

    public static synchronized void w() throws GeneralSecurityException {
        com.google.crypto.tink.internal.l.d().k();
    }

    public static <P> P x(com.google.crypto.tink.internal.n0<P> n0Var) throws GeneralSecurityException {
        return (P) y(n0Var, n0Var.i());
    }

    public static <B, P> P y(com.google.crypto.tink.internal.n0<B> n0Var, Class<P> cls) throws GeneralSecurityException {
        return (P) com.google.crypto.tink.internal.c0.c().g(n0Var, cls);
    }
}