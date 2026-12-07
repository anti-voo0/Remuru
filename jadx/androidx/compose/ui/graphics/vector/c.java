package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.f1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0006*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00103\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u00107\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u00106R6\u0010>\u001a\b\u0012\u0004\u0012\u000209082\f\u0010.\u001a\b\u0012\u0004\u0012\u000209088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010+\u001a\u0004\b4\u0010;\"\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00100R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR0\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010E8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\b*\u0010JR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010GR*\u0010R\u001a\u00020\"2\u0006\u0010.\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\b:\u0010$\"\u0004\bP\u0010QR*\u0010Y\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bL\u0010V\"\u0004\bW\u0010XR*\u0010[\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010U\u001a\u0004\bB\u0010V\"\u0004\bZ\u0010XR*\u0010^\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010U\u001a\u0004\bF\u0010V\"\u0004\b]\u0010XR*\u0010a\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010U\u001a\u0004\bN\u0010V\"\u0004\b`\u0010XR*\u0010c\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010U\u001a\u0004\bT\u0010V\"\u0004\bU\u0010XR*\u0010e\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010U\u001a\u0004\b\\\u0010V\"\u0004\bd\u0010XR*\u0010g\u001a\u00020S2\u0006\u0010.\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010U\u001a\u0004\b_\u0010V\"\u0004\bf\u0010XR\u0016\u0010h\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00100R\u0014\u0010i\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u00102R\u0011\u0010k\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b?\u0010j¨\u0006l"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "Landroidx/compose/ui/graphics/vector/l;", "<init>", "()V", "Landroidx/compose/ui/graphics/x1;", "brush", "", "u", "(Landroidx/compose/ui/graphics/x1;)V", "Landroidx/compose/ui/graphics/h2;", "color", "v", "(J)V", "node", "w", "(Landroidx/compose/ui/graphics/vector/l;)V", "t", "I", "J", "", "index", "instance", "r", "(ILandroidx/compose/ui/graphics/vector/l;)V", "from", "to", "count", "x", "(III)V", "y", "(II)V", "Landroidx/compose/ui/graphics/drawscope/f;", "a", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/v3;", "c", "[F", "groupMatrix", "", "d", "Ljava/util/List;", "children", "", "value", "e", "Z", "s", "()Z", "isTintable", "f", "n", "()J", "tintColor", "", "Landroidx/compose/ui/graphics/vector/h;", "g", "()Ljava/util/List;", "z", "(Ljava/util/List;)V", "clipPathData", "h", "isClipPathDirty", "Landroidx/compose/ui/graphics/d4;", "i", "Landroidx/compose/ui/graphics/d4;", "clipPath", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "invalidateListener", "k", "wrappedListener", "l", "Ljava/lang/String;", "A", "(Ljava/lang/String;)V", "name", "", "m", "F", "()F", "D", "(F)V", "rotation", "B", "pivotX", "o", "C", "pivotY", "p", "E", "scaleX", "q", "scaleY", "G", "translationX", "H", "translationY", "isMatrixDirty", "willClipPath", "()I", "numChildren", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,659:1\n635#2:660\n640#2:661\n249#3,8:662\n257#3:671\n259#3,4:677\n1#4:670\n35#5,5:672\n35#5,5:681\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n*L\n423#1:660\n424#1:661\n622#1:662,8\n622#1:671\n622#1:677,4\n629#1:672,5\n635#1:681,5\n*E\n"})
public final class c extends l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f33037u = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private float[] f33038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<l> f33039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private List<? extends h> f33042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private d4 f33044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Function1<? super l, Unit> f33045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Function1<l, Unit> f33046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private String f33047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f33048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f33049n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f33050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f33051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f33052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f33053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33055t;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/l;", "node", "", "d", "(Landroidx/compose/ui/graphics/vector/l;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<l, Unit> {
        a() {
            super(1);
        }

        public final void d(l lVar) {
            c.this.w(lVar);
            Function1<l, Unit> function1B = c.this.b();
            if (function1B != null) {
                function1B.invoke(lVar);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l lVar) {
            d(lVar);
            return Unit.f107790a;
        }
    }

    public c() {
        super(null);
        this.f33039d = new ArrayList();
        this.f33040e = true;
        h2.f32494b.getClass();
        this.f33041f = h2.k();
        this.f33042g = s.h();
        this.f33043h = true;
        this.f33046k = new a();
        this.f33047l = "";
        this.f33051p = 1.0f;
        this.f33052q = 1.0f;
        this.f33055t = true;
    }

    private final void I() {
        if (q()) {
            d4 d4VarA = this.f33044i;
            if (d4VarA == null) {
                d4VarA = c1.a();
                this.f33044i = d4VarA;
            }
            k.d(this.f33042g, d4VarA);
        }
    }

    private final void J() {
        float[] fArrC = this.f33038c;
        if (fArrC == null) {
            fArrC = v3.c(null, 1, null);
            this.f33038c = fArrC;
        } else {
            v3.m(fArrC);
        }
        float[] fArr = fArrC;
        v3.z(fArr, this.f33049n + this.f33053r, this.f33050o + this.f33054s, 0.0f, 4, null);
        v3.r(fArr, this.f33048m);
        v3.s(fArr, this.f33051p, this.f33052q, 1.0f);
        v3.z(fArr, -this.f33049n, -this.f33050o, 0.0f, 4, null);
    }

    private final boolean q() {
        return !this.f33042g.isEmpty();
    }

    private final void t() {
        this.f33040e = false;
        h2.f32494b.getClass();
        this.f33041f = h2.k();
    }

    private final void u(x1 x1Var) {
        if (this.f33040e && x1Var != null) {
            if (x1Var instanceof l5) {
                v(((l5) x1Var).d());
            } else {
                t();
            }
        }
    }

    private final void v(long j10) {
        if (this.f33040e && j10 != 16) {
            long j11 = this.f33041f;
            if (j11 == 16) {
                this.f33041f = j10;
            } else {
                if (s.i(j11, j10)) {
                    return;
                }
                t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(l lVar) {
        if (lVar instanceof g) {
            g gVar = (g) lVar;
            u(gVar.e());
            u(gVar.k());
        } else if (lVar instanceof c) {
            c cVar = (c) lVar;
            if (cVar.f33040e && this.f33040e) {
                v(cVar.f33041f);
            } else {
                t();
            }
        }
    }

    public final void A(@qd.l String str) {
        this.f33047l = str;
        c();
    }

    public final void B(float f10) {
        this.f33049n = f10;
        this.f33055t = true;
        c();
    }

    public final void C(float f10) {
        this.f33050o = f10;
        this.f33055t = true;
        c();
    }

    public final void D(float f10) {
        this.f33048m = f10;
        this.f33055t = true;
        c();
    }

    public final void E(float f10) {
        this.f33051p = f10;
        this.f33055t = true;
        c();
    }

    public final void F(float f10) {
        this.f33052q = f10;
        this.f33055t = true;
        c();
    }

    public final void G(float f10) {
        this.f33053r = f10;
        this.f33055t = true;
        c();
    }

    public final void H(float f10) {
        this.f33054s = f10;
        this.f33055t = true;
        c();
    }

    @Override // androidx.compose.ui.graphics.vector.l
    public void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        if (this.f33055t) {
            J();
            this.f33055t = false;
        }
        if (this.f33043h) {
            I();
            this.f33043h = false;
        }
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            float[] fArr = this.f33038c;
            if (fArr != null) {
                jVarJ.a(v3.a(fArr).A());
            }
            d4 d4Var = this.f33044i;
            if (q() && d4Var != null) {
                androidx.compose.ui.graphics.drawscope.j.k(jVarJ, d4Var, 0, 2, null);
            }
            List<l> list = this.f33039d;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).a(fVar);
            }
            f1.a(dVarJ5, jE);
        } catch (Throwable th) {
            f1.a(dVarJ5, jE);
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.vector.l
    @qd.m
    public Function1<l, Unit> b() {
        return this.f33045j;
    }

    @Override // androidx.compose.ui.graphics.vector.l
    public void d(@qd.m Function1<? super l, Unit> function1) {
        this.f33045j = function1;
    }

    @qd.l
    public final List<h> f() {
        return this.f33042g;
    }

    @qd.l
    public final String g() {
        return this.f33047l;
    }

    public final int h() {
        return this.f33039d.size();
    }

    public final float i() {
        return this.f33049n;
    }

    public final float j() {
        return this.f33050o;
    }

    public final float k() {
        return this.f33048m;
    }

    public final float l() {
        return this.f33051p;
    }

    public final float m() {
        return this.f33052q;
    }

    public final long n() {
        return this.f33041f;
    }

    public final float o() {
        return this.f33053r;
    }

    public final float p() {
        return this.f33054s;
    }

    public final void r(int i10, @qd.l l lVar) {
        if (i10 < this.f33039d.size()) {
            this.f33039d.set(i10, lVar);
        } else {
            this.f33039d.add(lVar);
        }
        w(lVar);
        lVar.d(this.f33046k);
        c();
    }

    public final boolean s() {
        return this.f33040e;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f33047l);
        List<l> list = this.f33039d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = list.get(i10);
            sb2.append("\t");
            sb2.append(lVar.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public final void x(int i10, int i11, int i12) {
        int i13 = 0;
        if (i10 > i11) {
            while (i13 < i12) {
                l lVar = this.f33039d.get(i10);
                this.f33039d.remove(i10);
                this.f33039d.add(i11, lVar);
                i11++;
                i13++;
            }
        } else {
            while (i13 < i12) {
                l lVar2 = this.f33039d.get(i10);
                this.f33039d.remove(i10);
                this.f33039d.add(i11 - 1, lVar2);
                i13++;
            }
        }
        c();
    }

    public final void y(int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (i10 < this.f33039d.size()) {
                this.f33039d.get(i10).d(null);
                this.f33039d.remove(i10);
            }
        }
        c();
    }

    public final void z(@qd.l List<? extends h> list) {
        this.f33042g = list;
        this.f33043h = true;
        c();
    }
}