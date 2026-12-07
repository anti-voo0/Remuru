package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aa\u0010\u000b\u001a\u00020\t*\u00020\u00002K\u0010\n\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0001H\u0080\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001e\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082\b¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012\"\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/k;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "itemIndex", "", "itemKey", "mainAxisSize", "", "action", "b", "(Landroidx/compose/foundation/lazy/layout/k;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function0;", "", "generateMsg", "a", "(Lkotlin/jvm/functions/Function0;)V", "I", "InvalidItemSize", "InvalidIndex", "c", "UnsetItemCount", "", "d", "Z", "DebugEnabled", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f11501a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11502b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f11503c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f11504d = false;

    private static final void a(Function0<String> function0) {
    }

    public static final void b(@qd.l k kVar, @qd.l Function3<? super Integer, Object, ? super Integer, Unit> function3) {
        int iJ = kVar.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            function3.r(Integer.valueOf(kVar.i(i10)), kVar.o(i10), Integer.valueOf(kVar.e(i10)));
        }
    }
}