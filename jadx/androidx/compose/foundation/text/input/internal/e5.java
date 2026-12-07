package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.e5;
import androidx.compose.runtime.t8;
import androidx.compose.ui.layout.t2;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: TextFieldCoreModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006Ba\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010#\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010$J'\u0010+\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J3\u00103\u001a\u000202*\u00020-2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J/\u0010;\u001a\u000202*\u0002052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020&062\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u000202*\u0002052\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u000202H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u000202H\u0016¢\u0006\u0004\bA\u0010@Jg\u0010B\u001a\u0002022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bB\u0010\u001cJ#\u0010C\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\bC\u0010$J\u0013\u0010E\u001a\u000202*\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u0002022\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u000202*\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010OR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010rR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0080\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/e5;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/node/k2;", "", "isFocused", "isDragHovered", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "writeable", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "toolbarRequester", "Landroidx/compose/foundation/text/selection/b0;", "platformSelectionBehaviors", "<init>", "(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "Gc", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Ec", "Landroidx/compose/ui/text/t4;", "currSelection", "", "currContainerSize", "currTextLayoutSize", "Ac", "(JII)I", "Landroidx/compose/ui/unit/e;", "containerSize", "textLayoutSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "Lc", "(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/t;", "highlight", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Bc", "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/Pair;Landroidx/compose/ui/text/m4;)V", "Cc", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;)V", "Ic", "()V", "Pb", "Kc", "i", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "s", "Z", "t", "u", "Landroidx/compose/foundation/text/input/internal/d7;", "v", "Landroidx/compose/foundation/text/input/internal/n7;", "w", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "x", "Landroidx/compose/ui/graphics/x1;", "y", "z", "Landroidx/compose/foundation/m6;", "A", "Landroidx/compose/foundation/gestures/u3;", "B", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "C", "Landroidx/compose/foundation/text/selection/b0;", "Landroidx/compose/foundation/text/input/internal/d1;", "D", "Landroidx/compose/foundation/text/input/internal/d1;", "cursorAnimation", "Lkotlinx/coroutines/m2;", "E", "Lkotlinx/coroutines/m2;", "changeObserverJob", "F", "Landroidx/compose/ui/text/t4;", "previousSelection", "Lo0/j;", "G", "Lo0/j;", "previousCursorRect", "H", "I", "previousTextLayoutSize", "previousContainerSize", "Landroidx/compose/foundation/text/input/internal/selection/i;", "L", "Landroidx/compose/foundation/text/input/internal/selection/i;", "textFieldMagnifierNode", "Landroidx/compose/foundation/text/contextmenu/modifier/s;", "M", "Landroidx/compose/foundation/text/contextmenu/modifier/s;", "textContextMenuToolbarHandlerNode", "Dc", "()Z", "showCursor", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,734:1\n1#2:735\n646#3:736\n635#3:737\n233#4:738\n85#5,5:739\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n*L\n539#1:736\n539#1:737\n553#1:738\n221#1:739,5\n*E\n"})
public final class e5 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, androidx.compose.ui.node.h, androidx.compose.ui.node.v, androidx.compose.ui.node.k2 {
    public static final int Q = 8;

    @qd.l
    private androidx.compose.foundation.gestures.u3 A;

    @qd.l
    private androidx.compose.foundation.text.contextmenu.modifier.u B;

    @qd.m
    private androidx.compose.foundation.text.selection.b0 C;

    @qd.m
    private d1 D;

    @qd.m
    private kotlinx.coroutines.m2 E;

    @qd.m
    private androidx.compose.ui.text.t4 F;

    @qd.l
    private o0.j G = new o0.j(-1.0f, -1.0f, -1.0f, -1.0f);
    private int H;
    private int I;

    @qd.l
    private final androidx.compose.foundation.text.input.internal.selection.i L;

    @qd.l
    private final androidx.compose.foundation.text.contextmenu.modifier.s M;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f13912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private d7 f13914u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private n7 f13915v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.input.internal.selection.a0 f13916w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.x1 f13917x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f13918y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.m6 f13919z;

