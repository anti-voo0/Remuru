package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.f4;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.font.y;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aü\u0001\u0010$\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u001123\b\u0002\u0010!\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\u0002\b\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u001d2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0001¢\u0006\u0004\b$\u0010%\u001a2\u0010)\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\u0002\b\u001dH\u0003¢\u0006\u0004\b)\u0010*\u001a#\u0010-\u001a\u00020\u0005*\u00020\u00052\u0006\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.\u001a'\u00102\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0011H\u0000¢\u0006\u0004\b2\u00103\u001a7\u00108\u001a\u00020\u00032\u0006\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b:\u0010;\u001a4\u0010@\u001a\u00020\u0003*\u00020<2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0080@¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010C\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\u0006\u0010B\u001a\u00020\u0011H\u0003¢\u0006\u0004\bC\u0010D\u001a\u0017\u0010E\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\bE\u0010F\u001a+\u0010G\u001a\u00020\u0005*\u00020\u00052\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\bG\u0010H\u001a'\u0010I\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bI\u0010J\u001a#\u0010N\u001a\u00020\u0005*\u00020\u00052\u0006\u0010K\u001a\u00020&2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010O¨\u0006Q²\u0006\f\u0010P\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/text/input/y0;", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/ui/text/m4;", "onTextLayout", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "enabled", "readOnly", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "Lkotlin/ParameterName;", "name", "innerTextField", "decorationBox", "Landroidx/compose/foundation/text/h8;", "textScrollerPosition", "w", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;ZIILandroidx/compose/ui/text/input/u;Landroidx/compose/foundation/text/k5;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/text/h8;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/foundation/text/selection/s4;", "manager", "content", "P", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/s5;", "state", "g0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/focus/k0;", "focusRequester", "allowKeyboard", "h0", "(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;Z)V", "Landroidx/compose/ui/text/input/a1;", "textInputService", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "i0", "(Landroidx/compose/ui/text/input/a1;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/m0;)V", "e0", "(Landroidx/compose/foundation/text/s5;)V", "Landroidx/compose/foundation/relocation/a;", "Landroidx/compose/foundation/text/p6;", "textDelegate", "textLayoutResult", "b0", "(Landroidx/compose/foundation/relocation/a;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "R", "(Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/runtime/h0;I)V", "T", "(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/h0;I)V", "c0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;", "f0", "(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;)V", "textFieldSelectionManager", "Lkotlinx/coroutines/r0;", "coroutineScope", "a0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "writeable", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 ClipboardEventsHandler.jvmAndAndroid.kt\nandroidx/compose/foundation/text/ClipboardEventsHandler_jvmAndAndroidKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 14 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 16 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1197:1\n1047#2,6:1198\n1047#2,6:1204\n1047#2,6:1210\n1047#2,6:1216\n1047#2,6:1228\n1047#2,3:1234\n1050#2,3:1238\n1047#2,6:1241\n1047#2,6:1247\n1047#2,3:1260\n1050#2,3:1264\n1047#2,6:1267\n1047#2,6:1273\n1047#2,6:1285\n1047#2,6:1291\n1047#2,6:1297\n1047#2,6:1303\n1047#2,6:1309\n1047#2,6:1315\n1047#2,6:1323\n1047#2,6:1367\n1047#2,6:1374\n1047#2,6:1380\n1047#2,6:1386\n1047#2,6:1437\n75#3:1222\n75#3:1223\n75#3:1224\n75#3:1225\n75#3:1226\n75#3:1227\n75#3:1279\n75#3:1280\n75#3:1281\n75#3:1321\n75#3:1322\n75#3:1373\n1#4:1237\n615#5:1253\n612#5,6:1254\n613#6:1263\n29#7,3:1282\n70#8:1329\n67#8,9:1330\n77#8:1364\n81#9,6:1339\n88#9,6:1354\n96#9:1363\n81#9:1409\n79#9,8:1410\n88#9,6:1427\n96#9:1436\n402#10,9:1345\n411#10,3:1360\n402#10,9:1418\n411#10,3:1433\n59#11:1365\n90#12:1366\n614#13,7:1392\n68#14,5:1399\n68#14,5:1404\n85#15:1443\n233#16:1444\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n*L\n195#1:1198,6\n210#1:1204,6\n211#1:1210,6\n212#1:1216,6\n229#1:1228,6\n243#1:1234,3\n243#1:1238,3\n257#1:1241,6\n286#1:1247,6\n289#1:1260,3\n289#1:1264,3\n290#1:1267,6\n292#1:1273,6\n324#1:1285,6\n360#1:1291,6\n399#1:1297,6\n453#1:1303,6\n455#1:1309,6\n487#1:1315,6\n511#1:1323,6\n1064#1:1367,6\n1067#1:1374,6\n1069#1:1380,6\n1081#1:1386,6\n563#1:1437,6\n217#1:1222\n218#1:1223\n219#1:1224\n220#1:1225\n221#1:1226\n222#1:1227\n298#1:1279\n300#1:1280\n301#1:1281\n506#1:1321\n507#1:1322\n1065#1:1373\n289#1:1253\n289#1:1254,6\n289#1:1263\n311#1:1282,3\n663#1:1329\n663#1:1330,9\n663#1:1364\n663#1:1339,6\n663#1:1354,6\n663#1:1363\n573#1:1409\n573#1:1410,8\n573#1:1427,6\n573#1:1436\n663#1:1345,9\n663#1:1360,3\n573#1:1418,9\n573#1:1433,3\n1008#1:1365\n1008#1:1366\n1173#1:1392,7\n453#1:1399,5\n467#1:1404,5\n359#1:1443\n1142#1:1444\n*E\n"})
public final class f4 {

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1", f = "CoreTextField.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s5 f13556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Boolean> f13557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.a1 f13558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.u f13560f;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.f4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoreTextField.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0105a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s5 f13561a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.a1 f13562b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13563c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.u f13564d;

            C0105a(s5 s5Var, androidx.compose.ui.text.input.a1 a1Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.u uVar) {
                this.f13561a = s5Var;
                this.f13562b = a1Var;
                this.f13563c = s4Var;
                this.f13564d = uVar;
            }

            public final Object a(boolean z10, Continuation<? super Unit> continuation) {
                if (z10 && this.f13561a.h()) {
                    f4.i0(this.f13562b, this.f13561a, this.f13563c.v0(), this.f13564d, this.f13563c.h0());
                } else {
                    f4.e0(this.f13561a);
                }
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s5 s5Var, androidx.compose.runtime.d9<Boolean> d9Var, androidx.compose.ui.text.input.a1 a1Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.u uVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13556b = s5Var;
            this.f13557c = d9Var;
            this.f13558d = a1Var;
            this.f13559e = s4Var;
            this.f13560f = uVar;
        }

        public static boolean j(androidx.compose.runtime.d9 d9Var) {
            return f4.C(d9Var);
        }

        private static final boolean n(androidx.compose.runtime.d9 d9Var) {
            return f4.C(d9Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13556b, this.f13557c, this.f13558d, this.f13559e, this.f13560f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13555a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    final androidx.compose.runtime.d9<Boolean> d9Var = this.f13557c;
                    kotlinx.coroutines.flow.i iVarZ = androidx.compose.runtime.t8.z(new Function0() { // from class: androidx.compose.foundation.text.e4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(f4.C(d9Var));
                        }
                    });
                    C0105a c0105a = new C0105a(this.f13556b, this.f13558d, this.f13559e, this.f13560f);
                    this.f13555a = 1;
                    if (((kotlinx.coroutines.flow.a) iVarZ).collect(c0105a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                f4.e0(this.f13556b);
                return Unit.f107790a;
            } catch (Throwable th) {
                f4.e0(this.f13556b);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/text/f4$b", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "e", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt$CoreTextField$8$1$1$2\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1197:1\n614#2,7:1198\n27#3:1205\n27#3:1206\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt$CoreTextField$8$1$1$2\n*L\n582#1:1198,7\n622#1:1205\n623#1:1206\n*E\n"})
    public static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s5 f13565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.text.m4, Unit> f13566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.y0 f13567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.m0 f13568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.e f13569e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13570f;

        /* JADX WARN: Multi-variable type inference failed */
        b(s5 s5Var, Function1<? super androidx.compose.ui.text.m4, Unit> function1, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.unit.e eVar, int i10) {
            this.f13565a = s5Var;
            this.f13566b = function1;
            this.f13567c = y0Var;
            this.f13568d = m0Var;
            this.f13569e = eVar;
            this.f13570f = i10;
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            s5 s5Var = this.f13565a;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                r8 r8VarN = s5Var.n();
                androidx.compose.ui.text.m4 m4VarI = r8VarN != null ? r8VarN.i() : null;
                Triple<Integer, Integer, androidx.compose.ui.text.m4> tripleF = y6.f16043a.f(this.f13565a.A(), j10, h1Var.getLayoutDirection(), m4VarI);
                int iIntValue = tripleF.a().intValue();
                int iIntValue2 = tripleF.b().intValue();
                androidx.compose.ui.text.m4 m4VarC = tripleF.c();
                if (!Intrinsics.g(m4VarI, m4VarC)) {
                    this.f13565a.R(new r8(m4VarC, null, r8VarN != null ? r8VarN.b() : null, 2, null));
                    this.f13566b.invoke(m4VarC);
                    f4.f0(this.f13565a, this.f13567c, this.f13568d);
                }
                this.f13565a.S(this.f13569e.I4(this.f13570f == 1 ? q6.a(m4VarC.n(0)) : 0));
                return h1Var.k9(iIntValue, iIntValue2, MapsKt.W(new Pair(androidx.compose.ui.layout.b.a(), Integer.valueOf(Math.round(m4VarC.h()))), new Pair(androidx.compose.ui.layout.b.b(), Integer.valueOf(Math.round(m4VarC.k())))), new g4());
            } finally {
                aVar.z(mVarG, mVarM, function1L);
            }
        }

