package androidx.compose.ui.focus;

import androidx.collection.k3;
import androidx.collection.s2;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusInvalidationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/focus/q;", "", "Landroidx/compose/ui/focus/y;", "focusOwner", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroidx/compose/ui/focus/y;Landroidx/compose/ui/node/z1;)V", "", "c", "()V", "d", "Landroidx/compose/ui/focus/z0;", "node", "g", "(Landroidx/compose/ui/focus/z0;)V", "Landroidx/compose/ui/focus/m;", "f", "(Landroidx/compose/ui/focus/m;)V", "e", "", "b", "()Z", "a", "Landroidx/compose/ui/focus/y;", "Landroidx/compose/ui/node/z1;", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "focusTargetNodes", "focusEventNodes", "Z", "isInvalidationScheduled", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFocusInvalidationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,119:1\n231#2,3:120\n200#2,7:123\n211#2,3:131\n214#2,9:135\n234#2:144\n231#2,3:177\n200#2,7:180\n211#2,3:188\n214#2,9:192\n234#2:201\n1399#3:130\n1270#3:134\n1399#3:187\n1270#3:191\n119#4,9:145\n119#4:168\n55#5:154\n101#6:155\n102#6,8:160\n111#6,7:170\n57#7,4:156\n247#8:169\n*S KotlinDebug\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n*L\n61#1:120,3\n61#1:123,7\n61#1:131,3\n61#1:135,9\n61#1:144\n98#1:177,3\n98#1:180,7\n98#1:188,3\n98#1:192,9\n98#1:201\n61#1:130\n61#1:134\n98#1:187\n98#1:191\n70#1:145,9\n76#1:168\n70#1:154\n69#1:155\n69#1:160,8\n69#1:170,7\n69#1:156,4\n76#1:169\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32111f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y f32112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final z1 f32113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final s2<z0> f32114c = k3.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final s2<m> f32115d = k3.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32116e;

    /* JADX INFO: compiled from: FocusInvalidationManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, q.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        public final void i() {
            ((q) this.receiver).c();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    public q(@qd.l y yVar, @qd.l z1 z1Var) {
        this.f32112a = yVar;
        this.f32113b = z1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        k1 k1VarD0;
        long j10;
        long j11;
        z0 z0VarM = this.f32112a.m();
        long j12 = 255;
        if (z0VarM == null) {
            s2<m> s2Var = this.f32115d;
            Object[] objArr = s2Var.f6033b;
            long[] jArr = s2Var.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j13 = jArr[i10];
                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j13 & j12) < 128) {
                                j11 = j12;
                                ((m) objArr[(i10 << 3) + i12]).e0(w0.Inactive);
                            } else {
                                j11 = j12;
                            }
                            j13 >>= 8;
                            i12++;
                            j12 = j11;
                        }
                        j10 = j12;
                        if (i11 != 8) {
                            break;
                        }
                    } else {
                        j10 = j12;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    j12 = j10;
                }
            }
        } else if (z0VarM.Lb()) {
            if (this.f32114c.e(z0VarM)) {
                z0VarM.wc();
            }
            w0 w0VarK6 = z0VarM.K6();
            if (!z0VarM.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarZ = z0VarM.z();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
            int i13 = 0;
            while (l0VarZ != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 5120) != 0) {
                    while (dVarZ != null) {
                        if ((dVarZ.Eb() & 5120) != 0) {
                            if ((dVarZ.Eb() & 1024) != 0) {
                                i13++;
                            }
                            if ((dVarZ instanceof m) && this.f32115d.e(dVarZ)) {
                                if (i13 <= 1) {
                                    ((m) dVarZ).e0(w0VarK6);
                                } else {
                                    ((m) dVarZ).e0(w0.ActiveParent);
                                }
                                this.f32115d.g0(dVarZ);
                            }
                        }
                        dVarZ = dVarZ.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
            }
            s2<m> s2Var2 = this.f32115d;
            Object[] objArr2 = s2Var2.f6033b;
            long[] jArr2 = s2Var2.f6032a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i14 = 0;
                while (true) {
                    long j14 = jArr2[i14];
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j14 & 255) < 128) {
                                ((m) objArr2[(i14 << 3) + i16]).e0(w0.Inactive);
                            }
                            j14 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 == length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
        }
        d();
        this.f32114c.L();
        this.f32115d.L();
        this.f32116e = false;
    }

    private final void d() {
        if (this.f32112a.m() == null || this.f32112a.B() == w0.Inactive) {
            this.f32112a.g();
        }
    }

    public final boolean b() {
        return this.f32116e;
    }

    public final void e() {
        if (this.f32116e) {
            return;
        }
        this.f32113b.K0(new a(this));
        this.f32116e = true;
    }

    public final void f(@qd.l m mVar) {
        if (this.f32115d.C(mVar)) {
            e();
        }
    }

    public final void g(@qd.l z0 z0Var) {
        if (this.f32114c.C(z0Var)) {
            e();
        }
    }
}