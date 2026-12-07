package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: Toolbar$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class c2 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2678a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2698u;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 Toolbar toolbar, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2678a) {
            throw g.a();
        }
        propertyReader.readObject(this.f2679b, toolbar.t());
        propertyReader.readObject(this.f2680c, toolbar.u());
        propertyReader.readInt(this.f2681d, toolbar.v());
        propertyReader.readInt(this.f2682e, toolbar.w());
        propertyReader.readInt(this.f2683f, toolbar.x());
        propertyReader.readInt(this.f2684g, toolbar.y());
        propertyReader.readInt(this.f2685h, toolbar.z());
        propertyReader.readInt(this.f2686i, toolbar.A());
        propertyReader.readObject(this.f2687j, toolbar.H());
        propertyReader.readObject(this.f2688k, toolbar.I());
        propertyReader.readObject(this.f2689l, toolbar.J());
        propertyReader.readObject(this.f2690m, toolbar.M());
        propertyReader.readObject(this.f2691n, toolbar.N());
        a2.a(propertyReader, this.f2692o, toolbar.R());
        propertyReader.readObject(this.f2693p, toolbar.S());
        propertyReader.readObject(this.f2694q, toolbar.U());
        propertyReader.readInt(this.f2695r, toolbar.V());
        propertyReader.readInt(this.f2696s, toolbar.W());
        propertyReader.readInt(this.f2697t, toolbar.X());
        propertyReader.readInt(this.f2698u, toolbar.Y());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2679b = propertyMapper.mapObject("collapseContentDescription", a.b.f95644z0);
        this.f2680c = propertyMapper.mapObject("collapseIcon", a.b.A0);
        this.f2681d = propertyMapper.mapInt("contentInsetEnd", a.b.O0);
        this.f2682e = propertyMapper.mapInt("contentInsetEndWithActions", a.b.P0);
        this.f2683f = propertyMapper.mapInt("contentInsetLeft", a.b.Q0);
        this.f2684g = propertyMapper.mapInt("contentInsetRight", a.b.R0);
        this.f2685h = propertyMapper.mapInt("contentInsetStart", a.b.S0);
        this.f2686i = propertyMapper.mapInt("contentInsetStartWithNavigation", a.b.T0);
        this.f2687j = propertyMapper.mapObject("logo", a.b.f95550h2);
        this.f2688k = propertyMapper.mapObject("logoDescription", a.b.f95556i2);
        this.f2689l = propertyMapper.mapObject("menu", a.b.f95574l2);
        this.f2690m = propertyMapper.mapObject("navigationContentDescription", a.b.f95586n2);
        this.f2691n = propertyMapper.mapObject("navigationIcon", a.b.f95591o2);
        this.f2692o = b2.a(propertyMapper, "popupTheme", a.b.A2);
        this.f2693p = propertyMapper.mapObject("subtitle", a.b.f95533e3);
        this.f2694q = propertyMapper.mapObject("title", a.b.J3);
        this.f2695r = propertyMapper.mapInt("titleMarginBottom", a.b.L3);
        this.f2696s = propertyMapper.mapInt("titleMarginEnd", a.b.M3);
        this.f2697t = propertyMapper.mapInt("titleMarginStart", a.b.N3);
        this.f2698u = propertyMapper.mapInt("titleMarginTop", a.b.O3);
        this.f2678a = true;
    }
}