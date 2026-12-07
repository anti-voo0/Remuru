package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import androidx.annotation.x0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebTriggerRegistrationRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/n0;", "", "", "Landroidx/privacysandbox/ads/adservices/measurement/m0;", "webTriggerParams", "Landroid/net/Uri;", "destination", "<init>", "(Ljava/util/List;Landroid/net/Uri;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Landroid/net/Uri;", "()Landroid/net/Uri;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(33)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<m0> f61122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Uri f61123b;

    public n0(@qd.l List<m0> webTriggerParams, @qd.l Uri destination) {
        Intrinsics.p(webTriggerParams, "webTriggerParams");
        Intrinsics.p(destination, "destination");
        this.f61122a = webTriggerParams;
        this.f61123b = destination;
    }

    @qd.l
    public final Uri a() {
        return this.f61123b;
    }

    @qd.l
    public final List<m0> b() {
        return this.f61122a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.g(this.f61122a, n0Var.f61122a) && Intrinsics.g(this.f61123b, n0Var.f61123b);
    }

    public int hashCode() {
        return this.f61123b.hashCode() + (this.f61122a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "WebTriggerRegistrationRequest { WebTriggerParams=" + this.f61122a + ", Destination=" + this.f61123b;
    }
}