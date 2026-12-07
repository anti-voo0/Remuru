package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f79514o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final float f79515p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final float f79516q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f79517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private static Constructor<StaticLayout> f79518s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private static Object f79519t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f79520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f79521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79522c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79524e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f79531l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private y f79533n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79523d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f79525f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79526g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f79527h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f79528i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79529j = f79514o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f79530k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private TextUtils.TruncateAt f79532m = null;

    @c1({c1.a.LIBRARY_GROUP})
    public static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f79520a = charSequence;
        this.f79521b = textPaint;
        this.f79522c = i10;
        this.f79524e = charSequence.length();
    }

    private void b() throws StaticLayoutBuilderCompatException {
        if (f79517r) {
            return;
        }
        try {
            f79519t = this.f79531l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f79518s = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f79517r = true;
        } catch (Exception e10) {
            throw new StaticLayoutBuilderCompatException(e10);
        }
    }

    @o0
    public static StaticLayoutBuilderCompat c(@o0 CharSequence charSequence, @o0 TextPaint textPaint, @androidx.annotation.g0(from = 0) int i10) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i10);
    }

    @o0
    public StaticLayout a() throws StaticLayoutBuilderCompatException {
        if (this.f79520a == null) {
            this.f79520a = "";
        }
        int iMax = Math.max(0, this.f79522c);
        CharSequence charSequenceEllipsize = this.f79520a;
        if (this.f79526g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f79521b, iMax, this.f79532m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f79524e);
        this.f79524e = iMin;
        if (this.f79531l && this.f79526g == 1) {
            this.f79525f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f79523d, iMin, this.f79521b, iMax);
        builderObtain.setAlignment(this.f79525f);
        builderObtain.setIncludePad(this.f79530k);
        builderObtain.setTextDirection(this.f79531l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f79532m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f79526g);
        float f10 = this.f79527h;
        if (f10 != 0.0f || this.f79528i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f79528i);
        }
        if (this.f79526g > 1) {
            builderObtain.setHyphenationFrequency(this.f79529j);
        }
        y yVar = this.f79533n;
        if (yVar != null) {
            yVar.a(builderObtain);
        }
        return builderObtain.build();
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat d(@o0 Layout.Alignment alignment) {
        this.f79525f = alignment;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat e(@q0 TextUtils.TruncateAt truncateAt) {
        this.f79532m = truncateAt;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat f(@androidx.annotation.g0(from = 0) int i10) {
        this.f79524e = i10;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat g(int i10) {
        this.f79529j = i10;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat h(boolean z10) {
        this.f79530k = z10;
        return this;
    }

    @o0
    public StaticLayoutBuilderCompat i(boolean z10) {
        this.f79531l = z10;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat j(float f10, float f11) {
        this.f79527h = f10;
        this.f79528i = f11;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat k(@androidx.annotation.g0(from = 0) int i10) {
        this.f79526g = i10;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat l(@androidx.annotation.g0(from = 0) int i10) {
        this.f79523d = i10;
        return this;
    }

    @o0
    @y5.a
    public StaticLayoutBuilderCompat m(@q0 y yVar) {
        this.f79533n = yVar;
        return this;
    }
}