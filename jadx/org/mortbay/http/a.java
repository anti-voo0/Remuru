package org.mortbay.http;

import androidx.camera.core.impl.utils.i;
import androidx.compose.material3.ob;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import org.mortbay.util.b;
import org.mortbay.util.c;

/* JADX INFO: compiled from: PathMap.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends HashMap implements Externalizable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f117246i = System.getProperty("org.mortbay.http.PathMap.separators", ":,");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f117247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f117248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f117249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List f117250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Map.Entry f117251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Map.Entry f117252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Set f117253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f117254h;

    /* JADX INFO: renamed from: org.mortbay.http.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PathMap.java */
    private static class C1291a implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f117255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f117256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient String f117257c;

        C1291a(Object obj, Object obj2) {
            this.f117255a = obj;
            this.f117256b = obj2;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f117255a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f117256b;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException();
        }

        public String toString() {
            if (this.f117257c == null) {
                this.f117257c = this.f117255a + "=" + this.f117256b;
            }
            return this.f117257c;
        }
    }

    public a() {
        super(11);
        this.f117247a = new c();
        this.f117248b = new c();
        this.f117249c = new c();
        this.f117250d = null;
        this.f117251e = null;
        this.f117252f = null;
        this.f117254h = false;
        this.f117253g = entrySet();
    }

    public static boolean d(String str, String str2) throws IllegalArgumentException {
        char cCharAt = str.charAt(0);
        if (cCharAt == '/') {
            if (str.length() == 1 || str.equals(str2) || (str.endsWith("/*") && str.regionMatches(0, str2, 0, str.length() - 2))) {
                return true;
            }
            if (str2.startsWith(str) && str2.charAt(str.length()) == ';') {
                return true;
            }
        } else if (cCharAt == '*') {
            return str2.regionMatches((str2.length() - str.length()) + 1, str, 1, str.length() - 1);
        }
        return false;
    }

    public static boolean e(String str, String str2, boolean z10) throws IllegalArgumentException {
        char cCharAt = str.charAt(0);
        if (cCharAt == '/') {
            if ((!z10 && str.length() == 1) || str.equals(str2)) {
                return true;
            }
            if (str.endsWith("/*") && str.regionMatches(0, str2, 0, str.length() - 2)) {
                return true;
            }
            if (str2.startsWith(str) && str2.charAt(str.length()) == ';') {
                return true;
            }
        } else if (cCharAt == '*') {
            return str2.regionMatches((str2.length() - str.length()) + 1, str, 1, str.length() - 1);
        }
        return false;
    }

    public static String g(String str, String str2) {
        if (str.charAt(0) != '/' || str.length() == 1 || str.equals(str2) || !str.endsWith("/*") || !str.regionMatches(0, str2, 0, str.length() - 2) || str2.length() == str.length() - 2) {
            return null;
        }
        return str2.substring(str.length() - 2);
    }

    public static String h(String str, String str2) {
        char cCharAt = str.charAt(0);
        if (cCharAt != '/') {
            if (cCharAt == '*' && str2.regionMatches(str2.length() - (str.length() - 1), str, 1, str.length() - 1)) {
                return str2;
            }
            return null;
        }
        if (str.length() == 1 || str.equals(str2)) {
            return str2;
        }
        if (str.endsWith("/*") && str.regionMatches(0, str2, 0, str.length() - 2)) {
            return str2.substring(0, str.length() - 2);
        }
        if (str2.startsWith(str) && str2.charAt(str.length()) == ';') {
            return str2;
        }
        return null;
    }

    public static String i(String str, String str2, String str3) {
        String strG = g(str2, str3);
        if (strG != null) {
            str3 = strG;
        }
        if (str3.startsWith("./")) {
            str3 = str3.substring(2);
        }
        if (!str.endsWith("/")) {
            return str3.startsWith("/") ? str.concat(str3) : i.a(str, "/", str3);
        }
        if (!str3.startsWith("/")) {
            return str.concat(str3);
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(str3.substring(1));
        return sbA.toString();
    }

    public static void j(String str) {
        f117246i = str;
    }

    public Map.Entry a(String str) {
        Map.Entry entryB;
        Map.Entry entryB2;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0 && (iIndexOf = str.indexOf(63)) < 0) {
            iIndexOf = str.length();
        }
        int iIndexOf2 = 0;
        Map.Entry entryB3 = this.f117249c.b(str, 0, iIndexOf);
        if (entryB3 != null) {
            return (Map.Entry) entryB3.getValue();
        }
        int iLastIndexOf = iIndexOf;
        do {
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
            if (iLastIndexOf < 0) {
                Map.Entry entry = this.f117251e;
                if (entry != null) {
                    return entry;
                }
                do {
                    iIndexOf2 = str.indexOf(46, iIndexOf2 + 1);
                    if (iIndexOf2 <= 0) {
                        return this.f117252f;
                    }
                    entryB = this.f117248b.b(str, iIndexOf2 + 1, (iIndexOf - iIndexOf2) - 1);
                } while (entryB == null);
                return (Map.Entry) entryB.getValue();
            }
            entryB2 = this.f117247a.b(str, 0, iLastIndexOf);
        } while (entryB2 == null);
        return (Map.Entry) entryB2.getValue();
    }

    public List b(String str) {
        if (str == null) {
            return org.mortbay.util.a.j(null, false);
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0 && (iIndexOf = str.indexOf(63)) < 0) {
            iIndexOf = str.length();
        }
        Map.Entry entryB = this.f117249c.b(str, 0, iIndexOf);
        Object objB = entryB != null ? org.mortbay.util.a.b(null, entryB.getValue()) : null;
        int iLastIndexOf = iIndexOf - 1;
        while (true) {
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
            if (iLastIndexOf < 0) {
                break;
            }
            Map.Entry entryB2 = this.f117247a.b(str, 0, iLastIndexOf);
            if (entryB2 != null) {
                objB = org.mortbay.util.a.b(objB, entryB2.getValue());
            }
        }
        Map.Entry entry = this.f117251e;
        if (entry != null) {
            objB = org.mortbay.util.a.b(objB, entry);
        }
        int iIndexOf2 = 0;
        while (true) {
            iIndexOf2 = str.indexOf(46, iIndexOf2 + 1);
            if (iIndexOf2 <= 0) {
                break;
            }
            Map.Entry entryB3 = this.f117248b.b(str, iIndexOf2 + 1, (iIndexOf - iIndexOf2) - 1);
            if (entryB3 != null) {
                objB = org.mortbay.util.a.b(objB, entryB3.getValue());
            }
        }
        Map.Entry entry2 = this.f117252f;
        if (entry2 != null) {
            if (objB == null) {
                return this.f117250d;
            }
            objB = org.mortbay.util.a.b(objB, entry2);
        }
        return org.mortbay.util.a.j(objB, false);
    }

    public Object c(String str) {
        Map.Entry entryA = a(str);
        if (entryA != null) {
            return entryA.getValue();
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f117249c = new c();
        this.f117247a = new c();
        this.f117248b = new c();
        this.f117252f = null;
        this.f117250d = null;
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        Object obj3;
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(obj.toString(), f117246i);
            obj3 = null;
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (!strNextToken.startsWith("/") && !strNextToken.startsWith("*.")) {
                    System.out.println("PathSpec " + strNextToken + ". must start with '/' or '*.'");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("/");
                    sb2.append(strNextToken);
                    strNextToken = sb2.toString();
                }
                Object objPut = super.put(strNextToken, obj2);
                C1291a c1291a = new C1291a(strNextToken, obj2);
                if (c1291a.getKey().equals(strNextToken)) {
                    if (strNextToken.equals("/*")) {
                        this.f117251e = c1291a;
                    } else if (strNextToken.endsWith("/*")) {
                        this.f117247a.h(strNextToken.substring(0, strNextToken.length() - 2), c1291a);
                        this.f117249c.h(strNextToken.substring(0, strNextToken.length() - 1), c1291a);
                        this.f117249c.h(strNextToken.substring(0, strNextToken.length() - 2), c1291a);
                    } else if (strNextToken.startsWith("*.")) {
                        this.f117248b.h(strNextToken.substring(2), c1291a);
                    } else if (!strNextToken.equals("/")) {
                        this.f117249c.h(strNextToken, c1291a);
                    } else if (this.f117254h) {
                        this.f117249c.h(strNextToken, c1291a);
                    } else {
                        this.f117252f = c1291a;
                        this.f117250d = b.c(c1291a);
                    }
                }
                obj3 = objPut;
            }
        } catch (Throwable th) {
            throw th;
        }
        return obj3;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        putAll((HashMap) objectInput.readObject());
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object remove(Object obj) {
        if (obj != null) {
            try {
                String str = (String) obj;
                if (str.equals("/*")) {
                    this.f117251e = null;
                } else if (str.endsWith("/*")) {
                    this.f117247a.i(str.substring(0, str.length() - 2));
                    this.f117249c.i(str.substring(0, str.length() - 1));
                    this.f117249c.i(str.substring(0, str.length() - 2));
                } else if (str.startsWith("*.")) {
                    this.f117248b.i(str.substring(2));
                } else if (str.equals("/")) {
                    this.f117252f = null;
                    this.f117250d = null;
                } else {
                    this.f117249c.i(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return super.remove(obj);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(new HashMap(this));
    }

    public a(boolean z10) {
        super(11);
        this.f117247a = new c();
        this.f117248b = new c();
        this.f117249c = new c();
        this.f117250d = null;
        this.f117251e = null;
        this.f117252f = null;
        this.f117254h = false;
        this.f117253g = entrySet();
        this.f117254h = z10;
    }

    public a(int i10) {
        super(i10);
        this.f117247a = new c();
        this.f117248b = new c();
        this.f117249c = new c();
        this.f117250d = null;
        this.f117251e = null;
        this.f117252f = null;
        this.f117254h = false;
        this.f117253g = entrySet();
    }

    public a(Map map) {
        this.f117247a = new c();
        this.f117248b = new c();
        this.f117249c = new c();
        this.f117250d = null;
        this.f117251e = null;
        this.f117252f = null;
        this.f117254h = false;
        putAll(map);
        this.f117253g = entrySet();
    }
}