package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.h;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/q9;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "a", "b", "Landroidx/compose/foundation/layout/q9$a;", "Landroidx/compose/foundation/layout/q9$b;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class q9 extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f10353p = g0.d.f32173o;

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/layout/q9$a;", "Landroidx/compose/foundation/layout/q9;", "Landroidx/compose/foundation/layout/i;", "block", "<init>", "(Landroidx/compose/foundation/layout/i;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "q", "Landroidx/compose/foundation/layout/i;", "gc", "()Landroidx/compose/foundation/layout/i;", "hc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a extends q9 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f10354r = 8;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.l
        private i f10355q;

        public a(@qd.l i iVar) {
            this.f10355q = iVar;
        }

        @Override // androidx.compose.foundation.layout.q9, androidx.compose.ui.node.c2
        @qd.l
        public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
            b9 b9Var = obj instanceof b9 ? (b9) obj : null;
            if (b9Var == null) {
                b9Var = new b9(0.0f, false, null, null, 15, null);
            }
            a2.b bVar = a2.f9734a;
            h.a aVar = new h.a(this.f10355q);
            bVar.getClass();
            b9Var.k(new a2.a(aVar));
            return b9Var;
        }

        @qd.l
        public final i gc() {
            return this.f10355q;
        }

        public final void hc(@qd.l i iVar) {
            this.f10355q = iVar;
        }
    }

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/layout/q9$b;", "Landroidx/compose/foundation/layout/q9;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "<init>", "(Landroidx/compose/ui/layout/a;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "q", "Landroidx/compose/ui/layout/a;", "gc", "()Landroidx/compose/ui/layout/a;", "hc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class b extends q9 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f10356r = 8;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.l
        private androidx.compose.ui.layout.a f10357q;

        public b(@qd.l androidx.compose.ui.layout.a aVar) {
            this.f10357q = aVar;
        }

        @Override // androidx.compose.foundation.layout.q9, androidx.compose.ui.node.c2
        @qd.l
        public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
            b9 b9Var = obj instanceof b9 ? (b9) obj : null;
            if (b9Var == null) {
                b9Var = new b9(0.0f, false, null, null, 15, null);
            }
            a2.b bVar = a2.f9734a;
            h.b bVar2 = new h.b(this.f10357q);
            bVar.getClass();
            b9Var.k(new a2.a(bVar2));
            return b9Var;
        }

        @qd.l
        public final androidx.compose.ui.layout.a gc() {
            return this.f10357q;
        }

        public final void hc(@qd.l androidx.compose.ui.layout.a aVar) {
            this.f10357q = aVar;
        }
    }

    private q9() {
    }

    @Override // androidx.compose.ui.node.c2
    @qd.m
    public abstract Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj);

    public q9(DefaultConstructorMarker defaultConstructorMarker) {
    }
}