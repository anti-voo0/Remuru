package org.jsoup.select;

import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Evaluator.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k {

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class a extends k {
        @Override // org.jsoup.select.k
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class a0 extends d0 {
        public a0() {
            super(0, 1);
        }

        @Override // org.jsoup.select.k.q
        public String toString() {
            return ":last-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117198a;

        public b(String str) {
            this.f117198a = str;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 2;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117198a);
        }

        public String toString() {
            return String.format("[%s]", this.f117198a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class b0 extends q {
        public b0(int i10, int i11) {
            super(i10, i11);
        }

        @Override // org.jsoup.select.k.q
        protected int k(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.b2() + 1;
        }

        @Override // org.jsoup.select.k.q
        protected String l() {
            return "nth-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class c extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f117199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f117200b;

        public c(String str, String str2) {
            this(str, str2, true);
        }

        public c(String str, String str2, boolean z10) {
            org.jsoup.helper.k.n(str);
            org.jsoup.helper.k.n(str2);
            this.f117199a = org.jsoup.internal.g.b(str);
            boolean z11 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z11 ? androidx.core.content.g.a(str2, 1, 1) : str2;
            this.f117200b = z10 ? org.jsoup.internal.g.b(str2) : org.jsoup.internal.g.c(str2, z11);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class c0 extends q {
        public c0(int i10, int i11) {
            super(i10, i11);
        }

        @Override // org.jsoup.select.k.q
        protected int k(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            if (oVar2.h3() == null) {
                return 0;
            }
            return oVar2.h3().G1() - oVar2.b2();
        }

        @Override // org.jsoup.select.k.q
        protected String l() {
            return "nth-last-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class d extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117201a;

        public d(String str) {
            org.jsoup.helper.k.q(str);
            this.f117201a = org.jsoup.internal.g.a(str);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            Iterator<org.jsoup.nodes.a> it = oVar2.n().l().iterator();
            while (it.hasNext()) {
                if (org.jsoup.internal.g.a(it.next().getKey()).startsWith(this.f117201a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f117201a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static class d0 extends q {
        public d0(int i10, int i11) {
            super(i10, i11);
        }

        @Override // org.jsoup.select.k.q
        protected int k(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            int i10 = 0;
            if (oVar2.h3() == null) {
                return 0;
            }
            for (org.jsoup.nodes.o oVarP0 = oVar2; oVarP0 != null; oVarP0 = oVarP0.p0()) {
                if (oVarP0.w0().equals(oVar2.w0())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // org.jsoup.select.k.q
        protected String l() {
            return "nth-last-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2, true);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 3;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117199a) && this.f117200b.equalsIgnoreCase(oVar2.l(this.f117199a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f117199a, this.f117200b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static class e0 extends q {
        public e0(int i10, int i11) {
            super(i10, i11);
        }

        @Override // org.jsoup.select.k.q
        protected int k(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            if (oVarH3 == null) {
                return 0;
            }
            int iX = oVarH3.x();
            int i10 = 0;
            for (int i11 = 0; i11 < iX; i11++) {
                org.jsoup.nodes.v vVarW = oVarH3.w(i11);
                if (vVarW.w0().equals(oVar2.w0())) {
                    i10++;
                }
                if (vVarW == oVar2) {
                    return i10;
                }
            }
            return i10;
        }

        @Override // org.jsoup.select.k.q
        protected String l() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class f extends c {
        public f(String str, String str2) {
            super(str, str2, true);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117199a) && org.jsoup.internal.g.a(oVar2.l(this.f117199a)).contains(this.f117200b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f117199a, this.f117200b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class f0 extends k {
        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            return (oVarH3 == null || (oVarH3 instanceof org.jsoup.nodes.f) || !oVar2.T3().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class g extends c {
        public g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117199a) && org.jsoup.internal.g.a(oVar2.l(this.f117199a)).endsWith(this.f117200b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f117199a, this.f117200b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class g0 extends k {
        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            if (oVarH3 != null && !(oVarH3 instanceof org.jsoup.nodes.f)) {
                int i10 = 0;
                for (org.jsoup.nodes.o oVarI2 = oVarH3.i2(); oVarI2 != null; oVarI2 = oVarI2.p0()) {
                    if (oVarI2.w0().equals(oVar2.w0())) {
                        i10++;
                    }
                    if (i10 > 1) {
                        break;
                    }
                }
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class h extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f117202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pattern f117203b;

        public h(String str, Pattern pattern) {
            this.f117202a = org.jsoup.internal.g.b(str);
            this.f117203b = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117202a) && this.f117203b.matcher(oVar2.l(this.f117202a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f117202a, this.f117203b.toString());
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class h0 extends k {
        @Override // org.jsoup.select.k
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            if (oVar instanceof org.jsoup.nodes.f) {
                oVar = oVar.i2();
            }
            return oVar2 == oVar;
        }

        public String toString() {
            return ":root";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2, true);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 3;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return !this.f117200b.equalsIgnoreCase(oVar2.l(this.f117199a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f117199a, this.f117200b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    @Deprecated
    public static final class i0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static boolean f117204a;

        public i0() {
            if (f117204a) {
                return;
            }
            f117204a = true;
            System.err.println("WARNING: :matchText selector is deprecated and will be removed in a future version. Use Element#selectNodes(String, Class) with selector ::textnode and class TextNode instead.");
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return -1;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            if (oVar2 instanceof org.jsoup.nodes.z) {
                return true;
            }
            for (org.jsoup.nodes.b0 b0Var : oVar2.c4()) {
                org.jsoup.nodes.z zVar = new org.jsoup.nodes.z(org.jsoup.parser.t.y(oVar2.X3(), oVar2.W3().p(), org.jsoup.parser.q.f117133d), oVar2.q(), oVar2.n());
                b0Var.R0(zVar);
                zVar.o1(b0Var);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.e0(this.f117199a) && org.jsoup.internal.g.a(oVar2.l(this.f117199a)).startsWith(this.f117200b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f117199a, this.f117200b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class j0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f117205a;

        public j0(Pattern pattern) {
            this.f117205a = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return this.f117205a.matcher(oVar2.a4()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f117205a);
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C1290k extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117206a;

        public C1290k(String str) {
            this.f117206a = str;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.L2(this.f117206a);
        }

        public String toString() {
            return String.format(".%s", this.f117206a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class k0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f117207a;

        public k0(Pattern pattern) {
            this.f117207a = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 7;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return this.f117207a.matcher(oVar2.f3()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f117207a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class l extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117208a;

        public l(String str) {
            this.f117208a = org.jsoup.internal.g.a(str);
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return org.jsoup.internal.g.a(oVar2.S1()).contains(this.f117208a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f117208a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class l0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f117209a;

        public l0(Pattern pattern) {
            this.f117209a = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 7;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return this.f117209a.matcher(oVar2.i4()).find();
        }

        public String toString() {
            return String.format(":matchesWholeOwnText(%s)", this.f117209a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class m extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117210a;

        public m(String str) {
            this.f117210a = org.jsoup.internal.g.a(org.jsoup.internal.w.u(str));
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return org.jsoup.internal.g.a(oVar2.f3()).contains(this.f117210a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f117210a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class m0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f117211a;

        public m0(Pattern pattern) {
            this.f117211a = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return this.f117211a.matcher(oVar2.j4()).find();
        }

        public String toString() {
            return String.format(":matchesWholeText(%s)", this.f117211a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class n extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117212a;

        public n(String str) {
            this.f117212a = org.jsoup.internal.g.a(org.jsoup.internal.w.u(str));
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return org.jsoup.internal.g.a(oVar2.a4()).contains(this.f117212a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f117212a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class n0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117213a;

        public n0(String str) {
            this.f117213a = str;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.o0(this.f117213a);
        }

        public String toString() {
            return String.format("%s", this.f117213a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class o extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117214a;

        public o(String str) {
            this.f117214a = str;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.i4().contains(this.f117214a);
        }

        public String toString() {
            return String.format(":containsWholeOwnText(%s)", this.f117214a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class o0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117215a;

        public o0(String str) {
            this.f117215a = str;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.w0().endsWith(this.f117215a);
        }

        public String toString() {
            return String.format("*|%s", this.f117215a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class p extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117216a;

        public p(String str) {
            this.f117216a = str;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.j4().contains(this.f117216a);
        }

        public String toString() {
            return String.format(":containsWholeText(%s)", this.f117216a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class p0 extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117217a;

        public p0(String str) {
            this.f117217a = str;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.w0().startsWith(this.f117217a);
        }

        public String toString() {
            return String.format("%s|*", this.f117217a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class r extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117220a;

        public r(String str) {
            this.f117220a = str;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 2;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return this.f117220a.equals(oVar2.Q2());
        }

        public String toString() {
            return String.format("#%s", this.f117220a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class s extends t {
        public s(int i10) {
            super(i10);
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.b2() == this.f117221a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f117221a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class t extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f117221a;

        public t(int i10) {
            this.f117221a = i10;
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class u extends t {
        public u(int i10) {
            super(i10);
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar2.b2() > this.f117221a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f117221a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class v extends t {
        public v(int i10) {
            super(i10);
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar != oVar2 && oVar2.b2() < this.f117221a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f117221a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class w extends k {
        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            for (org.jsoup.nodes.v vVarX = oVar2.X(); vVarX != null; vVarX = vVarX.q0()) {
                if (vVarX instanceof org.jsoup.nodes.b0) {
                    if (!((org.jsoup.nodes.b0) vVarX).o1()) {
                        return false;
                    }
                } else if (!(vVarX instanceof org.jsoup.nodes.d) && !(vVarX instanceof org.jsoup.nodes.c0) && !(vVarX instanceof org.jsoup.nodes.g)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class x extends k {
        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            return (oVarH3 == null || (oVarH3 instanceof org.jsoup.nodes.f) || oVar2 != oVarH3.i2()) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class y extends e0 {
        public y() {
            super(0, 1);
        }

        @Override // org.jsoup.select.k.q
        public String toString() {
            return ":first-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class z extends k {
        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            return (oVarH3 == null || (oVarH3 instanceof org.jsoup.nodes.f) || oVar2 != oVarH3.b3()) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    protected k() {
    }

    Predicate<org.jsoup.nodes.v> c(final org.jsoup.nodes.o oVar) {
        return new Predicate() { // from class: org.jsoup.select.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f117194a.h(oVar, (org.jsoup.nodes.v) obj);
            }
        };
    }

    public Predicate<org.jsoup.nodes.o> d(final org.jsoup.nodes.o oVar) {
        return new Predicate() { // from class: org.jsoup.select.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f117196a.f(oVar, (org.jsoup.nodes.o) obj);
            }
        };
    }

    protected int e() {
        return 5;
    }

    public abstract boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2);

    boolean g(org.jsoup.nodes.o oVar, org.jsoup.nodes.u uVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
        if (vVar instanceof org.jsoup.nodes.o) {
            return f(oVar, (org.jsoup.nodes.o) vVar);
        }
        if ((vVar instanceof org.jsoup.nodes.u) && j()) {
            return g(oVar, (org.jsoup.nodes.u) vVar);
        }
        return false;
    }

    protected void i() {
    }

    boolean j() {
        return false;
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class q extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f117218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f117219b;

        public q(int i10, int i11) {
            this.f117218a = i10;
            this.f117219b = i11;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            org.jsoup.nodes.o oVarH3 = oVar2.h3();
            if (oVarH3 == null || (oVarH3 instanceof org.jsoup.nodes.f)) {
                return false;
            }
            int iK = k(oVar, oVar2);
            int i10 = this.f117218a;
            if (i10 == 0) {
                return iK == this.f117219b;
            }
            int i11 = iK - this.f117219b;
            return i11 * i10 >= 0 && i11 % i10 == 0;
        }

        protected abstract int k(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2);

        protected abstract String l();

        public String toString() {
            return String.format(this.f117218a == 0 ? ":%s(%3$d)" : this.f117219b == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)", l(), Integer.valueOf(this.f117218a), Integer.valueOf(this.f117219b));
        }

        public q(int i10) {
            this(0, i10);
        }
    }
}