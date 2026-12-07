package com.google.crypto.tink;

/* JADX INFO: compiled from: KeyStatus.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f85207b = new a1("ENABLED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1 f85208c = new a1("DISABLED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f85209d = new a1("DESTROYED");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f85210a;

    private a1(String name) {
        this.f85210a = name;
    }

    public String toString() {
        return this.f85210a;
    }
}