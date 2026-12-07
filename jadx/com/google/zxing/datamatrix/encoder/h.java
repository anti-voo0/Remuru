package com.google.zxing.datamatrix.encoder;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f90708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.e f90709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.zxing.e f90710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f90711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f90712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f90713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f90714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f90715i;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f90707a = sb2.toString();
        this.f90708b = l.FORCE_NONE;
        this.f90711e = new StringBuilder(str.length());
        this.f90713g = -1;
    }

    private int i() {
        return this.f90707a.length() - this.f90715i;
    }

    public int a() {
        return this.f90711e.length();
    }

    public StringBuilder b() {
        return this.f90711e;
    }

    public char c() {
        return this.f90707a.charAt(this.f90712f);
    }

    public char d() {
        return this.f90707a.charAt(this.f90712f);
    }

    public String e() {
        return this.f90707a;
    }

    public int f() {
        return this.f90713g;
    }

    public int g() {
        return i() - this.f90712f;
    }

    public k h() {
        return this.f90714h;
    }

    public boolean j() {
        return this.f90712f < i();
    }

    public void k() {
        this.f90713g = -1;
    }

    public void l() {
        this.f90714h = null;
    }

    public void m(com.google.zxing.e eVar, com.google.zxing.e eVar2) {
        this.f90709c = eVar;
        this.f90710d = eVar2;
    }

    public void n(int i10) {
        this.f90715i = i10;
    }

    public void o(l lVar) {
        this.f90708b = lVar;
    }

    public void p(int i10) {
        this.f90713g = i10;
    }

    public void q() {
        r(this.f90711e.length());
    }

    public void r(int i10) {
        k kVar = this.f90714h;
        if (kVar == null || i10 > kVar.b()) {
            this.f90714h = k.o(i10, this.f90708b, this.f90709c, this.f90710d, true);
        }
    }

    public void s(char c10) {
        this.f90711e.append(c10);
    }

    public void t(String str) {
        this.f90711e.append(str);
    }
}