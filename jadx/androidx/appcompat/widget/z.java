package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatImageView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class z implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3102a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3106e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatImageView appCompatImageView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f3102a) {
            throw g.a();
        }
        e.a(propertyReader, this.f3103b, appCompatImageView.getBackgroundTintList());
        e.a(propertyReader, this.f3104c, appCompatImageView.getBackgroundTintMode());
        e.a(propertyReader, this.f3105d, appCompatImageView.getImageTintList());
        e.a(propertyReader, this.f3106e, appCompatImageView.getImageTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f3103b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f3104c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f3105d = f.a(propertyMapper, "tint", a.b.H3);
        this.f3106e = f.a(propertyMapper, "tintMode", a.b.I3);
        this.f3102a = true;
    }
}