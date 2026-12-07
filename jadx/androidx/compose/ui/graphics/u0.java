package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPaint.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000f\u001a\u00020\n*\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0003H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u0019\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0003H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010!\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020 H\u0000¢\u0006\u0004\b!\u0010\f\u001a\u0013\u0010\"\u001a\u00020 *\u00020\u0003H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0011*\u00020\u0003H\u0000¢\u0006\u0004\b$\u0010\u0013\u001a\u001b\u0010%\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H\u0000¢\u0006\u0004\b%\u0010\u0015\u001a\u0013\u0010'\u001a\u00020&*\u00020\u0003H\u0000¢\u0006\u0004\b'\u0010#\u001a\u001b\u0010(\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020&H\u0000¢\u0006\u0004\b(\u0010\f\u001a\u0013\u0010*\u001a\u00020)*\u00020\u0003H\u0000¢\u0006\u0004\b*\u0010#\u001a\u001b\u0010+\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010\f\u001a\u0013\u0010,\u001a\u00020\u0011*\u00020\u0003H\u0000¢\u0006\u0004\b,\u0010\u0013\u001a\u001b\u0010-\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H\u0000¢\u0006\u0004\b-\u0010\u0015\u001a\u0013\u0010/\u001a\u00020.*\u00020\u0003H\u0000¢\u0006\u0004\b/\u0010#\u001a\u001b\u00100\u001a\u00020\n*\u00020\u00032\u0006\u0010\u000e\u001a\u00020.H\u0000¢\u0006\u0004\b0\u0010\f\u001a#\u00103\u001a\u00020\n*\u00020\u00032\u000e\u0010\u000e\u001a\n\u0018\u000101j\u0004\u0018\u0001`2H\u0000¢\u0006\u0004\b3\u00104\u001a\u001d\u00106\u001a\u00020\n*\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0004\b6\u00107\"\u0015\u0010:\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b8\u00109*8\b\u0007\u0010C\"\u00020\u00032\u00020\u0003B*\b;\u0012\b\b<\u0012\u0004\b\b(=\u0012\u001c\b>\u0012\u0018\b\u000bB\u0014\b?\u0012\b\b@\u0012\u0004\b\b(A\u0012\u0006\bB\u0012\u0002\b\f¨\u0006D"}, d2 = {"Landroidx/compose/ui/graphics/a4;", "b", "()Landroidx/compose/ui/graphics/a4;", "Landroid/graphics/Paint;", "c", "(Landroid/graphics/Paint;)Landroidx/compose/ui/graphics/a4;", "n", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/n1;", "mode", "", "q", "(Landroid/graphics/Paint;I)V", "Landroidx/compose/ui/graphics/i2;", "value", "s", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/i2;)V", "", "d", "(Landroid/graphics/Paint;)F", "o", "(Landroid/graphics/Paint;F)V", "", "e", "(Landroid/graphics/Paint;)Z", "p", "(Landroid/graphics/Paint;Z)V", "Landroidx/compose/ui/graphics/h2;", "f", "(Landroid/graphics/Paint;)J", "r", "(Landroid/graphics/Paint;J)V", "Landroidx/compose/ui/graphics/c4;", "A", "m", "(Landroid/graphics/Paint;)I", "l", "z", "Landroidx/compose/ui/graphics/n5;", "i", "w", "Landroidx/compose/ui/graphics/o5;", "j", "x", "k", "y", "Landroidx/compose/ui/graphics/c3;", "g", "t", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "v", "(Landroid/graphics/Paint;Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/e4;", "u", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/e4;)V", "h", "(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;", "nativePaint", "Lkotlin/Deprecated;", "message", "Use android.graphics.Paint directly instead", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "android.graphics.Paint", "imports", "NativePaint", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPaint.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPaint.android.kt\nandroidx/compose/ui/graphics/AndroidPaint_androidKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,295:1\n34#2,4:296\n*S KotlinDebug\n*F\n+ 1 AndroidPaint.android.kt\nandroidx/compose/ui/graphics/AndroidPaint_androidKt\n*L\n41#1:296,4\n*E\n"})
public final class u0 {

    /* JADX INFO: compiled from: AndroidPaint.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f32978c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f32976a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f32977b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f32978c = iArr3;
        }
    }

    public static final void A(@qd.l Paint paint, int i10) {
        c4.f32229b.getClass();
        paint.setStyle(i10 == c4.b() ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    @Deprecated(message = "Use android.graphics.Paint directly instead", replaceWith = @ReplaceWith(expression = "android.graphics.Paint", imports = {}))
    public static /* synthetic */ void a() {
    }

    @qd.l
    public static final a4 b() {
        return new t0();
    }

