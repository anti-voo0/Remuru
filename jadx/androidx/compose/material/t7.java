package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/material/t7;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "color", "<init>", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "xc", "()V", "uc", "wc", "Pb", "X7", "s", "Landroidx/compose/foundation/interaction/h;", "t", "Z", "u", "F", "v", "Landroidx/compose/ui/graphics/o2;", "Landroidx/compose/ui/node/j;", "w", "Landroidx/compose/ui/node/j;", "rippleNode", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1#2:398\n*E\n"})
final class t7 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h, androidx.compose.ui.node.s1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f19381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f19382t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f19383u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.o2 f19384v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.node.j f19385w;

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,397:1\n635#2:398\n635#2:399\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1\n*L\n304#1:398\n310#1:399\n*E\n"})
    static final class a implements androidx.compose.ui.graphics.o2 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.o2
        public final long a() {
            long jA = t7.this.f19384v.a();
            if (jA != 16) {
                return jA;
            }
            gh ghVar = (gh) androidx.compose.ui.node.i.a(t7.this, jh.f());
            return (ghVar == null || ghVar.a() == 16) ? hh.f17458a.b(((androidx.compose.ui.graphics.h2) androidx.compose.ui.node.i.a(t7.this, d7.a())).M(), ((a6) androidx.compose.ui.node.i.a(t7.this, c6.g())).o()) : ghVar.a();
        }
    }

    public /* synthetic */ t7(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, androidx.compose.ui.graphics.o2 o2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, z10, f10, o2Var);
    }

    private final void uc() {
        androidx.compose.ui.node.j jVarC = androidx.compose.material.ripple.t.c(this.f19381s, this.f19382t, this.f19383u, new a(), new Function0() { // from class: androidx.compose.material.s7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return t7.vc(this.f19286a);
            }
        });
        gc(jVarC);
        this.f19385w = jVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.material.ripple.l vc(t7 t7Var) {
        androidx.compose.material.ripple.l lVarB;
        gh ghVar = (gh) androidx.compose.ui.node.i.a(t7Var, jh.f());
        return (ghVar == null || (lVarB = ghVar.b()) == null) ? hh.f17458a.a(((androidx.compose.ui.graphics.h2) androidx.compose.ui.node.i.a(t7Var, d7.a())).M(), ((a6) androidx.compose.ui.node.i.a(t7Var, c6.g())).o()) : lVarB;
    }

    private final void wc() {
        androidx.compose.ui.node.j jVar = this.f19385w;
        if (jVar != null) {
            nc(jVar);
        }
        this.f19385w = null;
    }

    private final void xc() {
        androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.material.r7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return t7.yc(this.f19009a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit yc(t7 t7Var) {
        if (((gh) androidx.compose.ui.node.i.a(t7Var, jh.f())) == null) {
            t7Var.wc();
        } else if (t7Var.f19385w == null) {
            t7Var.uc();
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        xc();
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        xc();
    }

    private t7(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, androidx.compose.ui.graphics.o2 o2Var) {
        this.f19381s = hVar;
        this.f19382t = z10;
        this.f19383u = f10;
        this.f19384v = o2Var;
    }
}