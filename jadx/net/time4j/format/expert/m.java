package net.time4j.format.expert;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: IgnorableWhitespaceProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
enum m implements i<Void> {
    SINGLETON;

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<Void> a() {
        return null;
    }

    @Override // net.time4j.format.expert.i
    public i<Void> b(net.time4j.engine.q<Void> qVar) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public i<Void> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int iF = wVar.f();
        while (iF < charSequence.length() && Character.isWhitespace(charSequence.charAt(iF))) {
            iF++;
        }
        wVar.m(iF);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        appendable.append(' ');
        return 1;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "{IGNORABLE_WHITE_SPACE}";
    }
}