package androidx.compose.material3;

import androidx.compose.foundation.interaction.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JI\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R(\u00105\u001a\u0004\u0018\u00010\n2\b\u00100\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002060*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010.R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Landroidx/compose/material3/si;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "", "enabled", "isError", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/ui/graphics/j5;", "textFieldShape", "Landroidx/compose/ui/unit/i;", "focusedIndicatorWidth", "unfocusedIndicatorWidth", "<init>", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Jc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Hc", "()V", "Kc", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)V", "Pb", "s", "Z", "t", "u", "Landroidx/compose/foundation/interaction/h;", "v", "F", "w", "x", "focused", "Lkotlinx/coroutines/m2;", "y", "Lkotlinx/coroutines/m2;", "trackFocusStateJob", "z", "Landroidx/compose/material3/j40;", "_colors", "Landroidx/compose/animation/core/c;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/animation/core/u;", "A", "Landroidx/compose/animation/core/c;", "colorAnimatable", "value", "B", "Landroidx/compose/ui/graphics/j5;", "Ic", "(Landroidx/compose/ui/graphics/j5;)V", "_shape", "Landroidx/compose/animation/core/r;", "C", "widthAnimatable", "Landroidx/compose/ui/draw/i;", "D", "Landroidx/compose/ui/draw/i;", "drawWithCacheModifierNode", "Gc", "()Landroidx/compose/material3/j40;", "w4", "()Landroidx/compose/ui/graphics/j5;", "shape", "Ib", "()Z", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1663:1\n61#2:1664\n57#2:1667\n61#2:1670\n70#3:1665\n60#3:1668\n70#3:1671\n22#4:1666\n22#4:1669\n22#4:1672\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/IndicatorLineNode\n*L\n1644#1:1664\n1645#1:1667\n1646#1:1670\n1644#1:1665\n1645#1:1668\n1646#1:1671\n1644#1:1666\n1645#1:1669\n1646#1:1672\n*E\n"})
public final class si extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h {
    public static final int E = 8;

    @qd.m
    private androidx.compose.animation.core.c<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> A;

    @qd.m
    private androidx.compose.ui.graphics.j5 B;

    @qd.l
    private final androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> C;

