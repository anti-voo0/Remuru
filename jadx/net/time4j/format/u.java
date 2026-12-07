package net.time4j.format;

import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TextAccessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f113851b = 160;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ boolean f113852c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f113853a;

    u(String[] strArr) {
        this.f113853a = Collections.unmodifiableList(Arrays.asList(strArr));
    }

    private boolean a(char c10, char c11) {
        if (c10 >= 'a' && c10 <= 'z') {
            if (c11 >= 'A' && c11 <= 'Z') {
                c11 = (char) (c11 + ' ');
            }
            return c10 == c11;
        }
        if (c10 < 'A' || c10 > 'Z') {
            return Character.toUpperCase(c10) == Character.toUpperCase(c11) || Character.toLowerCase(c10) == Character.toLowerCase(c11);
        }
        char c12 = (char) (c10 + ' ');
        if (c11 >= 'A' && c11 <= 'Z') {
            c11 = (char) (c11 + ' ');
        }
        return c12 == c11;
    }

    private <V extends Enum<V>> V f(CharSequence charSequence, ParsePosition parsePosition, Class<V> cls, boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        String str;
        V[] enumConstants = cls.getEnumConstants();
        int size = this.f113853a.size();
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        String str2 = "";
        String strName = "";
        int i12 = 0;
        V v10 = null;
        int i13 = 0;
        while (i12 < enumConstants.length) {
            boolean zIsEmpty = strName.isEmpty();
            if (zIsEmpty) {
                strName = i12 >= size ? enumConstants[i12].name() : this.f113853a.get(i12);
            }
            int length2 = strName.length();
            int i14 = index;
            int i15 = 0;
            boolean z13 = true;
            while (z13 && i15 < length2) {
                V[] vArr = enumConstants;
                int i16 = index + i15;
                if (i16 >= length) {
                    i11 = size;
                    str = str2;
                    z13 = false;
                } else {
                    char cCharAt = charSequence.charAt(i16);
                    i11 = size;
                    char cCharAt2 = strName.charAt(i15);
                    if (z12) {
                        str = str2;
                        if (cCharAt == 160) {
                            cCharAt = ' ';
                        }
                        if (cCharAt2 == 160) {
                            cCharAt2 = ' ';
                        }
                    } else {
                        str = str2;
                    }
                    boolean z14 = !z10 ? cCharAt != cCharAt2 : !(cCharAt == cCharAt2 || a(cCharAt, cCharAt2));
                    if (z14) {
                        i14++;
                    }
                    z13 = z14;
                }
                i15++;
                enumConstants = vArr;
                size = i11;
                str2 = str;
            }
            V[] vArr2 = enumConstants;
            int i17 = size;
            String str3 = str2;
            if (z12 && zIsEmpty && length2 == 5 && strName.charAt(4) == '.' && i14 == (i10 = index + 3) && i10 < length && charSequence.charAt(i10) == '.') {
                i12--;
                strName = ((Object) strName.subSequence(index, i10)) + ".";
            } else {
                if (z11 || length2 == 1) {
                    int i18 = i14 - index;
                    if (i13 < i18) {
                        v10 = vArr2[i12];
                        i13 = i18;
                    } else if (i13 == i18) {
                        strName = str3;
                        v10 = null;
                    }
                } else if (z13) {
                    parsePosition.setIndex(i14);
                    return vArr2[i12];
                }
                strName = str3;
            }
            i12++;
            enumConstants = vArr2;
            size = i17;
            str2 = str3;
        }
        if (v10 == null) {
            parsePosition.setErrorIndex(index);
            return v10;
        }
        parsePosition.setIndex(index + i13);
        return v10;
    }

    public List<String> b() {
        return this.f113853a;
    }

    public <V extends Enum<V>> V c(CharSequence charSequence, ParsePosition parsePosition, Class<V> cls) {
        return (V) f(charSequence, parsePosition, cls, true, false, true);
    }

    public <V extends Enum<V>> V d(CharSequence charSequence, ParsePosition parsePosition, Class<V> cls, net.time4j.engine.d dVar) {
        net.time4j.engine.c<Boolean> cVar = a.f113527i;
        Boolean bool = Boolean.TRUE;
        return (V) f(charSequence, parsePosition, cls, ((Boolean) dVar.b(cVar, bool)).booleanValue(), ((Boolean) dVar.b(a.f113528j, Boolean.FALSE)).booleanValue(), ((Boolean) dVar.b(a.f113529k, bool)).booleanValue());
    }

    public <V extends Enum<V>> V e(CharSequence charSequence, ParsePosition parsePosition, Class<V> cls, g gVar) {
        u uVar;
        CharSequence charSequence2;
        ParsePosition parsePosition2;
        Class<V> cls2;
        boolean z10;
        boolean z11;
        boolean z12;
        if (gVar == g.STRICT) {
            uVar = this;
            charSequence2 = charSequence;
            parsePosition2 = parsePosition;
            cls2 = cls;
            z11 = false;
        } else {
            uVar = this;
            charSequence2 = charSequence;
            parsePosition2 = parsePosition;
            cls2 = cls;
            if (gVar != g.LAX) {
                z10 = false;
                z11 = true;
                z12 = true;
                return (V) uVar.f(charSequence2, parsePosition2, cls2, z11, z10, z12);
            }
            z11 = true;
        }
        z10 = z11;
        z12 = z10;
        return (V) uVar.f(charSequence2, parsePosition2, cls2, z11, z10, z12);
    }

    public String g(Enum<?> r32) {
        int iOrdinal = r32.ordinal();
        return this.f113853a.size() <= iOrdinal ? r32.name() : this.f113853a.get(iOrdinal);
    }

    public String toString() {
        int size = this.f113853a.size();
        StringBuilder sb2 = new StringBuilder((size * 16) + 2);
        sb2.append('{');
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(',');
            }
            sb2.append(this.f113853a.get(i10));
        }
        sb2.append('}');
        return sb2.toString();
    }
}