package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatToggleButton$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class m0 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2915a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2919e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatToggleButton appCompatToggleButton, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2915a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2916b, appCompatToggleButton.getBackgroundTintList());
        e.a(propertyReader, this.f2917c, appCompatToggleButton.getBackgroundTintMode());
        e.a(propertyReader, this.f2918d, appCompatToggleButton.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2919e, appCompatToggleButton.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2916b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2917c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2918d = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2919e = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2915a = true;
    }
}