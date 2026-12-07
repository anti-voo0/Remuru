package androidx.compose.ui.viewinterop;

import androidx.compose.ui.focus.v0;
import androidx.compose.ui.focus.z0;
import androidx.compose.ui.layout.r2;
import androidx.compose.ui.layout.s2;
import androidx.compose.ui.node.s1;
import androidx.compose.ui.node.t1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/viewinterop/v;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/h;", "<init>", "()V", "Landroidx/compose/ui/focus/v0;", "previousState", "currentState", "", "sc", "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V", "Landroidx/compose/ui/layout/r2;", "tc", "()Landroidx/compose/ui/layout/r2;", "X7", "Landroidx/compose/ui/focus/z0;", "s", "Landroidx/compose/ui/focus/z0;", "focusTargetNode", "Landroidx/compose/ui/layout/r2$a;", "t", "Landroidx/compose/ui/layout/r2$a;", "pinnedHandle", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v extends androidx.compose.ui.node.m implements s1, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final z0 f37405s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private r2.a f37406t;

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function2<v0, v0, Unit> {
        a(Object obj) {
            super(2, obj, v.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        public final void i(v0 v0Var, v0 v0Var2) {
            ((v) this.receiver).sc(v0Var, v0Var2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(v0 v0Var, v0 v0Var2) {
            i(v0Var, v0Var2);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<r2> f37407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v f37408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef<r2> objectRef, v vVar) {
            super(0);
            this.f37407b = objectRef;
            this.f37408c = vVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
        public final void d() {
            this.f37407b.f108336a = androidx.compose.ui.node.i.a(this.f37408c, s2.a());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public v() {
        z0 z0Var = new z0(0, true, new a(this), null, 9, null);
        gc(z0Var);
        this.f37405s = z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sc(v0 v0Var, v0 v0Var2) {
        boolean zA;
        if (Lb() && (zA = v0Var2.a()) != v0Var.a()) {
            if (zA) {
                r2 r2VarTc = tc();
                this.f37406t = r2VarTc != null ? r2VarTc.a() : null;
            } else {
                r2.a aVar = this.f37406t;
                if (aVar != null) {
                    aVar.release();
                }
                this.f37406t = null;
            }
        }
    }

    private final r2 tc() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        t1.a(this, new b(objectRef, this));
        return (r2) objectRef.f108336a;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        r2 r2VarTc = tc();
        if (this.f37405s.K6().a()) {
            r2.a aVar = this.f37406t;
            if (aVar != null) {
                aVar.release();
            }
            this.f37406t = r2VarTc != null ? r2VarTc.a() : null;
        }
    }
}