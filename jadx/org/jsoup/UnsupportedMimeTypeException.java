package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f116715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f116716b;

    public UnsupportedMimeTypeException(String str, String str2, String str3) {
        super(str);
        this.f116715a = str2;
        this.f116716b = str3;
    }

    public String a() {
        return this.f116715a;
    }

    public String b() {
        return this.f116716b;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f116715a + ", URL=" + this.f116716b;
    }
}