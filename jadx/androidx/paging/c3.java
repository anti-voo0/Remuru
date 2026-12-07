package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PagingConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u00142\u00020\u0001:\u0001\fBC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0015"}, d2 = {"Landroidx/paging/c3;", "", "", "pageSize", "prefetchDistance", "", "enablePlaceholders", "initialLoadSize", "maxSize", "jumpThreshold", "<init>", "(IIZIII)V", "a", "I", "b", "c", "Z", "d", "e", "f", "g", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f59816g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f59817h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f59818i = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public final int f59819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public final int f59820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public final boolean f59821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public final int f59822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public final int f59823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    public final int f59824f;

    /* JADX INFO: compiled from: PagingConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/paging/c3$a;", "", "<init>", "()V", "", "MAX_SIZE_UNBOUNDED", "I", "a", "DEFAULT_INITIAL_PAGE_MULTIPLIER", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmOverloads
    public c3(int i10) {
        this(i10, 0, false, 0, 0, 0, 62, null);
    }

    @JvmOverloads
    public c3(int i10, @androidx.annotation.g0(from = 0) int i11) {
        this(i10, i11, false, 0, 0, 0, 60, null);
    }

    @JvmOverloads
    public c3(int i10, @androidx.annotation.g0(from = 0) int i11, boolean z10) {
        this(i10, i11, z10, 0, 0, 0, 56, null);
    }

    @JvmOverloads
    public c3(int i10, @androidx.annotation.g0(from = 0) int i11, boolean z10, @androidx.annotation.g0(from = 1) int i12) {
        this(i10, i11, z10, i12, 0, 0, 48, null);
    }

    @JvmOverloads
    public c3(int i10, @androidx.annotation.g0(from = 0) int i11, boolean z10, @androidx.annotation.g0(from = 1) int i12, @androidx.annotation.g0(from = 2) int i13) {
        this(i10, i11, z10, i12, i13, 0, 32, null);
    }

    @JvmOverloads
    public c3(int i10, @androidx.annotation.g0(from = 0) int i11, boolean z10, @androidx.annotation.g0(from = 1) int i12, @androidx.annotation.g0(from = 2) int i13, int i14) {
        this.f59819a = i10;
        this.f59820b = i11;
        this.f59821c = z10;
        this.f59822d = i12;
        this.f59823e = i13;
        this.f59824f = i14;
        if (!z10 && i11 == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
        if (i13 != Integer.MAX_VALUE && i13 < (i11 * 2) + i10) {
            StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=", i10, ", prefetchDist=", i11, ", maxSize=");
            sbA.append(i13);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i14 != Integer.MIN_VALUE && i14 <= 0) {
            throw new IllegalArgumentException("jumpThreshold must be positive to enable jumps or COUNT_UNDEFINED to disable jumping.");
        }
    }

    public /* synthetic */ c3(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i15 & 2) != 0 ? i10 : i11, (i15 & 4) != 0 ? true : z10, (i15 & 8) != 0 ? i10 * 3 : i12, (i15 & 16) != 0 ? Integer.MAX_VALUE : i13, (i15 & 32) != 0 ? Integer.MIN_VALUE : i14);
    }
}