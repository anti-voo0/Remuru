package androidx.appcompat.widget;

import android.R;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: SwitchCompat$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class q1 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2982a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2995n;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 SwitchCompat switchCompat, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2982a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2983b, switchCompat.p());
        e.a(propertyReader, this.f2984c, switchCompat.q());
        e.a(propertyReader, this.f2985d, switchCompat.r());
        c1.a(propertyReader, this.f2986e, switchCompat.j());
        c1.a(propertyReader, this.f2987f, switchCompat.k());
        j.a(propertyReader, this.f2988g, switchCompat.m());
        j.a(propertyReader, this.f2989h, switchCompat.n());
        j.a(propertyReader, this.f2990i, switchCompat.w());
        e.a(propertyReader, this.f2991j, switchCompat.x());
        e.a(propertyReader, this.f2992k, switchCompat.y());
        e.a(propertyReader, this.f2993l, switchCompat.z());
        e.a(propertyReader, this.f2994m, switchCompat.A());
        e.a(propertyReader, this.f2995n, switchCompat.B());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2983b = f.a(propertyMapper, "textOff", R.attr.textOff);
        this.f2984c = f.a(propertyMapper, "textOn", R.attr.textOn);
        this.f2985d = f.a(propertyMapper, "thumb", R.attr.thumb);
        this.f2986e = propertyMapper.mapBoolean("showText", a.b.T2);
        this.f2987f = propertyMapper.mapBoolean("splitTrack", a.b.Z2);
        this.f2988g = l.a(propertyMapper, "switchMinWidth", a.b.f95563j3);
        this.f2989h = l.a(propertyMapper, "switchPadding", a.b.f95569k3);
        this.f2990i = l.a(propertyMapper, "thumbTextPadding", a.b.B3);
        this.f2991j = f.a(propertyMapper, "thumbTint", a.b.C3);
        this.f2992k = f.a(propertyMapper, "thumbTintMode", a.b.D3);
        this.f2993l = f.a(propertyMapper, "track", a.b.Y3);
        this.f2994m = f.a(propertyMapper, "trackTint", a.b.Z3);
        this.f2995n = f.a(propertyMapper, "trackTintMode", a.b.f95510a4);
        this.f2982a = true;
    }
}