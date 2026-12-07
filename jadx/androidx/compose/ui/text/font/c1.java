package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformFontFamilyTypefaceAdapter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/c1;", "Landroidx/compose/ui/text/font/i0;", "<init>", "()V", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "Landroidx/compose/ui/text/font/d1;", "platformFontLoader", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/v1$b;", "", "onAsyncCompletion", "", "createDefaultTypeface", "Landroidx/compose/ui/text/font/v1;", "a", "(Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/v1;", "Landroidx/compose/ui/text/font/h1;", "Landroidx/compose/ui/text/font/h1;", "platformTypefaceResolver", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c1 implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36381b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h1 f36382a = l1.a();

    @Override // androidx.compose.ui.text.font.i0
    @qd.m
    public v1 a(@qd.l s1 s1Var, @qd.l d1 d1Var, @qd.l Function1<? super v1.b, Unit> function1, @qd.l Function1<? super s1, ? extends Object> function12) {
        Typeface typefaceB;
        y yVarH = s1Var.h();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (yVarH == null || (yVarH instanceof p)) {
            typefaceB = this.f36382a.b(s1Var.k(), s1Var.i());
        } else if (yVarH instanceof z0) {
            typefaceB = this.f36382a.a((z0) s1Var.h(), s1Var.k(), s1Var.i());
        } else {
            if (!(yVarH instanceof a1)) {
                return null;
            }
            o1 o1VarN = ((a1) s1Var.h()).n();
            Intrinsics.n(o1VarN, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface");
            typefaceB = ((androidx.compose.ui.text.platform.q) o1VarN).b(s1Var.k(), s1Var.i(), s1Var.j());
        }
        return new v1.b(typefaceB, false, 2, defaultConstructorMarker);
    }
}