package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.l4;
import androidx.compose.ui.graphics.x1;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R6\u0010*\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00100\u001a\u00020+2\u0006\u0010\r\u001a\u00020+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0005\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00103\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u0010!R*\u00106\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001d\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R.\u0010:\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0016\u001a\u0004\b8\u0010\u0018\"\u0004\b9\u0010\u001aR*\u0010>\u001a\u00020;2\u0006\u0010\r\u001a\u00020;8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0005\u001a\u0004\b<\u0010-\"\u0004\b=\u0010/R*\u0010B\u001a\u00020?2\u0006\u0010\r\u001a\u00020?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0005\u001a\u0004\b@\u0010-\"\u0004\bA\u0010/R*\u0010E\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001d\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010!R*\u0010H\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010\u001d\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010!R*\u0010J\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001d\u001a\u0004\bI\u0010\u001f\"\u0004\b\u001d\u0010!R*\u0010M\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001d\u001a\u0004\bK\u0010\u001f\"\u0004\bL\u0010!R\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010PR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010PR\u0018\u0010V\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010UR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010XR\u001b\u0010_\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010]\u001a\u0004\b7\u0010^R\u0014\u0010a\u001a\u00020W8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010`¨\u0006b"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/vector/l;", "<init>", "()V", "", "I", "J", "Landroidx/compose/ui/graphics/drawscope/f;", "a", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "toString", "()Ljava/lang/String;", "value", "c", "Ljava/lang/String;", "g", "w", "(Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/x1;", "d", "Landroidx/compose/ui/graphics/x1;", "e", "()Landroidx/compose/ui/graphics/x1;", "u", "(Landroidx/compose/ui/graphics/x1;)V", "fill", "", "F", "f", "()F", "v", "(F)V", "fillAlpha", "", "Landroidx/compose/ui/graphics/vector/h;", "Ljava/util/List;", "h", "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "pathData", "Landroidx/compose/ui/graphics/f4;", "i", "()I", "y", "(I)V", "pathFillType", "l", "A", "strokeAlpha", "p", "E", "strokeLineWidth", "j", "k", "z", "stroke", "Landroidx/compose/ui/graphics/n5;", "m", "B", "strokeLineCap", "Landroidx/compose/ui/graphics/o5;", "n", "C", "strokeLineJoin", "o", "D", "strokeLineMiter", "t", "H", "trimPathStart", "r", "trimPathEnd", "s", "G", "trimPathOffset", "", "q", "Z", "isPathDirty", "isStrokeDirty", "isTrimPathDirty", "Landroidx/compose/ui/graphics/drawscope/n;", "Landroidx/compose/ui/graphics/drawscope/n;", "strokeStyle", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/d4;", "path", "renderPath", "_tmpPath", "Landroidx/compose/ui/graphics/l4;", "Lkotlin/Lazy;", "()Landroidx/compose/ui/graphics/l4;", "pathMeasure", "()Landroidx/compose/ui/graphics/d4;", "tmpPath", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/PathComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,659:1\n1#2:660\n*E\n"})
public final class g extends l {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f33135y = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private String f33136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private x1 f33137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f33138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private List<? extends h> f33139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f33140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f33141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f33142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private x1 f33143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f33144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f33145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f33146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f33147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f33148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f33149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f33152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.drawscope.n f33153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final d4 f33154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private d4 f33155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private d4 f33156w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Lazy f33157x;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/l4;", "d", "()Landroidx/compose/ui/graphics/l4;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<l4> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33158b = new a(0);

        a() {
            super(0);
        }

        public final l4 d() {
            return b1.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public l4 invoke() {
            return b1.a();
        }
    }

    public g() {
        super(null);
        this.f33136c = "";
        this.f33138e = 1.0f;
        this.f33139f = s.h();
        this.f33140g = s.c();
        this.f33141h = 1.0f;
        this.f33144k = s.d();
        this.f33145l = s.e();
        this.f33146m = 4.0f;
        this.f33148o = 1.0f;
        this.f33150q = true;
        this.f33151r = true;
        d4 d4VarA = c1.a();
        this.f33154u = d4VarA;
        this.f33155v = d4VarA;
        this.f33157x = LazyKt.b(LazyThreadSafetyMode.NONE, a.f33158b);
    }

    private final void I() {
        k.d(this.f33139f, this.f33154u);
        J();
    }

