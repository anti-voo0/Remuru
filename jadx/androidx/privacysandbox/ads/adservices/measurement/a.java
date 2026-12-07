package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import androidx.annotation.x0;
import androidx.compose.foundation.layout.c5;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeletionRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\u0017\u0019BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006#"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/a;", "", "", "deletionMode", "matchBehavior", "Ljava/time/Instant;", "start", "end", "", "Landroid/net/Uri;", "domainUris", "originUris", "<init>", "(IILjava/time/Instant;Ljava/time/Instant;Ljava/util/List;Ljava/util/List;)V", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "d", "c", "Ljava/time/Instant;", "f", "()Ljava/time/Instant;", "e", "Ljava/util/List;", "()Ljava/util/List;", "g", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(33)
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final b f61085g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f61086h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f61087i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f61088j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f61089k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Instant f61092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Instant f61093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<Uri> f61094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<Uri> f61095f;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeletionRequest.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u0010\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/a$a;", "", "", "deletionMode", "matchBehavior", "<init>", "(II)V", "Ljava/time/Instant;", "start", "e", "(Ljava/time/Instant;)Landroidx/privacysandbox/ads/adservices/measurement/a$a;", "end", "c", "", "Landroid/net/Uri;", "domainUris", "b", "(Ljava/util/List;)Landroidx/privacysandbox/ads/adservices/measurement/a$a;", "originUris", "d", "Landroidx/privacysandbox/ads/adservices/measurement/a;", "a", "()Landroidx/privacysandbox/ads/adservices/measurement/a;", "I", "Ljava/time/Instant;", "Ljava/util/List;", "f", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @x0(33)
    public static final class C0565a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f61097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private Instant f61098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private Instant f61099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private List<? extends Uri> f61100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private List<? extends Uri> f61101f;

        public C0565a(int i10, int i11) {
            this.f61096a = i10;
            this.f61097b = i11;
            Instant MIN = Instant.MIN;
            Intrinsics.o(MIN, "MIN");
            this.f61098c = MIN;
            Instant MAX = Instant.MAX;
            Intrinsics.o(MAX, "MAX");
            this.f61099d = MAX;
            EmptyList emptyList = EmptyList.f107855a;
            this.f61100e = emptyList;
            this.f61101f = emptyList;
        }

        @qd.l
        public final a a() {
            return new a(this.f61096a, this.f61097b, this.f61098c, this.f61099d, this.f61100e, this.f61101f);
        }

        @qd.l
        public final C0565a b(@qd.l List<? extends Uri> domainUris) {
            Intrinsics.p(domainUris, "domainUris");
            this.f61100e = domainUris;
            return this;
        }

        @qd.l
        public final C0565a c(@qd.l Instant end) {
            Intrinsics.p(end, "end");
            this.f61099d = end;
            return this;
        }

        @qd.l
        public final C0565a d(@qd.l List<? extends Uri> originUris) {
            Intrinsics.p(originUris, "originUris");
            this.f61101f = originUris;
            return this;
        }

        @qd.l
        public final C0565a e(@qd.l Instant start) {
            Intrinsics.p(start, "start");
            this.f61098c = start;
            return this;
        }
    }

    /* JADX INFO: compiled from: DeletionRequest.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/a$b;", "", "<init>", "()V", "", "DELETION_MODE_ALL", "I", "DELETION_MODE_EXCLUDE_INTERNAL_DATA", "MATCH_BEHAVIOR_DELETE", "MATCH_BEHAVIOR_PRESERVE", "a", "b", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeletionRequest.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/a$b$a;", "", "<init>", "()V", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface InterfaceC0566a {
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeletionRequest.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/a$b$b;", "", "<init>", "()V", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface InterfaceC0567b {
        }

        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(int i10, int i11, @qd.l Instant start, @qd.l Instant end, @qd.l List<? extends Uri> domainUris, @qd.l List<? extends Uri> originUris) {
        Intrinsics.p(start, "start");
        Intrinsics.p(end, "end");
        Intrinsics.p(domainUris, "domainUris");
        Intrinsics.p(originUris, "originUris");
        this.f61090a = i10;
        this.f61091b = i11;
        this.f61092c = start;
        this.f61093d = end;
        this.f61094e = domainUris;
        this.f61095f = originUris;
    }

    public final int a() {
        return this.f61090a;
    }

    @qd.l
    public final List<Uri> b() {
        return this.f61094e;
    }

    @qd.l
    public final Instant c() {
        return this.f61093d;
    }

    public final int d() {
        return this.f61091b;
    }

    @qd.l
    public final List<Uri> e() {
        return this.f61095f;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61090a == aVar.f61090a && new HashSet(this.f61094e).equals(new HashSet(aVar.f61094e)) && new HashSet(this.f61095f).equals(new HashSet(aVar.f61095f)) && Intrinsics.g(this.f61092c, aVar.f61092c) && Intrinsics.g(this.f61093d, aVar.f61093d) && this.f61091b == aVar.f61091b;
    }

    @qd.l
    public final Instant f() {
        return this.f61092c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f61091b) + ((this.f61093d.hashCode() + ((this.f61092c.hashCode() + c5.a(this.f61095f, c5.a(this.f61094e, Integer.hashCode(this.f61090a) * 31, 31), 31)) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("DeletionRequest { DeletionMode=", this.f61090a == 0 ? "DELETION_MODE_ALL" : "DELETION_MODE_EXCLUDE_INTERNAL_DATA", ", MatchBehavior=", this.f61091b == 0 ? "MATCH_BEHAVIOR_DELETE" : "MATCH_BEHAVIOR_PRESERVE", ", Start=");
        sbA.append(this.f61092c);
        sbA.append(", End=");
        sbA.append(this.f61093d);
        sbA.append(", DomainUris=");
        sbA.append(this.f61094e);
        sbA.append(", OriginUris=");
        return androidx.camera.camera2.internal.d.a(sbA, this.f61095f, " }");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(int i10, int i11, Instant MIN, Instant MAX, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i12 & 4) != 0) {
            MIN = Instant.MIN;
            Intrinsics.o(MIN, "MIN");
        }
        Instant instant = MIN;
        if ((i12 & 8) != 0) {
            MAX = Instant.MAX;
            Intrinsics.o(MAX, "MAX");
        }
        this(i10, i11, instant, MAX, (i12 & 16) != 0 ? EmptyList.f107855a : list, (i12 & 32) != 0 ? EmptyList.f107855a : list2);
    }
}