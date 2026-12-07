package androidx.compose.ui.graphics.shadow;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DropShadowPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/ui/graphics/shadow/e;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "Landroidx/compose/ui/graphics/shadow/g;", "renderCreator", "<init>", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/g;)V", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "Landroidx/compose/ui/unit/x;", "layoutDirection", "c", "(Landroidx/compose/ui/unit/x;)Z", "h", "Landroidx/compose/ui/graphics/j5;", "i", "Landroidx/compose/ui/graphics/shadow/l;", "j", "Landroidx/compose/ui/graphics/shadow/g;", "k", "F", "Landroidx/compose/ui/unit/x;", "m", "Landroidx/compose/ui/graphics/i2;", "Lo0/n;", "()J", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDropShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowPainter\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,314:1\n120#2,7:315\n*S KotlinDebug\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowPainter\n*L\n79#1:315,7\n*E\n"})
public final class e extends androidx.compose.ui.graphics.painter.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f32914n = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final j5 f32915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final l f32916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final g f32917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f32918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private x f32919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private i2 f32920m;

    public e(@qd.l j5 j5Var, @qd.l l lVar, @qd.l g gVar) {
        this.f32915h = j5Var;
        this.f32916i = lVar;
        this.f32917j = gVar;
        this.f32918k = 1.0f;
        this.f32919l = x.Ltr;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        this.f32918k = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@qd.m i2 i2Var) {
        this.f32920m = i2Var;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean c(@qd.l x xVar) {
        this.f32919l = xVar;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        o0.n.f114514b.getClass();
        return o0.n.f114516d;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        f fVarD = this.f32917j.d(this.f32915h, fVar.e(), fVar.getLayoutDirection(), fVar, this.f32916i);
        float fVa = fVar.va(androidx.compose.ui.unit.k.j(this.f32916i.f()));
        float fVa2 = fVar.va(androidx.compose.ui.unit.k.l(this.f32916i.f()));
        fVar.j5().j().c(fVa, fVa2);
        try {
            fVarD.b(fVar, this.f32920m, fVar.e(), fVarD.j().e(), fVarD.j().d(), RangesKt.H(this.f32918k * fVarD.j().b(), 0.0f, 1.0f), fVarD.j().c());
        } finally {
            fVar.j5().j().c(-fVa, -fVa2);
        }
    }

    public e(@qd.l j5 j5Var, @qd.l l lVar) {
        this(j5Var, lVar, g.f32926a.a());
    }
}