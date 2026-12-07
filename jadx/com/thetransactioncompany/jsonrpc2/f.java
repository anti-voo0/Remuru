package com.thetransactioncompany.jsonrpc2;

import com.thetransactioncompany.jsonrpc2.d;
import java.util.Map;

/* JADX INFO: compiled from: JSONRPC2Response.java */
/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f95430b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONRPC2Error f95431c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f95432d = null;

    public f(Object obj, Object obj2) {
        x(obj);
        w(obj2);
    }

    public static f q(String str) throws JSONRPC2ParseException {
        return u(str, new d.a[0]);
    }

    @Deprecated
    public static f r(String str, boolean z10) throws JSONRPC2ParseException {
        return t(str, z10, false, false);
    }

    @Deprecated
    public static f s(String str, boolean z10, boolean z11) throws JSONRPC2ParseException {
        return t(str, z10, z11, false);
    }

    @Deprecated
    public static f t(String str, boolean z10, boolean z11, boolean z12) throws JSONRPC2ParseException {
        return new d(z10, z11, z12).k(str);
    }

    public static f u(String str, d.a... aVarArr) throws JSONRPC2ParseException {
        return new d(aVarArr).k(str);
    }

    @Override // com.thetransactioncompany.jsonrpc2.a
    public net.minidev.json.e l() {
        net.minidev.json.e eVar = new net.minidev.json.e();
        JSONRPC2Error jSONRPC2Error = this.f95431c;
        if (jSONRPC2Error != null) {
            eVar.put("error", jSONRPC2Error.e());
        } else {
            eVar.put("result", this.f95430b);
        }
        eVar.put("id", this.f95432d);
        eVar.put("jsonrpc", "2.0");
        Map mapH = h();
        if (mapH != null) {
            for (Map.Entry entry : mapH.entrySet()) {
                eVar.put((String) entry.getKey(), entry.getValue());
            }
        }
        return eVar;
    }

    public JSONRPC2Error m() {
        return this.f95431c;
    }

    public Object n() {
        return this.f95432d;
    }

    public Object o() {
        return this.f95430b;
    }

    public boolean p() {
        return this.f95431c == null;
    }

    public void v(JSONRPC2Error jSONRPC2Error) {
        if (jSONRPC2Error == null) {
            throw new IllegalArgumentException("The error object cannot be null");
        }
        this.f95431c = jSONRPC2Error;
        this.f95430b = null;
    }

    public void w(Object obj) {
        if (obj == null || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String)) {
            this.f95432d = obj;
        } else {
            this.f95432d = obj.toString();
        }
    }

    public void x(Object obj) {
        this.f95430b = obj;
        this.f95431c = null;
    }

    public f(Object obj) {
        x(null);
        w(obj);
    }

    public f(JSONRPC2Error jSONRPC2Error, Object obj) {
        v(jSONRPC2Error);
        w(obj);
    }
}