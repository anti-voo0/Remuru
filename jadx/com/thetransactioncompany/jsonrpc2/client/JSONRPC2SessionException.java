package com.thetransactioncompany.jsonrpc2.client;

/* JADX INFO: loaded from: classes7.dex */
public class JSONRPC2SessionException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f95380b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f95381c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f95382d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f95383e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f95384f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f95385g = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f95386a;

    public JSONRPC2SessionException(String str) {
        super(str);
        this.f95386a = 0;
    }

    public int a() {
        return this.f95386a;
    }

    public JSONRPC2SessionException(String str, int i10) {
        super(str);
        this.f95386a = i10;
    }

    public JSONRPC2SessionException(String str, int i10, Throwable th) {
        super(str, th);
        this.f95386a = i10;
    }
}