package com.google.crypto.tink;

import androidx.camera.camera2.internal.q2;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: KmsClients.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<j1> f86338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CopyOnWriteArrayList<j1> f86339b = new CopyOnWriteArrayList<>();

    private k1() {
    }

    public static void a(j1 client) {
        f86339b.add(client);
    }

    public static j1 b(String keyUri) throws GeneralSecurityException {
        for (j1 j1Var : f86339b) {
            if (j1Var.a(keyUri)) {
                return j1Var;
            }
        }
        throw new GeneralSecurityException(q2.a("No KMS client does support: ", keyUri));
    }

    @Deprecated
    public static synchronized j1 c(String keyUri) throws GeneralSecurityException {
        j1 next;
        try {
            if (f86338a == null) {
                f86338a = d();
            }
            Iterator<j1> it = f86338a.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.a(keyUri)) {
                }
            }
            throw new GeneralSecurityException("No KMS client does support: " + keyUri);
        } catch (Throwable th) {
            throw th;
        }
        return next;
    }

    private static List<j1> d() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ServiceLoader.load(j1.class).iterator();
        while (it.hasNext()) {
            arrayList.add((j1) it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    static void e() {
        f86339b.clear();
    }
}