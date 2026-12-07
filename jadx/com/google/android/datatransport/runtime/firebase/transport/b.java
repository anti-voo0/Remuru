package com.google.android.datatransport.runtime.firebase.transport;

import m6.a;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f77509b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f77510a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f77511a = null;

        a() {
        }

        public b a() {
            return new b(this.f77511a);
        }

        public a b(e eVar) {
            this.f77511a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f77510a = eVar;
    }

    public static b a() {
        return f77509b;
    }

    public static a d() {
        return new a();
    }

    @a.b
    public e b() {
        e eVar = this.f77510a;
        return eVar == null ? e.b() : eVar;
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    @a.InterfaceC1212a(name = "storageMetrics")
    public e c() {
        return this.f77510a;
    }
}