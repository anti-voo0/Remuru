package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsPadding.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0002\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0002\u001a\u0011\u0010\b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0002\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0002\u001a\u0011\u0010\n\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0002\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0002\u001a\u0011\u0010\f\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\f\u0010\u0002\u001a\u0011\u0010\r\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\r\u0010\u0002\u001aE\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00112\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\"%\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"%\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"%\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019\"%\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019\"%\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019\"%\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0019\"%\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0019\"%\u0010(\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019\"%\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0019\"%\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0019\"%\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0019\"%\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0019¨\u00061"}, d2 = {"Landroidx/compose/ui/g0;", "z", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "B", "x", "F", "p", "D", "r", "v", "n", "J", "H", "t", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/foundation/layout/xa;", "Landroidx/compose/foundation/layout/qa;", "insetsCalculation", "K", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "a", "Lkotlin/jvm/functions/Function1;", "safeDrawingLambda", "b", "safeGesturesLambda", "c", "safeContentLambda", "d", "systemBarsLambda", "e", "displayCutoutLambda", "f", "statusBarsLambda", "g", "imeLambda", "h", "navigationBarsLambda", "i", "captionBarLambda", "j", "waterfallLambda", "k", "systemGesturesLambda", "l", "mandatorySystemGesturesLambda", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,323:1\n110#2:324\n110#2:325\n110#2:326\n110#2:327\n110#2:328\n110#2:329\n110#2:330\n110#2:331\n110#2:332\n110#2:333\n110#2:334\n110#2:335\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n42#1:324\n61#1:325\n80#1:326\n99#1:327\n118#1:328\n137#1:329\n156#1:330\n175#1:331\n194#1:332\n213#1:333\n232#1:334\n254#1:335\n*E\n"})
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9759a = new ob();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9760b = new tb();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9761c = new ub();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9762d = new vb();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9763e = new wb();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9764f = new xb();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9765g = new yb();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9766h = new zb();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9767i = new pb();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9768j = new qb();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9769k = new rb();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final Function1<xa, qa> f9770l = new sb();

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n194#2:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public a() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("captionBarPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n118#2:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public b() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("displayCutoutPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n156#2:157\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public c() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("imePadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n254#2:157\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public d() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("mandatorySystemGesturesPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n175#2:157\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public e() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("navigationBarsPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n80#2:157\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public f() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("safeContentPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n42#2:157\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public g() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("safeDrawingPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n61#2:157\n*E\n"})
    public static final class h extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public h() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("safeGesturesPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n137#2:157\n*E\n"})
    public static final class i extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public i() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("statusBarsPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n99#2:157\n*E\n"})
    public static final class j extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public j() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("systemBarsPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n232#2:157\n*E\n"})
    public static final class k extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public k() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("systemGesturesPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,156:1\n213#2:157\n*E\n"})
    public static final class l extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public l() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("waterfallPadding");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    private static final qa A(xa xaVar) {
        return xaVar.r();
    }

    @qd.l
    public static final androidx.compose.ui.g0 B(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new h(1) : androidx.compose.ui.platform.l2.b(), f9760b);
    }

    private static final androidx.compose.foundation.layout.k C(xa xaVar) {
        return xaVar.s();
    }

    @qd.l
    public static final androidx.compose.ui.g0 D(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new i(1) : androidx.compose.ui.platform.l2.b(), f9764f);
    }

    private static final androidx.compose.foundation.layout.k E(xa xaVar) {
        return xaVar.u();
    }

    @qd.l
    public static final androidx.compose.ui.g0 F(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new j(1) : androidx.compose.ui.platform.l2.b(), f9762d);
    }

    private static final androidx.compose.foundation.layout.k G(xa xaVar) {
        return xaVar.w();
    }

    @qd.l
    public static final androidx.compose.ui.g0 H(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new k(1) : androidx.compose.ui.platform.l2.b(), f9769k);
    }

    private static final ja I(xa xaVar) {
        return xaVar.z();
    }

    @qd.l
    public static final androidx.compose.ui.g0 J(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new l(1) : androidx.compose.ui.platform.l2.b(), f9768j);
    }

    @androidx.compose.runtime.a9
    private static final androidx.compose.ui.g0 K(androidx.compose.ui.g0 g0Var, Function1<? super androidx.compose.ui.platform.n2, Unit> function1, Function1<? super xa, ? extends qa> function12) {
        return g0Var.w3(new ba(function1, function12));
    }

    public static ja a(xa xaVar) {
        return xaVar.z();
    }

    public static androidx.compose.foundation.layout.k b(xa xaVar) {
        return xaVar.i();
    }

    public static androidx.compose.foundation.layout.k c(xa xaVar) {
        return xaVar.j();
    }

    public static androidx.compose.foundation.layout.k d(xa xaVar) {
        return xaVar.u();
    }

    public static androidx.compose.foundation.layout.k e(xa xaVar) {
        return xaVar.m();
    }

    public static qa f(xa xaVar) {
        return xaVar.r();
    }

    public static qa g(xa xaVar) {
        return xaVar.p();
    }

    public static androidx.compose.foundation.layout.k h(xa xaVar) {
        return xaVar.s();
    }

    public static androidx.compose.foundation.layout.k i(xa xaVar) {
        return xaVar.d();
    }

    public static qa j(xa xaVar) {
        return xaVar.q();
    }

    public static androidx.compose.foundation.layout.k k(xa xaVar) {
        return xaVar.w();
    }

    public static androidx.compose.foundation.layout.k l(xa xaVar) {
        return xaVar.n();
    }

    private static final androidx.compose.foundation.layout.k m(xa xaVar) {
        return xaVar.d();
    }

    @qd.l
    public static final androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new a(1) : androidx.compose.ui.platform.l2.b(), f9767i);
    }

    private static final androidx.compose.foundation.layout.k o(xa xaVar) {
        return xaVar.i();
    }

    @qd.l
    public static final androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new b(1) : androidx.compose.ui.platform.l2.b(), f9763e);
    }

    private static final androidx.compose.foundation.layout.k q(xa xaVar) {
        return xaVar.j();
    }

    @qd.l
    public static final androidx.compose.ui.g0 r(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new c(1) : androidx.compose.ui.platform.l2.b(), f9765g);
    }

    private static final androidx.compose.foundation.layout.k s(xa xaVar) {
        return xaVar.m();
    }

    @qd.l
    public static final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new d(1) : androidx.compose.ui.platform.l2.b(), f9770l);
    }

    private static final androidx.compose.foundation.layout.k u(xa xaVar) {
        return xaVar.n();
    }

    @qd.l
    public static final androidx.compose.ui.g0 v(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new e(1) : androidx.compose.ui.platform.l2.b(), f9766h);
    }

    private static final qa w(xa xaVar) {
        return xaVar.p();
    }

    @qd.l
    public static final androidx.compose.ui.g0 x(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new f(1) : androidx.compose.ui.platform.l2.b(), f9761c);
    }

    private static final qa y(xa xaVar) {
        return xaVar.q();
    }

    @qd.l
    public static final androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var) {
        return K(g0Var, androidx.compose.ui.platform.l2.e() ? new g(1) : androidx.compose.ui.platform.l2.b(), f9759a);
    }
}