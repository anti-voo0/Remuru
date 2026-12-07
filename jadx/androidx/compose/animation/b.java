package androidx.compose.animation;

import androidx.compose.animation.g2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010)\u001a\u0004\u0018\u00010\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b%\u0010,\"\u0004\b-\u0010\u001cR\u0014\u00100\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010/¨\u00061"}, d2 = {"Landroidx/compose/animation/b;", "Landroidx/compose/animation/g2$a;", "Landroidx/compose/animation/x;", "targetBoundsProviderBeforeConfig", "Landroidx/compose/animation/x2;", "targetData", "Lo0/j;", "currentBounds", "<init>", "(Landroidx/compose/animation/x;Landroidx/compose/animation/x2;Lo0/j;)V", "Landroidx/compose/animation/w1;", "sharedElement", "f", "(Landroidx/compose/animation/w1;)Lo0/j;", "targetBoundsProvider", "Lo0/n;", "lookaheadSize", "Lo0/g;", "topLeft", "structuralOffset", "a", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/x;JJJ)Landroidx/compose/animation/g2$a;", "previousTargetBoundsProvider", "g", "(Landroidx/compose/animation/x;)Landroidx/compose/animation/g2$a;", "bounds", "", "i", "(Lo0/j;)V", "h", "()Landroidx/compose/animation/g2$a;", "b", "Landroidx/compose/animation/x;", "j", "()Landroidx/compose/animation/x;", "l", "(Landroidx/compose/animation/x;)V", "c", "Landroidx/compose/animation/x2;", "e", "()Landroidx/compose/animation/x2;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "()Lo0/j;", "k", "", "()Z", "activeMatchFound", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchFoundConfigPending\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n118#3:605\n35#3,5:606\n119#3:611\n118#3:613\n35#3,5:614\n119#3:619\n1#4:612\n33#5,4:620\n33#5,4:624\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchFoundConfigPending\n*L\n366#1:602\n366#1:603,2\n376#1:605\n376#1:606,5\n376#1:611\n399#1:613\n399#1:614,5\n399#1:619\n424#1:620,4\n429#1:624,4\n*E\n"})
public final class b extends g2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6311e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private x f6312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final x2 f6313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f6314d;

    public b(@qd.m x xVar, @qd.m x2 x2Var, @qd.m o0.j jVar) {
        super(null);
        this.f6312b = xVar;
        this.f6313c = x2Var;
        this.f6314d = y8.g(jVar, null, 2, null);
    }

    private void k(o0.j jVar) {
        this.f6314d.setValue(jVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[PHI: r1
      0x0057: PHI (r1v1 o0.j) = (r1v0 o0.j), (r1v5 o0.j) binds: [B:6:0x0016, B:22:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.animation.g2.a
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g2.a a(@qd.l w1 w1Var, @qd.l x xVar, long j10, long j11, long j12) {
        long j13;
        x1 x1Var;
        x2 x2Var = this.f6313c;
        if (x2Var == null) {
            x2Var = new x2(j10, o0.g.v(j11, j12), j12, null);
        }
        o0.j jVarC = c();
        if (jVarC != null) {
            j13 = j11;
        } else {
            x xVarE = this.f6312b;
            if (xVarE == null) {
                List<x1> listE = w1Var.e();
                int size = listE.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        x1Var = null;
                        break;
                    }
                    x1Var = listE.get(i10);
                    if (w1Var.g().contains(x1Var)) {
                        break;
                    }
                    i10++;
                }
                x1 x1Var2 = x1Var;
                xVarE = x1Var2 != null ? x1Var2.e() : null;
            }
            jVarC = h2.e(w1Var, xVarE);
            if (jVarC == null) {
                j13 = j11;
                jVarC = o0.k.c(j13, j10);
            }
        }
        x2 x2Var2 = x2Var;
        h2.g(x2Var2, j10, j13, j12, true);
        return new a(x2Var2, xVar, jVarC);
    }

    @Override // androidx.compose.animation.g2.a
    public boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.g2.a
    @qd.m
    public o0.j c() {
        return (o0.j) this.f6314d.getValue();
    }

    @Override // androidx.compose.animation.g2.a
    @qd.m
    public x2 e() {
        return this.f6313c;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.m
    public o0.j f(@qd.l w1 w1Var) {
        x1 x1Var;
        o0.j jVarC = c();
        if (jVarC != null) {
            return jVarC;
        }
        if (c() == null) {
            x xVarE = this.f6312b;
            if (xVarE == null) {
                List<x1> listE = w1Var.e();
                int size = listE.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        x1Var = null;
                        break;
                    }
                    x1Var = listE.get(i10);
                    if (w1Var.g().contains(x1Var)) {
                        break;
                    }
                    i10++;
                }
                x1 x1Var2 = x1Var;
                xVarE = x1Var2 != null ? x1Var2.e() : null;
            }
            o0.j jVarE = h2.e(w1Var, xVarE);
            if (jVarE != null) {
                k(jVarE);
            }
        }
        return c();
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a g(@qd.m x xVar) {
        if (this.f6312b == null) {
            this.f6312b = xVar;
        }
        return this;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a h() {
        return j1.f7263b;
    }

    @Override // androidx.compose.animation.g2.a
    public void i(@qd.l o0.j jVar) {
        k(jVar);
    }

    @qd.m
    public final x j() {
        return this.f6312b;
    }

    public final void l(@qd.m x xVar) {
        this.f6312b = xVar;
    }

    public /* synthetic */ b(x xVar, x2 x2Var, o0.j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i10 & 2) != 0 ? null : x2Var, (i10 & 4) != 0 ? null : jVar);
    }
}