package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import androidx.compose.ui.node.y1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FrameRate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0013\u0010\r\u001a\u00020\b*\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010%\u001a\u00020 8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/w;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/t;", "", "frameRate", "<init>", "(F)V", "", "Pb", "()V", "Qb", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/node/m1;", "nodeCoordinator", "jc", "(Landroidx/compose/ui/node/m1;F)V", "p", "F", "gc", "()F", "kc", "", "q", "Z", "hc", "()Z", "lc", "(Z)V", "shouldUpdateFrameRates", "", "r", "Ljava/lang/String;", "ic", "()Ljava/lang/String;", "traverseKey", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFrameRate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameRate.kt\nandroidx/compose/ui/FrameRateModifierNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,147:1\n35#2,5:148\n*S KotlinDebug\n*F\n+ 1 FrameRate.kt\nandroidx/compose/ui/FrameRateModifierNode\n*L\n142#1:148,5\n*E\n"})
public final class w extends g0.d implements r2, androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f37410s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f37411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f37412q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final String f37413r = "TRAVERSAL_NODE_KEY_FRAME_RATE_MODIFIER_NODE";

    public w(float f10) {
        this.f37411p = f10;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f37412q = true;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        w wVar = (w) s2.b(this);
        if (wVar != null) {
            m1 m1VarAb = Ab();
            jc(m1VarAb != null ? m1VarAb.v6() : null, wVar.f37411p);
        } else {
            m1 m1VarAb2 = Ab();
            jc(m1VarAb2 != null ? m1VarAb2.v6() : null, 0.0f);
        }
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        y1 y1VarW5;
        if (this.f37412q) {
            m1 m1VarAb = Ab();
            if (m1VarAb != null && (y1VarW5 = m1VarAb.W5()) != null) {
                y1VarW5.l(this.f37411p);
            }
            m1 m1VarAb2 = Ab();
            jc(m1VarAb2 != null ? m1VarAb2.v6() : null, this.f37411p);
            this.f37412q = false;
        }
        cVar.d6();
    }

    public final float gc() {
        return this.f37411p;
    }

    public final boolean hc() {
        return this.f37412q;
    }

    @qd.l
    public String ic() {
        return this.f37413r;
    }

    public final void jc(@qd.m m1 m1Var, float f10) {
        androidx.compose.ui.node.l0 l0VarC5;
        y1 y1VarW5;
        m1 m1VarV6 = m1Var;
        while (true) {
            if (m1VarV6 == null) {
                if (m1Var == null) {
                    m1Var = Ab();
                }
                if (m1Var == null || (l0VarC5 = m1Var.C5()) == null) {
                    return;
                }
                List listW = l0VarC5.W();
                int size = listW.size();
                while (i < size) {
                    jc(((androidx.compose.ui.node.l0) listW.get(i)).H0(), f10);
                    i++;
                }
                return;
            }
            if (m1Var != null && (y1VarW5 = m1Var.W5()) != null) {
                if (y1VarW5.o() != 0.0f && !y1VarW5.s()) {
                    return;
                }
                y1VarW5.l(f10);
                y1VarW5.f((f10 == 0.0f ? 1 : 0) ^ 1);
            }
            m1VarV6 = m1VarV6.v6();
        }
    }

    public final void kc(float f10) {
        this.f37411p = f10;
    }

    public final void lc(boolean z10) {
        this.f37412q = z10;
    }

    @Override // androidx.compose.ui.node.r2
    public Object v6() {
        return this.f37413r;
    }
}