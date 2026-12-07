package androidx.compose.ui.input.pointer;

import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.w;
import androidx.compose.ui.node.f2;
import androidx.compose.ui.node.p2;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import androidx.compose.ui.platform.o1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b&\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010'R*\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010?\u001a\u0004\u0018\u00010<8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/compose/ui/input/pointer/g;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/input/pointer/a0;", "icon", "", "overrideDescendants", "Landroidx/compose/ui/node/s;", "dpTouchBoundsExpansion", "<init>", "(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V", "", "tc", "()V", "uc", "hc", "lc", "mc", "()Landroidx/compose/ui/input/pointer/g;", "kc", "nc", "jc", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "Qb", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "sc", "(I)Z", "ic", "(Landroidx/compose/ui/input/pointer/a0;)V", "p", "Landroidx/compose/ui/node/s;", "oc", "()Landroidx/compose/ui/node/s;", "vc", "(Landroidx/compose/ui/node/s;)V", "value", "q", "Landroidx/compose/ui/input/pointer/a0;", "pc", "()Landroidx/compose/ui/input/pointer/a0;", "wc", "r", "Z", "qc", "()Z", "xc", "(Z)V", "s", "cursorInBoundsOfNode", "Landroidx/compose/ui/input/pointer/c0;", "rc", "()Landroidx/compose/ui/input/pointer/c0;", "pointerIconService", "Landroidx/compose/ui/node/p2;", "u3", "()J", "touchBoundsExpansion", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPointerIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerIcon.kt\nandroidx/compose/ui/input/pointer/HoverIconModifierNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,422:1\n103#2:423\n35#2,5:424\n104#2:429\n1#3:430\n*S KotlinDebug\n*F\n+ 1 PointerIcon.kt\nandroidx/compose/ui/input/pointer/HoverIconModifierNode\n*L\n253#1:423\n253#1:424,5\n253#1:429\n*E\n"})
public abstract class g extends g0.d implements r2, f2, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f33864t = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.node.s f33865p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private a0 f33866q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33867r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f33868s;

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/g;", "it", "", "d", "(Landroidx/compose/ui/input/pointer/g;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<g, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f33869b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f33869b = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Boolean d(g gVar) {
            if (this.f33869b.f108336a == null && gVar.f33868s) {
                this.f33869b.f108336a = gVar;
            } else if (this.f33869b.f108336a != null && gVar.qc() && gVar.f33868s) {
                this.f33869b.f108336a = gVar;
            }
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(g gVar) {
            d(gVar);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/g;", "it", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/input/pointer/g;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<g, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f33870b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.BooleanRef booleanRef) {
            super(1);
            this.f33870b = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(g gVar) {
            if (!gVar.f33868s) {
                return r2.a.EnumC0258a.ContinueTraversal;
            }
            this.f33870b.f108329a = false;
            return r2.a.EnumC0258a.CancelTraversal;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/g;", "it", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/input/pointer/g;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<g, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f33871b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f33871b = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(g gVar) {
            r2.a.EnumC0258a enumC0258a = r2.a.EnumC0258a.ContinueTraversal;
            if (gVar.f33868s) {
                this.f33871b.f108336a = gVar;
                if (gVar.qc()) {
                    return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
                }
            }
            return enumC0258a;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/g;", "it", "", "d", "(Landroidx/compose/ui/input/pointer/g;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<g, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f33872b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f33872b = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Boolean d(g gVar) {
            if (gVar.qc() && gVar.f33868s) {
                this.f33872b.f108336a = gVar;
            }
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(g gVar) {
            d(gVar);
            return Boolean.TRUE;
        }
    }

    public g(@qd.l a0 a0Var, boolean z10, @qd.m androidx.compose.ui.node.s sVar) {
        this.f33865p = sVar;
        this.f33866q = a0Var;
        this.f33867r = z10;
    }

    private final void hc() {
        a0 a0Var;
        g gVarNc = nc();
        if (gVarNc == null || (a0Var = gVarNc.f33866q) == null) {
            a0Var = this.f33866q;
        }
        ic(a0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void jc() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        s2.d(this, new a(objectRef));
        g gVar = (g) objectRef.f108336a;
        if (gVar != null) {
            gVar.hc();
        } else {
            ic(null);
        }
    }

    private final void kc() {
        g gVarMc;
        if (this.f33868s) {
            if (this.f33867r || (gVarMc = mc()) == null) {
                gVarMc = this;
            }
            gVarMc.hc();
        }
    }

    private final void lc() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        if (!this.f33867r) {
            s2.h(this, new b(booleanRef));
        }
        if (booleanRef.f108329a) {
            hc();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final g mc() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        s2.h(this, new c(objectRef));
        return (g) objectRef.f108336a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final g nc() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        s2.d(this, new d(objectRef));
        return (g) objectRef.f108336a;
    }

    private final void tc() {
        this.f33868s = true;
        lc();
    }

    private final void uc() {
        if (this.f33868s) {
            this.f33868s = false;
            if (Lb()) {
                jc();
            }
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        uc();
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l s sVar, @qd.l u uVar, long j10) {
        if (uVar == u.Main) {
            List<f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (sc(listE.get(i10).G())) {
                    int iJ = sVar.j();
                    w.a aVar = w.f33972b;
                    aVar.getClass();
                    if (iJ == w.f33977g) {
                        tc();
                        return;
                    }
                    int iJ2 = sVar.j();
                    aVar.getClass();
                    if (iJ2 == w.f33978h) {
                        uc();
                        return;
                    }
                    return;
                }
            }
        }
    }

    public abstract void ic(@qd.m a0 a0Var);

    @qd.m
    public final androidx.compose.ui.node.s oc() {
        return this.f33865p;
    }

    @qd.l
    public final a0 pc() {
        return this.f33866q;
    }

    public final boolean qc() {
        return this.f33867r;
    }

    @qd.m
    protected final c0 rc() {
        return (c0) androidx.compose.ui.node.i.a(this, o1.x());
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        uc();
    }

    public abstract boolean sc(int i10);

    @Override // androidx.compose.ui.node.f2
    public long u3() {
        androidx.compose.ui.node.s sVar = this.f33865p;
        if (sVar != null) {
            return sVar.m(androidx.compose.ui.node.k.z(this).a());
        }
        p2.f34753b.getClass();
        return p2.f34754c;
    }

    public final void vc(@qd.m androidx.compose.ui.node.s sVar) {
        this.f33865p = sVar;
    }

    public final void wc(@qd.l a0 a0Var) {
        if (Intrinsics.g(this.f33866q, a0Var)) {
            return;
        }
        this.f33866q = a0Var;
        if (this.f33868s) {
            lc();
        }
    }

    public final void xc(boolean z10) {
        if (this.f33867r != z10) {
            this.f33867r = z10;
            if (z10) {
                if (this.f33868s) {
                    hc();
                }
            } else if (this.f33868s) {
                kc();
            }
        }
    }

    public /* synthetic */ g(a0 a0Var, boolean z10, androidx.compose.ui.node.s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : sVar);
    }
}