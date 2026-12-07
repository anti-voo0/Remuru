package androidx.compose.material3.internal;

import androidx.compose.material3.f7;
import androidx.compose.material3.q50;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.text.v4;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProvideContentColorTextStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "contentColor", "Landroidx/compose/ui/text/v4;", "textStyle", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "b", "(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProvideContentColorTextStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProvideContentColorTextStyle.kt\nandroidx/compose/material3/internal/ProvideContentColorTextStyleKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,47:1\n75#2:48\n*S KotlinDebug\n*F\n+ 1 ProvideContentColorTextStyle.kt\nandroidx/compose/material3/internal/ProvideContentColorTextStyleKt\n*L\n40#1:48\n*E\n"})
public final class k3 {
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void b(final long j10, @qd.l final v4 v4Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-684938728);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-684938728, i11, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)");
            }
            androidx.compose.runtime.y0.g(new h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(((v4) h0VarA0.f0(q50.I())).e0(v4Var))}, function2, h0VarA0, ((i11 >> 3) & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.j3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k3.c(j10, v4Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(long j10, v4 v4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        b(j10, v4Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}