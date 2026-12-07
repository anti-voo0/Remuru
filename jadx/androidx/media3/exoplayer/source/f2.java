package androidx.media3.exoplayer.source;

import android.os.Bundle;
import androidx.media3.common.q4;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.util.ArrayList;

/* JADX INFO: compiled from: TrackGroupArray.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class f2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f53196d = "TrackGroupArray";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f2 f53197e = new f2(new q4[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f53198f = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k6<q4> f53200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53201c;

    public f2(q4... q4VarArr) {
        this.f53200b = k6.E(q4VarArr);
        this.f53199a = q4VarArr.length;
        h();
    }

    public static f2 b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f53198f);
        return parcelableArrayList == null ? new f2(new q4[0]) : new f2((q4[]) androidx.media3.common.util.i.d(new e2(), parcelableArrayList).toArray(new q4[0]));
    }

    private void h() {
        int i10 = 0;
        while (i10 < this.f53200b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f53200b.size(); i12++) {
                if (this.f53200b.get(i10).equals(this.f53200b.get(i12))) {
                    androidx.media3.common.util.c0.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public q4 c(int i10) {
        return this.f53200b.get(i10);
    }

    public k6<Integer> d() {
        return k6.z(w7.D(this.f53200b, new c2()));
    }

    public int e(q4 q4Var) {
        int iIndexOf = this.f53200b.indexOf(q4Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f2.class == obj.getClass()) {
            f2 f2Var = (f2) obj;
            if (this.f53199a == f2Var.f53199a && this.f53200b.equals(f2Var.f53200b)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f53199a == 0;
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f53198f, androidx.media3.common.util.i.i(this.f53200b, new d2()));
        return bundle;
    }

    public int hashCode() {
        if (this.f53201c == 0) {
            this.f53201c = this.f53200b.hashCode();
        }
        return this.f53201c;
    }

    public String toString() {
        return this.f53200b.toString();
    }
}