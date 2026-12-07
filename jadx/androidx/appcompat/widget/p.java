package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatCheckedTextView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class p implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2952a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2958g;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatCheckedTextView appCompatCheckedTextView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2952a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2953b, appCompatCheckedTextView.getBackgroundTintList());
        e.a(propertyReader, this.f2954c, appCompatCheckedTextView.getBackgroundTintMode());
        e.a(propertyReader, this.f2955d, appCompatCheckedTextView.getCheckMarkTintList());
        e.a(propertyReader, this.f2956e, appCompatCheckedTextView.getCheckMarkTintMode());
        e.a(propertyReader, this.f2957f, appCompatCheckedTextView.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2958g, appCompatCheckedTextView.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2953b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2954c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2955d = f.a(propertyMapper, "checkMarkTint", a.b.f95614t0);
        this.f2956e = f.a(propertyMapper, "checkMarkTintMode", a.b.f95619u0);
        this.f2957f = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2958g = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2952a = true;
    }
}