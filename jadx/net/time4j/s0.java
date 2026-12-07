package net.time4j;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Locale;

/* JADX INFO: compiled from: Quarter.java */
/* JADX INFO: loaded from: classes7.dex */
public enum s0 implements net.time4j.engine.o<net.time4j.base.a>, net.time4j.engine.v<l0> {
    Q1,
    Q2,
    Q3,
    Q4;

    private static final s0[] ENUMS = values();

    public static s0 f(CharSequence charSequence, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        s0 s0Var = (s0) net.time4j.format.b.f(locale).m(xVar, mVar).c(charSequence, parsePosition, s0.class);
        if (s0Var != null) {
            return s0Var;
        }
        throw new ParseException("Cannot parse: " + ((Object) charSequence), parsePosition.getErrorIndex());
    }

    public static s0 j(int i10) {
        if (i10 < 1 || i10 > 4) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l0 apply(l0 l0Var) {
        return (l0) l0Var.J(l0.f114069s, this);
    }

    public String b(Locale locale) {
        return c(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String c(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.f(locale).m(xVar, mVar).g(this);
    }

    public int d() {
        return ordinal() + 1;
    }

    public s0 e() {
        return h(1);
    }

    public s0 g() {
        return h(-1);
    }

    public s0 h(int i10) {
        return j(((((i10 % 4) + 4) + ordinal()) % 4) + 1);
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean test(net.time4j.base.a aVar) {
        return d() == androidx.appcompat.widget.a.a(aVar.u(), 1, 3, 1);
    }
}