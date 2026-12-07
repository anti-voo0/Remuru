package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB1\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bJI\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b!\u0010\u001b¨\u0006\""}, d2 = {"Landroidx/compose/material3/v90;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJ)Landroidx/compose/material3/v90;", "", "colorTransitionFraction", "a", "(F)J", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "g", "c", "f", "d", "i", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,3517:1\n646#2:3518\n635#2:3519\n646#2:3520\n635#2:3521\n646#2:3522\n635#2:3523\n646#2:3524\n635#2:3525\n646#2:3526\n635#2:3527\n646#2:3528\n635#2:3529\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarColors\n*L\n2027#1:3518\n2027#1:3519\n2028#1:3520\n2028#1:3521\n2029#1:3522\n2029#1:3523\n2030#1:3524\n2030#1:3525\n2031#1:3526\n2031#1:3527\n2032#1:3528\n2032#1:3529\n*E\n"})
public final class v90 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f28179g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f28183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28185f;

    private v90(long j10, long j11, long j12, long j13, long j14) {
        this(j10, j11, j12, j13, j14, j13);
    }

    public static /* synthetic */ v90 c(v90 v90Var, long j10, long j11, long j12, long j13, long j14, long j15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = v90Var.f28180a;
        }
        return v90Var.b(j10, (i10 & 2) != 0 ? v90Var.f28181b : j11, (i10 & 4) != 0 ? v90Var.f28182c : j12, (i10 & 8) != 0 ? v90Var.f28183d : j13, (i10 & 16) != 0 ? v90Var.f28184e : j14, (i10 & 32) != 0 ? v90Var.f28185f : j15);
    }

    @androidx.compose.runtime.a9
    public final long a(float f10) {
        return androidx.compose.ui.graphics.j2.q(this.f28180a, this.f28181b, androidx.compose.animation.core.v0.c().a(f10));
    }

    @qd.l
    public final v90 b(long j10, long j11, long j12, long j13, long j14, long j15) {
        return new v90(j10 != 16 ? j10 : this.f28180a, j11 != 16 ? j11 : this.f28181b, j12 != 16 ? j12 : this.f28182c, j13 != 16 ? j13 : this.f28183d, j14 != 16 ? j14 : this.f28184e, j15 != 16 ? j15 : this.f28185f);
    }

    public final long d() {
        return this.f28184e;
    }

    public final long e() {
        return this.f28180a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) obj;
        return androidx.compose.ui.graphics.h2.y(this.f28180a, v90Var.f28180a) && ULong.o(this.f28181b, v90Var.f28181b) && ULong.o(this.f28182c, v90Var.f28182c) && ULong.o(this.f28183d, v90Var.f28183d) && ULong.o(this.f28184e, v90Var.f28184e) && ULong.o(this.f28185f, v90Var.f28185f);
    }

    public final long f() {
        return this.f28182c;
    }

    public final long g() {
        return this.f28181b;
    }

    public final long h() {
        return this.f28185f;
    }

    public int hashCode() {
        return ULong.u(this.f28185f) + androidx.compose.animation.d1.a(this.f28184e, androidx.compose.animation.d1.a(this.f28183d, androidx.compose.animation.d1.a(this.f28182c, androidx.compose.animation.d1.a(this.f28181b, androidx.compose.ui.graphics.h2.K(this.f28180a) * 31, 31), 31), 31), 31);
    }

    public final long i() {
        return this.f28183d;
    }

    public /* synthetic */ v90(long j10, long j11, long j12, long j13, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the TopAppBarColors constructor with subtitleContentColor", replaceWith = @ReplaceWith(expression = "TopAppBarColors(containerColor, scrolledContainerColor,navigationIconContentColor, titleContentColor, actionIconContentColor, subtitleContentColor)", imports = {}))
    public v90(long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j13);
    }

    private v90(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f28180a = j10;
        this.f28181b = j11;
        this.f28182c = j12;
        this.f28183d = j13;
        this.f28184e = j14;
        this.f28185f = j15;
    }
}