package androidx.compose.foundation.text;

import androidx.compose.ui.text.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/l6;", "", "Landroidx/compose/ui/text/f;", "initialText", "<init>", "(Landroidx/compose/ui/text/f;)V", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/c0;", "linkRange", "Landroidx/compose/ui/text/z3;", "newStyle", "", "c", "(Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;)V", "a", "Landroidx/compose/ui/text/f;", "b", "()Landroidx/compose/ui/text/f;", "e", "styledText", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f14738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.f f14739b;

    public l6(@qd.l androidx.compose.ui.text.f fVar) {
        this.f14738a = fVar;
        this.f14739b = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f.e d(Ref.BooleanRef booleanRef, f.e eVar, androidx.compose.ui.text.z3 z3Var, f.e eVar2) {
        f.e eVar3;
        f.e eVar4;
        if (booleanRef.f108329a && (eVar2.h() instanceof androidx.compose.ui.text.z3) && eVar2.i() == eVar.i() && eVar2.g() == eVar.g()) {
            eVar3 = new f.e(z3Var == null ? new androidx.compose.ui.text.z3(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 65535, (DefaultConstructorMarker) null) : z3Var, eVar2.i(), eVar2.g());
            eVar4 = eVar2;
        } else {
            eVar3 = eVar2;
            eVar4 = eVar3;
        }
        booleanRef.f108329a = Intrinsics.g(eVar, eVar4);
        return eVar3;
    }

    @qd.l
    public final androidx.compose.ui.text.f b() {
        return this.f14739b;
    }

    public final void c(@qd.l final f.e<androidx.compose.ui.text.c0> eVar, @qd.m final androidx.compose.ui.text.z3 z3Var) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.f14739b = this.f14738a.s(new Function1() { // from class: androidx.compose.foundation.text.k6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6.d(booleanRef, eVar, z3Var, (f.e) obj);
            }
        });
    }

    public final void e(@qd.l androidx.compose.ui.text.f fVar) {
        this.f14739b = fVar;
    }
}