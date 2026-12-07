package androidx.compose.foundation.text;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J@\u0010'\u001a\u00020\u001e2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010!\"\u0004\u0018\u00010\u00012\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0002\b%H\u0003¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001eH\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010,R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010:\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010.\u001a\u0004\b8\u0010,\"\u0004\b9\u0010\u0005R+\u0010>\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#¢\u0006\u0002\b%0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/compose/foundation/text/g9;", "", "Landroidx/compose/ui/text/f;", "initialText", "<init>", "(Landroidx/compose/ui/text/f;)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/c0;", "Landroidx/compose/foundation/text/LinkRange;", "link", "M", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/g0;", "A", "Landroidx/compose/ui/graphics/j5;", "L", "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/ui/graphics/d4;", "I", "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "z", "(Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/m4;)Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/z3;", "other", "H", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/platform/e5;", "uriHandler", "", "G", "(Landroidx/compose/ui/text/c0;Landroidx/compose/ui/platform/e5;)V", "", "keys", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/l6;", "Lkotlin/ExtensionFunctionType;", "block", "s", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "n", "(Landroidx/compose/runtime/h0;I)V", "y", "()Landroidx/compose/ui/text/f;", "a", "Landroidx/compose/ui/text/f;", "C", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "F", "()Landroidx/compose/ui/text/m4;", "K", "(Landroidx/compose/ui/text/m4;)V", "c", "E", "J", "text", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "d", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "annotators", "Lkotlin/Function0;", "", "D", "()Lkotlin/jvm/functions/Function0;", "shouldMeasureLinks", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextLinkScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,382:1\n85#2:383\n117#2,2:384\n30#3:386\n53#4,3:387\n150#5:390\n75#6:391\n35#7,3:392\n39#7:431\n35#7,5:432\n1047#8,6:395\n1047#8,6:401\n1047#8,6:407\n1047#8,6:413\n1047#8,6:419\n1047#8,6:425\n1047#8,6:437\n68#9,5:443\n*S KotlinDebug\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n*L\n66#1:383\n66#1:384,2\n180#1:386\n180#1:387,3\n180#1:390\n216#1:391\n219#1:392,3\n219#1:431\n307#1:432,5\n221#1:395,6\n225#1:401,6\n235#1:407,6\n244#1:413,6\n247#1:419,6\n257#1:425,6\n317#1:437,6\n319#1:443,5\n*E\n"})
public final class g9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13635e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f13636a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.f f13638c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13637b = androidx.compose.runtime.y8.g(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<Function1<l6, Unit>> f13639d = new SnapshotStateList<>();

    /* JADX INFO: compiled from: TextLinkScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", f = "TextLinkScope.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t5 f13641b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t5 t5Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13641b = t5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13641b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13640a;
            if (i10 == 0) {
                ResultKt.n(obj);
                t5 t5Var = this.f13641b;
                this.f13640a = 1;
                if (t5Var.e(this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n*L\n1#1,629:1\n319#2:630\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f13643b;

        public b(Function1 function1) {
            this.f13643b = function1;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            g9.this.f13639d.remove(this.f13643b);
        }
    }

    /* JADX INFO: compiled from: TextLinkScope.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/foundation/text/g9$c", "Landroidx/compose/ui/graphics/j5;", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements androidx.compose.ui.graphics.j5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.d4 f13644b;

        c(androidx.compose.ui.graphics.d4 d4Var) {
            this.f13644b = d4Var;
        }

        @Override // androidx.compose.ui.graphics.j5
        public androidx.compose.ui.graphics.y3 a(long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
            return new y3.a(this.f13644b);
        }
    }

    public g9(@qd.l androidx.compose.ui.text.f fVar) {
        this.f13636a = fVar;
        this.f13638c = fVar.b(new c9());
    }

    private final androidx.compose.ui.g0 A(androidx.compose.ui.g0 g0Var, final f.e<androidx.compose.ui.text.c0> eVar) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.foundation.text.t8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g9.B(this.f15857a, eVar, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(g9 g9Var, f.e eVar, androidx.compose.ui.graphics.j3 j3Var) {
        androidx.compose.ui.graphics.j5 j5VarL = g9Var.L(eVar);
        if (j5VarL != null) {
            j3Var.Y4(j5VarL);
            j3Var.Q(true);
        }
        return Unit.f107790a;
    }

    private final void G(androidx.compose.ui.text.c0 c0Var, androidx.compose.ui.platform.e5 e5Var) {
        androidx.compose.ui.text.d0 d0VarA;
        if (!(c0Var instanceof c0.b)) {
            if (!(c0Var instanceof c0.a) || (d0VarA = ((c0.a) c0Var).a()) == null) {
                return;
            }
            d0VarA.a(c0Var);
            return;
        }
        androidx.compose.ui.text.d0 d0VarA2 = ((c0.b) c0Var).a();
        if (d0VarA2 != null) {
            d0VarA2.a(c0Var);
        } else {
            try {
                e5Var.a(((c0.b) c0Var).e());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private final androidx.compose.ui.text.z3 H(androidx.compose.ui.text.z3 z3Var, androidx.compose.ui.text.z3 z3Var2) {
        return z3Var != null ? z3Var.E(z3Var2) : z3Var2;
    }

    private final androidx.compose.ui.graphics.d4 I(f.e<androidx.compose.ui.text.c0> eVar) {
        androidx.compose.ui.graphics.d4 d4VarA = null;
        if (!((Boolean) new v8(this).invoke()).booleanValue()) {
            return null;
        }
        androidx.compose.ui.text.m4 m4VarF = F();
        if (m4VarF != null) {
            f.e<androidx.compose.ui.text.c0> eVarZ = z(eVar, m4VarF);
            if (eVarZ == null) {
                return null;
            }
            d4VarA = m4VarF.A(eVarZ.i(), eVarZ.g());
            o0.j jVarD = m4VarF.d(eVarZ.i());
            ((androidx.compose.ui.graphics.v0) d4VarA).m(((((long) Float.floatToRawIntBits(m4VarF.r(eVarZ.i()) == m4VarF.r(eVarZ.g() + (-1)) ? Math.min(m4VarF.d(eVarZ.g() - 1).t(), jVarD.t()) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(jVarD.B())) & 4294967295L)) ^ (-9223372034707292160L));
        }
        return d4VarA;
    }

    private final androidx.compose.ui.graphics.j5 L(f.e<androidx.compose.ui.text.c0> eVar) {
        androidx.compose.ui.graphics.d4 d4VarI = I(eVar);
        if (d4VarI != null) {
            return new c(d4VarI);
        }
        return null;
    }

    private final androidx.compose.ui.g0 M(androidx.compose.ui.g0 g0Var, final f.e<androidx.compose.ui.text.c0> eVar) {
        return g0Var.w3(new n9(new o9() { // from class: androidx.compose.foundation.text.w8
            @Override // androidx.compose.foundation.text.o9
            public final l9 a(m9 m9Var) {
                return g9.N(this.f15971a, eVar, m9Var);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9 N(g9 g9Var, f.e eVar, m9 m9Var) {
        androidx.compose.ui.text.m4 m4VarF = g9Var.F();
        if (m4VarF == null) {
            x8 x8Var = new x8();
            m9Var.getClass();
            return new l9(0, 0, x8Var);
        }
        f.e<androidx.compose.ui.text.c0> eVarZ = g9Var.z(eVar, m4VarF);
        if (eVarZ == null) {
            y8 y8Var = new y8();
            m9Var.getClass();
            return new l9(0, 0, y8Var);
        }
        final androidx.compose.ui.unit.t tVarE = androidx.compose.ui.unit.u.e(((androidx.compose.ui.graphics.v0) m4VarF.A(eVarZ.i(), eVarZ.g())).getBounds());
        int iG = tVarE.G();
        int iR = tVarE.r();
        Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.z8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g9.Q(tVarE);
            }
        };
        m9Var.getClass();
        return new l9(iG, iR, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r O() {
        androidx.compose.ui.unit.r.f37255b.getClass();
        return androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r P() {
        androidx.compose.ui.unit.r.f37255b.getClass();
        return androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r Q(androidx.compose.ui.unit.t tVar) {
        return androidx.compose.ui.unit.r.c(tVar.E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.j0<Unit> j0VarB = androidx.compose.ui.semantics.f0.f35911a.B();
        Unit unit = Unit.f107790a;
        k0Var.b(j0VarB, unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(g9 g9Var, f.e eVar, androidx.compose.ui.platform.e5 e5Var) {
        g9Var.G((androidx.compose.ui.text.c0) eVar.h(), e5Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(g9 g9Var, f.e eVar, t5 t5Var, l6 l6Var) {
        androidx.compose.ui.text.n4 n4VarB;
        androidx.compose.ui.text.n4 n4VarB2;
        androidx.compose.ui.text.n4 n4VarB3;
        androidx.compose.ui.text.n4 n4VarB4 = ((androidx.compose.ui.text.c0) eVar.h()).b();
        androidx.compose.ui.text.z3 z3VarE = null;
        androidx.compose.ui.text.z3 z3VarD = n4VarB4 != null ? n4VarB4.d() : null;
        androidx.compose.ui.text.z3 z3VarA = (!t5Var.f() || (n4VarB3 = ((androidx.compose.ui.text.c0) eVar.h()).b()) == null) ? null : n4VarB3.a();
        g9Var.getClass();
        if (z3VarD != null) {
            z3VarA = z3VarD.E(z3VarA);
        }
        androidx.compose.ui.text.z3 z3VarB = (!t5Var.g() || (n4VarB2 = ((androidx.compose.ui.text.c0) eVar.h()).b()) == null) ? null : n4VarB2.b();
        if (z3VarA != null) {
            z3VarB = z3VarA.E(z3VarB);
        }
        if (t5Var.h() && (n4VarB = ((androidx.compose.ui.text.c0) eVar.h()).b()) != null) {
            z3VarE = n4VarB.c();
        }
        if (z3VarB != null) {
            z3VarE = z3VarB.E(z3VarE);
        }
        l6Var.c(eVar, z3VarE);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(g9 g9Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g9Var.n(h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13951, key = -2083052099, startOffset = 13738)
    @androidx.compose.runtime.q
    private final void s(final Object[] objArr, final Function1<? super l6, Unit> function1, androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2083052099);
        int i11 = (i10 & 48) == 0 ? (h0VarA0.t0(function1) ? 32 : 16) | i10 : i10;
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(this) ? 256 : 128;
        }
        h0VarA0.v0(-358306546, Integer.valueOf(objArr.length));
        int i12 = i11 | (h0VarA0.T(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i12 |= h0VarA0.t0(obj) ? 4 : 0;
        }
        h0VarA0.E0();
        if ((i12 & 14) == 0) {
            i12 |= 2;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2083052099, i12, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:315)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.a(function1);
            spreadBuilder.b(objArr);
            Object[] objArrD = spreadBuilder.d(new Object[spreadBuilder.c()]);
            boolean zT0 = h0VarA0.t0(this) | ((i12 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.a9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return g9.t(this.f13122a, function1, (androidx.compose.runtime.s1) obj2);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.f(objArrD, (Function1) objR0, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.b9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return g9.u(this.f13193a, objArr, function1, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 t(g9 g9Var, Function1 function1, androidx.compose.runtime.s1 s1Var) {
        g9Var.f13639d.add(function1);
        return g9Var.new b(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(g9 g9Var, Object[] objArr, Function1 function1, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g9Var.s(objArr, function1, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(g9 g9Var) {
        androidx.compose.ui.text.l4 l4VarL;
        androidx.compose.ui.text.f fVar = g9Var.f13638c;
        androidx.compose.ui.text.m4 m4VarF = g9Var.F();
        return Intrinsics.g(fVar, (m4VarF == null || (l4VarL = m4VarF.l()) == null) ? null : l4VarL.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(f.e eVar) {
        androidx.compose.ui.text.z3 z3Var;
        if (eVar.h() instanceof androidx.compose.ui.text.c0) {
            Object objH = eVar.h();
            Intrinsics.n(objH, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
            if (!h9.b(((androidx.compose.ui.text.c0) objH).b())) {
                Object objH2 = eVar.h();
                Intrinsics.n(objH2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                androidx.compose.ui.text.n4 n4VarB = ((androidx.compose.ui.text.c0) objH2).b();
                if (n4VarB == null || (z3Var = n4VarB.d()) == null) {
                    z3Var = new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65535, (DefaultConstructorMarker) null);
                }
                return CollectionsKt.t(eVar, new f.e(z3Var, eVar.i(), eVar.g()));
            }
        }
        return CollectionsKt.t(eVar);
    }

    private final f.e<androidx.compose.ui.text.c0> z(f.e<androidx.compose.ui.text.c0> eVar, androidx.compose.ui.text.m4 m4Var) {
        int iQ = androidx.compose.ui.text.m4.q(m4Var, m4Var.o() - 1, false, 2, null);
        if (eVar.i() < iQ) {
            return f.e.f(eVar, null, 0, Math.min(eVar.g(), iQ), null, 11, null);
        }
        return null;
    }

    @qd.l
    public final androidx.compose.ui.text.f C() {
        return this.f13636a;
    }

    @qd.l
    public final Function0<Boolean> D() {
        return new v8(this);
    }

    @qd.l
    public final androidx.compose.ui.text.f E() {
        return this.f13638c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.ui.text.m4 F() {
        return (androidx.compose.ui.text.m4) this.f13637b.getValue();
    }

    public final void J(@qd.l androidx.compose.ui.text.f fVar) {
        this.f13638c = fVar;
    }

    public final void K(@qd.m androidx.compose.ui.text.m4 m4Var) {
        this.f13637b.setValue(m4Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12329, key = 1154651354, startOffset = 9116)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public final void n(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1154651354);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = 1;
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1154651354, i11, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:214)");
            }
            final androidx.compose.ui.platform.e5 e5Var = (androidx.compose.ui.platform.e5) h0VarA0.f0(androidx.compose.ui.platform.o1.F());
            androidx.compose.ui.text.f fVar = this.f13638c;
            List<f.e<androidx.compose.ui.text.c0>> listF = fVar.f(0, fVar.length());
            int size = listF.size();
            int i13 = 0;
            while (i13 < size) {
                final f.e<androidx.compose.ui.text.c0> eVar = listF.get(i13);
                if (eVar.i() != eVar.g()) {
                    h0VarA0.N(725478935);
                    Object objR0 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = androidx.compose.foundation.interaction.i.a();
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
                    androidx.compose.ui.g0 g0VarA = A(androidx.compose.ui.g0.O, eVar);
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                        objR02 = new d9();
                        h0VarA0.h0(objR02);
                    }
                    androidx.compose.ui.g0 g0VarB = androidx.compose.ui.input.pointer.b0.b(androidx.compose.foundation.q3.b(M(androidx.compose.ui.semantics.y.f(g0VarA, false, (Function1) objR02, i12, null), eVar), jVar, false, 2, null), androidx.compose.ui.input.pointer.a0.f33773a.c(), false, 2, null);
                    boolean zT0 = h0VarA0.t0(this) | h0VarA0.M(eVar) | h0VarA0.t0(e5Var);
                    Object objR03 = h0VarA0.r0();
                    if (zT0 || objR03 == aVar.a()) {
                        objR03 = new Function0() { // from class: androidx.compose.foundation.text.e9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return g9.p(this.f13532a, eVar, e5Var);
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.a2.y(g0VarB, jVar, null, false, null, null, null, null, null, false, (Function0) objR03, v.g.f39486p, null), h0VarA0, 0);
                    if (h9.b(eVar.h().b())) {
                        h0VarA0.N(728331710);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(726303039);
                        Object objR04 = h0VarA0.r0();
                        if (objR04 == aVar.a()) {
                            objR04 = new t5(jVar);
                            h0VarA0.h0(objR04);
                        }
                        final t5 t5Var = (t5) objR04;
                        Unit unit = Unit.f107790a;
                        Object objR05 = h0VarA0.r0();
                        if (objR05 == aVar.a()) {
                            objR05 = new a(t5Var, null);
                            h0VarA0.h0(objR05);
                        }
                        androidx.compose.runtime.y1.i(unit, (Function2) objR05, h0VarA0, 6);
                        Boolean boolValueOf = Boolean.valueOf(t5Var.g());
                        Boolean boolValueOf2 = Boolean.valueOf(t5Var.f());
                        Boolean boolValueOf3 = Boolean.valueOf(t5Var.h());
                        androidx.compose.ui.text.n4 n4VarB = eVar.h().b();
                        androidx.compose.ui.text.z3 z3VarD = n4VarB != null ? n4VarB.d() : null;
                        androidx.compose.ui.text.n4 n4VarB2 = eVar.h().b();
                        androidx.compose.ui.text.z3 z3VarA = n4VarB2 != null ? n4VarB2.a() : null;
                        androidx.compose.ui.text.n4 n4VarB3 = eVar.h().b();
                        androidx.compose.ui.text.z3 z3VarB = n4VarB3 != null ? n4VarB3.b() : null;
                        androidx.compose.ui.text.n4 n4VarB4 = eVar.h().b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, z3VarD, z3VarA, z3VarB, n4VarB4 != null ? n4VarB4.c() : null};
                        boolean zT02 = h0VarA0.t0(this) | h0VarA0.M(eVar);
                        Object objR06 = h0VarA0.r0();
                        if (zT02 || objR06 == aVar.a()) {
                            objR06 = new Function1() { // from class: androidx.compose.foundation.text.f9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return g9.q(this.f13596a, eVar, t5Var, (l6) obj);
                                }
                            };
                            h0VarA0.h0(objR06);
                        }
                        s(objArr, (Function1) objR06, h0VarA0, (i11 << 6) & 896);
                        h0VarA0.J();
                    }
                    h0VarA0.J();
                } else {
                    h0VarA0.N(728345598);
                    h0VarA0.J();
                }
                i13++;
                i12 = 1;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.u8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return g9.r(this.f15891a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @qd.l
    public final androidx.compose.ui.text.f y() {
        androidx.compose.ui.text.f fVarB;
        if (this.f13639d.isEmpty()) {
            fVarB = this.f13638c;
        } else {
            l6 l6Var = new l6(this.f13638c);
            SnapshotStateList<Function1<l6, Unit>> snapshotStateList = this.f13639d;
            int size = snapshotStateList.size();
            for (int i10 = 0; i10 < size; i10++) {
                snapshotStateList.get(i10).invoke(l6Var);
            }
            fVarB = l6Var.b();
        }
        this.f13638c = fVarB;
        return fVarB;
    }
}