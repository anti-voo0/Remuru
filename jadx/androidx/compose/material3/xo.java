package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationItem.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJS\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b!\u0010\u001c¨\u0006$"}, d2 = {"Landroidx/compose/material3/xo;", "", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "selectedIndicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "<init>", "(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJ)Landroidx/compose/material3/xo;", "", "selected", "enabled", "j", "(ZZ)J", "k", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "b", "g", "c", "f", "d", "h", "i", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/NavigationItemColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,1129:1\n646#2:1130\n635#2:1131\n646#2:1132\n635#2:1133\n646#2:1134\n635#2:1135\n646#2:1136\n635#2:1137\n646#2:1138\n635#2:1139\n646#2:1140\n635#2:1141\n646#2:1142\n635#2:1143\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/NavigationItemColors\n*L\n132#1:1130\n132#1:1131\n133#1:1132\n133#1:1133\n134#1:1134\n134#1:1135\n135#1:1136\n135#1:1137\n136#1:1138\n136#1:1139\n137#1:1140\n137#1:1141\n138#1:1142\n138#1:1143\n*E\n"})
public final class xo {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f28946h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f28950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f28953g;

    public /* synthetic */ xo(long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16);
    }

    @qd.l
    public final xo a(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        return new xo(j10 != 16 ? j10 : this.f28947a, j11 != 16 ? j11 : this.f28948b, j12 != 16 ? j12 : this.f28949c, j13 != 16 ? j13 : this.f28950d, j14 != 16 ? j14 : this.f28951e, j15 != 16 ? j15 : this.f28952f, j16 != 16 ? j16 : this.f28953g);
    }

    public final long c() {
        return this.f28952f;
    }

    public final long d() {
        return this.f28953g;
    }

    public final long e() {
        return this.f28947a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xo)) {
            return false;
        }
        xo xoVar = (xo) obj;
        return androidx.compose.ui.graphics.h2.y(this.f28947a, xoVar.f28947a) && ULong.o(this.f28950d, xoVar.f28950d) && ULong.o(this.f28948b, xoVar.f28948b) && ULong.o(this.f28951e, xoVar.f28951e) && ULong.o(this.f28949c, xoVar.f28949c) && ULong.o(this.f28952f, xoVar.f28952f) && ULong.o(this.f28953g, xoVar.f28953g);
    }

    public final long f() {
        return this.f28949c;
    }

    public final long g() {
        return this.f28948b;
    }

    public final long h() {
        return this.f28950d;
    }

    public int hashCode() {
        return ULong.u(this.f28953g) + androidx.compose.animation.d1.a(this.f28952f, androidx.compose.animation.d1.a(this.f28949c, androidx.compose.animation.d1.a(this.f28951e, androidx.compose.animation.d1.a(this.f28948b, androidx.compose.animation.d1.a(this.f28950d, androidx.compose.ui.graphics.h2.K(this.f28947a) * 31, 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f28951e;
    }

    @androidx.compose.runtime.a9
    public final long j(boolean z10, boolean z11) {
        return !z11 ? this.f28952f : z10 ? this.f28947a : this.f28950d;
    }

    @androidx.compose.runtime.a9
    public final long k(boolean z10, boolean z11) {
        return !z11 ? this.f28953g : z10 ? this.f28948b : this.f28951e;
    }

    private xo(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f28947a = j10;
        this.f28948b = j11;
        this.f28949c = j12;
        this.f28950d = j13;
        this.f28951e = j14;
        this.f28952f = j15;
        this.f28953g = j16;
    }
}