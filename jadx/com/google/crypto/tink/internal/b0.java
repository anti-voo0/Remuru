package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MutableParametersRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f85894b = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, o1> f85895a = new HashMap();

    b0() {
    }

    public static b0 c() {
        return f85894b;
    }

    public synchronized o1 a(String name) throws GeneralSecurityException {
        if (!this.f85895a.containsKey(name)) {
            throw new GeneralSecurityException("Name " + name + " does not exist");
        }
        return this.f85895a.get(name);
    }

    public synchronized List<String> b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f85895a.keySet());
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized void d(String name, o1 value) throws GeneralSecurityException {
        try {
            if (!this.f85895a.containsKey(name)) {
                this.f85895a.put(name, value);
                return;
            }
            if (this.f85895a.get(name).equals(value)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + name + " already exists (" + this.f85895a.get(name) + "), cannot insert " + value);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(Map<String, o1> values) throws GeneralSecurityException {
        for (Map.Entry<String, o1> entry : values.entrySet()) {
            d(entry.getKey(), entry.getValue());
        }
    }
}