    @qd.l
    public static final a4 c(@qd.l Paint paint) {
        return new t0(paint);
    }

    public static final float d(@qd.l Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final boolean e(@qd.l Paint paint) {
        return paint.isAntiAlias();
    }

    public static final long f(@qd.l Paint paint) {
        return j2.b(paint.getColor());
    }

    public static final int g(@qd.l Paint paint) {
        if (paint.isFilterBitmap()) {
            c3.f32223b.getClass();
            return c3.b();
        }
        c3.f32223b.getClass();
        return c3.d();
    }

    @qd.l
    public static final Paint h(@qd.l a4 a4Var) {
        if (!(a4Var instanceof t0)) {
            o3.b("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + ((ClassReference) Reflection.d(a4Var.getClass())).l());
        }
        return ((t0) a4Var).w();
    }

    public static final int i(@qd.l Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i10 = strokeCap == null ? -1 : a.f32977b[strokeCap.ordinal()];
        if (i10 == 1) {
            n5.f32807b.getClass();
            return n5.f32808c;
        }
        if (i10 == 2) {
            n5.f32807b.getClass();
            return n5.f32809d;
        }
        if (i10 != 3) {
            n5.f32807b.getClass();
            return n5.f32808c;
        }
        n5.f32807b.getClass();
        return n5.f32810e;
    }

    public static final int j(@qd.l Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : a.f32978c[strokeJoin.ordinal()];
        if (i10 == 1) {
            o5.f32819b.getClass();
            return o5.f32820c;
        }
        if (i10 == 2) {
            o5.f32819b.getClass();
            return o5.f32822e;
        }
        if (i10 != 3) {
            o5.f32819b.getClass();
            return o5.f32820c;
        }
        o5.f32819b.getClass();
        return o5.f32821d;
    }

    public static final float k(@qd.l Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float l(@qd.l Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final int m(@qd.l Paint paint) {
        Paint.Style style = paint.getStyle();
        if ((style == null ? -1 : a.f32976a[style.ordinal()]) == 1) {
            c4.f32229b.getClass();
            return c4.b();
        }
        c4.f32229b.getClass();
        return c4.a();
    }

    @qd.l
    public static final Paint n() {
        return new Paint(7);
    }

    public static final void o(@qd.l Paint paint, float f10) {
        paint.setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public static final void p(@qd.l Paint paint, boolean z10) {
        paint.setAntiAlias(z10);
    }

    public static final void q(@qd.l Paint paint, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            y5.f33492a.a(paint, i10);
        } else {
            paint.setXfermode(new PorterDuffXfermode(f0.d(i10)));
        }
    }

    public static final void r(@qd.l Paint paint, long j10) {
        paint.setColor(j2.t(j10));
    }

    public static final void s(@qd.l Paint paint, @qd.m i2 i2Var) {
        paint.setColorFilter(i2Var != null ? i2Var.a() : null);
    }

    public static final void t(@qd.l Paint paint, int i10) {
        c3.f32223b.getClass();
        paint.setFilterBitmap(!(i10 == c3.d()));
    }

    public static final void u(@qd.l Paint paint, @qd.m e4 e4Var) {
        w0 w0Var = (w0) e4Var;
        paint.setPathEffect(w0Var != null ? w0Var.a() : null);
    }

    public static final void v(@qd.l Paint paint, @qd.m Shader shader) {
        paint.setShader(shader);
    }

    public static final void w(@qd.l Paint paint, int i10) {
        Paint.Cap cap;
        n5.a aVar = n5.f32807b;
        aVar.getClass();
        if (i10 == n5.f32810e) {
            cap = Paint.Cap.SQUARE;
        } else {
            aVar.getClass();
            if (i10 == n5.f32809d) {
                cap = Paint.Cap.ROUND;
            } else {
                aVar.getClass();
                cap = i10 == n5.f32808c ? Paint.Cap.BUTT : Paint.Cap.BUTT;
            }
        }
        paint.setStrokeCap(cap);
    }

    public static final void x(@qd.l Paint paint, int i10) {
        Paint.Join join;
        o5.a aVar = o5.f32819b;
        aVar.getClass();
        if (i10 == o5.f32820c) {
            join = Paint.Join.MITER;
        } else {
            aVar.getClass();
            if (i10 == o5.f32822e) {
                join = Paint.Join.BEVEL;
            } else {
                aVar.getClass();
                join = i10 == o5.f32821d ? Paint.Join.ROUND : Paint.Join.MITER;
            }
        }
        paint.setStrokeJoin(join);
    }

    public static final void y(@qd.l Paint paint, float f10) {
        paint.setStrokeMiter(f10);
    }

    public static final void z(@qd.l Paint paint, float f10) {
        paint.setStrokeWidth(f10);
    }
}