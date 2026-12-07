package com.thetransactioncompany.jsonrpc2;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minidev.json.writer.i;

/* JADX INFO: compiled from: JSONRPC2Parser.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.minidev.json.parser.a f95423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a> f95424b;

    /* JADX INFO: compiled from: JSONRPC2Parser.java */
    public enum a {
        PRESERVE_ORDER,
        IGNORE_VERSION,
        PARSE_NON_STD_MEMBERS,
        ALLOW_NULL_ERROR_IN_RESPONSE
    }

    public d() {
        this(new a[0]);
    }

    private static a[] a(boolean z10, boolean z11, boolean z12) {
        LinkedList linkedList = new LinkedList();
        if (z10) {
            linkedList.add(a.PRESERVE_ORDER);
        }
        if (z11) {
            linkedList.add(a.IGNORE_VERSION);
        }
        if (z12) {
            linkedList.add(a.PARSE_NON_STD_MEMBERS);
        }
        return (a[]) linkedList.toArray(new a[0]);
    }

    private static void b(Object obj, String str) throws JSONRPC2ParseException {
        if (obj == null) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0: Version string missing", str);
        }
        if (!(obj instanceof String)) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0: Version not a JSON string", str);
        }
        if (!obj.equals("2.0")) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0: Version must be \"2.0\"", str);
        }
    }

    private boolean f(Map<String, Object> map) {
        return c().contains(a.ALLOW_NULL_ERROR_IN_RESPONSE) ? map.get("error") != null : map.containsKey("error");
    }

    private Map<String, Object> g(String str) throws JSONRPC2ParseException {
        if (str.trim().isEmpty()) {
            throw new JSONRPC2ParseException("Invalid JSON: Empty string", 1, str);
        }
        try {
            Object objM = this.f95424b.contains(a.PRESERVE_ORDER) ? this.f95423a.m(str, new i().f112528c) : this.f95423a.k(str);
            if (objM instanceof List) {
                throw new JSONRPC2ParseException("JSON-RPC 2.0 batch requests/notifications not supported", str);
            }
            if (objM instanceof Map) {
                return (Map) objM;
            }
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 message: Message must be a JSON object", str);
        } catch (Exception unused) {
            throw new JSONRPC2ParseException("Invalid JSON", 1, str);
        }
    }

    public Set<a> c() {
        return Collections.unmodifiableSet(this.f95424b);
    }

    @Deprecated
    public void d(boolean z10) {
        if (z10) {
            this.f95424b.add(a.IGNORE_VERSION);
        } else {
            this.f95424b.remove(a.IGNORE_VERSION);
        }
    }

    @Deprecated
    public boolean e() {
        return this.f95424b.contains(a.IGNORE_VERSION);
    }

    public com.thetransactioncompany.jsonrpc2.a h(String str) throws JSONRPC2ParseException {
        try {
            return j(str);
        } catch (JSONRPC2ParseException e10) {
            if (e10.a() == 1) {
                throw e10;
            }
            try {
                return i(str);
            } catch (JSONRPC2ParseException e11) {
                if (e11.a() == 1) {
                    throw e11;
                }
                try {
                    return k(str);
                } catch (JSONRPC2ParseException e12) {
                    if (e12.a() == 1) {
                        throw e12;
                    }
                    throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 message", 0, str);
                }
            }
        }
    }

    public b i(String str) throws JSONRPC2ParseException {
        b bVar;
        Map<String, Object> mapG = g(str);
        Object objRemove = mapG.remove("jsonrpc");
        if (!this.f95424b.contains(a.IGNORE_VERSION)) {
            b(objRemove, str);
        }
        Object objRemove2 = mapG.remove("method");
        if (objRemove2 == null) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 notification: Method name missing", str);
        }
        if (!(objRemove2 instanceof String)) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 notification: Method name not a JSON string", str);
        }
        String str2 = (String) objRemove2;
        if (str2.isEmpty()) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 notification: Method name is an empty string", str);
        }
        Object obj = mapG.get("params");
        if (obj == null) {
            bVar = new b(str2);
        } else if (obj instanceof List) {
            bVar = new b(str2, (List<Object>) obj);
        } else {
            if (!(obj instanceof Map)) {
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 notification: Method parameters have unexpected JSON type", str);
            }
            bVar = new b(str2, (Map<String, Object>) obj);
        }
        if (this.f95424b.contains(a.PARSE_NON_STD_MEMBERS)) {
            for (Map.Entry<String, Object> entry : mapG.entrySet()) {
                bVar.b(entry.getKey(), entry.getValue());
            }
        }
        return bVar;
    }

    public e j(String str) throws JSONRPC2ParseException {
        e eVar;
        Map<String, Object> mapG = g(str);
        Object objRemove = mapG.remove("jsonrpc");
        if (!this.f95424b.contains(a.IGNORE_VERSION)) {
            b(objRemove, str);
        }
        Object objRemove2 = mapG.remove("method");
        if (objRemove2 == null) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Method name missing", str);
        }
        if (!(objRemove2 instanceof String)) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Method name not a JSON string", str);
        }
        String str2 = (String) objRemove2;
        if (str2.isEmpty()) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Method name is an empty string", str);
        }
        if (!mapG.containsKey("id")) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Missing identifier", str);
        }
        Object objRemove3 = mapG.remove("id");
        if (objRemove3 != null && !(objRemove3 instanceof Number) && !(objRemove3 instanceof Boolean) && !(objRemove3 instanceof String)) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Identifier not a JSON scalar", str);
        }
        Object objRemove4 = mapG.remove("params");
        if (objRemove4 == null) {
            eVar = new e(str2, objRemove3);
        } else if (objRemove4 instanceof List) {
            eVar = new e(str2, (List<Object>) objRemove4, objRemove3);
        } else {
            if (!(objRemove4 instanceof Map)) {
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 request: Method parameters have unexpected JSON type", str);
            }
            eVar = new e(str2, (Map<String, Object>) objRemove4, objRemove3);
        }
        if (this.f95424b.contains(a.PARSE_NON_STD_MEMBERS)) {
            for (Map.Entry<String, Object> entry : mapG.entrySet()) {
                eVar.b(entry.getKey(), entry.getValue());
            }
        }
        return eVar;
    }

    public f k(String str) throws JSONRPC2ParseException {
        f fVar;
        Map<String, Object> mapG = g(str);
        Object objRemove = mapG.remove("jsonrpc");
        if (!this.f95424b.contains(a.IGNORE_VERSION)) {
            b(objRemove, str);
        }
        Object objRemove2 = mapG.remove("id");
        if (objRemove2 != null && !(objRemove2 instanceof Boolean) && !(objRemove2 instanceof Number) && !(objRemove2 instanceof String)) {
            throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Identifier not a JSON scalar", str);
        }
        if (mapG.containsKey("result") && !f(mapG)) {
            fVar = new f(mapG.remove("result"), objRemove2);
        } else {
            if (mapG.containsKey("result") || !f(mapG)) {
                if (mapG.containsKey("result") && f(mapG)) {
                    throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: You cannot have result and error at the same time", str);
                }
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Neither result nor error specified", str);
            }
            Object objRemove3 = mapG.remove("error");
            if (objRemove3 == null) {
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Missing error object", str);
            }
            if (!(objRemove3 instanceof Map)) {
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Error object not a JSON object");
            }
            Map map = (Map) objRemove3;
            try {
                try {
                    fVar = new f(new JSONRPC2Error(((Number) map.get("code")).intValue(), (String) map.get("message"), map.get("data")), objRemove2);
                } catch (Exception unused) {
                    throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Error message missing or not a string", str);
                }
            } catch (Exception unused2) {
                throw new JSONRPC2ParseException("Invalid JSON-RPC 2.0 response: Error code missing or not an integer", str);
            }
        }
        if (this.f95424b.contains(a.PARSE_NON_STD_MEMBERS)) {
            for (Map.Entry<String, Object> entry : mapG.entrySet()) {
                fVar.b(entry.getKey(), entry.getValue());
            }
        }
        return fVar;
    }

    @Deprecated
    public void l(boolean z10) {
        if (z10) {
            this.f95424b.add(a.PARSE_NON_STD_MEMBERS);
        } else {
            this.f95424b.remove(a.PARSE_NON_STD_MEMBERS);
        }
    }

    @Deprecated
    public boolean m() {
        return this.f95424b.contains(a.PARSE_NON_STD_MEMBERS);
    }

    @Deprecated
    public void n(boolean z10) {
        if (z10) {
            this.f95424b.add(a.PRESERVE_ORDER);
        } else {
            this.f95424b.remove(a.PRESERVE_ORDER);
        }
    }

    @Deprecated
    public boolean o() {
        return this.f95424b.contains(a.PRESERVE_ORDER);
    }

    @Deprecated
    public d(boolean z10) {
        this(z10, false, false);
    }

    @Deprecated
    public d(boolean z10, boolean z11) {
        this(a(z10, z11, false));
    }

    @Deprecated
    public d(boolean z10, boolean z11, boolean z12) {
        this(a(z10, z11, z12));
    }

    public d(a... aVarArr) {
        HashSet hashSet = new HashSet();
        this.f95424b = hashSet;
        this.f95423a = new net.minidev.json.parser.a(net.minidev.json.parser.a.f112407u);
        hashSet.addAll(Arrays.asList(aVarArr));
    }
}