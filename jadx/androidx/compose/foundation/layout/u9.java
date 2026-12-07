package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.pc;
import androidx.compose.foundation.layout.r2;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0010\u0010\n\u001a'\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\n\u001a;\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001b\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001b\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u0004\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\n\u001a\u001b\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001c\u0010\r\u001a'\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001d\u0010\n\u001a'\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\n\u001a;\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001f\u0010\u0017\u001a\u001d\u0010\"\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010\u0004\u001a\u001d\u0010#\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010\u0004\u001a\u001d\u0010$\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010\u0004\u001a'\u0010)\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010,\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010&\u001a\u00020+2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010-\u001a'\u0010/\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010&\u001a\u00020.2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b/\u00100\u001a'\u00101\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b1\u0010\n\"\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00103\"\u0014\u00106\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00103\"\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\"\u0014\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010:\"\u0014\u0010>\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:\"\u0014\u0010?\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:\"\u0014\u0010A\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010:\"\u0014\u0010B\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:¨\u0006C"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "width", "B", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "height", "i", "size", "w", "y", "(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/m;", "x", "(Landroidx/compose/ui/g0;J)Landroidx/compose/ui/g0;", "min", "max", "C", "j", "minWidth", "minHeight", "maxWidth", "maxHeight", "z", "(Landroidx/compose/ui/g0;FFFF)Landroidx/compose/ui/g0;", "t", "l", "o", "q", "p", "u", "m", "r", "", "fraction", "g", "c", "e", "Landroidx/compose/ui/e$b;", "align", "", "unbounded", "I", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$b;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$c;", "E", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$c;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e;", "G", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Z)Landroidx/compose/ui/g0;", "a", "Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/foundation/layout/r2;", "FillWholeMaxWidth", "b", "FillWholeMaxHeight", "FillWholeMaxSize", "Landroidx/compose/foundation/layout/pc;", "d", "Landroidx/compose/foundation/layout/pc;", "WrapContentWidthCenter", "WrapContentWidthStart", "f", "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1134:1\n110#2:1135\n110#2:1136\n110#2:1137\n110#2:1138\n110#2:1139\n110#2:1140\n110#2:1141\n110#2:1142\n110#2:1143\n110#2:1144\n110#2:1145\n110#2:1146\n110#2:1147\n110#2:1148\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n68#1:1135\n95#1:1136\n124#1:1137\n154#1:1138\n189#1:1139\n211#1:1140\n240#1:1141\n272#1:1142\n302#1:1143\n334#1:1144\n362#1:1145\n397#1:1146\n420#1:1147\n451#1:1148\n*E\n"})
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final r2 f10517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final r2 f10518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final r2 f10519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final pc f10520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final pc f10521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final pc f10522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final pc f10523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final pc f10524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final pc f10525i;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n96#2,3:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10526b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10) {
            super(1);
            this.f10526b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("height");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10526b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n212#2,4:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10528c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f10, float f11) {
            super(1);
            this.f10527b = f10;
            this.f10528c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("heightIn");
            androidx.compose.foundation.g4.a(this.f10527b, n2Var.b(), "min", n2Var).c("max", androidx.compose.ui.unit.i.d(this.f10528c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n303#2,3:157\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10529b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f10) {
            super(1);
            this.f10529b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredHeight");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10529b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n421#2,4:157\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10531c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f10, float f11) {
            super(1);
            this.f10530b = f10;
            this.f10531c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredHeightIn");
            androidx.compose.foundation.g4.a(this.f10530b, n2Var.b(), "min", n2Var).c("max", androidx.compose.ui.unit.i.d(this.f10531c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n335#2,3:157\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10532b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f10) {
            super(1);
            this.f10532b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredSize");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10532b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n363#2,4:157\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10534c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f10, float f11) {
            super(1);
            this.f10533b = f10;
            this.f10534c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredSize");
            androidx.compose.foundation.g4.a(this.f10533b, n2Var.b(), "width", n2Var).c("height", androidx.compose.ui.unit.i.d(this.f10534c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n452#2,6:157\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f10537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f10538e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f10, float f11, float f12, float f13) {
            super(1);
            this.f10535b = f10;
            this.f10536c = f11;
            this.f10537d = f12;
            this.f10538e = f13;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredSizeIn");
            androidx.compose.foundation.g4.a(this.f10537d, androidx.compose.foundation.g4.a(this.f10536c, androidx.compose.foundation.g4.a(this.f10535b, n2Var.b(), "minWidth", n2Var), "minHeight", n2Var), "maxWidth", n2Var).c("maxHeight", androidx.compose.ui.unit.i.d(this.f10538e));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n273#2,3:157\n*E\n"})
    public static final class h extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10539b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f10) {
            super(1);
            this.f10539b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredWidth");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10539b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n398#2,4:157\n*E\n"})
    public static final class i extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10541c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f10, float f11) {
            super(1);
            this.f10540b = f10;
            this.f10541c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("requiredWidthIn");
            androidx.compose.foundation.g4.a(this.f10540b, n2Var.b(), "min", n2Var).c("max", androidx.compose.ui.unit.i.d(this.f10541c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n125#2,3:157\n*E\n"})
    public static final class j extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f10) {
            super(1);
            this.f10542b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("size");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10542b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n155#2,4:157\n*E\n"})
    public static final class k extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10544c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f10, float f11) {
            super(1);
            this.f10543b = f10;
            this.f10544c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("size");
            androidx.compose.foundation.g4.a(this.f10543b, n2Var.b(), "width", n2Var).c("height", androidx.compose.ui.unit.i.d(this.f10544c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n241#2,6:157\n*E\n"})
    public static final class l extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f10547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f10548e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f10, float f11, float f12, float f13) {
            super(1);
            this.f10545b = f10;
            this.f10546c = f11;
            this.f10547d = f12;
            this.f10548e = f13;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("sizeIn");
            androidx.compose.foundation.g4.a(this.f10547d, androidx.compose.foundation.g4.a(this.f10546c, androidx.compose.foundation.g4.a(this.f10545b, n2Var.b(), "minWidth", n2Var), "minHeight", n2Var), "maxWidth", n2Var).c("maxHeight", androidx.compose.ui.unit.i.d(this.f10548e));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n69#2,3:157\n*E\n"})
    public static final class m extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10549b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(float f10) {
            super(1);
            this.f10549b = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("width");
            n2Var.e(androidx.compose.ui.unit.i.d(this.f10549b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,156:1\n190#2,4:157\n*E\n"})
    public static final class n extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f10550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f10551c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(float f10, float f11) {
            super(1);
            this.f10550b = f10;
            this.f10551c = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("widthIn");
            androidx.compose.foundation.g4.a(this.f10550b, n2Var.b(), "min", n2Var).c("max", androidx.compose.ui.unit.i.d(this.f10551c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    static {
        r2.a aVar = r2.f10370f;
        f10517a = aVar.c(1.0f);
        f10518b = aVar.a(1.0f);
        f10519c = aVar.b(1.0f);
        pc.a aVar2 = pc.f10332h;
        e.a aVar3 = androidx.compose.ui.e.f31990a;
        f10520d = aVar2.h(aVar3.m(), false);
        f10521e = aVar2.h(aVar3.u(), false);
        f10522f = aVar2.d(aVar3.q(), false);
        f10523g = aVar2.d(aVar3.w(), false);
        f10524h = aVar2.f(aVar3.i(), false);
        f10525i = aVar2.f(aVar3.C(), false);
    }

    public static androidx.compose.ui.g0 A(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 8) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f13 = androidx.compose.ui.unit.i.f37238e;
        }
        return z(g0Var, f10, f11, f12, f13);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 B(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(f10, 0.0f, f10, 0.0f, true, androidx.compose.ui.platform.l2.e() ? new m(f10) : androidx.compose.ui.platform.l2.b(), 10, null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 C(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(f10, 0.0f, f11, 0.0f, true, androidx.compose.ui.platform.l2.e() ? new n(f10, f11) : androidx.compose.ui.platform.l2.b(), 10, null));
    }

    public static androidx.compose.ui.g0 D(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return C(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 E(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.c cVar, boolean z10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return g0Var.w3((!Intrinsics.g(cVar, aVar.q()) || z10) ? (!Intrinsics.g(cVar, aVar.w()) || z10) ? pc.f10332h.d(cVar, z10) : f10523g : f10522f);
    }

    public static /* synthetic */ androidx.compose.ui.g0 F(androidx.compose.ui.g0 g0Var, e.c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = androidx.compose.ui.e.f31990a.q();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return E(g0Var, cVar, z10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 G(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.e eVar, boolean z10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return g0Var.w3((!Intrinsics.g(eVar, aVar.i()) || z10) ? (!Intrinsics.g(eVar, aVar.C()) || z10) ? pc.f10332h.f(eVar, z10) : f10525i : f10524h);
    }

    public static /* synthetic */ androidx.compose.ui.g0 H(androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = androidx.compose.ui.e.f31990a.i();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return G(g0Var, eVar, z10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 I(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.b bVar, boolean z10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return g0Var.w3((!Intrinsics.g(bVar, aVar.m()) || z10) ? (!Intrinsics.g(bVar, aVar.u()) || z10) ? pc.f10332h.h(bVar, z10) : f10521e : f10520d);
    }

    public static /* synthetic */ androidx.compose.ui.g0 J(androidx.compose.ui.g0 g0Var, e.b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = androidx.compose.ui.e.f31990a.m();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return I(g0Var, bVar, z10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new ga(f10, f11, null));
    }

    public static androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return a(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return g0Var.w3(f10 == 1.0f ? f10518b : r2.f10370f.a(f10));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return c(g0Var, f10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return g0Var.w3(f10 == 1.0f ? f10519c : r2.f10370f.b(f10));
    }

    public static /* synthetic */ androidx.compose.ui.g0 f(androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return e(g0Var, f10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return g0Var.w3(f10 == 1.0f ? f10517a : r2.f10370f.c(f10));
    }

    public static /* synthetic */ androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return g(g0Var, f10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(0.0f, f10, 0.0f, f10, true, androidx.compose.ui.platform.l2.e() ? new a(f10) : androidx.compose.ui.platform.l2.b(), 5, null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(0.0f, f10, 0.0f, f11, true, androidx.compose.ui.platform.l2.e() ? new b(f10, f11) : androidx.compose.ui.platform.l2.b(), 5, null));
    }

    public static androidx.compose.ui.g0 k(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return j(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(0.0f, f10, 0.0f, f10, false, androidx.compose.ui.platform.l2.e() ? new c(f10) : androidx.compose.ui.platform.l2.b(), 5, null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 m(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(0.0f, f10, 0.0f, f11, false, androidx.compose.ui.platform.l2.e() ? new d(f10, f11) : androidx.compose.ui.platform.l2.b(), 5, null));
    }

    public static androidx.compose.ui.g0 n(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return m(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 o(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(f10, f10, f10, f10, false, androidx.compose.ui.platform.l2.e() ? new e(f10) : androidx.compose.ui.platform.l2.b(), null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, long j10) {
        return q(g0Var, androidx.compose.ui.unit.m.p(j10), androidx.compose.ui.unit.m.m(j10));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 q(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(f10, f11, f10, f11, false, androidx.compose.ui.platform.l2.e() ? new f(f10, f11) : androidx.compose.ui.platform.l2.b(), null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 r(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13) {
        return g0Var.w3(new t9(f10, f11, f12, f13, false, androidx.compose.ui.platform.l2.e() ? new g(f10, f11, f12, f13) : androidx.compose.ui.platform.l2.b(), null));
    }

    public static androidx.compose.ui.g0 s(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 8) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f13 = androidx.compose.ui.unit.i.f37238e;
        }
        return r(g0Var, f10, f11, f12, f13);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(f10, 0.0f, f10, 0.0f, false, androidx.compose.ui.platform.l2.e() ? new h(f10) : androidx.compose.ui.platform.l2.b(), 10, null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 u(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(f10, 0.0f, f11, 0.0f, false, androidx.compose.ui.platform.l2.e() ? new i(f10, f11) : androidx.compose.ui.platform.l2.b(), 10, null));
    }

    public static androidx.compose.ui.g0 v(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return u(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 w(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new t9(f10, f10, f10, f10, true, androidx.compose.ui.platform.l2.e() ? new j(f10) : androidx.compose.ui.platform.l2.b(), null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 x(@qd.l androidx.compose.ui.g0 g0Var, long j10) {
        return y(g0Var, androidx.compose.ui.unit.m.p(j10), androidx.compose.ui.unit.m.m(j10));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 y(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(new t9(f10, f11, f10, f11, true, androidx.compose.ui.platform.l2.e() ? new k(f10, f11) : androidx.compose.ui.platform.l2.b(), null));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13) {
        return g0Var.w3(new t9(f10, f11, f12, f13, true, androidx.compose.ui.platform.l2.e() ? new l(f10, f11, f12, f13) : androidx.compose.ui.platform.l2.b(), null));
    }
}