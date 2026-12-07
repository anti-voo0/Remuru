package t8;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.t;
import com.sand.airdroidkid.common.base.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: LocationCoordinateNormalizer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lt8/b;", "", "<init>", "()V", "", "latitude", "longitude", "Lcom/sand/airdroidkid/common/base/t$b;", "coordType", "Lkotlin/Pair;", "a", "(DDLcom/sand/airdroidkid/common/base/t$b;)Lkotlin/Pair;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f118783a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118784b = 0;

    /* JADX INFO: compiled from: LocationCoordinateNormalizer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f118785a;

        static {
            int[] iArr = new int[t.b.values().length];
            try {
                iArr[t.b.COORD_TYPE_WGS84.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.b.COORD_TYPE_GCJ02.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f118785a = iArr;
        }
    }

    private b() {
    }

    @l
    public final Pair<Double, Double> a(double d10, double d11, @l t.b coordType) {
        Intrinsics.p(coordType, "coordType");
        int i10 = a.f118785a[coordType.ordinal()];
        if (i10 == 1) {
            return new Pair<>(Double.valueOf(d10), Double.valueOf(d11));
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        double[] dArrD = u.d(d11, d10);
        return new Pair<>(Double.valueOf(dArrD[1]), Double.valueOf(dArrD[0]));
    }
}