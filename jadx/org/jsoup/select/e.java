package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: CombiningEvaluator.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<k> f117189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<k> f117190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f117191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f117192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f117193e;

    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class a extends e {
        public a(Collection<k> collection) {
            super(collection);
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            for (int i10 = 0; i10 < this.f117191c; i10++) {
                if (!this.f117190b.get(i10).f(oVar, oVar2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // org.jsoup.select.k
        public boolean g(org.jsoup.nodes.o oVar, org.jsoup.nodes.u uVar) {
            for (int i10 = 0; i10 < this.f117191c; i10++) {
                if (!this.f117190b.get(i10).g(oVar, uVar)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return org.jsoup.internal.w.q(this.f117189a, "");
        }

        a(k... kVarArr) {
            super(Arrays.asList(kVarArr));
        }
    }

    e() {
        this.f117191c = 0;
        this.f117192d = 0;
        this.f117189a = new ArrayList<>();
        this.f117190b = new ArrayList();
    }

    @Override // org.jsoup.select.k
    protected int e() {
        return this.f117192d;
    }

    @Override // org.jsoup.select.k
    protected void i() {
        ArrayList<k> arrayList = this.f117189a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            k kVar = arrayList.get(i10);
            i10++;
            kVar.i();
        }
    }

    @Override // org.jsoup.select.k
    boolean j() {
        return this.f117193e;
    }

    public void k(k kVar) {
        this.f117189a.add(kVar);
        l();
    }

    void l() {
        this.f117191c = this.f117189a.size();
        int i10 = 0;
        this.f117192d = 0;
        ArrayList<k> arrayList = this.f117189a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            k kVar = arrayList.get(i11);
            i11++;
            this.f117192d += kVar.e();
        }
        this.f117190b.clear();
        this.f117190b.addAll(this.f117189a);
        this.f117190b.sort(Comparator.comparingInt(new d()));
        ArrayList<k> arrayList2 = this.f117189a;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            k kVar2 = arrayList2.get(i10);
            i10++;
            if (kVar2.j()) {
                this.f117193e = true;
                return;
            }
        }
    }

    e(Collection<k> collection) {
        this();
        this.f117189a.addAll(collection);
        l();
    }

    /* JADX INFO: compiled from: CombiningEvaluator.java */
    public static final class b extends e {
        public b(Collection<k> collection) {
            if (this.f117191c > 1) {
                this.f117189a.add(new a(collection));
            } else {
                this.f117189a.addAll(collection);
            }
            l();
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            for (int i10 = 0; i10 < this.f117191c; i10++) {
                if (this.f117190b.get(i10).f(oVar, oVar2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.select.k
        public boolean g(org.jsoup.nodes.o oVar, org.jsoup.nodes.u uVar) {
            for (int i10 = 0; i10 < this.f117191c; i10++) {
                if (this.f117190b.get(i10).g(oVar, uVar)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return org.jsoup.internal.w.q(this.f117189a, ", ");
        }

        b(k... kVarArr) {
            this(Arrays.asList(kVarArr));
        }

        b() {
        }
    }
}