    @qd.l
    private final androidx.compose.ui.draw.i D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f27138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.interaction.h f27140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f27141v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f27142w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f27143x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f27144y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private j40 f27145z;

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", f = "TextField.kt", i = {}, l = {1599}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27146a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return si.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.animation.core.n nVarP;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27146a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = si.this.A;
                if (cVar != null) {
                    androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(si.this.Gc().X(si.this.f27138s, si.this.f27139t, si.this.f27143x));
                    if (si.this.f27138s) {
                        si siVar = si.this;
                        qj.f26453a.getClass();
                        nVarP = jm.a((im) androidx.compose.ui.node.i.a(siVar, wj.f28477c), c0.h1.FastEffects);
                    } else {
                        nVarP = androidx.compose.animation.core.o.p(0, 1, null);
                    }
                    androidx.compose.animation.core.n nVar = nVarP;
                    this.f27146a = 1;
                    obj = androidx.compose.animation.core.c.i(cVar, h2VarN, nVar, null, null, this, 12, null);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", f = "TextField.kt", i = {}, l = {1611}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27148a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return si.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.animation.core.n nVarP;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27148a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = si.this.C;
                androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d((si.this.f27143x && si.this.f27138s) ? si.this.f27141v : si.this.f27142w);
                if (si.this.f27138s) {
                    si siVar = si.this;
                    qj.f26453a.getClass();
                    nVarP = jm.a((im) androidx.compose.ui.node.i.a(siVar, wj.f28477c), c0.h1.FastSpatial);
                } else {
                    nVarP = androidx.compose.animation.core.o.p(0, 1, null);
                }
                androidx.compose.animation.core.n nVar = nVarP;
                this.f27148a = 1;
                if (androidx.compose.animation.core.c.i(cVar, iVarD, nVar, null, null, this, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$onAttach$1", f = "TextField.kt", i = {}, l = {1569}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27150a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return si.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27150a;
            if (i10 == 0) {
                ResultKt.n(obj);
                si siVar = si.this;
                this.f27150a = 1;
                if (siVar.Jc(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<c.a> f27152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ si f27153b;

        d(List<c.a> list, si siVar) {
            this.f27152a = list;
            this.f27153b = siVar;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
            if (gVar instanceof c.a) {
                this.f27152a.add(gVar);
            } else if (gVar instanceof c.b) {
                this.f27152a.remove(((c.b) gVar).a());
            }
            boolean z10 = !this.f27152a.isEmpty();
            if (z10 != this.f27153b.f27143x) {
                this.f27153b.f27143x = z10;
                this.f27153b.Hc();
            }
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$update$1", f = "TextField.kt", i = {}, l = {1537}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27154a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return si.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27154a;
            if (i10 == 0) {
                ResultKt.n(obj);
                si siVar = si.this;
                this.f27154a = 1;
                if (siVar.Jc(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ si(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, hVar, j40Var, j5Var, f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r Ec(final si siVar, androidx.compose.ui.draw.k kVar) {
        float fA = kVar.a() * ((androidx.compose.ui.unit.i) siVar.C.v()).u();
        androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
        androidx.compose.ui.graphics.z3.a(d4VarA, siVar.w4().a(kVar.e(), kVar.getLayoutDirection(), kVar));
        androidx.compose.ui.graphics.d4 d4VarA2 = androidx.compose.ui.graphics.c1.a();
        androidx.compose.ui.graphics.d4.s(d4VarA2, new o0.j(0.0f, Float.intBitsToFloat((int) (kVar.e() & 4294967295L)) - fA, Float.intBitsToFloat((int) (kVar.e() >> 32)), Float.intBitsToFloat((int) (kVar.e() & 4294967295L))), null, 2, null);
        final androidx.compose.ui.graphics.d4 d4VarR = d4VarA2.r(d4VarA);
        return kVar.O(new Function1() { // from class: androidx.compose.material3.ri
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return si.Fc(d4VarR, siVar, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Fc(androidx.compose.ui.graphics.d4 d4Var, si siVar, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.animation.core.c<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> cVar2 = siVar.A;
        Intrinsics.m(cVar2);
        androidx.compose.ui.graphics.drawscope.f.Q4(cVar, d4Var, new androidx.compose.ui.graphics.l5(((androidx.compose.ui.graphics.h2) cVar2.v()).M(), null), 0.0f, null, null, 0, 60, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j40 Gc() {
        j40 j40Var = this.f27145z;
        return j40Var == null ? n40.f25086a.q((o6) androidx.compose.ui.node.i.a(this, r6.p()), (androidx.compose.foundation.text.selection.v5) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.selection.x5.c())) : j40Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hc() {
        kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
        kotlinx.coroutines.k.f(Bb(), null, null, new b(null), 3, null);
    }

    private final void Ic(androidx.compose.ui.graphics.j5 j5Var) {
        if (Intrinsics.g(this.B, j5Var)) {
            return;
        }
        this.B = j5Var;
        this.D.d9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Jc(Continuation<? super Unit> continuation) {
        this.f27143x = false;
        Object objCollect = this.f27140u.c().collect(new d(new ArrayList(), this), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    private final androidx.compose.ui.graphics.j5 w4() {
        androidx.compose.ui.graphics.j5 j5Var = this.B;
        return j5Var == null ? dx.g((bx) androidx.compose.ui.node.i.a(this, dx.h()), c0.v0.f68062a.e()) : j5Var;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    public final void Kc(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11) {
        boolean z12;
        boolean z13 = true;
        if (this.f27138s != z10) {
            this.f27138s = z10;
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f27139t != z11) {
            this.f27139t = z11;
            z12 = true;
        }
        if (this.f27140u != hVar) {
            this.f27140u = hVar;
            kotlinx.coroutines.m2 m2Var = this.f27144y;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f27144y = kotlinx.coroutines.k.f(Bb(), null, null, new e(null), 3, null);
        }
        if (!Intrinsics.g(this.f27145z, j40Var)) {
            this.f27145z = j40Var;
            z12 = true;
        }
        if (!Intrinsics.g(this.B, j5Var)) {
            Ic(j5Var);
            z12 = true;
        }
        if (!androidx.compose.ui.unit.i.l(this.f27141v, f10)) {
            this.f27141v = f10;
            z12 = true;
        }
        if (androidx.compose.ui.unit.i.l(this.f27142w, f11)) {
            z13 = z12;
        } else {
            this.f27142w = f11;
        }
        if (z13) {
            Hc();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f27144y = kotlinx.coroutines.k.f(Bb(), null, null, new c(null), 3, null);
        if (this.A == null) {
            long jX = Gc().X(this.f27138s, this.f27139t, this.f27143x);
            this.A = new androidx.compose.animation.core.c<>(androidx.compose.ui.graphics.h2.n(jX), (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(androidx.compose.ui.graphics.h2.E(jX)), null, null, 12, null);
        }
    }

    private si(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11) {
        this.f27138s = z10;
        this.f27139t = z11;
        this.f27140u = hVar;
        this.f27141v = f10;
        this.f27142w = f11;
        this.f27145z = j40Var;
        this.B = j5Var;
        this.C = new androidx.compose.animation.core.c<>(androidx.compose.ui.unit.i.d((this.f27143x && z10) ? f10 : f11), androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
        androidx.compose.ui.draw.i iVarA = androidx.compose.ui.draw.q.a(new Function1() { // from class: androidx.compose.material3.qi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return si.Ec(this.f26452a, (androidx.compose.ui.draw.k) obj);
            }
        });
        gc(iVarA);
        this.D = iVarA;
    }
}