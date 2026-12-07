package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyListPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010$R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0016\u0010(\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/lazy/a;", "Landroidx/compose/foundation/lazy/w0;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "", "h", "()V", "Landroidx/compose/foundation/lazy/i0;", "", "scrollingForward", "d", "(Landroidx/compose/foundation/lazy/i0;Z)I", "currentPrefetchingIndex", "f", "(Landroidx/compose/foundation/lazy/i0;IZ)V", "Landroidx/compose/foundation/lazy/v0;", "", "delta", "layoutInfo", "e", "(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V", "g", "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V", "Landroidx/compose/foundation/lazy/layout/z2;", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/z2;I)V", "I", "b", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "Landroidx/compose/foundation/lazy/layout/t1$b;", "currentPrefetchHandle", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private t1.b f10750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10753f;

    public a() {
        this(0, 1, null);
    }

    private final int d(i0 i0Var, boolean z10) {
        return z10 ? ((x) CollectionsKt.u3(i0Var.i())).getIndex() + 1 : ((x) CollectionsKt.G2(i0Var.i())).getIndex() - 1;
    }

    private final void f(i0 i0Var, int i10, boolean z10) {
        if (i10 == -1 || i0Var.i().isEmpty() || i10 == d(i0Var, z10)) {
            return;
        }
        h();
    }

    private final void h() {
        this.f10749b = -1;
        t1.b bVar = this.f10750c;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f10750c = null;
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void a(@qd.l z2 z2Var, int i10) {
        int iE = z2Var.e() == -1 ? this.f10748a : z2Var.e();
        for (int i11 = 0; i11 < iE; i11++) {
            z2Var.d(i10 + i11);
        }
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void e(@qd.l v0 v0Var, float f10, @qd.l i0 i0Var) {
        t1.b bVar;
        t1.b bVar2;
        if (!i0Var.i().isEmpty()) {
            boolean z10 = f10 < 0.0f;
            int iD = d(i0Var, z10);
            if (iD >= 0 && iD < i0Var.d()) {
                if (iD != this.f10749b) {
                    if (this.f10751d != z10) {
                        h();
                    }
                    this.f10751d = z10;
                    this.f10749b = iD;
                    this.f10750c = v0.b(v0Var, iD, null, 2, null);
                }
                if (z10) {
                    x xVar = (x) CollectionsKt.u3(i0Var.i());
                    if (((xVar.m() + xVar.b()) + i0Var.h()) - i0Var.f() < (-f10) && (bVar2 = this.f10750c) != null) {
                        bVar2.c();
                    }
                } else if (i0Var.e() - ((x) CollectionsKt.G2(i0Var.i())).b() < f10 && (bVar = this.f10750c) != null) {
                    bVar.c();
                }
            }
        }
        this.f10753f = f10;
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void g(@qd.l v0 v0Var, @qd.l i0 i0Var) {
        f(i0Var, this.f10749b, this.f10751d);
        int iD = i0Var.d();
        int i10 = this.f10752e;
        if (i10 != -1 && this.f10753f != 0.0f && i10 != iD && !i0Var.i().isEmpty()) {
            int iD2 = d(i0Var, this.f10753f < 0.0f);
            if (iD2 >= 0 && iD2 < iD) {
                this.f10749b = iD2;
                this.f10750c = v0.b(v0Var, iD2, null, 2, null);
            }
        }
        this.f10752e = iD;
    }

    public a(int i10) {
        this.f10748a = i10;
        this.f10749b = -1;
        this.f10752e = -1;
    }

    public /* synthetic */ a(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 2 : i10);
    }
}