package com.google.zxing.common;

import java.util.List;

/* JADX INFO: compiled from: DecoderResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f90618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f90619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<byte[]> f90621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f90623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f90624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f90625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f90626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f90627j;

    public e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public List<byte[]> a() {
        return this.f90621d;
    }

    public String b() {
        return this.f90622e;
    }

    public Integer c() {
        return this.f90624g;
    }

    public Integer d() {
        return this.f90623f;
    }

    public int e() {
        return this.f90619b;
    }

    public Object f() {
        return this.f90625h;
    }

    public byte[] g() {
        return this.f90618a;
    }

    public int h() {
        return this.f90626i;
    }

    public int i() {
        return this.f90627j;
    }

    public String j() {
        return this.f90620c;
    }

    public boolean k() {
        return this.f90626i >= 0 && this.f90627j >= 0;
    }

    public void l(Integer num) {
        this.f90624g = num;
    }

    public void m(Integer num) {
        this.f90623f = num;
    }

    public void n(int i10) {
        this.f90619b = i10;
    }

    public void o(Object obj) {
        this.f90625h = obj;
    }

    public e(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11) {
        this.f90618a = bArr;
        this.f90619b = bArr == null ? 0 : bArr.length * 8;
        this.f90620c = str;
        this.f90621d = list;
        this.f90622e = str2;
        this.f90626i = i11;
        this.f90627j = i10;
    }
}