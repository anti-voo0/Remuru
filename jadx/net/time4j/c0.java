package net.time4j;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Locale;

/* JADX INFO: compiled from: Meridiem.java */
/* JADX INFO: loaded from: classes7.dex */
public enum c0 implements net.time4j.engine.o<net.time4j.base.g> {
    AM,
    PM;

    public static c0 c(int i10) {
        if (i10 < 0 || i10 > 24) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Hour of day out of range: ", i10));
        }
        return (i10 < 12 || i10 == 24) ? AM : PM;
    }

    public static c0 d(CharSequence charSequence, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) throws ParseException {
        char cCharAt;
        if (charSequence.length() == 2 && ((cCharAt = charSequence.charAt(1)) == 'M' || cCharAt == 'm')) {
            char cCharAt2 = charSequence.charAt(0);
            if (cCharAt2 == 'A' || cCharAt2 == 'a') {
                return AM;
            }
            if (cCharAt2 == 'P' || cCharAt2 == 'p') {
                return PM;
            }
        }
        ParsePosition parsePosition = new ParsePosition(0);
        c0 c0Var = (c0) net.time4j.format.b.f(locale).j(xVar, mVar).c(charSequence, parsePosition, c0.class);
        if (c0Var != null) {
            return c0Var;
        }
        throw new ParseException("Cannot parse: " + ((Object) charSequence), parsePosition.getErrorIndex());
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String b(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.f(locale).j(xVar, mVar).g(this);
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean test(net.time4j.base.g gVar) {
        int iB = gVar.b();
        return this == AM ? iB < 12 || iB == 24 : iB >= 12 && iB < 24;
    }
}