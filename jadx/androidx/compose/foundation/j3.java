package androidx.compose.foundation;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GestureNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00102\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/j3;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/i3;", "gestureConnection", "<init>", "(Landroidx/compose/foundation/i3;)V", "p", "Landroidx/compose/foundation/i3;", "gc", "()Landroidx/compose/foundation/i3;", "", "v6", "()Ljava/lang/Object;", "traverseKey", "q", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j3 extends g0.d implements androidx.compose.ui.node.r2, androidx.compose.ui.node.j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final a f9677q = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final i3 f9678p;

    /* JADX INFO: compiled from: GestureNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/j3$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j3(@qd.l i3 i3Var) {
        this.f9678p = i3Var;
    }

    @qd.l
    public final i3 gc() {
        return this.f9678p;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return f9677q;
    }
}