package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: BaseUrl.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51485e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f51486f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f51487g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51491d;

    public b(String str) {
        this(str, str, Integer.MIN_VALUE, 1);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f51490c == bVar.f51490c && this.f51491d == bVar.f51491d && Objects.equals(this.f51488a, bVar.f51488a) && Objects.equals(this.f51489b, bVar.f51489b);
    }

    public int hashCode() {
        return Objects.hash(this.f51488a, this.f51489b, Integer.valueOf(this.f51490c), Integer.valueOf(this.f51491d));
    }

    public b(String str, String str2, int i10, int i11) {
        this.f51488a = str;
        this.f51489b = str2;
        this.f51490c = i10;
        this.f51491d = i11;
    }
}