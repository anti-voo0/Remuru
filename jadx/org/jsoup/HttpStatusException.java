package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class HttpStatusException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f116713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f116714b;

    public HttpStatusException(String str, int i10, String str2) {
        super(str + ". Status=" + i10 + ", URL=[" + str2 + "]");
        this.f116713a = i10;
        this.f116714b = str2;
    }

    public int a() {
        return this.f116713a;
    }

    public String b() {
        return this.f116714b;
    }
}