package net.time4j.calendar.service;

import androidx.collection.n3;
import java.io.IOException;
import java.text.ParsePosition;
import net.time4j.engine.ChronoException;
import net.time4j.engine.p;
import net.time4j.engine.r;
import net.time4j.format.x;

/* JADX INFO: compiled from: DualYearOfEraElement.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T extends r<T>> extends j<T> implements ec.a {

    /* JADX INFO: renamed from: net.time4j.calendar.service.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DualYearOfEraElement.java */
    static /* synthetic */ class C1232a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113377a;

        static {
            int[] iArr = new int[x.values().length];
            f113377a = iArr;
            try {
                iArr[x.NARROW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113377a[x.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113377a[x.ABBREVIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected a(Class<T> cls, int i10, int i11, char c10) {
        super("YEAR_OF_ERA", cls, i10, i11, c10, null, null);
    }

    @Override // ec.a
    public void D0(p pVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.format.j jVar, char c10, int i10, int i11) throws IOException, ChronoException {
        String strQ = jVar.q(pVar.s(this));
        if (jVar.l()) {
            int length = i10 - strQ.length();
            for (int i12 = 0; i12 < length; i12++) {
                appendable.append(c10);
            }
        }
        appendable.append(strQ);
    }

    @Override // ec.a
    public Integer F(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, r<?> rVar) {
        return z(charSequence, parsePosition, dVar);
    }

    @Override // net.time4j.format.v
    public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
        net.time4j.format.j jVarQ = Q(dVar);
        int i10 = C1232a.f113377a[((x) dVar.b(net.time4j.format.a.f113525g, x.NARROW)).ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                }
            }
        }
        int i12 = i11;
        net.time4j.engine.c<Character> cVar = net.time4j.format.a.f113531m;
        D0(pVar, appendable, dVar, jVarQ, dVar.c(cVar) ? ((Character) dVar.a(cVar)).charValue() : jVarQ.l() ? jVarQ.j().charAt(0) : '0', i12, 10);
    }

    protected abstract net.time4j.format.j Q(net.time4j.engine.d dVar);

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Integer z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        int i10;
        net.time4j.format.j jVarQ = Q(dVar);
        int index = parsePosition.getIndex();
        net.time4j.engine.c<Character> cVar = net.time4j.format.a.f113531m;
        int i11 = 0;
        char cCharValue = dVar.c(cVar) ? ((Character) dVar.a(cVar)).charValue() : jVarQ.l() ? jVarQ.j().charAt(0) : '0';
        net.time4j.format.g gVar = jVarQ.l() ? net.time4j.format.g.SMART : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        long jO = 0;
        if (jVarQ.l()) {
            int iMin = Math.min(index + 9, charSequence.length());
            int i12 = index;
            i10 = i12;
            while (i12 < iMin) {
                int iCharAt = charSequence.charAt(i12) - cCharValue;
                if (iCharAt < 0 || iCharAt > 9) {
                    break;
                }
                jO = (jO * 10) + ((long) iCharAt);
                i10++;
                i12++;
            }
        } else {
            int length = charSequence.length();
            for (int i13 = index; i13 < length && jVarQ.h(charSequence.charAt(i13)); i13++) {
                i11++;
            }
            if (i11 > 0) {
                i10 = index + i11;
                jO = jVarQ.o(charSequence.subSequence(index, i10).toString(), gVar);
            } else {
                i10 = index;
            }
        }
        if (i10 == index || jO > n3.f6103c) {
            parsePosition.setErrorIndex(index);
            return null;
        }
        parsePosition.setIndex(i10);
        return Integer.valueOf((int) jO);
    }
}