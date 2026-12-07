package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48567f = "TrackGroup";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f48568g = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f48569h = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final int f48570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final String f48571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final int f48572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m0[] f48573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48574e;

    @androidx.media3.common.util.h1
    public q4(m0... m0VarArr) {
        this("", m0VarArr);
    }

    @androidx.media3.common.util.h1
    public static q4 b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f48568g);
        return new q4(bundle.getString(f48569h, ""), (m0[]) (parcelableArrayList == null ? k6.I() : androidx.media3.common.util.i.d(new p4(), parcelableArrayList)).toArray(new m0[0]));
    }

    private static void e(String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 String str3, int i10) {
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbA.append(str3);
        sbA.append("' (track ");
        sbA.append(i10);
        sbA.append(")");
        androidx.media3.common.util.c0.e("TrackGroup", "", new IllegalStateException(sbA.toString()));
    }

    private static String f(@androidx.annotation.q0 String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int g(int i10) {
        return i10 | 16384;
    }

    private void i() {
        String strF = f(this.f48573d[0].f48316d);
        int i10 = this.f48573d[0].f48318f | 16384;
        int i11 = 1;
        while (true) {
            m0[] m0VarArr = this.f48573d;
            if (i11 >= m0VarArr.length) {
                return;
            }
            if (!strF.equals(f(m0VarArr[i11].f48316d))) {
                m0[] m0VarArr2 = this.f48573d;
                e("languages", m0VarArr2[0].f48316d, m0VarArr2[i11].f48316d, i11);
                return;
            } else {
                m0[] m0VarArr3 = this.f48573d;
                if (i10 != (m0VarArr3[i11].f48318f | 16384)) {
                    e("role flags", Integer.toBinaryString(m0VarArr3[0].f48318f), Integer.toBinaryString(this.f48573d[i11].f48318f), i11);
                    return;
                }
                i11++;
            }
        }
    }

    @androidx.annotation.j
    @androidx.media3.common.util.h1
    public q4 a(String str) {
        return new q4(str, this.f48573d);
    }

    @androidx.media3.common.util.h1
    public m0 c(int i10) {
        return this.f48573d[i10];
    }

    @androidx.media3.common.util.h1
    public int d(m0 m0Var) {
        int i10 = 0;
        while (true) {
            m0[] m0VarArr = this.f48573d;
            if (i10 >= m0VarArr.length) {
                return -1;
            }
            if (m0Var == m0VarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q4.class == obj.getClass()) {
            q4 q4Var = (q4) obj;
            if (this.f48571b.equals(q4Var.f48571b) && Arrays.equals(this.f48573d, q4Var.f48573d)) {
                return true;
            }
        }
        return false;
    }

    @androidx.media3.common.util.h1
    public Bundle h() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f48573d.length);
        for (m0 m0Var : this.f48573d) {
            arrayList.add(m0Var.k());
        }
        bundle.putParcelableArrayList(f48568g, arrayList);
        bundle.putString(f48569h, this.f48571b);
        return bundle;
    }

    public int hashCode() {
        if (this.f48574e == 0) {
            this.f48574e = Arrays.hashCode(this.f48573d) + androidx.compose.foundation.text.modifiers.k0.a(this.f48571b, 527, 31);
        }
        return this.f48574e;
    }

    public String toString() {
        return this.f48571b + ": " + Arrays.toString(this.f48573d);
    }

    @androidx.media3.common.util.h1
    public q4(String str, m0... m0VarArr) {
        com.google.common.base.j0.d(m0VarArr.length > 0);
        this.f48571b = str;
        this.f48573d = m0VarArr;
        this.f48570a = m0VarArr.length;
        String str2 = m0VarArr[0].f48328p;
        this.f48572c = TextUtils.isEmpty(str2) ? h1.n(m0VarArr[0].f48327o) : h1.n(str2);
        i();
    }
}