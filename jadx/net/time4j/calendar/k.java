package net.time4j.calendar;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.text.ParsePosition;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: EastAsianME.java */
/* JADX INFO: loaded from: classes7.dex */
class k implements net.time4j.format.v<l>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k f113329a = new k();
    private static final long serialVersionUID = -5874268477318061153L;

    k() {
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public l Y0() {
        return l.f(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0146 A[PHI: r8
      0x0146: PHI (r8v5 net.time4j.e0) = (r8v4 net.time4j.e0), (r8v9 net.time4j.e0) binds: [B:47:0x0129, B:49:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        l lVarF;
        boolean z10;
        int i10;
        boolean z11;
        net.time4j.format.j jVar;
        Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        int length = charSequence.length();
        int index = parsePosition.getIndex();
        l lVar = null;
        if (index >= length) {
            parsePosition.setErrorIndex(length);
            return null;
        }
        int i11 = 0;
        if (dVar.c(ec.a.W1)) {
            Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
            net.time4j.format.j jVar2 = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            char cCharValue = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar2.j().charAt(0)))).charValue();
            boolean zBooleanValue = ((Boolean) dVar.b(l.f113332b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
            char cCharValue2 = ((Character) dVar.b(l.f113331a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
            if (zBooleanValue || charSequence.charAt(index) != cCharValue2) {
                i10 = index;
                z11 = false;
            } else {
                i10 = index + 1;
                z11 = true;
            }
            if (jVar2.l()) {
                while (i10 < length && charSequence.charAt(i10) == cCharValue) {
                    i10++;
                }
            }
            int i12 = 12;
            int i13 = 0;
            for (int i14 = 1; i12 >= i14 && i13 == 0; i14 = 1) {
                String strA = ec.b.a(jVar2, cCharValue, i12);
                l lVar2 = lVar;
                int length2 = strA.length();
                while (true) {
                    int i15 = i10 + i11;
                    if (length > i15) {
                        jVar = jVar2;
                        if (charSequence.charAt(i15) != strA.charAt(i11)) {
                            break;
                        }
                    } else {
                        jVar = jVar2;
                    }
                    i11++;
                    if (i11 == length2) {
                        i10 += length2;
                        i13 = i12;
                        break;
                    }
                    jVar2 = jVar;
                }
                i12--;
                lVar = lVar2;
                jVar2 = jVar;
                i11 = 0;
            }
            l lVar3 = lVar;
            if (i13 == 0) {
                parsePosition.setErrorIndex(index);
                return lVar3;
            }
            if (zBooleanValue && length > i10 && charSequence.charAt(i10) == cCharValue2) {
                i10++;
                z10 = true;
            } else {
                z10 = z11;
            }
            lVarF = l.f(i13);
            parsePosition.setIndex(i10);
        } else {
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            net.time4j.format.m mVar = (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT);
            net.time4j.e0 e0Var = (net.time4j.e0) net.time4j.format.b.d("chinese", locale).n(xVar, mVar).d(charSequence, parsePosition, net.time4j.e0.class, dVar);
            if (e0Var == null) {
                parsePosition.setErrorIndex(-1);
                parsePosition.setIndex(index);
                e0Var = (net.time4j.e0) net.time4j.format.b.d("chinese", locale).i(xVar, mVar).d(charSequence, parsePosition, net.time4j.e0.class, dVar);
                boolean z12 = e0Var != null;
                if (e0Var == null) {
                    parsePosition.setErrorIndex(index);
                    return null;
                }
                lVarF = l.f(e0Var.h());
                z10 = z12;
            }
        }
        return z10 ? lVarF.g() : lVarF;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return ((l) pVar.v(this)).compareTo((l) pVar2.v(this));
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
        Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        l lVar = (l) pVar.v(this);
        if (dVar.c(ec.a.W1)) {
            appendable.append(lVar.c(locale, (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC), dVar));
            return;
        }
        net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
        net.time4j.format.m mVar = (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT);
        appendable.append((lVar.e() ? net.time4j.format.b.d("chinese", locale).i(xVar, mVar) : net.time4j.format.b.d("chinese", locale).n(xVar, mVar)).g(net.time4j.e0.n(lVar.getNumber())));
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        String str = net.time4j.format.b.f(locale).o().get("L_month");
        return str == null ? "MONTH_OF_YEAR" : str;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public Class<l> getType() {
        return l.class;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return 'M';
    }

    @Override // net.time4j.engine.q
    public String name() {
        return "MONTH_OF_YEAR";
    }

    protected Object readResolve() throws ObjectStreamException {
        return f113329a;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public l y0() {
        return l.f(12);
    }
}