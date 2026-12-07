package com.google.crypto.tink.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: KeyManagerRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f85979c = Logger.getLogger(l.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l f85980d = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentMap<String, z0<?>> f85981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentMap<String, Boolean> f85982b;

    public l(l original) {
        this.f85981a = new ConcurrentHashMap(original.f85981a);
        this.f85982b = new ConcurrentHashMap(original.f85982b);
    }

    private synchronized z0<?> b(String typeUrl) throws GeneralSecurityException {
        if (!this.f85981a.containsKey(typeUrl)) {
            throw new GeneralSecurityException("No key manager found for key type " + typeUrl + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return this.f85981a.get(typeUrl);
    }

    public static l d() {
        return f85980d;
    }

    private synchronized void e(final z0<?> manager, boolean forceOverwrite, boolean newKeyAllowed) throws GeneralSecurityException {
        try {
            String strH = manager.h();
            if (newKeyAllowed && this.f85982b.containsKey(strH) && !this.f85982b.get(strH).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + strH);
            }
            z0<?> z0Var = this.f85981a.get(strH);
            if (z0Var != null && !z0Var.getClass().equals(manager.getClass())) {
                f85979c.warning("Attempted overwrite of a registered key manager for key type " + strH);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strH, z0Var.getClass().getName(), manager.getClass().getName()));
            }
            if (forceOverwrite) {
                this.f85981a.put(strH, manager);
            } else {
                this.f85981a.putIfAbsent(strH, manager);
            }
            this.f85982b.put(strH, Boolean.valueOf(newKeyAllowed));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void j() {
        l lVar = f85980d;
        lVar.f85981a = new ConcurrentHashMap();
        lVar.f85982b = new ConcurrentHashMap();
    }

    public <P> z0<P> a(String str, Class<P> cls) throws GeneralSecurityException {
        z0<P> z0Var = (z0<P>) b(str);
        if (z0Var.b().equals(cls)) {
            return z0Var;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + z0Var.getClass() + ", which only supports: " + z0Var.b());
    }

    public z0<?> c(String typeUrl) throws GeneralSecurityException {
        return b(typeUrl);
    }

    public boolean f() {
        return this.f85981a.isEmpty();
    }

    public boolean g(String typeUrl) {
        return this.f85982b.get(typeUrl).booleanValue();
    }

    public synchronized <P> void h(final z0<P> manager, boolean newKeyAllowed) throws GeneralSecurityException {
        i(manager, c.b.ALGORITHM_NOT_FIPS, newKeyAllowed);
    }

    public synchronized <P> void i(final z0<P> manager, c.b compatibility, boolean newKeyAllowed) throws GeneralSecurityException {
        if (!compatibility.a()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        e(manager, false, newKeyAllowed);
    }

    public synchronized void k() throws GeneralSecurityException {
        if (this != f85980d) {
            throw new GeneralSecurityException("Only the global instance can be restricted to FIPS.");
        }
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        if (!this.f85981a.isEmpty()) {
            throw new GeneralSecurityException("Could not enable FIPS mode as Registry is not empty.");
        }
        com.google.crypto.tink.config.internal.c.c();
    }

    public boolean l(String typeUrl) {
        return this.f85981a.containsKey(typeUrl);
    }

    public l() {
        this.f85981a = new ConcurrentHashMap();
        this.f85982b = new ConcurrentHashMap();
    }
}