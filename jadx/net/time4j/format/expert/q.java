package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LookupProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class q<V> implements i<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<V> f113767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<V, String> f113768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f113770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Locale f113771e;

    q(net.time4j.engine.q<V> qVar, Map<V, String> map) {
        Map map2;
        Class type = qVar.getType();
        if (!type.isEnum()) {
            map2 = new HashMap(map.size());
        } else {
            if (map.size() < type.getEnumConstants().length) {
                throw new IllegalArgumentException("Not enough text resources defined for enum: ".concat(type.getName()));
            }
            map2 = new EnumMap(type);
        }
        map2.putAll(map);
        this.f113767a = qVar;
        this.f113768b = Collections.unmodifiableMap(map2);
        this.f113769c = 0;
        this.f113770d = true;
        this.f113771e = Locale.getDefault();
    }

    private static <V, K extends Enum<K>> Map<V, String> g(Class<V> cls) {
        return new EnumMap(cls);
    }

    private String h(V v10) {
        String str = this.f113768b.get(v10);
        return str == null ? v10.toString() : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int i(net.time4j.engine.p pVar, Appendable appendable) throws IOException {
        String strH = h(pVar.v(this.f113767a));
        appendable.append(strH);
        return strH.length();
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<V> a() {
        return this.f113767a;
    }

    @Override // net.time4j.format.expert.i
    public i<V> b(net.time4j.engine.q<V> qVar) {
        return this.f113767a == qVar ? this : new q(qVar, this.f113768b);
    }

    @Override // net.time4j.format.expert.i
    public i<V> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new q(this.f113767a, this.f113768b, ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue(), ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue(), (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.getDefault()));
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int iF = wVar.f();
        int length = charSequence.length();
        int iIntValue = z10 ? this.f113769c : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing chars for: " + this.f113767a.name());
            wVar.o();
            return;
        }
        boolean zBooleanValue = z10 ? this.f113770d : ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
        Locale locale = z10 ? this.f113771e : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.getDefault());
        int i10 = length - iF;
        for (V v10 : this.f113768b.keySet()) {
            String strH = h(v10);
            if (zBooleanValue) {
                String upperCase = strH.toUpperCase(locale);
                int length2 = strH.length();
                if (length2 <= i10) {
                    int i11 = length2 + iF;
                    if (upperCase.equals(charSequence.subSequence(iF, i11).toString().toUpperCase(locale))) {
                        xVar.N(this.f113767a, v10);
                        wVar.m(i11);
                        return;
                    }
                } else {
                    continue;
                }
            } else {
                int length3 = strH.length();
                if (length3 <= i10) {
                    int i12 = length3 + iF;
                    if (strH.equals(charSequence.subSequence(iF, i12).toString())) {
                        xVar.N(this.f113767a, v10);
                        wVar.m(i12);
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
        wVar.l(iF, "Element value could not be parsed: " + this.f113767a.name());
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f113767a.equals(qVar.f113767a) && this.f113768b.equals(qVar.f113768b)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        if (!(appendable instanceof CharSequence)) {
            return i(pVar, appendable);
        }
        CharSequence charSequence = (CharSequence) appendable;
        int length = charSequence.length();
        int i10 = i(pVar, appendable);
        if (set != null) {
            set.add(new h(this.f113767a, length, charSequence.length()));
        }
        return i10;
    }

    public int hashCode() {
        return (this.f113768b.hashCode() * 31) + (this.f113767a.hashCode() * 7);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(512);
        m2.a(q.class, sb2, "[element=");
        sb2.append(this.f113767a.name());
        sb2.append(", resources=");
        sb2.append(this.f113768b);
        sb2.append(']');
        return sb2.toString();
    }

    private q(net.time4j.engine.q<V> qVar, Map<V, String> map, int i10, boolean z10, Locale locale) {
        this.f113767a = qVar;
        this.f113768b = map;
        this.f113769c = i10;
        this.f113770d = z10;
        this.f113771e = locale;
    }
}