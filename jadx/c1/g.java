package c1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.text.platform.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.n;
import qd.l;

/* JADX INFO: compiled from: ShaderBrushSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R+\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001f¨\u0006!"}, d2 = {"Lc1/g;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroidx/compose/ui/graphics/f5;", "shaderBrush", "", "alpha", "<init>", "(Landroidx/compose/ui/graphics/f5;F)V", "Landroid/text/TextPaint;", "textPaint", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Landroidx/compose/ui/graphics/f5;", "c", "()Landroidx/compose/ui/graphics/f5;", "b", "F", "()F", "Lo0/n;", "<set-?>", "Landroidx/compose/runtime/e5;", "d", "()J", "e", "(J)V", "size", "Landroidx/compose/runtime/d9;", "Landroid/graphics/Shader;", "Landroidx/compose/runtime/d9;", "shaderState", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nShaderBrushSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,52:1\n85#2:53\n117#2,2:54\n141#3:56\n*S KotlinDebug\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n*L\n37#1:53\n37#1:54,2\n40#1:56\n*E\n"})
public final class g extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f68546e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final f5 f68547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f68548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e5 f68549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final d9<Shader> f68550d;

    public g(@l f5 f5Var, float f10) {
        this.f68547a = f5Var;
        this.f68548b = f10;
        n.f114514b.getClass();
        this.f68549c = t8.l(n.c(n.f114516d), null, 2, null);
        this.f68550d = t8.e(new Function0() { // from class: c1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g.f(this.f68545a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader f(g gVar) {
        if (gVar.d() == o0.d.f114479d || n.v(gVar.d())) {
            return null;
        }
        return gVar.f68547a.d(gVar.d());
    }

    public final float b() {
        return this.f68548b;
    }

    @l
    public final f5 c() {
        return this.f68547a;
    }

    public final long d() {
        return ((n) this.f68549c.getValue()).y();
    }

    public final void e(long j10) {
        this.f68549c.setValue(n.c(j10));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@l TextPaint textPaint) {
        p.a(textPaint, this.f68548b);
        textPaint.setShader((Shader) this.f68550d.getValue());
    }
}