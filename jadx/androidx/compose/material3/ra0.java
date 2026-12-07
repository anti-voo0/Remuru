package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ?\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/ra0;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "modalContainerColor", "modalScrimColor", "modalContentColor", "<init>", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJ)Landroidx/compose/material3/ra0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", "()J", "b", "d", "e", "g", "f", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,1263:1\n646#2:1264\n635#2:1265\n646#2:1266\n635#2:1267\n646#2:1268\n635#2:1269\n646#2:1270\n635#2:1271\n646#2:1272\n635#2:1273\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailColors\n*L\n757#1:1264\n757#1:1265\n758#1:1266\n758#1:1267\n759#1:1268\n759#1:1269\n760#1:1270\n760#1:1271\n761#1:1272\n761#1:1273\n*E\n"})
public final class ra0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f26748f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26753e;

    public /* synthetic */ ra0(long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14);
    }

    public static /* synthetic */ ra0 b(ra0 ra0Var, long j10, long j11, long j12, long j13, long j14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = ra0Var.f26749a;
        }
        long j15 = j10;
        if ((i10 & 2) != 0) {
            j11 = ra0Var.f26750b;
        }
        return ra0Var.a(j15, j11, (i10 & 4) != 0 ? ra0Var.f26751c : j12, (i10 & 8) != 0 ? ra0Var.f26752d : j13, (i10 & 16) != 0 ? ra0Var.f26753e : j14);
    }

    @qd.l
    public final ra0 a(long j10, long j11, long j12, long j13, long j14) {
        return new ra0(j10 != 16 ? j10 : this.f26749a, j11 != 16 ? j11 : this.f26750b, j12 != 16 ? j12 : this.f26751c, j13 != 16 ? j13 : this.f26752d, j14 != 16 ? j14 : this.f26753e);
    }

    public final long c() {
        return this.f26749a;
    }

    public final long d() {
        return this.f26750b;
    }

    public final long e() {
        return this.f26751c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ra0)) {
            return false;
        }
        ra0 ra0Var = (ra0) obj;
        return androidx.compose.ui.graphics.h2.y(this.f26749a, ra0Var.f26749a) && ULong.o(this.f26750b, ra0Var.f26750b) && ULong.o(this.f26751c, ra0Var.f26751c) && ULong.o(this.f26752d, ra0Var.f26752d);
    }

    public final long f() {
        return this.f26753e;
    }

    public final long g() {
        return this.f26752d;
    }

    public int hashCode() {
        return ULong.u(this.f26753e) + androidx.compose.animation.d1.a(this.f26752d, androidx.compose.animation.d1.a(this.f26751c, androidx.compose.animation.d1.a(this.f26750b, androidx.compose.ui.graphics.h2.K(this.f26749a) * 31, 31), 31), 31);
    }

    private ra0(long j10, long j11, long j12, long j13, long j14) {
        this.f26749a = j10;
        this.f26750b = j11;
        this.f26751c = j12;
        this.f26752d = j13;
        this.f26753e = j14;
    }
}