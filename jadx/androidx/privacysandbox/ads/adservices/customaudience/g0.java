package androidx.privacysandbox.ads.adservices.customaudience;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JoinCustomAudienceRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/g0;", "", "Landroidx/privacysandbox/ads/adservices/customaudience/a;", "customAudience", "<init>", "(Landroidx/privacysandbox/ads/adservices/customaudience/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/privacysandbox/ads/adservices/customaudience/a;", "()Landroidx/privacysandbox/ads/adservices/customaudience/a;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f61025a;

    public g0(@qd.l a customAudience) {
        Intrinsics.p(customAudience, "customAudience");
        this.f61025a = customAudience;
    }

    @qd.l
    public final a a() {
        return this.f61025a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return Intrinsics.g(this.f61025a, ((g0) obj).f61025a);
        }
        return false;
    }

    public int hashCode() {
        return this.f61025a.hashCode();
    }

    @qd.l
    public String toString() {
        return "JoinCustomAudience: customAudience=" + this.f61025a;
    }
}