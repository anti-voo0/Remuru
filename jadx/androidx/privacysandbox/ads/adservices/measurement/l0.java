package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.x0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSourceRegistrationRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u0018\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/l0;", "", "", "Landroidx/privacysandbox/ads/adservices/measurement/k0;", "webSourceParams", "Landroid/net/Uri;", "topOriginUri", "Landroid/view/InputEvent;", "inputEvent", "appDestination", "webDestination", "verifiedDestination", "<init>", "(Ljava/util/List;Landroid/net/Uri;Landroid/view/InputEvent;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "b", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "Landroid/view/InputEvent;", "()Landroid/view/InputEvent;", "d", "e", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(33)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<k0> f61108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Uri f61109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final InputEvent f61110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Uri f61111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Uri f61112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Uri f61113f;

    /* JADX INFO: compiled from: WebSourceRegistrationRequest.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/l0$a;", "", "", "Landroidx/privacysandbox/ads/adservices/measurement/k0;", "webSourceParams", "Landroid/net/Uri;", "topOriginUri", "<init>", "(Ljava/util/List;Landroid/net/Uri;)V", "Landroid/view/InputEvent;", "inputEvent", "c", "(Landroid/view/InputEvent;)Landroidx/privacysandbox/ads/adservices/measurement/l0$a;", "appDestination", "b", "(Landroid/net/Uri;)Landroidx/privacysandbox/ads/adservices/measurement/l0$a;", "webDestination", "e", "verifiedDestination", "d", "Landroidx/privacysandbox/ads/adservices/measurement/l0;", "a", "()Landroidx/privacysandbox/ads/adservices/measurement/l0;", "Ljava/util/List;", "Landroid/net/Uri;", "Landroid/view/InputEvent;", "f", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<k0> f61114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Uri f61115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private InputEvent f61116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private Uri f61117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private Uri f61118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private Uri f61119f;

        public a(@qd.l List<k0> webSourceParams, @qd.l Uri topOriginUri) {
            Intrinsics.p(webSourceParams, "webSourceParams");
            Intrinsics.p(topOriginUri, "topOriginUri");
            this.f61114a = webSourceParams;
            this.f61115b = topOriginUri;
        }

        @qd.l
        public final l0 a() {
            return new l0(this.f61114a, this.f61115b, this.f61116c, this.f61117d, this.f61118e, this.f61119f);
        }

        @qd.l
        public final a b(@qd.m Uri uri) {
            this.f61117d = uri;
            return this;
        }

        @qd.l
        public final a c(@qd.l InputEvent inputEvent) {
            Intrinsics.p(inputEvent, "inputEvent");
            this.f61116c = inputEvent;
            return this;
        }

        @qd.l
        public final a d(@qd.m Uri uri) {
            this.f61119f = uri;
            return this;
        }

        @qd.l
        public final a e(@qd.m Uri uri) {
            this.f61118e = uri;
            return this;
        }
    }

    public l0(@qd.l List<k0> webSourceParams, @qd.l Uri topOriginUri, @qd.m InputEvent inputEvent, @qd.m Uri uri, @qd.m Uri uri2, @qd.m Uri uri3) {
        Intrinsics.p(webSourceParams, "webSourceParams");
        Intrinsics.p(topOriginUri, "topOriginUri");
        this.f61108a = webSourceParams;
        this.f61109b = topOriginUri;
        this.f61110c = inputEvent;
        this.f61111d = uri;
        this.f61112e = uri2;
        this.f61113f = uri3;
    }

    @qd.m
    public final Uri a() {
        return this.f61111d;
    }

    @qd.m
    public final InputEvent b() {
        return this.f61110c;
    }

    @qd.l
    public final Uri c() {
        return this.f61109b;
    }

    @qd.m
    public final Uri d() {
        return this.f61113f;
    }

    @qd.m
    public final Uri e() {
        return this.f61112e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.g(this.f61108a, l0Var.f61108a) && Intrinsics.g(this.f61112e, l0Var.f61112e) && Intrinsics.g(this.f61111d, l0Var.f61111d) && Intrinsics.g(this.f61109b, l0Var.f61109b) && Intrinsics.g(this.f61110c, l0Var.f61110c) && Intrinsics.g(this.f61113f, l0Var.f61113f);
    }

    @qd.l
    public final List<k0> f() {
        return this.f61108a;
    }

    public int hashCode() {
        int iHashCode = this.f61109b.hashCode() + (this.f61108a.hashCode() * 31);
        InputEvent inputEvent = this.f61110c;
        if (inputEvent != null) {
            iHashCode = (iHashCode * 31) + inputEvent.hashCode();
        }
        Uri uri = this.f61111d;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f61112e;
        if (uri2 != null) {
            iHashCode = (iHashCode * 31) + uri2.hashCode();
        }
        int iHashCode2 = this.f61109b.hashCode() + (iHashCode * 31);
        InputEvent inputEvent2 = this.f61110c;
        if (inputEvent2 != null) {
            iHashCode2 = (iHashCode2 * 31) + inputEvent2.hashCode();
        }
        Uri uri3 = this.f61113f;
        if (uri3 == null) {
            return iHashCode2;
        }
        return uri3.hashCode() + (iHashCode2 * 31);
    }

    @qd.l
    public String toString() {
        return android.support.v4.media.d.a("WebSourceRegistrationRequest { ", "WebSourceParams=[" + this.f61108a + "], TopOriginUri=" + this.f61109b + ", InputEvent=" + this.f61110c + ", AppDestination=" + this.f61111d + ", WebDestination=" + this.f61112e + ", VerifiedDestination=" + this.f61113f, " }");
    }

    public /* synthetic */ l0(List list, Uri uri, InputEvent inputEvent, Uri uri2, Uri uri3, Uri uri4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, uri, (i10 & 4) != 0 ? null : inputEvent, (i10 & 8) != 0 ? null : uri2, (i10 & 16) != 0 ? null : uri3, (i10 & 32) != 0 ? null : uri4);
    }
}