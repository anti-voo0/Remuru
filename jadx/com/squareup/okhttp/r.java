package com.squareup.okhttp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f95220a;

    /* JADX INFO: compiled from: Headers.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f95221a = new ArrayList(20);

        private void g(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                char cCharAt2 = str2.charAt(i11);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i11), str2));
                }
            }
        }

        public b b(String str) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(str));
            }
            c(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1));
            return this;
        }

        public b c(String str, String str2) {
            g(str, str2);
            e(str, str2);
            return this;
        }

        b d(String str) {
            int iIndexOf = str.indexOf(":", 1);
            if (iIndexOf != -1) {
                e(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
                return this;
            }
            if (str.startsWith(":")) {
                e("", str.substring(1));
                return this;
            }
            e("", str);
            return this;
        }

        b e(String str, String str2) {
            this.f95221a.add(str);
            this.f95221a.add(str2.trim());
            return this;
        }

        public r f() {
            return new r(this);
        }

        public String h(String str) {
            for (int size = this.f95221a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f95221a.get(size))) {
                    return this.f95221a.get(size + 1);
                }
            }
            return null;
        }

        public b i(String str) {
            int i10 = 0;
            while (i10 < this.f95221a.size()) {
                if (str.equalsIgnoreCase(this.f95221a.get(i10))) {
                    this.f95221a.remove(i10);
                    this.f95221a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public b j(String str, String str2) {
            g(str, str2);
            i(str);
            e(str, str2);
            return this;
        }
    }

    private static String b(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static r g(Map<String, String> map) {
        if (map == null) {
            throw new IllegalArgumentException("Expected map with header names and values");
        }
        String[] strArr = new String[map.size() * 2];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            String strTrim = entry.getKey().trim();
            String strTrim2 = entry.getValue().trim();
            if (strTrim.length() == 0 || strTrim.indexOf(0) != -1 || strTrim2.indexOf(0) != -1) {
                throw new IllegalArgumentException(androidx.camera.core.impl.utils.m.a("Unexpected header: ", strTrim, ": ", strTrim2));
            }
            strArr[i10] = strTrim;
            strArr[i10 + 1] = strTrim2;
            i10 += 2;
        }
        return new r(strArr);
    }

    public static r h(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i10 = 0; i10 < strArr2.length; i10++) {
            String str = strArr2[i10];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i10] = str.trim();
        }
        for (int i11 = 0; i11 < strArr2.length; i11 += 2) {
            String str2 = strArr2[i11];
            String str3 = strArr2[i11 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException(androidx.camera.core.impl.utils.m.a("Unexpected header: ", str2, ": ", str3));
            }
        }
        return new r(strArr2);
    }

    public String a(String str) {
        return b(this.f95220a, str);
    }

    public Date c(String str) {
        String strB = b(this.f95220a, str);
        if (strB != null) {
            return com.squareup.okhttp.internal.http.g.c(strB);
        }
        return null;
    }

    public String d(int i10) {
        int i11 = i10 * 2;
        if (i11 < 0) {
            return null;
        }
        String[] strArr = this.f95220a;
        if (i11 >= strArr.length) {
            return null;
        }
        return strArr[i11];
    }

    public Set<String> e() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int i10 = i();
        for (int i11 = 0; i11 < i10; i11++) {
            treeSet.add(d(i11));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public b f() {
        b bVar = new b();
        Collections.addAll(bVar.f95221a, this.f95220a);
        return bVar;
    }

    public int i() {
        return this.f95220a.length / 2;
    }

    public Map<String, List<String>> j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = i();
        for (int i11 = 0; i11 < i10; i11++) {
            String strD = d(i11);
            List arrayList = (List) linkedHashMap.get(strD);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                linkedHashMap.put(strD, arrayList);
            }
            arrayList.add(k(i11));
        }
        return linkedHashMap;
    }

    public String k(int i10) {
        int i11 = (i10 * 2) + 1;
        if (i11 < 0) {
            return null;
        }
        String[] strArr = this.f95220a;
        if (i11 >= strArr.length) {
            return null;
        }
        return strArr[i11];
    }

    public List<String> l(String str) {
        int i10 = i();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            if (str.equalsIgnoreCase(d(i11))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(k(i11));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = i();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(d(i11));
            sb2.append(": ");
            sb2.append(k(i11));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private r(b bVar) {
        this.f95220a = (String[]) bVar.f95221a.toArray(new String[bVar.f95221a.size()]);
    }

    private r(String[] strArr) {
        this.f95220a = strArr;
    }
}