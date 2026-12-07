package androidx.work;

import android.annotation.SuppressLint;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.c1;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0003&*.B1\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB;\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bB_\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\b\u0010\u0012Bg\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\b\u0010\u0015B\u0011\b\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0097\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0014\u001a\u00020\u00138\u0000X\u0081\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010/R\u001a\u0010\r\u001a\u00020\f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u00101\u001a\u0004\b*\u00102R\u001a\u0010\u000e\u001a\u00020\f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00101\u001a\u0004\b&\u00102R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b.\u00104R\u0013\u00107\u001a\u0004\u0018\u0001058G¢\u0006\u0006\u001a\u0004\b0\u00106¨\u00068"}, d2 = {"Landroidx/work/e;", "", "Landroidx/work/f0;", "requiredNetworkType", "", "requiresCharging", "requiresBatteryNotLow", "requiresStorageNotLow", "<init>", "(Landroidx/work/f0;ZZZ)V", "requiresDeviceIdle", "(Landroidx/work/f0;ZZZZ)V", "", "contentTriggerUpdateDelayMillis", "contentTriggerMaxDelayMillis", "", "Landroidx/work/e$c;", "contentUriTriggers", "(Landroidx/work/f0;ZZZZJJLjava/util/Set;)V", "Landroidx/work/impl/utils/d0;", "requiredNetworkRequestCompat", "(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V", "other", "(Landroidx/work/e;)V", "i", "()Z", "j", "h", "k", "g", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/work/f0;", "f", "()Landroidx/work/f0;", "b", "Landroidx/work/impl/utils/d0;", "e", "()Landroidx/work/impl/utils/d0;", "c", "Z", "d", "J", "()J", "Ljava/util/Set;", "()Ljava/util/Set;", "Landroid/net/NetworkRequest;", "()Landroid/net/NetworkRequest;", "requiredNetworkRequest", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final b f64978j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final e f64979k = new e(null, false, false, false, 15, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "required_network_type")
    private final f0 f64980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(defaultValue = "x''", name = "required_network_request")
    private final androidx.work.impl.utils.d0 f64981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.room.j(name = "requires_charging")
    private final boolean f64982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.room.j(name = "requires_device_idle")
    private final boolean f64983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.room.j(name = "requires_battery_not_low")
    private final boolean f64984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.room.j(name = "requires_storage_not_low")
    private final boolean f64985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.room.j(name = "trigger_content_update_delay")
    private final long f64986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.room.j(name = "trigger_max_content_delay")
    private final long f64987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "content_uri_triggers")
    private final Set<c> f64988i;

    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/e$b;", "", "<init>", "()V", "Landroidx/work/e;", "NONE", "Landroidx/work/e;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/work/e$c;", "", "Landroid/net/Uri;", "uri", "", "isTriggeredForDescendants", "<init>", "(Landroid/net/Uri;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "b", "Z", "()Z", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Uri f64998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f64999b;

        public c(@qd.l Uri uri, boolean z10) {
            Intrinsics.p(uri, "uri");
            this.f64998a = uri;
            this.f64999b = z10;
        }

        @qd.l
        public final Uri a() {
            return this.f64998a;
        }

        public final boolean b() {
            return this.f64999b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!c.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.n(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return Intrinsics.g(this.f64998a, cVar.f64998a) && this.f64999b == cVar.f64999b;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f64999b) + (this.f64998a.hashCode() * 31);
        }
    }

    public /* synthetic */ e(f0 f0Var, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f0.NOT_REQUIRED : f0Var, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
    }

    @androidx.annotation.x0(24)
    public final long a() {
        return this.f64987h;
    }

    @androidx.annotation.x0(24)
    public final long b() {
        return this.f64986g;
    }

    @qd.l
    @androidx.annotation.x0(24)
    public final Set<c> c() {
        return this.f64988i;
    }

    @qd.m
    @androidx.annotation.x0(21)
    public final NetworkRequest d() {
        return this.f64981b.e();
    }

    @qd.l
    public final androidx.work.impl.utils.d0 e() {
        return this.f64981b;
    }

    @SuppressLint({"NewApi"})
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !e.class.equals(obj.getClass())) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f64982c == eVar.f64982c && this.f64983d == eVar.f64983d && this.f64984e == eVar.f64984e && this.f64985f == eVar.f64985f && this.f64986g == eVar.f64986g && this.f64987h == eVar.f64987h && Intrinsics.g(this.f64981b.e(), eVar.f64981b.e()) && this.f64980a == eVar.f64980a) {
            return Intrinsics.g(this.f64988i, eVar.f64988i);
        }
        return false;
    }

    @qd.l
    public final f0 f() {
        return this.f64980a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean g() {
        return !this.f64988i.isEmpty();
    }

    public final boolean h() {
        return this.f64984e;
    }

    @SuppressLint({"NewApi"})
    public int hashCode() {
        int iHashCode = ((((((((this.f64980a.hashCode() * 31) + (this.f64982c ? 1 : 0)) * 31) + (this.f64983d ? 1 : 0)) * 31) + (this.f64984e ? 1 : 0)) * 31) + (this.f64985f ? 1 : 0)) * 31;
        long j10 = this.f64986g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f64987h;
        int iHashCode2 = (this.f64988i.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestE = this.f64981b.e();
        return iHashCode2 + (networkRequestE != null ? networkRequestE.hashCode() : 0);
    }

    public final boolean i() {
        return this.f64982c;
    }

    @androidx.annotation.x0(23)
    public final boolean j() {
        return this.f64983d;
    }

    public final boolean k() {
        return this.f64985f;
    }

    @qd.l
    @SuppressLint({"NewApi"})
    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f64980a + ", requiresCharging=" + this.f64982c + ", requiresDeviceIdle=" + this.f64983d + ", requiresBatteryNotLow=" + this.f64984e + ", requiresStorageNotLow=" + this.f64985f + ", contentTriggerUpdateDelayMillis=" + this.f64986g + ", contentTriggerMaxDelayMillis=" + this.f64987h + ", contentUriTriggers=" + this.f64988i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.room.l0
    @SuppressLint({"NewApi"})
    public e(@qd.l f0 requiredNetworkType, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z10, false, z11, z12);
        Intrinsics.p(requiredNetworkType, "requiredNetworkType");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ e(androidx.work.f0 r2, boolean r3, boolean r4, boolean r5, boolean r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            androidx.work.f0 r2 = androidx.work.f0.NOT_REQUIRED
        L6:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lc
            r3 = r0
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L11
            r4 = r0
        L11:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            r5 = r0
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.e.<init>(androidx.work.f0, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: compiled from: Constraints.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\nJ\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b'\u0010#J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020$H\u0007¢\u0006\u0004\b(\u0010&J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010+R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010+R\u0016\u00102\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00101R\u0016\u00103\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R\u001c\u00107\u001a\b\u0012\u0004\u0012\u000205048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00106¨\u00068"}, d2 = {"Landroidx/work/e$a;", "", "<init>", "()V", "Landroidx/work/e;", "constraints", "(Landroidx/work/e;)V", "", "requiresCharging", "f", "(Z)Landroidx/work/e$a;", "requiresDeviceIdle", "g", "Landroidx/work/f0;", "networkType", "d", "(Landroidx/work/f0;)Landroidx/work/e$a;", "Landroid/net/NetworkRequest;", "networkRequest", "c", "(Landroid/net/NetworkRequest;Landroidx/work/f0;)Landroidx/work/e$a;", "requiresBatteryNotLow", "e", "requiresStorageNotLow", "h", "Landroid/net/Uri;", "uri", "triggerForDescendants", "a", "(Landroid/net/Uri;Z)Landroidx/work/e$a;", "", "duration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "k", "(JLjava/util/concurrent/TimeUnit;)Landroidx/work/e$a;", "Ljava/time/Duration;", "l", "(Ljava/time/Duration;)Landroidx/work/e$a;", "i", "j", "b", "()Landroidx/work/e;", "Z", "Landroidx/work/impl/utils/d0;", "Landroidx/work/impl/utils/d0;", "requiredNetworkRequest", "Landroidx/work/f0;", "requiredNetworkType", "J", "triggerContentUpdateDelay", "triggerContentMaxDelay", "", "Landroidx/work/e$c;", "Ljava/util/Set;", "contentUriTriggers", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f64989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f64990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private androidx.work.impl.utils.d0 f64991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private f0 f64992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f64993e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f64994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f64995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f64996h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private Set<c> f64997i;

        public a() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.f64991c = new androidx.work.impl.utils.d0(defaultConstructorMarker, 1, defaultConstructorMarker);
            this.f64992d = f0.NOT_REQUIRED;
            this.f64995g = -1L;
            this.f64996h = -1L;
            this.f64997i = new LinkedHashSet();
        }

        @qd.l
        @androidx.annotation.x0(24)
        public final a a(@qd.l Uri uri, boolean z10) {
            Intrinsics.p(uri, "uri");
            this.f64997i.add(new c(uri, z10));
            return this;
        }

        @qd.l
        public final e b() {
            Set setF6 = CollectionsKt.f6(this.f64997i);
            return new e(this.f64991c, this.f64992d, this.f64989a, this.f64990b, this.f64993e, this.f64994f, this.f64995g, this.f64996h, setF6);
        }

        @qd.l
        @androidx.annotation.x0(21)
        public final a c(@qd.l NetworkRequest networkRequest, @qd.l f0 networkType) {
            Intrinsics.p(networkRequest, "networkRequest");
            Intrinsics.p(networkType, "networkType");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                this.f64992d = networkType;
                return this;
            }
            if (i10 >= 31) {
                androidx.work.impl.utils.z.f65851a.getClass();
                if (networkRequest.getNetworkSpecifier() != null) {
                    throw new IllegalArgumentException("NetworkRequests with NetworkSpecifiers set aren't supported.");
                }
            }
            this.f64991c = new androidx.work.impl.utils.d0(networkRequest);
            this.f64992d = f0.NOT_REQUIRED;
            return this;
        }

        @qd.l
        public final a d(@qd.l f0 networkType) {
            Intrinsics.p(networkType, "networkType");
            this.f64992d = networkType;
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.f64991c = new androidx.work.impl.utils.d0(defaultConstructorMarker, 1, defaultConstructorMarker);
            return this;
        }

        @qd.l
        public final a e(boolean z10) {
            this.f64993e = z10;
            return this;
        }

        @qd.l
        public final a f(boolean z10) {
            this.f64989a = z10;
            return this;
        }

        @qd.l
        @androidx.annotation.x0(23)
        public final a g(boolean z10) {
            this.f64990b = z10;
            return this;
        }

        @qd.l
        public final a h(boolean z10) {
            this.f64994f = z10;
            return this;
        }

        @qd.l
        @androidx.annotation.x0(24)
        public final a i(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64996h = timeUnit.toMillis(j10);
            return this;
        }

        @qd.l
        @androidx.annotation.x0(26)
        public final a j(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            this.f64996h = duration.toMillis();
            return this;
        }

        @qd.l
        @androidx.annotation.x0(24)
        public final a k(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64995g = timeUnit.toMillis(j10);
            return this;
        }

        @qd.l
        @androidx.annotation.x0(26)
        public final a l(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            this.f64995g = duration.toMillis();
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a(@qd.l e constraints) {
            Intrinsics.p(constraints, "constraints");
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.f64991c = new androidx.work.impl.utils.d0(defaultConstructorMarker, 1, defaultConstructorMarker);
            this.f64992d = f0.NOT_REQUIRED;
            this.f64995g = -1L;
            this.f64996h = -1L;
            this.f64997i = new LinkedHashSet();
            this.f64989a = constraints.i();
            this.f64990b = constraints.j();
            this.f64992d = constraints.f();
            this.f64993e = constraints.h();
            this.f64994f = constraints.k();
            this.f64995g = constraints.b();
            this.f64996h = constraints.a();
            this.f64997i = CollectionsKt.e6(constraints.c());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.room.l0
    @SuppressLint({"NewApi"})
    @androidx.annotation.x0(23)
    public e(@qd.l f0 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13) {
        this(requiredNetworkType, z10, z11, z12, z13, -1L, 0L, null, 192, null);
        Intrinsics.p(requiredNetworkType, "requiredNetworkType");
    }

    public e(f0 f0Var, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f0.NOT_REQUIRED : f0Var, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) != 0 ? -1L : j11, (i10 & 128) != 0 ? EmptySet.f107857a : set);
    }

    @androidx.room.l0
    @androidx.annotation.x0(24)
    public e(@qd.l f0 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, @qd.l Set<c> contentUriTriggers) {
        Intrinsics.p(requiredNetworkType, "requiredNetworkType");
        Intrinsics.p(contentUriTriggers, "contentUriTriggers");
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f64981b = new androidx.work.impl.utils.d0(defaultConstructorMarker, 1, defaultConstructorMarker);
        this.f64980a = requiredNetworkType;
        this.f64982c = z10;
        this.f64983d = z11;
        this.f64984e = z12;
        this.f64985f = z13;
        this.f64986g = j10;
        this.f64987h = j11;
        this.f64988i = contentUriTriggers;
    }

    public e(androidx.work.impl.utils.d0 d0Var, f0 f0Var, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d0Var, (i10 & 2) != 0 ? f0.NOT_REQUIRED : f0Var, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12, (i10 & 32) == 0 ? z13 : false, (i10 & 64) != 0 ? -1L : j10, (i10 & 128) == 0 ? j11 : -1L, (i10 & 256) != 0 ? EmptySet.f107857a : set);
    }

    public e(@qd.l androidx.work.impl.utils.d0 requiredNetworkRequestCompat, @qd.l f0 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, @qd.l Set<c> contentUriTriggers) {
        Intrinsics.p(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        Intrinsics.p(requiredNetworkType, "requiredNetworkType");
        Intrinsics.p(contentUriTriggers, "contentUriTriggers");
        this.f64981b = requiredNetworkRequestCompat;
        this.f64980a = requiredNetworkType;
        this.f64982c = z10;
        this.f64983d = z11;
        this.f64984e = z12;
        this.f64985f = z13;
        this.f64986g = j10;
        this.f64987h = j11;
        this.f64988i = contentUriTriggers;
    }

    @SuppressLint({"NewApi"})
    public e(@qd.l e other) {
        Intrinsics.p(other, "other");
        this.f64982c = other.f64982c;
        this.f64983d = other.f64983d;
        this.f64981b = other.f64981b;
        this.f64980a = other.f64980a;
        this.f64984e = other.f64984e;
        this.f64985f = other.f64985f;
        this.f64988i = other.f64988i;
        this.f64986g = other.f64986g;
        this.f64987h = other.f64987h;
    }
}