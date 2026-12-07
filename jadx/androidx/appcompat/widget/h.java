package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatAutoCompleteTextView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class h implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2785a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2789e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatAutoCompleteTextView appCompatAutoCompleteTextView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2785a) {
            throw g.a();
        }
        e.a(propertyReader, this.f2786b, appCompatAutoCompleteTextView.getBackgroundTintList());
        e.a(propertyReader, this.f2787c, appCompatAutoCompleteTextView.getBackgroundTintMode());
        e.a(propertyReader, this.f2788d, appCompatAutoCompleteTextView.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2789e, appCompatAutoCompleteTextView.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2786b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2787c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2788d = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2789e = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2785a = true;
    }
}