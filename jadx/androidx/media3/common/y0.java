package androidx.media3.common;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f49188c = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f49189d = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f49190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49191b;

    public y0(@androidx.annotation.q0 String str, String str2) {
        this.f49190a = androidx.media3.common.util.r1.Q1(str);
        this.f49191b = str2;
    }

    public static y0 a(Bundle bundle) {
        String string = bundle.getString(f49188c);
        String string2 = bundle.getString(f49189d);
        string2.getClass();
        return new y0(string, string2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f49190a;
        if (str != null) {
            bundle.putString(f49188c, str);
        }
        bundle.putString(f49189d, this.f49191b);
        return bundle;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            y0 y0Var = (y0) obj;
            if (Objects.equals(this.f49190a, y0Var.f49190a) && Objects.equals(this.f49191b, y0Var.f49191b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f49191b.hashCode() * 31;
        String str = this.f49190a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}