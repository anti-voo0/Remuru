package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJS\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u0014\u0010%\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001c¨\u0006&"}, d2 = {"Landroidx/compose/material3/up;", "", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "selectedIndicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "<init>", "(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJ)Landroidx/compose/material3/up;", "", "selected", "enabled", "k", "(ZZ)J", "l", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "f", "()J", "b", "h", "c", "g", "d", "i", "e", "j", "indicatorColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailItemColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,838:1\n646#2:839\n635#2:840\n646#2:841\n635#2:842\n646#2:843\n635#2:844\n646#2:845\n635#2:846\n646#2:847\n635#2:848\n646#2:849\n635#2:850\n646#2:851\n635#2:852\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailItemColors\n*L\n464#1:839\n464#1:840\n465#1:841\n465#1:842\n466#1:843\n466#1:844\n467#1:845\n467#1:846\n468#1:847\n468#1:848\n469#1:849\n469#1:850\n470#1:851\n470#1:852\n*E\n"})
public final class up {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f27994h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f27998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f27999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f28001g;

    public /* synthetic */ up(long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16);
    }

    @qd.l
    public final up a(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        return new up(j10 != 16 ? j10 : this.f27995a, j11 != 16 ? j11 : this.f27996b, j12 != 16 ? j12 : this.f27997c, j13 != 16 ? j13 : this.f27998d, j14 != 16 ? j14 : this.f27999e, j15 != 16 ? j15 : this.f28000f, j16 != 16 ? j16 : this.f28001g);
    }

    public final long c() {
        return this.f28000f;
    }

    public final long d() {
        return this.f28001g;
    }

    public final long e() {
        return this.f27997c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof up)) {
            return false;
        }
        up upVar = (up) obj;
        return androidx.compose.ui.graphics.h2.y(this.f27995a, upVar.f27995a) && ULong.o(this.f27998d, upVar.f27998d) && ULong.o(this.f27996b, upVar.f27996b) && ULong.o(this.f27999e, upVar.f27999e) && ULong.o(this.f27997c, upVar.f27997c) && ULong.o(this.f28000f, upVar.f28000f) && ULong.o(this.f28001g, upVar.f28001g);
    }

    public final long f() {
        return this.f27995a;
    }

    public final long g() {
        return this.f27997c;
    }

    public final long h() {
        return this.f27996b;
    }

    public int hashCode() {
        return ULong.u(this.f28001g) + androidx.compose.animation.d1.a(this.f28000f, androidx.compose.animation.d1.a(this.f27997c, androidx.compose.animation.d1.a(this.f27999e, androidx.compose.animation.d1.a(this.f27996b, androidx.compose.animation.d1.a(this.f27998d, androidx.compose.ui.graphics.h2.K(this.f27995a) * 31, 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f27998d;
    }

    public final long j() {
        return this.f27999e;
    }

    @androidx.compose.runtime.a9
    public final long k(boolean z10, boolean z11) {
        return !z11 ? this.f28000f : z10 ? this.f27995a : this.f27998d;
    }

    @androidx.compose.runtime.a9
    public final long l(boolean z10, boolean z11) {
        return !z11 ? this.f28001g : z10 ? this.f27996b : this.f27999e;
    }

    private up(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f27995a = j10;
        this.f27996b = j11;
        this.f27997c = j12;
        this.f27998d = j13;
        this.f27999e = j14;
        this.f28000f = j15;
        this.f28001g = j16;
    }
}