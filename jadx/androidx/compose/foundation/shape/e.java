package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.p3;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CornerBasedShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000f\b'\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"¨\u0006'"}, d2 = {"Landroidx/compose/foundation/shape/e;", "Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/ui/graphics/p3;", "Landroidx/compose/foundation/shape/f;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)V", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "", "f", "(JFFFFLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "d", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;", "", "other", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "all", "c", "(Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "j", "()Landroidx/compose/foundation/shape/f;", "i", "g", "e", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCornerBasedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerBasedShape.kt\nandroidx/compose/foundation/shape/CornerBasedShape\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,123:1\n97#2,4:124\n*S KotlinDebug\n*F\n+ 1 CornerBasedShape.kt\nandroidx/compose/foundation/shape/CornerBasedShape\n*L\n63#1:124,4\n*E\n"})
public abstract class e implements j5, p3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12851f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f12852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final f f12853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final f f12854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final f f12855e;

    public e(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        this.f12852b = fVar;
        this.f12853c = fVar2;
        this.f12854d = fVar3;
        this.f12855e = fVar4;
    }

    public static /* synthetic */ e e(e eVar, f fVar, f fVar2, f fVar3, f fVar4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            fVar = eVar.f12852b;
        }
        if ((i10 & 2) != 0) {
            fVar2 = eVar.f12853c;
        }
        if ((i10 & 4) != 0) {
            fVar3 = eVar.f12854d;
        }
        if ((i10 & 8) != 0) {
            fVar4 = eVar.f12855e;
        }
        return eVar.d(fVar, fVar2, fVar3, fVar4);
    }

    @Override // androidx.compose.ui.graphics.j5
    @qd.l
    public final y3 a(long j10, @qd.l x xVar, @qd.l androidx.compose.ui.unit.e eVar) {
        float fA = this.f12852b.a(j10, eVar);
        float fA2 = this.f12853c.a(j10, eVar);
        float fA3 = this.f12854d.a(j10, eVar);
        float fA4 = this.f12855e.a(j10, eVar);
        float fQ = o0.n.q(j10);
        float f10 = fA + fA4;
        if (f10 > fQ) {
            float f11 = fQ / f10;
            fA *= f11;
            fA4 *= f11;
        }
        float f12 = fA2 + fA3;
        if (f12 > fQ) {
            float f13 = fQ / f12;
            fA2 *= f13;
            fA3 *= f13;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            androidx.compose.foundation.internal.g.g("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!");
        }
        return f(j10, fA, fA2, fA3, fA4, xVar);
    }

    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        return null;
    }

    @qd.l
    public final e c(@qd.l f fVar) {
        return d(fVar, fVar, fVar, fVar);
    }

    @qd.l
    public abstract e d(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4);

    @qd.l
    public abstract y3 f(long j10, float f10, float f11, float f12, float f13, @qd.l x xVar);

    @qd.l
    public final f g() {
        return this.f12854d;
    }

    @qd.l
    public final f h() {
        return this.f12855e;
    }

    @qd.l
    public final f i() {
        return this.f12853c;
    }

    @qd.l
    public final f j() {
        return this.f12852b;
    }
}