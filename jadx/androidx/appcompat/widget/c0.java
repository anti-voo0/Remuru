package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatRadioButton$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class c0 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2671a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2677g;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatRadioButton appCompatRadioButton, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2671a) {
            throw g.a();
        }
        propertyReader.readObject(this.f2672b, appCompatRadioButton.getBackgroundTintList());
        propertyReader.readObject(this.f2673c, appCompatRadioButton.getBackgroundTintMode());
        propertyReader.readObject(this.f2674d, appCompatRadioButton.getButtonTintList());
        propertyReader.readObject(this.f2675e, appCompatRadioButton.getButtonTintMode());
        propertyReader.readObject(this.f2676f, appCompatRadioButton.getCompoundDrawableTintList());
        propertyReader.readObject(this.f2677g, appCompatRadioButton.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2672b = propertyMapper.mapObject("backgroundTint", a.b.f95512b0);
        this.f2673c = propertyMapper.mapObject("backgroundTintMode", a.b.f95518c0);
        this.f2674d = propertyMapper.mapObject("buttonTint", a.b.f95599q0);
        this.f2675e = propertyMapper.mapObject("buttonTintMode", a.b.f95604r0);
        this.f2676f = propertyMapper.mapObject("drawableTint", a.b.f95573l1);
        this.f2677g = propertyMapper.mapObject("drawableTintMode", a.b.f95579m1);
        this.f2671a = true;
    }
}