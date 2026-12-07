package com.thetransactioncompany.jsonrpc2;

import net.minidev.json.j;

/* JADX INFO: loaded from: classes7.dex */
public class JSONRPC2Error extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f95362c = 4682571044532698806L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JSONRPC2Error f95363d = new JSONRPC2Error(-32700, "JSON parse error", null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JSONRPC2Error f95364e = new JSONRPC2Error(-32600, "Invalid request", null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JSONRPC2Error f95365f = new JSONRPC2Error(-32601, "Method not found", null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JSONRPC2Error f95366g = new JSONRPC2Error(-32602, "Invalid parameters", null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JSONRPC2Error f95367h = new JSONRPC2Error(-32603, "Internal error", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f95368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f95369b;

    public JSONRPC2Error(int i10, String str) {
        this(i10, str, null);
    }

    public JSONRPC2Error a(String str) {
        return new JSONRPC2Error(this.f95368a, getMessage() + str, this.f95369b);
    }

    public int b() {
        return this.f95368a;
    }

    public Object c() {
        return this.f95369b;
    }

    public JSONRPC2Error d(Object obj) {
        return new JSONRPC2Error(this.f95368a, getMessage(), obj);
    }

    public net.minidev.json.e e() {
        net.minidev.json.e eVar = new net.minidev.json.e();
        eVar.put("code", Integer.valueOf(this.f95368a));
        eVar.put("message", super.getMessage());
        Object obj = this.f95369b;
        if (obj != null) {
            eVar.put("data", obj);
        }
        return eVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof JSONRPC2Error) && this.f95368a == ((JSONRPC2Error) obj).b();
    }

    public int hashCode() {
        return Integer.hashCode(this.f95368a);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return net.minidev.json.e.p(e(), j.f112372a);
    }

    public JSONRPC2Error(int i10, String str, Object obj) {
        super(str);
        this.f95368a = i10;
        this.f95369b = obj;
    }
}