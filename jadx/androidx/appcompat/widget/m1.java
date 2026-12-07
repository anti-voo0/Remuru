package androidx.appcompat.widget;

import android.R;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: SearchView$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class m1 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2920a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2924e;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 SearchView searchView, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2920a) {
            throw g.a();
        }
        j.a(propertyReader, this.f2921b, searchView.o0());
        j.a(propertyReader, this.f2922c, searchView.q0());
        c1.a(propertyReader, this.f2923d, searchView.z0());
        e.a(propertyReader, this.f2924e, searchView.u0());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2921b = l.a(propertyMapper, "imeOptions", R.attr.imeOptions);
        this.f2922c = l.a(propertyMapper, "maxWidth", R.attr.maxWidth);
        this.f2923d = propertyMapper.mapBoolean("iconifiedByDefault", a.b.J1);
        this.f2924e = f.a(propertyMapper, "queryHint", a.b.G2);
        this.f2920a = true;
    }
}