    private final void J() {
        if (this.f33147n == 0.0f && this.f33148o == 1.0f) {
            this.f33155v = this.f33154u;
            return;
        }
        if (Intrinsics.g(this.f33155v, this.f33154u)) {
            this.f33155v = c1.a();
        } else {
            int iY = this.f33155v.y();
            this.f33155v.rewind();
            this.f33155v.N(iY);
        }
        j().d(this.f33154u, false);
        float length = j().getLength();
        float f10 = this.f33147n;
        float f11 = this.f33149p;
        float f12 = ((f10 + f11) % 1.0f) * length;
        float f13 = ((this.f33148o + f11) % 1.0f) * length;
        if (f12 <= f13) {
            j().b(f12, f13, this.f33155v, true);
            return;
        }
        d4 d4VarQ = q();
        d4VarQ.reset();
        j().b(f12, length, d4VarQ, true);
        d4.z(this.f33155v, d4VarQ, 0L, 2, null);
        d4VarQ.reset();
        j().b(0.0f, f13, d4VarQ, true);
        d4.z(this.f33155v, d4VarQ, 0L, 2, null);
    }

    private final l4 j() {
        return (l4) this.f33157x.getValue();
    }

    private final d4 q() {
        d4 d4Var = this.f33156w;
        if (d4Var != null) {
            return d4Var;
        }
        d4 d4VarA = c1.a();
        this.f33156w = d4VarA;
        return d4VarA;
    }

    public final void A(float f10) {
        this.f33141h = f10;
        c();
    }

    public final void B(int i10) {
        this.f33144k = i10;
        this.f33151r = true;
        c();
    }

    public final void C(int i10) {
        this.f33145l = i10;
        this.f33151r = true;
        c();
    }

    public final void D(float f10) {
        this.f33146m = f10;
        this.f33151r = true;
        c();
    }

    public final void E(float f10) {
        this.f33142i = f10;
        this.f33151r = true;
        c();
    }

    public final void F(float f10) {
        this.f33148o = f10;
        this.f33152s = true;
        c();
    }

    public final void G(float f10) {
        this.f33149p = f10;
        this.f33152s = true;
        c();
    }

    public final void H(float f10) {
        this.f33147n = f10;
        this.f33152s = true;
        c();
    }

    @Override // androidx.compose.ui.graphics.vector.l
    public void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.n nVar;
        if (this.f33150q) {
            I();
        } else if (this.f33152s) {
            J();
        }
        this.f33150q = false;
        this.f33152s = false;
        x1 x1Var = this.f33137d;
        if (x1Var != null) {
            androidx.compose.ui.graphics.drawscope.f.Q4(fVar, this.f33155v, x1Var, this.f33138e, null, null, 0, 56, null);
        }
        x1 x1Var2 = this.f33143j;
        if (x1Var2 != null) {
            androidx.compose.ui.graphics.drawscope.n nVar2 = this.f33153t;
            if (this.f33151r || nVar2 == null) {
                androidx.compose.ui.graphics.drawscope.n nVar3 = new androidx.compose.ui.graphics.drawscope.n(this.f33142i, this.f33146m, this.f33144k, this.f33145l, null, 16, null);
                this.f33153t = nVar3;
                this.f33151r = false;
                nVar = nVar3;
            } else {
                nVar = nVar2;
            }
            androidx.compose.ui.graphics.drawscope.f.Q4(fVar, this.f33155v, x1Var2, this.f33141h, nVar, null, 0, 48, null);
        }
    }

    @qd.m
    public final x1 e() {
        return this.f33137d;
    }

    public final float f() {
        return this.f33138e;
    }

    @qd.l
    public final String g() {
        return this.f33136c;
    }

    @qd.l
    public final List<h> h() {
        return this.f33139f;
    }

    public final int i() {
        return this.f33140g;
    }

    @qd.m
    public final x1 k() {
        return this.f33143j;
    }

    public final float l() {
        return this.f33141h;
    }

    public final int m() {
        return this.f33144k;
    }

    public final int n() {
        return this.f33145l;
    }

    public final float o() {
        return this.f33146m;
    }

    public final float p() {
        return this.f33142i;
    }

    public final float r() {
        return this.f33148o;
    }

    public final float s() {
        return this.f33149p;
    }

    public final float t() {
        return this.f33147n;
    }

    @qd.l
    public String toString() {
        return this.f33154u.toString();
    }

    public final void u(@qd.m x1 x1Var) {
        this.f33137d = x1Var;
        c();
    }

    public final void v(float f10) {
        this.f33138e = f10;
        c();
    }

    public final void w(@qd.l String str) {
        this.f33136c = str;
        c();
    }

    public final void x(@qd.l List<? extends h> list) {
        this.f33139f = list;
        this.f33150q = true;
        c();
    }

    public final void y(int i10) {
        this.f33140g = i10;
        this.f33155v.N(i10);
        c();
    }

    public final void z(@qd.m x1 x1Var) {
        this.f33143j = x1Var;
        c();
    }
}