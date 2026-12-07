package androidx.constraintlayout.compose;

import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010%\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/constraintlayout/compose/x2;", "Landroidx/constraintlayout/core/state/k;", "Landroidx/constraintlayout/compose/SolverState;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "", "value", "", "g", "(Ljava/lang/Object;)I", "Landroidx/constraintlayout/core/widgets/j;", "helperWidget", "T", "(Landroidx/constraintlayout/core/widgets/j;)Ljava/lang/Object;", "p", "Landroidx/compose/ui/unit/e;", "S", "()Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/c;", "q", "J", "W", "()J", "Y", "(J)V", "rootIncomingConstraints", "Landroidx/compose/ui/unit/x;", "r", "Landroidx/compose/ui/unit/x;", "U", "()Landroidx/compose/ui/unit/x;", "X", "(Landroidx/compose/ui/unit/x;)V", "V", "()V", "layoutDirection", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/State\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2303:1\n1#2:2304\n288#3,2:2305\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/State\n*L\n1584#1:2305,2\n*E\n"})
public final class x2 extends androidx.constraintlayout.core.state.k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f38501s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f38502p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38503q = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f38504r = androidx.compose.ui.unit.x.Ltr;

    public x2(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f38502p = eVar;
        G(new androidx.constraintlayout.core.state.d() { // from class: androidx.constraintlayout.compose.w2
            @Override // androidx.constraintlayout.core.state.d
            public final float a(float f10) {
                return x2.R(this.f38490a, f10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(x2 x2Var, float f10) {
        return x2Var.f38502p.a() * f10;
    }

    @Deprecated(message = "Use #isLtr instead")
    public static /* synthetic */ void V() {
    }

    @qd.l
    public final androidx.compose.ui.unit.e S() {
        return this.f38502p;
    }

    @qd.m
    public final Object T(@qd.l androidx.constraintlayout.core.widgets.j jVar) {
        Object next;
        Iterator<T> it = this.f39702d.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.g(((androidx.constraintlayout.core.state.f) ((Map.Entry) next).getValue()).R0(), jVar)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    @qd.l
    public final androidx.compose.ui.unit.x U() {
        return this.f38504r;
    }

    public final long W() {
        return this.f38503q;
    }

    public final void X(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f38504r = xVar;
    }

    public final void Y(long j10) {
        this.f38503q = j10;
    }

    @Override // androidx.constraintlayout.core.state.k
    public int g(@qd.m Object obj) {
        return obj instanceof androidx.compose.ui.unit.i ? this.f38502p.f8(((androidx.compose.ui.unit.i) obj).u()) : super.g(obj);
    }
}