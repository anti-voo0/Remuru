package androidx.compose.foundation.lazy.layout;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/layout/r;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "itemOffset", "Landroidx/compose/animation/core/p;", "", "Landroidx/compose/animation/core/r;", "previousAnimation", "<init>", "(ILandroidx/compose/animation/core/p;)V", "a", "I", "()I", "b", "Landroidx/compose/animation/core/p;", "()Landroidx/compose/animation/core/p;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> f11626b;

    public r(int i10, @qd.l androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> pVar) {
        this.f11625a = i10;
        this.f11626b = pVar;
    }

    public final int a() {
        return this.f11625a;
    }

    @qd.l
    public final androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> b() {
        return this.f11626b;
    }
}