        @Override // androidx.compose.ui.layout.f1
        public int e(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10) {
            this.f13565a.A().q(b0Var.getLayoutDirection());
            return this.f13565a.A().d();
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.relocation.a f13572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.y0 f13573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s5 f13574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r8 f13575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.m0 f13576f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.relocation.a aVar, androidx.compose.ui.text.input.y0 y0Var, s5 s5Var, r8 r8Var, androidx.compose.ui.text.input.m0 m0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13572b = aVar;
            this.f13573c = y0Var;
            this.f13574d = s5Var;
            this.f13575e = r8Var;
            this.f13576f = m0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f13572b, this.f13573c, this.f13574d, this.f13575e, this.f13576f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13571a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.relocation.a aVar = this.f13572b;
                androidx.compose.ui.text.input.y0 y0Var = this.f13573c;
                p6 p6VarA = this.f13574d.A();
                androidx.compose.ui.text.m4 m4VarI = this.f13575e.i();
                androidx.compose.ui.text.input.m0 m0Var = this.f13576f;
                this.f13571a = 1;
                if (f4.b0(aVar, y0Var, p6VarA, m4VarI, m0Var, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n*L\n1#1,629:1\n453#2:630\n*E\n"})
    public static final class d implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13577a;

        public d(androidx.compose.foundation.text.selection.s4 s4Var) {
            this.f13577a = s4Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f13577a.y0();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 CoreTextField.kt\nandroidx/compose/foundation/text/CoreTextFieldKt\n*L\n1#1,629:1\n467#2:630\n*E\n"})
    public static final class e implements androidx.compose.runtime.r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements androidx.compose.foundation.text.selection.a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f13578a;

        f(long j10) {
            this.f13578a = j10;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final long a() {
            return this.f13578a;
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6 f13579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13580b;

        /* JADX INFO: compiled from: CoreTextField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13581a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f13582b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13583c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ r6 f13584d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13585e;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.f4$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CoreTextField.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", i = {}, l = {1074}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0106a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f13586a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13587b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ r6 f13588c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0106a(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, Continuation<? super C0106a> continuation) {
                    super(2, continuation);
                    this.f13587b = n0Var;
                    this.f13588c = r6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0106a(this.f13587b, this.f13588c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f13586a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.ui.input.pointer.n0 n0Var = this.f13587b;
                        r6 r6Var = this.f13588c;
                        this.f13586a = 1;
                        if (a6.g(n0Var, r6Var, this) == coroutineSingletons) {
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
                    return ((C0106a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: CoreTextField.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", i = {}, l = {1077}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f13589a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13590b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13591c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(androidx.compose.ui.input.pointer.n0 n0Var, androidx.compose.foundation.text.selection.s4 s4Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f13590b = n0Var;
                    this.f13591c = s4Var;
                }

                public static Unit j(androidx.compose.foundation.text.selection.s4 s4Var, o0.g gVar) {
                    s4Var.h1();
                    return Unit.f107790a;
                }

                private static final Unit n(androidx.compose.foundation.text.selection.s4 s4Var, o0.g gVar) {
                    s4Var.h1();
                    return Unit.f107790a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f13590b, this.f13591c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f13589a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.ui.input.pointer.n0 n0Var = this.f13590b;
                        final androidx.compose.foundation.text.selection.s4 s4Var = this.f13591c;
                        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.h4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                s4Var.h1();
                                return Unit.f107790a;
                            }
                        };
                        this.f13589a = 1;
                        if (androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, function1, this, 7, null) == coroutineSingletons) {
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
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, androidx.compose.foundation.text.selection.s4 s4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13583c = n0Var;
                this.f13584d = r6Var;
                this.f13585e = s4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f13583c, this.f13584d, this.f13585e, continuation);
                aVar.f13582b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f13581a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13582b;
                kotlinx.coroutines.t0 t0Var = kotlinx.coroutines.t0.UNDISPATCHED;
                kotlinx.coroutines.k.f(r0Var, null, t0Var, new C0106a(this.f13583c, this.f13584d, null), 1, null);
                kotlinx.coroutines.k.f(r0Var, null, t0Var, new b(this.f13583c, this.f13585e, null), 1, null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        g(r6 r6Var, androidx.compose.foundation.text.selection.s4 s4Var) {
            this.f13579a = r6Var;
            this.f13580b = s4Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f13579a, this.f13580b, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class h implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s5 f13592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f13593b;

        h(s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var) {
            this.f13592a = s5Var;
            this.f13593b = s4Var;
        }

        public final Boolean d(KeyEvent keyEvent) {
            boolean z10;
            if (this.f13592a.g() == n4.Selection && c5.a(keyEvent)) {
                z10 = true;
                androidx.compose.foundation.text.selection.s4.L(this.f13593b, null, 1, null);
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    private static final androidx.compose.ui.text.f A(androidx.compose.foundation.text.selection.s4 s4Var) {
        return s4Var.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(s5 s5Var, boolean z10, boolean z11, androidx.compose.ui.text.input.a1 a1Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.u uVar, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.foundation.text.selection.s4 s4Var, kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.relocation.a aVar, androidx.compose.ui.focus.v0 v0Var) {
        r8 r8VarN;
        if (s5Var.h() == v0Var.a()) {
            return Unit.f107790a;
        }
        s5Var.M(v0Var.a());
        if (s5Var.h() && z10 && !z11) {
            i0(a1Var, s5Var, y0Var, uVar, m0Var);
        } else {
            e0(s5Var);
        }
        if (v0Var.a() && (r8VarN = s5Var.n()) != null) {
            kotlinx.coroutines.k.f(r0Var, null, null, new c(aVar, y0Var, s5Var, r8VarN, m0Var, null), 3, null);
        }
        if (!v0Var.a()) {
            androidx.compose.foundation.text.selection.s4.L(s4Var, null, 1, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(s5 s5Var, boolean z10, androidx.compose.ui.platform.s5 s5Var2, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.layout.j0 j0Var) {
        androidx.compose.ui.text.input.g1 g1VarJ;
        s5Var.Q(j0Var);
        r8 r8VarN = s5Var.n();
        if (r8VarN != null) {
            r8VarN.l(j0Var);
        }
        if (z10) {
            if (s5Var.g() == n4.Selection) {
                if (s5Var.x() && s5Var2.d()) {
                    s4Var.h1();
                } else {
                    s4Var.y0();
                }
                s5Var.Y(androidx.compose.foundation.text.selection.f5.s(s4Var, true));
                s5Var.X(androidx.compose.foundation.text.selection.f5.s(s4Var, false));
                s5Var.V(androidx.compose.ui.text.t4.h(y0Var.l()));
            } else if (s5Var.g() == n4.Cursor) {
                s5Var.V(androidx.compose.foundation.text.selection.f5.s(s4Var, true));
            }
            f0(s5Var, y0Var, m0Var);
            r8 r8VarN2 = s5Var.n();
            if (r8VarN2 != null && (g1VarJ = s5Var.j()) != null && s5Var.h()) {
                y6.f16043a.p(g1VarJ, y0Var, m0Var, r8VarN2);
            }
        }
        return Unit.f107790a;
    }

    private static final androidx.compose.runtime.r1 E(androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.runtime.s1 s1Var) {
        return new d(s4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 F(s5 s5Var, androidx.compose.ui.text.input.a1 a1Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.u uVar, androidx.compose.runtime.s1 s1Var) {
        if (s5Var.h()) {
            s5Var.O(y6.f16043a.m(a1Var, y0Var, s5Var.s(), uVar, s5Var.r(), s5Var.p()));
        }
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(boolean z10, androidx.compose.foundation.text.input.internal.d4 d4Var) {
        if (z10) {
            d4Var.k();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(s5 s5Var, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        if (s5Var.e() || s5Var.k()) {
            androidx.compose.ui.graphics.drawscope.f.d4(cVar, x1Var, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(s5 s5Var, androidx.compose.ui.layout.j0 j0Var) {
        r8 r8VarN = s5Var.n();
        if (r8VarN != null) {
            r8VarN.k(j0Var);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 31053, key = -814563849, startOffset = 25644)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit J(Function3 function3, final s5 s5Var, final androidx.compose.ui.text.v4 v4Var, final int i10, final int i11, final h8 h8Var, final androidx.compose.ui.text.input.y0 y0Var, final androidx.compose.ui.text.input.j1 j1Var, final androidx.compose.ui.g0 g0Var, final androidx.compose.ui.g0 g0Var2, final androidx.compose.ui.g0 g0Var3, final androidx.compose.ui.g0 g0Var4, final androidx.compose.foundation.relocation.a aVar, final androidx.compose.foundation.text.selection.s4 s4Var, final boolean z10, final boolean z11, final Function1 function1, final androidx.compose.ui.text.input.m0 m0Var, final androidx.compose.ui.unit.e eVar, androidx.compose.runtime.h0 h0Var, int i12) {
        if (h0Var.r((i12 & 3) != 2, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-814563849, i12, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:548)");
            }
            function3.r(androidx.compose.runtime.internal.a0.e(-44346382, true, new Function2() { // from class: androidx.compose.foundation.text.v3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f4.K(s5Var, v4Var, i10, i11, h8Var, y0Var, j1Var, g0Var, g0Var2, g0Var3, g0Var4, aVar, s4Var, z10, z11, function1, m0Var, eVar, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 31047, key = -44346382, startOffset = 25668)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit K(final s5 s5Var, androidx.compose.ui.text.v4 v4Var, int i10, final int i11, h8 h8Var, final androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.g0 g0Var2, androidx.compose.ui.g0 g0Var3, androidx.compose.ui.g0 g0Var4, androidx.compose.foundation.relocation.a aVar, final androidx.compose.foundation.text.selection.s4 s4Var, final boolean z10, final boolean z11, final Function1 function1, final androidx.compose.ui.text.input.m0 m0Var, final androidx.compose.ui.unit.e eVar, androidx.compose.runtime.h0 h0Var, int i12) {
        if (h0Var.r((i12 & 3) != 2, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-44346382, i12, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:551)");
            }
            androidx.compose.ui.g0 g0VarB = q4.b(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.g0.O, s5Var.o(), 0.0f, 2, null), v4Var, i10, i11);
            boolean zT0 = h0Var.t0(s5Var);
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.foundation.text.r3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s5Var.n();
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.text.selection.h4.b(androidx.compose.foundation.relocation.e.b(n8.i(b8.d(g0VarB, h8Var, y0Var, j1Var, (Function0) objR0).w3(g0Var).w3(g0Var2), v4Var).w3(g0Var3).w3(g0Var4), aVar), androidx.compose.runtime.internal.a0.e(1412697320, true, new Function2() { // from class: androidx.compose.foundation.text.s3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f4.M(s4Var, s5Var, z10, z11, function1, y0Var, m0Var, eVar, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final r8 L(s5 s5Var) {
        return s5Var.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    @androidx.compose.runtime.internal.k0(endOffset = 31037, key = 1412697320, startOffset = 26906)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit M(androidx.compose.foundation.text.selection.s4 s4Var, s5 s5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.unit.e eVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        boolean z12 = true;
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1412697320, i11, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:572)");
            }
            b bVar = new b(s5Var, function1, y0Var, m0Var, eVar, i10);
            g0.a aVar = androidx.compose.ui.g0.O;
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.runtime.q9.o(h0Var, bVar, aVar2.f());
            androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar2.h());
            androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar2, h0Var, Integer.valueOf(iHashCode), h0Var));
            h0Var.y();
            if (s5Var.g() == n4.None || s5Var.m() == null) {
                z12 = false;
                R(s4Var, z12, h0Var, 0);
                if (s5Var.g() == n4.Cursor || z11 || !z10) {
                    h0Var.N(-714589318);
                    h0Var.J();
                } else {
                    h0Var.N(-714666198);
                    T(s4Var, h0Var, 0);
                    h0Var.J();
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                androidx.compose.ui.layout.j0 j0VarM = s5Var.m();
                Intrinsics.m(j0VarM);
                if (!j0VarM.z() || !z10) {
                }
                R(s4Var, z12, h0Var, 0);
                if (s5Var.g() == n4.Cursor) {
                    h0Var.N(-714589318);
                    h0Var.J();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, boolean z10, int i10, int i11, androidx.compose.ui.text.input.u uVar, k5 k5Var, boolean z11, boolean z12, Function3 function3, h8 h8Var, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        w(y0Var, function1, g0Var, v4Var, j1Var, function12, jVar, x1Var, z10, i10, i11, uVar, k5Var, z11, z12, function3, h8Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h8 O(androidx.compose.foundation.gestures.u3 u3Var) {
        return new h8(u3Var, 0.0f, 2, null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 31297, key = 2036174316, startOffset = 31077)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void P(final androidx.compose.ui.g0 g0Var, final androidx.compose.foundation.text.selection.s4 s4Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2036174316);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(s4Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2036174316, i11, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:661)");
            }
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
            h3.f(s4Var, function2, h0VarA0, (i11 >> 3) & 126);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.i3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f4.Q(g0Var, s4Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.text.selection.s4 s4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        P(g0Var, s4Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 47837, key = 626339208, startOffset = 45538)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void R(final androidx.compose.foundation.text.selection.s4 s4Var, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        r8 r8VarN;
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(626339208);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(s4Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(626339208, i11, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1014)");
            }
            if (z10) {
                h0VarA0.N(1530097388);
                s5 s5VarL0 = s4Var.l0();
                androidx.compose.ui.text.m4 m4Var = null;
                if (s5VarL0 != null && (r8VarN = s5VarL0.n()) != null && (m4VarI = r8VarN.i()) != null) {
                    s5 s5VarL02 = s4Var.l0();
                    if (!(s5VarL02 != null ? s5VarL02.E() : true)) {
                        m4Var = m4VarI;
                    }
                }
                if (m4Var == null) {
                    h0VarA0.N(1530097387);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(1530097388);
                    if (androidx.compose.ui.text.t4.h(s4Var.v0().l())) {
                        h0VarA0.N(2110860558);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(2109807302);
                        int iB = s4Var.h0().b((int) (s4Var.v0().l() >> 32));
                        int iB2 = s4Var.h0().b((int) (s4Var.v0().l() & 4294967295L));
                        androidx.compose.ui.text.style.k kVarC = m4Var.c(iB);
                        androidx.compose.ui.text.style.k kVarC2 = m4Var.c(Math.max(iB2 - 1, 0));
                        s5 s5VarL03 = s4Var.l0();
                        if (s5VarL03 == null || !s5VarL03.z()) {
                            h0VarA0.N(2110490542);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(2110225306);
                            androidx.compose.foundation.text.selection.f5.h(true, kVarC, s4Var, h0VarA0, ((i11 << 6) & 896) | 6);
                            h0VarA0.J();
                        }
                        s5 s5VarL04 = s4Var.l0();
                        if (s5VarL04 == null || !s5VarL04.y()) {
                            h0VarA0.N(2110838734);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(2110574459);
                            androidx.compose.foundation.text.selection.f5.h(false, kVarC2, s4Var, h0VarA0, ((i11 << 6) & 896) | 6);
                            h0VarA0.J();
                        }
                        h0VarA0.J();
                    }
                    s5 s5VarL05 = s4Var.l0();
                    if (s5VarL05 != null) {
                        if (s4Var.D0()) {
                            s5VarL05.W(false);
                        }
                        if (s5VarL05.h()) {
                            if (s5VarL05.x()) {
                                s4Var.h1();
                            } else {
                                s4Var.y0();
                            }
                        }
                        Unit unit = Unit.f107790a;
                    }
                    h0VarA0.J();
                }
                h0VarA0.J();
            } else {
                h0VarA0.N(1989076778);
                h0VarA0.J();
                s4Var.y0();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.q3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f4.S(s4Var, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(androidx.compose.foundation.text.selection.s4 s4Var, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        R(s4Var, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 49386, key = -1436003720, startOffset = 47860)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void T(@qd.l final androidx.compose.foundation.text.selection.s4 s4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.text.f fVarT0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1436003720);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(s4Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1436003720, i11, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1061)");
            }
            s5 s5VarL0 = s4Var.l0();
            if (s5VarL0 == null || !s5VarL0.w() || (fVarT0 = s4Var.t0()) == null || fVarT0.length() <= 0) {
                h0VarA0.N(-2111042550);
                h0VarA0.J();
            } else {
                h0VarA0.N(-2112351432);
                boolean zM = h0VarA0.M(s4Var);
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = s4Var.H();
                    h0VarA0.h0(objR0);
                }
                r6 r6Var = (r6) objR0;
                final long jV = s4Var.V((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m()));
                boolean zU = h0VarA0.U(jV);
                Object objR02 = h0VarA0.r0();
                if (zU || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new f(jV);
                    h0VarA0.h0(objR02);
                }
                androidx.compose.foundation.text.selection.a0 a0Var = (androidx.compose.foundation.text.selection.a0) objR02;
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zT0 = h0VarA0.t0(r6Var) | h0VarA0.t0(s4Var);
                Object objR03 = h0VarA0.r0();
                if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new g(r6Var, s4Var);
                    h0VarA0.h0(objR03);
                }
                androidx.compose.ui.g0 g0VarE = androidx.compose.ui.input.pointer.a1.e(aVar, r6Var, (PointerInputEventHandler) objR03);
                boolean zU2 = h0VarA0.U(jV);
                Object objR04 = h0VarA0.r0();
                if (zU2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR04 = new Function1() { // from class: androidx.compose.foundation.text.o3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return f4.U(jV, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                androidx.compose.foundation.text.g.g(a0Var, androidx.compose.ui.semantics.y.f(g0VarE, false, (Function1) objR04, 1, null), 0L, h0VarA0, 0, 4);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.p3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f4.V(s4Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(long j10, androidx.compose.ui.semantics.k0 k0Var) {
        k0Var.b(androidx.compose.foundation.text.selection.d2.d(), new androidx.compose.foundation.text.selection.c2(m4.Cursor, j10, androidx.compose.foundation.text.selection.b2.Middle, true, null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(androidx.compose.foundation.text.selection.s4 s4Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        T(s4Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 a0(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.text.selection.s4 s4Var, kotlinx.coroutines.r0 r0Var) {
        return androidx.compose.foundation.k2.f9690b ? androidx.compose.foundation.text.selection.s5.m(g0Var, s4Var, r0Var) : g0Var;
    }

    @qd.m
    public static final Object b0(@qd.l androidx.compose.foundation.relocation.a aVar, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l p6 p6Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l Continuation<? super Unit> continuation) {
        int iB = m0Var.b(androidx.compose.ui.text.t4.k(y0Var.l()));
        Object objB = aVar.b(iB < m4Var.l().n().length() ? m4Var.d(iB) : iB != 0 ? m4Var.d(iB - 1) : new o0.j(0.0f, 0.0f, 1.0f, (int) (z6.b(p6Var.m(), p6Var.a(), p6Var.b(), null, 0, 24, null) & 4294967295L)), continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f107790a;
    }

    public static Unit c(androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.f fVar) {
        s4Var.H0(fVar);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 c0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final s5 s5Var, @qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final androidx.compose.ui.text.input.m0 m0Var) {
        return androidx.compose.ui.draw.q.b(g0Var, new Function1() { // from class: androidx.compose.foundation.text.u3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f4.d0(s5Var, y0Var, m0Var, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(s5 s5Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        r8 r8VarN = s5Var.n();
        if (r8VarN != null) {
            y6.f16043a.d(fVar.j5().g(), y0Var, s5Var.v(), s5Var.f(), m0Var, r8VarN.i(), s5Var.i(), s5Var.u());
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(s5 s5Var) {
        androidx.compose.ui.text.input.g1 g1VarJ = s5Var.j();
        if (g1VarJ != null) {
            y6.f16043a.j(g1VarJ, s5Var.s(), s5Var.r());
        }
        s5Var.O(null);
    }

    public static androidx.compose.runtime.r1 f(androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.runtime.s1 s1Var) {
        return new d(s4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(s5 s5Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var) {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            r8 r8VarN = s5Var.n();
            if (r8VarN == null) {
                return;
            }
            androidx.compose.ui.text.input.g1 g1VarJ = s5Var.j();
            if (g1VarJ == null) {
                return;
            }
            androidx.compose.ui.layout.j0 j0VarM = s5Var.m();
            if (j0VarM == null) {
                return;
            }
            y6.f16043a.h(y0Var, s5Var.A(), r8VarN.i(), j0VarM, g1VarJ, s5Var.h(), m0Var);
            Unit unit = Unit.f107790a;
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    private static final androidx.compose.ui.g0 g0(androidx.compose.ui.g0 g0Var, s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var) {
        return androidx.compose.ui.input.key.g.b(g0Var, new h(s5Var, s4Var));
    }

    public static final void h0(@qd.l s5 s5Var, @qd.l androidx.compose.ui.focus.k0 k0Var, boolean z10) {
        androidx.compose.ui.platform.v4 v4VarL;
        if (!s5Var.h()) {
            androidx.compose.ui.focus.k0.j(k0Var, 0, 1, null);
        } else {
            if (!z10 || (v4VarL = s5Var.l()) == null) {
                return;
            }
            v4VarL.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(androidx.compose.ui.text.input.a1 a1Var, s5 s5Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.u uVar, androidx.compose.ui.text.input.m0 m0Var) {
        s5Var.O(y6.f16043a.m(a1Var, y0Var, s5Var.s(), uVar, s5Var.r(), s5Var.p()));
        f0(s5Var, y0Var, m0Var);
    }

    public static r8 j(s5 s5Var) {
        return s5Var.n();
    }

    public static androidx.compose.ui.text.f r(androidx.compose.foundation.text.selection.s4 s4Var) {
        return s4Var.J();
    }

    public static Unit u(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:458:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    @androidx.compose.runtime.internal.k0(endOffset = 31055, key = 31062401, startOffset = 10833)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function12, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, boolean z10, int i10, int i11, @qd.m androidx.compose.ui.text.input.u uVar, @qd.m k5 k5Var, boolean z11, boolean z12, @qd.m Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m h8 h8Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        androidx.compose.ui.text.input.j1 j1VarC;
        int i18;
        Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        int i19;
        final androidx.compose.foundation.interaction.j jVar2;
        int i20;
        final androidx.compose.ui.graphics.x1 l5Var;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        final boolean z13;
        final androidx.compose.ui.text.input.u uVar2;
        final k5 k5Var2;
        final Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final h8 h8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        final androidx.compose.ui.text.v4 v4Var3;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.ui.g0 g0Var3;
        final int i35;
        final int i36;
        final boolean z14;
        final boolean z15;
        androidx.compose.runtime.o7 o7VarC0;
        Function1<? super androidx.compose.ui.text.m4, Unit> function15;
        boolean z16;
        int i37;
        int i38;
        androidx.compose.ui.text.input.u uVar3;
        k5 k5Var3;
        boolean z17;
        Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3B;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function16;
        androidx.compose.ui.g0 g0Var4;
        boolean z18;
        androidx.compose.ui.text.input.u uVar4;
        androidx.compose.ui.graphics.x1 x1Var2;
        androidx.compose.ui.text.input.j1 j1Var3;
        int i39;
        h8 h8Var3;
        Object objR0;
        h0.a aVar;
        Object objR02;
        Object objR03;
        final androidx.compose.foundation.gestures.u3 u3Var;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.foundation.text.input.internal.d4 d4Var;
        int i40;
        int i41;
        h8 h8Var4;
        h8 h8Var5;
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.ui.unit.e eVar;
        y.b bVar;
        androidx.compose.ui.focus.s sVar;
        boolean z19;
        q9 q9Var;
        final androidx.compose.ui.text.input.a1 a1Var;
        boolean z20;
        boolean zT0;
        Object objR04;
        final androidx.compose.ui.text.input.m0 m0Var;
        s5 s5Var;
        boolean z21;
        final androidx.compose.ui.text.input.a1 a1Var2;
        androidx.compose.ui.text.input.y0 y0Var2;
        androidx.compose.ui.text.input.u uVar5;
        androidx.compose.foundation.text.selection.s4 s4Var;
        kotlinx.coroutines.r0 r0Var;
        androidx.compose.foundation.relocation.a aVar2;
        androidx.compose.ui.text.input.u uVar6;
        boolean z22;
        boolean z23;
        Object objR05;
        s5 s5Var2;
        androidx.compose.runtime.d9 d9Var;
        androidx.compose.foundation.text.selection.s4 s4Var2;
        androidx.compose.ui.text.input.u uVar7;
        final androidx.compose.ui.text.input.u uVar8;
        final boolean z24;
        final s5 s5Var3;
        final androidx.compose.foundation.text.selection.s4 s4Var3;
        final androidx.compose.ui.text.input.m0 m0Var2;
        boolean zT02;
        Object objR06;
        boolean z25;
        androidx.compose.foundation.text.selection.s4 s4Var4;
        final androidx.compose.foundation.text.selection.s4 s4Var5;
        boolean zT03;
        Object objR07;
        boolean zT04;
        Object objR08;
        final boolean z26;
        final androidx.compose.foundation.text.input.internal.d4 d4Var2;
        boolean zP;
        Object objR09;
        boolean z27;
        final androidx.compose.ui.graphics.x1 x1VarF;
        boolean zT05;
        Object objR010;
        boolean z28;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(31062401);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(y0Var) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i42 = i14 & 4;
        if (i42 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            if (i16 == 0) {
                i15 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 2048 : 1024;
                }
                i17 = i14 & 16;
                if (i17 != 0) {
                    i15 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        j1VarC = j1Var;
                        i15 |= h0VarA0.M(j1VarC) ? 16384 : 8192;
                    }
                    i18 = i14 & 32;
                    if (i18 == 0) {
                        i15 |= n.c.f61245m;
                        function13 = function12;
                    } else {
                        function13 = function12;
                        if ((i12 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.t0(function13) ? 131072 : 65536;
                        }
                    }
                    i19 = i14 & 64;
                    if (i19 == 0) {
                        i15 |= 1572864;
                        jVar2 = jVar;
                    } else {
                        jVar2 = jVar;
                        if ((i12 & 1572864) == 0) {
                            i15 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                        }
                    }
                    i20 = i14 & 128;
                    if (i20 == 0) {
                        i15 |= 12582912;
                        l5Var = x1Var;
                    } else {
                        l5Var = x1Var;
                        if ((i12 & 12582912) == 0) {
                            i15 |= h0VarA0.M(l5Var) ? 8388608 : 4194304;
                        }
                    }
                    i21 = i14 & 256;
                    if (i21 == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i22 = i14 & 512;
                    if (i22 != 0) {
                        if ((i12 & 805306368) == 0) {
                            i23 = i22;
                            i15 |= h0VarA0.T(i10) ? 536870912 : 268435456;
                        }
                        i24 = i14 & 1024;
                        if (i24 != 0) {
                            i26 = i13 | 6;
                            i25 = i24;
                        } else if ((i13 & 6) == 0) {
                            i25 = i24;
                            i26 = i13 | (h0VarA0.T(i11) ? 4 : 2);
                        } else {
                            i25 = i24;
                            i26 = i13;
                        }
                        if ((i13 & 48) == 0) {
                            i26 |= ((i14 & 2048) == 0 && h0VarA0.M(uVar)) ? 32 : 16;
                        }
                        int i43 = i26;
                        i27 = i14 & 4096;
                        if (i27 != 0) {
                            i28 = i43 | androidx.media3.exoplayer.i5.R0;
                        } else if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i28 = i43 | (h0VarA0.M(k5Var) ? 256 : 128);
                        } else {
                            i28 = i43;
                        }
                        i29 = i14 & 8192;
                        if (i29 != 0) {
                            i30 = i28 | 3072;
                        } else {
                            int i44 = i28;
                            if ((i13 & 3072) == 0) {
                                i30 = i44 | (h0VarA0.P(z11) ? 2048 : 1024);
                            } else {
                                i30 = i44;
                            }
                        }
                        i31 = i14 & 16384;
                        if (i31 != 0) {
                            i32 = i30 | 24576;
                        } else {
                            int i45 = i30;
                            if ((i13 & 24576) == 0) {
                                i32 = i45 | (h0VarA0.P(z12) ? 16384 : 8192);
                            } else {
                                i32 = i45;
                            }
                        }
                        i33 = i14 & 32768;
                        if (i33 != 0) {
                            i32 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i32 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        i34 = i14 & 65536;
                        if (i34 != 0) {
                            i32 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            i32 |= h0VarA0.M(h8Var) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i32 & 599187) == 599186) ? false : true, i15 & 1)) {
                            h0VarA0.u0();
                            DefaultConstructorMarker defaultConstructorMarker = null;
                            if ((i12 & 1) == 0 || h0VarA0.H()) {
                                if (i42 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i16 != 0) {
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                }
                                if (i17 != 0) {
                                    j1VarC = androidx.compose.ui.text.input.j1.f36709a.c();
                                }
                                if (i18 != 0) {
                                    Object objR011 = h0VarA0.r0();
                                    if (objR011 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR011 = new t3();
                                        h0VarA0.h0(objR011);
                                    }
                                    function15 = (Function1) objR011;
                                } else {
                                    function15 = function13;
                                }
                                if (i19 != 0) {
                                    jVar2 = null;
                                }
                                if (i20 != 0) {
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32507o, defaultConstructorMarker);
                                }
                                z16 = i21 != 0 ? true : z10;
                                i37 = i23 != 0 ? Integer.MAX_VALUE : i10;
                                i38 = i25 != 0 ? 1 : i11;
                                if ((i14 & 2048) != 0) {
                                    androidx.compose.ui.text.input.u.f36772h.getClass();
                                    uVar3 = androidx.compose.ui.text.input.u.f36774j;
                                    i32 &= -113;
                                } else {
                                    uVar3 = uVar;
                                }
                                if (i27 != 0) {
                                    k5.f14699g.getClass();
                                    k5Var3 = k5.f14701i;
                                } else {
                                    k5Var3 = k5Var;
                                }
                                boolean z29 = i29 != 0 ? true : z11;
                                z17 = i31 != 0 ? false : z12;
                                function3B = i33 != 0 ? z2.f16077a.b() : function3;
                                boolean z30 = z29;
                                function16 = function15;
                                g0Var4 = g0Var2;
                                z18 = z30;
                                androidx.compose.ui.text.input.j1 j1Var4 = j1VarC;
                                uVar4 = uVar3;
                                x1Var2 = l5Var;
                                j1Var3 = j1Var4;
                                i39 = i32;
                                if (i34 != 0) {
                                    h8Var3 = null;
                                }
                                h0VarA0.i0();
                                androidx.compose.ui.graphics.x1 x1Var3 = x1Var2;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(31062401, i15, i39, "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:208)");
                                }
                                objR0 = h0VarA0.r0();
                                aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR0 == aVar.a()) {
                                    objR0 = new androidx.compose.ui.focus.k0();
                                    h0VarA0.h0(objR0);
                                }
                                androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR0;
                                objR02 = h0VarA0.r0();
                                int i46 = i15;
                                if (objR02 == aVar.a()) {
                                    objR02 = androidx.compose.foundation.text.input.internal.e4.b();
                                    h0VarA0.h0(objR02);
                                }
                                androidx.compose.foundation.text.input.internal.d4 d4Var3 = (androidx.compose.foundation.text.input.internal.d4) objR02;
                                objR03 = h0VarA0.r0();
                                if (objR03 == aVar.a()) {
                                    objR03 = new androidx.compose.ui.text.input.a1(d4Var3);
                                    h0VarA0.h0(objR03);
                                }
                                androidx.compose.ui.text.input.a1 a1Var3 = (androidx.compose.ui.text.input.a1) objR03;
                                androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                y.b bVar2 = (y.b) h0VarA0.f0(androidx.compose.ui.platform.o1.o());
                                long jA = ((androidx.compose.foundation.text.selection.v5) h0VarA0.f0(androidx.compose.foundation.text.selection.x5.c())).a();
                                androidx.compose.ui.focus.s sVar2 = (androidx.compose.ui.focus.s) h0VarA0.f0(androidx.compose.ui.platform.o1.n());
                                final androidx.compose.ui.platform.s5 s5Var4 = (androidx.compose.ui.platform.s5) h0VarA0.f0(androidx.compose.ui.platform.o1.H());
                                boolean z31 = z16;
                                androidx.compose.ui.platform.v4 v4Var5 = (androidx.compose.ui.platform.v4) h0VarA0.f0(androidx.compose.ui.platform.o1.B());
                                androidx.compose.ui.text.v4 v4Var6 = v4Var2;
                                u3Var = (i37 == 1 || z31 || !uVar4.n()) ? androidx.compose.foundation.gestures.u3.Vertical : androidx.compose.foundation.gestures.u3.Horizontal;
                                if (h8Var3 != null) {
                                    i41 = i38;
                                    h0VarA0.N(-213744626);
                                    Object[] objArr = {u3Var};
                                    h8.f13655g.getClass();
                                    g0Var5 = g0Var4;
                                    androidx.compose.runtime.saveable.d0 d0Var = h8.f13657i;
                                    d4Var = d4Var3;
                                    boolean zT = h0VarA0.T(u3Var.ordinal());
                                    Object objR012 = h0VarA0.r0();
                                    i40 = i37;
                                    if (zT || objR012 == aVar.a()) {
                                        objR012 = new Function0() { // from class: androidx.compose.foundation.text.a4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return f4.O(u3Var);
                                            }
                                        };
                                        h0VarA0.h0(objR012);
                                    }
                                    h8Var4 = (h8) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR012, h0VarA0, 0);
                                    h0VarA0.J();
                                } else {
                                    g0Var5 = g0Var4;
                                    d4Var = d4Var3;
                                    i40 = i37;
                                    i41 = i38;
                                    h0VarA0.N(-213745742);
                                    h0VarA0.J();
                                    h8Var4 = h8Var3;
                                }
                                if (h8Var4.j() == u3Var) {
                                    throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(u3Var == androidx.compose.foundation.gestures.u3.Vertical ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
                                }
                                int i47 = i46 & 14;
                                boolean z32 = (i47 == 4) | ((i46 & 57344) == 16384);
                                Object objR013 = h0VarA0.r0();
                                if (z32 || objR013 == aVar.a()) {
                                    androidx.compose.ui.text.input.h1 h1VarC = u9.c(j1Var3, y0Var.j());
                                    androidx.compose.ui.text.t4 t4VarK = y0Var.k();
                                    if (t4VarK != null) {
                                        h8Var5 = h8Var4;
                                        objR013 = y6.f16043a.c(t4VarK.r(), h1VarC);
                                    } else {
                                        h8Var5 = h8Var4;
                                        objR013 = h1VarC;
                                    }
                                    h0VarA0.h0(objR013);
                                } else {
                                    h8Var5 = h8Var4;
                                }
                                androidx.compose.ui.text.input.h1 h1Var = (androidx.compose.ui.text.input.h1) objR013;
                                androidx.compose.ui.text.f fVarB = h1Var.b();
                                androidx.compose.ui.text.input.m0 m0VarA = h1Var.a();
                                androidx.compose.runtime.k6 k6VarQ = androidx.compose.runtime.a0.q(h0VarA0, 0);
                                boolean zM = h0VarA0.M(v4Var5);
                                Object objR014 = h0VarA0.r0();
                                if (zM || objR014 == aVar.a()) {
                                    fVar = fVarB;
                                    v4Var4 = v4Var6;
                                    eVar = eVar2;
                                    bVar = bVar2;
                                    objR014 = new s5(new p6(fVarB, v4Var6, 0, 0, z31, 0, eVar2, bVar2, null, 300, null), k6VarQ, v4Var5);
                                    h0VarA0.h0(objR014);
                                } else {
                                    fVar = fVarB;
                                    v4Var4 = v4Var6;
                                    eVar = eVar2;
                                    bVar = bVar2;
                                }
                                final s5 s5Var5 = (s5) objR014;
                                k5 k5Var4 = k5Var3;
                                s5Var5.b0(y0Var.j(), fVar, v4Var4, z31, eVar, bVar, function1, k5Var4, sVar2, jA);
                                s5Var5.s().g(y0Var, s5Var5.j());
                                Object objR015 = h0VarA0.r0();
                                if (objR015 == aVar.a()) {
                                    sVar = sVar2;
                                    objR015 = new q9(0, 1, null);
                                    h0VarA0.h0(objR015);
                                } else {
                                    sVar = sVar2;
                                }
                                q9 q9Var2 = (q9) objR015;
                                q9.g(q9Var2, y0Var, 0L, 2, null);
                                Object objR016 = h0VarA0.r0();
                                if (objR016 == aVar.a()) {
                                    objR016 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                    h0VarA0.h0(objR016);
                                }
                                final kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR016;
                                Object objR017 = h0VarA0.r0();
                                if (objR017 == aVar.a()) {
                                    objR017 = androidx.compose.foundation.relocation.e.a();
                                    h0VarA0.h0(objR017);
                                }
                                final androidx.compose.foundation.relocation.a aVar3 = (androidx.compose.foundation.relocation.a) objR017;
                                Object objR018 = h0VarA0.r0();
                                androidx.compose.foundation.interaction.j jVar3 = jVar2;
                                if (objR018 == aVar.a()) {
                                    objR018 = new androidx.compose.foundation.text.selection.s4(q9Var2);
                                    h0VarA0.h0(objR018);
                                }
                                final androidx.compose.foundation.text.selection.s4 s4Var6 = (androidx.compose.foundation.text.selection.s4) objR018;
                                s4Var6.W0(m0VarA);
                                s4Var6.g1(j1Var3);
                                s4Var6.X0(s5Var5.r());
                                s4Var6.b1(s5Var5);
                                s4Var6.f1(y0Var);
                                s4Var6.K0((androidx.compose.ui.platform.h1) h0VarA0.f0(androidx.compose.ui.platform.o1.i()));
                                s4Var6.L0(r0Var2);
                                s4Var6.c1((androidx.compose.ui.platform.b5) h0VarA0.f0(androidx.compose.ui.platform.o1.E()));
                                s4Var6.T0((q0.a) h0VarA0.f0(androidx.compose.ui.platform.o1.s()));
                                s4Var6.R0(k0Var);
                                boolean z33 = !z17;
                                s4Var6.P0(z33);
                                s4Var6.Q0(z18);
                                if (androidx.compose.foundation.k2.f9691c) {
                                    h0VarA0.N(1966756105);
                                    z19 = z33;
                                    q9Var = q9Var2;
                                    s4Var6.Y0(androidx.compose.foundation.text.selection.s0.k(androidx.compose.foundation.text.selection.v0.EditableText, v4Var4.K(), h0VarA0, 6));
                                    h0VarA0.J();
                                } else {
                                    z19 = z33;
                                    q9Var = q9Var2;
                                    h0VarA0.N(1966902177);
                                    h0VarA0.J();
                                }
                                s5Var5.h();
                                g0.a aVar4 = androidx.compose.ui.g0.O;
                                int i48 = i39 & 7168;
                                int i49 = i39;
                                boolean zT06 = (i48 == 2048) | h0VarA0.t0(s5Var5) | ((i49 & 57344) == 16384) | h0VarA0.t0(a1Var3) | (i47 == 4);
                                int i50 = (i49 & org.objectweb.asm.w.Y1) ^ 48;
                                if (i50 <= 32 || !h0VarA0.M(uVar4)) {
                                    a1Var = a1Var3;
                                    if ((i49 & 48) != 32) {
                                        z20 = false;
                                    }
                                    zT0 = zT06 | z20 | h0VarA0.t0(m0VarA) | h0VarA0.t0(r0Var2) | h0VarA0.t0(aVar3) | h0VarA0.t0(s4Var6);
                                    objR04 = h0VarA0.r0();
                                    if (!zT0 || objR04 == aVar.a()) {
                                        m0Var = m0VarA;
                                        final androidx.compose.ui.text.input.u uVar9 = uVar4;
                                        final boolean z34 = z18;
                                        final boolean z35 = z17;
                                        objR04 = new Function1() { // from class: androidx.compose.foundation.text.j3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return f4.B(s5Var5, z34, z35, a1Var, y0Var, uVar9, m0Var, s4Var6, r0Var2, aVar3, (androidx.compose.ui.focus.v0) obj);
                                            }
                                        };
                                        s5Var = s5Var5;
                                        z21 = z34;
                                        a1Var2 = a1Var;
                                        y0Var2 = y0Var;
                                        uVar5 = uVar9;
                                        s4Var = s4Var6;
                                        r0Var = r0Var2;
                                        aVar2 = aVar3;
                                        h0VarA0.h0(objR04);
                                    } else {
                                        s4Var = s4Var6;
                                        z21 = z18;
                                        aVar2 = aVar3;
                                        s5Var = s5Var5;
                                        m0Var = m0VarA;
                                        uVar5 = uVar4;
                                        a1Var2 = a1Var;
                                        r0Var = r0Var2;
                                        y0Var2 = y0Var;
                                    }
                                    final androidx.compose.foundation.relocation.a aVar5 = aVar2;
                                    androidx.compose.ui.g0 g0VarA = b7.a(aVar4, z21, k0Var, jVar3, (Function1) objR04);
                                    androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(Boolean.valueOf((z21 || z17) ? false : true), h0VarA0, 0);
                                    Unit unit = Unit.f107790a;
                                    boolean zM2 = h0VarA0.M(d9VarW) | h0VarA0.t0(s5Var) | h0VarA0.t0(a1Var2) | h0VarA0.t0(s4Var);
                                    if (i50 > 32 || !h0VarA0.M(uVar5)) {
                                        uVar6 = uVar5;
                                        if ((i49 & 48) != 32) {
                                            z22 = false;
                                        }
                                        z23 = zM2 | z22;
                                        objR05 = h0VarA0.r0();
                                        if (z23 || objR05 == aVar.a()) {
                                            androidx.compose.ui.text.input.u uVar10 = uVar6;
                                            androidx.compose.foundation.text.selection.s4 s4Var7 = s4Var;
                                            s5 s5Var6 = s5Var;
                                            objR05 = new a(s5Var6, d9VarW, a1Var2, s4Var7, uVar10, null);
                                            s5Var2 = s5Var6;
                                            d9Var = d9VarW;
                                            s4Var2 = s4Var7;
                                            uVar7 = uVar10;
                                            h0VarA0.h0(objR05);
                                        } else {
                                            s5 s5Var7 = s5Var;
                                            s4Var2 = s4Var;
                                            s5Var2 = s5Var7;
                                            d9Var = d9VarW;
                                            uVar7 = uVar6;
                                        }
                                        uVar8 = uVar7;
                                        androidx.compose.runtime.y1.i(unit, (Function2) objR05, h0VarA0, 6);
                                        int i51 = i49 >> 3;
                                        z24 = z21;
                                        s5Var3 = s5Var2;
                                        s4Var3 = s4Var2;
                                        androidx.compose.ui.g0 g0VarA2 = r7.a(aVar4, s4Var3, z24, jVar3, s5Var3, k0Var, z17, m0Var, h0VarA0, (i51 & 896) | 196614 | ((i46 >> 9) & 7168) | ((i49 << 6) & 3670016));
                                        m0Var2 = m0Var;
                                        final androidx.compose.ui.g0 g0VarC0 = c0(aVar4, s5Var3, y0Var2, m0Var2);
                                        zT02 = h0VarA0.t0(s5Var3) | (i48 != 2048) | h0VarA0.M(s5Var4) | h0VarA0.t0(s4Var3) | (i47 != 4) | h0VarA0.t0(m0Var2);
                                        objR06 = h0VarA0.r0();
                                        if (!zT02 || objR06 == aVar.a()) {
                                            objR06 = new Function1() { // from class: androidx.compose.foundation.text.k3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return f4.D(s5Var3, z24, s5Var4, s4Var3, y0Var, m0Var2, (androidx.compose.ui.layout.j0) obj);
                                                }
                                            };
                                            z25 = z24;
                                            s4Var4 = s4Var3;
                                            h0VarA0.h0(objR06);
                                        } else {
                                            z25 = z24;
                                            s4Var4 = s4Var3;
                                        }
                                        final androidx.compose.ui.g0 g0VarA3 = androidx.compose.ui.layout.x1.a(aVar4, (Function1) objR06);
                                        s4Var5 = s4Var4;
                                        androidx.compose.foundation.text.input.internal.d0 d0Var2 = new androidx.compose.foundation.text.input.internal.d0(h1Var, y0Var, s5Var3, z17, z25, j1Var3 instanceof androidx.compose.ui.text.input.o0, m0Var2, s4Var5, uVar8, k0Var);
                                        final androidx.compose.ui.text.input.j1 j1Var5 = j1Var3;
                                        final androidx.compose.ui.g0 g0VarC = u6.c(aVar4, s5Var3, y0Var, m0Var2, x1Var3, (z25 || z17 || !s5Var4.d() || s5Var3.C()) ? false : true);
                                        zT03 = h0VarA0.t0(s4Var5);
                                        objR07 = h0VarA0.r0();
                                        if (!zT03 || objR07 == aVar.a()) {
                                            objR07 = new Function1() { // from class: androidx.compose.foundation.text.l3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return new f4.d(s4Var5);
                                                }
                                            };
                                            h0VarA0.h0(objR07);
                                        }
                                        androidx.compose.runtime.y1.d(s4Var5, (Function1) objR07, h0VarA0, 0);
                                        zT04 = (i47 != 4) | h0VarA0.t0(s5Var3) | h0VarA0.t0(a1Var2) | ((i50 <= 32 && h0VarA0.M(uVar8)) || (i49 & 48) == 32);
                                        objR08 = h0VarA0.r0();
                                        if (zT04 || objR08 == aVar.a()) {
                                            objR08 = new Function1() { // from class: androidx.compose.foundation.text.m3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return f4.F(s5Var3, a1Var2, y0Var, uVar8, (androidx.compose.runtime.s1) obj);
                                                }
                                            };
                                            h0VarA0.h0(objR08);
                                        }
                                        androidx.compose.runtime.y1.d(uVar8, (Function1) objR08, h0VarA0, i51 & 14);
                                        final int i52 = i40;
                                        androidx.compose.ui.g0 g0VarC2 = p7.c(aVar4, s5Var3, s4Var5, y0Var, s5Var3.r(), z19, i52 != 1, m0Var2, q9Var, uVar8.k());
                                        int iL = uVar8.l();
                                        androidx.compose.ui.text.input.b0.f36631b.getClass();
                                        z26 = (iL == androidx.compose.ui.text.input.b0.f36639j || uVar8.l() == androidx.compose.ui.text.input.b0.f36640k) ? false : true;
                                        boolean zBooleanValue = ((Boolean) d9Var.getValue()).booleanValue();
                                        d4Var2 = d4Var;
                                        zP = h0VarA0.P(z26) | h0VarA0.t0(d4Var2);
                                        objR09 = h0VarA0.r0();
                                        if (!zP || objR09 == aVar.a()) {
                                            objR09 = new Function0() { // from class: androidx.compose.foundation.text.n3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return f4.G(z26, d4Var2);
                                                }
                                            };
                                            h0VarA0.h0(objR09);
                                        }
                                        androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.text.handwriting.k.d(aVar4, zBooleanValue, z26, (Function0) objR09);
                                        kotlinx.coroutines.r0 r0Var3 = r0Var;
                                        z27 = z25;
                                        x1VarF = m.f((androidx.compose.ui.graphics.x1) h0VarA0.f0(m.c()), ((androidx.compose.ui.graphics.h2) h0VarA0.f0(m.d())).M(), androidx.compose.ui.graphics.j2.b(1308617531));
                                        zT05 = h0VarA0.t0(s5Var3) | h0VarA0.M(x1VarF);
                                        objR010 = h0VarA0.r0();
                                        if (!zT05 || objR010 == aVar.a()) {
                                            objR010 = new Function1() { // from class: androidx.compose.foundation.text.w3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return f4.H(s5Var3, x1VarF, (androidx.compose.ui.graphics.drawscope.c) obj);
                                                }
                                            };
                                            h0VarA0.h0(objR010);
                                        }
                                        androidx.compose.ui.g0 g0VarD2 = androidx.compose.ui.draw.q.d(aVar4, (Function1) objR010);
                                        z28 = false;
                                        e8.a(h0VarA0, 0);
                                        androidx.compose.ui.g0 g0Var6 = g0Var5;
                                        androidx.compose.ui.g0 g0VarW3 = g0(a7.b(androidx.compose.foundation.text.input.internal.a4.a(g0Var6.w3(g0VarD2), d4Var2, s5Var3, s4Var5).w3(g0VarD).w3(g0VarA), s5Var3, sVar), s5Var3, s4Var5).w3(g0VarC2);
                                        final h8 h8Var6 = h8Var5;
                                        androidx.compose.ui.g0 g0VarA0 = a0(androidx.compose.ui.layout.x1.a(b8.f(g0VarW3, h8Var6, jVar3, z27, null).w3(g0VarA2).w3(d0Var2), new Function1() { // from class: androidx.compose.foundation.text.x3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return f4.I(s5Var3, (androidx.compose.ui.layout.j0) obj);
                                            }
                                        }), s4Var5, r0Var3);
                                        if (z27 && s5Var3.h() && s5Var3.D() && s5Var4.d()) {
                                            z28 = true;
                                        }
                                        final boolean z36 = z17;
                                        final int i53 = i41;
                                        final androidx.compose.ui.unit.e eVar3 = eVar;
                                        final androidx.compose.ui.g0 g0VarZ = !z28 ? androidx.compose.foundation.text.selection.s5.z(aVar4, s4Var5) : aVar4;
                                        final boolean z37 = z28;
                                        final Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function3B;
                                        final androidx.compose.ui.text.v4 v4Var7 = v4Var4;
                                        P(g0VarA0, s4Var5, androidx.compose.runtime.internal.a0.e(-814563849, true, new Function2() { // from class: androidx.compose.foundation.text.y3
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return f4.J(function33, s5Var3, v4Var7, i53, i52, h8Var6, y0Var, j1Var5, g0VarC, g0VarC0, g0VarA3, g0VarZ, aVar5, s4Var5, z37, z36, function16, m0Var2, eVar3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        }, h0VarA0, 54), h0VarA0, androidx.media3.exoplayer.i5.R0);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        function32 = function33;
                                        i36 = i53;
                                        h0Var2 = h0VarA0;
                                        function14 = function16;
                                        z15 = z36;
                                        z14 = z27;
                                        h8Var2 = h8Var3;
                                        jVar2 = jVar3;
                                        z13 = z31;
                                        k5Var2 = k5Var4;
                                        g0Var3 = g0Var6;
                                        i35 = i52;
                                        j1Var2 = j1Var5;
                                        l5Var = x1Var3;
                                        v4Var3 = v4Var4;
                                        uVar2 = uVar8;
                                    } else {
                                        uVar6 = uVar5;
                                    }
                                    z22 = true;
                                    z23 = zM2 | z22;
                                    objR05 = h0VarA0.r0();
                                    if (z23) {
                                        androidx.compose.ui.text.input.u uVar102 = uVar6;
                                        androidx.compose.foundation.text.selection.s4 s4Var72 = s4Var;
                                        s5 s5Var62 = s5Var;
                                        objR05 = new a(s5Var62, d9VarW, a1Var2, s4Var72, uVar102, null);
                                        s5Var2 = s5Var62;
                                        d9Var = d9VarW;
                                        s4Var2 = s4Var72;
                                        uVar7 = uVar102;
                                        h0VarA0.h0(objR05);
                                        uVar8 = uVar7;
                                        androidx.compose.runtime.y1.i(unit, (Function2) objR05, h0VarA0, 6);
                                        int i512 = i49 >> 3;
                                        z24 = z21;
                                        s5Var3 = s5Var2;
                                        s4Var3 = s4Var2;
                                        androidx.compose.ui.g0 g0VarA22 = r7.a(aVar4, s4Var3, z24, jVar3, s5Var3, k0Var, z17, m0Var, h0VarA0, (i512 & 896) | 196614 | ((i46 >> 9) & 7168) | ((i49 << 6) & 3670016));
                                        m0Var2 = m0Var;
                                        final androidx.compose.ui.g0 g0VarC02 = c0(aVar4, s5Var3, y0Var2, m0Var2);
                                        zT02 = h0VarA0.t0(s5Var3) | (i48 != 2048) | h0VarA0.M(s5Var4) | h0VarA0.t0(s4Var3) | (i47 != 4) | h0VarA0.t0(m0Var2);
                                        objR06 = h0VarA0.r0();
                                        if (zT02) {
                                            objR06 = new Function1() { // from class: androidx.compose.foundation.text.k3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return f4.D(s5Var3, z24, s5Var4, s4Var3, y0Var, m0Var2, (androidx.compose.ui.layout.j0) obj);
                                                }
                                            };
                                            z25 = z24;
                                            s4Var4 = s4Var3;
                                            h0VarA0.h0(objR06);
                                            final androidx.compose.ui.g0 g0VarA32 = androidx.compose.ui.layout.x1.a(aVar4, (Function1) objR06);
                                            s4Var5 = s4Var4;
                                            androidx.compose.foundation.text.input.internal.d0 d0Var22 = new androidx.compose.foundation.text.input.internal.d0(h1Var, y0Var, s5Var3, z17, z25, j1Var3 instanceof androidx.compose.ui.text.input.o0, m0Var2, s4Var5, uVar8, k0Var);
                                            final androidx.compose.ui.text.input.j1 j1Var52 = j1Var3;
                                            if (z25) {
                                                final androidx.compose.ui.g0 g0VarC3 = u6.c(aVar4, s5Var3, y0Var, m0Var2, x1Var3, (z25 || z17 || !s5Var4.d() || s5Var3.C()) ? false : true);
                                                zT03 = h0VarA0.t0(s4Var5);
                                                objR07 = h0VarA0.r0();
                                                if (!zT03) {
                                                    objR07 = new Function1() { // from class: androidx.compose.foundation.text.l3
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return new f4.d(s4Var5);
                                                        }
                                                    };
                                                    h0VarA0.h0(objR07);
                                                    androidx.compose.runtime.y1.d(s4Var5, (Function1) objR07, h0VarA0, 0);
                                                    if (i50 <= 32) {
                                                        zT04 = (i47 != 4) | h0VarA0.t0(s5Var3) | h0VarA0.t0(a1Var2) | ((i50 <= 32 && h0VarA0.M(uVar8)) || (i49 & 48) == 32);
                                                        objR08 = h0VarA0.r0();
                                                        if (zT04) {
                                                            objR08 = new Function1() { // from class: androidx.compose.foundation.text.m3
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return f4.F(s5Var3, a1Var2, y0Var, uVar8, (androidx.compose.runtime.s1) obj);
                                                                }
                                                            };
                                                            h0VarA0.h0(objR08);
                                                            androidx.compose.runtime.y1.d(uVar8, (Function1) objR08, h0VarA0, i512 & 14);
                                                            final int i522 = i40;
                                                            androidx.compose.ui.g0 g0VarC22 = p7.c(aVar4, s5Var3, s4Var5, y0Var, s5Var3.r(), z19, i522 != 1, m0Var2, q9Var, uVar8.k());
                                                            int iL2 = uVar8.l();
                                                            androidx.compose.ui.text.input.b0.f36631b.getClass();
                                                            if (iL2 == androidx.compose.ui.text.input.b0.f36639j) {
                                                                boolean zBooleanValue2 = ((Boolean) d9Var.getValue()).booleanValue();
                                                                d4Var2 = d4Var;
                                                                zP = h0VarA0.P(z26) | h0VarA0.t0(d4Var2);
                                                                objR09 = h0VarA0.r0();
                                                                if (!zP) {
                                                                    objR09 = new Function0() { // from class: androidx.compose.foundation.text.n3
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return f4.G(z26, d4Var2);
                                                                        }
                                                                    };
                                                                    h0VarA0.h0(objR09);
                                                                    androidx.compose.ui.g0 g0VarD3 = androidx.compose.foundation.text.handwriting.k.d(aVar4, zBooleanValue2, z26, (Function0) objR09);
                                                                    kotlinx.coroutines.r0 r0Var32 = r0Var;
                                                                    z27 = z25;
                                                                    x1VarF = m.f((androidx.compose.ui.graphics.x1) h0VarA0.f0(m.c()), ((androidx.compose.ui.graphics.h2) h0VarA0.f0(m.d())).M(), androidx.compose.ui.graphics.j2.b(1308617531));
                                                                    zT05 = h0VarA0.t0(s5Var3) | h0VarA0.M(x1VarF);
                                                                    objR010 = h0VarA0.r0();
                                                                    if (!zT05) {
                                                                        objR010 = new Function1() { // from class: androidx.compose.foundation.text.w3
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                return f4.H(s5Var3, x1VarF, (androidx.compose.ui.graphics.drawscope.c) obj);
                                                                            }
                                                                        };
                                                                        h0VarA0.h0(objR010);
                                                                        androidx.compose.ui.g0 g0VarD22 = androidx.compose.ui.draw.q.d(aVar4, (Function1) objR010);
                                                                        z28 = false;
                                                                        e8.a(h0VarA0, 0);
                                                                        androidx.compose.ui.g0 g0Var62 = g0Var5;
                                                                        androidx.compose.ui.g0 g0VarW32 = g0(a7.b(androidx.compose.foundation.text.input.internal.a4.a(g0Var62.w3(g0VarD22), d4Var2, s5Var3, s4Var5).w3(g0VarD3).w3(g0VarA), s5Var3, sVar), s5Var3, s4Var5).w3(g0VarC22);
                                                                        final h8 h8Var62 = h8Var5;
                                                                        androidx.compose.ui.g0 g0VarA02 = a0(androidx.compose.ui.layout.x1.a(b8.f(g0VarW32, h8Var62, jVar3, z27, null).w3(g0VarA22).w3(d0Var22), new Function1() { // from class: androidx.compose.foundation.text.x3
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                return f4.I(s5Var3, (androidx.compose.ui.layout.j0) obj);
                                                                            }
                                                                        }), s4Var5, r0Var32);
                                                                        if (z27) {
                                                                            z28 = true;
                                                                        }
                                                                        final boolean z362 = z17;
                                                                        final int i532 = i41;
                                                                        final androidx.compose.ui.unit.e eVar32 = eVar;
                                                                        final androidx.compose.ui.g0 g0VarZ2 = !z28 ? androidx.compose.foundation.text.selection.s5.z(aVar4, s4Var5) : aVar4;
                                                                        final boolean z372 = z28;
                                                                        final Function3 function332 = function3B;
                                                                        final androidx.compose.ui.text.v4 v4Var72 = v4Var4;
                                                                        P(g0VarA02, s4Var5, androidx.compose.runtime.internal.a0.e(-814563849, true, new Function2() { // from class: androidx.compose.foundation.text.y3
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj, Object obj2) {
                                                                                return f4.J(function332, s5Var3, v4Var72, i532, i522, h8Var62, y0Var, j1Var52, g0VarC3, g0VarC02, g0VarA32, g0VarZ2, aVar5, s4Var5, z372, z362, function16, m0Var2, eVar32, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                                            }
                                                                        }, h0VarA0, 54), h0VarA0, androidx.media3.exoplayer.i5.R0);
                                                                        if (androidx.compose.runtime.j0.G()) {
                                                                        }
                                                                        function32 = function332;
                                                                        i36 = i532;
                                                                        h0Var2 = h0VarA0;
                                                                        function14 = function16;
                                                                        z15 = z362;
                                                                        z14 = z27;
                                                                        h8Var2 = h8Var3;
                                                                        jVar2 = jVar3;
                                                                        z13 = z31;
                                                                        k5Var2 = k5Var4;
                                                                        g0Var3 = g0Var62;
                                                                        i35 = i522;
                                                                        j1Var2 = j1Var52;
                                                                        l5Var = x1Var3;
                                                                        v4Var3 = v4Var4;
                                                                        uVar2 = uVar8;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        zT04 = (i47 != 4) | h0VarA0.t0(s5Var3) | h0VarA0.t0(a1Var2) | ((i50 <= 32 && h0VarA0.M(uVar8)) || (i49 & 48) == 32);
                                                        objR08 = h0VarA0.r0();
                                                        if (zT04) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    a1Var = a1Var3;
                                }
                                z20 = true;
                                zT0 = zT06 | z20 | h0VarA0.t0(m0VarA) | h0VarA0.t0(r0Var2) | h0VarA0.t0(aVar3) | h0VarA0.t0(s4Var6);
                                objR04 = h0VarA0.r0();
                                if (zT0) {
                                    m0Var = m0VarA;
                                    final androidx.compose.ui.text.input.u uVar92 = uVar4;
                                    final boolean z342 = z18;
                                    final boolean z352 = z17;
                                    objR04 = new Function1() { // from class: androidx.compose.foundation.text.j3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return f4.B(s5Var5, z342, z352, a1Var, y0Var, uVar92, m0Var, s4Var6, r0Var2, aVar3, (androidx.compose.ui.focus.v0) obj);
                                        }
                                    };
                                    s5Var = s5Var5;
                                    z21 = z342;
                                    a1Var2 = a1Var;
                                    y0Var2 = y0Var;
                                    uVar5 = uVar92;
                                    s4Var = s4Var6;
                                    r0Var = r0Var2;
                                    aVar2 = aVar3;
                                    h0VarA0.h0(objR04);
                                    final androidx.compose.foundation.relocation.a aVar52 = aVar2;
                                    androidx.compose.ui.g0 g0VarA4 = b7.a(aVar4, z21, k0Var, jVar3, (Function1) objR04);
                                    if (z21) {
                                        androidx.compose.runtime.d9 d9VarW2 = androidx.compose.runtime.t8.w(Boolean.valueOf((z21 || z17) ? false : true), h0VarA0, 0);
                                        Unit unit2 = Unit.f107790a;
                                        boolean zM22 = h0VarA0.M(d9VarW2) | h0VarA0.t0(s5Var) | h0VarA0.t0(a1Var2) | h0VarA0.t0(s4Var);
                                        if (i50 > 32) {
                                            uVar6 = uVar5;
                                            if ((i49 & 48) != 32) {
                                                z22 = true;
                                            }
                                            z23 = zM22 | z22;
                                            objR05 = h0VarA0.r0();
                                            if (z23) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                h0VarA0.E();
                                if ((i14 & 2048) != 0) {
                                    i32 &= -113;
                                }
                                i37 = i10;
                                i38 = i11;
                                k5Var3 = k5Var;
                                z17 = z12;
                                function3B = function3;
                                x1Var2 = l5Var;
                                function16 = function13;
                                j1Var3 = j1VarC;
                                g0Var4 = g0Var2;
                                i39 = i32;
                                z16 = z10;
                                uVar4 = uVar;
                                z18 = z11;
                            }
                            h8Var3 = h8Var;
                            h0VarA0.i0();
                            androidx.compose.ui.graphics.x1 x1Var32 = x1Var2;
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                            }
                            androidx.compose.ui.focus.k0 k0Var2 = (androidx.compose.ui.focus.k0) objR0;
                            objR02 = h0VarA0.r0();
                            int i462 = i15;
                            if (objR02 == aVar.a()) {
                            }
                            androidx.compose.foundation.text.input.internal.d4 d4Var32 = (androidx.compose.foundation.text.input.internal.d4) objR02;
                            objR03 = h0VarA0.r0();
                            if (objR03 == aVar.a()) {
                            }
                            androidx.compose.ui.text.input.a1 a1Var32 = (androidx.compose.ui.text.input.a1) objR03;
                            androidx.compose.ui.unit.e eVar22 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                            y.b bVar22 = (y.b) h0VarA0.f0(androidx.compose.ui.platform.o1.o());
                            long jA2 = ((androidx.compose.foundation.text.selection.v5) h0VarA0.f0(androidx.compose.foundation.text.selection.x5.c())).a();
                            androidx.compose.ui.focus.s sVar22 = (androidx.compose.ui.focus.s) h0VarA0.f0(androidx.compose.ui.platform.o1.n());
                            final androidx.compose.ui.platform.s5 s5Var42 = (androidx.compose.ui.platform.s5) h0VarA0.f0(androidx.compose.ui.platform.o1.H());
                            boolean z312 = z16;
                            androidx.compose.ui.platform.v4 v4Var52 = (androidx.compose.ui.platform.v4) h0VarA0.f0(androidx.compose.ui.platform.o1.B());
                            androidx.compose.ui.text.v4 v4Var62 = v4Var2;
                            if (i37 == 1) {
                                if (h8Var3 != null) {
                                }
                                if (h8Var4.j() == u3Var) {
                                }
                            }
                        } else {
                            h0VarA0.E();
                            z13 = z10;
                            uVar2 = uVar;
                            k5Var2 = k5Var;
                            function32 = function3;
                            h8Var2 = h8Var;
                            h0Var2 = h0VarA0;
                            function14 = function13;
                            v4Var3 = v4Var2;
                            j1Var2 = j1VarC;
                            g0Var3 = g0Var2;
                            i35 = i10;
                            i36 = i11;
                            z14 = z11;
                            z15 = z12;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.z3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return f4.N(y0Var, function1, g0Var3, v4Var3, j1Var2, function14, jVar2, l5Var, z13, i35, i36, uVar2, k5Var2, z14, z15, function32, h8Var2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i15 |= 805306368;
                    i23 = i22;
                    i24 = i14 & 1024;
                    if (i24 != 0) {
                    }
                    if ((i13 & 48) == 0) {
                    }
                    int i432 = i26;
                    i27 = i14 & 4096;
                    if (i27 != 0) {
                    }
                    i29 = i14 & 8192;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 16384;
                    if (i31 != 0) {
                    }
                    i33 = i14 & 32768;
                    if (i33 != 0) {
                    }
                    i34 = i14 & 65536;
                    if (i34 != 0) {
                    }
                    if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i32 & 599187) == 599186) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                j1VarC = j1Var;
                i18 = i14 & 32;
                if (i18 == 0) {
                }
                i19 = i14 & 64;
                if (i19 == 0) {
                }
                i20 = i14 & 128;
                if (i20 == 0) {
                }
                i21 = i14 & 256;
                if (i21 == 0) {
                }
                i22 = i14 & 512;
                if (i22 != 0) {
                }
                i23 = i22;
                i24 = i14 & 1024;
                if (i24 != 0) {
                }
                if ((i13 & 48) == 0) {
                }
                int i4322 = i26;
                i27 = i14 & 4096;
                if (i27 != 0) {
                }
                i29 = i14 & 8192;
                if (i29 != 0) {
                }
                i31 = i14 & 16384;
                if (i31 != 0) {
                }
                i33 = i14 & 32768;
                if (i33 != 0) {
                }
                i34 = i14 & 65536;
                if (i34 != 0) {
                }
                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i32 & 599187) == 599186) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 16;
            if (i17 != 0) {
            }
            j1VarC = j1Var;
            i18 = i14 & 32;
            if (i18 == 0) {
            }
            i19 = i14 & 64;
            if (i19 == 0) {
            }
            i20 = i14 & 128;
            if (i20 == 0) {
            }
            i21 = i14 & 256;
            if (i21 == 0) {
            }
            i22 = i14 & 512;
            if (i22 != 0) {
            }
            i23 = i22;
            i24 = i14 & 1024;
            if (i24 != 0) {
            }
            if ((i13 & 48) == 0) {
            }
            int i43222 = i26;
            i27 = i14 & 4096;
            if (i27 != 0) {
            }
            i29 = i14 & 8192;
            if (i29 != 0) {
            }
            i31 = i14 & 16384;
            if (i31 != 0) {
            }
            i33 = i14 & 32768;
            if (i33 != 0) {
            }
            i34 = i14 & 65536;
            if (i34 != 0) {
            }
            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i32 & 599187) == 599186) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 16;
        if (i17 != 0) {
        }
        j1VarC = j1Var;
        i18 = i14 & 32;
        if (i18 == 0) {
        }
        i19 = i14 & 64;
        if (i19 == 0) {
        }
        i20 = i14 & 128;
        if (i20 == 0) {
        }
        i21 = i14 & 256;
        if (i21 == 0) {
        }
        i22 = i14 & 512;
        if (i22 != 0) {
        }
        i23 = i22;
        i24 = i14 & 1024;
        if (i24 != 0) {
        }
        if ((i13 & 48) == 0) {
        }
        int i432222 = i26;
        i27 = i14 & 4096;
        if (i27 != 0) {
        }
        i29 = i14 & 8192;
        if (i29 != 0) {
        }
        i31 = i14 & 16384;
        if (i31 != 0) {
        }
        i33 = i14 & 32768;
        if (i33 != 0) {
        }
        i34 = i14 & 65536;
        if (i34 != 0) {
        }
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i32 & 599187) == 599186) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit x(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    private static final Unit y(androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.f fVar) {
        s4Var.H0(fVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.f z(androidx.compose.foundation.text.selection.s4 s4Var) {
        return androidx.compose.foundation.text.selection.s4.F(s4Var, false, 1, null);
    }
}