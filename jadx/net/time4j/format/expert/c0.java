package net.time4j.format.expert;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: SkipProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class c0 implements i<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f113630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.o<Character> f113631b;

    c0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Must not be negative: ", i10));
        }
        this.f113631b = null;
        this.f113630a = i10;
    }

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
        int i10;
        int i11;
        int iF = wVar.f();
        int length = charSequence.length();
        if (this.f113631b == null) {
            i10 = length - this.f113630a;
        } else {
            int i12 = iF;
            for (int i13 = 0; i13 < this.f113630a && (i11 = i13 + iF) < length && this.f113631b.test(Character.valueOf(charSequence.charAt(i11))); i13++) {
                i12++;
            }
            i10 = i12;
        }
        int iMin = Math.min(Math.max(i10, 0), length);
        if (iMin > iF) {
            wVar.m(iMin);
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
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f113630a == c0Var.f113630a) {
                net.time4j.engine.o<Character> oVar = this.f113631b;
                net.time4j.engine.o<Character> oVar2 = c0Var.f113631b;
                if (oVar != null ? oVar.equals(oVar2) : oVar2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        return 0;
    }

    public int hashCode() {
        net.time4j.engine.o<Character> oVar = this.f113631b;
        if (oVar == null) {
            return this.f113630a;
        }
        return oVar.hashCode() ^ (~this.f113630a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(c0.class.getName());
        if (this.f113631b == null) {
            sb2.append("[keepRemainingChars=");
            sb2.append(this.f113630a);
        } else {
            sb2.append("[condition=");
            sb2.append(this.f113631b);
            sb2.append(", maxIterations=");
            sb2.append(this.f113630a);
        }
        sb2.append(']');
        return sb2.toString();
    }

    c0(net.time4j.engine.o<Character> oVar, int i10) {
        if (oVar == null) {
            throw new NullPointerException("Missing condition for unparseable chars.");
        }
        if (i10 >= 1) {
            this.f113631b = oVar;
            this.f113630a = i10;
            return;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Must be positive: ", i10));
    }
}