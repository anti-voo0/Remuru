package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutPinnableItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "key", "", "index", "Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItemList", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/s1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n1047#2,6:162\n1047#2,6:169\n75#3:168\n68#4,5:175\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n52#1:162,6\n55#1:169,6\n54#1:168\n55#1:175,5\n*E\n"})
public final class r1 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n1#1,629:1\n55#2:630\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f11632a;

        public a(o1 o1Var) {
            this.f11632a = o1Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f11632a.d();
        }
    }

    public static androidx.compose.runtime.r1 a(o1 o1Var, androidx.compose.runtime.s1 s1Var) {
        return new a(o1Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = z4.f.W, key = 872548579, startOffset = 1875)
    @androidx.compose.runtime.q
    public static final void c(@qd.m final Object obj, final int i10, @qd.l final s1 s1Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(872548579);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(s1Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(872548579, i12, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:50)");
            }
            boolean zM = h0VarA0.M(obj) | h0VarA0.M(s1Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new o1(obj, s1Var);
                h0VarA0.h0(objR0);
            }
            final o1 o1Var = (o1) objR0;
            o1Var.e(i10);
            o1Var.f((androidx.compose.ui.layout.r2) h0VarA0.f0(androidx.compose.ui.layout.s2.a()));
            boolean zM2 = h0VarA0.M(o1Var);
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return new r1.a(o1Var);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.y1.d(o1Var, (Function1) objR02, h0VarA0, 0);
            androidx.compose.runtime.y0.f(androidx.compose.ui.layout.s2.a().e(o1Var), function2, h0VarA0, ((i12 >> 6) & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return r1.e(obj, i10, s1Var, function2, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final androidx.compose.runtime.r1 d(o1 o1Var, androidx.compose.runtime.s1 s1Var) {
        return new a(o1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Object obj, int i10, s1 s1Var, Function2 function2, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(obj, i10, s1Var, function2, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }
}