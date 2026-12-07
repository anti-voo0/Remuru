package androidx.privacysandbox.ads.adservices.customaudience;

import android.net.Uri;
import androidx.compose.foundation.text.modifiers.k0;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomAudience.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\u0018\u00002\u00020\u0001:\u0001\u001eBe\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b%\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b\"\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001e\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b+\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b.\u00103¨\u00064"}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/a;", "", "Lk3/c;", "buyer", "", "name", "Landroid/net/Uri;", "dailyUpdateUri", "biddingLogicUri", "", "Lk3/a;", "ads", "Ljava/time/Instant;", "activationTime", "expirationTime", "Lk3/b;", "userBiddingSignals", "Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "trustedBiddingSignals", "<init>", "(Lk3/c;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/util/List;Ljava/time/Instant;Ljava/time/Instant;Lk3/b;Landroidx/privacysandbox/ads/adservices/customaudience/i0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lk3/c;", "d", "()Lk3/c;", "b", "Ljava/lang/String;", "g", "c", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "Ljava/util/List;", "()Ljava/util/List;", "f", "Ljava/time/Instant;", "()Ljava/time/Instant;", "h", "Lk3/b;", "i", "()Lk3/b;", "Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "()Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k3.c f61005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f61006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Uri f61007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Uri f61008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<k3.a> f61009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Instant f61010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Instant f61011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final k3.b f61012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final i0 f61013i;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.customaudience.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomAudience.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0019J\u001b\u0010#\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010(R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010.¨\u00060"}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "", "Lk3/c;", "buyer", "", "name", "Landroid/net/Uri;", "dailyUpdateUri", "biddingLogicUri", "", "Lk3/a;", "ads", "<init>", "(Lk3/c;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/util/List;)V", "e", "(Lk3/c;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "h", "(Ljava/lang/String;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "Ljava/time/Instant;", "activationTime", "b", "(Ljava/time/Instant;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "expirationTime", "g", "f", "(Landroid/net/Uri;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "Lk3/b;", "userBiddingSignals", "j", "(Lk3/b;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "trustedBiddingSignals", "i", "(Landroidx/privacysandbox/ads/adservices/customaudience/i0;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "d", "c", "(Ljava/util/List;)Landroidx/privacysandbox/ads/adservices/customaudience/a$a;", "Landroidx/privacysandbox/ads/adservices/customaudience/a;", "a", "()Landroidx/privacysandbox/ads/adservices/customaudience/a;", "Lk3/c;", "Ljava/lang/String;", "Landroid/net/Uri;", "Ljava/util/List;", "Ljava/time/Instant;", "Lk3/b;", "Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "trustedBiddingData", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0551a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private k3.c f61014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private String f61015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private Uri f61016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private Uri f61017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private List<k3.a> f61018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private Instant f61019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private Instant f61020g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private k3.b f61021h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private i0 f61022i;

        public C0551a(@qd.l k3.c buyer, @qd.l String name, @qd.l Uri dailyUpdateUri, @qd.l Uri biddingLogicUri, @qd.l List<k3.a> ads) {
            Intrinsics.p(buyer, "buyer");
            Intrinsics.p(name, "name");
            Intrinsics.p(dailyUpdateUri, "dailyUpdateUri");
            Intrinsics.p(biddingLogicUri, "biddingLogicUri");
            Intrinsics.p(ads, "ads");
            this.f61014a = buyer;
            this.f61015b = name;
            this.f61016c = dailyUpdateUri;
            this.f61017d = biddingLogicUri;
            this.f61018e = ads;
        }

        @qd.l
        public final a a() {
            return new a(this.f61014a, this.f61015b, this.f61016c, this.f61017d, this.f61018e, this.f61019f, this.f61020g, this.f61021h, this.f61022i);
        }

        @qd.l
        public final C0551a b(@qd.l Instant activationTime) {
            Intrinsics.p(activationTime, "activationTime");
            this.f61019f = activationTime;
            return this;
        }

        @qd.l
        public final C0551a c(@qd.l List<k3.a> ads) {
            Intrinsics.p(ads, "ads");
            this.f61018e = ads;
            return this;
        }

        @qd.l
        public final C0551a d(@qd.l Uri biddingLogicUri) {
            Intrinsics.p(biddingLogicUri, "biddingLogicUri");
            this.f61017d = biddingLogicUri;
            return this;
        }

        @qd.l
        public final C0551a e(@qd.l k3.c buyer) {
            Intrinsics.p(buyer, "buyer");
            this.f61014a = buyer;
            return this;
        }

        @qd.l
        public final C0551a f(@qd.l Uri dailyUpdateUri) {
            Intrinsics.p(dailyUpdateUri, "dailyUpdateUri");
            this.f61016c = dailyUpdateUri;
            return this;
        }

        @qd.l
        public final C0551a g(@qd.l Instant expirationTime) {
            Intrinsics.p(expirationTime, "expirationTime");
            this.f61020g = expirationTime;
            return this;
        }

        @qd.l
        public final C0551a h(@qd.l String name) {
            Intrinsics.p(name, "name");
            this.f61015b = name;
            return this;
        }

        @qd.l
        public final C0551a i(@qd.l i0 trustedBiddingSignals) {
            Intrinsics.p(trustedBiddingSignals, "trustedBiddingSignals");
            this.f61022i = trustedBiddingSignals;
            return this;
        }

        @qd.l
        public final C0551a j(@qd.l k3.b userBiddingSignals) {
            Intrinsics.p(userBiddingSignals, "userBiddingSignals");
            this.f61021h = userBiddingSignals;
            return this;
        }
    }

    public a(@qd.l k3.c buyer, @qd.l String name, @qd.l Uri dailyUpdateUri, @qd.l Uri biddingLogicUri, @qd.l List<k3.a> ads, @qd.m Instant instant, @qd.m Instant instant2, @qd.m k3.b bVar, @qd.m i0 i0Var) {
        Intrinsics.p(buyer, "buyer");
        Intrinsics.p(name, "name");
        Intrinsics.p(dailyUpdateUri, "dailyUpdateUri");
        Intrinsics.p(biddingLogicUri, "biddingLogicUri");
        Intrinsics.p(ads, "ads");
        this.f61005a = buyer;
        this.f61006b = name;
        this.f61007c = dailyUpdateUri;
        this.f61008d = biddingLogicUri;
        this.f61009e = ads;
        this.f61010f = instant;
        this.f61011g = instant2;
        this.f61012h = bVar;
        this.f61013i = i0Var;
    }

    @qd.m
    public final Instant a() {
        return this.f61010f;
    }

    @qd.l
    public final List<k3.a> b() {
        return this.f61009e;
    }

    @qd.l
    public final Uri c() {
        return this.f61008d;
    }

    @qd.l
    public final k3.c d() {
        return this.f61005a;
    }

    @qd.l
    public final Uri e() {
        return this.f61007c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f61005a, aVar.f61005a) && Intrinsics.g(this.f61006b, aVar.f61006b) && Intrinsics.g(this.f61010f, aVar.f61010f) && Intrinsics.g(this.f61011g, aVar.f61011g) && Intrinsics.g(this.f61007c, aVar.f61007c) && Intrinsics.g(this.f61012h, aVar.f61012h) && Intrinsics.g(this.f61013i, aVar.f61013i) && Intrinsics.g(this.f61009e, aVar.f61009e);
    }

    @qd.m
    public final Instant f() {
        return this.f61011g;
    }

    @qd.l
    public final String g() {
        return this.f61006b;
    }

    @qd.m
    public final i0 h() {
        return this.f61013i;
    }

    public int hashCode() {
        int iA = k0.a(this.f61006b, this.f61005a.hashCode() * 31, 31);
        Instant instant = this.f61010f;
        int iHashCode = (iA + (instant != null ? instant.hashCode() : 0)) * 31;
        Instant instant2 = this.f61011g;
        int iHashCode2 = (this.f61007c.hashCode() + ((iHashCode + (instant2 != null ? instant2.hashCode() : 0)) * 31)) * 31;
        k3.b bVar = this.f61012h;
        int iHashCode3 = (iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        i0 i0Var = this.f61013i;
        int iHashCode4 = i0Var != null ? i0Var.hashCode() : 0;
        return this.f61009e.hashCode() + ((this.f61008d.hashCode() + ((iHashCode3 + iHashCode4) * 31)) * 31);
    }

    @qd.m
    public final k3.b i() {
        return this.f61012h;
    }

    @qd.l
    public String toString() {
        return "CustomAudience: buyer=" + this.f61008d + ", activationTime=" + this.f61010f + ", expirationTime=" + this.f61011g + ", dailyUpdateUri=" + this.f61007c + ", userBiddingSignals=" + this.f61012h + ", trustedBiddingSignals=" + this.f61013i + ", biddingLogicUri=" + this.f61008d + ", ads=" + this.f61009e;
    }

    public /* synthetic */ a(k3.c cVar, String str, Uri uri, Uri uri2, List list, Instant instant, Instant instant2, k3.b bVar, i0 i0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str, uri, uri2, list, (i10 & 32) != 0 ? null : instant, (i10 & 64) != 0 ? null : instant2, (i10 & 128) != 0 ? null : bVar, (i10 & 256) != 0 ? null : i0Var);
    }
}