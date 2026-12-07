package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: OneofInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f86776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f86777c;

    public c3(int id2, Field caseField, Field valueField) {
        this.f86775a = id2;
        this.f86776b = caseField;
        this.f86777c = valueField;
    }

    public Field a() {
        return this.f86776b;
    }

    public int b() {
        return this.f86775a;
    }

    public Field c() {
        return this.f86777c;
    }
}