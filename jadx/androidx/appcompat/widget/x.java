package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatImageButton$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class x implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3079a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3083e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatImageButton appCompatImageButton, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f3079a) {
            throw g.a();
        }
        e.a(propertyReader, this.f3080b, appCompatImageButton.getBackgroundTintList());
        e.a(propertyReader, this.f3081c, appCompatImageButton.getBackgroundTintMode());
        e.a(propertyReader, this.f3082d, appCompatImageButton.getImageTintList());
        e.a(propertyReader, this.f3083e, appCompatImageButton.getImageTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f3080b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f3081c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f3082d = f.a(propertyMapper, "tint", a.b.H3);
        this.f3083e = f.a(propertyMapper, "tintMode", a.b.I3);
        this.f3079a = true;
    }
}