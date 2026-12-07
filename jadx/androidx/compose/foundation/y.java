package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/j5;", "shape", "c", "(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;F)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,214:1\n110#2:215\n110#2:216\n*S KotlinDebug\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n59#1:215\n90#1:216\n*E\n"})
public final class y {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,156:1\n91#2,5:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f16194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.x1 f16195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f16196d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var) {
            super(1);
            this.f16194b = f10;
            this.f16195c = x1Var;
            this.f16196d = j5Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("background");
            n2Var.b().c("alpha", Float.valueOf(this.f16194b));
            n2Var.b().c("brush", this.f16195c);
            n2Var.b().c("shape", this.f16196d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,156:1\n60#2,5:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f16198c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, androidx.compose.ui.graphics.j5 j5Var) {
            super(1);
            this.f16197b = j10;
            this.f16198c = j5Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("background");
            n2Var.e(androidx.compose.ui.graphics.h2.n(this.f16197b));
            n2Var.b().c("color", androidx.compose.ui.graphics.h2.n(this.f16197b));
            n2Var.b().c("shape", this.f16198c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, @qd.l androidx.compose.ui.graphics.j5 j5Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return g0Var.w3(new x(0L, x1Var, f10, j5Var, androidx.compose.ui.platform.l2.e() ? new a(f10, x1Var, j5Var) : androidx.compose.ui.platform.l2.b(), 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j5Var = androidx.compose.ui.graphics.w4.a();
        }
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        return a(g0Var, x1Var, j5Var, f10);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, long j10, @qd.l androidx.compose.ui.graphics.j5 j5Var) {
        return g0Var.w3(new x(j10, null, 1.0f, j5Var, androidx.compose.ui.platform.l2.e() ? new b(j10, j5Var) : androidx.compose.ui.platform.l2.b(), 2, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, long j10, androidx.compose.ui.graphics.j5 j5Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j5Var = androidx.compose.ui.graphics.w4.a();
        }
        return c(g0Var, j10, j5Var);
    }
}