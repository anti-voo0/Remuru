package net.time4j.calendar.service;

import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import net.time4j.calendar.EthiopianTime;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.s;
import net.time4j.m0;

/* JADX INFO: compiled from: EthiopianExtension.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements s {
    @Override // net.time4j.engine.s
    public r<?> a(r<?> rVar, Locale locale, net.time4j.engine.d dVar) {
        q<?> qVar = EthiopianTime.f112697j;
        if (!rVar.o(qVar)) {
            return rVar;
        }
        int iIntValue = ((Integer) rVar.v(qVar)).intValue();
        if (iIntValue == 12) {
            iIntValue = 0;
        }
        int i10 = iIntValue + 6;
        if (i10 >= 12) {
            i10 = iIntValue - 6;
        }
        return rVar.H(m0.f114116w, i10);
    }

    @Override // net.time4j.engine.s
    public Set<q<?>> b(Locale locale, net.time4j.engine.d dVar) {
        return Collections.singleton(EthiopianTime.f112697j);
    }

    @Override // net.time4j.engine.s
    public boolean c(Class<?> cls) {
        return false;
    }

    @Override // net.time4j.engine.s
    public boolean d(q<?> qVar) {
        return EthiopianTime.f112697j.equals(qVar);
    }
}