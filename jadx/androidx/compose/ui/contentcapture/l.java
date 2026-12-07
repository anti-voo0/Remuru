package androidx.compose.ui.contentcapture;

import androidx.compose.foundation.h4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006&"}, d2 = {"Landroidx/compose/ui/contentcapture/l;", "", "", "id", "", "timestamp", "Landroidx/compose/ui/contentcapture/m;", "type", "Landroidx/compose/ui/platform/coreshims/e;", "structureCompat", "<init>", "(IJLandroidx/compose/ui/contentcapture/m;Landroidx/compose/ui/platform/coreshims/e;)V", "a", "()I", "b", "()J", "c", "()Landroidx/compose/ui/contentcapture/m;", "d", "()Landroidx/compose/ui/platform/coreshims/e;", "e", "(IJLandroidx/compose/ui/contentcapture/m;Landroidx/compose/ui/platform/coreshims/e;)Landroidx/compose/ui/contentcapture/l;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "g", "J", "i", "Landroidx/compose/ui/contentcapture/m;", "j", "Landroidx/compose/ui/platform/coreshims/e;", "h", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f31827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.platform.coreshims.e f31828d;

    public l(int i10, long j10, @qd.l m mVar, @qd.m androidx.compose.ui.platform.coreshims.e eVar) {
        this.f31825a = i10;
        this.f31826b = j10;
        this.f31827c = mVar;
        this.f31828d = eVar;
    }

    public static l f(l lVar, int i10, long j10, m mVar, androidx.compose.ui.platform.coreshims.e eVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = lVar.f31825a;
        }
        if ((i11 & 2) != 0) {
            j10 = lVar.f31826b;
        }
        if ((i11 & 4) != 0) {
            mVar = lVar.f31827c;
        }
        if ((i11 & 8) != 0) {
            eVar = lVar.f31828d;
        }
        lVar.getClass();
        m mVar2 = mVar;
        return new l(i10, j10, mVar2, eVar);
    }

    public final int a() {
        return this.f31825a;
    }

    public final long b() {
        return this.f31826b;
    }

    @qd.l
    public final m c() {
        return this.f31827c;
    }

    @qd.m
    public final androidx.compose.ui.platform.coreshims.e d() {
        return this.f31828d;
    }

    @qd.l
    public final l e(int i10, long j10, @qd.l m mVar, @qd.m androidx.compose.ui.platform.coreshims.e eVar) {
        return new l(i10, j10, mVar, eVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f31825a == lVar.f31825a && this.f31826b == lVar.f31826b && this.f31827c == lVar.f31827c && Intrinsics.g(this.f31828d, lVar.f31828d);
    }

    public final int g() {
        return this.f31825a;
    }

    @qd.m
    public final androidx.compose.ui.platform.coreshims.e h() {
        return this.f31828d;
    }

    public int hashCode() {
        int iHashCode = (this.f31827c.hashCode() + h4.a(this.f31826b, Integer.hashCode(this.f31825a) * 31, 31)) * 31;
        androidx.compose.ui.platform.coreshims.e eVar = this.f31828d;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final long i() {
        return this.f31826b;
    }

    @qd.l
    public final m j() {
        return this.f31827c;
    }

    @qd.l
    public String toString() {
        return "ContentCaptureEvent(id=" + this.f31825a + ", timestamp=" + this.f31826b + ", type=" + this.f31827c + ", structureCompat=" + this.f31828d + ')';
    }
}