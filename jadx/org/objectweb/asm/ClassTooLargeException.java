package org.objectweb.asm;

import androidx.camera.camera2.internal.q2;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassTooLargeException extends IndexOutOfBoundsException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f117277c = 160715609518896765L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f117278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f117279b;

    public ClassTooLargeException(String str, int i10) {
        super(q2.a("Class too large: ", str));
        this.f117278a = str;
        this.f117279b = i10;
    }

    public String a() {
        return this.f117278a;
    }

    public int b() {
        return this.f117279b;
    }
}