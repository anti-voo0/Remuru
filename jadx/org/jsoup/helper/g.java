package org.jsoup.helper;

import java.io.IOException;
import java.io.InputStream;
import org.jsoup.helper.d;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d.C1282d f116796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d.e f116797b;

    g(d.C1282d c1282d, d.e eVar) {
        this.f116796a = c1282d;
        this.f116797b = eVar;
    }

    abstract d.e a() throws IOException;

    abstract InputStream b() throws IOException;

    abstract void c();
}