package androidx.compose.ui.scrollcapture;

import androidx.compose.foundation.gestures.i0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.semantics.e0;
import androidx.compose.ui.semantics.f0;
import androidx.compose.ui.semantics.p;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.unit.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\f\u001a\u00020\u0006*\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0004H\u0082\b¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"E\u0010\u001a\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0011*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001d\u001a\u00020\n*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/semantics/z;", "fromNode", "", "depth", "Lkotlin/Function1;", "Landroidx/compose/ui/scrollcapture/l;", "", "onCandidate", "e", "(Landroidx/compose/ui/semantics/z;ILkotlin/jvm/functions/Function1;)V", "", "onNode", "d", "(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function1;)V", "", "b", "(Landroidx/compose/ui/semantics/z;)Ljava/util/List;", "Lkotlin/Function2;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "offset", "Lkotlin/coroutines/Continuation;", "", "c", "(Landroidx/compose/ui/semantics/z;)Lkotlin/jvm/functions/Function2;", "scrollCaptureScrollByAction", "a", "(Landroidx/compose/ui/semantics/z;)Z", "canScrollVertically", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,232:1\n198#1:233\n199#1:237\n200#1:239\n201#1:241\n202#1:243\n203#1,5:249\n1107#2:234\n1085#2,2:235\n1107#2:254\n1085#2,2:255\n136#3:238\n519#3:240\n44#3:242\n136#3:257\n519#3:258\n44#3:259\n136#3:260\n78#4,5:244\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n*L\n128#1:233\n128#1:237\n128#1:239\n128#1:241\n128#1:243\n128#1:249,5\n128#1:234\n128#1:235,2\n198#1:254\n198#1:255,2\n128#1:238\n128#1:240\n128#1:242\n199#1:257\n200#1:258\n201#1:259\n204#1:260\n138#1:244,5\n*E\n"})
public final class m {
    private static final boolean a(z zVar) {
        Function2<o0.g, Continuation<? super o0.g>, Object> function2C = c(zVar);
        p pVar = (p) t.a(zVar.G(), f0.f35911a.U());
        return (function2C == null || pVar == null || pVar.a().invoke().floatValue() <= 0.0f) ? false : true;
    }

    private static final List<z> b(z zVar) {
        return zVar.p(false, false, false);
    }

    @qd.m
    public static final Function2<o0.g, Continuation<? super o0.g>, Object> c(@qd.l z zVar) {
        return (Function2) t.a(zVar.G(), r.f36017a.z());
    }

    private static final void d(z zVar, Function1<? super z, Boolean> function1) {
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z[16], 0);
        dVar.c(dVar.J(), zVar.p(false, false, false));
        while (dVar.J() != 0) {
            z zVar2 = (z) i0.a(dVar, 1);
            if (function1.invoke(zVar2).booleanValue()) {
                dVar.c(dVar.J(), zVar2.p(false, false, false));
            }
        }
    }

    private static final void e(z zVar, int i10, Function1<? super l, Unit> function1) {
        z zVar2;
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z[16], 0);
        List<z> listP = zVar.p(false, false, false);
        while (true) {
            dVar.c(dVar.J(), listP);
            while (dVar.J() != 0) {
                zVar2 = (z) i0.a(dVar, 1);
                if (!e0.m(zVar2) && !zVar2.G().e(f0.f35911a.f())) {
                    m1 m1VarF = zVar2.f();
                    if (m1VarF == null) {
                        throw androidx.compose.ui.autofill.a.a("Expected semantics node to have a coordinator.");
                    }
                    j0 j0VarX = m1VarF.X();
                    androidx.compose.ui.unit.t tVarE = u.e(k0.e(j0VarX, false, 1, null));
                    if (tVarE.K()) {
                        continue;
                    } else {
                        if (!a(zVar2)) {
                            break;
                        }
                        int i11 = 1 + i10;
                        function1.invoke(new l(zVar2, i11, tVarE, j0VarX));
                        e(zVar2, i11, function1);
                    }
                }
            }
            return;
            listP = zVar2.p(false, false, false);
        }
    }

    static /* synthetic */ void f(z zVar, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        e(zVar, i10, function1);
    }
}