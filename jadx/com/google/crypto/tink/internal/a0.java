package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.v;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MutableMonitoringRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f85891b = new a0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f85892c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<v> f85893a = new AtomicReference<>();

    /* JADX INFO: compiled from: MutableMonitoringRegistry.java */
    private static class b implements v {
        private b() {
        }

        @Override // com.google.crypto.tink.internal.v
        public v.a a(q keysetInfo, u annotations, String primitive, String api) {
            return w.f86054a;
        }

        b(a aVar) {
        }
    }

    public static a0 c() {
        return f85891b;
    }

    public synchronized void a() {
        this.f85893a.set(null);
    }

    public v b() {
        v vVar = this.f85893a.get();
        return vVar == null ? f85892c : vVar;
    }

    public synchronized void d(v client) {
        if (this.f85893a.get() != null) {
            throw new IllegalStateException("a monitoring client has already been registered");
        }
        this.f85893a.set(client);
    }
}