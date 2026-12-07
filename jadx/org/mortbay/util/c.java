package org.mortbay.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: StringMap.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends AbstractMap implements Externalizable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f117262h = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f117263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f117264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f117265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f117266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object f117267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected HashSet f117268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Set f117269g;

    /* JADX INFO: compiled from: StringMap.java */
    private static class a implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        char[] f117270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        char[] f117271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f117272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a[] f117273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f117274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f117275f;

        a() {
        }

        private void b(StringBuffer stringBuffer) {
            stringBuffer.append("{[");
            if (this.f117270a != null) {
                int i10 = 0;
                while (true) {
                    char[] cArr = this.f117270a;
                    if (i10 >= cArr.length) {
                        break;
                    }
                    stringBuffer.append(cArr[i10]);
                    i10++;
                }
            } else {
                stringBuffer.append(org.objectweb.asm.signature.b.f117578c);
            }
            stringBuffer.append(':');
            stringBuffer.append(this.f117274e);
            stringBuffer.append(org.objectweb.asm.signature.b.f117579d);
            stringBuffer.append(this.f117275f);
            stringBuffer.append(']');
            if (this.f117273d != null) {
                for (int i11 = 0; i11 < this.f117273d.length; i11++) {
                    stringBuffer.append('|');
                    a aVar = this.f117273d[i11];
                    if (aVar != null) {
                        aVar.b(stringBuffer);
                    } else {
                        stringBuffer.append("-");
                    }
                }
            }
            stringBuffer.append('}');
            if (this.f117272c != null) {
                stringBuffer.append(",\n");
                this.f117272c.b(stringBuffer);
            }
        }

        a a(c cVar, int i10) {
            a aVar = new a();
            char[] cArr = this.f117270a;
            int length = cArr.length - i10;
            this.f117270a = new char[i10];
            aVar.f117270a = new char[length];
            System.arraycopy(cArr, 0, this.f117270a, 0, i10);
            System.arraycopy(cArr, i10, aVar.f117270a, 0, length);
            char[] cArr2 = this.f117271b;
            if (cArr2 != null) {
                this.f117271b = new char[i10];
                aVar.f117271b = new char[length];
                System.arraycopy(cArr2, 0, this.f117271b, 0, i10);
                System.arraycopy(cArr2, i10, aVar.f117271b, 0, length);
            }
            aVar.f117274e = this.f117274e;
            aVar.f117275f = this.f117275f;
            this.f117274e = null;
            this.f117275f = null;
            if (cVar.f117268f.remove(this)) {
                cVar.f117268f.add(aVar);
            }
            aVar.f117273d = this.f117273d;
            int i11 = cVar.f117263a;
            a[] aVarArr = new a[i11];
            this.f117273d = aVarArr;
            aVarArr[aVar.f117270a[0] % i11] = aVar;
            char[] cArr3 = aVar.f117271b;
            if (cArr3 != null) {
                char c10 = cArr3[0];
                if (aVarArr[c10 % i11] != aVar) {
                    aVarArr[c10 % i11] = aVar;
                }
            }
            return aVar;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f117274e;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f117275f;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f117275f;
            this.f117275f = obj;
            return obj2;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            synchronized (stringBuffer) {
                b(stringBuffer);
            }
            return stringBuffer.toString();
        }

        a(boolean z10, String str, int i10) {
            int length = str.length() - i10;
            this.f117270a = new char[length];
            this.f117271b = new char[length];
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i10 + i11);
                this.f117270a[i11] = cCharAt;
                if (z10) {
                    if (Character.isUpperCase(cCharAt)) {
                        cCharAt = Character.toLowerCase(cCharAt);
                    } else if (Character.isLowerCase(cCharAt)) {
                        cCharAt = Character.toUpperCase(cCharAt);
                    }
                    this.f117271b[i11] = cCharAt;
                }
            }
        }
    }

    /* JADX INFO: compiled from: StringMap.java */
    private class b implements Map.Entry {
        @Override // java.util.Map.Entry
        public Object getKey() {
            return null;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return c.this.f117267e;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            c cVar = c.this;
            Object obj2 = cVar.f117267e;
            cVar.f117267e = obj;
            return obj2;
        }

        public String toString() {
            return androidx.camera.core.impl.d.a(new StringBuilder("[:null="), c.this.f117267e, "]");
        }

        private b() {
        }
    }

    public c() {
        this.f117263a = 9;
        this.f117264b = new a();
        this.f117265c = false;
        this.f117266d = null;
        this.f117267e = null;
        HashSet hashSet = new HashSet(3);
        this.f117268f = hashSet;
        this.f117269g = Collections.unmodifiableSet(hashSet);
    }

    public Object a(String str) {
        if (str == null) {
            return this.f117267e;
        }
        Map.Entry entryB = b(str, 0, str.length());
        if (entryB == null) {
            return null;
        }
        return entryB.getValue();
    }

    public Map.Entry b(String str, int i10, int i11) {
        if (str == null) {
            return this.f117266d;
        }
        a aVar = this.f117264b;
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            char cCharAt = str.charAt(i10 + i13);
            if (i12 == -1) {
                a[] aVarArr = aVar.f117273d;
                aVar = aVarArr == null ? null : aVarArr[cCharAt % this.f117263a];
                i12 = 0;
            }
            while (aVar != null) {
                char[] cArr = aVar.f117270a;
                if (cArr[i12] == cCharAt || (this.f117265c && aVar.f117271b[i12] == cCharAt)) {
                    i12++;
                    if (i12 == cArr.length) {
                        i12 = -1;
                    }
                } else {
                    if (i12 > 0) {
                        return null;
                    }
                    aVar = aVar.f117272c;
                }
            }
            return null;
        }
        if (i12 > 0) {
            return null;
        }
        if (aVar == null || aVar.f117274e != null) {
            return aVar;
        }
        return null;
    }

    public Map.Entry c(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            return this.f117266d;
        }
        a aVar = this.f117264b;
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            char c10 = (char) bArr[i10 + i13];
            if (i12 == -1) {
                a[] aVarArr = aVar.f117273d;
                aVar = aVarArr == null ? null : aVarArr[c10 % this.f117263a];
                i12 = 0;
            }
            while (aVar != null) {
                char[] cArr = aVar.f117270a;
                if (cArr[i12] == c10 || (this.f117265c && aVar.f117271b[i12] == c10)) {
                    i12++;
                    if (i12 == cArr.length) {
                        i12 = -1;
                    }
                } else {
                    if (i12 > 0) {
                        return null;
                    }
                    aVar = aVar.f117272c;
                }
            }
            return null;
        }
        if (i12 > 0) {
            return null;
        }
        if (aVar == null || aVar.f117274e != null) {
            return aVar;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f117264b = new a();
        this.f117266d = null;
        this.f117267e = null;
        this.f117268f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return obj == null ? this.f117266d != null : b(obj.toString(), 0, obj.toString().length()) != null;
    }

    public Map.Entry d(char[] cArr, int i10, int i11) {
        if (cArr == null) {
            return this.f117266d;
        }
        a aVar = this.f117264b;
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            char c10 = cArr[i10 + i13];
            if (i12 == -1) {
                a[] aVarArr = aVar.f117273d;
                aVar = aVarArr == null ? null : aVarArr[c10 % this.f117263a];
                i12 = 0;
            }
            while (aVar != null) {
                char[] cArr2 = aVar.f117270a;
                if (cArr2[i12] == c10 || (this.f117265c && aVar.f117271b[i12] == c10)) {
                    i12++;
                    if (i12 == cArr2.length) {
                        i12 = -1;
                    }
                } else {
                    if (i12 > 0) {
                        return null;
                    }
                    aVar = aVar.f117272c;
                }
            }
            return null;
        }
        if (i12 > 0) {
            return null;
        }
        if (aVar == null || aVar.f117274e != null) {
            return aVar;
        }
        return null;
    }

    public int e() {
        return this.f117263a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return this.f117269g;
    }

    public boolean g() {
        return this.f117265c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return obj == null ? this.f117267e : obj instanceof String ? a((String) obj) : a(obj.toString());
    }

    public Object h(String str, Object obj) {
        if (str == null) {
            Object obj2 = this.f117267e;
            this.f117267e = obj;
            if (this.f117266d == null) {
                b bVar = new b();
                this.f117266d = bVar;
                this.f117268f.add(bVar);
            }
            return obj2;
        }
        a aVar = this.f117264b;
        a aVar2 = null;
        a aVar3 = null;
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (i11 >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i11);
            if (i10 == -1) {
                a[] aVarArr = aVar.f117273d;
                aVar2 = null;
                aVar3 = aVar;
                aVar = aVarArr == null ? null : aVarArr[cCharAt % this.f117263a];
                i10 = 0;
            }
            while (aVar != null) {
                char[] cArr = aVar.f117270a;
                if (cArr[i10] == cCharAt || (this.f117265c && aVar.f117271b[i10] == cCharAt)) {
                    i10++;
                    if (i10 == cArr.length) {
                        aVar2 = null;
                        i10 = -1;
                        i11++;
                    } else {
                        aVar2 = null;
                        i11++;
                    }
                } else if (i10 == 0) {
                    aVar2 = aVar;
                    aVar = aVar.f117272c;
                } else {
                    aVar.a(this, i10);
                    i11--;
                    i10 = -1;
                    i11++;
                }
            }
            aVar = new a(this.f117265c, str, i11);
            if (aVar2 != null) {
                aVar2.f117272c = aVar;
            } else if (aVar3 != null) {
                if (aVar3.f117273d == null) {
                    aVar3.f117273d = new a[this.f117263a];
                }
                a[] aVarArr2 = aVar3.f117273d;
                int i12 = this.f117263a;
                aVarArr2[cCharAt % i12] = aVar;
                int i13 = aVar.f117271b[0] % i12;
                if (aVar.f117270a[0] % i12 != i13) {
                    a aVar4 = aVarArr2[i13];
                    if (aVar4 == null) {
                        aVarArr2[i13] = aVar;
                    } else {
                        while (true) {
                            a aVar5 = aVar4.f117272c;
                            if (aVar5 == null) {
                                break;
                            }
                            aVar4 = aVar5;
                        }
                        aVar4.f117272c = aVar;
                    }
                }
            } else {
                this.f117264b = aVar;
            }
        }
        if (aVar == null) {
            return null;
        }
        if (i10 > 0) {
            aVar.a(this, i10);
        }
        Object obj3 = aVar.f117275f;
        aVar.f117274e = str;
        aVar.f117275f = obj;
        this.f117268f.add(aVar);
        return obj3;
    }

    public Object i(String str) {
        if (str == null) {
            Object obj = this.f117267e;
            b bVar = this.f117266d;
            if (bVar != null) {
                this.f117268f.remove(bVar);
                this.f117266d = null;
                this.f117267e = null;
            }
            return obj;
        }
        a aVar = this.f117264b;
        int i10 = -1;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (i10 == -1) {
                a[] aVarArr = aVar.f117273d;
                aVar = aVarArr == null ? null : aVarArr[cCharAt % this.f117263a];
                i10 = 0;
            }
            while (aVar != null) {
                char[] cArr = aVar.f117270a;
                if (cArr[i10] == cCharAt || (this.f117265c && aVar.f117271b[i10] == cCharAt)) {
                    i10++;
                    if (i10 == cArr.length) {
                        i10 = -1;
                    }
                } else {
                    if (i10 > 0) {
                        return null;
                    }
                    aVar = aVar.f117272c;
                }
            }
            return null;
        }
        if (i10 > 0 || aVar == null || aVar.f117274e == null) {
            return null;
        }
        Object obj2 = aVar.f117275f;
        this.f117268f.remove(aVar);
        aVar.f117275f = null;
        aVar.f117274e = null;
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f117268f.isEmpty();
    }

    public void j(boolean z10) {
        if (this.f117264b.f117273d != null) {
            throw new IllegalStateException("Must be set before first put");
        }
        this.f117265c = z10;
    }

    public void k(int i10) {
        this.f117263a = i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return obj == null ? h(null, obj2) : h(obj.toString(), obj2);
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        putAll((HashMap) objectInput.readObject());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return obj == null ? i(null) : i(obj.toString());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f117268f.size();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(new HashMap(this));
    }

    public c(boolean z10) {
        this.f117263a = 9;
        this.f117264b = new a();
        this.f117265c = false;
        this.f117266d = null;
        this.f117267e = null;
        HashSet hashSet = new HashSet(3);
        this.f117268f = hashSet;
        this.f117269g = Collections.unmodifiableSet(hashSet);
        this.f117265c = z10;
    }

    public c(boolean z10, int i10) {
        this.f117263a = 9;
        this.f117264b = new a();
        this.f117265c = false;
        this.f117266d = null;
        this.f117267e = null;
        HashSet hashSet = new HashSet(3);
        this.f117268f = hashSet;
        this.f117269g = Collections.unmodifiableSet(hashSet);
        this.f117265c = z10;
        this.f117263a = i10;
    }
}