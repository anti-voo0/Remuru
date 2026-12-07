package com.thetransactioncompany.jsonrpc2;

import com.thetransactioncompany.jsonrpc2.d;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JSONRPC2Message.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements net.minidev.json.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f95375a = null;

    public static a i(String str) throws JSONRPC2ParseException {
        return j(str, false, false);
    }

    @Deprecated
    public static a j(String str, boolean z10, boolean z11) throws JSONRPC2ParseException {
        return new d(z10, z11).h(str);
    }

    public static a k(String str, d.a... aVarArr) throws JSONRPC2ParseException {
        return new d(aVarArr).h(str);
    }

    @Deprecated
    public void a(String str, Object obj) {
        b(str, obj);
    }

    public void b(String str, Object obj) {
        if (str == null || str.equals("method") || str.equals("id") || str.equals("params") || str.equals("result") || str.equals("error") || str.equals("jsonrpc")) {
            throw new IllegalArgumentException("Non-standard member name violation");
        }
        if (obj != null && !(obj instanceof Boolean) && !(obj instanceof Number) && !(obj instanceof String) && !(obj instanceof List) && !(obj instanceof Map)) {
            throw new IllegalArgumentException("Illegal non-standard member value, must map to a valid JSON type");
        }
        if (this.f95375a == null) {
            this.f95375a = new HashMap();
        }
        this.f95375a.put(str, obj);
    }

    @Deprecated
    public Object d(String str) {
        return g(str);
    }

    @Override // net.minidev.json.b
    public String e() {
        return toString();
    }

    @Deprecated
    public Map<String, Object> f() {
        return h();
    }

    public Object g(String str) {
        Map<String, Object> map = this.f95375a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public Map<String, Object> h() {
        Map<String, Object> map = this.f95375a;
        return map != null ? map : Collections.EMPTY_MAP;
    }

    public abstract net.minidev.json.e l();

    public String toString() {
        return l().toString();
    }
}