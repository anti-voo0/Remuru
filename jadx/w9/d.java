package w9;

import androidx.compose.foundation.a2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.q;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ComposeExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0016\u0010\u0010\u001a\u00020\r*\u00020\f8Ç\u0002¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "", "onClick", "i", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "", "enabled", "", "threshold", "d", "(Landroidx/compose/ui/g0;ZJLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "", "h", "(FLandroidx/compose/runtime/h0;I)F", "px", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeExtensions.kt\ncom/sand/airdroidkid/common/ui/chatui/util/ComposeExtensionsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n75#2:31\n1#3:32\n*S KotlinDebug\n*F\n+ 1 ComposeExtensions.kt\ncom/sand/airdroidkid/common/ui/chatui/util/ComposeExtensionsKt\n*L\n10#1:31\n*E\n"})
public final class d {
    public static Unit a(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    public static Unit c(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    @l
    public static final g0 d(@l g0 g0Var, boolean z10, final long j10, @l final Function0<Unit> onClick) {
        Intrinsics.p(g0Var, "<this>");
        Intrinsics.p(onClick, "onClick");
        return a2.s(g0Var, z10, null, null, null, new Function0() { // from class: w9.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.f(j10, onClick);
            }
        }, 14, null);
    }

    public static /* synthetic */ g0 e(g0 g0Var, boolean z10, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            j10 = 300;
        }
        return d(g0Var, z10, j10, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(long j10, final Function0 function0) {
        e.f119499a.a(j10, new Function0() { // from class: w9.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function0.invoke();
                return Unit.f107790a;
            }
        });
        return Unit.f107790a;
    }

    private static final Unit g(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    @k0(endOffset = 354, key = 402850883, startOffset = 289)
    @q
    @JvmName(name = "getPx")
    public static final float h(float f10, @m h0 h0Var, int i10) {
        return ((androidx.compose.ui.unit.e) h0Var.f0(o1.m())).va(f10);
    }

    @l
    public static final g0 i(@l g0 g0Var, @l final Function0<Unit> onClick) {
        Intrinsics.p(g0Var, "<this>");
        Intrinsics.p(onClick, "onClick");
        return a2.o(g0Var, null, null, false, null, null, new Function0() { // from class: w9.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                onClick.invoke();
                return Unit.f107790a;
            }
        }, 28, null);
    }

    private static final Unit j(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }
}