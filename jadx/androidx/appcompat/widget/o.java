package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatCheckBox$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class o implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2945a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2951g;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatCheckBox appCompatCheckBox, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2945a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2946b, appCompatCheckBox.getBackgroundTintList());
        e.a(propertyReader, this.f2947c, appCompatCheckBox.getBackgroundTintMode());
        e.a(propertyReader, this.f2948d, appCompatCheckBox.getButtonTintList());
        e.a(propertyReader, this.f2949e, appCompatCheckBox.getButtonTintMode());
        e.a(propertyReader, this.f2950f, appCompatCheckBox.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2951g, appCompatCheckBox.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2946b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2947c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2948d = f.a(propertyMapper, "buttonTint", a.b.f95599q0);
        this.f2949e = f.a(propertyMapper, "buttonTintMode", a.b.f95604r0);
        this.f2950f = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2951g = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2945a = true;
    }
}