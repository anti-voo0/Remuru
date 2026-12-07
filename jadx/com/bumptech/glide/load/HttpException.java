package com.bumptech.glide.load;

import androidx.annotation.q0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpException extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f75011b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f75012c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f75013a;

    public HttpException(int i10) {
        this(android.support.v4.media.a.a("Http request failed with status code: ", i10), i10, null);
    }

    public int a() {
        return this.f75013a;
    }

    public HttpException(String str) {
        this(str, -1, null);
    }

    public HttpException(String str, int i10) {
        this(str, i10, null);
    }

    public HttpException(String str, int i10, @q0 Throwable th) {
        super(str, th);
        this.f75013a = i10;
    }
}