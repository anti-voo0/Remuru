package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextMeasurer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/k4;", "", "", "capacity", "<init>", "(I)V", "Landroidx/compose/ui/text/l4;", "key", "Landroidx/compose/ui/text/m4;", "a", "(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;", "value", "", "b", "(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/m4;)V", "Landroidx/collection/k1;", "Landroidx/compose/ui/text/r;", "Landroidx/collection/k1;", "cache", "Landroidx/compose/ui/text/r;", "singleSizeCacheInput", "c", "Landroidx/compose/ui/text/m4;", "singleSizeCacheResult", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class k4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36811d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final androidx.collection.k1<r, m4> f36812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private r f36813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private m4 f36814c;

    public k4() {
        this(0, 1, null);
    }

    @qd.m
    public final m4 a(@qd.l l4 l4Var) {
        m4 m4Var;
        r rVar = new r(l4Var);
        androidx.collection.k1<r, m4> k1Var = this.f36812a;
        if (k1Var != null) {
            m4Var = (m4) k1Var.get(rVar);
        } else {
            if (!Intrinsics.g(this.f36813b, rVar)) {
                return null;
            }
            m4Var = this.f36814c;
        }
        if (m4Var == null || m4Var.x().m().a()) {
            return null;
        }
        return m4Var;
    }

    public final void b(@qd.l l4 l4Var, @qd.l m4 m4Var) {
        androidx.collection.k1<r, m4> k1Var = this.f36812a;
        if (k1Var != null) {
            k1Var.put(new r(l4Var), m4Var);
        } else {
            this.f36813b = new r(l4Var);
            this.f36814c = m4Var;
        }
    }

    public k4(int i10) {
        this.f36812a = i10 != 1 ? new androidx.collection.k1<>(i10) : null;
    }

    public /* synthetic */ k4(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}