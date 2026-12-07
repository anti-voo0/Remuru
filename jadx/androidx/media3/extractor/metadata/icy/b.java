package androidx.media3.extractor.metadata.icy;

import androidx.annotation.q0;
import androidx.media3.common.f1;
import androidx.media3.common.g1;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.l;
import com.google.common.base.j0;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: IcyHeaders.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements g1.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f55609g = "Icy-MetaData";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f55610h = "1";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f55611i = "IcyHeaders";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f55612j = "icy-br";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f55613k = "icy-genre";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f55614l = "icy-name";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f55615m = "icy-url";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f55616n = "icy-pub";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f55617o = "icy-metaint";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f55619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f55620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final String f55621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f55622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55623f;

    public b(int i10, @q0 String str, @q0 String str2, @q0 String str3, boolean z10, int i11) {
        j0.d(i11 == -1 || i11 > 0);
        this.f55618a = i10;
        this.f55619b = str;
        this.f55620c = str2;
        this.f55621d = str3;
        this.f55622e = z10;
        this.f55623f = i11;
    }

    @q0
    public static b d(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        c0.n("IcyHeaders", "Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        l.a("Invalid bitrate header: ", str4, "IcyHeaders");
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        c0.n("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        l.a("Invalid metadata interval: ", str5, "IcyHeaders");
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        int i14 = i12;
        if (z10) {
            return new b(i10, str, str2, str3, zEquals, i14);
        }
        return null;
    }

    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        String str = this.f55620c;
        if (str != null) {
            bVar.r0(str);
        }
        String str2 = this.f55619b;
        if (str2 != null) {
            bVar.g0(str2);
        }
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f55618a == bVar.f55618a && Objects.equals(this.f55619b, bVar.f55619b) && Objects.equals(this.f55620c, bVar.f55620c) && Objects.equals(this.f55621d, bVar.f55621d) && this.f55622e == bVar.f55622e && this.f55623f == bVar.f55623f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f55618a) * 31;
        String str = this.f55619b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55620c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f55621d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f55622e ? 1 : 0)) * 31) + this.f55623f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f55620c + "\", genre=\"" + this.f55619b + "\", bitrate=" + this.f55618a + ", metadataInterval=" + this.f55623f;
    }
}