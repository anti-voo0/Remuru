package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.x3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u001a\u001a\u00020\r*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/material/ripple/s;", "Landroidx/compose/foundation/x3;", "", "bounded", "Landroidx/compose/runtime/d9;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(ZLandroidx/compose/runtime/d9;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "", "c", "(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V", "e", "(Landroidx/compose/foundation/interaction/l$b;)V", "Landroidx/compose/foundation/interaction/g;", "g", "(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/h2;", "color", "d", "(Landroidx/compose/ui/graphics/drawscope/f;FJ)V", "a", "Z", "Landroidx/compose/material/ripple/z;", "b", "Landroidx/compose/material/ripple/z;", "stateLayer", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@Deprecated(message = "Replaced by the new RippleNode implementation")
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleIndicationInstance\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,530:1\n132#2:531\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleIndicationInstance\n*L\n294#1:531\n*E\n"})
public abstract class s implements x3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19166c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final z f19168b;

    public s(boolean z10, @qd.l final d9<l> d9Var) {
        this.f19167a = z10;
        this.f19168b = new z(z10, new Function0() { // from class: androidx.compose.material.ripple.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (l) d9Var.getValue();
            }
        });
    }

    public static l b(d9 d9Var) {
        return (l) d9Var.getValue();
    }

    private static final l f(d9 d9Var) {
        return (l) d9Var.getValue();
    }

    public abstract void c(@qd.l l.b bVar, @qd.l r0 r0Var);

    public final void d(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10, long j10) {
        this.f19168b.b(fVar, Float.isNaN(f10) ? n.a(fVar, this.f19167a, fVar.e()) : fVar.va(f10), j10);
    }

    public abstract void e(@qd.l l.b bVar);

    public final void g(@qd.l androidx.compose.foundation.interaction.g gVar, @qd.l r0 r0Var) {
        this.f19168b.c(gVar, r0Var);
    }
}