package com.google.common.net;

import com.google.common.base.a0;
import com.google.common.base.e0;
import com.google.common.base.j0;
import com.google.common.base.o0;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: InternetDomainName.java */
/* JADX INFO: loaded from: classes4.dex */
@a
@y5.j
@com.google.common.annotations.b(emulated = true)
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.common.base.e f84474e = com.google.common.base.e.d(".。．｡");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o0 f84475f = o0.h(org.apache.commons.io.j.f116242a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a0 f84476g = a0.o(org.apache.commons.io.j.f116242a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f84477h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f84478i = -2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f84479j = 127;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f84480k = 253;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f84481l = 63;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.common.base.e f84482m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.common.base.e f84483n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.common.base.e f84484o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final com.google.common.base.e f84485p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k6<String> f84487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    private int f84488c = -2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    private int f84489d = -2;

    static {
        com.google.common.base.e eVarD = com.google.common.base.e.d("-_");
        f84482m = eVarD;
        com.google.common.base.e eVarM = com.google.common.base.e.m('0', '9');
        f84483n = eVarM;
        com.google.common.base.e eVarI = com.google.common.base.e.m('a', 'z').I(com.google.common.base.e.m('A', 'Z'));
        f84484o = eVarI;
        f84485p = eVarM.I(eVarI).I(eVarD);
    }

    f(String name) {
        String strG = com.google.common.base.c.g(f84474e.N(name, org.apache.commons.io.j.f116242a));
        strG = strG.endsWith(".") ? androidx.core.content.g.a(strG, 1, 0) : strG;
        j0.u(strG.length() <= f84480k, "Domain name too long: '%s':", strG);
        this.f84486a = strG;
        k6<String> k6VarX = k6.x(f84475f.n(strG));
        this.f84487b = k6VarX;
        j0.u(k6VarX.size() <= 127, "Domain has too many parts: '%s'", strG);
        j0.u(y(k6VarX), "Not a valid domain name: '%s'", strG);
    }

    private f a(int levels) {
        k6<String> k6Var = this.f84487b;
        k6 k6VarSubList = k6Var.subList(levels, k6Var.size());
        int length = levels;
        for (int i10 = 0; i10 < levels; i10++) {
            length += this.f84487b.get(i10).length();
        }
        return new f(this.f84486a.substring(length), k6VarSubList);
    }

    private int c(e0<com.google.thirdparty.publicsuffix.b> desiredType) {
        int size = this.f84487b.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strK = f84476g.k(this.f84487b.subList(i10, size));
            if (i10 > 0 && o(desiredType, e0.c((com.google.thirdparty.publicsuffix.b) com.google.thirdparty.publicsuffix.a.f90437b.get(strK)))) {
                return i10 - 1;
            }
            if (o(desiredType, e0.c((com.google.thirdparty.publicsuffix.b) com.google.thirdparty.publicsuffix.a.f90436a.get(strK)))) {
                return i10;
            }
            if (com.google.thirdparty.publicsuffix.a.f90438c.containsKey(strK)) {
                return i10 + 1;
            }
        }
        return -1;
    }

    @y5.a
    public static f d(String domain) {
        domain.getClass();
        return new f(domain);
    }

    public static boolean n(String name) {
        try {
            d(name);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private static boolean o(e0<com.google.thirdparty.publicsuffix.b> desiredType, e0<com.google.thirdparty.publicsuffix.b> actualType) {
        return desiredType.e() ? desiredType.equals(actualType) : actualType.e();
    }

    private int s() {
        int i10 = this.f84488c;
        if (i10 != -2) {
            return i10;
        }
        int iC = c(e0.a());
        this.f84488c = iC;
        return iC;
    }

    private int u() {
        int i10 = this.f84489d;
        if (i10 != -2) {
            return i10;
        }
        int iC = c(e0.f(com.google.thirdparty.publicsuffix.b.REGISTRY));
        this.f84489d = iC;
        return iC;
    }

    private static boolean x(String part, boolean isFinalPart) {
        if (part.length() >= 1 && part.length() <= 63) {
            if (!f84485p.C(com.google.common.base.e.f().P(part))) {
                return false;
            }
            com.google.common.base.e eVar = f84482m;
            if (!eVar.B(part.charAt(0)) && !eVar.B(part.charAt(part.length() - 1))) {
                return (isFinalPart && f84483n.B(part.charAt(0))) ? false : true;
            }
        }
        return false;
    }

    private static boolean y(List<String> parts) {
        int size = parts.size() - 1;
        if (!x(parts.get(size), true)) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!x(parts.get(i10), false)) {
                return false;
            }
        }
        return true;
    }

    public f b(String leftParts) {
        StringBuilder sb2 = new StringBuilder();
        leftParts.getClass();
        sb2.append(leftParts);
        sb2.append(".");
        sb2.append(this.f84486a);
        return d(sb2.toString());
    }

    public boolean e() {
        return this.f84487b.size() > 1;
    }

    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof f) {
            return this.f84486a.equals(((f) object).f84486a);
        }
        return false;
    }

    public boolean f() {
        return s() != -1;
    }

    public boolean g() {
        return u() != -1;
    }

    public boolean h() {
        return s() == 0;
    }

    public int hashCode() {
        return this.f84486a.hashCode();
    }

    public boolean i() {
        return u() == 0;
    }

    public boolean j() {
        return u() == 1;
    }

    public boolean k() {
        return s() == 1;
    }

    public boolean l() {
        return s() > 0;
    }

    public boolean m() {
        return u() > 0;
    }

    public f p() {
        j0.x0(e(), "Domain '%s' has no parent", this.f84486a);
        return a(1);
    }

    public k6<String> q() {
        return this.f84487b;
    }

    @tb.a
    public f r() {
        if (f()) {
            return a(s());
        }
        return null;
    }

    @tb.a
    public f t() {
        if (g()) {
            return a(u());
        }
        return null;
    }

    public String toString() {
        return this.f84486a;
    }

    public f v() {
        if (j()) {
            return this;
        }
        j0.x0(m(), "Not under a registry suffix: %s", this.f84486a);
        return a(u() - 1);
    }

    public f w() {
        if (k()) {
            return this;
        }
        j0.x0(l(), "Not under a public suffix: %s", this.f84486a);
        return a(s() - 1);
    }

    private f(String name, k6<String> parts) {
        j0.e(!parts.isEmpty(), "Cannot create an InternetDomainName with zero parts.");
        this.f84486a = name;
        this.f84487b = parts;
    }
}