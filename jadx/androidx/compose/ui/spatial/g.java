package androidx.compose.ui.spatial;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.node.t;
import androidx.compose.ui.node.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RectListDebugger.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/spatial/g;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "", "Pb", "Qb", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroid/graphics/Paint;", "p", "Landroid/graphics/Paint;", "paint", "", "q", "Ljava/lang/Object;", "gc", "()Ljava/lang/Object;", "hc", "(Ljava/lang/Object;)V", "token", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 3 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1#1,93:1\n733#2,10:94\n743#2:105\n744#2:107\n745#2:109\n746#2:111\n748#2,3:113\n1072#3:104\n1137#3:106\n1139#3:108\n1137#3:110\n1139#3:112\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n*L\n88#1:94,10\n88#1:105\n88#1:107\n88#1:109\n88#1:111\n88#1:113,3\n88#1:104\n88#1:106\n88#1:108\n88#1:110\n88#1:112\n*E\n"})
final class g extends g0.d implements t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Paint f36070p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private Object f36071q;

    /* JADX INFO: compiled from: RectListDebugger.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            u.b(g.this);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public g() {
        t0 t0Var = new t0();
        h2.f32494b.getClass();
        t0Var.R(h2.i());
        c4.f32229b.getClass();
        t0Var.q(c4.b());
        this.f36070p = u0.h(t0Var);
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        j jVarM0 = androidx.compose.ui.node.k.A(this).m0();
        a aVar = new a();
        jVarM0.s(aVar);
        this.f36071q = aVar;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.node.k.A(this).m0().A(this.f36071q);
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        e eVarF = androidx.compose.ui.node.k.A(this).m0().f();
        Canvas canvasE = h0.e(cVar.j5().g());
        Paint paint = this.f36070p;
        long[] jArr = eVarF.f36066a;
        int i10 = eVarF.f36068c;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11];
            long j11 = jArr[i11 + 1];
            long j12 = jArr[i11 + 2];
            canvasE.drawRect((int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11, paint);
        }
    }

    @qd.m
    public final Object gc() {
        return this.f36071q;
    }

    public final void hc(@qd.m Object obj) {
        this.f36071q = obj;
    }
}