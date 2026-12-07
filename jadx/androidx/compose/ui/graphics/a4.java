package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NotImplementedError;

/* JADX INFO: compiled from: Paint.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0017¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0011\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001d\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\u00020\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010$\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR\u001c\u0010(\u001a\u00020%8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001c\u0010,\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001c\u0010/\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010\nR\u001c\u00103\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR$\u0010:\u001a\n\u0018\u000104j\u0004\u0018\u0001`58&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010F\u001a\u0004\u0018\u00010A8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010Eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006GÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/a4;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "m", "()Landroid/graphics/Paint;", "", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "", "p", "()Z", "a", "(Z)V", "isAntiAlias", "Landroidx/compose/ui/graphics/h2;", "l", "()J", "R", "(J)V", "color", "Landroidx/compose/ui/graphics/n1;", "h", "()I", "f", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/c4;", "r", "q", "style", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "Landroidx/compose/ui/graphics/n5;", "d", "b", "strokeCap", "Landroidx/compose/ui/graphics/o5;", "i", "e", "strokeJoin", "j", "o", "strokeMiterLimit", "Landroidx/compose/ui/graphics/c3;", "v", "c", "filterQuality", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "n", "()Landroid/graphics/Shader;", "u", "(Landroid/graphics/Shader;)V", "shader", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "Landroidx/compose/ui/graphics/e4;", "t", "()Landroidx/compose/ui/graphics/e4;", "s", "(Landroidx/compose/ui/graphics/e4;)V", "pathEffect", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a4 {
    void R(long j10);

    void a(boolean z10);

    void b(int i10);

    void c(int i10);

    int d();

    void e(int i10);

    void f(int i10);

    @qd.m
    i2 g();

    float getAlpha();

    float getStrokeWidth();

    int h();

    int i();

    float j();

    void k(@qd.m i2 i2Var);

    long l();

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Use platform-specific extension to get platform reference")
    @qd.l
    default Paint m() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @qd.m
    Shader n();

    void o(float f10);

    boolean p();

    void q(int i10);

    int r();

    void s(@qd.m e4 e4Var);

    void setAlpha(float f10);

    void setStrokeWidth(float f10);

    @qd.m
    e4 t();

    void u(@qd.m Shader shader);

    int v();
}