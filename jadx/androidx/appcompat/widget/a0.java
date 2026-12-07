package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatMultiAutoCompleteTextView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class a0 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2649a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2653e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatMultiAutoCompleteTextView appCompatMultiAutoCompleteTextView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2649a) {
            throw g.a();
        }
        propertyReader.readObject(this.f2650b, appCompatMultiAutoCompleteTextView.getBackgroundTintList());
        propertyReader.readObject(this.f2651c, appCompatMultiAutoCompleteTextView.getBackgroundTintMode());
        propertyReader.readObject(this.f2652d, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintList());
        propertyReader.readObject(this.f2653e, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2650b = propertyMapper.mapObject("backgroundTint", a.b.f95512b0);
        this.f2651c = propertyMapper.mapObject("backgroundTintMode", a.b.f95518c0);
        this.f2652d = propertyMapper.mapObject("drawableTint", a.b.f95573l1);
        this.f2653e = propertyMapper.mapObject("drawableTintMode", a.b.f95579m1);
        this.f2649a = true;
    }
}