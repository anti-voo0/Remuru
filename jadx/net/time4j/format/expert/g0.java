package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.time4j.format.expert.l0;

/* JADX INFO: compiled from: TimezoneGenericProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class g0 implements i<net.time4j.tz.k> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113660h = 25;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.tz.d f113662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i<net.time4j.tz.k> f113663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<net.time4j.tz.k> f113664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final net.time4j.format.g f113665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Locale f113666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f113667f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f113661i = "DEFAULT";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<net.time4j.tz.d, ConcurrentMap<Locale, l0>> f113659g = new EnumMap(net.time4j.tz.d.class);

    static {
        for (net.time4j.tz.d dVar : net.time4j.tz.d.values()) {
            f113659g.put(dVar, new ConcurrentHashMap());
        }
    }

    g0(net.time4j.tz.d dVar) {
        this.f113662a = dVar;
        this.f113663b = new p(dVar.a());
        this.f113664c = null;
        this.f113665d = net.time4j.format.g.SMART;
        this.f113666e = Locale.ROOT;
        this.f113667f = 0;
    }

    private l0 g(Locale locale) {
        l0.b bVarD = null;
        for (net.time4j.tz.k kVar : net.time4j.tz.l.z()) {
            String strE = net.time4j.tz.l.E(kVar, this.f113662a, locale);
            if (!strE.equals(kVar.b())) {
                bVarD = l0.d(bVarD, strE, kVar);
            }
        }
        return new l0(bVarD);
    }

    private static List<net.time4j.tz.k> h(List<net.time4j.tz.k> list) {
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            int size = list.size();
            for (int i10 = 1; i10 < size; i10++) {
                net.time4j.tz.k kVar = list.get(i10);
                if (kVar.b().startsWith("WINDOWS~")) {
                    arrayList.remove(kVar);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    private static List<net.time4j.tz.k> i(l0 l0Var, CharSequence charSequence, int[] iArr) {
        String strF = l0Var.f(charSequence, iArr[0]);
        List<net.time4j.tz.k> listB = l0Var.b(strF);
        if (!listB.isEmpty()) {
            iArr[0] = strF.length() + iArr[0];
        }
        return listB;
    }

    private List<net.time4j.tz.k> j(List<net.time4j.tz.k> list, Locale locale, net.time4j.format.g gVar) {
        boolean z10;
        HashMap map = new HashMap();
        map.put("DEFAULT", new ArrayList());
        Iterator<net.time4j.tz.k> it = list.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            String strB = it.next().b();
            Set<net.time4j.tz.k> setJ = this.f113664c;
            int iIndexOf = strB.indexOf(126);
            String strSubstring = iIndexOf >= 0 ? strB.substring(0, iIndexOf) : "DEFAULT";
            if (setJ == null) {
                setJ = net.time4j.tz.l.J(locale, gVar.b(), strSubstring);
            }
            Iterator<net.time4j.tz.k> it2 = setJ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    net.time4j.tz.k next = it2.next();
                    if (next.b().equals(strB)) {
                        List arrayList = (List) map.get(strSubstring);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(strSubstring, arrayList);
                        }
                        arrayList.add(next);
                    }
                }
            }
        }
        List<net.time4j.tz.k> list2 = (List) map.get("DEFAULT");
        if (!list2.isEmpty()) {
            return list2;
        }
        map.remove("DEFAULT");
        Iterator it3 = map.keySet().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            List<net.time4j.tz.k> list3 = (List) map.get((String) it3.next());
            if (!list3.isEmpty()) {
                z10 = true;
                list = list3;
                break;
            }
        }
        return !z10 ? Collections.EMPTY_LIST : list;
    }

    private static String k(List<net.time4j.tz.k> list) {
        StringBuilder sb2 = new StringBuilder(list.size() * 16);
        sb2.append('{');
        boolean z10 = true;
        for (net.time4j.tz.k kVar : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(',');
            }
            sb2.append(kVar.b());
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<net.time4j.tz.k> a() {
        return f0.TIMEZONE_ID;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> b(net.time4j.engine.q<net.time4j.tz.k> qVar) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new g0(this.f113662a, this.f113663b, this.f113664c, (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue());
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        List<net.time4j.tz.k> listJ;
        boolean z11;
        l0 l0VarPutIfAbsent;
        int iF = wVar.f();
        int length = charSequence.length();
        int iIntValue = z10 ? this.f113667f : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing timezone name in style " + this.f113662a + ".");
            return;
        }
        Locale locale = z10 ? this.f113666e : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        net.time4j.format.g gVar = z10 ? this.f113665d : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        String string = charSequence.subSequence(iF, Math.min(iF + 3, length)).toString();
        if (string.startsWith("GMT") || string.startsWith("UT")) {
            this.f113663b.d(charSequence, wVar, dVar, xVar, z10);
            return;
        }
        ConcurrentMap<Locale, l0> concurrentMap = f113659g.get(this.f113662a);
        l0 l0VarG = concurrentMap.get(locale);
        if (l0VarG == null) {
            l0VarG = g(locale);
            if (concurrentMap.size() < 25 && (l0VarPutIfAbsent = concurrentMap.putIfAbsent(locale, l0VarG)) != null) {
                l0VarG = l0VarPutIfAbsent;
            }
        }
        int[] iArr = {iF};
        List<net.time4j.tz.k> listI = i(l0VarG, charSequence.subSequence(0, length), iArr);
        int size = listI.size();
        if (size == 0) {
            wVar.l(iF, "Unknown timezone name: ".concat(string));
            return;
        }
        if (size > 1 && !gVar.c()) {
            listI = h(listI);
            size = listI.size();
        }
        if (size <= 1 || gVar.a()) {
            listJ = listI;
        } else {
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.b(net.time4j.format.a.f113522d, net.time4j.tz.p.f114398k);
            if (kVar instanceof net.time4j.tz.p) {
                listJ = j(listI, locale, gVar);
            } else {
                Iterator<net.time4j.tz.k> it = listI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        listJ = listI;
                        z11 = false;
                        break;
                    } else {
                        net.time4j.tz.k next = it.next();
                        if (next.b().equals(kVar.b())) {
                            listJ = Collections.singletonList(next);
                            z11 = true;
                            break;
                        }
                    }
                }
                if (!z11) {
                    listJ = j(listJ, locale, gVar);
                }
            }
        }
        int size2 = listJ.size();
        if (size2 != 0) {
            if (size2 == 1 || gVar.a()) {
                xVar.N(f0.TIMEZONE_ID, listJ.get(0));
                wVar.m(iArr[0]);
                return;
            }
            wVar.l(iF, "Time zone name of style " + this.f113662a + " is not unique: \"" + string + "\" in " + k(listJ));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<net.time4j.tz.k> it2 = listI.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().b());
        }
        wVar.l(iF, "Time zone name \"" + string + "\" not found among preferred timezones in locale " + locale + ", style=" + this.f113662a + ", candidates=" + arrayList);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (this.f113662a == g0Var.f113662a) {
                Set<net.time4j.tz.k> set = this.f113664c;
                Set<net.time4j.tz.k> set2 = g0Var.f113664c;
                if (set != null ? set.equals(set2) : set2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.tz.k kVarX;
        if (pVar.f()) {
            kVarX = pVar.x();
        } else {
            net.time4j.engine.c cVar = net.time4j.format.a.f113522d;
            if (!dVar.c(cVar)) {
                throw new IllegalArgumentException("Cannot extract timezone name in style " + this.f113662a + " from: " + pVar);
            }
            kVarX = (net.time4j.tz.k) dVar.a(cVar);
        }
        if (kVarX instanceof net.time4j.tz.p) {
            return this.f113663b.f(pVar, appendable, dVar, set, z10);
        }
        String strD = net.time4j.tz.l.c0(kVarX).D(this.f113662a, z10 ? this.f113666e : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
        if (strD.equals(kVarX.b())) {
            return this.f113663b.f(pVar, appendable, dVar, set, z10);
        }
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        appendable.append(strD);
        int length2 = strD.length();
        if (length != -1 && length2 > 0 && set != null) {
            set.add(new h(f0.TIMEZONE_ID, length, length + length2));
        }
        return length2;
    }

    public int hashCode() {
        return this.f113662a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(g0.class, sb2, "[style=");
        sb2.append(this.f113662a);
        sb2.append(", preferredZones=");
        sb2.append(this.f113664c);
        sb2.append(']');
        return sb2.toString();
    }

    g0(net.time4j.tz.d dVar, Set<net.time4j.tz.k> set) {
        this.f113662a = dVar;
        this.f113663b = new p(dVar.a());
        this.f113664c = Collections.unmodifiableSet(new LinkedHashSet(set));
        this.f113665d = net.time4j.format.g.SMART;
        this.f113666e = Locale.ROOT;
        this.f113667f = 0;
    }

    private g0(net.time4j.tz.d dVar, i<net.time4j.tz.k> iVar, Set<net.time4j.tz.k> set, net.time4j.format.g gVar, Locale locale, int i10) {
        this.f113662a = dVar;
        this.f113663b = iVar;
        this.f113664c = set;
        this.f113665d = gVar;
        this.f113666e = locale;
        this.f113667f = i10;
    }
}