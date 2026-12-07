package com.google.crypto.tink.tinkkey;

import y5.j;

/* JADX INFO: compiled from: KeyAccess.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88047a;

    private a(boolean canAccessSecret) {
        this.f88047a = canAccessSecret;
    }

    public static a b() {
        return new a(false);
    }

    static a c() {
        return new a(true);
    }

    public boolean a() {
        return this.f88047a;
    }
}