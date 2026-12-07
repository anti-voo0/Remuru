package androidx.media3.common;

import android.os.Bundle;
import com.google.common.collect.k6;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TrackSelectionOverride.java */
/* JADX INFO: loaded from: classes3.dex */
public final class r4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f48580c = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f48581d = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q4 f48582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k6<Integer> f48583b;

    public r4(q4 q4Var, int i10) {
        this(q4Var, k6.J(Integer.valueOf(i10)));
    }

    @androidx.media3.common.util.h1
    public static r4 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f48580c);
        bundle2.getClass();
        q4 q4VarB = q4.b(bundle2);
        int[] intArray = bundle.getIntArray(f48581d);
        intArray.getClass();
        return new r4(q4VarB, com.google.common.primitives.l.c(intArray));
    }

    public int b() {
        return this.f48582a.f48572c;
    }

    @androidx.media3.common.util.h1
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f48580c, this.f48582a.h());
        bundle.putIntArray(f48581d, com.google.common.primitives.l.E(this.f48583b));
        return bundle;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r4.class == obj.getClass()) {
            r4 r4Var = (r4) obj;
            if (this.f48582a.equals(r4Var.f48582a) && this.f48583b.equals(r4Var.f48583b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f48583b.hashCode() * 31) + this.f48582a.hashCode();
    }

    public r4(q4 q4Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= q4Var.f48570a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f48582a = q4Var;
        this.f48583b = k6.z(list);
    }
}