package com.thetransactioncompany.jsonrpc2;

/* JADX INFO: loaded from: classes7.dex */
public class JSONRPC2ParseException extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f95370c = 3376608778436136410L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f95371d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f95372e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f95373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95374b;

    public JSONRPC2ParseException(String str) {
        super(str);
        this.f95373a = 0;
        this.f95374b = null;
    }

    public int a() {
        return this.f95373a;
    }

    public String b() {
        return this.f95374b;
    }

    public JSONRPC2ParseException(String str, String str2) {
        super(str);
        this.f95373a = 0;
        this.f95374b = str2;
    }

    public JSONRPC2ParseException(String str, int i10, String str2) {
        super(str);
        this.f95373a = 0;
        this.f95374b = null;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Cause type must be either PROTOCOL or JSON");
        }
        this.f95373a = i10;
        this.f95374b = str2;
    }
}