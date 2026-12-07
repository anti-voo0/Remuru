package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.material3.ag;
import androidx.compose.material3.ef;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.key.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aS\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001aa\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\u0006\u0010\u0012\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010#\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010&\u001a\u00020\u001f*\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&\"\u0018\u0010.\u001a\u00020\u0000*\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0018\u00100\u001a\u00020\u0000*\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-*8\b\u0007\u00109\"\u00020\r2\u00020\rB*\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u001c\b4\u0012\u0018\b\u000bB\u0014\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0006\b8\u0012\u0002\b\f¨\u0006=²\u0006\u0010\u0010:\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020!8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "expanded", "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/kf;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/ef;", "that", "G", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lkotlin/Function0;", "anchorType", "Landroidx/compose/runtime/e5;", "alwaysFocusable", "", "expandedDescription", "collapsedDescription", "toggleDescription", "Landroidx/compose/ui/platform/v4;", "keyboardController", "C", "(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/t;", "windowBounds", "Lo0/j;", "anchorBounds", "", "verticalMargin", "B", "(Landroidx/compose/ui/unit/t;Lo0/j;I)I", "Landroidx/compose/ui/layout/j0;", "F", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "Landroidx/compose/ui/unit/i;", "a", "ExposedDropdownMenuItemHorizontalPadding", "Landroidx/compose/ui/input/key/c;", "H", "(Landroid/view/KeyEvent;)Z", "isClick", "I", "isEnterMinusSpacebar", "Lkotlin/Deprecated;", "message", "Renamed to ExposedDropdownMenuAnchorType", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "ExposedDropdownMenuAnchorType", "imports", "MenuAnchorType", "anchorCoordinates", "anchorWidth", "menuMaxHeight", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1564\n1#3:1539\n1282#4,6:1540\n1282#4,6:1546\n1282#4,6:1552\n1282#4,6:1558\n1282#4,6:1568\n1282#4,6:1574\n1282#4,6:1580\n1282#4,6:1586\n1282#4,6:1633\n1282#4,6:1639\n1282#4,6:1645\n66#5:1565\n69#5:1566\n72#5:1567\n70#6:1592\n67#6,9:1593\n77#6:1632\n79#7,6:1602\n86#7,3:1617\n89#7,2:1626\n93#7:1631\n347#8,9:1608\n356#8,3:1628\n4206#9,6:1620\n85#10:1651\n117#10,2:1652\n78#11:1654\n111#11,2:1655\n78#11:1657\n111#11,2:1658\n54#12:1660\n85#13:1661\n113#14:1662\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n*L\n144#1:1538\n153#1:1564\n148#1:1540,6\n149#1:1546,6\n150#1:1552,6\n152#1:1558,6\n157#1:1568,6\n160#1:1574,6\n163#1:1580,6\n218#1:1586,6\n233#1:1633,6\n243#1:1639,6\n247#1:1645,6\n154#1:1565\n155#1:1566\n156#1:1567\n217#1:1592\n217#1:1593,9\n217#1:1632\n217#1:1602,6\n217#1:1617,3\n217#1:1626,2\n217#1:1631\n217#1:1608,9\n217#1:1628,3\n217#1:1620,6\n148#1:1651\n148#1:1652,2\n149#1:1654\n149#1:1655,2\n150#1:1657\n150#1:1658,2\n220#1:1660\n220#1:1661\n1536#1:1662\n*E\n"})
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f20252a = 16;

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/material3/ag$a", "Landroidx/compose/material3/lf;", "Landroidx/compose/ui/g0;", "Landroidx/compose/material3/ef;", "type", "", "enabled", "s", "(Landroidx/compose/ui/g0;Ljava/lang/String;Z)Landroidx/compose/ui/g0;", "matchAnchorWidth", "n", "(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;", "q", "()Ljava/lang/String;", "anchorType", "p", "()Z", "alwaysFocusable", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends lf {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f20253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f20255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f20256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f20257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f20258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.v4 f20259h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<ef> f20260i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f20261j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f20262k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f20263l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.focus.k0 k0Var, boolean z10, androidx.compose.runtime.e5<Boolean> e5Var, String str, String str2, String str3, androidx.compose.ui.platform.v4 v4Var, androidx.compose.runtime.e5<ef> e5Var2, Function1<? super Boolean, Unit> function1, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2) {
            this.f20253b = k0Var;
            this.f20254c = z10;
            this.f20255d = e5Var;
            this.f20256e = str;
            this.f20257f = str2;
            this.f20258g = str3;
            this.f20259h = v4Var;
            this.f20260i = e5Var2;
            this.f20261j = function1;
            this.f20262k = c5Var;
            this.f20263l = c5Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit A(String str, androidx.compose.runtime.e5 e5Var) {
            if (ag.G(str, ((ef) e5Var.getValue()).j())) {
                e5Var.setValue(ef.d(str));
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit B(androidx.compose.runtime.e5 e5Var, String str, Function1 function1, boolean z10) {
            e5Var.setValue(ef.d(str));
            function1.invoke(Boolean.valueOf(!z10));
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.layout.g1 y(boolean z10, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
            int i10 = androidx.compose.ui.unit.d.i(cVar.x(), ag.u(c5Var));
            int iH = androidx.compose.ui.unit.d.h(cVar.x(), c5Var2.h());
            int iR = z10 ? i10 : androidx.compose.ui.unit.c.r(cVar.x());
            if (!z10) {
                i10 = androidx.compose.ui.unit.c.p(cVar.x());
            }
            final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(cVar.x(), iR, i10, 0, iH, 4, null));
            return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.xf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ag.a.z(t2VarZ0, (t2.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
            t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.material3.kf
        public androidx.compose.ui.g0 n(androidx.compose.ui.g0 g0Var, final boolean z10) {
            final androidx.compose.runtime.c5 c5Var = this.f20262k;
            final androidx.compose.runtime.c5 c5Var2 = this.f20263l;
            return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.wf
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return ag.a.y(z10, c5Var, c5Var2, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                }
            });
        }

        @Override // androidx.compose.material3.kf
        public boolean p() {
            return this.f20255d.getValue().booleanValue();
        }

        @Override // androidx.compose.material3.kf
        public String q() {
            return this.f20260i.getValue().j();
        }

        @Override // androidx.compose.material3.kf
        public androidx.compose.ui.g0 s(androidx.compose.ui.g0 g0Var, final String str, boolean z10) {
            androidx.compose.ui.g0 g0VarC;
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(g0Var, this.f20253b);
            final androidx.compose.runtime.e5<ef> e5Var = this.f20260i;
            androidx.compose.ui.g0 g0VarW3 = g0VarA.w3(new cf(new Function0() { // from class: androidx.compose.material3.yf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ag.a.A(str, e5Var);
                }
            }));
            if (z10) {
                g0.a aVar = androidx.compose.ui.g0.O;
                final boolean z11 = this.f20254c;
                final androidx.compose.runtime.e5<ef> e5Var2 = this.f20260i;
                final Function1<Boolean, Unit> function1 = this.f20261j;
                g0VarC = ag.C(aVar, z11, new Function0() { // from class: androidx.compose.material3.zf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ag.a.B(e5Var2, str, function1, z11);
                    }
                }, str, this.f20255d, this.f20256e, this.f20257f, this.f20258g, this.f20259h);
            } else {
                g0VarC = androidx.compose.ui.g0.O;
            }
            return g0VarW3.w3(g0VarC);
        }
    }

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f20265b;

        /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ExposedDropdownMenuKt$expandable$1$1", f = "ExposedDropdownMenu.kt", i = {0}, l = {1426, 1430}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f20266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f20267c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f20268d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f20269e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f20268d = str;
                this.f20269e = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f20268d, this.f20269e, continuation);
                aVar.f20267c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
            
                if (r11 == r0) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                androidx.compose.ui.input.pointer.c cVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f20266b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f20267c;
                    androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                    this.f20267c = cVar2;
                    this.f20266b = 1;
                    aVar = this;
                    obj = androidx.compose.foundation.gestures.j5.f(cVar2, false, uVar, aVar, 1, null);
                    if (obj != coroutineSingletons) {
                        cVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    aVar = this;
                    if (((androidx.compose.ui.input.pointer.f0) obj) != null) {
                        aVar.f20269e.invoke();
                    }
                    return Unit.f107790a;
                }
                cVar = (androidx.compose.ui.input.pointer.c) this.f20267c;
                ResultKt.n(obj);
                aVar = this;
                androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                String str = aVar.f20268d;
                ef.f21693b.getClass();
                if (Intrinsics.g(str, ef.f21696e)) {
                    f0Var.a();
                }
                androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
                aVar.f20267c = null;
                aVar.f20266b = 2;
                obj = androidx.compose.foundation.gestures.j5.w(cVar, uVar2, this);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b(String str, Function0<Unit> function0) {
            this.f20264a = str;
            this.f20265b = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new a(this.f20264a, this.f20265b, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f20271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f20273d;

        c(String str, Function0<Unit> function0, boolean z10, androidx.compose.runtime.e5<Boolean> e5Var) {
            this.f20270a = str;
            this.f20271b = function0;
            this.f20272c = z10;
            this.f20273d = e5Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
        
            if (androidx.compose.ui.input.key.b.P4(r0, androidx.compose.ui.input.key.b.f33674t) != false) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean d(KeyEvent keyEvent) {
            if (ag.H(keyEvent)) {
                String str = this.f20270a;
                ef.f21693b.getClass();
                if (!Intrinsics.g(str, ef.f21695d)) {
                    this.f20271b.invoke();
                } else if (ag.I(keyEvent)) {
                    this.f20271b.invoke();
                    return Boolean.TRUE;
                }
            }
            String str2 = this.f20270a;
            ef.f21693b.getClass();
            if (Intrinsics.g(str2, ef.f21695d) && this.f20272c) {
                long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                b.a aVar = androidx.compose.ui.input.key.b.f33566b;
                aVar.getClass();
                if (!androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.C0)) {
                    long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                    aVar.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u)) {
                        long jA3 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                        aVar.getClass();
                    }
                }
                androidx.compose.runtime.e5<Boolean> e5Var = this.f20273d;
                Boolean bool = Boolean.TRUE;
                e5Var.setValue(bool);
                return bool;
            }
            androidx.compose.runtime.e5<Boolean> e5Var2 = this.f20273d;
            Boolean bool2 = Boolean.FALSE;
            e5Var2.setValue(bool2);
            return bool2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    private static final int B(androidx.compose.ui.unit.t tVar, o0.j jVar, int i10) {
        if (jVar == null) {
            return 0;
        }
        int iB = tVar.B() + i10;
        int iJ = tVar.j() - i10;
        return Math.max((jVar.B() > ((float) tVar.j()) || jVar.j() < ((float) tVar.B())) ? iJ - iB : MathKt.L0(Math.max(jVar.B() - iB, iJ - jVar.j())), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 C(androidx.compose.ui.g0 g0Var, final boolean z10, final Function0<Unit> function0, final String str, androidx.compose.runtime.e5<Boolean> e5Var, final String str2, final String str3, final String str4, final androidx.compose.ui.platform.v4 v4Var) {
        return androidx.compose.ui.semantics.y.f(androidx.compose.ui.input.key.g.b(androidx.compose.ui.input.pointer.a1.e(g0Var, function0, new b(str, function0)), new c(str, function0, z10, e5Var)), false, new Function1() { // from class: androidx.compose.material3.vf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ag.D(str, z10, str2, str3, str4, function0, v4Var, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(final String str, boolean z10, String str2, String str3, String str4, final Function0 function0, final androidx.compose.ui.platform.v4 v4Var, androidx.compose.ui.semantics.k0 k0Var) {
        ef.f21693b.getClass();
        if (Intrinsics.g(str, ef.f21696e)) {
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
            if (!z10) {
                str2 = str3;
            }
            androidx.compose.ui.semantics.h0.b2(k0Var, str2);
            androidx.compose.ui.semantics.h0.D1(k0Var, str4);
        } else {
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35995i);
        }
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material3.pf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ag.g(function0, str, v4Var);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean E(Function0 function0, String str, androidx.compose.ui.platform.v4 v4Var) {
        function0.invoke();
        ef.f21693b.getClass();
        if (!Intrinsics.g(str, ef.f21695d) || v4Var == null) {
            return true;
        }
        v4Var.a();
        return true;
    }

    private static final o0.j F(androidx.compose.ui.layout.j0 j0Var) {
        if (j0Var != null && j0Var.z()) {
            return o0.k.c(androidx.compose.ui.layout.k0.i(j0Var), androidx.compose.ui.unit.w.h(j0Var.b()));
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(String str, String str2) {
        ef.a aVar = ef.f21693b;
        aVar.getClass();
        if (Intrinsics.g(str, ef.f21694c)) {
            return true;
        }
        aVar.getClass();
        if (Intrinsics.g(str, ef.f21695d)) {
            return true;
        }
        aVar.getClass();
        if (!Intrinsics.g(str, ef.f21696e)) {
            return false;
        }
        aVar.getClass();
        return Intrinsics.g(str2, ef.f21696e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(KeyEvent keyEvent) {
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        if (iB != androidx.compose.ui.input.key.d.f33720d) {
            return false;
        }
        if (I(keyEvent)) {
            return true;
        }
        long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
        androidx.compose.ui.input.key.b.f33566b.getClass();
        return androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.D0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(KeyEvent keyEvent) {
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        b.a aVar = androidx.compose.ui.input.key.b.f33566b;
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33698x)) {
            return true;
        }
        aVar.getClass();
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.H0)) {
            return true;
        }
        aVar.getClass();
        return androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.B2);
    }

    public static /* synthetic */ boolean g(Function0 function0, String str, androidx.compose.ui.platform.v4 v4Var) {
        E(function0, str, v4Var);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.l Function3<? super kf, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        final Function3<? super kf, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        int i13;
        androidx.compose.ui.g0 g0Var4;
        int i14;
        int i15;
        final int i16;
        androidx.compose.runtime.c5 c5Var;
        final androidx.compose.runtime.c5 c5Var2;
        Throwable th;
        final fc0 fc0Var;
        int i17;
        final androidx.compose.runtime.e5 e5Var;
        final boolean z11 = z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1597265892);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i11 & 8) == 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(function3) ? 2048 : 1024;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                function32 = function3;
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1597265892, i12, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)");
                }
                fc0 fc0VarK = gg.k(h0VarA0, 0);
                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                int iF8 = eVar.f8(ck.n());
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = androidx.compose.runtime.y8.g(null, null, 2, null);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR0;
                Object objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                    objR02 = androidx.compose.runtime.b8.b(0);
                    h0VarA0.h0(objR02);
                }
                androidx.compose.runtime.c5 c5Var3 = (androidx.compose.runtime.c5) objR02;
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar.a()) {
                    objR03 = androidx.compose.runtime.b8.b(0);
                    h0VarA0.h0(objR03);
                }
                androidx.compose.runtime.c5 c5Var4 = (androidx.compose.runtime.c5) objR03;
                Object objR04 = h0VarA0.r0();
                if (objR04 == aVar.a()) {
                    objR04 = new androidx.compose.ui.focus.k0();
                    h0VarA0.h0(objR04);
                }
                final androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR04;
                androidx.compose.ui.platform.v4 v4Var = (androidx.compose.ui.platform.v4) h0VarA0.f0(androidx.compose.ui.platform.o1.B());
                String strB = androidx.compose.material3.internal.m3.b(qs.b.M, h0VarA0, 0);
                String strB2 = androidx.compose.material3.internal.m3.b(qs.b.L, h0VarA0, 0);
                String strB3 = androidx.compose.material3.internal.m3.b(qs.b.N, h0VarA0, 0);
                Object objR05 = h0VarA0.r0();
                if (objR05 == aVar.a()) {
                    ef.f21693b.getClass();
                    objR05 = androidx.compose.runtime.y8.g(ef.d(ef.f21694c), null, 2, null);
                    h0VarA0.h0(objR05);
                }
                androidx.compose.runtime.e5 e5Var3 = (androidx.compose.runtime.e5) objR05;
                Object objR06 = h0VarA0.r0();
                if (objR06 == aVar.a()) {
                    i13 = i12;
                    objR06 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
                    h0VarA0.h0(objR06);
                } else {
                    i13 = i12;
                }
                androidx.compose.runtime.e5 e5Var4 = (androidx.compose.runtime.e5) objR06;
                int i19 = i13 & 14;
                boolean z12 = i19 == 4;
                int i20 = i13 & org.objectweb.asm.w.Y1;
                boolean zM = z12 | (i20 == 32) | h0VarA0.M(fc0VarK) | h0VarA0.M(eVar);
                Object objR07 = h0VarA0.r0();
                if (zM || objR07 == aVar.a()) {
                    g0Var4 = g0Var5;
                    i14 = i19;
                    i15 = i20;
                    i16 = iF8;
                    c5Var = c5Var3;
                    c5Var2 = c5Var4;
                    th = null;
                    fc0Var = fc0VarK;
                    i17 = i13;
                    a aVar2 = new a(k0Var, z10, e5Var4, strB, strB2, strB3, v4Var, e5Var3, function1, c5Var, c5Var2);
                    k0Var = k0Var;
                    z11 = z10;
                    h0VarA0.h0(aVar2);
                    objR07 = aVar2;
                } else {
                    z11 = z10;
                    g0Var4 = g0Var5;
                    i14 = i19;
                    i15 = i20;
                    i17 = i13;
                    i16 = iF8;
                    c5Var = c5Var3;
                    c5Var2 = c5Var4;
                    th = null;
                    fc0Var = fc0VarK;
                }
                a aVar3 = (a) objR07;
                boolean zT0 = h0VarA0.t0(fc0Var) | h0VarA0.T(i16);
                Object objR08 = h0VarA0.r0();
                if (zT0 || objR08 == aVar.a()) {
                    final androidx.compose.runtime.c5 c5Var5 = c5Var;
                    final androidx.compose.runtime.c5 c5Var6 = c5Var2;
                    final int i21 = i16;
                    final fc0 fc0Var2 = fc0Var;
                    objR08 = new Function1() { // from class: androidx.compose.material3.qf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ag.i(fc0Var2, i21, e5Var2, c5Var5, c5Var6, (androidx.compose.ui.layout.j0) obj);
                        }
                    };
                    e5Var = e5Var2;
                    h0VarA0.h0(objR08);
                } else {
                    e5Var = e5Var2;
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.x1.a(g0Var4, (Function1) objR08);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA);
                g.a aVar4 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw th;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar4.g());
                function32 = function3;
                function32.r(aVar3, h0VarA0, Integer.valueOf((i17 >> 6) & org.objectweb.asm.w.Y1));
                h0VarA0.y();
                if (z11) {
                    h0VarA0.N(209894723);
                    boolean zT02 = h0VarA0.t0(fc0Var) | h0VarA0.T(i16);
                    Object objR09 = h0VarA0.r0();
                    if (zT02 || objR09 == aVar.a()) {
                        objR09 = new Function0() { // from class: androidx.compose.material3.rf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ag.j(fc0Var, i16, e5Var, c5Var2);
                            }
                        };
                        h0VarA0.h0(objR09);
                    }
                    gg.d((Function0) objR09, h0VarA0, 0);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(210228190);
                    h0VarA0.J();
                }
                int i22 = i14;
                boolean z13 = i22 == 4;
                Object objR010 = h0VarA0.r0();
                if (z13 || objR010 == aVar.a()) {
                    objR010 = new Function0() { // from class: androidx.compose.material3.sf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ag.l(z11, k0Var);
                        }
                    };
                    h0VarA0.h0(objR010);
                }
                androidx.compose.runtime.y1.m((Function0) objR010, h0VarA0, 0);
                boolean z14 = i15 == 32;
                Object objR011 = h0VarA0.r0();
                if (z14 || objR011 == aVar.a()) {
                    objR011 = new Function0() { // from class: androidx.compose.material3.tf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ag.m(function1);
                        }
                    };
                    h0VarA0.h0(objR011);
                }
                androidx.compose.material3.internal.k0.c(z11, (Function0) objR011, h0VarA0, i22, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.uf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ag.n(z11, function1, g0Var3, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= androidx.media3.exoplayer.i5.R0;
        g0Var2 = g0Var;
        if ((i11 & 8) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(fc0 fc0Var, int i10, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
        c5Var.o((int) (j0Var.b() >> 32));
        c5Var2.o(B(fc0Var.a(), F((androidx.compose.ui.layout.j0) e5Var.getValue()), i10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(fc0 fc0Var, int i10, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.c5 c5Var) {
        c5Var.o(B(fc0Var.a(), F((androidx.compose.ui.layout.j0) e5Var.getValue()), i10));
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.layout.j0 k(androidx.compose.runtime.e5<androidx.compose.ui.layout.j0> e5Var) {
        return e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z10, androidx.compose.ui.focus.k0 k0Var) {
        if (z10) {
            androidx.compose.ui.focus.k0.j(k0Var, 0, 1, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        h(z10, function1, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void o(androidx.compose.runtime.e5<androidx.compose.ui.layout.j0> e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
    }

    private static final int p(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void q(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    private static final int r(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void s(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    @Deprecated(message = "Renamed to ExposedDropdownMenuAnchorType", replaceWith = @ReplaceWith(expression = "ExposedDropdownMenuAnchorType", imports = {}))
    public static /* synthetic */ void t() {
    }

    public static final int u(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    public static final int v(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }
}