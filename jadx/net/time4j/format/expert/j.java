package net.time4j.format.expert;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import net.time4j.format.a;

/* JADX INFO: compiled from: FormatStep.java */
/* JADX INFO: loaded from: classes7.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<?> f113683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f113686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final net.time4j.engine.d f113687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f113688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f113689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f113690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f113691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f113692j;

    j(i<?> iVar, int i10, int i11, b bVar) {
        this(iVar, i10, i11, bVar, null, 0, 0, 0, false, -1);
    }

    private void a(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        w wVar2;
        int iF = wVar.f();
        try {
            wVar2 = wVar;
        } catch (RuntimeException e10) {
            e = e10;
            wVar2 = wVar;
        }
        try {
            this.f113683a.d(charSequence, wVar2, dVar, xVar, z10);
        } catch (RuntimeException e11) {
            e = e11;
            wVar2.l(iF, e.getMessage());
        }
    }

    private char c(net.time4j.engine.d dVar) {
        return ((Character) dVar.b(net.time4j.format.a.f113534p, ' ')).charValue();
    }

    private net.time4j.engine.d e(net.time4j.engine.d dVar) {
        b bVar = this.f113686d;
        return bVar == null ? dVar : new r(bVar, dVar);
    }

    private static boolean h(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private boolean k(net.time4j.engine.p pVar) {
        net.time4j.engine.o oVarF;
        b bVar = this.f113686d;
        return bVar == null || (oVarF = bVar.f()) == null || oVarF.test(pVar);
    }

    private boolean l(net.time4j.engine.d dVar) {
        return ((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).c();
    }

    private String o() {
        return net.time4j.g0.a(this.f113683a.a(), new StringBuilder("Pad width exceeded: "));
    }

    private String p() {
        return net.time4j.g0.a(this.f113683a.a(), new StringBuilder("Pad width mismatched: "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <V> i<V> w(i<V> iVar, net.time4j.engine.q<?> qVar) {
        if (iVar.a() == null) {
            return iVar;
        }
        if (iVar.a().getType() == qVar.getType() || (qVar instanceof ec.a)) {
            return iVar.b(qVar);
        }
        throw new IllegalArgumentException(net.time4j.g0.a(qVar, new StringBuilder("Cannot change element value type: ")));
    }

    int b() {
        return this.f113684b;
    }

    i<?> d() {
        return this.f113683a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f113683a.equals(jVar.f113683a) && this.f113684b == jVar.f113684b && this.f113685c == jVar.f113685c && h(this.f113686d, jVar.f113686d) && h(this.f113687e, jVar.f113687e) && this.f113688f == jVar.f113688f && this.f113689g == jVar.f113689g && this.f113690h == jVar.f113690h && this.f113691i == jVar.f113691i && this.f113692j == jVar.f113692j) {
                return true;
            }
        }
        return false;
    }

    int f() {
        return this.f113685c;
    }

    boolean g() {
        i<?> iVar = this.f113683a;
        return (iVar instanceof k) || (iVar instanceof g);
    }

    public int hashCode() {
        int iHashCode = this.f113683a.hashCode() * 7;
        b bVar = this.f113686d;
        return ((bVar == null ? 0 : bVar.hashCode()) * 31) + iHashCode;
    }

    boolean i() {
        return this.f113691i;
    }

    boolean j() {
        return this.f113683a.e();
    }

    j m(int i10) {
        if (this.f113691i) {
            return new j(this.f113683a, this.f113684b, this.f113685c, this.f113686d, this.f113687e, this.f113688f, this.f113689g, this.f113690h, true, i10);
        }
        throw new IllegalStateException("This step is not starting an or-block.");
    }

    j n(int i10, int i11) {
        return new j(this.f113683a, this.f113684b, this.f113685c, this.f113686d, null, this.f113688f, this.f113689g + i10, this.f113690h + i11, this.f113691i, this.f113692j);
    }

    void q(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int i10;
        int i11;
        net.time4j.engine.d dVarE = z10 ? this.f113687e : e(dVar);
        if (this.f113689g == 0 && this.f113690h == 0) {
            a(charSequence, wVar, dVarE, xVar, z10);
            return;
        }
        boolean zL = l(dVarE);
        char c10 = c(dVarE);
        int iF = wVar.f();
        int length = charSequence.length();
        int i12 = iF;
        while (i12 < length && charSequence.charAt(i12) == c10) {
            i12++;
        }
        int i13 = i12 - iF;
        if (zL && i13 > this.f113689g) {
            wVar.l(iF, o());
            return;
        }
        wVar.m(i12);
        a(charSequence, wVar, dVarE, xVar, z10);
        if (wVar.i()) {
            return;
        }
        int iF2 = wVar.f();
        int i14 = (iF2 - iF) - i13;
        if (zL && (i11 = this.f113689g) > 0 && i13 + i14 != i11) {
            wVar.l(iF, p());
            return;
        }
        int i15 = 0;
        while (iF2 < length && ((!zL || i14 + i15 < this.f113690h) && charSequence.charAt(iF2) == c10)) {
            iF2++;
            i15++;
        }
        if (!zL || (i10 = this.f113690h) <= 0 || i14 + i15 == i10) {
            wVar.m(iF2);
        } else {
            wVar.l(iF2 - i15, p());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int r(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        StringBuilder sb2;
        int length;
        LinkedHashSet linkedHashSet;
        int length2;
        int i10 = 0;
        if (!k(pVar)) {
            return 0;
        }
        net.time4j.engine.d dVarE = z10 ? this.f113687e : e(dVar);
        if (this.f113689g == 0 && this.f113690h == 0) {
            return this.f113683a.f(pVar, appendable, dVarE, set, z10);
        }
        if (appendable instanceof StringBuilder) {
            sb2 = (StringBuilder) appendable;
            length = sb2.length();
        } else {
            sb2 = new StringBuilder();
            length = -1;
        }
        StringBuilder sb3 = sb2;
        if (!(appendable instanceof CharSequence) || set == null) {
            linkedHashSet = null;
            length2 = -1;
        } else if (sb3 == appendable) {
            i<?> iVar = this.f113683a;
            length2 = ((iVar instanceof f) || (iVar instanceof d0)) ? 0 : ((CharSequence) appendable).length();
            linkedHashSet = new LinkedHashSet();
        }
        LinkedHashSet<h> linkedHashSet2 = linkedHashSet;
        boolean zL = l(dVarE);
        char c10 = c(dVarE);
        int length3 = sb3.length();
        this.f113683a.f(pVar, sb3, dVarE, linkedHashSet2, z10);
        int length4 = sb3.length() - length3;
        int i11 = this.f113689g;
        if (i11 <= 0) {
            if (zL && length4 > this.f113690h) {
                throw new IllegalArgumentException(o());
            }
            if (length == -1) {
                appendable.append(sb3);
            }
            while (length4 < this.f113690h) {
                appendable.append(c10);
                length4++;
            }
            if (length2 != -1) {
                for (h hVar : linkedHashSet2) {
                    set.add(new h(hVar.a(), hVar.c() + length2, hVar.b() + length2));
                }
            }
            return length4;
        }
        if (zL && length4 > i11) {
            throw new IllegalArgumentException(o());
        }
        int i12 = length4;
        while (i12 < this.f113689g) {
            if (length == -1) {
                appendable.append(c10);
            } else {
                sb3.insert(length, c10);
            }
            i12++;
            i10++;
        }
        if (length == -1) {
            appendable.append(sb3);
        }
        if (length2 != -1) {
            int i13 = length2 + i10;
            for (h hVar2 : linkedHashSet2) {
                set.add(new h(hVar2.a(), hVar2.c() + i13, hVar2.b() + i13));
            }
        }
        int i14 = this.f113690h;
        if (i14 > 0) {
            if (zL && length4 > i14) {
                throw new IllegalArgumentException(o());
            }
            while (length4 < this.f113690h) {
                appendable.append(c10);
                length4++;
                i12++;
            }
        }
        return i12;
    }

    j s(c<?> cVar) {
        b bVarX = cVar.x();
        if (this.f113686d != null) {
            a.b bVar = new a.b();
            bVar.g(bVarX.e());
            bVar.g(this.f113686d.e());
            bVarX = bVarX.l(bVar.a());
        }
        b bVar2 = bVarX;
        return new j(this.f113683a.c(cVar, bVar2, this.f113688f), this.f113684b, this.f113685c, this.f113686d, bVar2, this.f113688f, this.f113689g, this.f113690h, this.f113691i, this.f113692j);
    }

    j t(int i10) {
        return new j(this.f113683a, this.f113684b, this.f113685c, this.f113686d, null, this.f113688f + i10, this.f113689g, this.f113690h, this.f113691i, this.f113692j);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[processor=");
        sb2.append(this.f113683a);
        sb2.append(", level=");
        sb2.append(this.f113684b);
        sb2.append(", section=");
        sb2.append(this.f113685c);
        if (this.f113686d != null) {
            sb2.append(", attributes=");
            sb2.append(this.f113686d);
        }
        sb2.append(", reserved=");
        sb2.append(this.f113688f);
        sb2.append(", pad-left=");
        sb2.append(this.f113689g);
        sb2.append(", pad-right=");
        sb2.append(this.f113690h);
        if (this.f113691i) {
            sb2.append(", or-block-started");
        }
        sb2.append(']');
        return sb2.toString();
    }

    int u() {
        return this.f113692j;
    }

    j v() {
        if (this.f113691i) {
            throw new IllegalStateException("Cannot start or-block twice.");
        }
        return new j(this.f113683a, this.f113684b, this.f113685c, this.f113686d, null, this.f113688f, this.f113689g, this.f113690h, true, -1);
    }

    j x(net.time4j.engine.q<?> qVar) {
        i<?> iVarW = w(this.f113683a, qVar);
        return this.f113683a == iVarW ? this : new j(iVarW, this.f113684b, this.f113685c, this.f113686d, this.f113687e, this.f113688f, this.f113689g, this.f113690h, this.f113691i, this.f113692j);
    }

    private j(i<?> iVar, int i10, int i11, b bVar, net.time4j.engine.d dVar, int i12, int i13, int i14, boolean z10, int i15) {
        if (iVar == null) {
            throw new NullPointerException("Missing format processor.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid level: ", i10));
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid section: ", i11));
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Reserved chars must not be negative: ", i12));
        }
        if (i13 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid pad-width: ", i13));
        }
        if (i14 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid pad-width: ", i14));
        }
        this.f113683a = iVar;
        this.f113684b = i10;
        this.f113685c = i11;
        this.f113686d = bVar;
        this.f113687e = dVar;
        this.f113688f = i12;
        this.f113689g = i13;
        this.f113690h = i14;
        this.f113691i = z10;
        this.f113692j = i15;
    }
}