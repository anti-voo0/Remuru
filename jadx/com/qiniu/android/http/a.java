package com.qiniu.android.http;

import androidx.camera.core.impl.utils.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f93669a;

    /* JADX INFO: renamed from: com.qiniu.android.http.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Headers.java */
    public static final class C1006a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<String> f93670a = new ArrayList(20);

        private void g(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt <= ' ' || cCharAt >= 127) {
                    throw new IllegalArgumentException(gc.f.y("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException(android.support.v4.media.d.a("value for name ", str, " == null"));
            }
            int length2 = str2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                char cCharAt2 = str2.charAt(i11);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(gc.f.y("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i11), str, str2));
                }
            }
        }

        public C1006a a(String str) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(str));
            }
            b(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1));
            return this;
        }

        public C1006a b(String str, String str2) {
            g(str, str2);
            e(str, str2);
            return this;
        }

        public C1006a c(a aVar) {
            int iJ = aVar.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                e(aVar.e(i10), aVar.l(i10));
            }
            return this;
        }

        C1006a d(String str) {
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

        C1006a e(String str, String str2) {
            this.f93670a.add(str);
            this.f93670a.add(str2.trim());
            return this;
        }

        public a f() {
            return new a(this);
        }

        public String h(String str) {
            for (int size = this.f93670a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f93670a.get(size))) {
                    return this.f93670a.get(size + 1);
                }
            }
            return null;
        }

        public C1006a i(String str) {
            int i10 = 0;
            while (i10 < this.f93670a.size()) {
                if (str.equalsIgnoreCase(this.f93670a.get(i10))) {
                    this.f93670a.remove(i10);
                    this.f93670a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public C1006a j(String str, String str2) {
            g(str, str2);
            i(str);
            e(str, str2);
            return this;
        }
    }

    a(C1006a c1006a) {
        List<String> list = c1006a.f93670a;
        this.f93669a = (String[]) list.toArray(new String[list.size()]);
    }

    private static String c(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static a h(Map<String, String> map) {
        if (map == null) {
            throw new NullPointerException("headers == null");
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
                throw new IllegalArgumentException(m.a("Unexpected header: ", strTrim, ": ", strTrim2));
            }
            strArr[i10] = strTrim;
            strArr[i10 + 1] = strTrim2;
            i10 += 2;
        }
        return new a(strArr);
    }

    public static a i(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        }
        if (strArr.length % 2 != 0) {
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
                throw new IllegalArgumentException(m.a("Unexpected header: ", str2, ": ", str3));
            }
        }
        return new a(strArr2);
    }

    public long a() {
        String[] strArr = this.f93669a;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            length += (long) this.f93669a[i10].length();
        }
        return length;
    }

    public String b(String str) {
        return c(this.f93669a, str);
    }

    public Date d(String str) {
        return b.b(c(this.f93669a, str));
    }

    public String e(int i10) {
        return this.f93669a[i10 * 2];
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && Arrays.equals(((a) obj).f93669a, this.f93669a);
    }

    public Set<String> f() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int iJ = j();
        for (int i10 = 0; i10 < iJ; i10++) {
            treeSet.add(e(i10));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public C1006a g() {
        C1006a c1006a = new C1006a();
        Collections.addAll(c1006a.f93670a, this.f93669a);
        return c1006a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f93669a);
    }

    public int j() {
        return this.f93669a.length / 2;
    }

    public Map<String, List<String>> k() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int iJ = j();
        for (int i10 = 0; i10 < iJ; i10++) {
            String lowerCase = e(i10).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(l(i10));
        }
        return treeMap;
    }

    public String l(int i10) {
        return this.f93669a[(i10 * 2) + 1];
    }

    public List<String> m(String str) {
        int iJ = j();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < iJ; i10++) {
            if (str.equalsIgnoreCase(e(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(l(i10));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int iJ = j();
        for (int i10 = 0; i10 < iJ; i10++) {
            sb2.append(e(i10));
            sb2.append(": ");
            sb2.append(l(i10));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private a(String[] strArr) {
        this.f93669a = strArr;
    }
}