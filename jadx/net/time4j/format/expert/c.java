package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.o1;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import net.time4j.c1;
import net.time4j.engine.ChronoException;
import net.time4j.engine.p0;
import net.time4j.engine.q0;
import net.time4j.format.a;
import net.time4j.m0;
import net.time4j.n0;

/* JADX INFO: compiled from: ChronoFormatter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> implements net.time4j.format.expert.e<T>, net.time4j.format.expert.d<T>, net.time4j.format.t<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c<net.time4j.d0> f113586r = g0();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final /* synthetic */ boolean f113587s = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.x<T> f113588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<?> f113589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.time4j.format.expert.b f113590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<j> f113591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<net.time4j.engine.q<?>, Object> f113592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f113593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f113594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f113595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f113596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f113597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final net.time4j.format.g f113598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f113599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f113600m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f113601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final net.time4j.engine.x<?> f113602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f113603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f113604q;

    /* JADX INFO: compiled from: ChronoFormatter.java */
    static class a implements net.time4j.format.expert.e<net.time4j.tz.k> {
        a() {
        }

        public <R> R a(net.time4j.tz.k kVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.engine.t<net.time4j.engine.p, R> tVar) throws IOException {
            return null;
        }

        @Override // net.time4j.format.expert.e
        public /* bridge */ /* synthetic */ Object k(net.time4j.tz.k kVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.engine.t tVar) throws IOException {
            return null;
        }
    }

    /* JADX INFO: compiled from: ChronoFormatter.java */
    static class b implements net.time4j.format.expert.d<net.time4j.tz.k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f113605a;

        b(Map map) {
            this.f113605a = map;
        }

        @Override // net.time4j.format.expert.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.tz.k g(CharSequence charSequence, w wVar, net.time4j.engine.d dVar) {
            int iF = wVar.f();
            int i10 = iF + 3;
            if (i10 > charSequence.length()) {
                return null;
            }
            net.time4j.tz.k kVar = (net.time4j.tz.k) this.f113605a.get(charSequence.subSequence(iF, i10).toString());
            if (kVar != null) {
                wVar.m(i10);
                return kVar;
            }
            wVar.l(iF, "No time zone information found.");
            return null;
        }
    }

    /* JADX INFO: renamed from: net.time4j.format.expert.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChronoFormatter.java */
    static /* synthetic */ class C1237c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113606a;

        static {
            int[] iArr = new int[a0.values().length];
            f113606a = iArr;
            try {
                iArr[a0.CLDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113606a[a0.CLDR_24.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113606a[a0.CLDR_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113606a[a0.SIMPLE_DATE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: ChronoFormatter.java */
    public static final class d<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final net.time4j.engine.c<net.time4j.n> f113607n = net.time4j.format.a.e("CUSTOM_DAY_PERIOD", net.time4j.n.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.x<T> f113608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.engine.x<?> f113609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f113610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<j> f113611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private LinkedList<net.time4j.format.expert.b> f113612e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f113613f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f113614g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f113615h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f113616i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private net.time4j.n f113617j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Map<net.time4j.engine.q<?>, Object> f113618k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private net.time4j.engine.x<?> f113619l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f113620m;

        /* JADX INFO: compiled from: ChronoFormatter.java */
        class a implements net.time4j.engine.o<net.time4j.engine.p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ net.time4j.engine.o f113621a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ net.time4j.engine.o f113622b;

            a(net.time4j.engine.o oVar, net.time4j.engine.o oVar2) {
                this.f113621a = oVar;
                this.f113622b = oVar2;
            }

            @Override // net.time4j.engine.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(net.time4j.engine.p pVar) {
                return this.f113621a.test(pVar) && this.f113622b.test(pVar);
            }
        }

        /* synthetic */ d(net.time4j.engine.x xVar, Locale locale, net.time4j.engine.x xVar2, a aVar) {
            this(xVar, locale, (net.time4j.engine.x<?>) xVar2);
        }

        private <V> d<T> A(net.time4j.engine.q<V> qVar, boolean z10, int i10, int i11, b0 b0Var) {
            B(qVar, z10, i10, i11, b0Var, false);
            return this;
        }

        private <V> d<T> B(net.time4j.engine.q<V> qVar, boolean z10, int i10, int i11, b0 b0Var, boolean z11) {
            Y(qVar);
            j jVarW = W(qVar);
            u uVar = new u(qVar, z10, i10, i11, b0Var, z11);
            if (!z10) {
                if (jVarW != null && jVarW.j() && !jVarW.i()) {
                    throw new IllegalStateException("Numerical element with variable width can't be inserted after another numerical element. Consider \"addFixedXXX()\" instead.");
                }
                G(uVar);
                this.f113614g = this.f113611d.size() - 1;
                return this;
            }
            int i12 = this.f113614g;
            if (i12 == -1) {
                G(uVar);
                return this;
            }
            j jVar = this.f113611d.get(i12);
            G(uVar);
            if (jVar.f() == ((j) androidx.appcompat.view.menu.d.a(this.f113611d, 1)).f()) {
                this.f113614g = i12;
                this.f113611d.set(i12, jVar.t(i10));
            }
            return this;
        }

        private d<T> E(net.time4j.engine.q<Integer> qVar, Map<net.time4j.format.n, String> map) {
            Y(qVar);
            j jVarW = W(qVar);
            v vVar = new v(qVar, map);
            if (jVarW != null && jVarW.j() && !jVarW.i()) {
                throw new IllegalStateException("Ordinal element with variable width can't be inserted after another numerical element.");
            }
            G(vVar);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(i<?> iVar) {
            net.time4j.format.expert.b last;
            int iG;
            int i10;
            this.f113614g = -1;
            if (this.f113612e.isEmpty()) {
                last = null;
                iG = 0;
                i10 = 0;
            } else {
                last = this.f113612e.getLast();
                iG = last.g();
                i10 = last.i();
            }
            j jVar = new j(iVar, iG, i10, last);
            int i11 = this.f113615h;
            if (i11 > 0) {
                jVar = jVar.n(i11, 0);
                this.f113615h = 0;
            }
            this.f113611d.add(jVar);
        }

        private j W(net.time4j.engine.q<?> qVar) {
            j jVar = this.f113611d.isEmpty() ? null : (j) androidx.appcompat.view.menu.d.a(this.f113611d, 1);
            if (jVar == null) {
                return null;
            }
            if (!jVar.g() || jVar.i()) {
                return jVar;
            }
            throw new IllegalStateException(qVar.name() + " can't be inserted after an element with decimal digits.");
        }

        private static void X(net.time4j.engine.c<?> cVar) {
            if (cVar.name().charAt(0) != '_') {
                return;
            }
            throw new IllegalArgumentException("Internal attribute not allowed: " + cVar.name());
        }

        private void Y(net.time4j.engine.q<?> qVar) {
            net.time4j.engine.x<?> xVarS = c.s(this.f113608a, this.f113609b, qVar);
            int iA = c.A(xVarS, this.f113608a, this.f113609b);
            if (iA >= this.f113620m) {
                this.f113619l = xVarS;
                this.f113620m = iA;
            }
        }

        private void Z() {
            if (!g0(this.f113608a)) {
                throw new IllegalStateException("Timezone names in specific non-location format can only be reliably combined with instant-like types, for example \"Moment\".");
            }
        }

        private void b0() {
            for (int size = this.f113611d.size() - 1; size >= 0; size--) {
                j jVar = this.f113611d.get(size);
                if (jVar.i()) {
                    return;
                }
                if (jVar.g()) {
                    throw new IllegalArgumentException("Cannot define more than one element with decimal digits.");
                }
            }
        }

        private void c0(boolean z10, boolean z11) {
            b0();
            if (!z10 && !z11 && this.f113614g != -1) {
                throw new IllegalArgumentException("Cannot add fractional element with variable width after another numerical element with variable width.");
            }
        }

        private net.time4j.format.v<?> d0(boolean z10, net.time4j.n nVar) {
            net.time4j.format.a aVarA = new a.b(e0()).a();
            net.time4j.engine.d dVarM = aVarA;
            if (nVar != null) {
                dVarM = (this.f113612e.isEmpty() ? new net.time4j.format.expert.b(aVarA, this.f113610c, 0, 0, null) : this.f113612e.getLast()).m(f113607n, nVar);
            }
            Iterator<net.time4j.engine.s> it = m0.B0().K().iterator();
            while (it.hasNext()) {
                for (net.time4j.engine.q<?> qVar : it.next().b(this.f113610c, dVarM)) {
                    if (z10 && qVar.l() == 'b' && h0(qVar)) {
                        c.o(qVar);
                        return (net.time4j.format.v) qVar;
                    }
                    if (!z10 && qVar.l() == 'B' && h0(qVar)) {
                        c.o(qVar);
                        return (net.time4j.format.v) qVar;
                    }
                }
            }
            throw new IllegalStateException("Day periods are not supported: " + e0().D());
        }

        private static int f0(net.time4j.format.expert.b bVar) {
            if (bVar == null) {
                return 0;
            }
            return bVar.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean g0(net.time4j.engine.x<?> xVar) {
            while (!net.time4j.base.f.class.isAssignableFrom(xVar.D())) {
                xVar = xVar.a();
                if (xVar == null) {
                    return false;
                }
            }
            return true;
        }

        private boolean h0(net.time4j.engine.q<?> qVar) {
            if (!qVar.name().endsWith("_DAY_PERIOD")) {
                return false;
            }
            if (this.f113609b != null || this.f113608a.V(qVar)) {
                return true;
            }
            net.time4j.engine.x<T> xVar = this.f113608a;
            do {
                xVar = (net.time4j.engine.x<T>) xVar.a();
                if (xVar == null) {
                    return false;
                }
            } while (!xVar.V(qVar));
            return true;
        }

        private static boolean i0(char c10) {
            if (c10 < 'A' || c10 > 'Z') {
                return c10 >= 'a' && c10 <= 'z';
            }
            return true;
        }

        private void m0() {
            this.f113615h = 0;
        }

        private void v(StringBuilder sb2) {
            if (sb2.length() > 0) {
                t(sb2.toString());
                sb2.setLength(0);
            }
        }

        public <V extends Enum<V>> d<T> C(net.time4j.engine.q<V> qVar, int i10, int i11) {
            B(qVar, false, i10, i11, b0.SHOW_NEVER, false);
            return this;
        }

        public d<T> D(net.time4j.engine.q<Integer> qVar, Map<net.time4j.format.n, String> map) {
            if (map == null) {
                throw new NullPointerException("Missing ordinal indicators.");
            }
            E(qVar, map);
            return this;
        }

        public d<T> F(String str, a0 a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("Missing pattern type.");
            }
            Map map = Collections.EMPTY_MAP;
            int length = str.length();
            Locale localeH = this.f113610c;
            StringBuilder sb2 = new StringBuilder();
            if (!this.f113612e.isEmpty()) {
                localeH = this.f113612e.getLast().h();
            }
            int i10 = 0;
            while (i10 < length) {
                char cCharAt = str.charAt(i10);
                if (i0(cCharAt)) {
                    v(sb2);
                    int i11 = i10 + 1;
                    while (i11 < length && str.charAt(i11) == cCharAt) {
                        i11++;
                    }
                    Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> mapY = a0Var.y(this, localeH, cCharAt, i11 - i10);
                    if (!mapY.isEmpty()) {
                        if (map.isEmpty()) {
                            map = mapY;
                        } else {
                            HashMap map2 = new HashMap(map);
                            map2.putAll(mapY);
                            map = map2;
                        }
                    }
                    i10 = i11 - 1;
                } else if (cCharAt == '\'') {
                    v(sb2);
                    int i12 = i10 + 1;
                    int i13 = i12;
                    while (i13 < length) {
                        if (str.charAt(i13) == '\'') {
                            int i14 = i13 + 1;
                            if (i14 >= length || str.charAt(i14) != '\'') {
                                break;
                            }
                            i13 = i14;
                        }
                        i13++;
                    }
                    if (i13 >= length) {
                        throw new IllegalArgumentException("String literal in pattern not closed: ".concat(str));
                    }
                    if (i12 == i13) {
                        r('\'');
                    } else {
                        t(str.substring(i12, i13).replace("''", "'"));
                    }
                    i10 = i13;
                } else if (cCharAt == '[') {
                    v(sb2);
                    r0(null);
                } else if (cCharAt == ']') {
                    v(sb2);
                    a0();
                } else if (cCharAt == '|') {
                    try {
                        v(sb2);
                        j0();
                    } catch (IllegalStateException e10) {
                        throw new IllegalArgumentException(e10);
                    }
                } else {
                    if (cCharAt == '#' || cCharAt == '{' || cCharAt == '}') {
                        throw new IllegalArgumentException("Pattern contains reserved character: '" + cCharAt + "'");
                    }
                    sb2.append(cCharAt);
                }
                i10++;
            }
            v(sb2);
            if (!map.isEmpty()) {
                int size = this.f113611d.size();
                for (int i15 = 0; i15 < size; i15++) {
                    j jVar = this.f113611d.get(i15);
                    net.time4j.engine.q<?> qVarA = jVar.d().a();
                    if (map.containsKey(qVarA)) {
                        this.f113611d.set(i15, jVar.x((net.time4j.engine.q) map.get(qVarA)));
                    }
                }
            }
            if (this.f113616i != null) {
                str = "";
            }
            this.f113616i = str;
            return this;
        }

        public d<T> H() {
            G(new p(true));
            return this;
        }

        public d<T> I() {
            Z();
            G(new i0(true));
            return this;
        }

        public d<T> J(Set<net.time4j.tz.k> set) {
            Z();
            G(new i0(true, set));
            return this;
        }

        public <V extends Enum<V>> d<T> K(net.time4j.engine.q<V> qVar) {
            Y(qVar);
            if (qVar instanceof net.time4j.format.v) {
                G(e0.g((net.time4j.format.v) net.time4j.format.v.class.cast(qVar)));
                return this;
            }
            HashMap map = new HashMap();
            for (V v10 : qVar.getType().getEnumConstants()) {
                map.put(v10, v10.toString());
            }
            G(new q(qVar, map));
            return this;
        }

        public <V> d<T> L(net.time4j.engine.q<V> qVar, Map<V, String> map) {
            Y(qVar);
            G(new q(qVar, map));
            return this;
        }

        public d<T> M(net.time4j.format.v<?> vVar) {
            Y(vVar);
            G(e0.g(vVar));
            return this;
        }

        public d<T> N() {
            if (!g0(this.f113608a)) {
                throw new IllegalStateException("Only unix timestamps can have a timezone id.");
            }
            G(h0.INSTANCE);
            return this;
        }

        public d<T> O(net.time4j.tz.d dVar) {
            G(new g0(dVar));
            return this;
        }

        public d<T> P(net.time4j.tz.d dVar, Set<net.time4j.tz.k> set) {
            G(new g0(dVar, set));
            return this;
        }

        public d<T> Q() {
            R(net.time4j.format.e.MEDIUM, true, Collections.singletonList("Z"));
            return this;
        }

        public d<T> R(net.time4j.format.e eVar, boolean z10, List<String> list) {
            G(new j0(eVar, z10, list));
            return this;
        }

        public d<T> S(net.time4j.engine.q<Integer> qVar) {
            Y(qVar);
            W(qVar);
            k0 k0Var = new k0(qVar);
            int i10 = this.f113614g;
            if (i10 == -1) {
                G(k0Var);
                this.f113614g = this.f113611d.size() - 1;
                return this;
            }
            j jVar = this.f113611d.get(i10);
            u0(net.time4j.format.a.f113524f, net.time4j.format.g.STRICT);
            G(k0Var);
            a0();
            if (jVar.f() == ((j) androidx.appcompat.view.menu.d.a(this.f113611d, 1)).f()) {
                this.f113614g = i10;
                this.f113611d.set(i10, jVar.t(2));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        d<T> T(net.time4j.engine.q<Integer> qVar, int i10, boolean z10) {
            j jVar = this.f113611d.isEmpty() ? null : (j) androidx.appcompat.view.menu.d.a(this.f113611d, 1);
            if (jVar == null || jVar.i() || !jVar.j() || i10 != 4) {
                B(qVar, false, i10, 10, b0.SHOW_WHEN_NEGATIVE, z10);
                return this;
            }
            B(qVar, true, 4, 4, b0.SHOW_NEVER, z10);
            return this;
        }

        public c<T> U() {
            return V(net.time4j.format.a.f());
        }

        public c<T> V(net.time4j.format.a aVar) {
            boolean z10;
            if (aVar == null) {
                throw new NullPointerException("Missing format attributes.");
            }
            int size = this.f113611d.size();
            HashMap map = null;
            for (int i10 = 0; i10 < size; i10++) {
                j jVar = this.f113611d.get(i10);
                if (jVar.i()) {
                    int iF = jVar.f();
                    int i11 = size - 1;
                    while (true) {
                        if (i11 <= i10) {
                            z10 = false;
                            break;
                        }
                        if (this.f113611d.get(i11).f() == iF) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            map.put(Integer.valueOf(i10), jVar.m(i11));
                            z10 = true;
                        } else {
                            i11--;
                        }
                    }
                    if (!z10) {
                        throw new IllegalStateException("Missing format processor after or-operator.");
                    }
                }
            }
            if (map != null) {
                for (Integer num : map.keySet()) {
                    this.f113611d.set(num.intValue(), (j) map.get(num));
                }
            }
            c<T> cVar = new c<>(this.f113608a, this.f113609b, this.f113610c, this.f113611d, this.f113618k, aVar, this.f113619l, null);
            String str = this.f113616i;
            if (str == null) {
                str = "";
            }
            if (this.f113617j == null && str.isEmpty()) {
                return cVar;
            }
            net.time4j.format.expert.b bVarM = ((c) cVar).f113590c;
            if (!str.isEmpty()) {
                bVarM = bVarM.m(net.time4j.format.a.f113542x, str);
            }
            net.time4j.n nVar = this.f113617j;
            if (nVar != null) {
                bVarM = bVarM.m(f113607n, nVar);
            }
            return new c<>(cVar, bVarM, (a) null);
        }

        public d<T> a0() {
            this.f113612e.removeLast();
            this.f113615h = 0;
            return this;
        }

        public <V extends net.time4j.engine.r<V>> d<T> d(net.time4j.engine.q<V> qVar, c<V> cVar) {
            e(qVar, cVar, cVar);
            return this;
        }

        public <V> d<T> e(net.time4j.engine.q<V> qVar, net.time4j.format.expert.e<V> eVar, net.time4j.format.expert.d<V> dVar) {
            Y(qVar);
            G(new net.time4j.format.expert.f(qVar, eVar, dVar));
            return this;
        }

        public net.time4j.engine.x<?> e0() {
            net.time4j.engine.x<?> xVar = this.f113609b;
            return xVar == null ? this.f113608a : xVar;
        }

        public d<T> f(Map<m0, String> map) {
            if (this.f113617j != null) {
                throw new IllegalStateException("Cannot add custom day period more than once.");
            }
            net.time4j.n nVarV = net.time4j.n.v(map);
            net.time4j.format.v<?> vVarD0 = d0(false, nVarV);
            this.f113617j = nVarV;
            G(e0.h(vVarD0));
            return this;
        }

        public d<T> g() {
            M(d0(false, null));
            return this;
        }

        public d<T> h() {
            M(d0(true, null));
            return this;
        }

        public d<T> i(net.time4j.engine.q<Integer> qVar) {
            E(qVar, null);
            return this;
        }

        public d<T> j(net.time4j.engine.q<BigDecimal> qVar) {
            k(qVar, 11, 9);
            return this;
        }

        public d<T> j0() {
            j jVar;
            int size;
            int iF;
            int i10 = !this.f113612e.isEmpty() ? this.f113612e.getLast().i() : 0;
            if (this.f113611d.isEmpty()) {
                jVar = null;
                size = -1;
                iF = -1;
            } else {
                size = this.f113611d.size() - 1;
                jVar = this.f113611d.get(size);
                iF = jVar.f();
            }
            if (i10 != iF) {
                throw new IllegalStateException("Cannot start or-block without any previous step in current section.");
            }
            this.f113611d.set(size, jVar.v());
            this.f113615h = 0;
            this.f113614g = -1;
            return this;
        }

        public d<T> k(net.time4j.engine.q<BigDecimal> qVar, int i10, int i11) {
            Y(qVar);
            b0();
            net.time4j.format.expert.g gVar = new net.time4j.format.expert.g(qVar, i10, i11);
            int i12 = this.f113614g;
            if (i12 == -1) {
                G(gVar);
                return this;
            }
            j jVar = this.f113611d.get(i12);
            G(gVar);
            if (jVar.f() == ((j) androidx.appcompat.view.menu.d.a(this.f113611d, 1)).f()) {
                this.f113614g = i12;
                this.f113611d.set(i12, jVar.t(i10 - i11));
            }
            return this;
        }

        public d<T> k0(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Negative pad width: ", i10));
            }
            if (i10 > 0) {
                this.f113615h = i10;
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d<T> l(net.time4j.engine.q<Integer> qVar, int i10) {
            B(qVar, true, i10, i10, b0.SHOW_NEVER, false);
            return this;
        }

        public d<T> l0(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Negative pad width: ", i10));
            }
            if (!this.f113611d.isEmpty() && i10 > 0) {
                int size = this.f113611d.size() - 1;
                j jVar = this.f113611d.get(size);
                if ((!this.f113612e.isEmpty() ? this.f113612e.getLast().i() : 0) == jVar.f() && !jVar.i()) {
                    this.f113611d.set(size, jVar.n(0, i10));
                }
            }
            return this;
        }

        public <V extends Enum<V>> d<T> m(net.time4j.engine.q<V> qVar, int i10) {
            B(qVar, true, i10, i10, b0.SHOW_NEVER, false);
            return this;
        }

        public d<T> n(net.time4j.engine.q<Integer> qVar, int i10, int i11, boolean z10) {
            Y(qVar);
            boolean z11 = !z10 && i10 == i11;
            c0(z11, z10);
            k kVar = new k(qVar, i10, i11, z10);
            int i12 = this.f113614g;
            if (i12 == -1 || !z11) {
                G(kVar);
                return this;
            }
            j jVar = this.f113611d.get(i12);
            G(kVar);
            if (jVar.f() == ((j) androidx.appcompat.view.menu.d.a(this.f113611d, 1)).f()) {
                this.f113614g = i12;
                this.f113611d.set(i12, jVar.t(i10));
            }
            return this;
        }

        public <V> d<T> n0(net.time4j.engine.q<V> qVar, V v10) {
            if (v10 == null) {
                throw new NullPointerException("Missing default value.");
            }
            Y(qVar);
            this.f113618k.put(qVar, v10);
            return this;
        }

        public d<T> o() {
            G(m.SINGLETON);
            return this;
        }

        public d<T> o0(int i10) {
            G(new c0(i10));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d<T> p(net.time4j.engine.q<Integer> qVar, int i10, int i11) {
            B(qVar, false, i10, i11, b0.SHOW_NEVER, false);
            return this;
        }

        public d<T> p0(net.time4j.engine.o<Character> oVar, int i10) {
            G(new c0(oVar, i10));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d<T> q(net.time4j.engine.q<Integer> qVar, int i10, int i11, b0 b0Var) {
            B(qVar, false, i10, i11, b0Var, false);
            return this;
        }

        public d<T> q0() {
            r0(null);
            return this;
        }

        public d<T> r(char c10) {
            t(String.valueOf(c10));
            return this;
        }

        public d<T> r0(net.time4j.engine.o<net.time4j.engine.p> oVar) {
            net.time4j.format.expert.b last;
            net.time4j.engine.o<net.time4j.engine.p> oVarF;
            this.f113615h = 0;
            a.b bVar = new a.b();
            if (this.f113612e.isEmpty()) {
                last = null;
                oVarF = null;
            } else {
                last = this.f113612e.getLast();
                bVar.g(last.e());
                oVarF = last.f();
            }
            int iF0 = f0(last) + 1;
            int i10 = this.f113613f + 1;
            this.f113613f = i10;
            this.f113612e.addLast(new net.time4j.format.expert.b(bVar.a(), this.f113610c, iF0, i10, oVar != null ? oVarF == null ? oVar : new a(oVarF, oVar) : oVarF));
            return this;
        }

        public d<T> s(char c10, char c11) {
            G(new o(c10, c11));
            return this;
        }

        public d<T> s0(net.time4j.engine.c<Character> cVar, char c10) {
            net.time4j.format.expert.b bVarL;
            X(cVar);
            this.f113615h = 0;
            if (this.f113612e.isEmpty()) {
                a.b bVar = new a.b();
                bVar.c(cVar, c10);
                bVarL = new net.time4j.format.expert.b(bVar.a(), this.f113610c, 0, 0, null);
            } else {
                net.time4j.format.expert.b last = this.f113612e.getLast();
                a.b bVar2 = new a.b();
                bVar2.g(last.e());
                bVar2.c(cVar, c10);
                bVarL = last.l(bVar2.a());
            }
            this.f113612e.addLast(bVarL);
            return this;
        }

        public d<T> t(String str) {
            int i10;
            o oVar = new o(str);
            int iH = oVar.h();
            if (iH > 0) {
                j jVar = this.f113611d.isEmpty() ? null : (j) androidx.appcompat.view.menu.d.a(this.f113611d, 1);
                if (jVar != null && jVar.g() && !jVar.i()) {
                    throw new IllegalStateException("Numerical literal can't be inserted after an element with decimal digits.");
                }
            }
            if (iH == 0 || (i10 = this.f113614g) == -1) {
                G(oVar);
                return this;
            }
            j jVar2 = this.f113611d.get(i10);
            G(oVar);
            if (jVar2.f() == ((j) androidx.appcompat.view.menu.d.a(this.f113611d, 1)).f()) {
                this.f113614g = i10;
                this.f113611d.set(i10, jVar2.t(iH));
            }
            return this;
        }

        public d<T> t0(net.time4j.engine.c<Integer> cVar, int i10) {
            net.time4j.format.expert.b bVarL;
            X(cVar);
            this.f113615h = 0;
            if (this.f113612e.isEmpty()) {
                a.b bVar = new a.b();
                bVar.d(cVar, i10);
                bVarL = new net.time4j.format.expert.b(bVar.a(), this.f113610c, 0, 0, null);
            } else {
                net.time4j.format.expert.b last = this.f113612e.getLast();
                a.b bVar2 = new a.b();
                bVar2.g(last.e());
                bVar2.d(cVar, i10);
                bVarL = last.l(bVar2.a());
            }
            this.f113612e.addLast(bVarL);
            return this;
        }

        public d<T> u(net.time4j.engine.c<Character> cVar) {
            G(new o(cVar));
            return this;
        }

        public <A extends Enum<A>> d<T> u0(net.time4j.engine.c<A> cVar, A a10) {
            net.time4j.format.expert.b bVarL;
            X(cVar);
            this.f113615h = 0;
            if (this.f113612e.isEmpty()) {
                a.b bVar = new a.b();
                bVar.e(cVar, a10);
                bVarL = new net.time4j.format.expert.b(bVar.a(), this.f113610c, 0, 0, null);
            } else {
                net.time4j.format.expert.b last = this.f113612e.getLast();
                a.b bVar2 = new a.b();
                bVar2.g(last.e());
                bVar2.e(cVar, a10);
                bVarL = last.l(bVar2.a());
            }
            this.f113612e.addLast(bVarL);
            return this;
        }

        public d<T> v0(net.time4j.engine.c<Boolean> cVar, boolean z10) {
            net.time4j.format.expert.b bVarL;
            X(cVar);
            this.f113615h = 0;
            if (this.f113612e.isEmpty()) {
                a.b bVar = new a.b();
                bVar.f(cVar, z10);
                bVarL = new net.time4j.format.expert.b(bVar.a(), this.f113610c, 0, 0, null);
            } else {
                net.time4j.format.expert.b last = this.f113612e.getLast();
                a.b bVar2 = new a.b();
                bVar2.g(last.e());
                bVar2.f(cVar, z10);
                bVarL = last.l(bVar2.a());
            }
            this.f113612e.addLast(bVarL);
            return this;
        }

        public d<T> w() {
            G(new p(false));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d<T> x(net.time4j.engine.q<Long> qVar, int i10, int i11, b0 b0Var) {
            B(qVar, false, i10, i11, b0Var, false);
            return this;
        }

        public d<T> y() {
            Z();
            G(new i0(false));
            return this;
        }

        public d<T> z(Set<net.time4j.tz.k> set) {
            Z();
            G(new i0(false, set));
            return this;
        }

        private d(net.time4j.engine.x<T> xVar, Locale locale) {
            this(xVar, locale, (net.time4j.engine.x<?>) null);
        }

        d(net.time4j.engine.x xVar, Locale locale, a aVar) {
            this(xVar, locale, (net.time4j.engine.x<?>) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private d(net.time4j.engine.x<T> xVar, Locale locale, net.time4j.engine.x<?> xVar2) {
            if (xVar == 0) {
                throw new NullPointerException("Missing chronology.");
            }
            if (locale != null) {
                this.f113608a = xVar;
                this.f113609b = xVar2;
                this.f113610c = locale;
                this.f113611d = new ArrayList();
                this.f113612e = new LinkedList<>();
                this.f113613f = 0;
                this.f113614g = -1;
                this.f113615h = 0;
                this.f113616i = null;
                this.f113617j = null;
                this.f113618k = new HashMap();
                this.f113619l = xVar;
                this.f113620m = 0;
                return;
            }
            throw new NullPointerException("Missing locale.");
        }
    }

    /* JADX INFO: compiled from: ChronoFormatter.java */
    private static class e<C> implements net.time4j.engine.u<net.time4j.u<C>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.x<C> f113624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<net.time4j.engine.s> f113625b;

        private e(net.time4j.engine.x<C> xVar) {
            this.f113624a = xVar;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(xVar.K());
            arrayList.addAll(m0.B0().K());
            this.f113625b = Collections.unmodifiableList(arrayList);
        }

        static <C> e<C> i(net.time4j.engine.x<C> xVar) {
            if (xVar == null) {
                return null;
            }
            return new e<>(xVar);
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            throw new UnsupportedOperationException("Not used.");
        }

        public net.time4j.u<C> b(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            throw new UnsupportedOperationException("Not used.");
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.u<C> d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.u<C> uVarG;
            C cD = this.f113624a.d(rVar, dVar, z10, z11);
            m0 m0Var = (m0) m0.B0().d(rVar, dVar, z10, z11);
            if (cD instanceof net.time4j.engine.m) {
                uVarG = net.time4j.u.e((net.time4j.engine.m) net.time4j.engine.m.class.cast(cD), m0Var);
            } else {
                if (!(cD instanceof net.time4j.engine.n)) {
                    throw new IllegalStateException(androidx.compose.runtime.d0.a("Cannot determine calendar type: ", cD));
                }
                uVarG = net.time4j.u.g((net.time4j.engine.n) net.time4j.engine.n.class.cast(cD), m0Var);
            }
            c.o(uVarG);
            return uVarG;
        }

        public net.time4j.engine.x<?> e() {
            return this.f113624a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof e) {
                return this.f113624a.equals(((e) obj).f113624a);
            }
            return false;
        }

        public List<net.time4j.engine.s> f() {
            return this.f113625b;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return this.f113624a.g();
        }

        @Override // net.time4j.engine.u
        public /* bridge */ /* synthetic */ net.time4j.engine.p h(Object obj, net.time4j.engine.d dVar) {
            j((net.time4j.u) obj, dVar);
            throw null;
        }

        public int hashCode() {
            return this.f113624a.hashCode();
        }

        public net.time4j.engine.p j(net.time4j.u<C> uVar, net.time4j.engine.d dVar) {
            throw new UnsupportedOperationException("Not used.");
        }

        @Override // net.time4j.engine.u
        public /* bridge */ /* synthetic */ Object k(net.time4j.base.e eVar, net.time4j.engine.d dVar) {
            b(eVar, dVar);
            throw null;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return this.f113624a.p();
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            throw new UnsupportedOperationException("Not used.");
        }

        public String toString() {
            return this.f113624a.D().getName();
        }
    }

    /* JADX INFO: compiled from: ChronoFormatter.java */
    private static class f<T> extends Format {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, DateFormat.Field> f113626a;
        private final c<T> formatter;

        static {
            HashMap map = new HashMap();
            DateFormat.Field field = DateFormat.Field.YEAR;
            map.put("YEAR", field);
            map.put("YEAR_OF_ERA", field);
            map.put("YEAR_OF_WEEKDATE", field);
            DateFormat.Field field2 = DateFormat.Field.WEEK_OF_YEAR;
            map.put("WEEK_OF_YEAR", field2);
            DateFormat.Field field3 = DateFormat.Field.WEEK_OF_MONTH;
            map.put("WEEK_OF_MONTH", field3);
            map.put("BOUNDED_WEEK_OF_YEAR", field2);
            map.put("BOUNDED_WEEK_OF_MONTH", field3);
            DateFormat.Field field4 = DateFormat.Field.MONTH;
            map.put("MONTH_OF_YEAR", field4);
            map.put("MONTH_AS_NUMBER", field4);
            map.put("HISTORIC_MONTH", field4);
            map.put("WEEKDAY_IN_MONTH", DateFormat.Field.DAY_OF_WEEK_IN_MONTH);
            map.put("SECOND_OF_MINUTE", DateFormat.Field.SECOND);
            map.put("MINUTE_OF_HOUR", DateFormat.Field.MINUTE);
            map.put("MILLI_OF_SECOND", DateFormat.Field.MILLISECOND);
            map.put("DIGITAL_HOUR_OF_DAY", DateFormat.Field.HOUR_OF_DAY0);
            map.put("DIGITAL_HOUR_OF_AMPM", DateFormat.Field.HOUR0);
            map.put("CLOCK_HOUR_OF_DAY", DateFormat.Field.HOUR_OF_DAY1);
            map.put("CLOCK_HOUR_OF_AMPM", DateFormat.Field.HOUR1);
            map.put("AM_PM_OF_DAY", DateFormat.Field.AM_PM);
            DateFormat.Field field5 = DateFormat.Field.DAY_OF_MONTH;
            map.put("DAY_OF_MONTH", field5);
            map.put("HISTORIC_DAY_OF_MONTH", field5);
            DateFormat.Field field6 = DateFormat.Field.DAY_OF_WEEK;
            map.put("DAY_OF_WEEK", field6);
            map.put("LOCAL_DAY_OF_WEEK", field6);
            map.put("DAY_OF_YEAR", DateFormat.Field.DAY_OF_YEAR);
            map.put("TIMEZONE_ID", DateFormat.Field.TIME_ZONE);
            map.put("ERA", DateFormat.Field.ERA);
            f113626a = Collections.unmodifiableMap(map);
        }

        f(c<T> cVar) {
            this.formatter = cVar;
        }

        private static DateFormat.Field a(net.time4j.engine.q<?> qVar) {
            return f113626a.get(qVar.name());
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
            fieldPosition.setBeginIndex(0);
            fieldPosition.setEndIndex(0);
            try {
                net.time4j.format.expert.b bVar = ((c) this.formatter).f113590c;
                String str = (String) bVar.b(net.time4j.format.a.f113520b, "iso8601");
                Set<h> setD0 = this.formatter.d0(this.formatter.y().D().cast(obj), stringBuffer, bVar);
                if (str.equals("iso8601")) {
                    for (h hVar : setD0) {
                        DateFormat.Field fieldA = a(hVar.a());
                        if (fieldA != null) {
                            if (!fieldA.equals(fieldPosition.getFieldAttribute()) && (fieldA.getCalendarField() != fieldPosition.getField() || fieldPosition.getField() == -1)) {
                                if ((!fieldA.equals(DateFormat.Field.TIME_ZONE) || fieldPosition.getField() != 17) && ((!fieldA.equals(DateFormat.Field.HOUR_OF_DAY1) || fieldPosition.getField() != 4) && (!fieldA.equals(DateFormat.Field.HOUR1) || fieldPosition.getField() != 15))) {
                                }
                            }
                            fieldPosition.setBeginIndex(hVar.c());
                            fieldPosition.setEndIndex(hVar.b());
                            break;
                        }
                    }
                }
                return stringBuffer;
            } catch (IOException e10) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Cannot print object: ", obj), e10);
            } catch (ClassCastException e11) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Not formattable: ", obj), e11);
            }
        }

        @Override // java.text.Format
        public AttributedCharacterIterator formatToCharacterIterator(Object obj) {
            if (!((String) ((c) this.formatter).f113590c.b(net.time4j.format.a.f113520b, "iso8601")).equals("iso8601")) {
                return super.formatToCharacterIterator(obj);
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                Set<h> setE0 = this.formatter.e0(this.formatter.y().D().cast(obj), sb2);
                AttributedString attributedString = new AttributedString(sb2.toString());
                for (h hVar : setE0) {
                    DateFormat.Field fieldA = a(hVar.a());
                    if (fieldA != null) {
                        attributedString.addAttribute(fieldA, fieldA, hVar.c(), hVar.b());
                    }
                }
                return attributedString.getIterator();
            } catch (ClassCastException e10) {
                throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Not formattable: ", obj), e10);
            }
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            w wVar = new w(parsePosition.getIndex());
            T tX = this.formatter.X(str, wVar);
            if (tX == null) {
                parsePosition.setErrorIndex(wVar.c());
                return tX;
            }
            parsePosition.setIndex(wVar.f());
            return tX;
        }
    }

    /* JADX INFO: compiled from: ChronoFormatter.java */
    private static class g implements net.time4j.engine.p, q0, net.time4j.base.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.u<?> f113627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f113628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final net.time4j.tz.k f113629c;

        /* synthetic */ g(net.time4j.u uVar, String str, net.time4j.tz.k kVar, a aVar) {
            this(uVar, str, kVar);
        }

        private net.time4j.base.f b() {
            net.time4j.engine.g0 g0VarP;
            try {
                g0VarP = net.time4j.engine.x.W(this.f113627a.k().getClass()).p();
            } catch (RuntimeException unused) {
                g0VarP = net.time4j.engine.g0.f113460a;
            }
            return this.f113627a.b(net.time4j.tz.l.c0(this.f113629c), g0VarP);
        }

        @Override // net.time4j.base.f
        public int a() {
            return ((net.time4j.d0) b()).a();
        }

        @Override // net.time4j.engine.p
        public boolean f() {
            return true;
        }

        @Override // net.time4j.engine.p
        public <V> V i(net.time4j.engine.q<V> qVar) {
            return (V) this.f113627a.i(qVar);
        }

        @Override // net.time4j.base.f
        public long j() {
            return b().j();
        }

        @Override // net.time4j.engine.p
        public boolean o(net.time4j.engine.q<?> qVar) {
            return this.f113627a.o(qVar);
        }

        @Override // net.time4j.engine.p
        public <V> V p(net.time4j.engine.q<V> qVar) {
            return (V) this.f113627a.p(qVar);
        }

        @Override // net.time4j.engine.p
        public int s(net.time4j.engine.q<Integer> qVar) {
            return this.f113627a.s(qVar);
        }

        @Override // net.time4j.engine.q0
        public String t() {
            return this.f113628b;
        }

        @Override // net.time4j.engine.p
        public <V> V v(net.time4j.engine.q<V> qVar) {
            return (V) this.f113627a.v(qVar);
        }

        @Override // net.time4j.engine.p
        public net.time4j.tz.k x() {
            return this.f113629c;
        }

        private g(net.time4j.u<?> uVar, String str, net.time4j.tz.k kVar) {
            this.f113627a = uVar;
            this.f113628b = str;
            this.f113629c = kVar;
        }
    }

    /* synthetic */ c(net.time4j.engine.x xVar, net.time4j.engine.x xVar2, Locale locale, List list, Map map, net.time4j.format.a aVar, net.time4j.engine.x xVar3, a aVar2) {
        this(xVar, xVar2, locale, list, map, aVar, xVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int A(net.time4j.engine.x<?> xVar, net.time4j.engine.x<?> xVar2, net.time4j.engine.x<?> xVar3) {
        if (xVar3 != null) {
            return -1;
        }
        int i10 = 0;
        if (xVar.equals(xVar2)) {
            return 0;
        }
        do {
            xVar2 = xVar2.a();
            if (xVar2 == null) {
                return Integer.MAX_VALUE;
            }
            i10++;
        } while (!xVar.equals(xVar2));
        return i10;
    }

    private static String B(net.time4j.engine.r<?> rVar) {
        Set<net.time4j.engine.q<?>> setB = rVar.B();
        StringBuilder sb2 = new StringBuilder(setB.size() * 16);
        sb2.append(" [parsed={");
        boolean z10 = true;
        for (net.time4j.engine.q<?> qVar : setB) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(qVar.name());
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            sb2.append(rVar.v(qVar));
        }
        sb2.append("}]");
        return sb2.toString();
    }

    private String E(String str) {
        return (String) this.f113590c.b(net.time4j.format.a.f113542x, str);
    }

    private static String F(net.time4j.engine.r<?> rVar) {
        p0 p0Var = p0.ERROR_MESSAGE;
        if (!rVar.o(p0Var)) {
            return "Insufficient data:";
        }
        String str = "Validation failed => " + ((String) rVar.v(p0Var));
        rVar.J(p0Var, null);
        return str;
    }

    private boolean G() {
        boolean zJ = J();
        if (zJ) {
            i<?> iVarD = this.f113591d.get(0).d();
            if (iVarD instanceof net.time4j.format.expert.f) {
                return ((net.time4j.format.expert.f) net.time4j.format.expert.f.class.cast(iVarD)).h();
            }
            if (!(iVarD instanceof d0)) {
                return false;
            }
        }
        return zJ;
    }

    private boolean H() {
        return this.f113588a.a() == null && this.f113589b == null;
    }

    private static boolean I(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static boolean L(net.time4j.engine.x<?> xVar, net.time4j.engine.x<?> xVar2, net.time4j.engine.q<?> qVar) {
        Iterator<net.time4j.engine.s> it = xVar.K().iterator();
        while (it.hasNext()) {
            if (it.next().d(qVar)) {
                return true;
            }
        }
        if (xVar2 != null) {
            if (qVar.s0()) {
                while (xVar2 instanceof net.time4j.engine.g) {
                    xVar2 = xVar2.a();
                }
                Iterator<net.time4j.engine.s> it2 = xVar2.K().iterator();
                while (it2.hasNext()) {
                    if (it2.next().d(qVar)) {
                        return true;
                    }
                }
                return false;
            }
            if (!qVar.Z0() || !m0.B0().V(qVar)) {
                return false;
            }
            Iterator<net.time4j.engine.s> it3 = m0.B0().K().iterator();
            while (it3.hasNext()) {
                if (it3.next().d(qVar)) {
                    return true;
                }
            }
            return false;
        }
        while (true) {
            xVar = xVar.a();
            if (xVar == null) {
                return false;
            }
            Iterator<net.time4j.engine.s> it4 = xVar.K().iterator();
            while (it4.hasNext()) {
                if (it4.next().d(qVar)) {
                    return true;
                }
            }
        }
    }

    public static c<net.time4j.l0> M(String str, a0 a0Var, Locale locale) {
        d dVar = new d(net.time4j.l0.Y0(), locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U();
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static c<net.time4j.l0> N(net.time4j.format.e eVar, Locale locale) {
        d dVar = new d(net.time4j.l0.Y0(), locale, (a) null);
        dVar.G(new d0(eVar, eVar));
        return dVar.U();
    }

    public static c<net.time4j.d0> O(String str, a0 a0Var, Locale locale, net.time4j.tz.k kVar) {
        d dVar = new d(net.time4j.d0.t0(), locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U().f(kVar);
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static net.time4j.format.expert.d<net.time4j.d0> P(String str, a0 a0Var, Locale locale) {
        d dVar = new d(net.time4j.d0.t0(), locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U();
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static c<net.time4j.d0> Q(net.time4j.format.e eVar, net.time4j.format.e eVar2, Locale locale, net.time4j.tz.k kVar) {
        d dVar = new d(net.time4j.d0.t0(), locale, (a) null);
        dVar.G(new d0(eVar, eVar2));
        return dVar.U().f(kVar);
    }

    public static <T> c<T> R(String str, a0 a0Var, Locale locale, net.time4j.engine.x<T> xVar) {
        d dVar = new d(xVar, locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U();
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static <T extends net.time4j.format.h> c<T> S(net.time4j.engine.z zVar, Locale locale, net.time4j.engine.x<T> xVar) {
        if (net.time4j.format.h.class.isAssignableFrom(xVar.D())) {
            d dVar = new d(xVar, locale, (a) null);
            dVar.G(new d0(zVar, zVar));
            return dVar.U();
        }
        if (xVar.equals(net.time4j.d0.t0())) {
            throw new UnsupportedOperationException("Timezone required, use 'ofMomentStyle()' instead.");
        }
        throw new UnsupportedOperationException("Localized format patterns not available: " + xVar);
    }

    public static c<m0> T(String str, a0 a0Var, Locale locale) {
        d dVar = new d(m0.B0(), locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U();
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static c<m0> U(net.time4j.format.e eVar, Locale locale) {
        d dVar = new d(m0.B0(), locale, (a) null);
        dVar.G(new d0(eVar, eVar));
        return dVar.U();
    }

    public static c<n0> V(String str, a0 a0Var, Locale locale) {
        d dVar = new d(n0.f0(), locale, (a) null);
        p(dVar, str, a0Var);
        try {
            return dVar.U();
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static c<n0> W(net.time4j.format.e eVar, net.time4j.format.e eVar2, Locale locale) {
        d dVar = new d(n0.f0(), locale, (a) null);
        dVar.G(new d0(eVar, eVar2));
        return dVar.U();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0157  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> T Y(c<?> cVar, net.time4j.engine.u<T> uVar, List<net.time4j.engine.s> list, CharSequence charSequence, w wVar, net.time4j.engine.d dVar, net.time4j.format.g gVar, boolean z10, boolean z11) {
        w wVar2;
        net.time4j.engine.d dVar2;
        net.time4j.engine.r<?> rVar;
        w wVar3;
        boolean zI;
        net.time4j.engine.r<?> rVarA;
        w wVar4;
        net.time4j.engine.r<?> rVar2;
        T tD;
        net.time4j.engine.r<?> rVarA0;
        w wVar5;
        int length = charSequence.length();
        if (wVar.f() >= length) {
            throw new IndexOutOfBoundsException("[" + wVar.f() + "]: " + charSequence.toString());
        }
        try {
        } catch (net.time4j.format.expert.a e10) {
            e = e10;
            wVar2 = wVar;
        }
        try {
        } catch (net.time4j.format.expert.a e11) {
            e = e11;
            dVar2 = dVar;
            rVar = null;
            wVar3 = wVar2;
            zI = wVar3.i();
            wVar4 = wVar3;
            rVarA = rVar;
            if (!zI) {
                wVar3.l(wVar3.f(), e.getMessage());
                wVar4 = wVar3;
                rVarA = rVar;
            }
            if (rVarA != null) {
            }
            return null;
        }
        if (!((c) cVar).f113604q || z10) {
            try {
                rVarA0 = cVar.a0(charSequence, wVar, dVar, z11, ((c) cVar).f113597j);
                wVar5 = wVar;
                dVar2 = dVar;
            } catch (net.time4j.format.expert.a e12) {
                e = e12;
                wVar2 = wVar;
                dVar2 = dVar;
                rVar = null;
                wVar3 = wVar2;
                zI = wVar3.i();
                wVar4 = wVar3;
                rVarA = rVar;
                if (!zI) {
                }
                if (rVarA != null) {
                }
                return null;
            }
            try {
                wVar5.n(rVarA0);
                rVarA = rVarA0;
                wVar4 = wVar5;
            } catch (net.time4j.format.expert.a e13) {
                e = e13;
                rVar = rVarA0;
                wVar3 = wVar5;
                zI = wVar3.i();
                wVar4 = wVar3;
                rVarA = rVar;
                if (!zI) {
                }
            }
            if (rVarA != null && !wVar4.i()) {
                if (!((c) cVar).f113592e.isEmpty()) {
                    Set<net.time4j.engine.q<?>> setB = null;
                    for (net.time4j.engine.q<?> qVar : ((c) cVar).f113592e.keySet()) {
                        if (!rVarA.o(qVar)) {
                            char cL = qVar.l();
                            boolean z12 = true;
                            if (cL != 0) {
                                if (setB == null) {
                                    setB = rVarA.B();
                                }
                                Iterator<net.time4j.engine.q<?>> it = setB.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (it.next().l() == cL) {
                                        z12 = false;
                                        break;
                                    }
                                }
                            }
                            if (z12) {
                                m0(rVarA, qVar, ((c) cVar).f113592e.get(qVar));
                            }
                        }
                    }
                }
                rVar2 = rVarA;
                try {
                    if (((c) cVar).f113596i) {
                        try {
                            Iterator<net.time4j.engine.s> it2 = list.iterator();
                            rVarA = rVarA;
                            while (true) {
                                rVar2 = rVarA;
                                if (it2.hasNext()) {
                                    rVarA = it2.next().a(rVarA, ((c) cVar).f113590c.h(), dVar2);
                                }
                            }
                            tD = uVar.d(rVar2, dVar2, gVar.a(), z10);
                            if (((c) cVar).f113593f != null && (tD instanceof net.time4j.engine.r)) {
                                tD = (T) ((c) cVar).f113593f.j((net.time4j.engine.r) net.time4j.engine.r.class.cast(tD), rVar2);
                            }
                            if (tD != null) {
                                return gVar.c() ? (T) r(rVar2, tD, charSequence, wVar4) : tD;
                            }
                            if (!z10) {
                                wVar4.l(length, F(rVar2) + B(rVar2));
                            }
                        } catch (RuntimeException e14) {
                            wVar4.l(length, e14.getMessage() + B(rVarA));
                            return null;
                        }
                    }
                    tD = uVar.d(rVar2, dVar2, gVar.a(), z10);
                    if (((c) cVar).f113593f != null) {
                        tD = (T) ((c) cVar).f113593f.j((net.time4j.engine.r) net.time4j.engine.r.class.cast(tD), rVar2);
                    }
                    if (tD != null) {
                    }
                } catch (RuntimeException e15) {
                    wVar4.l(length, e15.getMessage() + B(rVar2));
                }
            }
        } else {
            y yVar = new y();
            w wVar6 = wVar;
            ((c) cVar).f113591d.get(0).q(charSequence, wVar6, dVar, yVar, z11);
            if (!wVar6.i()) {
                try {
                    T t10 = (T) yVar.L();
                    if (t10 != null) {
                        return t10;
                    }
                } catch (ClassCastException unused) {
                }
                try {
                    wVar6.n(yVar);
                    dVar2 = dVar;
                    wVar4 = wVar6;
                    rVarA = yVar;
                } catch (net.time4j.format.expert.a e16) {
                    e = e16;
                    dVar2 = dVar;
                    wVar3 = wVar6;
                    rVar = yVar;
                    zI = wVar3.i();
                    wVar4 = wVar3;
                    rVarA = rVar;
                    if (!zI) {
                    }
                }
                if (rVarA != null) {
                    if (!((c) cVar).f113592e.isEmpty()) {
                    }
                    rVar2 = rVarA;
                    if (((c) cVar).f113596i) {
                    }
                    tD = uVar.d(rVar2, dVar2, gVar.a(), z10);
                    if (((c) cVar).f113593f != null) {
                    }
                    if (tD != null) {
                    }
                }
            }
        }
        return null;
    }

    private static <C> C Z(c<?> cVar, net.time4j.engine.x<C> xVar, int i10, CharSequence charSequence, w wVar, net.time4j.engine.d dVar, net.time4j.format.g gVar, boolean z10) {
        boolean z11;
        c<?> cVar2;
        net.time4j.engine.x<C> xVar2;
        CharSequence charSequence2;
        w wVar2;
        net.time4j.format.g gVar2;
        boolean z12;
        net.time4j.engine.x<?> xVar3;
        C cD;
        net.time4j.engine.x<?> xVarA = xVar.a();
        if (xVarA == null || xVar == (xVar3 = ((c) cVar).f113602o)) {
            List<net.time4j.engine.s> listK = xVar.K();
            if (i10 > 0) {
                z11 = true;
                xVar2 = xVar;
                charSequence2 = charSequence;
                wVar2 = wVar;
                gVar2 = gVar;
                z12 = z10;
                cVar2 = cVar;
            } else {
                z11 = false;
                cVar2 = cVar;
                xVar2 = xVar;
                charSequence2 = charSequence;
                wVar2 = wVar;
                gVar2 = gVar;
                z12 = z10;
            }
            return (C) Y(cVar2, xVar2, listK, charSequence2, wVar2, dVar, gVar2, z11, z12);
        }
        Object objY = xVarA == xVar3 ? Y(cVar, xVarA, xVarA.K(), charSequence, wVar, dVar, gVar, true, z10) : Z(cVar, xVarA, i10 + 1, charSequence, wVar, dVar, gVar, z10);
        if (!wVar.i()) {
            if (objY == null) {
                net.time4j.engine.r<?> rVarG = wVar.g();
                wVar.l(charSequence.length(), F(rVarG) + B(rVarG));
                return null;
            }
            net.time4j.engine.r<?> rVarH = wVar.h();
            try {
                if (xVarA instanceof net.time4j.engine.j0) {
                    p0(rVarH, ((net.time4j.engine.j0) net.time4j.engine.j0.class.cast(xVarA)).e0(), objY);
                    cD = xVar.d(rVarH, dVar, gVar.a(), false);
                } else {
                    if (!(xVar instanceof net.time4j.engine.g)) {
                        throw new IllegalStateException("Unsupported chronology or preparser: " + xVar);
                    }
                    cD = xVar.d((net.time4j.engine.r) net.time4j.engine.r.class.cast(objY), net.time4j.format.a.f(), false, false);
                }
                if (cD != null) {
                    return gVar.c() ? (C) r(rVarH, cD, charSequence, wVar) : cD;
                }
                if (!wVar.i()) {
                    wVar.l(charSequence.length(), F(rVarH) + B(rVarH));
                }
            } catch (RuntimeException e10) {
                wVar.l(charSequence.length(), e10.getMessage() + B(rVarH));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private net.time4j.engine.r<?> a0(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, boolean z10, int i10) {
        LinkedList linkedList;
        z zVar;
        z zVar2;
        int i11;
        net.time4j.engine.q<?> qVarA;
        z zVar3 = new z(i10, this.f113599l);
        zVar3.k0(wVar.f());
        if (this.f113594g) {
            LinkedList linkedList2 = new LinkedList();
            linkedList2.push(zVar3);
            linkedList = linkedList2;
        } else {
            linkedList = null;
        }
        int size = this.f113591d.size();
        int iB = 0;
        int i12 = 0;
        int iU = 0;
        while (iU < size) {
            j jVar = this.f113591d.get(iU);
            if (linkedList == null) {
                zVar2 = zVar3;
                zVar = zVar2;
            } else {
                iB = jVar.b();
                int i13 = iB;
                while (i13 > i12) {
                    zVar3 = new z(i10 >>> 1, this.f113599l);
                    zVar3.k0(wVar.f());
                    linkedList.push(zVar3);
                    i13--;
                }
                while (i13 < i12) {
                    zVar3 = (z) linkedList.pop();
                    ((z) linkedList.peek()).d0(zVar3);
                    i13++;
                }
                zVar = zVar3;
                zVar2 = (z) linkedList.peek();
            }
            int i14 = iB;
            wVar.b();
            jVar.q(charSequence, wVar, dVar, zVar2, z10);
            if (wVar.j() && (qVarA = jVar.d().a()) != null && this.f113592e.containsKey(qVarA)) {
                zVar2.N(qVarA, this.f113592e.get(qVarA));
                zVar2.J(p0.ERROR_MESSAGE, null);
                wVar.a();
                wVar.b();
            }
            if (wVar.i()) {
                int iF = jVar.f();
                if (jVar.i()) {
                    i11 = iU;
                    if (i11 <= iU) {
                    }
                    if (linkedList != null) {
                    }
                    wVar.a();
                    wVar.m(zVar.X());
                    zVar.i0();
                    if (linkedList != null) {
                    }
                    iU = i11;
                } else {
                    i11 = iU + 1;
                    while (i11 < size) {
                        j jVar2 = this.f113591d.get(i11);
                        if (jVar2.i() && jVar2.f() == iF) {
                            break;
                        }
                        i11++;
                    }
                    i11 = iU;
                    if (i11 <= iU || jVar.i()) {
                        if (linkedList != null) {
                            zVar = (z) linkedList.pop();
                        }
                        wVar.a();
                        wVar.m(zVar.X());
                        zVar.i0();
                        if (linkedList != null) {
                            linkedList.push(zVar);
                        }
                        iU = i11;
                    } else {
                        if (i14 == 0) {
                            if (linkedList != null) {
                                zVar = (z) linkedList.peek();
                            }
                            zVar.j0();
                            return zVar;
                        }
                        int iB2 = jVar.b();
                        int i15 = i11;
                        for (int i16 = iU + 1; i16 < size && this.f113591d.get(i16).b() > iB2; i16++) {
                            i15 = i16;
                        }
                        int i17 = size - 1;
                        while (true) {
                            if (i17 <= i15) {
                                break;
                            }
                            if (this.f113591d.get(i17).f() == iF) {
                                i15 = i17;
                                break;
                            }
                            i17--;
                        }
                        i14--;
                        zVar3 = (z) linkedList.pop();
                        wVar.a();
                        wVar.m(zVar3.X());
                        iU = i15;
                    }
                }
                iU++;
                iB = i14;
                i12 = iB;
            } else if (jVar.i()) {
                iU = jVar.u();
            }
            zVar3 = zVar;
            iU++;
            iB = i14;
            i12 = iB;
        }
        while (iB > 0) {
            zVar3 = (z) linkedList.pop();
            ((z) linkedList.peek()).d0(zVar3);
            iB--;
        }
        if (linkedList != null) {
            zVar3 = (z) linkedList.peek();
        }
        zVar3.j0();
        return zVar3;
    }

    private static c<net.time4j.d0> g0() {
        d dVarI0 = i0(net.time4j.d0.class, Locale.ENGLISH);
        h0(dVarI0);
        dVarI0.R(net.time4j.format.e.MEDIUM, false, Arrays.asList("GMT", "UT", "Z"));
        dVarI0.j0();
        h0(dVarI0);
        HashMap map = new HashMap();
        net.time4j.tz.f fVar = net.time4j.tz.f.BEHIND_UTC;
        map.put("EST", net.time4j.tz.p.q(fVar, 5));
        map.put("EDT", net.time4j.tz.p.r(fVar, 4, 0));
        map.put("CST", net.time4j.tz.p.r(fVar, 6, 0));
        map.put("CDT", net.time4j.tz.p.r(fVar, 5, 0));
        map.put("MST", net.time4j.tz.p.r(fVar, 7, 0));
        map.put("MDT", net.time4j.tz.p.r(fVar, 6, 0));
        map.put("PST", net.time4j.tz.p.r(fVar, 8, 0));
        map.put("PDT", net.time4j.tz.p.r(fVar, 7, 0));
        dVarI0.G(new net.time4j.format.expert.f(f0.TIMEZONE_OFFSET, new a(), new b(map)));
        return dVarI0.U().f(net.time4j.tz.p.f114398k);
    }

    private static void h0(d<net.time4j.d0> dVar) {
        dVar.r0(null);
        net.time4j.engine.c<net.time4j.format.x> cVar = net.time4j.format.a.f113525g;
        net.time4j.format.x xVar = net.time4j.format.x.ABBREVIATED;
        dVar.u0(cVar, xVar);
        dVar.K(net.time4j.l0.f114073w);
        dVar.a0();
        dVar.t(", ");
        dVar.a0();
        dVar.p(net.time4j.l0.f114072v, 1, 2);
        dVar.r(' ');
        dVar.u0(cVar, xVar);
        dVar.K(net.time4j.l0.f114070t);
        dVar.a0();
        dVar.r(' ');
        dVar.l(net.time4j.l0.f114067q, 4);
        dVar.r(' ');
        dVar.l(m0.f114117x, 2);
        dVar.r(':');
        dVar.l(m0.f114119z, 2);
        dVar.r0(null);
        dVar.r(':');
        dVar.l(m0.B, 2);
        dVar.a0();
        dVar.r(' ');
    }

    public static <T extends net.time4j.engine.r<T>> d<T> i0(Class<T> cls, Locale locale) {
        if (cls == null) {
            throw new NullPointerException("Missing chronological type.");
        }
        net.time4j.engine.x xVarW = net.time4j.engine.x.W(cls);
        if (xVarW != null) {
            return new d<>(xVarW, locale, (a) null);
        }
        throw new IllegalArgumentException(o1.a("Not formattable: ", cls));
    }

    public static <T> d<T> j0(net.time4j.engine.x<T> xVar, Locale locale) {
        return new d<>(xVar, locale, (a) null);
    }

    public static <C extends net.time4j.engine.m<C>> d<net.time4j.d0> k0(Locale locale, net.time4j.engine.k<C> kVar) {
        if (kVar != null) {
            return new d<>(net.time4j.d0.t0(), locale, kVar, null);
        }
        throw new NullPointerException("Missing override calendar.");
    }

    public static <C extends net.time4j.engine.n<?, C>> d<net.time4j.d0> l0(Locale locale, net.time4j.engine.x<C> xVar) {
        if (xVar != null) {
            return new d<>(net.time4j.d0.t0(), locale, xVar, null);
        }
        throw new NullPointerException("Missing override calendar.");
    }

    private static <V> void m0(net.time4j.engine.r<?> rVar, net.time4j.engine.q<V> qVar, Object obj) {
        rVar.J(qVar, qVar.getType().cast(obj));
    }

    private static String n0(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        if (length - i10 <= 10) {
            return charSequence.subSequence(i10, length).toString();
        }
        return charSequence.subSequence(i10, i10 + 10).toString() + "...";
    }

    static Object o(Object obj) {
        return obj;
    }

    private static <T> void p(d<T> dVar, String str, a0 a0Var) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\'') {
                int i11 = i10 + 1;
                boolean z10 = str.charAt(i11) == 'Z';
                while (i11 < length) {
                    if (str.charAt(i11) == '\'') {
                        int i12 = i11 + 1;
                        if (i12 >= length || str.charAt(i12) != '\'') {
                            if (z10 && i11 == i10 + 2 && d.g0(((d) dVar).f113608a)) {
                                throw new IllegalArgumentException("Z-literal (=UTC+00) should not be escaped: ".concat(str));
                            }
                            i10 = i11;
                        } else {
                            i11 = i12;
                        }
                    }
                    i11++;
                }
                i10 = i11;
            } else {
                sb2.append(cCharAt);
            }
            i10++;
        }
        String string = sb2.toString();
        int i13 = C1237c.f113606a[a0Var.ordinal()];
        if (i13 == 1 || i13 == 2 || i13 == 3 || i13 == 4) {
            if ((string.contains("h") || string.contains("K")) && !string.contains("a") && !string.contains("b") && !string.contains("B")) {
                throw new IllegalArgumentException("12-hour-clock requires am/pm-marker or dayperiod: ".concat(str));
            }
            if (string.contains("Y") && ((string.contains("M") || string.contains("L")) && !string.contains("w"))) {
                throw new IllegalArgumentException("Y as week-based-year requires a week-date-format: ".concat(str));
            }
            if (string.contains("D") && ((string.contains("M") || string.contains("L")) && !string.contains("d"))) {
                throw new IllegalArgumentException("D is the day of year but not the day of month: ".concat(str));
            }
        }
        dVar.F(str, a0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void p0(net.time4j.engine.r<?> rVar, net.time4j.engine.q<T> qVar, Object obj) {
        rVar.J(qVar, qVar.getType().cast(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T q(Object obj) {
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> T r(net.time4j.engine.r<?> rVar, T t10, CharSequence charSequence, w wVar) {
        net.time4j.engine.m0 m0VarQ;
        Object objV;
        boolean zEquals;
        if (t10 instanceof net.time4j.base.f) {
            net.time4j.base.f fVar = (net.time4j.base.f) net.time4j.base.f.class.cast(t10);
            f0 f0Var = f0.TIMEZONE_ID;
            if (rVar.o(f0Var)) {
                f0 f0Var2 = f0.TIMEZONE_OFFSET;
                if (rVar.o(f0Var2)) {
                    net.time4j.tz.k kVar = (net.time4j.tz.k) rVar.v(f0Var);
                    net.time4j.tz.k kVar2 = (net.time4j.tz.k) rVar.v(f0Var2);
                    if (!net.time4j.tz.l.c0(kVar).I(fVar).equals(kVar2)) {
                        wVar.l(charSequence.length(), "Ambivalent offset information: " + kVar + " versus " + kVar2);
                        return null;
                    }
                }
            }
            net.time4j.engine.c0 c0Var = net.time4j.engine.c0.DAYLIGHT_SAVING;
            if (rVar.o(c0Var)) {
                try {
                    boolean zT = net.time4j.tz.l.c0(rVar.x()).T(fVar);
                    if (zT != ((Boolean) rVar.v(c0Var)).booleanValue()) {
                        StringBuilder sb2 = new StringBuilder(256);
                        sb2.append("Conflict found: Parsed entity is ");
                        if (!zT) {
                            sb2.append("not ");
                        }
                        sb2.append("daylight-saving, but timezone name has not the appropriate form in {");
                        sb2.append(charSequence.toString());
                        sb2.append("}.");
                        wVar.l(charSequence.length(), sb2.toString());
                        return null;
                    }
                } catch (IllegalArgumentException e10) {
                    StringBuilder sbA = androidx.fragment.app.a.a(256, "Unable to check timezone name: ");
                    sbA.append(e10.getMessage());
                    wVar.l(charSequence.length(), sbA.toString());
                    return null;
                }
            }
            return t10;
        }
        if (t10 instanceof net.time4j.engine.p) {
            net.time4j.engine.p pVarC1 = (net.time4j.engine.p) t10;
            if ((t10 instanceof n0) && ((n0) n0.class.cast(t10)).b() == 0) {
                if (rVar.s(m0.f114118y) != 24) {
                    c1 c1Var = m0.f114112s;
                    if (!rVar.o(c1Var) || ((m0) rVar.v(c1Var)).b() != 24) {
                    }
                    while (r2.hasNext()) {
                    }
                }
                m0VarQ = ((n0) n0.class.cast(t10)).K0().Q(1L, net.time4j.h.DAYS);
                while (r2.hasNext()) {
                }
            } else {
                m0VarQ = null;
                for (net.time4j.engine.q<?> qVar : rVar.B()) {
                    net.time4j.q0<Integer, m0> q0Var = m0.B;
                    if (qVar != q0Var || rVar.s(q0Var) != 60) {
                        if (m0VarQ != null) {
                            if (qVar.s0()) {
                                pVarC1 = m0VarQ;
                            } else if (qVar.Z0()) {
                                pVarC1 = m0.c1();
                            }
                        }
                        if (pVarC1.o(qVar)) {
                            if (qVar.getType() == Integer.class) {
                                int iS = rVar.s(qVar);
                                if (pVarC1.s(qVar) != iS) {
                                    objV = Integer.valueOf(iS);
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                    objV = null;
                                }
                            } else {
                                objV = rVar.v(qVar);
                                zEquals = pVarC1.v(qVar).equals(objV);
                            }
                            if (!zEquals) {
                                StringBuilder sbA2 = androidx.fragment.app.a.a(256, "Conflict found: Text {");
                                sbA2.append(charSequence.toString());
                                sbA2.append("} with element ");
                                sbA2.append(qVar.name());
                                sbA2.append(" {");
                                sbA2.append(objV);
                                sbA2.append("}, but parsed entity has element value {");
                                sbA2.append(pVarC1.v(qVar));
                                sbA2.append("}.");
                                wVar.l(charSequence.length(), sbA2.toString());
                                return null;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static net.time4j.engine.x<?> s(net.time4j.engine.x<?> xVar, net.time4j.engine.x<?> xVar2, net.time4j.engine.q<?> qVar) {
        if (xVar.V(qVar)) {
            return xVar;
        }
        if (xVar2 == null) {
            do {
                xVar = xVar.a();
                if (xVar != null) {
                }
            } while (!xVar.V(qVar));
            return xVar;
        }
        if (qVar.s0() && xVar2.V(qVar)) {
            return xVar2;
        }
        if (qVar.Z0() && m0.B0().V(qVar)) {
            return m0.B0();
        }
        throw new IllegalArgumentException(net.time4j.g0.a(qVar, new StringBuilder("Unsupported element: ")));
    }

    private net.time4j.engine.p t(T t10, net.time4j.engine.d dVar) {
        net.time4j.u uVarI1;
        e<?> eVar = this.f113589b;
        if (eVar == null) {
            return this.f113588a.h(t10, dVar);
        }
        try {
            Class<?> clsD = eVar.e().D();
            net.time4j.engine.g0 g0Var = (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, this.f113589b.p());
            net.time4j.d0 d0Var = (net.time4j.d0) net.time4j.d0.class.cast(t10);
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.a(net.time4j.format.a.f113522d);
            String str = "";
            if (net.time4j.engine.m.class.isAssignableFrom(clsD)) {
                net.time4j.engine.k kVar2 = (net.time4j.engine.k) this.f113589b.e();
                str = (String) dVar.a(net.time4j.format.a.f113538t);
                uVarI1 = d0Var.h1(kVar2, str, kVar, g0Var);
            } else {
                if (!net.time4j.engine.n.class.isAssignableFrom(clsD)) {
                    throw new IllegalStateException("Unexpected calendar override: " + clsD);
                }
                uVarI1 = d0Var.i1(this.f113589b.e(), kVar, g0Var);
            }
            return new g(uVarI1, str, kVar, null);
        } catch (ClassCastException e10) {
            throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Not formattable: ", t10), e10);
        } catch (NoSuchElementException e11) {
            throw new IllegalArgumentException(e11.getMessage(), e11);
        }
    }

    private String v(net.time4j.engine.p pVar) {
        StringBuilder sb2 = new StringBuilder(this.f113591d.size() * 8);
        try {
            f0(pVar, sb2, this.f113590c, false);
            return sb2.toString();
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private List<j> w(List<j> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().s(this));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public c<T> A0(net.time4j.tz.l lVar) {
        if (lVar == null) {
            throw new NullPointerException("Missing timezone id.");
        }
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.m(lVar.G());
        return new c<>(this, this.f113590c.l(bVar.a()).m(net.time4j.format.a.f113523e, lVar.O()), (net.time4j.history.d) null);
    }

    public c<T> B0() {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.f(net.time4j.history.internal.a.f113944b, true);
        bVar.f(net.time4j.history.internal.a.f113945c, false);
        return new c<>(this, bVar.a());
    }

    public Locale C() {
        return this.f113590c.h();
    }

    public c<T> C0(String str) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.h(str);
        return new c<>(this, bVar.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String D() {
        String strH;
        if (J()) {
            i<?> iVarD = this.f113591d.get(0).d();
            strH = iVarD instanceof d0 ? ((d0) d0.class.cast(iVarD)).h() : "";
        }
        return E(strH);
    }

    public c<T> D0(q0 q0Var) {
        return C0(q0Var.t());
    }

    public <V> c<T> E0(net.time4j.engine.q<V> qVar, V v10) {
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        HashMap map = new HashMap();
        map.put(qVar, v10);
        return new c<>(this, map);
    }

    public c<T> F0(net.time4j.l0 l0Var) {
        return z0(net.time4j.history.d.G(l0Var));
    }

    public c<T> G0() {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.f(net.time4j.history.internal.a.f113944b, false);
        bVar.f(net.time4j.history.internal.a.f113945c, true);
        return new c<>(this, bVar.a());
    }

    public c<T> H0() {
        return A0(net.time4j.tz.l.e0());
    }

    @Override // net.time4j.format.t
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public c<T> h(String str) {
        return A0(net.time4j.tz.l.Z(str));
    }

    boolean J() {
        return this.f113603p == 1 && !this.f113594g;
    }

    @Override // net.time4j.format.t
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public c<T> f(net.time4j.tz.k kVar) {
        return A0(net.time4j.tz.l.c0(kVar));
    }

    boolean K() {
        return this.f113600m;
    }

    public T X(CharSequence charSequence, w wVar) {
        if (!this.f113601n) {
            return g(charSequence, wVar, this.f113590c);
        }
        net.time4j.engine.x<T> xVar = this.f113588a;
        return (T) Y(this, xVar, xVar.K(), charSequence, wVar, this.f113590c, this.f113598k, false, true);
    }

    @Override // net.time4j.format.t
    public String b(T t10) {
        return v(t(t10, this.f113590c));
    }

    public net.time4j.engine.r<?> b0(CharSequence charSequence, int i10) {
        c<T> cVar;
        if (i10 >= charSequence.length()) {
            return new z(0, false);
        }
        w wVar = new w(i10);
        net.time4j.engine.r<?> rVarA0 = null;
        try {
            cVar = this;
            try {
                rVarA0 = cVar.a0(charSequence, wVar, this.f113590c, true, this.f113597j);
                wVar.n(rVarA0);
            } catch (net.time4j.format.expert.a e10) {
                e = e10;
                net.time4j.format.expert.a aVar = e;
                if (!wVar.i()) {
                    wVar.l(wVar.f(), aVar.getMessage());
                }
            }
        } catch (net.time4j.format.expert.a e11) {
            e = e11;
            cVar = this;
        }
        if (rVarA0 == null || wVar.i()) {
            return new z(0, false);
        }
        for (net.time4j.engine.q<?> qVar : cVar.f113592e.keySet()) {
            if (!rVarA0.o(qVar)) {
                m0(rVarA0, qVar, cVar.f113592e.get(qVar));
            }
        }
        return rVarA0;
    }

    @Override // net.time4j.format.t
    public net.time4j.engine.d c() {
        return this.f113590c;
    }

    public net.time4j.engine.r<?> c0(String str) {
        return b0(str, 0);
    }

    @Override // net.time4j.format.t
    public T d(CharSequence charSequence, net.time4j.format.r rVar) throws ParseException {
        w wVar = new w(0);
        T tX = X(charSequence, wVar);
        rVar.a(wVar.g());
        if (wVar.i()) {
            throw new ParseException(wVar.d(), wVar.c());
        }
        if (tX != null) {
            return tX;
        }
        throw new ParseException("Cannot parse: \"" + ((Object) charSequence) + "\"", 0);
    }

    public Set<h> d0(T t10, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        return f0(t(t10, dVar), appendable, dVar, true);
    }

    @Override // net.time4j.format.t
    public net.time4j.format.t e(net.time4j.format.g gVar) {
        return u0(net.time4j.format.a.f113524f, gVar);
    }

    public Set<h> e0(T t10, StringBuilder sb2) {
        try {
            return f0(t(t10, this.f113590c), sb2, this.f113590c, true);
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f113588a.equals(cVar.f113588a) && I(this.f113589b, cVar.f113589b) && this.f113590c.equals(cVar.f113590c) && this.f113592e.equals(cVar.f113592e) && this.f113591d.equals(cVar.f113591d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Set<h> f0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, boolean z10) throws IOException {
        LinkedList linkedList;
        Throwable th;
        int iR;
        int i10;
        Appendable appendable2 = appendable;
        if (appendable2 == null) {
            throw new NullPointerException("Missing text result buffer.");
        }
        int size = this.f113591d.size();
        int i11 = 0;
        net.time4j.engine.d dVar2 = dVar;
        boolean z11 = dVar2 == this.f113590c;
        Set<h> linkedHashSet = z10 ? new LinkedHashSet(size) : null;
        if (this.f113595h) {
            LinkedList linkedList2 = new LinkedList();
            linkedList2.push(new StringBuilder(size << 2));
            if (z10) {
                LinkedList linkedList3 = new LinkedList();
                linkedList3.push(linkedHashSet);
                linkedList = linkedList3;
            } else {
                linkedList = null;
            }
            int iU = 0;
            while (iU < size) {
                j jVar = this.f113591d.get(iU);
                int iB = jVar.b();
                int i12 = iB;
                while (i12 > i11) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append((CharSequence) linkedList2.peek());
                    linkedList2.push(sb2);
                    if (z10) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        linkedHashSet2.addAll((Collection) linkedList.peek());
                        linkedList.push(linkedHashSet2);
                        linkedHashSet = linkedHashSet2;
                    }
                    i12--;
                }
                while (i12 < i11) {
                    StringBuilder sb3 = (StringBuilder) linkedList2.pop();
                    linkedList2.pop();
                    linkedList2.push(sb3);
                    if (z10) {
                        Set<h> set = (Set) linkedList.pop();
                        linkedList.pop();
                        linkedList.push(set);
                        linkedHashSet = set;
                    }
                    i12++;
                }
                StringBuilder sb4 = (StringBuilder) linkedList2.peek();
                if (z10) {
                    linkedHashSet = (Set) linkedList.peek();
                }
                try {
                    iR = jVar.r(pVar, sb4, dVar2, linkedHashSet, z11);
                    th = null;
                } catch (IllegalArgumentException | ChronoException e10) {
                    th = e10;
                    iR = -1;
                }
                if (iR == -1) {
                    int iF = jVar.f();
                    if (jVar.i()) {
                        i10 = iU;
                        if (i10 > iU) {
                        }
                        linkedList2.pop();
                        StringBuilder sb5 = new StringBuilder();
                        if (!linkedList2.isEmpty()) {
                        }
                        linkedList2.push(sb5);
                        if (z10) {
                        }
                        iU = i10;
                    } else {
                        i10 = iU + 1;
                        while (i10 < size) {
                            j jVar2 = this.f113591d.get(i10);
                            if (jVar2.i() && jVar2.f() == iF) {
                                break;
                            }
                            i10++;
                        }
                        i10 = iU;
                        if (i10 > iU && !jVar.i()) {
                            if (th == null) {
                                throw new IllegalArgumentException("Not formattable: " + pVar);
                            }
                            throw new IllegalArgumentException("Not formattable: " + pVar, th);
                        }
                        linkedList2.pop();
                        StringBuilder sb52 = new StringBuilder();
                        if (!linkedList2.isEmpty()) {
                            sb52.append((CharSequence) linkedList2.peek());
                        }
                        linkedList2.push(sb52);
                        if (z10) {
                            linkedList.pop();
                            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                            if (!linkedList.isEmpty()) {
                                linkedHashSet3.addAll((Collection) linkedList.peek());
                            }
                            linkedList.push(linkedHashSet3);
                        }
                        iU = i10;
                    }
                } else if (jVar.i()) {
                    iU = jVar.u();
                }
                iU++;
                dVar2 = dVar;
                i11 = iB;
            }
            StringBuilder sb6 = (StringBuilder) linkedList2.peek();
            linkedList2.clear();
            appendable2.append(sb6);
            if (z10) {
                Set<h> set2 = (Set) linkedList.peek();
                linkedList.clear();
                linkedHashSet = set2;
            }
        } else {
            int iU2 = 0;
            while (iU2 < size) {
                try {
                    j jVar3 = this.f113591d.get(iU2);
                    jVar3.r(pVar, appendable2, dVar, linkedHashSet, z11);
                    if (jVar3.i()) {
                        iU2 = jVar3.u();
                    }
                    iU2++;
                    appendable2 = appendable;
                } catch (ChronoException e11) {
                    throw new IllegalArgumentException("Not formattable: " + pVar, e11);
                }
            }
        }
        if (z10) {
            return Collections.unmodifiableSet(linkedHashSet);
        }
        return null;
    }

    @Override // net.time4j.format.expert.d
    public T g(CharSequence charSequence, w wVar, net.time4j.engine.d dVar) {
        boolean z10;
        net.time4j.engine.d dVar2;
        net.time4j.format.g gVar;
        net.time4j.tz.k kVarX;
        T t10;
        net.time4j.format.g gVar2 = this.f113598k;
        net.time4j.format.expert.b bVar = this.f113590c;
        if (dVar != bVar) {
            r rVar = new r(dVar, bVar);
            z10 = false;
            dVar2 = rVar;
            gVar = (net.time4j.format.g) rVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        } else {
            z10 = true;
            dVar2 = dVar;
            gVar = gVar2;
        }
        boolean z11 = z10;
        e<?> eVar = this.f113589b;
        if (eVar == null) {
            return (T) Z(this, this.f113588a, 0, charSequence, wVar, dVar2, gVar, z11);
        }
        List<net.time4j.engine.s> listF = eVar.f();
        e<?> eVar2 = this.f113589b;
        net.time4j.u uVar = (net.time4j.u) Y(this, eVar2, listF, charSequence, wVar, dVar2, gVar, true, z11);
        if (wVar.i()) {
            return null;
        }
        net.time4j.engine.r<?> rVarH = wVar.h();
        if (rVarH.f()) {
            kVarX = rVarH.x();
        } else {
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            kVarX = dVar2.c(cVar) ? (net.time4j.tz.k) dVar2.a(cVar) : null;
        }
        if (kVarX != null) {
            net.time4j.engine.g0 g0Var = (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, eVar2.p());
            net.time4j.engine.c0 c0Var = net.time4j.engine.c0.DAYLIGHT_SAVING;
            if (rVarH.o(c0Var)) {
                t10 = (T) uVar.b(net.time4j.tz.l.c0(kVarX).h0(((net.time4j.tz.o) dVar2.b(net.time4j.format.a.f113523e, net.time4j.tz.l.f114306d)).c(((Boolean) rVarH.v(c0Var)).booleanValue() ? net.time4j.tz.g.EARLIER_OFFSET : net.time4j.tz.g.LATER_OFFSET)), g0Var);
            } else {
                net.time4j.engine.c<net.time4j.tz.o> cVar2 = net.time4j.format.a.f113523e;
                t10 = dVar2.c(cVar2) ? (T) uVar.b(net.time4j.tz.l.c0(kVarX).h0((net.time4j.tz.o) dVar2.a(cVar2)), g0Var) : (T) uVar.b(net.time4j.tz.l.c0(kVarX), g0Var);
            }
        } else {
            t10 = null;
        }
        if (t10 == null) {
            wVar.l(charSequence.length(), "Missing timezone or offset.");
            return null;
        }
        rVarH.J(net.time4j.d0.t0().e0(), t10);
        if (gVar.c()) {
            r(rVarH, t10, charSequence, wVar);
        }
        return t10;
    }

    public int hashCode() {
        return (this.f113591d.hashCode() * 37) + (this.f113590c.hashCode() * 31) + (this.f113588a.hashCode() * 7);
    }

    @Override // net.time4j.format.t
    public String i(T t10) {
        return b(t10);
    }

    @Override // net.time4j.format.t
    public T j(CharSequence charSequence) throws ParseException {
        w wVar = new w(0);
        T tX = X(charSequence, wVar);
        if (tX == null) {
            throw new ParseException(wVar.d(), wVar.c());
        }
        int iF = wVar.f();
        if (this.f113600m || iF >= charSequence.length()) {
            return tX;
        }
        throw new ParseException("Unparsed trailing characters: " + n0(iF, charSequence), iF);
    }

    @Override // net.time4j.format.expert.e
    public <R> R k(T t10, Appendable appendable, net.time4j.engine.d dVar, net.time4j.engine.t<net.time4j.engine.p, R> tVar) throws IOException {
        net.time4j.engine.p pVarT = t(t10, dVar);
        f0(pVarT, appendable, dVar, false);
        return tVar.apply(pVarT);
    }

    public Format o0() {
        return new f(this);
    }

    @Override // net.time4j.format.t
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public c<T> a(Locale locale) {
        return locale.equals(this.f113590c.h()) ? this : new c<>(this, this.f113590c.n(locale), (net.time4j.history.d) null);
    }

    c<T> r0(Map<net.time4j.engine.q<?>, Object> map, net.time4j.format.expert.b bVar) {
        net.time4j.format.expert.b bVarK = net.time4j.format.expert.b.k(bVar, this.f113590c);
        return new c<>(new c(this, map), bVarK, (net.time4j.history.d) bVarK.b(net.time4j.history.internal.a.f113943a, null));
    }

    public c<T> s0(net.time4j.engine.c<Character> cVar, char c10) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.c(cVar, c10);
        return new c<>(this, bVar.a());
    }

    public c<T> t0(net.time4j.engine.c<Integer> cVar, int i10) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.d(cVar, i10);
        return new c<>(this, bVar.a());
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(256, "net.time4j.format.ChronoFormatter[chronology=");
        sbA.append(this.f113588a.D().getName());
        if (this.f113589b != null) {
            sbA.append(", override=");
            sbA.append(this.f113589b);
        }
        sbA.append(", default-attributes=");
        sbA.append(this.f113590c);
        sbA.append(", default-values=");
        sbA.append(this.f113592e);
        sbA.append(", processors=");
        boolean z10 = true;
        for (j jVar : this.f113591d) {
            if (z10) {
                sbA.append('{');
                z10 = false;
            } else {
                sbA.append('|');
            }
            sbA.append(jVar);
        }
        sbA.append("}]");
        return sbA.toString();
    }

    public String u(net.time4j.u<?> uVar) {
        return v(uVar);
    }

    public <A extends Enum<A>> c<T> u0(net.time4j.engine.c<A> cVar, A a10) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.e(cVar, a10);
        return new c<>(this, bVar.a());
    }

    public c<T> v0(net.time4j.engine.c<Boolean> cVar, boolean z10) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.f(cVar, z10);
        return new c<>(this, bVar.a());
    }

    public c<T> w0(net.time4j.engine.g0 g0Var) {
        if (g0Var != null) {
            return new c<>(this, this.f113590c.m(net.time4j.format.a.f113539u, g0Var), (net.time4j.history.d) null);
        }
        throw new NullPointerException("Missing start of day.");
    }

    net.time4j.format.expert.b x() {
        return this.f113590c;
    }

    public c<T> x0(net.time4j.format.a aVar) {
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.g(aVar);
        return new c<>(this, bVar.a());
    }

    public net.time4j.engine.x<T> y() {
        return this.f113588a;
    }

    public c<T> y0(net.time4j.format.g gVar) {
        return u0(net.time4j.format.a.f113524f, gVar);
    }

    Map<net.time4j.engine.q<?>, Object> z() {
        return this.f113592e;
    }

    public c<T> z0(net.time4j.history.d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Missing calendar history.");
        }
        a.b bVar = new a.b();
        bVar.g(this.f113590c.e());
        bVar.h(dVar.t());
        return new c<>(this, this.f113590c.m(net.time4j.history.internal.a.f113943a, dVar).l(bVar.a()), dVar);
    }

    private c(net.time4j.engine.x<T> xVar, net.time4j.engine.x<?> xVar2, Locale locale, List<j> list, Map<net.time4j.engine.q<?>, Object> map, net.time4j.format.a aVar, net.time4j.engine.x<?> xVar3) {
        if (xVar == null) {
            throw new NullPointerException("Missing chronology.");
        }
        if (list.isEmpty()) {
            throw new IllegalStateException("No format processors defined.");
        }
        this.f113588a = xVar;
        this.f113589b = e.i(xVar2);
        this.f113602o = xVar3;
        net.time4j.format.expert.b bVarD = net.time4j.format.expert.b.d(xVar2 == null ? xVar : xVar2, aVar, locale);
        this.f113590c = bVarD;
        this.f113598k = (net.time4j.format.g) bVarD.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        this.f113592e = Collections.unmodifiableMap(map);
        k kVar = null;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = false;
        boolean zL = false;
        int i10 = 0;
        for (j jVar : list) {
            z12 = jVar.i() ? true : z12;
            if (kVar == null && (jVar.d() instanceof k)) {
                kVar = (k) k.class.cast(jVar.d());
            }
            if (!z11 && jVar.b() > 0) {
                z11 = true;
            }
            net.time4j.engine.q<?> qVarA = jVar.d().a();
            if (qVarA != null) {
                i10++;
                if (z10 && !z.Y(qVarA)) {
                    z10 = false;
                }
                if (!zL) {
                    zL = L(xVar, xVar2, qVarA);
                }
            }
        }
        this.f113593f = kVar;
        this.f113594g = z11;
        this.f113595h = z12;
        this.f113596i = zL;
        this.f113597j = i10;
        this.f113599l = z10;
        this.f113600m = ((Boolean) this.f113590c.b(net.time4j.format.a.f113536r, Boolean.FALSE)).booleanValue();
        this.f113601n = H();
        this.f113603p = list.size();
        this.f113591d = w(list);
        this.f113604q = G();
    }

    private c(c<T> cVar, net.time4j.format.a aVar) {
        this(cVar, cVar.f113590c.l(aVar), (net.time4j.history.d) null);
    }

    private c(c<T> cVar, net.time4j.format.expert.b bVar) {
        this(cVar, bVar, (net.time4j.history.d) null);
    }

    c(c cVar, net.time4j.format.expert.b bVar, a aVar) {
        this(cVar, bVar, (net.time4j.history.d) null);
    }

    private c(c<T> cVar, net.time4j.format.expert.b bVar, net.time4j.history.d dVar) {
        net.time4j.engine.q<Integer> qVarC;
        if (bVar != null) {
            this.f113588a = cVar.f113588a;
            this.f113589b = cVar.f113589b;
            this.f113602o = cVar.f113602o;
            this.f113590c = bVar;
            this.f113598k = (net.time4j.format.g) bVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
            this.f113592e = Collections.unmodifiableMap(new t(cVar.f113592e));
            this.f113593f = cVar.f113593f;
            this.f113594g = cVar.f113594g;
            this.f113595h = cVar.f113595h;
            this.f113596i = cVar.f113596i || dVar != null;
            this.f113597j = cVar.f113597j;
            int size = cVar.f113591d.size();
            ArrayList arrayList = new ArrayList(cVar.f113591d);
            boolean z10 = cVar.f113599l;
            for (int i10 = 0; i10 < size; i10++) {
                j jVar = (j) arrayList.get(i10);
                net.time4j.engine.q<?> qVarA = jVar.d().a();
                net.time4j.engine.x<?> xVarA = this.f113588a;
                while (xVarA instanceof net.time4j.engine.g) {
                    xVarA = xVarA.a();
                }
                net.time4j.engine.x<?> xVarA2 = xVarA == net.time4j.d0.t0() ? xVarA.a() : xVarA;
                if (qVarA != null && !xVarA2.R(qVarA)) {
                    Iterator<net.time4j.engine.s> it = xVarA2.K().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        net.time4j.engine.s next = it.next();
                        if (next.b(cVar.f113590c.h(), cVar.f113590c).contains(qVarA)) {
                            Iterator<net.time4j.engine.q<?>> it2 = next.b(bVar.h(), bVar).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                net.time4j.engine.q<?> next2 = it2.next();
                                if (next2.name().equals(qVarA.name())) {
                                    if (next2 != qVarA) {
                                        arrayList.set(i10, jVar.x(next2));
                                        z10 = false;
                                    }
                                }
                            }
                        }
                    }
                }
                if (dVar != null) {
                    if (qVarA == net.time4j.l0.f114067q) {
                        qVarC = dVar.M();
                    } else if (qVarA != net.time4j.l0.f114070t && qVarA != net.time4j.l0.f114071u) {
                        if (qVarA == net.time4j.l0.f114072v) {
                            qVarC = dVar.g();
                        } else {
                            qVarC = qVarA == net.time4j.l0.f114074x ? dVar.h() : null;
                        }
                    } else {
                        qVarC = dVar.C();
                    }
                    if (qVarC != null) {
                        arrayList.set(i10, jVar.x(qVarC));
                    }
                    z10 = false;
                }
            }
            this.f113599l = z10;
            this.f113600m = ((Boolean) this.f113590c.b(net.time4j.format.a.f113536r, Boolean.FALSE)).booleanValue();
            this.f113601n = H();
            this.f113603p = arrayList.size();
            this.f113591d = w(arrayList);
            this.f113604q = G();
            return;
        }
        throw new NullPointerException("Missing global format attributes.");
    }

    private c(c<T> cVar, Map<net.time4j.engine.q<?>, Object> map) {
        e<?> eVar = cVar.f113589b;
        net.time4j.engine.x<?> xVarE = eVar == null ? null : eVar.e();
        Iterator<net.time4j.engine.q<?>> it = map.keySet().iterator();
        while (it.hasNext()) {
            s(cVar.f113588a, xVarE, it.next());
        }
        this.f113588a = cVar.f113588a;
        this.f113589b = cVar.f113589b;
        this.f113602o = cVar.f113602o;
        this.f113590c = cVar.f113590c;
        this.f113598k = cVar.f113598k;
        this.f113593f = cVar.f113593f;
        this.f113594g = cVar.f113594g;
        this.f113595h = cVar.f113595h;
        this.f113596i = cVar.f113596i;
        this.f113597j = cVar.f113597j;
        this.f113600m = cVar.f113600m;
        HashMap map2 = new HashMap(cVar.f113592e);
        boolean z10 = cVar.f113599l;
        for (net.time4j.engine.q<?> qVar : map.keySet()) {
            Object obj = map.get(qVar);
            if (obj == null) {
                map2.remove(qVar);
            } else {
                map2.put(qVar, obj);
                z10 = z10 && z.Y(qVar);
            }
        }
        this.f113592e = Collections.unmodifiableMap(map2);
        this.f113599l = z10;
        this.f113601n = H();
        this.f113603p = cVar.f113603p;
        this.f113591d = w(cVar.f113591d);
        this.f113604q = G();
    }
}