package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/compose/animation/core/c;", "Landroidx/compose/ui/unit/i;", "target", "Landroidx/compose/foundation/interaction/g;", "from", "to", "", "d", "(Landroidx/compose/animation/core/c;FLandroidx/compose/foundation/interaction/g;Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/a4;", "a", "Landroidx/compose/animation/core/a4;", "DefaultIncomingSpec", "b", "DefaultOutgoingSpec", "c", "HoveredOutgoingSpec", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<androidx.compose.ui.unit.i> f16360a = new androidx.compose.animation.core.a4<>(120, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<androidx.compose.ui.unit.i> f16361b = new androidx.compose.animation.core.a4<>(150, 0, new androidx.compose.animation.core.e0(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<androidx.compose.ui.unit.i> f16362c = new androidx.compose.animation.core.a4<>(120, 0, new androidx.compose.animation.core.e0(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    @qd.m
    public static final Object d(@qd.l androidx.compose.animation.core.c<androidx.compose.ui.unit.i, ?> cVar, float f10, @qd.m androidx.compose.foundation.interaction.g gVar, @qd.m androidx.compose.foundation.interaction.g gVar2, @qd.l Continuation<? super Unit> continuation) {
        androidx.compose.animation.core.n<androidx.compose.ui.unit.i> nVarA = gVar2 != null ? aa.f16262a.a(gVar2) : gVar != null ? aa.f16262a.b(gVar) : null;
        if (nVarA != null) {
            Object objI = androidx.compose.animation.core.c.i(cVar, androidx.compose.ui.unit.i.d(f10), nVarA, null, null, continuation, 12, null);
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
        }
        Object objC = cVar.C(androidx.compose.ui.unit.i.d(f10), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public static /* synthetic */ Object e(androidx.compose.animation.core.c cVar, float f10, androidx.compose.foundation.interaction.g gVar, androidx.compose.foundation.interaction.g gVar2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        if ((i10 & 4) != 0) {
            gVar2 = null;
        }
        return d(cVar, f10, gVar, gVar2, continuation);
    }
}