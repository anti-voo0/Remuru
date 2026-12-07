package androidx.compose.ui.platform;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0013*\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\".\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\"\u0014\u0010(\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'\"\u0014\u0010+\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/ui/graphics/v3;", "other", "", "k", "([F[F)V", "", "x", "y", "tmpMatrix", "l", "([FFF[F)V", "m1", "", "row", "m2", "column", "h", "([FI[FI)F", "Landroid/view/View;", "", "f", "(Landroid/view/View;Landroid/view/View;)Z", "Landroidx/compose/ui/contentcapture/o;", "i", "(Landroid/view/View;)Landroidx/compose/ui/contentcapture/o;", "Landroid/content/res/Configuration;", "g", "(Landroid/content/res/Configuration;Landroid/content/res/Configuration;)Z", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/q0;", "a", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "m", "(Lkotlin/jvm/functions/Function1;)V", "platformTextInputServiceInterceptor", "", "b", "J", "ONE_FRAME_120_HERTZ_IN_MILLISECONDS", "c", "I", "maskForNonWindowMetricsChanges", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n+ 2 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,4174:1\n52#2,2:4175\n52#2,2:4177\n52#2,2:4179\n52#2,2:4181\n52#2,2:4183\n52#2,2:4185\n52#2,2:4187\n52#2,2:4189\n52#2,2:4191\n52#2,2:4193\n52#2,2:4195\n52#2,2:4197\n52#2,2:4199\n52#2,2:4201\n52#2,2:4203\n52#2,2:4205\n49#2:4207\n49#2:4208\n49#2:4209\n49#2:4210\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView_androidKt\n*L\n3845#1:4175,2\n3846#1:4177,2\n3847#1:4179,2\n3848#1:4181,2\n3849#1:4183,2\n3850#1:4185,2\n3851#1:4187,2\n3852#1:4189,2\n3853#1:4191,2\n3854#1:4193,2\n3855#1:4195,2\n3856#1:4197,2\n3857#1:4199,2\n3858#1:4201,2\n3859#1:4203,2\n3860#1:4205,2\n3872#1:4207\n3873#1:4208\n3874#1:4209\n3875#1:4210\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static Function1<? super androidx.compose.ui.text.input.q0, ? extends androidx.compose.ui.text.input.q0> f35262a = a.f35265b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f35263b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f35264c = 1342235263;

    /* JADX INFO: compiled from: AndroidComposeView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/input/q0;", "it", "d", "(Landroidx/compose/ui/text/input/q0;)Landroidx/compose/ui/text/input/q0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.text.input.q0, androidx.compose.ui.text.input.q0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35265b = new a(1);

        a() {
            super(1);
        }

        public final androidx.compose.ui.text.input.q0 d(androidx.compose.ui.text.input.q0 q0Var) {
            return q0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public androidx.compose.ui.text.input.q0 invoke(androidx.compose.ui.text.input.q0 q0Var) {
            return q0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(View view, View view2) {
        if (Intrinsics.g(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(Configuration configuration, Configuration configuration2) {
        return (configuration.diff(configuration2) & (-1342235264)) != 0;
    }

    private static final float h(float[] fArr, int i10, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.contentcapture.o i(View view) {
        androidx.compose.ui.platform.coreshims.d.c(view, 1);
        return androidx.compose.ui.platform.coreshims.d.b(view);
    }

    @qd.l
    public static final Function1<androidx.compose.ui.text.input.q0, androidx.compose.ui.text.input.q0> j() {
        return f35262a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(float[] fArr, float[] fArr2) {
        float fH = h(fArr2, 0, fArr, 0);
        float fH2 = h(fArr2, 0, fArr, 1);
        float fH3 = h(fArr2, 0, fArr, 2);
        float fH4 = h(fArr2, 0, fArr, 3);
        float fH5 = h(fArr2, 1, fArr, 0);
        float fH6 = h(fArr2, 1, fArr, 1);
        float fH7 = h(fArr2, 1, fArr, 2);
        float fH8 = h(fArr2, 1, fArr, 3);
        float fH9 = h(fArr2, 2, fArr, 0);
        float fH10 = h(fArr2, 2, fArr, 1);
        float fH11 = h(fArr2, 2, fArr, 2);
        float fH12 = h(fArr2, 2, fArr, 3);
        float fH13 = h(fArr2, 3, fArr, 0);
        float fH14 = h(fArr2, 3, fArr, 1);
        float fH15 = h(fArr2, 3, fArr, 2);
        float fH16 = h(fArr2, 3, fArr, 3);
        fArr[0] = fH;
        fArr[1] = fH2;
        fArr[2] = fH3;
        fArr[3] = fH4;
        fArr[4] = fH5;
        fArr[5] = fH6;
        fArr[6] = fH7;
        fArr[7] = fH8;
        fArr[8] = fH9;
        fArr[9] = fH10;
        fArr[10] = fH11;
        fArr[11] = fH12;
        fArr[12] = fH13;
        fArr[13] = fH14;
        fArr[14] = fH15;
        fArr[15] = fH16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(float[] fArr, float f10, float f11, float[] fArr2) {
        androidx.compose.ui.graphics.v3.m(fArr2);
        androidx.compose.ui.graphics.v3.z(fArr2, f10, f11, 0.0f, 4, null);
        k(fArr, fArr2);
    }

    public static final void m(@qd.l Function1<? super androidx.compose.ui.text.input.q0, ? extends androidx.compose.ui.text.input.q0> function1) {
        f35262a = function1;
    }
}