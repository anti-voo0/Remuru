package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: AppCompatButton$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class n implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2925a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2933i;

    /* JADX INFO: compiled from: AppCompatButton$InspectionCompanion.java */
    class a implements IntFunction<String> {
        a() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(int i10) {
            return i10 != 0 ? i10 != 1 ? String.valueOf(i10) : "uniform" : "none";
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 AppCompatButton appCompatButton, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2925a) {
            throw g.a();
        }
        j.a(propertyReader, this.f2926b, appCompatButton.getAutoSizeMaxTextSize());
        j.a(propertyReader, this.f2927c, appCompatButton.getAutoSizeMinTextSize());
        j.a(propertyReader, this.f2928d, appCompatButton.getAutoSizeStepGranularity());
        k.a(propertyReader, this.f2929e, appCompatButton.getAutoSizeTextType());
        e.a(propertyReader, this.f2930f, appCompatButton.getBackgroundTintList());
        e.a(propertyReader, this.f2931g, appCompatButton.getBackgroundTintMode());
        e.a(propertyReader, this.f2932h, appCompatButton.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2933i, appCompatButton.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2926b = l.a(propertyMapper, "autoSizeMaxTextSize", a.b.T);
        this.f2927c = l.a(propertyMapper, "autoSizeMinTextSize", a.b.U);
        this.f2928d = l.a(propertyMapper, "autoSizeStepGranularity", a.b.W);
        this.f2929e = m.a(propertyMapper, "autoSizeTextType", a.b.X, new a());
        this.f2930f = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2931g = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2932h = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2933i = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2925a = true;
    }
}