package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.d0;
import androidx.compose.foundation.lazy.layout.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LazyLayoutKeyIndexMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/y2;", "Landroidx/compose/foundation/lazy/layout/w0;", "Lkotlin/ranges/IntRange;", "nearestRange", "Landroidx/compose/foundation/lazy/layout/d0;", "intervalContent", "<init>", "(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)V", "", "key", "", "h0", "(Ljava/lang/Object;)I", "index", "g0", "(I)Ljava/lang/Object;", "Landroidx/collection/x2;", "a", "Landroidx/collection/x2;", "map", "", "b", "[Ljava/lang/Object;", "keys", "c", "I", "keysStartIndex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutKeyIndexMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n51#2,4:97\n354#3,5:101\n1#4:106\n*S KotlinDebug\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n*L\n65#1:97,4\n92#1:101,5\n*E\n"})
public final class y2 implements w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11719d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.x2<Object> f11720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object[] f11721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11722c;

    public y2(@qd.l IntRange intRange, @qd.l d0<?> d0Var) {
        p<Interval> pVarI = d0Var.I();
        final int iJ = intRange.j();
        if (iJ < 0) {
            androidx.compose.foundation.internal.g.i("negative nearestRange.first");
        }
        final int iMin = Math.min(intRange.l(), pVarI.m() - 1);
        if (iMin < iJ) {
            this.f11720a = androidx.collection.y2.c();
            this.f11721b = new Object[0];
            this.f11722c = 0;
        } else {
            int i10 = (iMin - iJ) + 1;
            this.f11721b = new Object[i10];
            this.f11722c = iJ;
            final androidx.collection.m2 m2Var = new androidx.collection.m2(i10);
            pVarI.b(iJ, iMin, new Function1() { // from class: androidx.compose.foundation.lazy.layout.x2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y2.a(iJ, iMin, m2Var, this, (p.a) obj);
                }
            });
            this.f11720a = m2Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047 A[LOOP:0: B:4:0x0023->B:10:0x0047, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[EDGE_INSN: B:13:0x004a->B:11:0x004a BREAK  A[LOOP:0: B:4:0x0023->B:10:0x0047], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Unit a(int i10, int i11, androidx.collection.m2 m2Var, y2 y2Var, p.a aVar) {
        Object defaultLazyKey;
        Function1<Integer, Object> key = ((d0.a) aVar.c()).getKey();
        int iMax = Math.max(i10, aVar.b());
        int iMin = Math.min(i11, (aVar.a() + aVar.b()) - 1);
        if (iMax <= iMin) {
            while (true) {
                if (key == null) {
                    defaultLazyKey = new DefaultLazyKey(iMax);
                    m2Var.l0(defaultLazyKey, iMax);
                    y2Var.f11721b[iMax - y2Var.f11722c] = defaultLazyKey;
                    if (iMax != iMin) {
                        break;
                    }
                    iMax++;
                } else {
                    defaultLazyKey = key.invoke(Integer.valueOf(iMax - aVar.b()));
                    if (defaultLazyKey == null) {
                    }
                    m2Var.l0(defaultLazyKey, iMax);
                    y2Var.f11721b[iMax - y2Var.f11722c] = defaultLazyKey;
                    if (iMax != iMin) {
                    }
                }
            }
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.w0
    @qd.m
    public Object g0(int i10) {
        Object[] objArr = this.f11721b;
        int i11 = i10 - this.f11722c;
        if (i11 < 0 || i11 >= objArr.length) {
            return null;
        }
        return objArr[i11];
    }

    @Override // androidx.compose.foundation.lazy.layout.w0
    public int h0(@qd.l Object obj) {
        androidx.collection.x2<Object> x2Var = this.f11720a;
        int i10 = x2Var.i(obj);
        if (i10 >= 0) {
            return x2Var.f6283c[i10];
        }
        return -1;
    }
}