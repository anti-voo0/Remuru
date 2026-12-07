package androidx.appcompat.widget;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: AppCompatTextView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class i0 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2837a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2845i;

    /* JADX INFO: compiled from: AppCompatTextView$InspectionCompanion.java */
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
    public void readProperties(@androidx.annotation.o0 AppCompatTextView appCompatTextView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2837a) {
            throw g.a();
        }
        propertyReader.readInt(this.f2838b, appCompatTextView.getAutoSizeMaxTextSize());
        propertyReader.readInt(this.f2839c, appCompatTextView.getAutoSizeMinTextSize());
        propertyReader.readInt(this.f2840d, appCompatTextView.getAutoSizeStepGranularity());
        propertyReader.readIntEnum(this.f2841e, appCompatTextView.getAutoSizeTextType());
        e.a(propertyReader, this.f2842f, appCompatTextView.getBackgroundTintList());
        e.a(propertyReader, this.f2843g, appCompatTextView.getBackgroundTintMode());
        e.a(propertyReader, this.f2844h, appCompatTextView.getCompoundDrawableTintList());
        e.a(propertyReader, this.f2845i, appCompatTextView.getCompoundDrawableTintMode());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2838b = propertyMapper.mapInt("autoSizeMaxTextSize", a.b.T);
        this.f2839c = propertyMapper.mapInt("autoSizeMinTextSize", a.b.U);
        this.f2840d = propertyMapper.mapInt("autoSizeStepGranularity", a.b.W);
        this.f2841e = propertyMapper.mapIntEnum("autoSizeTextType", a.b.X, new a());
        this.f2842f = f.a(propertyMapper, "backgroundTint", a.b.f95512b0);
        this.f2843g = f.a(propertyMapper, "backgroundTintMode", a.b.f95518c0);
        this.f2844h = f.a(propertyMapper, "drawableTint", a.b.f95573l1);
        this.f2845i = f.a(propertyMapper, "drawableTintMode", a.b.f95579m1);
        this.f2837a = true;
    }
}