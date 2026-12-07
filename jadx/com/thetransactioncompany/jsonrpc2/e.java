package com.thetransactioncompany.jsonrpc2;

import com.thetransactioncompany.jsonrpc2.d;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JSONRPC2Request.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends com.thetransactioncompany.jsonrpc2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Object> f95426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Object> f95427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f95428e;

    /* JADX INFO: compiled from: JSONRPC2Request.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f95429a;

        static {
            int[] iArr = new int[c.values().length];
            f95429a = iArr;
            try {
                iArr[c.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95429a[c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public e(String str, Object obj) {
        x(str);
        w(obj);
    }

    public static e r(String str) throws JSONRPC2ParseException {
        return u(str, false, false, false);
    }

    @Deprecated
    public static e s(String str, boolean z10) throws JSONRPC2ParseException {
        return u(str, z10, false, false);
    }

    @Deprecated
    public static e t(String str, boolean z10, boolean z11) throws JSONRPC2ParseException {
        return u(str, z10, z11, false);
    }

    @Deprecated
    public static e u(String str, boolean z10, boolean z11, boolean z12) throws JSONRPC2ParseException {
        return new d(z10, z11, z12).j(str);
    }

    public static e v(String str, d.a... aVarArr) throws JSONRPC2ParseException {
        return new d(aVarArr).j(str);
    }

    @Override // com.thetransactioncompany.jsonrpc2.a
    public net.minidev.json.e l() {
        net.minidev.json.e eVar = new net.minidev.json.e();
        eVar.put("method", this.f95425b);
        int i10 = a.f95429a[p().ordinal()];
        if (i10 == 1) {
            eVar.put("params", this.f95426c);
        } else if (i10 == 2) {
            eVar.put("params", this.f95427d);
        }
        eVar.put("id", this.f95428e);
        eVar.put("jsonrpc", "2.0");
        Map mapH = h();
        if (mapH != null) {
            for (Map.Entry entry : mapH.entrySet()) {
                eVar.put((String) entry.getKey(), entry.getValue());
            }
        }
        return eVar;
    }

    public Object m() {
        return this.f95428e;
    }

    public String n() {
        return this.f95425b;
    }

    public Map<String, Object> o() {
        return this.f95427d;
    }

    public c p() {
        List<Object> list = this.f95426c;
        return (list == null && this.f95427d == null) ? c.NO_PARAMS : list != null ? c.ARRAY : c.OBJECT;
    }

    public List<Object> q() {
        return this.f95426c;
    }

    public void w(Object obj) {
        if (obj == null || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String)) {
            this.f95428e = obj;
        } else {
            this.f95428e = obj.toString();
        }
    }

    public void x(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The method name must not be null");
        }
        this.f95425b = str;
    }

    public void y(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f95427d = map;
    }

    public void z(List<Object> list) {
        if (list == null) {
            return;
        }
        this.f95426c = list;
    }

    public e(String str, List<Object> list, Object obj) {
        x(str);
        z(list);
        w(obj);
    }

    public e(String str, Map<String, Object> map, Object obj) {
        x(str);
        y(map);
        w(obj);
    }
}