    /* JADX INFO: compiled from: TextFieldCoreModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", f = "TextFieldCoreModifier.kt", i = {}, l = {592}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode$startCursorJob$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,734:1\n1#2:735\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13920a;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.e5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldCoreModifier.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isWindowFocused", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2", f = "TextFieldCoreModifier.kt", i = {}, l = {594}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0114a extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13922a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ int f13923b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e5 f13924c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0114a(e5 e5Var, Continuation<? super C0114a> continuation) {
                super(2, continuation);
                this.f13924c = e5Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0114a c0114a = new C0114a(this.f13924c, continuation);
                c0114a.f13923b = ((Number) obj).intValue();
                return c0114a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return j(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                d1 d1Var;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13922a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (Math.abs(this.f13923b) == 1 && (d1Var = this.f13924c.D) != null) {
                        this.f13922a = 1;
                        if (d1Var.g(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            public final Object j(int i10, Continuation<? super Unit> continuation) {
                return ((C0114a) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int n(e5 e5Var, Ref.IntRef intRef) {
            e5Var.f13915v.w();
            int i10 = (e5Var.Lb() && ((androidx.compose.ui.platform.s5) androidx.compose.ui.node.i.a(e5Var, androidx.compose.ui.platform.o1.H())).d()) ? 1 : 2;
            int i11 = intRef.f108334a;
            int i12 = i10 * i11;
            intRef.f108334a = i11 * (-1);
            return i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e5.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13920a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.f108334a = 1;
                final e5 e5Var = e5.this;
                kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.d5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(e5.a.n(e5Var, intRef));
                    }
                });
                C0114a c0114a = new C0114a(e5.this, null);
                this.f13920a = 1;
                if (kotlinx.coroutines.flow.k.A(iVarZ, c0114a, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldCoreModifier.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1", f = "TextFieldCoreModifier.kt", i = {}, l = {209, 210}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13925a;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return e5.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
        
            if (r7.b(r1, r4, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13925a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0Var = e5.this.f13916w;
                this.f13925a = 1;
                if (a0Var.t1(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                e5.this.f13916w.n1(true);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.foundation.text.selection.b0 b0Var = e5.this.C;
            if (b0Var != null) {
                CharSequence charSequenceI = e5.this.f13916w.D0().w().i();
                long jH = e5.this.f13916w.D0().w().h();
                this.f13925a = 2;
            }
            e5.this.f13916w.n1(true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldCoreModifier.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2", f = "TextFieldCoreModifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13927a;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return e5.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f13927a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            e5.this.f13916w.n1(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldCoreModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", i = {}, l = {v.g.f39488r, 516}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13929a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f13931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o0.j f13933e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(float f10, boolean z10, o0.j jVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f13931c = f10;
            this.f13932d = z10;
            this.f13933e = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e5.this.new d(this.f13931c, this.f13932d, this.f13933e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r5.b(r1, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13929a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.m6 m6Var = e5.this.f13919z;
                float fH = z4.h(this.f13931c);
                this.f13929a = 1;
                if (androidx.compose.foundation.gestures.z3.e(m6Var, fH, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            if (this.f13932d) {
                androidx.compose.foundation.relocation.a aVarC = e5.this.f13914u.c();
                o0.j jVar = this.f13933e;
                this.f13929a = 2;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public e5(boolean z10, boolean z11, @qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, boolean z12, @qd.l androidx.compose.foundation.m6 m6Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar, @qd.m androidx.compose.foundation.text.selection.b0 b0Var) {
        this.f13912s = z10;
        this.f13913t = z11;
        this.f13914u = d7Var;
        this.f13915v = n7Var;
        this.f13916w = a0Var;
        this.f13917x = x1Var;
        this.f13918y = z12;
        this.f13919z = m6Var;
        this.A = u3Var;
        this.B = uVar;
        this.C = b0Var;
        androidx.compose.foundation.text.input.internal.selection.i iVarA = androidx.compose.foundation.text.input.internal.selection.a.a(n7Var, a0Var, d7Var, z10 || z11);
        gc(iVarA);
        this.L = iVarA;
        androidx.compose.foundation.text.contextmenu.modifier.s sVar = new androidx.compose.foundation.text.contextmenu.modifier.s(this.B, new b(null), new c(null), new Function1() { // from class: androidx.compose.foundation.text.input.internal.b5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e5.Jc(this.f13758a, (androidx.compose.ui.layout.j0) obj);
            }
        });
        gc(sVar);
        this.M = sVar;
    }

    private final int Ac(long j10, int i10, int i11) {
        androidx.compose.ui.text.t4 t4Var = this.F;
        if (t4Var == null || androidx.compose.ui.text.t4.i(j10) != ((int) (t4Var.r() & 4294967295L))) {
            return androidx.compose.ui.text.t4.i(j10);
        }
        androidx.compose.ui.text.t4 t4Var2 = this.F;
        if (t4Var2 == null || androidx.compose.ui.text.t4.n(j10) != ((int) (t4Var2.r() >> 32))) {
            return androidx.compose.ui.text.t4.n(j10);
        }
        if (i11 == this.H && i10 == this.I) {
            return -1;
        }
        return androidx.compose.ui.text.t4.n(j10);
    }

    private final void Bc(androidx.compose.ui.graphics.drawscope.f fVar, Pair<androidx.compose.foundation.text.input.t, androidx.compose.ui.text.t4> pair, androidx.compose.ui.text.m4 m4Var) {
        int i10 = pair.a().i();
        long jR = pair.b().r();
        if (androidx.compose.ui.text.t4.h(jR)) {
            return;
        }
        androidx.compose.ui.graphics.d4 d4VarA = m4Var.A(androidx.compose.ui.text.t4.l(jR), androidx.compose.ui.text.t4.k(jR));
        androidx.compose.foundation.text.input.t.f14645b.getClass();
        if (i10 != androidx.compose.foundation.text.input.t.f14647d) {
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4VarA, ((androidx.compose.foundation.text.selection.v5) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.selection.x5.c())).a(), 0.0f, null, null, 0, 60, null);
            return;
        }
        androidx.compose.ui.graphics.x1 x1VarS = m4Var.l().m().s();
        if (x1VarS != null) {
            androidx.compose.ui.graphics.drawscope.f.Q4(fVar, d4VarA, x1VarS, 0.2f, null, null, 0, 56, null);
            return;
        }
        long jT = m4Var.l().m().t();
        if (jT == 16) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jT = androidx.compose.ui.graphics.h2.f32495c;
        }
        long j10 = jT;
        androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4VarA, androidx.compose.ui.graphics.h2.w(j10, androidx.compose.ui.graphics.h2.A(j10) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
    }

    private final void Cc(androidx.compose.ui.graphics.drawscope.f fVar, androidx.compose.ui.text.m4 m4Var) {
        androidx.compose.ui.text.r4.f36982a.a(fVar.j5().g(), m4Var);
    }

    private final boolean Dc() {
        if (this.f13918y) {
            return (this.f13912s || this.f13913t) && z4.g(this.f13917x);
        }
        return false;
    }

    private final androidx.compose.ui.layout.g1 Ec(final androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        final int iMin = Math.min(t2VarZ0.w1(), androidx.compose.ui.unit.c.p(j10));
        return androidx.compose.ui.layout.h1.h8(h1Var, iMin, t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.a5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e5.Fc(this.f13746a, iMin, t2VarZ0, h1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Fc(e5 e5Var, int i10, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        e5Var.Lc(aVar, i10, t2Var.w1(), e5Var.f13915v.w().h(), h1Var.getLayoutDirection());
        t2.a.e0(aVar, t2Var, -e5Var.f13919z.E(), 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final androidx.compose.ui.layout.g1 Gc(final androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        final int iMin = Math.min(t2VarZ0.t1(), androidx.compose.ui.unit.c.o(j10));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), iMin, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.c5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e5.Hc(this.f13819a, iMin, t2VarZ0, h1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hc(e5 e5Var, int i10, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        e5Var.Lc(aVar, i10, t2Var.t1(), e5Var.f13915v.w().h(), h1Var.getLayoutDirection());
        t2.a.e0(aVar, t2Var, 0, -e5Var.f13919z.E(), 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final void Ic() {
        if (this.D == null) {
            this.D = new d1(((Boolean) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.l())).booleanValue());
            androidx.compose.ui.node.u.b(this);
        }
        this.E = kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j Jc(e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
        o0.j jVarK0 = e5Var.f13916w.k0();
        if (jVarK0 == null) {
            o0.j.f114495e.getClass();
            jVarK0 = o0.j.f114497g;
        }
        androidx.compose.ui.layout.j0 j0VarK = e5Var.f13914u.k();
        if (j0VarK != null) {
            return androidx.compose.foundation.text.contextmenu.modifier.q.c(jVarK0, j0VarK, j0Var);
        }
        androidx.compose.foundation.internal.g.j("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Lc(androidx.compose.ui.unit.e eVar, int i10, int i11, long j10, androidx.compose.ui.unit.x xVar) {
        androidx.compose.ui.text.m4 m4VarF;
        long j11;
        boolean z10;
        float f10;
        this.f13919z.L(i10);
        this.f13919z.J(i11 - i10);
        int iAc = Ac(j10, i10, i11);
        if (iAc < 0 || !Dc() || (m4VarF = this.f13914u.f()) == null) {
            return;
        }
        o0.j jVarE = m4VarF.e(RangesKt.J(iAc, new IntRange(0, m4VarF.l().n().length(), 1)));
        o0.j jVarF = z4.f(eVar, jVarE, xVar == androidx.compose.ui.unit.x.Rtl, i11);
        if (jVarF.t() == this.G.t() && jVarF.B() == this.G.B() && i11 == this.H) {
            j11 = j10;
            z10 = false;
        } else {
            j11 = j10;
            z10 = true;
        }
        if (z10 || i10 != this.I) {
            boolean z11 = this.A == androidx.compose.foundation.gestures.u3.Vertical;
            float fB = z11 ? jVarF.B() : jVarF.t();
            float fJ = z11 ? jVarF.j() : jVarF.x();
            int iE = this.f13919z.E();
            float f11 = iE + i10;
            if (fJ > f11) {
                f10 = fJ - f11;
            } else {
                float f12 = iE;
                if (fB >= f12 || fJ - fB <= i10) {
                    f10 = (fB >= f12 || fJ - fB > ((float) i10)) ? 0.0f : fB - f12;
                }
            }
            this.F = androidx.compose.ui.text.t4.b(j11);
            this.G = jVarF;
            this.I = i10;
            this.H = i11;
            kotlinx.coroutines.k.f(Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new d(f10, z10, jVarE, null), 1, null);
        }
    }

    public final void Kc(boolean z10, boolean z11, @qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, boolean z12, @qd.l androidx.compose.foundation.m6 m6Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar, @qd.m androidx.compose.foundation.text.selection.b0 b0Var) {
        boolean zDc = Dc();
        boolean z13 = this.f13912s;
        n7 n7Var2 = this.f13915v;
        d7 d7Var2 = this.f13914u;
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var2 = this.f13916w;
        androidx.compose.foundation.m6 m6Var2 = this.f13919z;
        this.f13912s = z10;
        this.f13913t = z11;
        this.f13914u = d7Var;
        this.f13915v = n7Var;
        this.f13916w = a0Var;
        this.f13917x = x1Var;
        this.f13918y = z12;
        this.f13919z = m6Var;
        this.A = u3Var;
        this.B = uVar;
        this.C = b0Var;
        this.L.rc(n7Var, a0Var, d7Var, z10 || z11);
        this.M.Ec(uVar);
        if (!Dc()) {
            kotlinx.coroutines.m2 m2Var = this.E;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.E = null;
            d1 d1Var = this.D;
            if (d1Var != null) {
                d1Var.c();
            }
        } else if (!z13 || !Intrinsics.g(n7Var2, n7Var) || !zDc) {
            Ic();
        }
        if (Intrinsics.g(n7Var2, n7Var) && Intrinsics.g(d7Var2, d7Var) && Intrinsics.g(a0Var2, a0Var) && Intrinsics.g(m6Var2, m6Var)) {
            return;
        }
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        if (this.f13912s && Dc()) {
            Ic();
        }
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.drawscope.c cVar2;
        e5 e5Var;
        cVar.d6();
        androidx.compose.foundation.text.input.m mVarW = this.f13915v.w();
        androidx.compose.ui.text.m4 m4VarF = this.f13914u.f();
        if (m4VarF == null) {
            return;
        }
        Pair<androidx.compose.foundation.text.input.t, androidx.compose.ui.text.t4> pairE = mVarW.e();
        if (pairE != null) {
            Bc(cVar, pairE, m4VarF);
        }
        if (androidx.compose.ui.text.t4.h(mVarW.h())) {
            Cc(cVar, m4VarF);
            if (mVarW.j()) {
                cVar2 = cVar;
                z4.d(this, cVar2, this.f13917x, Dc(), this.D, this.f13916w);
                e5Var = this;
            } else {
                cVar2 = cVar;
                e5Var = this;
            }
        } else {
            cVar2 = cVar;
            e5Var = this;
            if (mVarW.j()) {
                z4.e(this, cVar2, mVarW.h(), m4VarF);
            }
            Cc(cVar2, m4VarF);
        }
        e5Var.L.S(cVar2);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        return this.A == androidx.compose.foundation.gestures.u3.Vertical ? Gc(h1Var, e1Var, j10) : Ec(h1Var, e1Var, j10);
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f13914u.o(j0Var);
        this.L.t0(j0Var);
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        this.L.w0(k0Var);
    }
}