package androidx.privacysandbox.ads.adservices.adselection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportImpressionRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/x;", "", "", "adSelectionId", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "adSelectionConfig", "<init>", "(JLandroidx/privacysandbox/ads/adservices/adselection/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "()J", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "()Landroidx/privacysandbox/ads/adservices/adselection/a;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f60992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a f60993b;

    public x(long j10, @qd.l a adSelectionConfig) {
        Intrinsics.p(adSelectionConfig, "adSelectionConfig");
        this.f60992a = j10;
        this.f60993b = adSelectionConfig;
    }

    @qd.l
    public final a a() {
        return this.f60993b;
    }

    public final long b() {
        return this.f60992a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f60992a == xVar.f60992a && Intrinsics.g(this.f60993b, xVar.f60993b);
    }

    public int hashCode() {
        return this.f60993b.hashCode() + (Long.hashCode(this.f60992a) * 31);
    }

    @qd.l
    public String toString() {
        return "ReportImpressionRequest: adSelectionId=" + this.f60992a + ", adSelectionConfig=" + this.f60993b;
    }
}