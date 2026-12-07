package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.b0;
import com.squareup.okhttp.y;
import java.io.IOException;
import okio.a1;

/* JADX INFO: compiled from: HttpStream.java */
/* JADX INFO: loaded from: classes7.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f95122a = 100;

    void a() throws IOException;

    void b(n nVar) throws IOException;

    a0.b c() throws IOException;

    void cancel();

    void d(h hVar);

    a1 e(y yVar, long j10) throws IOException;

    void f(y yVar) throws IOException;

    b0 g(a0 a0Var) throws IOException;
}