package androidx.constraintlayout.compose;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionRenderDebug.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 K2\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\nJ'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\nJ'\u0010!\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\u001fJG\u0010$\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'Ja\u0010.\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062*\u0010+\u001a&\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u000e\u0018\u00010(j\u0012\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u000e\u0018\u0001`*2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b.\u0010/J=\u00100\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b0\u00101J=\u00102\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\u0013JE\u00106\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u000203¢\u0006\u0004\b6\u00107J\u001d\u0010;\u001a\u00020\b2\u0006\u00108\u001a\u00020)2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<R$\u0010C\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010J\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010M\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010>\u001a\u0004\bK\u0010@\"\u0004\bL\u0010BR$\u0010T\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010Z\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\\\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010U\u001a\u0004\b\u001d\u0010W\"\u0004\b[\u0010YR\"\u0010^\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010U\u001a\u0004\b\u001c\u0010W\"\u0004\b]\u0010YR\"\u0010a\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010U\u001a\u0004\b_\u0010W\"\u0004\b`\u0010YR\"\u0010d\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010U\u001a\u0004\bb\u0010W\"\u0004\bc\u0010YR\u0014\u0010e\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010>R\u001a\u0010i\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010k\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010f\u001a\u0004\bj\u0010hR\u001a\u0010m\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010f\u001a\u0004\bl\u0010hR\u001a\u0010o\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010f\u001a\u0004\bn\u0010hR\u001a\u0010r\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\bp\u0010f\u001a\u0004\bq\u0010hR\"\u0010y\u001a\u00020s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bt\u0010v\"\u0004\bw\u0010xR\"\u0010}\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010f\u001a\u0004\bz\u0010h\"\u0004\b{\u0010|R%\u0010\u0082\u0001\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bb\u0010\u007f\u001a\u0005\bp\u0010\u0080\u0001\"\u0005\bf\u0010\u0081\u0001R(\u0010\u0088\u0001\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bl\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R%\u0010\u008b\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bz\u0010f\u001a\u0005\b\u0089\u0001\u0010h\"\u0005\b\u008a\u0001\u0010|¨\u0006\u008c\u0001"}, d2 = {"Landroidx/constraintlayout/compose/h2;", "", "", "textSize", "<init>", "(F)V", "Landroid/graphics/Canvas;", "canvas", "", "e", "(Landroid/graphics/Canvas;)V", "", "mode", "keyFrames", "Landroidx/constraintlayout/core/motion/c;", "motionController", "layoutWidth", "layoutHeight", "m", "(Landroid/graphics/Canvas;IILandroidx/constraintlayout/core/motion/c;II)V", "x1", "y1", "x2", "y2", "n", "(Landroid/graphics/Canvas;FFFF)V", "i", "f", "x", "y", "j", "(Landroid/graphics/Canvas;FF)V", "g", "h", "viewWidth", "viewHeight", "k", "(Landroid/graphics/Canvas;FFIIII)V", "l", "(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/c;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "frameArrayList", "duration", "debugPath", "c", "(Landroid/graphics/Canvas;Ljava/util/HashMap;IIII)V", "b", "(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/c;IIII)V", "d", "", "drawPath", "drawTicks", "a", "(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/c;IIIZZ)V", "text", "Landroid/graphics/Paint;", "paint", "H", "(Ljava/lang/String;Landroid/graphics/Paint;)V", "", "[F", "B", "()[F", "S", "([F)V", "mPoints", "", "[I", "A", "()[I", "R", "([I)V", "mPathMode", "u", "M", "mKeyFramePoints", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "z", "()Landroid/graphics/Path;", "Q", "(Landroid/graphics/Path;)V", "mPath", "Landroid/graphics/Paint;", "w", "()Landroid/graphics/Paint;", "N", "(Landroid/graphics/Paint;)V", "mPaint", "P", "mPaintKeyframes", "O", "mPaintGraph", "G", "V", "mTextPaint", "r", "K", "mFillPaint", "mRectangle", "I", "D", "()I", "mRedColor", "v", "mKeyframeColor", "s", "mGraphColor", "E", "mShadowColor", "o", "q", "mDiamondSize", "Landroid/graphics/DashPathEffect;", "p", "Landroid/graphics/DashPathEffect;", "()Landroid/graphics/DashPathEffect;", "J", "(Landroid/graphics/DashPathEffect;)V", "mDashPathEffect", "t", "L", "(I)V", "mKeyFrameCount", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "(Landroid/graphics/Rect;)V", "mBounds", "Z", "C", "()Z", "T", "(Z)V", "mPresentationMode", "F", "U", "mShadowTranslate", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h2 {
    private static final int A = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final a f38033u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f38034v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f38035w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f38036x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f38037y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f38038z = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private float[] f38039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f38040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private float[] f38041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Path f38042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Paint f38043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private Paint f38044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private Paint f38045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private Paint f38046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Paint f38047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final float[] f38048j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private DashPathEffect f38054p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38055q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f38057s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f38058t;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f38049k = -21965;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f38050l = -2067046;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f38051m = -13391360;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f38052n = 1996488704;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f38053o = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Rect f38056r = new Rect();

    /* JADX INFO: compiled from: MotionRenderDebug.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/h2$a;", "", "<init>", "()V", "", "DEBUG_PATH_TICKS_PER_MS", "I", "DEBUG_SHOW_NONE", "DEBUG_SHOW_PATH", "DEBUG_SHOW_PROGRESS", "MAX_KEY_FRAMES", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public h2(float f10) {
        this.f38058t = 1;
        Paint paint = new Paint();
        this.f38043e = paint;
        paint.setAntiAlias(true);
        this.f38043e.setColor(-21965);
        this.f38043e.setStrokeWidth(2.0f);
        Paint paint2 = this.f38043e;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f38044f = paint3;
        paint3.setAntiAlias(true);
        this.f38044f.setColor(-2067046);
        this.f38044f.setStrokeWidth(2.0f);
        this.f38044f.setStyle(style);
        Paint paint4 = new Paint();
        this.f38045g = paint4;
        paint4.setAntiAlias(true);
        this.f38045g.setColor(-13391360);
        this.f38045g.setStrokeWidth(2.0f);
        this.f38045g.setStyle(style);
        Paint paint5 = new Paint();
        this.f38046h = paint5;
        paint5.setAntiAlias(true);
        this.f38046h.setColor(-13391360);
        this.f38046h.setTextSize(f10);
        this.f38048j = new float[8];
        Paint paint6 = new Paint();
        this.f38047i = paint6;
        paint6.setAntiAlias(true);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.f38054p = dashPathEffect;
        this.f38045g.setPathEffect(dashPathEffect);
        this.f38041c = new float[100];
        this.f38040b = new int[50];
        if (this.f38057s) {
            this.f38043e.setStrokeWidth(8.0f);
            this.f38047i.setStrokeWidth(8.0f);
            this.f38044f.setStrokeWidth(8.0f);
            this.f38058t = 4;
        }
    }

    private final void e(Canvas canvas) {
        float[] fArr = this.f38039a;
        Intrinsics.m(fArr);
        canvas.drawLines(fArr, this.f38043e);
    }

    private final void f(Canvas canvas) {
        int i10 = this.f38055q;
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f38040b[i11];
            if (i12 == 1) {
                z10 = true;
            }
            if (i12 == 0) {
                z11 = true;
            }
        }
        if (z10) {
            i(canvas);
        }
        if (z11) {
            g(canvas);
        }
    }

    private final void g(Canvas canvas) {
        float[] fArr = this.f38039a;
        Intrinsics.m(fArr);
        float f10 = fArr[0];
        float[] fArr2 = this.f38039a;
        Intrinsics.m(fArr2);
        float f11 = fArr2[1];
        float[] fArr3 = this.f38039a;
        Intrinsics.m(fArr3);
        Intrinsics.m(this.f38039a);
        float f12 = fArr3[r5.length - 2];
        float[] fArr4 = this.f38039a;
        Intrinsics.m(fArr4);
        float[] fArr5 = this.f38039a;
        Intrinsics.m(fArr5);
        float f13 = fArr4[fArr5.length - 1];
        canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f38045g);
        canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f38045g);
    }

    private final void h(Canvas canvas, float f10, float f11) {
        float[] fArr = this.f38039a;
        Intrinsics.m(fArr);
        float f12 = fArr[0];
        float[] fArr2 = this.f38039a;
        Intrinsics.m(fArr2);
        float f13 = fArr2[1];
        float[] fArr3 = this.f38039a;
        Intrinsics.m(fArr3);
        float[] fArr4 = this.f38039a;
        Intrinsics.m(fArr4);
        float f14 = fArr3[fArr4.length - 2];
        float[] fArr5 = this.f38039a;
        Intrinsics.m(fArr5);
        float[] fArr6 = this.f38039a;
        Intrinsics.m(fArr6);
        float f15 = fArr5[fArr6.length - 1];
        float fMin = Math.min(f12, f14);
        float fMax = Math.max(f13, f15);
        float fMin2 = f10 - Math.min(f12, f14);
        float fMax2 = Math.max(f13, f15) - f11;
        StringBuilder sb2 = new StringBuilder("");
        float f16 = 100;
        sb2.append(((int) (((double) ((f16 * fMin2) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
        String string = sb2.toString();
        H(string, this.f38046h);
        float f17 = 2;
        canvas.drawText(string, ((fMin2 / f17) - (this.f38056r.width() / 2)) + fMin, f11 - 20, this.f38046h);
        canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f38045g);
        String str = "" + (((int) (((double) ((f16 * fMax2) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
        H(str, this.f38046h);
        canvas.drawText(str, f10 + 5, fMax - ((fMax2 / f17) - (this.f38056r.height() / 2)), this.f38046h);
        canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f38045g);
    }

    private final void i(Canvas canvas) {
        float[] fArr = this.f38039a;
        Intrinsics.m(fArr);
        float f10 = fArr[0];
        float[] fArr2 = this.f38039a;
        Intrinsics.m(fArr2);
        float f11 = fArr2[1];
        float[] fArr3 = this.f38039a;
        Intrinsics.m(fArr3);
        Intrinsics.m(this.f38039a);
        float f12 = fArr3[r2.length - 2];
        float[] fArr4 = this.f38039a;
        Intrinsics.m(fArr4);
        float[] fArr5 = this.f38039a;
        Intrinsics.m(fArr5);
        canvas.drawLine(f10, f11, f12, fArr4[fArr5.length - 1], this.f38045g);
    }

    private final void j(Canvas canvas, float f10, float f11) {
        float[] fArr = this.f38039a;
        Intrinsics.m(fArr);
        float f12 = fArr[0];
        float[] fArr2 = this.f38039a;
        Intrinsics.m(fArr2);
        float f13 = fArr2[1];
        float[] fArr3 = this.f38039a;
        Intrinsics.m(fArr3);
        float[] fArr4 = this.f38039a;
        Intrinsics.m(fArr4);
        float f14 = fArr3[fArr4.length - 2];
        float[] fArr5 = this.f38039a;
        Intrinsics.m(fArr5);
        float[] fArr6 = this.f38039a;
        Intrinsics.m(fArr6);
        float f15 = fArr5[fArr6.length - 1];
        float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
        float f16 = f14 - f12;
        float f17 = f15 - f13;
        float f18 = (((f11 - f13) * f17) + ((f10 - f12) * f16)) / (fHypot * fHypot);
        float f19 = (f16 * f18) + f12;
        float f20 = (f18 * f17) + f13;
        Path path = new Path();
        path.moveTo(f10, f11);
        path.lineTo(f19, f20);
        float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
        String str = "" + (((int) ((100 * fHypot2) / fHypot)) / 100.0f);
        H(str, this.f38046h);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2) - (this.f38056r.width() / 2), -20.0f, this.f38046h);
        canvas.drawLine(f10, f11, f19, f20, this.f38045g);
    }

    private final void k(Canvas canvas, float f10, float f11, int i10, int i11, int i12, int i13) {
        StringBuilder sb2 = new StringBuilder("");
        float f12 = 100;
        sb2.append(((int) (((double) (((f10 - (i10 / 2)) * f12) / (i12 - i10))) + 0.5d)) / 100.0f);
        String string = sb2.toString();
        H(string, this.f38046h);
        float f13 = 2;
        canvas.drawText(string, ((f10 / f13) - (this.f38056r.width() / 2)) + 0.0f, f11 - 20, this.f38046h);
        canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f38045g);
        String str = "" + (((int) (((double) (((f11 - (i11 / 2)) * f12) / (i13 - i11))) + 0.5d)) / 100.0f);
        H(str, this.f38046h);
        canvas.drawText(str, f10 + 5, 0.0f - ((f11 / f13) - (this.f38056r.height() / 2)), this.f38046h);
        canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f38045g);
    }

    private final void l(Canvas canvas, androidx.constraintlayout.core.motion.c cVar) {
        Path path = this.f38042d;
        Intrinsics.m(path);
        path.reset();
        int i10 = 0;
        while (true) {
            cVar.l(i10 / 50, this.f38048j, 0);
            Path path2 = this.f38042d;
            Intrinsics.m(path2);
            float[] fArr = this.f38048j;
            path2.moveTo(fArr[0], fArr[1]);
            Path path3 = this.f38042d;
            Intrinsics.m(path3);
            float[] fArr2 = this.f38048j;
            path3.lineTo(fArr2[2], fArr2[3]);
            Path path4 = this.f38042d;
            Intrinsics.m(path4);
            float[] fArr3 = this.f38048j;
            path4.lineTo(fArr3[4], fArr3[5]);
            Path path5 = this.f38042d;
            Intrinsics.m(path5);
            float[] fArr4 = this.f38048j;
            path5.lineTo(fArr4[6], fArr4[7]);
            Path path6 = this.f38042d;
            Intrinsics.m(path6);
            path6.close();
            if (i10 == 50) {
                this.f38043e.setColor(1140850688);
                canvas.translate(2.0f, 2.0f);
                Path path7 = this.f38042d;
                Intrinsics.m(path7);
                canvas.drawPath(path7, this.f38043e);
                canvas.translate(-2.0f, -2.0f);
                this.f38043e.setColor(-65536);
                Path path8 = this.f38042d;
                Intrinsics.m(path8);
                canvas.drawPath(path8, this.f38043e);
                return;
            }
            i10++;
        }
    }

    private final void m(Canvas canvas, int i10, int i11, androidx.constraintlayout.core.motion.c cVar, int i12, int i13) {
        int iD;
        int iK;
        if (cVar.P() != null) {
            iD = cVar.P().D();
            iK = cVar.P().k();
        } else {
            iD = 0;
            iK = 0;
        }
        int i14 = i11 - 1;
        for (int i15 = 1; i15 < i14; i15++) {
            if (i10 != 4 || this.f38040b[i15 - 1] != 0) {
                float[] fArr = this.f38041c;
                int i16 = i15 * 2;
                float f10 = fArr[i16];
                float f11 = fArr[i16 + 1];
                Path path = this.f38042d;
                Intrinsics.m(path);
                path.reset();
                Path path2 = this.f38042d;
                Intrinsics.m(path2);
                path2.moveTo(f10, this.f38053o + f11);
                Path path3 = this.f38042d;
                Intrinsics.m(path3);
                path3.lineTo(this.f38053o + f10, f11);
                Path path4 = this.f38042d;
                Intrinsics.m(path4);
                path4.lineTo(f10, f11 - this.f38053o);
                Path path5 = this.f38042d;
                Intrinsics.m(path5);
                path5.lineTo(f10 - this.f38053o, f11);
                Path path6 = this.f38042d;
                Intrinsics.m(path6);
                path6.close();
                if (i10 == 4) {
                    int i17 = this.f38040b[i15 - 1];
                    if (i17 == 1) {
                        j(canvas, f10 - 0.0f, f11 - 0.0f);
                    } else if (i17 == 0) {
                        h(canvas, f10 - 0.0f, f11 - 0.0f);
                    } else if (i17 == 2) {
                        k(canvas, f10 - 0.0f, f11 - 0.0f, iD, iK, i12, i13);
                    }
                    Path path7 = this.f38042d;
                    Intrinsics.m(path7);
                    canvas.drawPath(path7, this.f38047i);
                }
                if (i10 == 2) {
                    j(canvas, f10 - 0.0f, f11 - 0.0f);
                }
                if (i10 == 3) {
                    h(canvas, f10 - 0.0f, f11 - 0.0f);
                }
                if (i10 == 6) {
                    k(canvas, f10 - 0.0f, f11 - 0.0f, iD, iK, i12, i13);
                }
                Path path8 = this.f38042d;
                Intrinsics.m(path8);
                canvas.drawPath(path8, this.f38047i);
            }
        }
        float[] fArr2 = this.f38039a;
        Intrinsics.m(fArr2);
        if (fArr2.length > 1) {
            float[] fArr3 = this.f38039a;
            Intrinsics.m(fArr3);
            float f12 = fArr3[0];
            float[] fArr4 = this.f38039a;
            Intrinsics.m(fArr4);
            canvas.drawCircle(f12, fArr4[1], 8.0f, this.f38044f);
            float[] fArr5 = this.f38039a;
            Intrinsics.m(fArr5);
            float[] fArr6 = this.f38039a;
            Intrinsics.m(fArr6);
            float f13 = fArr5[fArr6.length - 2];
            float[] fArr7 = this.f38039a;
            Intrinsics.m(fArr7);
            float[] fArr8 = this.f38039a;
            Intrinsics.m(fArr8);
            canvas.drawCircle(f13, fArr7[fArr8.length - 1], 8.0f, this.f38044f);
        }
    }

    private final void n(Canvas canvas, float f10, float f11, float f12, float f13) {
        canvas.drawRect(f10, f11, f12, f13, this.f38045g);
        canvas.drawLine(f10, f11, f12, f13, this.f38045g);
    }

    @qd.l
    public final int[] A() {
        return this.f38040b;
    }

    @qd.m
    public final float[] B() {
        return this.f38039a;
    }

    public final boolean C() {
        return this.f38057s;
    }

    public final int D() {
        return this.f38049k;
    }

    public final int E() {
        return this.f38052n;
    }

    public final int F() {
        return this.f38058t;
    }

    @qd.l
    public final Paint G() {
        return this.f38046h;
    }

    public final void H(@qd.l String str, @qd.l Paint paint) {
        paint.getTextBounds(str, 0, str.length(), this.f38056r);
    }

    public final void I(@qd.l Rect rect) {
        this.f38056r = rect;
    }

    public final void J(@qd.l DashPathEffect dashPathEffect) {
        this.f38054p = dashPathEffect;
    }

    public final void K(@qd.l Paint paint) {
        this.f38047i = paint;
    }

    public final void L(int i10) {
        this.f38055q = i10;
    }

    public final void M(@qd.l float[] fArr) {
        this.f38041c = fArr;
    }

    public final void N(@qd.l Paint paint) {
        this.f38043e = paint;
    }

    public final void O(@qd.l Paint paint) {
        this.f38045g = paint;
    }

    public final void P(@qd.l Paint paint) {
        this.f38044f = paint;
    }

    public final void Q(@qd.m Path path) {
        this.f38042d = path;
    }

    public final void R(@qd.l int[] iArr) {
        this.f38040b = iArr;
    }

    public final void S(@qd.m float[] fArr) {
        this.f38039a = fArr;
    }

    public final void T(boolean z10) {
        this.f38057s = z10;
    }

    public final void U(int i10) {
        this.f38058t = i10;
    }

    public final void V(@qd.l Paint paint) {
        this.f38046h = paint;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@qd.l Canvas canvas, @qd.l androidx.constraintlayout.core.motion.c cVar, int i10, int i11, int i12, boolean z10, boolean z11) {
        h2 h2Var;
        Canvas canvas2;
        androidx.constraintlayout.core.motion.c cVar2;
        int i13;
        int i14;
        this.f38055q = cVar.j(this.f38041c, this.f38040b, null);
        int i15 = i10 / 16;
        float[] fArr = this.f38039a;
        if (fArr != null) {
            Intrinsics.m(fArr);
            if (fArr.length != i15 * 2) {
                this.f38039a = new float[i15 * 2];
                this.f38042d = new Path();
            }
        }
        int i16 = this.f38058t;
        canvas.translate(i16, i16);
        this.f38043e.setColor(this.f38052n);
        this.f38047i.setColor(this.f38052n);
        this.f38044f.setColor(this.f38052n);
        this.f38045g.setColor(this.f38052n);
        cVar.k(this.f38039a, i15);
        if (z10) {
            e(canvas);
        }
        if (z11) {
            h2Var = this;
            canvas2 = canvas;
            cVar2 = cVar;
            i13 = i11;
            i14 = i12;
            h2Var.m(canvas2, 1, this.f38055q, cVar2, i13, i14);
        } else {
            h2Var = this;
            canvas2 = canvas;
            cVar2 = cVar;
            i13 = i11;
            i14 = i12;
        }
        h2Var.f38043e.setColor(h2Var.f38049k);
        h2Var.f38044f.setColor(h2Var.f38050l);
        h2Var.f38047i.setColor(h2Var.f38050l);
        h2Var.f38045g.setColor(h2Var.f38051m);
        int i17 = h2Var.f38058t;
        canvas2.translate(-i17, -i17);
        if (z10) {
            e(canvas2);
        }
        if (z11) {
            h2Var.m(canvas2, 1, h2Var.f38055q, cVar2, i13, i14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@qd.l Canvas canvas, @qd.l androidx.constraintlayout.core.motion.c cVar, int i10, int i11, int i12, int i13) {
        int iV = cVar.v();
        int i14 = (i11 <= 0 || iV != 0) ? iV : 1;
        if (i14 == 0) {
            return;
        }
        this.f38055q = cVar.j(this.f38041c, this.f38040b, null);
        if (i14 >= 1) {
            int i15 = i10 / 16;
            float[] fArr = this.f38039a;
            if (fArr != null) {
                Intrinsics.m(fArr);
                if (fArr.length != i15 * 2) {
                    this.f38039a = new float[i15 * 2];
                    this.f38042d = new Path();
                }
            }
            int i16 = this.f38058t;
            canvas.translate(i16, i16);
            this.f38043e.setColor(this.f38052n);
            this.f38047i.setColor(this.f38052n);
            this.f38044f.setColor(this.f38052n);
            this.f38045g.setColor(this.f38052n);
            cVar.k(this.f38039a, i15);
            d(canvas, i14, this.f38055q, cVar, i12, i13);
            this.f38043e.setColor(this.f38049k);
            this.f38044f.setColor(this.f38050l);
            this.f38047i.setColor(this.f38050l);
            this.f38045g.setColor(this.f38051m);
            int i17 = this.f38058t;
            canvas.translate(-i17, -i17);
            d(canvas, i14, this.f38055q, cVar, i12, i13);
            if (i14 == 5) {
                l(canvas, cVar);
            }
        }
    }

    public final void c(@qd.l Canvas canvas, @qd.m HashMap<String, androidx.constraintlayout.core.motion.c> map, int i10, int i11, int i12, int i13) {
        if (map == null || map.size() == 0) {
            return;
        }
        canvas.save();
        Iterator<androidx.constraintlayout.core.motion.c> it = map.values().iterator();
        while (it.hasNext()) {
            b(canvas, it.next(), i10, i11, i12, i13);
        }
        canvas.restore();
    }

    public final void d(@qd.l Canvas canvas, int i10, int i11, @qd.l androidx.constraintlayout.core.motion.c cVar, int i12, int i13) {
        if (i10 == 4) {
            f(canvas);
        }
        if (i10 == 2) {
            i(canvas);
        }
        if (i10 == 3) {
            g(canvas);
        }
        e(canvas);
        m(canvas, i10, i11, cVar, i12, i13);
    }

    @qd.l
    public final Rect o() {
        return this.f38056r;
    }

    @qd.l
    public final DashPathEffect p() {
        return this.f38054p;
    }

    public final int q() {
        return this.f38053o;
    }

    @qd.l
    public final Paint r() {
        return this.f38047i;
    }

    public final int s() {
        return this.f38051m;
    }

    public final int t() {
        return this.f38055q;
    }

    @qd.l
    public final float[] u() {
        return this.f38041c;
    }

    public final int v() {
        return this.f38050l;
    }

    @qd.l
    public final Paint w() {
        return this.f38043e;
    }

    @qd.l
    public final Paint x() {
        return this.f38045g;
    }

    @qd.l
    public final Paint y() {
        return this.f38044f;
    }

    @qd.m
    public final Path z() {
        return this.f38042d;
    }
}