package com.loc;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: HttpRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fp extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, String> f92383a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map<String, String> f92384b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f92385c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f92386d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f92387e = null;

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return this.f92383a;
    }

    @Override // com.loc.bu
    public final String b() {
        return this.f92385c;
    }

    @Override // com.loc.s, com.loc.bu
    public final String c() {
        return !TextUtils.isEmpty(this.f92387e) ? this.f92387e : super.c();
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.f92386d;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return this.f92384b;
    }

    public final void a(Map<String, String> map) {
        this.f92383a = map;
    }

    public final void b(String str) {
        this.f92385c = str;
    }

    public final void c(String str) {
        this.f92387e = str;
    }

    public final void a(byte[] bArr) {
        this.f92386d = bArr;
    }

    public final void b(Map<String, String> map) {
        this.f92384b = map;
    }
}