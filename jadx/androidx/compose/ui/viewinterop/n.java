package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.node.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidViewHolder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0013\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015*(\b\u0002\u0010\u0019\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00030\u00172\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00030\u0017*<\b\u0002\u0010\u001b\"\u0010\u0012\u0006\u0012\u0004\u0018\u0001`\u001a\u0012\u0004\u0012\u00020\u00030\u00172$\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017j\u0004\u0018\u0001`\u001a\u0012\u0004\u0012\u00020\u00030\u0017¨\u0006\u001c"}, d2 = {"Landroid/view/View;", "Landroidx/compose/ui/node/l0;", "layoutNode", "", "f", "(Landroid/view/View;Landroidx/compose/ui/node/l0;)V", "", "", "g", "(I)F", "h", "(F)F", "type", "Landroidx/compose/ui/input/nestedscroll/g;", "i", "(I)I", "a", "I", "Unmeasured", "androidx/compose/ui/viewinterop/n$a", "b", "Landroidx/compose/ui/viewinterop/n$a;", "NoOpScrollConnection", "Lkotlin/Function1;", "Lo0/j;", "BringIntoViewRequester", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "OnRequesterReady", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,783:1\n65#2:784\n69#2:791\n60#3:785\n70#3:792\n23#4,5:786\n23#4,5:793\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt\n*L\n710#1:784\n711#1:791\n710#1:785\n711#1:792\n710#1:786,5\n711#1:793,5\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f37356a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final a f37357b = new a();

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/viewinterop/n$a", "Landroidx/compose/ui/input/nestedscroll/a;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {
        a() {
        }
    }

    public static final float c(int i10) {
        return i10 * (-1);
    }

    public static final float d(float f10) {
        return f10 * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(View view, l0 l0Var) {
        long jH = k0.h(l0Var.X());
        int iRound = Math.round(Float.intBitsToFloat((int) (jH >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jH & 4294967295L)));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    private static final float g(int i10) {
        return i10 * (-1);
    }

    private static final float h(float f10) {
        return f10 * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(int i10) {
        if (i10 == 0) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            return androidx.compose.ui.input.nestedscroll.g.e();
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        return androidx.compose.ui.input.nestedscroll.g.d();
    }
}