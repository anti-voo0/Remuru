package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aC\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/zd;", "sizes", "Landroidx/compose/material3/pd;", "colors", "Landroidx/compose/material3/yd;", "shapes", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/zd;Landroidx/compose/material3/pd;Landroidx/compose/material3/yd;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "onPressed", "onReleasedOrCancelled", "s", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "", "isDragged", "isPressed", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragHandle.kt\nandroidx/compose/material3/DragHandleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,347:1\n1282#2,6:348\n1282#2,6:354\n1282#2,6:360\n1282#2,6:366\n1282#2,6:372\n1282#2,6:378\n85#3:384\n85#3:385\n117#3,2:386\n57#4:388\n61#4:395\n60#5:389\n70#5:396\n22#6,5:390\n22#6,5:397\n*S KotlinDebug\n*F\n+ 1 DragHandle.kt\nandroidx/compose/material3/DragHandleKt\n*L\n81#1:348,6\n83#1:354,6\n89#1:360,6\n90#1:366,6\n99#1:372,6\n116#1:378,6\n82#1:384\n83#1:385\n83#1:386,2\n110#1:388\n111#1:395\n110#1:389\n111#1:396\n110#1:390,5\n111#1:397,5\n*E\n"})
public final class xd {

    /* JADX INFO: compiled from: DragHandle.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f28854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f28855b;

        /* JADX INFO: renamed from: androidx.compose.material3.xd$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragHandle.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.DragHandleKt$pressable$1$1", f = "DragHandle.kt", i = {0}, l = {341, 343}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class C0208a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f28856b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f28857c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f28858d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f28859e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0208a(Function0<Unit> function0, Function0<Unit> function02, Continuation<? super C0208a> continuation) {
                super(2, continuation);
                this.f28858d = function0;
                this.f28859e = function02;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0208a c0208a = new C0208a(this.f28858d, this.f28859e, continuation);
                c0208a.f28857c = obj;
                return c0208a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
            
                if (androidx.compose.foundation.gestures.j5.w(r1, r11, r10) == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                C0208a c0208a;
                androidx.compose.ui.input.pointer.c cVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f28856b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f28857c;
                    androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                    this.f28857c = cVar2;
                    this.f28856b = 1;
                    c0208a = this;
                    if (androidx.compose.foundation.gestures.j5.f(cVar2, false, uVar, c0208a, 1, null) != coroutineSingletons) {
                        cVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    c0208a = this;
                    c0208a.f28859e.invoke();
                    return Unit.f107790a;
                }
                cVar = (androidx.compose.ui.input.pointer.c) this.f28857c;
                ResultKt.n(obj);
                c0208a = this;
                c0208a.f28858d.invoke();
                androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
                c0208a.f28857c = null;
                c0208a.f28856b = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((C0208a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(Function0<Unit> function0, Function0<Unit> function02) {
            this.f28854a = function0;
            this.f28855b = function02;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new C0208a(this.f28854a, this.f28855b, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.m androidx.compose.ui.g0 g0Var, @qd.m zd zdVar, @qd.m pd pdVar, @qd.m yd ydVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        zd zdVar2;
        final pd pdVarA;
        final yd ydVarE;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.g0 g0Var3;
        final zd zdVarG;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1693656835);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                zdVar2 = zdVar;
                int i14 = h0VarA0.M(zdVar2) ? 32 : 16;
                i12 |= i14;
            } else {
                zdVar2 = zdVar;
            }
            i12 |= i14;
        } else {
            zdVar2 = zdVar;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                pdVarA = pdVar;
                int i15 = h0VarA0.M(pdVarA) ? 256 : 128;
                i12 |= i15;
            } else {
                pdVarA = pdVar;
            }
            i12 |= i15;
        } else {
            pdVarA = pdVar;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                ydVarE = ydVar;
                int i16 = h0VarA0.M(ydVarE) ? 2048 : 1024;
                i12 |= i16;
            } else {
                ydVarE = ydVar;
            }
            i12 |= i16;
        } else {
            ydVarE = ydVar;
        }
        int i17 = i11 & 16;
        if (i17 == 0) {
            if ((i10 & 24576) == 0) {
                jVar2 = jVar;
                i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
            }
            boolean z10 = true;
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                zdVarG = zdVar2;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        zdVarG = na0.f25153a.g();
                        i12 &= -113;
                    } else {
                        zdVarG = zdVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        pdVarA = na0.f25153a.a(h0VarA0, 6);
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        ydVarE = na0.f25153a.e(h0VarA0, 6);
                    }
                    if (i17 != 0) {
                        jVar2 = null;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    g0Var3 = g0Var2;
                    zdVarG = zdVar2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1693656835, i12, -1, "androidx.compose.material3.VerticalDragHandle (DragHandle.kt:78)");
                }
                if (jVar2 == null) {
                    h0VarA0.N(-1544610024);
                    Object objR0 = h0VarA0.r0();
                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = androidx.compose.foundation.interaction.i.a();
                        h0VarA0.h0(objR0);
                    }
                    jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-188374113);
                    h0VarA0.J();
                    jVar3 = jVar2;
                }
                final androidx.compose.runtime.d9 d9VarA = androidx.compose.foundation.interaction.b.a(jVar3, h0VarA0, 0);
                Object objR02 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR02 == aVar.a()) {
                    objR02 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
                    h0VarA0.h0(objR02);
                }
                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.q3.b(xi.j(g0Var3), jVar3, false, 2, null);
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar.a()) {
                    objR03 = new Function0() { // from class: androidx.compose.material3.rd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return xd.q(e5Var);
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                Function0 function0 = (Function0) objR03;
                Object objR04 = h0VarA0.r0();
                if (objR04 == aVar.a()) {
                    objR04 = new Function0() { // from class: androidx.compose.material3.sd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return xd.r(e5Var);
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                androidx.compose.ui.g0 g0VarS = s(g0VarB, jVar3, function0, (Function0) objR04);
                boolean zM = h0VarA0.M(d9VarA) | ((((i12 & 7168) ^ 3072) > 2048 && h0VarA0.M(ydVarE)) || (i12 & 3072) == 2048);
                Object objR05 = h0VarA0.r0();
                if (zM || objR05 == aVar.a()) {
                    objR05 = new Function1() { // from class: androidx.compose.material3.td
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return xd.j(ydVarE, d9VarA, e5Var, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0VarA0.h0(objR05);
                }
                androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(g0VarS, (Function1) objR05);
                boolean zM2 = h0VarA0.M(d9VarA) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0VarA0.M(zdVarG)) || (i12 & 48) == 32);
                Object objR06 = h0VarA0.r0();
                if (zM2 || objR06 == aVar.a()) {
                    objR06 = new Function3() { // from class: androidx.compose.material3.ud
                        @Override // kotlin.jvm.functions.Function3
                        public final Object r(Object obj, Object obj2, Object obj3) {
                            return xd.k(zdVarG, d9VarA, e5Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(g0VarC, (Function3) objR06);
                boolean zM3 = h0VarA0.M(d9VarA);
                if ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0VarA0.M(pdVarA)) && (i12 & androidx.media3.exoplayer.i5.R0) != 256) {
                    z10 = false;
                }
                boolean z11 = zM3 | z10;
                Object objR07 = h0VarA0.r0();
                if (z11 || objR07 == aVar.a()) {
                    objR07 = new Function1() { // from class: androidx.compose.material3.vd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return xd.m(pdVarA, d9VarA, e5Var, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR07);
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.a4.e(androidx.compose.ui.draw.q.b(g0VarA, (Function1) objR07), jVar3, ht.e(false, 0.0f, 0L, 7, null)), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            final pd pdVar2 = pdVarA;
            final androidx.compose.foundation.interaction.j jVar4 = jVar2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final zd zdVar3 = zdVarG;
                final yd ydVar2 = ydVarE;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xd.n(g0Var4, zdVar3, pdVar2, ydVar2, jVar4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 24576;
        jVar2 = jVar;
        boolean z102 = true;
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        final pd pdVar22 = pdVarA;
        final androidx.compose.foundation.interaction.j jVar42 = jVar2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final boolean i(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(yd ydVar, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.Y4(i(d9Var) ? ydVar.a() : o(e5Var) ? ydVar.b() : ydVar.c());
        j3Var.Q(true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 k(zd zdVar, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        long jE5 = h1Var.E5(i(d9Var) ? zdVar.a() : o(e5Var) ? zdVar.b() : zdVar.c());
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(Math.round(Float.intBitsToFloat((int) (jE5 >> 32))), Math.round(Float.intBitsToFloat((int) (jE5 & 4294967295L)))));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.qd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xd.l(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(pd pdVar, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, i(d9Var) ? pdVar.b() : o(e5Var) ? pdVar.c() : pdVar.a(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.g0 g0Var, zd zdVar, pd pdVar, yd ydVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(g0Var, zdVar, pdVar, ydVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final boolean o(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    private static final void p(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.runtime.e5 e5Var) {
        p(e5Var, true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.runtime.e5 e5Var) {
        p(e5Var, false);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 s(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, Function0<Unit> function0, Function0<Unit> function02) {
        return androidx.compose.ui.input.pointer.a1.e(g0Var, jVar, new a(function0, function02));
    }
}