package androidx.appcompat.widget;

import android.R;
import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.annotation.c1;
import d.a;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: LinearLayoutCompat$InspectionCompanion.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@androidx.annotation.x0(29)
public final class g1 implements InspectionCompanion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2772a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2781j;

    /* JADX INFO: compiled from: LinearLayoutCompat$InspectionCompanion.java */
    class a implements IntFunction<String> {
        a() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(int i10) {
            return i10 != 0 ? i10 != 1 ? String.valueOf(i10) : "vertical" : "horizontal";
        }
    }

    /* JADX INFO: compiled from: LinearLayoutCompat$InspectionCompanion.java */
    class b implements IntFunction<Set<String>> {
        b() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<String> apply(int i10) {
            HashSet hashSet = new HashSet();
            if (i10 == 0) {
                hashSet.add("none");
            }
            if (i10 == 1) {
                hashSet.add("beginning");
            }
            if (i10 == 2) {
                hashSet.add("middle");
            }
            if (i10 == 4) {
                hashSet.add("end");
            }
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void readProperties(@androidx.annotation.o0 LinearLayoutCompat linearLayoutCompat, @androidx.annotation.o0 PropertyReader propertyReader) {
        if (!this.f2772a) {
            throw g.a();
        }
        c1.a(propertyReader, this.f2773b, linearLayoutCompat.L());
        propertyReader.readInt(this.f2774c, linearLayoutCompat.x());
        d1.a(propertyReader, this.f2775d, linearLayoutCompat.C());
        propertyReader.readIntEnum(this.f2776e, linearLayoutCompat.F());
        e1.a(propertyReader, this.f2777f, linearLayoutCompat.J());
        e.a(propertyReader, this.f2778g, linearLayoutCompat.z());
        propertyReader.readInt(this.f2779h, linearLayoutCompat.A());
        c1.a(propertyReader, this.f2780i, linearLayoutCompat.M());
        f1.a(propertyReader, this.f2781j, linearLayoutCompat.G());
    }

    public void mapProperties(@androidx.annotation.o0 PropertyMapper propertyMapper) {
        this.f2773b = propertyMapper.mapBoolean("baselineAligned", R.attr.baselineAligned);
        this.f2774c = propertyMapper.mapInt("baselineAlignedChildIndex", R.attr.baselineAlignedChildIndex);
        this.f2775d = propertyMapper.mapGravity("gravity", R.attr.gravity);
        this.f2776e = propertyMapper.mapIntEnum("orientation", R.attr.orientation, new a());
        this.f2777f = a1.a(propertyMapper, "weightSum", R.attr.weightSum);
        this.f2778g = f.a(propertyMapper, "divider", a.b.f95513b1);
        this.f2779h = propertyMapper.mapInt("dividerPadding", a.b.f95525d1);
        this.f2780i = propertyMapper.mapBoolean("measureWithLargestChild", a.b.f95568k2);
        this.f2781j = b1.a(propertyMapper, "showDividers", a.b.S2, new b());
        this.f2772a = true;
    }
}