package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.k;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class h implements e, androidx.constraintlayout.core.state.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k f39683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.h f39685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39686d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39687e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f39688f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f39689g;

    public h(k kVar) {
        this.f39683a = kVar;
    }

    @Override // androidx.constraintlayout.core.state.helpers.e, androidx.constraintlayout.core.state.h
    public androidx.constraintlayout.core.widgets.e a() {
        if (this.f39685c == null) {
            this.f39685c = new androidx.constraintlayout.core.widgets.h();
        }
        return this.f39685c;
    }

    @Override // androidx.constraintlayout.core.state.helpers.e, androidx.constraintlayout.core.state.h
    public void apply() {
        this.f39685c.D2(this.f39684b);
        int i10 = this.f39686d;
        if (i10 != -1) {
            this.f39685c.y2(i10);
            return;
        }
        int i11 = this.f39687e;
        if (i11 != -1) {
            this.f39685c.z2(i11);
        } else {
            this.f39685c.A2(this.f39688f);
        }
    }

    @Override // androidx.constraintlayout.core.state.h
    public void b(androidx.constraintlayout.core.widgets.e eVar) {
        if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
            this.f39685c = (androidx.constraintlayout.core.widgets.h) eVar;
        } else {
            this.f39685c = null;
        }
    }

    @Override // androidx.constraintlayout.core.state.h
    public void c(Object obj) {
        this.f39689g = obj;
    }

    @Override // androidx.constraintlayout.core.state.h
    public e d() {
        return null;
    }

    public h e(Object obj) {
        this.f39686d = -1;
        this.f39687e = this.f39683a.g(obj);
        this.f39688f = 0.0f;
        return this;
    }

    public int f() {
        return this.f39684b;
    }

    public h g(float f10) {
        this.f39686d = -1;
        this.f39687e = -1;
        this.f39688f = f10;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.h
    public Object getKey() {
        return this.f39689g;
    }

    public void h(int i10) {
        this.f39684b = i10;
    }

    public h i(Object obj) {
        this.f39686d = this.f39683a.g(obj);
        this.f39687e = -1;
        this.f39688f = 0.0f;
        return this;
    }
}