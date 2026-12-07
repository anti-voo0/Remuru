package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: PagerScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0082\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u000b\"\u0014\u0010\r\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\u000e"}, d2 = {"Lkotlin/Function0;", "", "generateMsg", "", "b", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/pager/o1;", "", "a", "(Landroidx/compose/foundation/pager/o1;)J", "", "I", "NearestItemsSlidingWindowSize", "NearestItemsExtraItemCount", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f12363a = 30;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12364b = 100;

    public static final long a(@qd.l o1 o1Var) {
        return MathKt.N0(o1Var.M() * o1Var.f0()) + (((long) o1Var.L()) * ((long) o1Var.f0()));
    }

    private static final void b(Function0<String> function0) {
    }
}