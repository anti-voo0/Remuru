package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.camera.core.impl.r3;
import androidx.compose.animation.y2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.k2;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.v4;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextStringSimpleNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001pBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b*\u0010\"J=\u0010+\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J%\u00100\u001a\u00020#2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\u00020#*\u000202H\u0016¢\u0006\u0004\b3\u00104J#\u0010;\u001a\u00020:*\u0002052\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bB\u0010@J#\u0010C\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010@J#\u0010D\u001a\u00020\u000f*\u00020\u00162\u0006\u00107\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010@J\u0013\u0010F\u001a\u00020#*\u00020EH\u0016¢\u0006\u0004\bF\u0010GR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010OR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010OR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR*\u0010[\u001a\u0010\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u000f\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bX\u0010Y\u0012\u0004\bZ\u0010%R\u0018\u0010^\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010KR*\u0010f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b\u0012\u0004\u0012\u00020\r\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u001fR\u0014\u0010o\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006q"}, d2 = {"Landroidx/compose/foundation/text/modifiers/l0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/k2;", "", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/o2;", "overrideColor", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/foundation/text/modifiers/j;", "tc", "(Landroidx/compose/ui/layout/b0;)Landroidx/compose/foundation/text/modifiers/j;", "Landroidx/compose/foundation/text/modifiers/u;", "phase", "xc", "(I)Z", "uc", "()Landroidx/compose/foundation/text/modifiers/j;", "updatedText", "yc", "(Ljava/lang/String;)Z", "", "pc", "()V", "vc", "color", "zc", "(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z", "Bc", "Ac", "(Landroidx/compose/ui/text/v4;IIZLandroidx/compose/ui/text/font/y$b;I)Z", "drawChanged", "textChanged", "layoutChanged", "qc", "(ZZZ)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/a0;", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "width", "q0", "b0", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Ljava/lang/String;", "q", "Landroidx/compose/ui/text/v4;", "r", "Landroidx/compose/ui/text/font/y$b;", "s", "I", "t", "Z", "u", "v", "w", "Landroidx/compose/ui/graphics/o2;", "", "Landroidx/compose/ui/layout/a;", "x", "Ljava/util/Map;", "rc", "baselineCache", "y", "Landroidx/compose/foundation/text/modifiers/j;", "_layoutCache", "z", "resolvedInheritedStyle", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/m4;", "A", "Lkotlin/jvm/functions/Function1;", "semanticsTextLayoutResult", "Landroidx/compose/foundation/text/modifiers/l0$a;", "B", "Landroidx/compose/foundation/text/modifiers/l0$a;", "textSubstitution", "sc", "layoutCache", "Ib", "()Z", "shouldAutoInvalidate", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextStringSimpleNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,516:1\n1#2:517\n27#3,3:518\n31#3:535\n27#4:521\n27#4:522\n54#5:523\n54#5:525\n59#5:527\n59#5:529\n54#5:531\n59#5:533\n54#5:542\n59#5:544\n85#6:524\n85#6:526\n90#6:528\n90#6:530\n85#6:532\n90#6:534\n85#6:543\n90#6:545\n109#7,5:536\n233#8:541\n635#9:546\n635#9:547\n*S KotlinDebug\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n*L\n389#1:518,3\n389#1:535\n406#1:521\n407#1:522\n414#1:523\n415#1:525\n416#1:527\n417#1:529\n421#1:531\n421#1:533\n465#1:542\n466#1:544\n414#1:524\n415#1:526\n416#1:528\n417#1:530\n421#1:532\n421#1:534\n465#1:543\n466#1:545\n458#1:536,5\n462#1:541\n493#1:546\n495#1:547\n*E\n"})
public final class l0 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, k2 {
    public static final int C = 8;

    @qd.m
    private Function1<? super List<m4>, Boolean> A;

    @qd.m
    private a B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private String f14924p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private v4 f14925q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private y.b f14926r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14927s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14928t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14929u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14930v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private o2 f14931w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private Map<androidx.compose.ui.layout.a, Integer> f14932x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private j f14933y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private v4 f14934z;

    public /* synthetic */ l0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v4Var, bVar, i10, z10, i11, i12, o2Var);
    }

    public static /* synthetic */ boolean hc(l0 l0Var) throws Throwable {
        oc(l0Var);
        return true;
    }

    public static /* synthetic */ boolean jc(l0 l0Var, androidx.compose.ui.text.f fVar) throws Throwable {
        mc(l0Var, fVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lc(l0 l0Var, List list) {
        long jA;
        j jVarSc = l0Var.sc();
        v4 v4Var = l0Var.f14925q;
        o2 o2Var = l0Var.f14931w;
        if (o2Var != null) {
            jA = o2Var.a();
        } else {
            h2.f32494b.getClass();
            jA = h2.f32507o;
        }
        m4 m4VarV = jVarSc.v(v4.j0(v4Var, jA, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 16777214, null));
        if (m4VarV != null) {
            list.add(m4VarV);
        } else {
            m4VarV = null;
        }
        return m4VarV != null;
    }

    private static final boolean mc(l0 l0Var, androidx.compose.ui.text.f fVar) throws Throwable {
        l0Var.yc(fVar.m());
        l0Var.vc();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nc(l0 l0Var, boolean z10) throws Throwable {
        a aVar = l0Var.B;
        if (aVar == null) {
            return false;
        }
        if (aVar != null) {
            aVar.l(z10);
        }
        l0Var.vc();
        return true;
    }

    private static final boolean oc(l0 l0Var) throws Throwable {
        l0Var.B = null;
        l0Var.vc();
        return true;
    }

    private final void pc() {
        this.B = null;
    }

    private static /* synthetic */ void rc() {
    }

    private final j sc() {
        v4 v4Var;
        if (!androidx.compose.foundation.k2.f9692d || (v4Var = this.f14934z) == null) {
            v4Var = this.f14925q;
        }
        v4 v4Var2 = v4Var;
        if (this.f14933y == null) {
            this.f14933y = new j(this.f14924p, v4Var2, this.f14926r, this.f14927s, this.f14928t, this.f14929u, this.f14930v, null);
        }
        j jVar = this.f14933y;
        Intrinsics.m(jVar);
        return jVar;
    }

    private final j tc(androidx.compose.ui.layout.b0 b0Var) {
        if (androidx.compose.foundation.k2.f9692d) {
            u.f14971b.getClass();
            if (xc(u.f14972c)) {
                v4 v4Var = this.f14934z;
                if (v4Var == null) {
                    v4Var = this.f14925q;
                }
                sc().w(this.f14924p, v4Var, this.f14926r, this.f14927s, this.f14928t, this.f14929u, this.f14930v);
            }
        }
        j jVarUc = uc();
        jVarUc.p(b0Var);
        return jVarUc;
    }

    @JvmName(name = "getLayoutCacheOrSubstitute")
    private final j uc() {
        j jVarG;
        a aVar = this.B;
        if (aVar != null) {
            if (!aVar.j()) {
                aVar = null;
            }
            if (aVar != null && (jVarG = aVar.g()) != null) {
                return jVarG;
            }
        }
        return sc();
    }

    private final void vc() throws Throwable {
        androidx.compose.ui.node.k.z(this).i1();
        androidx.compose.ui.node.k.z(this).f1();
        androidx.compose.ui.node.u.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wc(t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final boolean xc(int i10) {
        v4 v4Var = this.f14934z;
        this.f14934z = o0.b(this, i10, this.f14925q);
        if (v4Var == null) {
            return false;
        }
        return !v4Var.equals(r3);
    }

    private final boolean yc(String str) {
        a aVar = this.B;
        if (aVar != null) {
            if (Intrinsics.g(str, aVar.i())) {
                return false;
            }
            aVar.m(str);
            j jVarG = aVar.g();
            if (jVarG == null) {
                return false;
            }
            jVarG.w(str, this.f14925q, this.f14926r, this.f14927s, this.f14928t, this.f14929u, this.f14930v);
            return true;
        }
        a aVar2 = new a(this.f14924p, str, false, null, 12, null);
        j jVar = new j(str, this.f14925q, this.f14926r, this.f14927s, this.f14928t, this.f14929u, this.f14930v, null);
        jVar.p(sc().a());
        aVar2.k(jVar);
        this.B = aVar2;
        return true;
    }

    public final boolean Ac(@qd.l v4 v4Var, int i10, int i11, boolean z10, @qd.l y.b bVar, int i12) {
        boolean z11 = !this.f14925q.a0(v4Var);
        this.f14925q = v4Var;
        if (this.f14930v != i10) {
            this.f14930v = i10;
            z11 = true;
        }
        if (this.f14929u != i11) {
            this.f14929u = i11;
            z11 = true;
        }
        if (this.f14928t != z10) {
            this.f14928t = z10;
            z11 = true;
        }
        if (!Intrinsics.g(this.f14926r, bVar)) {
            this.f14926r = bVar;
            z11 = true;
        }
        if (this.f14927s == i12) {
            return z11;
        }
        this.f14927s = i12;
        return true;
    }

    public final boolean Bc(@qd.l String str) {
        if (Intrinsics.g(this.f14924p, str)) {
            return false;
        }
        this.f14924p = str;
        this.B = null;
        return true;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        v4 v4Var;
        long jT;
        if (Lb()) {
            j jVarUc = uc();
            androidx.compose.ui.text.o0 o0VarG = jVarUc.g();
            if (o0VarG == null) {
                androidx.compose.foundation.internal.g.h("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.f14933y + ", textSubstitution=" + this.B + ')');
                throw new KotlinNothingValueException();
            }
            z1 z1VarG = cVar.j5().g();
            boolean zB = jVarUc.b();
            if (zB) {
                float fE = (int) (jVarUc.e() >> 32);
                float fE2 = (int) (jVarUc.e() & 4294967295L);
                z1VarG.I();
                z1.C(z1VarG, 0.0f, 0.0f, fE, fE2, 0, 16, null);
            }
            try {
                if (androidx.compose.foundation.k2.f9692d) {
                    u.f14971b.getClass();
                    xc(u.f14973d);
                    v4Var = this.f14934z;
                    if (v4Var == null) {
                        v4Var = this.f14925q;
                    }
                } else {
                    v4Var = this.f14925q;
                }
                androidx.compose.ui.text.style.n nVarS = v4Var.S();
                if (nVarS == null) {
                    androidx.compose.ui.text.style.n.f37056b.getClass();
                    nVarS = androidx.compose.ui.text.style.n.f37058d;
                }
                androidx.compose.ui.text.style.n nVar = nVarS;
                h5 h5VarN = v4Var.N();
                if (h5VarN == null) {
                    h5.f32536d.getClass();
                    h5VarN = h5.f32538f;
                }
                h5 h5Var = h5VarN;
                androidx.compose.ui.graphics.drawscope.i iVarU = v4Var.u();
                if (iVarU == null) {
                    iVarU = androidx.compose.ui.graphics.drawscope.m.f32414b;
                }
                androidx.compose.ui.graphics.drawscope.i iVar = iVarU;
                x1 x1VarS = v4Var.s();
                if (x1VarS != null) {
                    androidx.compose.ui.text.o0.s(o0VarG, z1VarG, x1VarS, v4Var.p(), h5Var, nVar, iVar, 0, 64, null);
                } else {
                    o2 o2Var = this.f14931w;
                    if (o2Var != null) {
                        jT = o2Var.a();
                    } else {
                        h2.f32494b.getClass();
                        jT = h2.f32507o;
                    }
                    if (jT == 16) {
                        if (v4Var.t() != 16) {
                            jT = v4Var.t();
                        } else {
                            h2.f32494b.getClass();
                            jT = h2.f32495c;
                        }
                    }
                    androidx.compose.ui.text.o0.C(o0VarG, z1VarG, jT, h5Var, nVar, iVar, 0, 32, null);
                }
                if (zB) {
                    z1VarG.x();
                }
            } catch (Throwable th) {
                if (zB) {
                    z1VarG.x();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return tc(b0Var).m(b0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return tc(b0Var).l(b0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            j jVarTc = tc(h1Var);
            boolean zJ = jVarTc.j(j10, h1Var.getLayoutDirection());
            jVarTc.f();
            androidx.compose.ui.text.o0 o0VarG = jVarTc.g();
            Intrinsics.m(o0VarG);
            long jE = jVarTc.e();
            if (zJ) {
                androidx.compose.ui.node.k.u(this, 2).f7();
                Map map = this.f14932x;
                if (map == null) {
                    map = new HashMap(2);
                    this.f14932x = map;
                }
                map.put(androidx.compose.ui.layout.b.a(), Integer.valueOf(Math.round(o0VarG.j())));
                map.put(androidx.compose.ui.layout.b.b(), Integer.valueOf(Math.round(o0VarG.E())));
            }
            int i10 = (int) (jE >> 32);
            int i11 = (int) (jE & 4294967295L);
            final t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.b(i10, i10, i11, i11));
            Map<androidx.compose.ui.layout.a, Integer> map2 = this.f14932x;
            Intrinsics.m(map2);
            g1 g1VarK9 = h1Var.k9(i10, i11, map2, new Function1() { // from class: androidx.compose.foundation.text.modifiers.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l0.wc(t2VarZ0, (t2.a) obj);
                }
            });
            Trace.endSection();
            return g1VarK9;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return tc(b0Var).h(i10, b0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return tc(b0Var).h(i10, b0Var.getLayoutDirection());
    }

    public final void qc(boolean z10, boolean z11, boolean z12) throws Throwable {
        if (z10 || z11 || z12) {
            this.f14934z = null;
        }
        if (z11 || z12) {
            sc().w(this.f14924p, this.f14925q, this.f14926r, this.f14927s, this.f14928t, this.f14929u, this.f14930v);
        }
        if (Lb()) {
            if (z11 || (z10 && this.A != null)) {
                androidx.compose.ui.node.k.z(this).i1();
            }
            if (z11 || z12) {
                androidx.compose.ui.node.k.z(this).f1();
                androidx.compose.ui.node.u.b(this);
            }
            if (z10) {
                androidx.compose.ui.node.u.b(this);
            }
        }
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        Function1<? super List<m4>, Boolean> function1 = this.A;
        if (function1 == null) {
            function1 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(l0.lc(this.f14858a, (List) obj));
                }
            };
            this.A = function1;
        }
        androidx.compose.ui.semantics.h0.d2(k0Var, new androidx.compose.ui.text.f(this.f14924p, null, 2, null));
        a aVar = this.B;
        if (aVar != null) {
            androidx.compose.ui.semantics.h0.a2(k0Var, aVar.j());
            androidx.compose.ui.semantics.h0.i2(k0Var, new androidx.compose.ui.text.f(aVar.i(), null, 2, null));
        }
        androidx.compose.ui.semantics.h0.k2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                l0.jc(this.f14859a, (androidx.compose.ui.text.f) obj);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.q2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l0.nc(this.f14882a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.f(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.modifiers.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                l0.hc(this.f14884a);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.r0(k0Var, null, function1, 1, null);
    }

    public final boolean zc(@qd.m o2 o2Var, @qd.l v4 v4Var) {
        boolean zG = Intrinsics.g(o2Var, this.f14931w);
        this.f14931w = o2Var;
        return (zG && v4Var.Z(this.f14925q)) ? false : true;
    }

    private l0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var) {
        this.f14924p = str;
        this.f14925q = v4Var;
        this.f14926r = bVar;
        this.f14927s = i10;
        this.f14928t = z10;
        this.f14929u = i11;
        this.f14930v = i12;
        this.f14931w = o2Var;
    }

    /* JADX INFO: compiled from: TextStringSimpleNode.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/modifiers/l0$a;", "", "", "original", "substitution", "", "isShowingSubstitution", "Landroidx/compose/foundation/text/modifiers/j;", "layoutCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/foundation/text/modifiers/j;)V", "toString", "()Ljava/lang/String;", "a", "b", "c", "()Z", "d", "()Landroidx/compose/foundation/text/modifiers/j;", "e", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/foundation/text/modifiers/j;)Landroidx/compose/foundation/text/modifiers/l0$a;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "i", "m", "(Ljava/lang/String;)V", "Z", "j", "l", "(Z)V", "Landroidx/compose/foundation/text/modifiers/j;", "g", "k", "(Landroidx/compose/foundation/text/modifiers/j;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f14935e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f14936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private String f14937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private j f14939d;

        public a(@qd.l String str, @qd.l String str2, boolean z10, @qd.m j jVar) {
            this.f14936a = str;
            this.f14937b = str2;
            this.f14938c = z10;
            this.f14939d = jVar;
        }

        public static a f(a aVar, String str, String str2, boolean z10, j jVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f14936a;
            }
            if ((i10 & 2) != 0) {
                str2 = aVar.f14937b;
            }
            if ((i10 & 4) != 0) {
                z10 = aVar.f14938c;
            }
            if ((i10 & 8) != 0) {
                jVar = aVar.f14939d;
            }
            aVar.getClass();
            return new a(str, str2, z10, jVar);
        }

        @qd.l
        public final String a() {
            return this.f14936a;
        }

        @qd.l
        public final String b() {
            return this.f14937b;
        }

        public final boolean c() {
            return this.f14938c;
        }

        @qd.m
        public final j d() {
            return this.f14939d;
        }

        @qd.l
        public final a e(@qd.l String str, @qd.l String str2, boolean z10, @qd.m j jVar) {
            return new a(str, str2, z10, jVar);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f14936a, aVar.f14936a) && Intrinsics.g(this.f14937b, aVar.f14937b) && this.f14938c == aVar.f14938c && Intrinsics.g(this.f14939d, aVar.f14939d);
        }

        @qd.m
        public final j g() {
            return this.f14939d;
        }

        @qd.l
        public final String h() {
            return this.f14936a;
        }

        public int hashCode() {
            int iA = y2.a(this.f14938c, k0.a(this.f14937b, this.f14936a.hashCode() * 31, 31), 31);
            j jVar = this.f14939d;
            return iA + (jVar == null ? 0 : jVar.hashCode());
        }

        @qd.l
        public final String i() {
            return this.f14937b;
        }

        public final boolean j() {
            return this.f14938c;
        }

        public final void k(@qd.m j jVar) {
            this.f14939d = jVar;
        }

        public final void l(boolean z10) {
            this.f14938c = z10;
        }

        public final void m(@qd.l String str) {
            this.f14937b = str;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("TextSubstitution(layoutCache=");
            sb2.append(this.f14939d);
            sb2.append(", isShowingSubstitution=");
            return r3.a(sb2, this.f14938c, ')');
        }

        public /* synthetic */ a(String str, String str2, boolean z10, j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : jVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i13 & 8) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i10 = androidx.compose.ui.text.style.z.f37098c;
        }
        this(str, v4Var, bVar, i10, (i13 & 16) != 0 ? true : z10, (i13 & 32) != 0 ? Integer.MAX_VALUE : i11, (i13 & 64) != 0 ? 1 : i12, (i13 & 128) != 0 ? null : o2Var);
    }
}