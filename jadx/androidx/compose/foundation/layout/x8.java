package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/layout/x8;", "", "Landroidx/collection/n2;", "Landroidx/compose/foundation/layout/y5;", "gridItems", "Landroidx/compose/ui/unit/v;", "gridSize", "<init>", "(Landroidx/collection/n2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/collection/n2;", "()Landroidx/collection/n2;", "b", "J", "()J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.n2<y5> f10669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10670b;

    public /* synthetic */ x8(androidx.collection.n2 n2Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n2Var, j10);
    }

    @qd.l
    public final androidx.collection.n2<y5> a() {
        return this.f10669a;
    }

    public final long b() {
        return this.f10670b;
    }

    private x8(androidx.collection.n2<y5> n2Var, long j10) {
        this.f10669a = n2Var;
        this.f10670b = j10;
    }
}