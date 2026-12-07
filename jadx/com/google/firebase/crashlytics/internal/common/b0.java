package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: compiled from: DeliveryMechanism.java */
/* JADX INFO: loaded from: classes5.dex */
public enum b0 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f88436id;

    b0(int i10) {
        this.f88436id = i10;
    }

    public static b0 b(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int c() {
        return this.f88436id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f88436id);
    }
}