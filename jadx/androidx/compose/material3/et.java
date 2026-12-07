package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/et;", "", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(JLandroidx/compose/material/ripple/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "()J", "b", "Landroidx/compose/material/ripple/l;", "()Landroidx/compose/material/ripple/l;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class et {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21799c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.material.ripple.l f21801b;

    public /* synthetic */ et(long j10, androidx.compose.material.ripple.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, lVar);
    }

    public final long a() {
        return this.f21800a;
    }

    @qd.m
    public final androidx.compose.material.ripple.l b() {
        return this.f21801b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof et)) {
            return false;
        }
        et etVar = (et) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21800a, etVar.f21800a) && Intrinsics.g(this.f21801b, etVar.f21801b);
    }

    public int hashCode() {
        int iK = androidx.compose.ui.graphics.h2.K(this.f21800a) * 31;
        androidx.compose.material.ripple.l lVar = this.f21801b;
        return iK + (lVar != null ? lVar.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RippleConfiguration(color=");
        androidx.compose.animation.c1.a(this.f21800a, sb2, ", rippleAlpha=");
        sb2.append(this.f21801b);
        sb2.append(')');
        return sb2.toString();
    }

    private et(long j10, androidx.compose.material.ripple.l lVar) {
        this.f21800a = j10;
        this.f21801b = lVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public et(long j10, androidx.compose.material.ripple.l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        this(j10, (i10 & 2) != 0 ? null : lVar);
    }
}