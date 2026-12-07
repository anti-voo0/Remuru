package net.minidev.json;

import androidx.navigation.f3;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: JSONObject.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends HashMap<String, Object> implements c, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f112355a = -503443796854799292L;

    public e() {
    }

    public static String d(String str) {
        return j.c(str);
    }

    protected static a j(a aVar, Object obj) {
        if (obj == null) {
            return aVar;
        }
        if (aVar != null) {
            aVar.addAll((a) obj);
            return aVar;
        }
        aVar.add(obj);
        return aVar;
    }

    private static a k(a aVar, a aVar2) {
        aVar.addAll(aVar2);
        return aVar;
    }

    protected static e l(e eVar, Object obj) {
        if (obj == null) {
            return eVar;
        }
        if (obj instanceof e) {
            return m(eVar, (e) obj);
        }
        throw new RuntimeException("JSON merge can not merge JSONObject with " + obj.getClass());
    }

    private static e m(e eVar, e eVar2) {
        if (eVar2 == null) {
            return eVar;
        }
        for (String str : eVar.keySet()) {
            Object obj = eVar.get(str);
            Object obj2 = eVar2.get(str);
            if (obj2 != null) {
                if (obj instanceof a) {
                    eVar.put(str, j((a) obj, obj2));
                } else if (obj instanceof e) {
                    eVar.put(str, l((e) obj, obj2));
                } else if (!obj.equals(obj2)) {
                    if (obj.getClass().equals(obj2.getClass())) {
                        throw new RuntimeException(f3.a(obj, new StringBuilder("JSON merge can not merge two "), " Object together"));
                    }
                    throw new RuntimeException("JSON merge can not merge " + obj.getClass().getName() + " with " + obj2.getClass().getName());
                }
            }
        }
        for (String str2 : eVar2.keySet()) {
            if (!eVar.containsKey(str2)) {
                eVar.put(str2, eVar2.get(str2));
            }
        }
        return eVar;
    }

    public static String o(Map<String, ? extends Object> map) {
        return p(map, j.f112372a);
    }

    public static String p(Map<String, ? extends Object> map, h hVar) {
        StringBuilder sb2 = new StringBuilder();
        try {
            s(map, sb2, hVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public static void r(Map<String, ? extends Object> map, Appendable appendable) throws IOException {
        s(map, appendable, j.f112372a);
    }

    public static void s(Map<String, ? extends Object> map, Appendable appendable, h hVar) throws IOException {
        if (map == null) {
            appendable.append("null");
        } else {
            net.minidev.json.reader.e.f112450i.a(map, appendable, hVar);
        }
    }

    public static void t(String str, Object obj, Appendable appendable, h hVar) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (hVar.i(str)) {
            appendable.append('\"');
            j.f(str, appendable, hVar);
            appendable.append('\"');
        } else {
            appendable.append(str);
        }
        appendable.append(':');
        if (obj instanceof String) {
            hVar.t(appendable, (String) obj);
        } else {
            j.O(obj, appendable, hVar);
        }
    }

    public e a(String str, Object obj) {
        put(str, obj);
        return this;
    }

    @Override // net.minidev.json.f
    public void b(Appendable appendable) throws IOException {
        s(this, appendable, j.f112372a);
    }

    @Override // net.minidev.json.c
    public String c(h hVar) {
        return p(this, hVar);
    }

    @Override // net.minidev.json.b
    public String e() {
        return p(this, j.f112372a);
    }

    public Number g(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj instanceof Number ? (Number) obj : Long.valueOf(obj.toString());
    }

    public String h(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // net.minidev.json.g
    public void i(Appendable appendable, h hVar) throws IOException {
        s(this, appendable, hVar);
    }

    public void n(Object obj) {
        l(this, obj);
    }

    public String q(h hVar) {
        return p(this, hVar);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return p(this, j.f112372a);
    }

    public e(int i10) {
        super(i10);
    }

    public e(Map<String, ?> map) {
        super(map);
    }
}