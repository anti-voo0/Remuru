package com.squareup.okhttp;

import com.squareup.okhttp.z;
import java.io.EOFException;

/* JADX INFO: compiled from: FormEncodingBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u f95215b = u.c("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okio.l f95216a = new okio.l();

    public p a(String str, String str2) throws EOFException {
        if (this.f95216a.size() > 0) {
            this.f95216a.p0(38);
        }
        s.g(this.f95216a, str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, true, true);
        this.f95216a.p0(61);
        s.g(this.f95216a, str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, true, true);
        return this;
    }

    public p b(String str, String str2) throws EOFException {
        if (this.f95216a.size() > 0) {
            this.f95216a.p0(38);
        }
        s.g(this.f95216a, str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, true, true);
        this.f95216a.p0(61);
        s.g(this.f95216a, str2, 0, str2.length(), " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, true, true);
        return this;
    }

    public z c() {
        return new z.a(f95215b, this.f95216a.e0());
    }
}