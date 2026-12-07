package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012<\u0010\u000b\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013RM\u0010\u000b\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/m2;", "Landroidx/compose/animation/l2;", "", "clip", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "initialSize", "targetSize", "Landroidx/compose/animation/core/z0;", "sizeAnimationSpec", "<init>", "(ZLkotlin/jvm/functions/Function2;)V", "e", "(JJ)Landroidx/compose/animation/core/z0;", "a", "Z", "d", "()Z", "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m2 implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> f7379b;

    /* JADX WARN: Multi-variable type inference failed */
    public m2(boolean z10, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, ? extends androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> function2) {
        this.f7378a = z10;
        this.f7379b = function2;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> a() {
        return this.f7379b;
    }

    @Override // androidx.compose.animation.l2
    public boolean d() {
        return this.f7378a;
    }

    @Override // androidx.compose.animation.l2
    @qd.l
    public androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> e(long j10, long j11) {
        return this.f7379b.invoke(androidx.compose.ui.unit.v.b(j10), androidx.compose.ui.unit.v.b(j11));
    }

    public /* synthetic */ m2(boolean z10, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, function2);
    }
}