package androidx.privacysandbox.ads.adservices.adselection;

import android.net.Uri;
import androidx.compose.foundation.layout.c5;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdSelectionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b'\u0010&R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b$\u0010)R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b*\u0010!¨\u0006+"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/a;", "", "Lk3/c;", "seller", "Landroid/net/Uri;", "decisionLogicUri", "", "customAudienceBuyers", "Lk3/b;", "adSelectionSignals", "sellerSignals", "", "perBuyerSignals", "trustedScoringSignalsUri", "<init>", "(Lk3/c;Landroid/net/Uri;Ljava/util/List;Lk3/b;Lk3/b;Ljava/util/Map;Landroid/net/Uri;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lk3/c;", "e", "()Lk3/c;", "b", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lk3/b;", "()Lk3/b;", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k3.c f60977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Uri f60978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<k3.c> f60979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final k3.b f60980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final k3.b f60981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<k3.c, k3.b> f60982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Uri f60983g;

    public a(@qd.l k3.c seller, @qd.l Uri decisionLogicUri, @qd.l List<k3.c> customAudienceBuyers, @qd.l k3.b adSelectionSignals, @qd.l k3.b sellerSignals, @qd.l Map<k3.c, k3.b> perBuyerSignals, @qd.l Uri trustedScoringSignalsUri) {
        Intrinsics.p(seller, "seller");
        Intrinsics.p(decisionLogicUri, "decisionLogicUri");
        Intrinsics.p(customAudienceBuyers, "customAudienceBuyers");
        Intrinsics.p(adSelectionSignals, "adSelectionSignals");
        Intrinsics.p(sellerSignals, "sellerSignals");
        Intrinsics.p(perBuyerSignals, "perBuyerSignals");
        Intrinsics.p(trustedScoringSignalsUri, "trustedScoringSignalsUri");
        this.f60977a = seller;
        this.f60978b = decisionLogicUri;
        this.f60979c = customAudienceBuyers;
        this.f60980d = adSelectionSignals;
        this.f60981e = sellerSignals;
        this.f60982f = perBuyerSignals;
        this.f60983g = trustedScoringSignalsUri;
    }

    @qd.l
    public final k3.b a() {
        return this.f60980d;
    }

    @qd.l
    public final List<k3.c> b() {
        return this.f60979c;
    }

    @qd.l
    public final Uri c() {
        return this.f60978b;
    }

    @qd.l
    public final Map<k3.c, k3.b> d() {
        return this.f60982f;
    }

    @qd.l
    public final k3.c e() {
        return this.f60977a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f60977a, aVar.f60977a) && Intrinsics.g(this.f60978b, aVar.f60978b) && Intrinsics.g(this.f60979c, aVar.f60979c) && Intrinsics.g(this.f60980d, aVar.f60980d) && Intrinsics.g(this.f60981e, aVar.f60981e) && Intrinsics.g(this.f60982f, aVar.f60982f) && Intrinsics.g(this.f60983g, aVar.f60983g);
    }

    @qd.l
    public final k3.b f() {
        return this.f60981e;
    }

    @qd.l
    public final Uri g() {
        return this.f60983g;
    }

    public int hashCode() {
        return this.f60983g.hashCode() + ((this.f60982f.hashCode() + ((this.f60981e.hashCode() + ((this.f60980d.hashCode() + c5.a(this.f60979c, (this.f60978b.hashCode() + (this.f60977a.hashCode() * 31)) * 31, 31)) * 31)) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "AdSelectionConfig: seller=" + this.f60977a + ", decisionLogicUri='" + this.f60978b + "', customAudienceBuyers=" + this.f60979c + ", adSelectionSignals=" + this.f60980d + ", sellerSignals=" + this.f60981e + ", perBuyerSignals=" + this.f60982f + ", trustedScoringSignalsUri=" + this.f60983g;
    }
}