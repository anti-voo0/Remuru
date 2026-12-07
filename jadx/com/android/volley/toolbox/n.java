package com.android.volley.toolbox;

import androidx.annotation.q0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HttpResponse.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f72709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.android.volley.i> f72710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f72711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final InputStream f72712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final byte[] f72713e;

    public n(int i10, List<com.android.volley.i> list) {
        this(i10, list, -1, null);
    }

    @q0
    public final InputStream a() {
        InputStream inputStream = this.f72712d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f72713e != null) {
            return new ByteArrayInputStream(this.f72713e);
        }
        return null;
    }

    @q0
    public final byte[] b() {
        return this.f72713e;
    }

    public final int c() {
        return this.f72711c;
    }

    public final List<com.android.volley.i> d() {
        return Collections.unmodifiableList(this.f72710b);
    }

    public final int e() {
        return this.f72709a;
    }

    public n(int i10, List<com.android.volley.i> list, int i11, InputStream inputStream) {
        this.f72709a = i10;
        this.f72710b = list;
        this.f72711c = i11;
        this.f72712d = inputStream;
        this.f72713e = null;
    }

    public n(int i10, List<com.android.volley.i> list, byte[] bArr) {
        this.f72709a = i10;
        this.f72710b = list;
        this.f72711c = bArr.length;
        this.f72713e = bArr;
        this.f72712d = null;
    }
}