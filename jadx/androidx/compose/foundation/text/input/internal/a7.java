package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldTextLayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004Bg\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00126\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r¢\u0006\u0002\b\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJm\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b26\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r¢\u0006\u0002\b\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010&\u001a\u00020%*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R*\u00107\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b3\u00104\u0012\u0004\b5\u00106¨\u00068"}, d2 = {"Landroidx/compose/foundation/text/input/internal/a7;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/ui/text/v4;", "textStyle", "", "singleLine", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "<init>", "(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V", "uc", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "s", "Landroidx/compose/foundation/text/input/internal/d7;", "t", "Z", "Landroidx/compose/foundation/relocation/h;", "u", "Landroidx/compose/foundation/relocation/h;", "bringIntoViewRequesterNode", "", "Landroidx/compose/ui/layout/a;", "", "v", "Ljava/util/Map;", "sc", "()V", "baselineCache", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldTextLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,217:1\n54#2:218\n54#2:220\n59#2:222\n59#2:224\n54#2:229\n59#2:231\n85#3:219\n85#3:221\n90#3:223\n90#3:225\n85#3:230\n90#3:232\n118#4:226\n27#5:227\n27#5:228\n*S KotlinDebug\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n*L\n185#1:218\n186#1:220\n187#1:222\n188#1:224\n209#1:229\n210#1:231\n185#1:219\n186#1:221\n187#1:223\n188#1:225\n209#1:230\n210#1:232\n200#1:226\n204#1:227\n205#1:228\n*E\n"})
public final class a7 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.g0, androidx.compose.ui.node.v, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f13752w = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private d7 f13753s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.relocation.h f13755u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private Map<androidx.compose.ui.layout.a, Integer> f13756v;

    public a7(@qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.l androidx.compose.foundation.text.m5 m5Var) {
        this.f13753s = d7Var;
        this.f13754t = z10;
        androidx.compose.foundation.relocation.h hVar = new androidx.compose.foundation.relocation.h(d7Var.c());
        gc(hVar);
        this.f13755u = hVar;
        this.f13753s.r(function2);
        d7 d7Var2 = this.f13753s;
        boolean z11 = this.f13754t;
        d7Var2.t(n7Var, v4Var, z11, !z11, m5Var);
    }

    private static /* synthetic */ void sc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.text.m4 m4VarM = this.f13753s.m(h1Var, h1Var.getLayoutDirection(), (y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o()), j10);
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.b((int) (m4VarM.C() >> 32), (int) (m4VarM.C() >> 32), (int) (m4VarM.C() & 4294967295L), (int) (m4VarM.C() & 4294967295L)));
        this.f13753s.q(this.f13754t ? h1Var.I4(androidx.compose.foundation.text.q6.a(m4VarM.n(0))) : 0);
        Map<androidx.compose.ui.layout.a, Integer> linkedHashMap = this.f13756v;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(androidx.compose.ui.layout.b.a(), Integer.valueOf(Math.round(m4VarM.h())));
        linkedHashMap.put(androidx.compose.ui.layout.b.b(), Integer.valueOf(Math.round(m4VarM.k())));
        this.f13756v = linkedHashMap;
        int iC = (int) (m4VarM.C() >> 32);
        int iC2 = (int) (m4VarM.C() & 4294967295L);
        Map<androidx.compose.ui.layout.a, Integer> map = this.f13756v;
        Intrinsics.m(map);
        return h1Var.k9(iC, iC2, map, new Function1() { // from class: androidx.compose.foundation.text.input.internal.z6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a7.tc(t2VarZ0, (t2.a) obj);
            }
        });
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f13753s.s(j0Var);
    }

    public final void uc(@qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.l androidx.compose.foundation.text.m5 m5Var) {
        d7 d7Var2 = this.f13753s;
        this.f13753s = d7Var;
        d7Var.r(function2);
        this.f13754t = z10;
        this.f13753s.t(n7Var, v4Var, z10, !z10, m5Var);
        if (Intrinsics.g(d7Var2, d7Var)) {
            return;
        }
        this.f13755u.hc(d7Var.c());
    }
}