package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.annotation.m1;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.style.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidTextPaint.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010\u0010\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010\n\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0012R\u0018\u00103\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b4\u00105\u0012\u0004\b1\u0010\n\u001a\u0004\b+\u00106\"\u0004\b7\u00108R2\u0010B\u001a\u0012\u0012\f\u0012\n\u0018\u00010:j\u0004\u0018\u0001`;\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010H\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\b<\u0010\n\u001a\u0004\b4\u0010E\"\u0004\bF\u0010GR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010IR\u0014\u0010K\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010JR$\u0010P\u001a\u00020'2\u0006\u0010L\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Landroidx/compose/ui/text/platform/o;", "Landroid/text/TextPaint;", "", "flags", "", "density", "<init>", "(IF)V", "", "b", "()V", "Landroidx/compose/ui/text/style/n;", "textDecoration", "w", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/h5;", "shadow", "u", "(Landroidx/compose/ui/graphics/h5;)V", "Landroidx/compose/ui/graphics/h2;", "color", "r", "(J)V", "Landroidx/compose/ui/graphics/x1;", "brush", "Lo0/n;", "size", "alpha", "n", "(Landroidx/compose/ui/graphics/x1;JF)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "s", "(Landroidx/compose/ui/graphics/drawscope/i;)V", "Landroidx/compose/ui/graphics/a4;", "a", "Landroidx/compose/ui/graphics/a4;", "backingComposePaint", "Landroidx/compose/ui/text/style/n;", "Landroidx/compose/ui/graphics/n1;", "c", "I", "backingBlendMode", "d", "Landroidx/compose/ui/graphics/h5;", "j", "()Landroidx/compose/ui/graphics/h5;", "v", "k", "e", "Landroidx/compose/ui/graphics/h2;", "lastColor", "f", "Landroidx/compose/ui/graphics/x1;", "()Landroidx/compose/ui/graphics/x1;", "m", "(Landroidx/compose/ui/graphics/x1;)V", "Landroidx/compose/runtime/d9;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "g", "Landroidx/compose/runtime/d9;", "i", "()Landroidx/compose/runtime/d9;", "t", "(Landroidx/compose/runtime/d9;)V", "shaderState", "h", "Lo0/n;", "()Lo0/n;", "p", "(Lo0/n;)V", "brushSize", "Landroidx/compose/ui/graphics/drawscope/i;", "()Landroidx/compose/ui/graphics/a4;", "composePaint", "value", "()I", "l", "(I)V", "blendMode", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidTextPaint.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,203:1\n1#2:204\n65#3:205\n69#3:208\n60#4:206\n70#4:209\n23#5:207\n23#5:210\n635#6:211\n136#7:212\n*S KotlinDebug\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n*L\n101#1:205\n102#1:208\n101#1:206\n102#1:209\n101#1:207\n102#1:210\n110#1:211\n137#1:212\n*E\n"})
public final class o extends TextPaint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f36945j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private a4 f36946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.style.n f36947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private h5 f36949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private h2 f36950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private x1 f36951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private d9<? extends Shader> f36952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private o0.n f36953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.drawscope.i f36954i;

    public o(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        androidx.compose.ui.text.style.n.f37056b.getClass();
        this.f36947b = androidx.compose.ui.text.style.n.f37058d;
        this.f36948c = androidx.compose.ui.graphics.drawscope.f.R.a();
        h5.f32536d.getClass();
        this.f36949d = h5.a();
    }

    public static Shader a(x1 x1Var, long j10) {
        return ((f5) x1Var).d(j10);
    }

    private final void b() {
        this.f36952g = null;
        this.f36951f = null;
        this.f36953h = null;
        setShader(null);
    }

    @m1
    public static /* synthetic */ void e() {
    }

    @m1
    public static /* synthetic */ void g() {
    }

    private final a4 h() {
        a4 a4Var = this.f36946a;
        if (a4Var != null) {
            return a4Var;
        }
        t0 t0Var = new t0(this);
        this.f36946a = t0Var;
        return t0Var;
    }

    @m1
    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void o(o oVar, x1 x1Var, long j10, float f10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = Float.NaN;
        }
        oVar.n(x1Var, j10, f10);
    }

    private static final Shader q(x1 x1Var, long j10) {
        return ((f5) x1Var).d(j10);
    }

    public final int c() {
        return this.f36948c;
    }

    @qd.m
    public final x1 d() {
        return this.f36951f;
    }

    @qd.m
    public final o0.n f() {
        return this.f36953h;
    }

    @qd.m
    public final d9<Shader> i() {
        return this.f36952g;
    }

    @qd.l
    public final h5 j() {
        return this.f36949d;
    }

    public final void l(int i10) {
        if (i10 == this.f36948c) {
            return;
        }
        h().f(i10);
        this.f36948c = i10;
    }

    public final void m(@qd.m x1 x1Var) {
        this.f36951f = x1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(@qd.m final x1 x1Var, final long j10, float f10) {
        if (x1Var == null) {
            b();
            return;
        }
        if (x1Var instanceof l5) {
            r(androidx.compose.ui.text.style.q.c(((l5) x1Var).d(), f10));
            return;
        }
        if (!(x1Var instanceof f5)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.g(this.f36951f, x1Var)) {
            o0.n nVar = this.f36953h;
            if (!(nVar == null ? false : o0.n.k(nVar.y(), j10))) {
            }
        } else {
            if (j10 != o0.d.f114479d) {
                this.f36951f = x1Var;
                this.f36953h = o0.n.c(j10);
                this.f36952g = t8.e(new Function0() { // from class: androidx.compose.ui.text.platform.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o.a(x1Var, j10);
                    }
                });
            }
        }
        a4 a4VarH = h();
        d9<? extends Shader> d9Var = this.f36952g;
        a4VarH.u(d9Var != null ? (Shader) d9Var.getValue() : null);
        this.f36950e = null;
        p.a(this, f10);
    }

    public final void p(@qd.m o0.n nVar) {
        this.f36953h = nVar;
    }

    public final void r(long j10) {
        h2 h2Var = this.f36950e;
        if (h2Var == null ? false : ULong.o(h2Var.M(), j10)) {
            return;
        }
        if (j10 != 16) {
            this.f36950e = h2.n(j10);
            setColor(j2.t(j10));
            b();
        }
    }

    public final void s(@qd.m androidx.compose.ui.graphics.drawscope.i iVar) {
        if (iVar == null || Intrinsics.g(this.f36954i, iVar)) {
            return;
        }
        this.f36954i = iVar;
        if (iVar.equals(androidx.compose.ui.graphics.drawscope.m.f32414b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(iVar instanceof androidx.compose.ui.graphics.drawscope.n)) {
            throw new NoWhenBranchMatchedException();
        }
        a4 a4VarH = h();
        c4.f32229b.getClass();
        a4VarH.q(c4.b());
        androidx.compose.ui.graphics.drawscope.n nVar = (androidx.compose.ui.graphics.drawscope.n) iVar;
        h().setStrokeWidth(nVar.g());
        h().o(nVar.e());
        h().e(nVar.d());
        h().b(nVar.c());
        h().s(nVar.f());
    }

    public final void t(@qd.m d9<? extends Shader> d9Var) {
        this.f36952g = d9Var;
    }

    public final void u(@qd.m h5 h5Var) {
        if (h5Var == null || Intrinsics.g(this.f36949d, h5Var)) {
            return;
        }
        this.f36949d = h5Var;
        h5.f32536d.getClass();
        if (Intrinsics.g(h5Var, h5.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(b1.e.c(this.f36949d.d()), Float.intBitsToFloat((int) (this.f36949d.h() >> 32)), Float.intBitsToFloat((int) (this.f36949d.h() & 4294967295L)), j2.t(this.f36949d.f()));
        }
    }

    public final void v(@qd.l h5 h5Var) {
        this.f36949d = h5Var;
    }

    public final void w(@qd.m androidx.compose.ui.text.style.n nVar) {
        if (nVar == null || Intrinsics.g(this.f36947b, nVar)) {
            return;
        }
        this.f36947b = nVar;
        n.a aVar = androidx.compose.ui.text.style.n.f37056b;
        aVar.getClass();
        setUnderlineText(nVar.d(androidx.compose.ui.text.style.n.f37059e));
        androidx.compose.ui.text.style.n nVar2 = this.f36947b;
        aVar.getClass();
        setStrikeThruText(nVar2.d(androidx.compose.ui.text.style.n.f37060f));
    }
}