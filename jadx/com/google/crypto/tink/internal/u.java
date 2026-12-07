package com.google.crypto.tink.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MonitoringAnnotations.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
@y5.j
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f86039b = new b().c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f86040a;

    /* JADX INFO: compiled from: MonitoringAnnotations.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap<String, String> f86041a = new HashMap<>();

        @y5.a
        public b a(String name, String value) {
            HashMap<String, String> map = this.f86041a;
            if (map == null) {
                throw new IllegalStateException("add cannot be called after build()");
            }
            map.put(name, value);
            return this;
        }

        @y5.a
        public b b(Map<String, String> newEntries) {
            HashMap<String, String> map = this.f86041a;
            if (map == null) {
                throw new IllegalStateException("addAll cannot be called after build()");
            }
            map.putAll(newEntries);
            return this;
        }

        public u c() {
            if (this.f86041a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            u uVar = new u(Collections.unmodifiableMap(this.f86041a));
            this.f86041a = null;
            return uVar;
        }
    }

    public static b b() {
        return new b();
    }

    public boolean a() {
        return this.f86040a.isEmpty();
    }

    public Map<String, String> c() {
        return this.f86040a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f86040a.equals(((u) obj).f86040a);
        }
        return false;
    }

    public int hashCode() {
        return this.f86040a.hashCode();
    }

    public String toString() {
        return this.f86040a.toString();
    }

    private u(Map<String, String> entries) {
        this.f86040a = entries;
    }
}