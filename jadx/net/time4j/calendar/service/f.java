package net.time4j.calendar.service;

import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import net.time4j.calendar.KoreanCalendar;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.s;
import net.time4j.l0;

/* JADX INFO: compiled from: KoreanExtension.java */
/* JADX INFO: loaded from: classes7.dex */
public class f implements s {
    @Override // net.time4j.engine.s
    public r<?> a(r<?> rVar, Locale locale, net.time4j.engine.d dVar) {
        if (!rVar.o(KoreanCalendar.f112915s)) {
            return rVar;
        }
        return rVar.H(l0.f114067q, rVar.s(r2) - 2333);
    }

    @Override // net.time4j.engine.s
    public Set<q<?>> b(Locale locale, net.time4j.engine.d dVar) {
        return Collections.EMPTY_SET;
    }

    @Override // net.time4j.engine.s
    public boolean c(Class<?> cls) {
        return cls == l0.class;
    }

    @Override // net.time4j.engine.s
    public boolean d(q<?> qVar) {
        return qVar == KoreanCalendar.f112915s;
    }
}