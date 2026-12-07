package com.thetransactioncompany.jsonrpc2;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JSONRPC2Notification.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends com.thetransactioncompany.jsonrpc2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Object> f95377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Object> f95378d;

    /* JADX INFO: compiled from: JSONRPC2Notification.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f95379a;

        static {
            int[] iArr = new int[c.values().length];
            f95379a = iArr;
            try {
                iArr[c.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95379a[c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(String str) {
        u(str);
        v(null);
    }

    public static b q(String str) throws JSONRPC2ParseException {
        return t(str, false, false, false);
    }

    public static b r(String str, boolean z10) throws JSONRPC2ParseException {
        return t(str, z10, false, false);
    }

    public static b s(String str, boolean z10, boolean z11) throws JSONRPC2ParseException {
        return t(str, z10, z11, false);
    }

    public static b t(String str, boolean z10, boolean z11, boolean z12) throws JSONRPC2ParseException {
        return new d(z10, z11, z12).i(str);
    }

    @Override // com.thetransactioncompany.jsonrpc2.a
    public net.minidev.json.e l() {
        net.minidev.json.e eVar = new net.minidev.json.e();
        eVar.put("method", this.f95376b);
        int i10 = a.f95379a[o().ordinal()];
        if (i10 == 1) {
            eVar.put("params", this.f95377c);
        } else if (i10 == 2) {
            eVar.put("params", this.f95378d);
        }
        eVar.put("jsonrpc", "2.0");
        Map mapF = f();
        if (mapF != null) {
            for (Map.Entry entry : mapF.entrySet()) {
                eVar.put((String) entry.getKey(), entry.getValue());
            }
        }
        return eVar;
    }

    public String m() {
        return this.f95376b;
    }

    public Map<String, Object> n() {
        return this.f95378d;
    }

    public c o() {
        List<Object> list = this.f95377c;
        return (list == null && this.f95378d == null) ? c.NO_PARAMS : list != null ? c.ARRAY : c.OBJECT;
    }

    public List<Object> p() {
        return this.f95377c;
    }

    public void u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The method name must not be null");
        }
        this.f95376b = str;
    }

    public void v(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f95378d = map;
    }

    public void w(List<Object> list) {
        if (list == null) {
            return;
        }
        this.f95377c = list;
    }

    public b(String str, List<Object> list) {
        u(str);
        w(list);
    }

    public b(String str, Map<String, Object> map) {
        u(str);
        v(map);
    }
}