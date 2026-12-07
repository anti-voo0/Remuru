package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.time4j.format.expert.l0;

/* JADX INFO: compiled from: TimezoneNameProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class i0 implements i<net.time4j.tz.k> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113673i = 25;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f113675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i<net.time4j.tz.k> f113676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<net.time4j.tz.k> f113677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final net.time4j.format.g f113678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Locale f113679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f113680f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f113674j = "DEFAULT";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ConcurrentMap<Locale, a> f113671g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ConcurrentMap<Locale, a> f113672h = new ConcurrentHashMap();

    /* JADX INFO: compiled from: TimezoneNameProcessor.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0 f113681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l0 f113682b;

        a(l0 l0Var, l0 l0Var2) {
            this.f113681a = l0Var;
            this.f113682b = l0Var2;
        }

        void a(CharSequence charSequence, int i10, List<net.time4j.tz.k> list, List<net.time4j.tz.k> list2, int[] iArr) {
            String strF = this.f113681a.f(charSequence, i10);
            int length = strF.length();
            iArr[0] = i10 + length;
            String strF2 = this.f113682b.f(charSequence, i10);
            int length2 = strF2.length();
            iArr[1] = i10 + length2;
            if (length2 > length) {
                list2.addAll(this.f113682b.b(strF2));
                return;
            }
            if (length2 < length) {
                list.addAll(this.f113681a.b(strF));
            } else if (length > 0) {
                list.addAll(this.f113681a.b(strF));
                list2.addAll(this.f113682b.b(strF2));
            }
        }
    }

    i0(boolean z10) {
        this.f113675a = z10;
        this.f113676b = new p(z10);
        this.f113677c = null;
        this.f113678d = net.time4j.format.g.SMART;
        this.f113679e = Locale.ROOT;
        this.f113680f = 0;
    }

    private l0 g(Locale locale, boolean z10) {
        net.time4j.tz.d dVarJ = j(z10);
        l0.b bVarD = null;
        for (net.time4j.tz.k kVar : net.time4j.tz.l.z()) {
            String strE = net.time4j.tz.l.E(kVar, dVarJ, locale);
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

    private String i(CharSequence charSequence, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = charSequence.charAt(i12);
            if (!Character.isLetter(cCharAt) && (this.f113675a || i12 <= i10 || Character.isDigit(cCharAt))) {
                break;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString().trim();
    }

    private net.time4j.tz.d j(boolean z10) {
        return z10 ? this.f113675a ? net.time4j.tz.d.SHORT_DAYLIGHT_TIME : net.time4j.tz.d.LONG_DAYLIGHT_TIME : this.f113675a ? net.time4j.tz.d.SHORT_STANDARD_TIME : net.time4j.tz.d.LONG_STANDARD_TIME;
    }

    private List<net.time4j.tz.k> k(List<net.time4j.tz.k> list, Locale locale, net.time4j.format.g gVar) {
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
            Set<net.time4j.tz.k> setJ = this.f113677c;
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

    private static String l(List<net.time4j.tz.k> list) {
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
        return new i0(this.f113675a, this.f113676b, this.f113677c, (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[PHI: r7
      0x009b: PHI (r7v5 net.time4j.format.expert.i0$a) = (r7v4 net.time4j.format.expert.i0$a), (r7v32 net.time4j.format.expert.i0$a) binds: [B:29:0x007b, B:33:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0212  */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        a aVar;
        List<net.time4j.tz.k> listK;
        List<net.time4j.tz.k> listK2;
        List<net.time4j.tz.k> list;
        ?? r92;
        List<net.time4j.tz.k> list2;
        boolean z11;
        List<net.time4j.tz.k> list3;
        List<net.time4j.tz.k> list4;
        int iF = wVar.f();
        int length = charSequence.length();
        int iIntValue = z10 ? this.f113680f : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing timezone name.");
            return;
        }
        Locale locale = z10 ? this.f113679e : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        net.time4j.format.g gVar = z10 ? this.f113678d : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        String strI = i(charSequence, iF, length);
        if (strI.startsWith("GMT") || strI.startsWith("UT")) {
            this.f113676b.d(charSequence, wVar, dVar, xVar, z10);
            return;
        }
        ConcurrentMap<Locale, a> concurrentMap = this.f113675a ? f113671g : f113672h;
        a aVarPutIfAbsent = concurrentMap.get(locale);
        if (aVarPutIfAbsent == null) {
            a aVar2 = new a(g(locale, false), g(locale, true));
            aVar = (concurrentMap.size() >= 25 || (aVarPutIfAbsent = concurrentMap.putIfAbsent(locale, aVar2)) == null) ? aVar2 : aVarPutIfAbsent;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int[] iArr = new int[2];
        aVar.a(charSequence.subSequence(0, length), iF, arrayList, arrayList2, iArr);
        int size = arrayList2.size() + arrayList.size();
        List<net.time4j.tz.k> list5 = arrayList;
        List<net.time4j.tz.k> list6 = arrayList2;
        if (size == 0) {
            wVar.l(iF, "\"" + strI + "\" does not match any known timezone name.");
            return;
        }
        if (size > 1) {
            list5 = arrayList;
            list6 = arrayList2;
            if (!gVar.c()) {
                List<net.time4j.tz.k> listH = h(arrayList);
                List<net.time4j.tz.k> listH2 = h(arrayList2);
                size = listH2.size() + listH.size();
                list5 = listH;
                list6 = listH2;
            }
        }
        if (size <= 1 || gVar.a()) {
            listK = list5;
            listK2 = list6;
        } else {
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.b(net.time4j.format.a.f113522d, net.time4j.tz.p.f114398k);
            if (kVar instanceof net.time4j.tz.p) {
                listK = list5;
                listK2 = list6;
                z11 = false;
            } else {
                Iterator<net.time4j.tz.k> it = list5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        net.time4j.tz.k next = it.next();
                        if (next.b().equals(kVar.b())) {
                            List<net.time4j.tz.k> listSingletonList = Collections.singletonList(next);
                            z11 = true;
                            list3 = listSingletonList;
                            list4 = Collections.EMPTY_LIST;
                            break;
                        }
                    } else {
                        list3 = list5;
                        list4 = list6;
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    listK = list3;
                    listK2 = list4;
                } else {
                    list3 = list3;
                    for (net.time4j.tz.k kVar2 : list4) {
                        List<net.time4j.tz.k> list7 = list3;
                        if (kVar2.b().equals(kVar.b())) {
                            z11 = true;
                            listK = Collections.EMPTY_LIST;
                            listK2 = Collections.singletonList(kVar2);
                            break;
                        }
                        list3 = list7;
                    }
                    listK = list3;
                    listK2 = list4;
                }
            }
            if (!z11) {
                int size2 = listK.size();
                listK = listK;
                if (size2 > 0) {
                    listK = k(listK, locale, gVar);
                }
                if (listK2.size() > 0) {
                    listK2 = k(listK2, locale, gVar);
                }
            }
        }
        int size3 = listK2.size() + listK.size();
        if (size3 == 0) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<net.time4j.tz.k> it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next().b());
            }
            Iterator<net.time4j.tz.k> it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(it3.next().b());
            }
            wVar.l(iF, "Time zone name \"" + strI + "\" not found among preferred timezones in locale " + locale + ", candidates=" + arrayList3);
            return;
        }
        if (listK.size() <= 0) {
            list = listK2;
            r92 = 1;
        } else if (size3 == 2 && listK2.size() == 1) {
            boolean zEquals = listK.get(0).b().equals(listK2.get(0).b());
            list2 = listK;
            if (!zEquals) {
            }
            r92 = 0;
            list = list2;
        } else {
            list2 = listK;
            if (!listK2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList(listK);
                arrayList4.addAll(listK2);
                list2 = arrayList4;
            }
            r92 = 0;
            list = list2;
        }
        if (list.size() == 1 || gVar.a()) {
            xVar.N(f0.TIMEZONE_ID, list.get(0));
            xVar.N(net.time4j.engine.c0.DAYLIGHT_SAVING, Boolean.valueOf((boolean) r92));
            wVar.m(iArr[r92]);
        } else {
            StringBuilder sbA = androidx.appcompat.view.g.a("Time zone name is not unique: \"", strI, "\" in ");
            sbA.append(l(list));
            wVar.l(iF, sbA.toString());
        }
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            if (this.f113675a == i0Var.f113675a) {
                Set<net.time4j.tz.k> set = this.f113677c;
                Set<net.time4j.tz.k> set2 = i0Var.f113677c;
                if (set != null ? set.equals(set2) : set2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        if (!pVar.f()) {
            throw new IllegalArgumentException("Cannot extract timezone name from: " + pVar);
        }
        net.time4j.tz.k kVarX = pVar.x();
        if (kVarX instanceof net.time4j.tz.p) {
            return this.f113676b.f(pVar, appendable, dVar, set, z10);
        }
        if (!(pVar instanceof net.time4j.base.f)) {
            throw new IllegalArgumentException("Cannot extract timezone name from: " + pVar);
        }
        net.time4j.tz.l lVarC0 = net.time4j.tz.l.c0(kVarX);
        String strD = lVarC0.D(j(lVarC0.T((net.time4j.base.f) net.time4j.base.f.class.cast(pVar))), z10 ? this.f113679e : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        appendable.append(strD);
        int length2 = strD.length();
        if (length != -1 && length2 > 0 && set != null) {
            set.add(new h(f0.TIMEZONE_ID, length, length + length2));
        }
        return length2;
    }

    public int hashCode() {
        Set<net.time4j.tz.k> set = this.f113677c;
        return (set == null ? 0 : set.hashCode()) + (this.f113675a ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(i0.class, sb2, "[abbreviated=");
        sb2.append(this.f113675a);
        sb2.append(", preferredZones=");
        sb2.append(this.f113677c);
        sb2.append(']');
        return sb2.toString();
    }

    i0(boolean z10, Set<net.time4j.tz.k> set) {
        this.f113675a = z10;
        this.f113676b = new p(z10);
        this.f113677c = Collections.unmodifiableSet(new LinkedHashSet(set));
        this.f113678d = net.time4j.format.g.SMART;
        this.f113679e = Locale.ROOT;
        this.f113680f = 0;
    }

    private i0(boolean z10, i<net.time4j.tz.k> iVar, Set<net.time4j.tz.k> set, net.time4j.format.g gVar, Locale locale, int i10) {
        this.f113675a = z10;
        this.f113676b = iVar;
        this.f113677c = set;
        this.f113678d = gVar;
        this.f113679e = locale;
        this.f113680f = i10;
    }
}