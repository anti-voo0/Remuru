package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f4571a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("LOCK")
    private static final Map<Object, z> f4572b = new HashMap();

    private l1() {
    }

    public static void a(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 z zVar) {
        synchronized (f4571a) {
            f4572b.put(obj, zVar);
        }
    }

    public static void b() {
        synchronized (f4571a) {
            f4572b.clear();
        }
    }

    @androidx.annotation.o0
    public static z c(@androidx.annotation.o0 Object obj) {
        z zVar;
        synchronized (f4571a) {
            zVar = f4572b.get(obj);
        }
        return zVar == null ? z.f4957a : zVar;
    }
}