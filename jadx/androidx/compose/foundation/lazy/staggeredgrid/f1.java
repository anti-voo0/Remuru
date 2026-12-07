package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyStaggeredGridSpan.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "", "", "value", "<init>", "(I)V", "a", "I", "c", "()I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11969c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f11968b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final f1 f11970d = new f1(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final f1 f11971e = new f1(1);

    /* JADX INFO: compiled from: LazyStaggeredGridSpan.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/f1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "FullLine", "Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "a", "()Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "SingleLane", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final f1 a() {
            return f1.f11970d;
        }

        @qd.l
        public final f1 b() {
            return f1.f11971e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private f1(int i10) {
        this.f11972a = i10;
    }

    public final int c() {
        return this.f11972a;
    }
}