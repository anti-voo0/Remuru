package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.i1;

/* JADX INFO: compiled from: RangedUri.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f51541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51542d;

    public i(@q0 String str, long j10, long j11) {
        this.f51541c = str == null ? "" : str;
        this.f51539a = j10;
        this.f51540b = j11;
    }

    @q0
    public i a(@q0 i iVar, String str) {
        String strF = i1.f(str, this.f51541c);
        if (iVar != null && strF.equals(i1.f(str, iVar.f51541c))) {
            long j10 = this.f51540b;
            if (j10 != -1) {
                long j11 = this.f51539a;
                if (j11 + j10 == iVar.f51539a) {
                    long j12 = iVar.f51540b;
                    return new i(strF, j11, j12 != -1 ? j10 + j12 : -1L);
                }
            }
            long j13 = iVar.f51540b;
            if (j13 != -1) {
                long j14 = iVar.f51539a;
                if (j14 + j13 == this.f51539a) {
                    return new i(strF, j14, j10 != -1 ? j13 + j10 : -1L);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return i1.g(str, this.f51541c);
    }

    public String c(String str) {
        return i1.f(str, this.f51541c);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f51539a == iVar.f51539a && this.f51540b == iVar.f51540b && this.f51541c.equals(iVar.f51541c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f51542d == 0) {
            this.f51542d = this.f51541c.hashCode() + ((((527 + ((int) this.f51539a)) * 31) + ((int) this.f51540b)) * 31);
        }
        return this.f51542d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RangedUri(referenceUri=");
        sb2.append(this.f51541c);
        sb2.append(", start=");
        sb2.append(this.f51539a);
        sb2.append(", length=");
        return android.support.v4.media.session.b.a(sb2, this.f51540b, ")");
    }
}