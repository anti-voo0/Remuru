package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DelegatingNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u001f\u0010\u001aJ$\u0010\"\u001a\u00020\u00072\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070 H\u0080\b¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0010¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0007H\u0010¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0007H\u0010¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0007H\u0010¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0010¢\u0006\u0004\b(\u0010\u0003R \u0010.\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010\u0003\u001a\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u001d¨\u00065"}, d2 = {"Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "", "delegateKindSet", "delegateNode", "", "qc", "(ILandroidx/compose/ui/g0$d;)V", "newKindSet", "", "recalculateOwner", "pc", "(IZ)V", "Landroidx/compose/ui/node/m1;", "coordinator", "fc", "(Landroidx/compose/ui/node/m1;)V", "Landroidx/compose/ui/node/j;", "T", "delegatableNode", "hc", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;", "instance", "oc", "(Landroidx/compose/ui/node/j;)V", "owner", "Wb", "(Landroidx/compose/ui/g0$d;)V", "gc", "nc", "Lkotlin/Function1;", "block", "ic", "(Lkotlin/jvm/functions/Function1;)V", "Nb", "Tb", "Ub", "Ob", "Sb", "p", "I", "kc", "()I", "lc", "selfKindSet", "q", "Landroidx/compose/ui/g0$d;", "jc", "()Landroidx/compose/ui/g0$d;", "mc", "delegate", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDelegatingNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n1#1,279:1\n240#1,6:280\n240#1,6:286\n240#1,6:306\n240#1,6:312\n240#1,6:318\n240#1,6:324\n240#1,6:330\n57#2,4:292\n57#2,4:302\n83#3:296\n83#3:298\n83#3:300\n64#4:297\n64#4:299\n64#4:301\n*S KotlinDebug\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n44#1:280,6\n61#1:286,6\n249#1:306,6\n260#1:312,6\n266#1:318,6\n270#1:324,6\n276#1:330,6\n90#1:292,4\n187#1:302,4\n112#1:296\n168#1:298\n182#1:300\n112#1:297\n168#1:299\n182#1:301\n*E\n"})
public abstract class m extends g0.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f34682r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f34683p = p1.g(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private g0.d f34684q;

    public static /* synthetic */ void lc() {
    }

    private final void pc(int i10, boolean z10) {
        g0.d dVarZb;
        int iEb = Eb();
        ac(i10);
        if (iEb != i10) {
            if (z() == this) {
                Vb(i10);
            }
            if (Lb()) {
                g0.d dVarZ = z();
                g0.d dVarHb = this;
                while (dVarHb != null) {
                    i10 |= dVarHb.Eb();
                    dVarHb.ac(i10);
                    if (dVarHb == dVarZ) {
                        break;
                    } else {
                        dVarHb = dVarHb.Hb();
                    }
                }
                if (z10 && dVarHb == dVarZ) {
                    i10 = p1.h(dVarZ);
                    dVarZ.ac(i10);
                }
                int iYb = i10 | ((dVarHb == null || (dVarZb = dVarHb.zb()) == null) ? 0 : dVarZb.yb());
                while (dVarHb != null) {
                    iYb |= dVarHb.Eb();
                    dVarHb.Vb(iYb);
                    dVarHb = dVarHb.Hb();
                }
            }
        }
    }

    private final void qc(int i10, g0.d dVar) {
        int iEb = Eb();
        if ((i10 & 2) == 0 || (iEb & 2) == 0 || (this instanceof g0)) {
            return;
        }
        u0.a.i("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + dVar);
    }

    @Override // androidx.compose.ui.g0.d
    public void Nb() {
        super.Nb();
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.fc(Ab());
            if (!dVarZb.Lb()) {
                dVarZb.Nb();
            }
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Ob() {
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Ob();
        }
        super.Ob();
    }

    @Override // androidx.compose.ui.g0.d
    public void Sb() {
        super.Sb();
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Sb();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Tb() {
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Tb();
        }
        super.Tb();
    }

    @Override // androidx.compose.ui.g0.d
    public void Ub() {
        super.Ub();
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Ub();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Wb(@qd.l g0.d dVar) {
        super.Wb(dVar);
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Wb(dVar);
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void fc(@qd.m m1 m1Var) {
        super.fc(m1Var);
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.fc(m1Var);
        }
    }

    @qd.l
    protected final <T extends j> T gc(@qd.l T t10) {
        g0.d dVarZ = t10.z();
        if (dVarZ != t10) {
            g0.d dVar = t10 instanceof g0.d ? (g0.d) t10 : null;
            g0.d dVarHb = dVar != null ? dVar.Hb() : null;
            if (dVarZ != z() || !Intrinsics.g(dVarHb, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
        } else {
            if (dVarZ.Lb()) {
                u0.a.i("Cannot delegate to an already attached node");
            }
            dVarZ.Wb(z());
            int iEb = Eb();
            int iH = p1.h(dVarZ);
            dVarZ.ac(iH);
            qc(iH, dVarZ);
            dVarZ.Xb(this.f34684q);
            this.f34684q = dVarZ;
            dVarZ.cc(this);
            pc(Eb() | iH, false);
            if (Lb()) {
                if ((iH & 2) == 0 || (iEb & 2) != 0) {
                    fc(Ab());
                } else {
                    k1 k1VarD0 = k.z(this).D0();
                    z().fc(null);
                    k1VarD0.K();
                }
                dVarZ.Nb();
                dVarZ.Tb();
                p1.a(dVarZ);
            }
        }
        return t10;
    }

    @qd.l
    public final <T extends j> T hc(@qd.l T t10) {
        gc(t10);
        return t10;
    }

    public final void ic(@qd.l Function1<? super g0.d, Unit> function1) {
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            function1.invoke(dVarZb);
        }
    }

    @qd.m
    public final g0.d jc() {
        return this.f34684q;
    }

    public final int kc() {
        return this.f34683p;
    }

    public final void mc(@qd.m g0.d dVar) {
        this.f34684q = dVar;
    }

    protected final void nc(@qd.l j jVar) {
        g0.d dVar = null;
        for (g0.d dVarZb = this.f34684q; dVarZb != null; dVarZb = dVarZb.zb()) {
            if (dVarZb == jVar) {
                if (dVarZb.Lb()) {
                    p1.d(dVarZb);
                    dVarZb.Ub();
                    dVarZb.Ob();
                }
                dVarZb.Wb(dVarZb);
                dVarZb.Vb(0);
                if (dVar == null) {
                    this.f34684q = dVarZb.zb();
                } else {
                    dVar.Xb(dVarZb.zb());
                }
                dVarZb.Xb(null);
                dVarZb.cc(null);
                int iEb = Eb();
                int iH = p1.h(this);
                pc(iH, true);
                if (Lb() && (iEb & 2) != 0 && (iH & 2) == 0) {
                    k1 k1VarD0 = k.z(this).D0();
                    z().fc(null);
                    k1VarD0.K();
                    return;
                }
                return;
            }
            dVar = dVarZb;
        }
        throw new IllegalStateException(("Could not find delegate: " + jVar).toString());
    }

    public final void oc(@qd.l j jVar) {
        nc(jVar);
    }
}