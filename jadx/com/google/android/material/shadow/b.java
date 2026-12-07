package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.animation.r2;
import androidx.core.graphics.h;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f80465i = 68;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f80466j = 20;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f80467k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f80468l = new int[3];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f80469m = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f80470n = new int[4];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f80471o = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Paint f80472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Paint f80473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final Paint f80474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f80475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f80478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f80479h;

    public b() {
        this(-16777216);
    }

    public void a(@o0 Canvas canvas, @q0 Matrix matrix, @o0 RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f80478g;
        if (z10) {
            int[] iArr = f80470n;
            iArr[0] = 0;
            iArr[1] = this.f80477f;
            iArr[2] = this.f80476e;
            iArr[3] = this.f80475d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f80470n;
            iArr2[0] = 0;
            iArr2[1] = this.f80475d;
            iArr2[2] = this.f80476e;
            iArr2[3] = this.f80477f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float fA = r2.a(1.0f, f14, 2.0f, f14);
        float[] fArr = f80471o;
        fArr[1] = f14;
        fArr[2] = fA;
        this.f80473b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f80470n, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f80479h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f80473b);
        canvas.restore();
    }

    public void b(@o0 Canvas canvas, @q0 Matrix matrix, @o0 RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f80468l;
        iArr[0] = this.f80477f;
        iArr[1] = this.f80476e;
        iArr[2] = this.f80475d;
        Paint paint = this.f80474c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f80469m, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f80474c);
        canvas.restore();
    }

    public void c(@o0 Canvas canvas, @q0 Matrix matrix, @o0 RectF rectF, int i10, float f10, float f11, @o0 float[] fArr) {
        if (f11 > 0.0f) {
            f10 += f11;
            f11 = -f11;
        }
        float f12 = f10;
        float f13 = f11;
        a(canvas, matrix, rectF, i10, f12, f13);
        Path path = this.f80478g;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF, f12, f13);
        path.close();
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        canvas.drawPath(path, this.f80479h);
        canvas.drawPath(path, this.f80472a);
        canvas.restore();
    }

    @o0
    public Paint d() {
        return this.f80472a;
    }

    public void e(int i10) {
        this.f80475d = h.D(i10, 68);
        this.f80476e = h.D(i10, 20);
        this.f80477f = h.D(i10, 0);
        this.f80472a.setColor(this.f80475d);
    }

    public b(int i10) {
        this.f80478g = new Path();
        Paint paint = new Paint();
        this.f80479h = paint;
        this.f80472a = new Paint();
        e(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f80473b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f80474c = new Paint(paint2);
    }
}