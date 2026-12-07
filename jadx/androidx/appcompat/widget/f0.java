package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatSpinner$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class f0 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2766a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2768c;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatSpinner appCompatSpinner, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2766a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2767b, appCompatSpinner.getBackgroundTintList());
        e.a(propertyReader, this.f2768c, appCompatSpinner.getBackgroundTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2767b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2768c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2766a = true;
    }
}