package androidx.compose.foundation.gestures;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\b\u0001\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/gestures/o4;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "", "enabled", "<init>", "(Z)V", "", "hc", "", "p", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "value", "q", "Z", "gc", "()Z", "r", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o4 extends g0.d implements androidx.compose.ui.node.r2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final a f8954r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f8955s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final Object f8956p = f8954r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8957q;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/o4$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public o4(boolean z10) {
        this.f8957q = z10;
    }

    public final boolean gc() {
        return this.f8957q;
    }

    public final void hc(boolean z10) {
        this.f8957q = z10;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return this.f8956p;
    }
}