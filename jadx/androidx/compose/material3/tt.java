package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/tt;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "dividerColor", "Landroidx/compose/material3/j40;", "inputFieldColors", "<init>", "(JJLandroidx/compose/material3/j40;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "()J", "b", "c", "Landroidx/compose/material3/j40;", "()Landroidx/compose/material3/j40;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
public final class tt {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f27632d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j40 f27635c;

    public /* synthetic */ tt(long j10, long j11, j40 j40Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j40Var);
    }

    public final long a() {
        return this.f27633a;
    }

    public final long b() {
        return this.f27634b;
    }

    @qd.l
    public final j40 c() {
        return this.f27635c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) obj;
        return androidx.compose.ui.graphics.h2.y(this.f27633a, ttVar.f27633a) && ULong.o(this.f27634b, ttVar.f27634b) && Intrinsics.g(this.f27635c, ttVar.f27635c);
    }

    public int hashCode() {
        return this.f27635c.hashCode() + androidx.compose.animation.d1.a(this.f27634b, androidx.compose.ui.graphics.h2.K(this.f27633a) * 31, 31);
    }

    @Deprecated(message = "Use overload that takes `inputFieldColors", replaceWith = @ReplaceWith(expression = "SearchBarColors(containerColor, dividerColor, inputFieldColors)", imports = {}))
    public /* synthetic */ tt(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    private tt(long j10, long j11, j40 j40Var) {
        this.f27633a = j10;
        this.f27634b = j11;
        this.f27635c = j40Var;
    }

    private tt(long j10, long j11) {
        this(j10, j11, nv.f25290a);
    }
}