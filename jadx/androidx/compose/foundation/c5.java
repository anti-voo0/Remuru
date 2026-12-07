package androidx.compose.foundation;

import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.runtime.a9;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverscrollConfiguration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@w2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/c5;", "", "Landroidx/compose/ui/graphics/h2;", "glowColor", "Landroidx/compose/foundation/layout/g8;", "drawPadding", "<init>", "(JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "()J", "Landroidx/compose/foundation/layout/g8;", "()Landroidx/compose/foundation/layout/g8;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Providing `OverscrollConfiguration` through `LocalOverscrollConfiguration` to disable / configure overscroll has been replaced with `LocalOverscrollFactory` and `rememberPlatformOverscrollFactory`. To disable overscroll, instead of `LocalOverscrollConfiguration provides null`, use `LocalOverscrollFactory provides null`. To change the glow color / padding, instead of `LocalOverscrollConfiguration provides OverscrollConfiguration(myColor, myPadding)`, use `LocalOverscrollFactory provides rememberPlatformOverscrollFactory(myColor, myPadding)`")
public final class c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7845c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g8 f7847b;

    public /* synthetic */ c5(long j10, g8 g8Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, g8Var);
    }

    @qd.l
    public final g8 a() {
        return this.f7847b;
    }

    public final long b() {
        return this.f7846a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        c5 c5Var = (c5) obj;
        return androidx.compose.ui.graphics.h2.y(this.f7846a, c5Var.f7846a) && Intrinsics.g(this.f7847b, c5Var.f7847b);
    }

    public int hashCode() {
        return this.f7847b.hashCode() + (androidx.compose.ui.graphics.h2.K(this.f7846a) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        androidx.compose.animation.c1.a(this.f7846a, sb2, ", drawPadding=");
        sb2.append(this.f7847b);
        sb2.append(')');
        return sb2.toString();
    }

    private c5(long j10, g8 g8Var) {
        this.f7846a = j10;
        this.f7847b = g8Var;
    }

    public /* synthetic */ c5(long j10, g8 g8Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.graphics.j2.d(4284900966L) : j10, (i10 & 2) != 0 ? d8.h(0.0f, 0.0f, 3, null) : g8Var);
    }
}