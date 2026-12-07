package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatEditText$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class t implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3027a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3031e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatEditText appCompatEditText, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f3027a) {
            throw g.a();
        }
        e.a(propertyReader, this.f3028b, appCompatEditText.getBackgroundTintList());
        e.a(propertyReader, this.f3029c, appCompatEditText.getBackgroundTintMode());
        e.a(propertyReader, this.f3030d, appCompatEditText.getCompoundDrawableTintList());
        e.a(propertyReader, this.f3031e, appCompatEditText.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f3028b = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f3029c = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f3030d = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f3031e = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f3027a = true;
    }
}