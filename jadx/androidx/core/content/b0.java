package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.x0;

/* JADX INFO: compiled from: LocusIdCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocusId f42685b;

    /* JADX INFO: compiled from: LocusIdCompat.java */
    @x0(29)
    private static class a {
        private a() {
        }

        static LocusId a(String str) {
            return new LocusId(str);
        }

        static String b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public b0(String str) {
        androidx.core.util.t.q(str, "id cannot be empty");
        this.f42684a = str;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f42685b = a.a(str);
        } else {
            this.f42685b = null;
        }
    }

    private String b() {
        return this.f42684a.length() + "_chars";
    }

    @x0(29)
    public static b0 d(LocusId locusId) {
        androidx.core.util.t.m(locusId, "locusId cannot be null");
        String strB = a.b(locusId);
        androidx.core.util.t.q(strB, "id cannot be empty");
        return new b0(strB);
    }

    public String a() {
        return this.f42684a;
    }

    @x0(29)
    public LocusId c() {
        return this.f42685b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        String str = this.f42684a;
        return str == null ? b0Var.f42684a == null : str.equals(b0Var.f42684a);
    }

    public int hashCode() {
        String str = this.f42684a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("LocusIdCompat["), b(), "]");
    }
}