package org.jsoup.select;

import androidx.camera.camera2.internal.q2;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: NodeEvaluator.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class l extends k {

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class a extends l {
        a() {
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.l
        boolean k(org.jsoup.nodes.v vVar) {
            return org.jsoup.internal.w.k(vVar.v0());
        }

        public String toString() {
            return ":blank";
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class b extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117222a;

        public b(String str) {
            this.f117222a = org.jsoup.internal.g.a(org.jsoup.internal.w.u(str));
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.l
        boolean k(org.jsoup.nodes.v vVar) {
            return org.jsoup.internal.g.a(vVar.v0()).contains(this.f117222a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f117222a);
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class c extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<? extends org.jsoup.nodes.v> f117223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f117224b;

        c(Class<? extends org.jsoup.nodes.v> cls, String str) {
            this.f117223a = cls;
            this.f117224b = q2.a("::", str);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.l
        boolean k(org.jsoup.nodes.v vVar) {
            return this.f117223a.isInstance(vVar);
        }

        public String toString() {
            return this.f117224b;
        }
    }

    /* JADX INFO: compiled from: NodeEvaluator.java */
    static class d extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f117225a;

        protected d(Pattern pattern) {
            this.f117225a = pattern;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.l
        boolean k(org.jsoup.nodes.v vVar) {
            return this.f117225a.matcher(vVar.v0()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f117225a);
        }
    }

    l() {
    }

    @Override // org.jsoup.select.k
    public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        return k(oVar2);
    }

    @Override // org.jsoup.select.k
    boolean g(org.jsoup.nodes.o oVar, org.jsoup.nodes.u uVar) {
        return k(uVar);
    }

    @Override // org.jsoup.select.k
    boolean j() {
        return true;
    }

    abstract boolean k(org.jsoup.nodes.v vVar);
}