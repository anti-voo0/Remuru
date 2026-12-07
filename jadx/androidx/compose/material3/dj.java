package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Label.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/dj;", "Landroidx/compose/material3/o90;", "", "isVisible", "isPersistent", "<init>", "(ZZ)V", "Landroidx/compose/foundation/z4;", "mutatePriority", "", "c", "(Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "()V", "a", "Z", "()Z", "b", "d", "Landroidx/compose/animation/core/y1;", "Landroidx/compose/animation/core/y1;", "()Landroidx/compose/animation/core/y1;", "transition", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class dj implements o90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.y1<Boolean> f21436c;

    /* JADX WARN: Illegal instructions before constructor call */
    public dj() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    @Override // androidx.compose.material3.o90
    public void a() {
    }

    @Override // androidx.compose.material3.o90
    @qd.l
    public androidx.compose.animation.core.y1<Boolean> b() {
        return this.f21436c;
    }

    @Override // androidx.compose.material3.o90
    @qd.m
    public Object c(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Continuation<? super Unit> continuation) {
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.o90
    public boolean d() {
        return this.f21435b;
    }

    @Override // androidx.compose.material3.o90
    public void dismiss() {
    }

    @Override // androidx.compose.material3.o90
    public boolean isVisible() {
        return this.f21434a;
    }

    public dj(boolean z10, boolean z11) {
        this.f21434a = z10;
        this.f21435b = z11;
        this.f21436c = new androidx.compose.animation.core.y1<>(Boolean.FALSE);
    }

    public /* synthetic */ dj(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11);
    }
}