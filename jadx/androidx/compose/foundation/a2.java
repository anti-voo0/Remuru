package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.b;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a}\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0087\u0001\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001as\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u008f\u0001\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0087\u0001\u0010 \u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b \u0010!\u001aH\u0010%\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u001e\b\u0004\u0010$\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\u00000\"H\u0080\b¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010*\u001a\u00020\u0001*\u00020'2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020\u0001*\u00020'2\u0006\u0010)\u001a\u00020,H\u0000¢\u0006\u0004\b-\u0010.\u001a\u0013\u00100\u001a\u00020\u0001*\u00020/H\u0000¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0001*\u00020(H\u0002¢\u0006\u0004\b4\u00105\u001a\u0013\u00106\u001a\u00020\u0001*\u00020(H\u0002¢\u0006\u0004\b6\u00105\"\u0018\u0010:\u001a\u00020\u0001*\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0018\u0010<\u001a\u00020\u0001*\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00109\"\u0018\u0010>\u001a\u00020\u0001*\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u00109¨\u0006?"}, d2 = {"Landroidx/compose/ui/g0;", "", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "p", "(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "r", "(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/w3;", "indication", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "B", "(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "D", "(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "z", "(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "x", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "v", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Lkotlin/Function2;", "Landroidx/compose/foundation/e4;", "createClickable", "t", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/node/m;", "Ls0/f;", "event", "I", "(Landroidx/compose/ui/node/m;Ls0/f;)Z", "Landroidx/compose/ui/input/pointer/f0;", "H", "(Landroidx/compose/ui/node/m;Landroidx/compose/ui/input/pointer/f0;)Z", "Landroidx/compose/ui/node/r2;", "L", "(Landroidx/compose/ui/node/r2;)Z", "Q", "(Landroidx/compose/foundation/w3;)Ljava/lang/String;", "l", "(Ls0/f;)Z", "m", "Landroidx/compose/ui/input/key/c;", "P", "(Landroid/view/KeyEvent;)Z", "isPress", "N", "isClick", "O", "isEnter", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2354:1\n621#1,17:2356\n621#1,17:2375\n621#1,17:2392\n110#2:2355\n110#2:2373\n110#2:2374\n75#3:2409\n75#3:2416\n75#3:2423\n1047#4,6:2410\n1047#4,6:2417\n1047#4,6:2424\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n274#1:2356,17\n561#1:2375,17\n592#1:2392,17\n137#1:2355\n342#1:2373\n464#1:2374\n145#1:2409\n354#1:2416\n475#1:2423\n154#1:2410,6\n363#1:2417,6\n484#1:2424,6\n*E\n"})
public final class a2 {

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n278#3,9:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class a implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f7745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7749e;

        public a(w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            this.f7745a = w3Var;
            this.f7746b = z10;
            this.f7747c = str;
            this.f7748d = nVar;
            this.f7749e = function0;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            androidx.compose.ui.g0 g0VarW3 = a4.e(androidx.compose.ui.g0.O, jVar, this.f7745a).w3(new t1(jVar, null, false, this.f7746b, this.f7747c, this.f7748d, this.f7749e, null));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,156:1\n138#2,6:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7753e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0) {
            super(1);
            this.f7750b = z10;
            this.f7751c = str;
            this.f7752d = nVar;
            this.f7753e = function0;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("clickable");
            s1.a(this.f7750b, n2Var.b(), "enabled", n2Var).c("onClickLabel", this.f7751c);
            n2Var.b().c("role", this.f7752d);
            n2Var.b().c("onClick", this.f7753e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2354:1\n1047#2,6:2355\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class c implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f7754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.foundation.interaction.j, e4, androidx.compose.ui.g0> f7755b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(w3 w3Var, Function2<? super androidx.compose.foundation.interaction.j, ? super e4, ? extends androidx.compose.ui.g0> function2) {
            this.f7754a = w3Var;
            this.f7755b = function2;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            androidx.compose.ui.g0 g0VarW3 = a4.e(androidx.compose.ui.g0.O, jVar, this.f7754a).w3(this.f7755b.invoke(jVar, null));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n596#3,13:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class d implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f7756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f7762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0 f7763h;

        public d(w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, String str2, Function0 function02, Function0 function03) {
            this.f7756a = w3Var;
            this.f7757b = z10;
            this.f7758c = str;
            this.f7759d = nVar;
            this.f7760e = function0;
            this.f7761f = str2;
            this.f7762g = function02;
            this.f7763h = function03;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            androidx.compose.ui.g0 g0VarW3 = a4.e(androidx.compose.ui.g0.O, jVar, this.f7756a).w3(new e2(jVar, null, false, this.f7757b, this.f7758c, this.f7759d, this.f7760e, this.f7761f, this.f7762g, this.f7763h, true, null));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,2354:1\n1047#2,6:2355\n565#3,13:2361\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n638#1:2355,6\n*E\n"})
    public static final class e implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w3 f7764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f7769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f7770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0 f7771h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f7772i;

        public e(w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, String str2, Function0 function02, Function0 function03, boolean z11) {
            this.f7764a = w3Var;
            this.f7765b = z10;
            this.f7766c = str;
            this.f7767d = nVar;
            this.f7768e = function0;
            this.f7769f = str2;
            this.f7770g = function02;
            this.f7771h = function03;
            this.f7772i = z11;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 30736, key = -1525724089, startOffset = 30481)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1525724089);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:637)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
            androidx.compose.ui.g0 g0VarW3 = a4.e(androidx.compose.ui.g0.O, jVar, this.f7764a).w3(new e2(jVar, null, false, this.f7765b, this.f7766c, this.f7767d, this.f7768e, this.f7769f, this.f7770g, this.f7771h, this.f7772i, null));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,156:1\n465#2,9:157\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0 f7777f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f7778g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f7779h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, Function0 function02, Function0 function03, String str2) {
            super(1);
            this.f7773b = z10;
            this.f7774c = str;
            this.f7775d = nVar;
            this.f7776e = function0;
            this.f7777f = function02;
            this.f7778g = function03;
            this.f7779h = str2;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("combinedClickable");
            s1.a(this.f7773b, n2Var.b(), "enabled", n2Var).c("onClickLabel", this.f7774c);
            n2Var.b().c("role", this.f7775d);
            n2Var.b().c("onClick", this.f7776e);
            n2Var.b().c("onDoubleClick", this.f7777f);
            n2Var.b().c("onLongClick", this.f7778g);
            n2Var.b().c("onLongClickLabel", this.f7779h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,156:1\n343#2,10:157\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.n f7782d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f7783e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0 f7784f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f7785g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f7786h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f7787i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, Function0 function02, Function0 function03, String str2, boolean z11) {
            super(1);
            this.f7780b = z10;
            this.f7781c = str;
            this.f7782d = nVar;
            this.f7783e = function0;
            this.f7784f = function02;
            this.f7785g = function03;
            this.f7786h = str2;
            this.f7787i = z11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("combinedClickable");
            s1.a(this.f7780b, n2Var.b(), "enabled", n2Var).c("onClickLabel", this.f7781c);
            n2Var.b().c("role", this.f7782d);
            n2Var.b().c("onClick", this.f7783e);
            n2Var.b().c("onDoubleClick", this.f7784f);
            n2Var.b().c("onLongClick", this.f7785g);
            n2Var.b().c("onLongClickLabel", this.f7786h);
            n2Var.b().c("hapticFeedbackEnabled", Boolean.valueOf(this.f7787i));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    public static /* synthetic */ androidx.compose.ui.g0 A(androidx.compose.ui.g0 g0Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, Function0 function03, int i10, Object obj) {
        Function0 function04;
        Function0 function05;
        String str3;
        Function0 function06;
        String str4;
        androidx.compose.ui.semantics.n nVar2;
        androidx.compose.ui.g0 g0Var2;
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            function0 = null;
        }
        if ((i10 & 32) != 0) {
            function04 = null;
            str3 = str2;
            function05 = function03;
            str4 = str;
            function06 = function0;
            g0Var2 = g0Var;
            nVar2 = nVar;
        } else {
            function04 = function02;
            function05 = function03;
            str3 = str2;
            function06 = function0;
            str4 = str;
            nVar2 = nVar;
            g0Var2 = g0Var;
        }
        return z(g0Var2, z10, str4, nVar2, str3, function06, function04, function05);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ androidx.compose.ui.g0 B(androidx.compose.ui.g0 g0Var, final boolean z10, final String str, final androidx.compose.ui.semantics.n nVar, final String str2, final Function0 function0, final Function0 function02, final boolean z11, final Function0 function03) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new g(z10, str, nVar, function03, function02, function0, str2, z11) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.u1
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return a2.G(z10, str, nVar, str2, function0, function02, z11, function03, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.g0 C(androidx.compose.ui.g0 g0Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, boolean z11, Function0 function03, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            function0 = null;
        }
        if ((i10 & 32) != 0) {
            function02 = null;
        }
        if ((i10 & 64) != 0) {
            z11 = true;
        }
        return B(g0Var, z10, str, nVar, str2, function0, function02, z11, function03);
    }

    @qd.l
    public static final androidx.compose.ui.g0 D(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m String str2, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function03) {
        return g0Var.w3(new e2(jVar, null, true, z10, str, nVar, function03, str2, function0, function02, z11, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 E(androidx.compose.ui.g0 g0Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, boolean z11, androidx.compose.foundation.interaction.j jVar, Function0 function03, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            function0 = null;
        }
        if ((i10 & 32) != 0) {
            function02 = null;
        }
        if ((i10 & 64) != 0) {
            z11 = true;
        }
        if ((i10 & 128) != 0) {
            jVar = null;
        }
        return D(g0Var, z10, str, nVar, str2, function0, function02, z11, jVar, function03);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 23764, key = 1969174843, startOffset = 22770)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 F(boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, Function0 function03, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(1969174843);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1969174843, i10, -1, "androidx.compose.foundation.combinedClickable.<anonymous> (Clickable.kt:474)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(-1270399604);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(-1270266986);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        androidx.compose.ui.g0 g0VarX = x(androidx.compose.ui.g0.O, jVar, w3Var, z10, str, nVar, str2, function0, function02, true, function03);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 18131, key = -1534186401, startOffset = 17120)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 G(boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, boolean z11, Function0 function03, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(-1534186401);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1534186401, i10, -1, "androidx.compose.foundation.combinedClickable.<anonymous> (Clickable.kt:353)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(2095040488);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(2095173106);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        androidx.compose.ui.g0 g0VarX = x(androidx.compose.ui.g0.O, jVar, w3Var, z10, str, nVar, str2, function0, function02, z11, function03);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarX;
    }

    public static final boolean H(@qd.l androidx.compose.ui.node.m mVar, @qd.l final androidx.compose.ui.input.pointer.f0 f0Var) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        l3.d(mVar, new Function1() { // from class: androidx.compose.foundation.x1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a2.K(f0Var, booleanRef, (i3) obj));
            }
        });
        return booleanRef.f108329a;
    }

    public static final boolean I(@qd.l androidx.compose.ui.node.m mVar, @qd.l final s0.f fVar) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        l3.d(mVar, new Function1() { // from class: androidx.compose.foundation.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a2.J(fVar, booleanRef, (i3) obj));
            }
        });
        return booleanRef.f108329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(s0.f fVar, Ref.BooleanRef booleanRef, i3 i3Var) {
        boolean z10 = booleanRef.f108329a || i3Var.Y5(fVar);
        booleanRef.f108329a = z10;
        return !z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(androidx.compose.ui.input.pointer.f0 f0Var, Ref.BooleanRef booleanRef, i3 i3Var) {
        boolean z10 = booleanRef.f108329a || i3Var.t7(f0Var);
        booleanRef.f108329a = z10;
        return !z10;
    }

    public static final boolean L(@qd.l androidx.compose.ui.node.r2 r2Var) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        androidx.compose.ui.node.s2.c(r2Var, androidx.compose.foundation.gestures.o4.f8954r, new Function1() { // from class: androidx.compose.foundation.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a2.M(booleanRef, (androidx.compose.ui.node.r2) obj));
            }
        });
        return booleanRef.f108329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean M(Ref.BooleanRef booleanRef, androidx.compose.ui.node.r2 r2Var) {
        boolean z10;
        if (!booleanRef.f108329a) {
            Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
            z10 = ((androidx.compose.foundation.gestures.o4) r2Var).gc();
        }
        booleanRef.f108329a = z10;
        return !z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean N(KeyEvent keyEvent) {
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        return iB == androidx.compose.ui.input.key.d.f33720d && O(keyEvent);
    }

    private static final boolean O(KeyEvent keyEvent) {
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
        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.B2)) {
            return true;
        }
        aVar.getClass();
        return androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.D0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(KeyEvent keyEvent) {
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        return iB == androidx.compose.ui.input.key.d.f33721e && O(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(w3 w3Var) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + w3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(s0.f fVar) {
        return (fVar.j() || !fVar.g() || fVar.d()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(s0.f fVar) {
        return fVar.g() && !fVar.d();
    }

    @qd.l
    public static final androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, boolean z10, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        androidx.compose.ui.g0 g0VarK;
        if (w3Var instanceof e4) {
            g0VarK = new t1(jVar, (e4) w3Var, false, z10, str, nVar, function0, null);
        } else if (w3Var == null) {
            g0VarK = new t1(jVar, null, false, z10, str, nVar, function0, null);
        } else if (jVar != null) {
            g0VarK = a4.e(androidx.compose.ui.g0.O, jVar, w3Var).w3(new t1(jVar, null, false, z10, str, nVar, function0, null));
        } else {
            g0VarK = androidx.compose.ui.n.k(androidx.compose.ui.g0.O, null, new a(w3Var, z10, str, nVar, function0), 1, null);
        }
        return g0Var.w3(g0VarK);
    }

    public static /* synthetic */ androidx.compose.ui.g0 o(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return n(g0Var, jVar, w3Var, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : nVar, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ androidx.compose.ui.g0 p(androidx.compose.ui.g0 g0Var, final boolean z10, final String str, final androidx.compose.ui.semantics.n nVar, final Function0 function0) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new b(z10, str, nVar, function0) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.z1
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return a2.u(z10, str, nVar, function0, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.g0 q(androidx.compose.ui.g0 g0Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        return p(g0Var, z10, str, nVar, function0);
    }

    @qd.l
    public static final androidx.compose.ui.g0 r(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function0) {
        return g0Var.w3(new t1(jVar, null, true, z10, str, nVar, function0, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 s(androidx.compose.ui.g0 g0Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, androidx.compose.foundation.interaction.j jVar, Function0 function0, int i10, Object obj) {
        androidx.compose.foundation.interaction.j jVar2;
        Function0 function02;
        String str2;
        androidx.compose.ui.semantics.n nVar2;
        androidx.compose.ui.g0 g0Var2;
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            nVar = null;
        }
        if ((i10 & 8) != 0) {
            jVar2 = null;
            str2 = str;
            function02 = function0;
            g0Var2 = g0Var;
            nVar2 = nVar;
        } else {
            jVar2 = jVar;
            function02 = function0;
            str2 = str;
            nVar2 = nVar;
            g0Var2 = g0Var;
        }
        return r(g0Var2, z10, str2, nVar2, jVar2, function02);
    }

    @qd.l
    public static final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, @qd.l Function2<? super androidx.compose.foundation.interaction.j, ? super e4, ? extends androidx.compose.ui.g0> function2) {
        return g0Var.w3(w3Var instanceof e4 ? function2.invoke(jVar, w3Var) : w3Var == null ? function2.invoke(jVar, null) : jVar != null ? a4.e(androidx.compose.ui.g0.O, jVar, w3Var).w3(function2.invoke(jVar, null)) : androidx.compose.ui.n.k(androidx.compose.ui.g0.O, null, new c(w3Var, function2), 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7628, key = -756081143, startOffset = 6815)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 u(boolean z10, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.interaction.j jVar;
        h0Var.N(-756081143);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-756081143, i10, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:144)");
        }
        w3 w3Var = (w3) h0Var.f0(a4.d());
        if (w3Var instanceof e4) {
            h0Var.N(-1604682242);
            h0Var.J();
            jVar = null;
        } else {
            h0Var.N(-1604549624);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar = (androidx.compose.foundation.interaction.j) objR0;
            h0Var.J();
        }
        androidx.compose.ui.g0 g0VarN = n(androidx.compose.ui.g0.O, jVar, w3Var, z10, str, nVar, function0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarN;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ androidx.compose.ui.g0 v(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, Function0 function03) {
        return g0Var.w3(w3Var instanceof e4 ? new e2(jVar, (e4) w3Var, false, z10, str, nVar, function03, str2, function0, function02, true, null) : w3Var == null ? new e2(jVar, null, false, z10, str, nVar, function03, str2, function0, function02, true, null) : jVar != null ? a4.e(androidx.compose.ui.g0.O, jVar, w3Var).w3(new e2(jVar, null, false, z10, str, nVar, function03, str2, function0, function02, true, null)) : androidx.compose.ui.n.k(androidx.compose.ui.g0.O, null, new d(w3Var, z10, str, nVar, function03, str2, function0, function02), 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 w(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, Function0 function03, int i10, Object obj) {
        Function0 function04;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.interaction.j jVar2;
        w3 w3Var2;
        Function0 function05;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        String str3 = (i10 & 8) != 0 ? null : str;
        androidx.compose.ui.semantics.n nVar2 = (i10 & 16) != 0 ? null : nVar;
        String str4 = (i10 & 32) != 0 ? null : str2;
        Function0 function06 = (i10 & 64) != 0 ? null : function0;
        if ((i10 & 128) != 0) {
            function04 = null;
            g0Var2 = g0Var;
            w3Var2 = w3Var;
            function05 = function03;
            jVar2 = jVar;
        } else {
            function04 = function02;
            g0Var2 = g0Var;
            jVar2 = jVar;
            w3Var2 = w3Var;
            function05 = function03;
        }
        return v(g0Var2, jVar2, w3Var2, z11, str3, nVar2, str4, function06, function04, function05);
    }

    @qd.l
    public static final androidx.compose.ui.g0 x(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m w3 w3Var, boolean z10, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.m String str2, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, boolean z11, @qd.l Function0<Unit> function03) {
        androidx.compose.ui.g0 g0VarK;
        if (w3Var instanceof e4) {
            g0VarK = new e2(jVar, (e4) w3Var, false, z10, str, nVar, function03, str2, function0, function02, z11, null);
        } else if (w3Var == null) {
            g0VarK = new e2(jVar, null, false, z10, str, nVar, function03, str2, function0, function02, z11, null);
        } else if (jVar != null) {
            g0VarK = a4.e(androidx.compose.ui.g0.O, jVar, w3Var).w3(new e2(jVar, null, false, z10, str, nVar, function03, str2, function0, function02, z11, null));
        } else {
            g0VarK = androidx.compose.ui.n.k(androidx.compose.ui.g0.O, null, new e(w3Var, z10, str, nVar, function03, str2, function0, function02, z11), 1, null);
        }
        return g0Var.w3(g0VarK);
    }

    public static /* synthetic */ androidx.compose.ui.g0 y(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, w3 w3Var, boolean z10, String str, androidx.compose.ui.semantics.n nVar, String str2, Function0 function0, Function0 function02, boolean z11, Function0 function03, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str = null;
        }
        if ((i10 & 16) != 0) {
            nVar = null;
        }
        if ((i10 & 32) != 0) {
            str2 = null;
        }
        if ((i10 & 64) != 0) {
            function0 = null;
        }
        if ((i10 & 128) != 0) {
            function02 = null;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        return x(g0Var, jVar, w3Var, z10, str, nVar, str2, function0, function02, z11, function03);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ androidx.compose.ui.g0 z(androidx.compose.ui.g0 g0Var, final boolean z10, final String str, final androidx.compose.ui.semantics.n nVar, final String str2, final Function0 function0, final Function0 function02, final Function0 function03) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new f(z10, str, nVar, function03, function02, function0, str2) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.w1
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return a2.F(z10, str, nVar, str2, function0, function02, function03, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }
}