package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/layout/k3;", "", "", "priority", "Landroidx/compose/foundation/lazy/layout/f3;", "request", "<init>", "(ILandroidx/compose/foundation/lazy/layout/f3;)V", "a", "I", "c", "()I", "b", "Landroidx/compose/foundation/lazy/layout/f3;", "d", "()Landroidx/compose/foundation/lazy/layout/f3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class k3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f11544c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11545d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f11546e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f11547f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f3 f11549b;

    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/k3$a;", "", "<init>", "()V", "", "Low", "I", "b", "()I", "High", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return k3.f11547f;
        }

        public final int b() {
            return k3.f11546e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public k3(int i10, @qd.l f3 f3Var) {
        this.f11548a = i10;
        this.f11549b = f3Var;
    }

    public final int c() {
        return this.f11548a;
    }

    @qd.l
    public final f3 d() {
        return this.f11549b;
    }
}