package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/e4;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJ)Landroidx/compose/material3/e4;", "", "enabled", "a", "(Z)J", "b", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "f", "g", "d", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,847:1\n646#2:848\n635#2:849\n646#2:850\n635#2:851\n646#2:852\n635#2:853\n646#2:854\n635#2:855\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardColors\n*L\n803#1:848\n803#1:849\n804#1:850\n804#1:851\n805#1:852\n805#1:853\n806#1:854\n806#1:855\n*E\n"})
public final class e4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21571e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21575d;

    public /* synthetic */ e4(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ e4 d(e4 e4Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = e4Var.f21572a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = e4Var.f21573b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = e4Var.f21574c;
        }
        return e4Var.c(j14, j15, j12, (i10 & 8) != 0 ? e4Var.f21575d : j13);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10) {
        return z10 ? this.f21572a : this.f21574c;
    }

    @androidx.compose.runtime.a9
    public final long b(boolean z10) {
        return z10 ? this.f21573b : this.f21575d;
    }

    @qd.l
    public final e4 c(long j10, long j11, long j12, long j13) {
        if (j10 == 16) {
            j10 = this.f21572a;
        }
        return new e4(j10, j11 != 16 ? j11 : this.f21573b, j12 != 16 ? j12 : this.f21574c, j13 != 16 ? j13 : this.f21575d);
    }

    public final long e() {
        return this.f21572a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21572a, e4Var.f21572a) && ULong.o(this.f21573b, e4Var.f21573b) && ULong.o(this.f21574c, e4Var.f21574c) && ULong.o(this.f21575d, e4Var.f21575d);
    }

    public final long f() {
        return this.f21573b;
    }

    public final long g() {
        return this.f21574c;
    }

    public final long h() {
        return this.f21575d;
    }

    public int hashCode() {
        return ULong.u(this.f21575d) + androidx.compose.animation.d1.a(this.f21574c, androidx.compose.animation.d1.a(this.f21573b, androidx.compose.ui.graphics.h2.K(this.f21572a) * 31, 31), 31);
    }

    private e4(long j10, long j11, long j12, long j13) {
        this.f21572a = j10;
        this.f21573b = j11;
        this.f21574c = j12;
        this.f21575d = j13;
    }
}