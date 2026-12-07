package androidx.compose.ui.text.input;

import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.text.m4;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextInputService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JI\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0\u001a2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00142\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R\u0011\u0010+\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b*\u0010&¨\u0006,"}, d2 = {"Landroidx/compose/ui/text/input/g1;", "", "Landroidx/compose/ui/text/input/a1;", "textInputService", "Landroidx/compose/ui/text/input/q0;", "platformTextInputService", "<init>", "(Landroidx/compose/ui/text/input/a1;Landroidx/compose/ui/text/input/q0;)V", "Lkotlin/Function0;", "", "block", "", "b", "(Lkotlin/jvm/functions/Function0;)Z", "a", "()V", "Lo0/j;", "rect", "e", "(Lo0/j;)Z", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/v3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "h", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)Z", "oldValue", "newValue", "g", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)Z", "f", "()Z", "c", "Landroidx/compose/ui/text/input/a1;", "Landroidx/compose/ui/text/input/q0;", "d", "isOpen", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@Deprecated(message = "Use PlatformTextInputModifierNode instead.")
@SourceDebugExtension({"SMAP\nTextInputService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n1#1,365:1\n176#1,5:366\n176#1,5:371\n176#1,5:376\n176#1,5:381\n176#1,5:386\n*S KotlinDebug\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n195#1:366,5\n219#1:371,5\n246#1:376,5\n266#1:381,5\n283#1:386,5\n*E\n"})
public final class g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36697c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a1 f36698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final q0 f36699b;

    public g1(@qd.l a1 a1Var, @qd.l q0 q0Var) {
        this.f36698a = a1Var;
        this.f36699b = q0Var;
    }

    private final boolean b(Function0<Unit> function0) {
        boolean zD = d();
        if (zD) {
            function0.invoke();
        }
        return zD;
    }

    public final void a() {
        this.f36698a.g(this);
    }

    public final boolean c() {
        boolean zD = d();
        if (zD) {
            this.f36699b.e();
        }
        return zD;
    }

    public final boolean d() {
        return Intrinsics.g(this.f36698a.a(), this);
    }

    public final boolean e(@qd.l o0.j jVar) {
        boolean zD = d();
        if (zD) {
            this.f36699b.c(jVar);
        }
        return zD;
    }

    public final boolean f() {
        boolean zD = d();
        if (zD) {
            this.f36699b.f();
        }
        return zD;
    }

    public final boolean g(@qd.m y0 y0Var, @qd.l y0 y0Var2) {
        boolean zD = d();
        if (zD) {
            this.f36699b.b(y0Var, y0Var2);
        }
        return zD;
    }

    public final boolean h(@qd.l y0 y0Var, @qd.l m0 m0Var, @qd.l m4 m4Var, @qd.l Function1<? super v3, Unit> function1, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        boolean zD = d();
        if (zD) {
            this.f36699b.g(y0Var, m0Var, m4Var, function1, jVar, jVar2);
        }
        return zD;
    }
}