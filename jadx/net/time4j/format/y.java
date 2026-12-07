package net.time4j.format;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.n0;

/* JADX INFO: compiled from: TimeSpanFormatter.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class y<U, S extends n0<U>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f113854d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<U> f113855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b<U>> f113856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f113857c;

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static abstract class b<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113858a;

        b(int i10) {
            this.f113858a = i10;
        }

        abstract int a();

        int b() {
            return this.f113858a;
        }

        boolean c(n0<? super U> n0Var) {
            return true;
        }

        abstract int d(Map<Object, Long> map, CharSequence charSequence, int i10);

        abstract void e(n0<? super U> n0Var, Appendable appendable) throws IOException;

        abstract b<U> f(int i10);
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class c<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f113859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final U f113860c;

        @Override // net.time4j.format.y.b
        int a() {
            return this.f113859b;
        }

        @Override // net.time4j.format.y.b
        boolean c(n0<? super U> n0Var) {
            return n0Var.j(this.f113860c) == 0;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            char cCharAt;
            StringBuilder sb2 = new StringBuilder();
            int iMin = Math.min(charSequence.length() - b(), this.f113859b + i10);
            int i11 = i10;
            int i12 = i11;
            while (i11 < iMin && (cCharAt = charSequence.charAt(i11)) >= '0' && cCharAt <= '9') {
                sb2.append(cCharAt);
                i12++;
                i11++;
            }
            if (i12 == i10) {
                return ~i10;
            }
            int i13 = i12 - i10;
            for (int i14 = 0; i14 < 9 - i13; i14++) {
                sb2.append('0');
            }
            Long lValueOf = Long.valueOf(Long.parseLong(sb2.toString()));
            Long lPut = map.put(this.f113860c, lValueOf);
            return (lPut == null || lPut.equals(lValueOf)) ? i12 : ~i10;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            String strValueOf = String.valueOf(n0Var.j(this.f113860c));
            int length = strValueOf.length();
            if (length > 9) {
                throw new IllegalArgumentException("Too many nanoseconds, consider normalization: " + n0Var);
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 9 - length; i10++) {
                sb2.append('0');
            }
            sb2.append(strValueOf);
            appendable.append(sb2.toString().substring(0, this.f113859b));
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new c(i10, this.f113859b, this.f113860c);
        }

        private c(int i10, int i11, U u10) {
            super(i10);
            if (i11 < 1 || i11 > 9) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Fraction width out of bounds: ", i11));
            }
            this.f113859b = i11;
            this.f113860c = u10;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class d<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f113861b;

        @Override // net.time4j.format.y.b
        int a() {
            return this.f113861b.length();
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            int length = this.f113861b.length() + i10;
            if (length > charSequence.length() - b()) {
                return ~i10;
            }
            for (int i11 = i10; i11 < length; i11++) {
                if (charSequence.charAt(i11) != this.f113861b.charAt(i11 - i10)) {
                    return ~i10;
                }
            }
            return length;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            appendable.append(this.f113861b);
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new d(i10, this.f113861b);
        }

        private d(String str) {
            this(str, false);
        }

        d(String str, a aVar) {
            this(str, false);
        }

        private d(String str, boolean z10) {
            super(0);
            if (!z10 && str.isEmpty()) {
                throw new IllegalArgumentException("Literal is empty.");
            }
            this.f113861b = str;
        }

        private d(int i10, String str) {
            super(i10);
            this.f113861b = str;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class e<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f113862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f113863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final U f113864d;

        @Override // net.time4j.format.y.b
        int a() {
            return this.f113862b;
        }

        @Override // net.time4j.format.y.b
        boolean c(n0<? super U> n0Var) {
            return g(n0Var) == 0;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            int length = charSequence.length() - b();
            long j10 = 0;
            int i11 = i10;
            int i12 = i11;
            while (i11 < length) {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt < '0' || cCharAt > '9' || i11 - i10 >= this.f113863c) {
                    break;
                }
                j10 = (j10 * 10) + ((long) (cCharAt - '0'));
                i12++;
                i11++;
            }
            if (i12 == i10) {
                return ~i10;
            }
            Long lValueOf = Long.valueOf(j10);
            Long lPut = map.put(this.f113864d, lValueOf);
            return (lPut == null || lPut.equals(lValueOf)) ? i12 : ~i10;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            String strValueOf = String.valueOf(g(n0Var));
            if (strValueOf.length() <= this.f113863c) {
                for (int length = this.f113862b - strValueOf.length(); length > 0; length--) {
                    appendable.append('0');
                }
                appendable.append(strValueOf);
                return;
            }
            throw new IllegalArgumentException("Too many digits for: " + this.f113864d + " [" + n0Var + "]");
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new e(i10, this.f113862b, this.f113863c, this.f113864d);
        }

        long g(n0<? super U> n0Var) {
            return n0Var.j(this.f113864d);
        }

        U h() {
            return this.f113864d;
        }

        private e(int i10, int i11, int i12, U u10) {
            super(i10);
            if (i11 < 1 || i11 > 18) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Min width out of bounds: ", i11));
            }
            if (i12 < i11) {
                throw new IllegalArgumentException("Max width smaller than min width.");
            }
            if (i12 > 18) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Max width out of bounds: ", i12));
            }
            if (u10 == null) {
                throw new NullPointerException("Missing unit.");
            }
            this.f113862b = i11;
            this.f113863c = i12;
            this.f113864d = u10;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class f<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b<U>> f113865b;

        @Override // net.time4j.format.y.b
        int a() {
            return 0;
        }

        @Override // net.time4j.format.y.b
        boolean c(n0<? super U> n0Var) {
            Iterator<b<U>> it = this.f113865b.iterator();
            while (it.hasNext()) {
                if (!it.next().c(n0Var)) {
                    return false;
                }
            }
            return true;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            HashMap map2 = new HashMap();
            int size = this.f113865b.size();
            int i11 = 0;
            int i12 = i10;
            while (i11 < size) {
                b<U> bVar = this.f113865b.get(i11);
                if (bVar == g.f113866b) {
                    break;
                }
                int iD = bVar.d(map2, charSequence, i12);
                if (iD < 0) {
                    while (true) {
                        i11++;
                        if (i11 >= size) {
                            i11 = -1;
                            break;
                        }
                        if (this.f113865b.get(i11) == g.f113866b) {
                            break;
                        }
                    }
                    if (i11 == -1) {
                        return i10;
                    }
                    map2.clear();
                } else {
                    i12 = iD;
                }
                i11++;
            }
            map.putAll(map2);
            return i12;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            b<U> next;
            if (c(n0Var)) {
                return;
            }
            Iterator<b<U>> it = this.f113865b.iterator();
            while (it.hasNext() && (next = it.next()) != g.f113866b) {
                next.e(n0Var, appendable);
            }
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            ArrayList arrayList = new ArrayList(this.f113865b);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                b bVar = (b) arrayList.get(size);
                arrayList.set(size, bVar.f(i10));
                i10 += bVar.a();
            }
            return new f(arrayList);
        }

        private f(List<b<U>> list) {
            super(0);
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Optional section is empty.");
            }
            b<U> bVar = list.get(0);
            g gVar = g.f113866b;
            if (bVar == gVar || androidx.appcompat.view.menu.d.a(list, 1) == gVar) {
                throw new IllegalArgumentException("Optional section must not start or end with an or-operator.");
            }
            this.f113865b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class g<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final g f113866b = new g(0);

        private g() {
            super(0);
        }

        static <U> b<U> g() {
            return f113866b;
        }

        @Override // net.time4j.format.y.b
        int a() {
            return 0;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            return i10;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return this;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class h<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e<U> f113867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b<U> f113868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p f113869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map<n, String> f113870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f113871f;

        @Override // net.time4j.format.y.b
        int a() {
            return this.f113871f;
        }

        @Override // net.time4j.format.y.b
        boolean c(n0<? super U> n0Var) {
            return this.f113867b.c(n0Var);
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            int iD = this.f113867b.d(map, charSequence, i10);
            if (iD < 0) {
                return iD;
            }
            int iD2 = this.f113868c.d(map, charSequence, iD);
            if (iD2 < 0) {
                return iD2;
            }
            String str = this.f113870e.get(this.f113869d.e(map.get(this.f113867b.h()).longValue()));
            int length = str.length();
            int i11 = iD2 + length;
            if (i11 > charSequence.length() - b()) {
                return ~i10;
            }
            for (int i12 = 0; i12 < length; i12++) {
                if (str.charAt(i12) != charSequence.charAt(iD2 + i12)) {
                    return ~i10;
                }
            }
            return i11;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            this.f113867b.e(n0Var, appendable);
            this.f113868c.e(n0Var, appendable);
            appendable.append(this.f113870e.get(this.f113869d.e(this.f113867b.g(n0Var))));
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new h(i10, this.f113867b, this.f113868c, this.f113869d, this.f113870e, this.f113871f);
        }

        private h(U u10, String str, p pVar, Map<n, String> map) {
            super(0);
            this.f113867b = new e<>(0, 1, 18, u10);
            this.f113868c = new d(str, true);
            this.f113869d = pVar;
            this.f113870e = map;
            int length = Integer.MAX_VALUE;
            for (String str2 : map.values()) {
                if (str2.length() < length) {
                    length = str2.length();
                }
            }
            this.f113871f = length;
        }

        private h(int i10, e<U> eVar, b<U> bVar, p pVar, Map<n, String> map, int i11) {
            super(i10);
            this.f113867b = eVar;
            this.f113868c = bVar;
            this.f113869d = pVar;
            this.f113870e = map;
            this.f113871f = i11;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class i<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f113872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char f113873c;

        private i(char c10, char c11) {
            this(0, c10, c11);
        }

        @Override // net.time4j.format.y.b
        int a() {
            return 1;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            if (i10 >= charSequence.length() - b()) {
                return ~i10;
            }
            char cCharAt = charSequence.charAt(i10);
            return (cCharAt == this.f113872b || cCharAt == this.f113873c) ? i10 + 1 : ~i10;
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            appendable.append(this.f113872b);
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new i(i10, this.f113872b, this.f113873c);
        }

        i(char c10, char c11, a aVar) {
            this(0, c10, c11);
        }

        private i(int i10, char c10, char c11) {
            super(i10);
            this.f113872b = c10;
            this.f113873c = c11;
        }
    }

    /* JADX INFO: compiled from: TimeSpanFormatter.java */
    private static class j<U> extends b<U> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f113874b;

        @Override // net.time4j.format.y.b
        int a() {
            return this.f113874b ? 1 : 0;
        }

        @Override // net.time4j.format.y.b
        int d(Map<Object, Long> map, CharSequence charSequence, int i10) {
            int i11;
            Long l10 = 1L;
            if (i10 >= charSequence.length() - b()) {
                if (this.f113874b) {
                    return ~i10;
                }
                Long lPut = map.put(y.f113854d, l10);
                return (lPut == null || lPut.longValue() == 1) ? i10 : ~i10;
            }
            char cCharAt = charSequence.charAt(i10);
            if (this.f113874b) {
                if (cCharAt != '+') {
                    if (cCharAt != '-') {
                        return ~i10;
                    }
                    l10 = -1L;
                }
            } else {
                if (cCharAt == '+') {
                    return ~i10;
                }
                if (cCharAt != '-') {
                    i11 = i10;
                    Long lPut2 = map.put(y.f113854d, l10);
                    return (lPut2 != null || lPut2.longValue() == l10.longValue()) ? i11 : ~i10;
                }
                l10 = -1L;
            }
            i11 = i10 + 1;
            Long lPut22 = map.put(y.f113854d, l10);
            if (lPut22 != null) {
            }
        }

        @Override // net.time4j.format.y.b
        void e(n0<? super U> n0Var, Appendable appendable) throws IOException {
            boolean z10 = this.f113874b;
            char c10 = org.objectweb.asm.signature.b.f117578c;
            if (z10) {
                if (!n0Var.d()) {
                    c10 = '+';
                }
                appendable.append(c10);
            } else if (n0Var.d()) {
                appendable.append(org.objectweb.asm.signature.b.f117578c);
            }
        }

        @Override // net.time4j.format.y.b
        b<U> f(int i10) {
            return new j(i10, this.f113874b);
        }

        private j(boolean z10) {
            super(0);
            this.f113874b = z10;
        }

        private j(int i10, boolean z10) {
            super(i10);
            this.f113874b = z10;
        }
    }

    protected y(Class<U> cls, String str) {
        int i10;
        if (cls == null) {
            throw new NullPointerException("Missing unit type.");
        }
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ArrayList());
        boolean z10 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            boolean z11 = true;
            if (i11 >= length) {
                if (arrayList.size() > 1) {
                    throw new IllegalArgumentException("Open square bracket without closing one.");
                }
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Empty or invalid pattern.");
                }
                List list = (List) arrayList.get(0);
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("Missing format pattern.");
                }
                Object obj = list.get(0);
                g gVar = g.f113866b;
                if (obj == gVar || androidx.appcompat.view.menu.d.a(list, 1) == gVar) {
                    throw new IllegalArgumentException("Pattern must not start or end with an or-operator.");
                }
                int size = list.size();
                int iA = ((b) list.get(size - 1)).a();
                for (int i13 = size - 2; i13 >= 0; i13--) {
                    b bVar = (b) list.get(i13);
                    if (bVar == g.f113866b) {
                        iA = 0;
                    } else {
                        list.set(i13, bVar.f(iA));
                        iA += bVar.a();
                    }
                }
                this.f113855a = cls;
                this.f113856b = Collections.unmodifiableList(list);
                this.f113857c = str;
                return;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '#') {
                i12++;
            } else if (l(cCharAt)) {
                int i14 = i11 + 1;
                while (i14 < length && str.charAt(i14) == cCharAt) {
                    i14++;
                }
                e(cCharAt, i14 - i11, i12, arrayList);
                i11 = i14 - 1;
                i12 = 0;
            } else {
                if (i12 > 0) {
                    throw new IllegalArgumentException("Char # must be followed by unit symbol.");
                }
                if (cCharAt == '\'') {
                    int i15 = i11 + 1;
                    i10 = i15;
                    while (i10 < length) {
                        if (str.charAt(i10) == '\'') {
                            int i16 = i10 + 1;
                            if (i16 >= length || str.charAt(i16) != '\'') {
                                break;
                            } else {
                                i10 = i16;
                            }
                        }
                        i10++;
                    }
                    if (i10 >= length) {
                        throw new IllegalArgumentException("String literal in pattern not closed: ".concat(str));
                    }
                    if (i15 == i10) {
                        b('\'', arrayList);
                    } else {
                        c(str.substring(i15, i10).replace("''", "'"), arrayList);
                    }
                } else if (cCharAt == '[') {
                    q(arrayList);
                } else if (cCharAt == ']') {
                    g(arrayList);
                } else {
                    if (cCharAt == '.') {
                        m(arrayList).add(new i(org.apache.commons.io.j.f116242a, ',', (a) null));
                    } else if (cCharAt == ',') {
                        m(arrayList).add(new i(',', org.apache.commons.io.j.f116242a, (a) null));
                    } else if (cCharAt == '-') {
                        m(arrayList).add(new j(z10));
                    } else if (cCharAt == '+') {
                        m(arrayList).add(new j(z11));
                    } else if (cCharAt == '{') {
                        int i17 = i11 + 1;
                        i10 = i17;
                        while (i10 < length && str.charAt(i10) != '}') {
                            i10++;
                        }
                        d(str.substring(i17, i10), arrayList);
                    } else if (cCharAt == '|') {
                        m(arrayList).add(g.f113866b);
                    } else {
                        b(cCharAt, arrayList);
                    }
                }
                i11 = i10;
            }
            i11++;
        }
    }

    private void b(char c10, List<List<b<U>>> list) {
        c(String.valueOf(c10), list);
    }

    private void c(String str, List<List<b<U>>> list) {
        m(list).add(new d(str, (a) null));
    }

    private void d(String str, List<List<b<U>>> list) {
        Locale locale;
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length > 9 || strArrSplit.length < 4) {
            throw new IllegalArgumentException("Plural information has wrong format: ".concat(str));
        }
        if (strArrSplit[0].length() != 1) {
            throw new IllegalArgumentException("Plural information has wrong symbol: ".concat(str));
        }
        U uK = k(strArrSplit[0].charAt(0));
        String[] strArrSplit2 = strArrSplit[2].split("-|_");
        String str2 = strArrSplit2[0];
        if (strArrSplit2.length > 1) {
            String str3 = strArrSplit2[1];
            if (strArrSplit2.length > 2) {
                String str4 = strArrSplit2[2];
                if (strArrSplit2.length > 3) {
                    throw new IllegalArgumentException("Plural information has wrong locale: ".concat(str));
                }
                locale = new Locale(str2, str3, str4);
            } else {
                locale = new Locale(str2, str3);
            }
        } else {
            locale = new Locale(str2);
        }
        EnumMap enumMap = new EnumMap(n.class);
        p pVarH = p.h(locale, k.CARDINALS);
        for (int i10 = 3; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit3 = strArrSplit[i10].split("=");
            if (strArrSplit3.length != 2) {
                throw new IllegalArgumentException("Plural information has wrong format: ".concat(str));
            }
            enumMap.put(n.valueOf(strArrSplit3[0]), strArrSplit3[1]);
        }
        if (enumMap.isEmpty()) {
            throw new IllegalArgumentException("Missing plural forms: ".concat(str));
        }
        if (!enumMap.containsKey(n.OTHER)) {
            throw new IllegalArgumentException("Missing plural category OTHER: ".concat(str));
        }
        m(list).add(new h(uK, strArrSplit[1], pVarH, enumMap));
    }

    private void e(char c10, int i10, int i11, List<List<b<U>>> list) {
        U uK = k(c10);
        List list2 = (List) androidx.appcompat.view.menu.d.a(list, 1);
        if (c10 != 'f') {
            list2.add(new e(0, i10, i10 + i11, uK));
        } else {
            if (i11 > 0) {
                throw new IllegalArgumentException("Combination of # and f-symbol not allowed.");
            }
            list2.add(new c(0, i10, k(c10)));
        }
    }

    private static <U> void g(List<List<b<U>>> list) {
        int size = list.size();
        int i10 = size - 1;
        if (i10 < 1) {
            throw new IllegalArgumentException("Closing square bracket without open one.");
        }
        list.get(size - 2).add(new f(list.remove(i10)));
    }

    private static boolean l(char c10) {
        if (c10 < 'A' || c10 > 'Z') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    private static <U> List<b<U>> m(List<List<b<U>>> list) {
        return (List) androidx.appcompat.view.menu.d.a(list, 1);
    }

    private static <U> void q(List<List<b<U>>> list) {
        list.add(new ArrayList());
    }

    protected abstract S f(Map<U, Long> map, boolean z10);

    public String h(n0<? super U> n0Var) {
        StringBuilder sb2 = new StringBuilder();
        try {
            p(n0Var, sb2);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public String i() {
        return this.f113857c;
    }

    public Class<U> j() {
        return this.f113855a;
    }

    protected abstract U k(char c10);

    public S n(CharSequence charSequence) throws ParseException {
        return (S) o(charSequence, 0);
    }

    public S o(CharSequence charSequence, int i10) throws ParseException {
        b<U> bVar;
        HashMap map = new HashMap();
        int size = this.f113856b.size();
        boolean z10 = false;
        int i11 = 0;
        while (i11 < size && (bVar = this.f113856b.get(i11)) != g.f113866b) {
            int iD = bVar.d(map, charSequence, i10);
            if (iD < 0) {
                while (true) {
                    i11++;
                    if (i11 >= size) {
                        i11 = -1;
                        break;
                    }
                    if (this.f113856b.get(i11) == g.f113866b) {
                        break;
                    }
                }
                if (i11 == -1) {
                    throw new ParseException("Cannot parse: " + ((Object) charSequence), ~iD);
                }
                map.clear();
            } else {
                i10 = iD;
            }
            i11++;
        }
        int length = charSequence.length();
        if (i10 < length) {
            throw new ParseException("Unparsed trailing characters found: \"" + ((Object) charSequence.subSequence(i10, length)) + "\" in \"" + ((Object) charSequence), i10);
        }
        Long l10 = (Long) map.remove(f113854d);
        if (l10 != null && l10.longValue() < 0) {
            z10 = true;
        }
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            if (!this.f113855a.isInstance(obj)) {
                throw new ParseException("Duration type mismatched: " + map, i10);
            }
            map2.put(this.f113855a.cast(obj), map.get(obj));
        }
        return (S) f(map2, z10);
    }

    public void p(n0<? super U> n0Var, Appendable appendable) throws IOException {
        b<U> next;
        Iterator<b<U>> it = this.f113856b.iterator();
        while (it.hasNext() && (next = it.next()) != g.f113866b) {
            next.e(n0Var, appendable);
        }
    }
}