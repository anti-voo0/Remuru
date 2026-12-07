package androidx.compose.ui.relocation;

import androidx.compose.runtime.collection.d;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.unit.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.j;
import o0.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/j;", "Lkotlin/Function0;", "Lo0/j;", "bounds", "", "a", "(Landroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,75:1\n151#2:76\n315#3:77\n269#3,6:78\n101#3:84\n102#3,8:89\n586#3,6:97\n316#3:103\n594#3:104\n589#3,9:105\n602#3,2:115\n604#3,8:120\n612#3,9:131\n621#3,8:143\n111#3,7:151\n318#3:158\n57#4,4:85\n247#5:114\n240#6,3:117\n243#6,3:140\n1107#7:128\n1085#7,2:129\n*S KotlinDebug\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt\n*L\n64#1:76\n64#1:77\n64#1:78,6\n64#1:84\n64#1:89,8\n64#1:97,6\n64#1:103\n64#1:104\n64#1:105,9\n64#1:115,2\n64#1:120,8\n64#1:131,9\n64#1:143,8\n64#1:151,7\n64#1:158\n64#1:85,4\n64#1:114\n64#1:117,3\n64#1:140,3\n64#1:128\n64#1:129,2\n*E\n"})
public final class b {

    /* JADX INFO: compiled from: BringIntoViewModifierNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo0/j;", "d", "()Lo0/j;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nBringIntoViewModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt$bringIntoView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    static final class a extends Lambda implements Function0<j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<j> f35832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0 f35833c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<j> function0, j0 j0Var) {
            super(0);
            this.f35832b = function0;
            this.f35833c = j0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final j invoke() {
            j jVarInvoke;
            Function0<j> function0 = this.f35832b;
            if (function0 != null && (jVarInvoke = function0.invoke()) != null) {
                return jVarInvoke;
            }
            j0 j0Var = this.f35833c;
            if (!j0Var.z()) {
                j0Var = null;
            }
            if (j0Var != null) {
                return o.m(w.h(j0Var.b()));
            }
            return null;
        }
    }

    @m
    public static final Object a(@l androidx.compose.ui.node.j jVar, @m Function0<j> function0, @l Continuation<? super Unit> continuation) {
        Object obj;
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            return Unit.f107790a;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = k.z(jVar);
        loop0: while (true) {
            obj = null;
            if (l0VarZ == null) {
                break;
            }
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 524288) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 524288) != 0) {
                        g0.d dVarS = dVarHb;
                        d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof androidx.compose.ui.relocation.a) {
                                obj = dVarS;
                                break loop0;
                            }
                            if ((dVarS.Eb() & 524288) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 524288) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        androidx.compose.ui.relocation.a aVar = (androidx.compose.ui.relocation.a) obj;
        if (aVar == null) {
            return Unit.f107790a;
        }
        j0 j0VarX = k.x(jVar);
        Object objN8 = aVar.n8(j0VarX, new a(function0, j0VarX), continuation);
        return objN8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objN8 : Unit.f107790a;
    }

    public static /* synthetic */ Object b(androidx.compose.ui.node.j jVar, Function0 function0, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        return a(jVar, function0, continuation);
    }
}