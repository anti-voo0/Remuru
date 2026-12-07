package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/dt;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "titleContentColor", "actionContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJ)Landroidx/compose/material3/dt;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "()J", "b", "e", "c", "f", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/RichTooltipColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,1654:1\n646#2:1655\n635#2:1656\n646#2:1657\n635#2:1658\n646#2:1659\n635#2:1660\n646#2:1661\n635#2:1662\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/RichTooltipColors\n*L\n881#1:1655\n881#1:1656\n882#1:1657\n882#1:1658\n883#1:1659\n883#1:1660\n884#1:1661\n884#1:1662\n*E\n"})
public final class dt {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21455e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21459d;

    public /* synthetic */ dt(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ dt b(dt dtVar, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = dtVar.f21456a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = dtVar.f21457b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = dtVar.f21458c;
        }
        return dtVar.a(j14, j15, j12, (i10 & 8) != 0 ? dtVar.f21459d : j13);
    }

    @qd.l
    public final dt a(long j10, long j11, long j12, long j13) {
        if (j10 == 16) {
            j10 = this.f21456a;
        }
        return new dt(j10, j11 != 16 ? j11 : this.f21457b, j12 != 16 ? j12 : this.f21458c, j13 != 16 ? j13 : this.f21459d);
    }

    public final long c() {
        return this.f21459d;
    }

    public final long d() {
        return this.f21456a;
    }

    public final long e() {
        return this.f21457b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt)) {
            return false;
        }
        dt dtVar = (dt) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21456a, dtVar.f21456a) && ULong.o(this.f21457b, dtVar.f21457b) && ULong.o(this.f21458c, dtVar.f21458c) && ULong.o(this.f21459d, dtVar.f21459d);
    }

    public final long f() {
        return this.f21458c;
    }

    public int hashCode() {
        return ULong.u(this.f21459d) + androidx.compose.animation.d1.a(this.f21458c, androidx.compose.animation.d1.a(this.f21457b, androidx.compose.ui.graphics.h2.K(this.f21456a) * 31, 31), 31);
    }

    private dt(long j10, long j11, long j12, long j13) {
        this.f21456a = j10;
        this.f21457b = j11;
        this.f21458c = j12;
        this.f21459d = j13;
    }
}