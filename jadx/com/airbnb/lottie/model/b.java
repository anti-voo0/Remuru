package com.airbnb.lottie.model;

import android.graphics.PointF;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;

/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f70409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f70410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f70411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f70412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f70413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f70414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f70415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    public int f70416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public int f70417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f70418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f70419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    public PointF f70420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    public PointF f70421m;

    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, @l int i11, @l int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, @l int i11, @l int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f70409a = str;
        this.f70410b = str2;
        this.f70411c = f10;
        this.f70412d = aVar;
        this.f70413e = i10;
        this.f70414f = f11;
        this.f70415g = f12;
        this.f70416h = i11;
        this.f70417i = i12;
        this.f70418j = f13;
        this.f70419k = z10;
        this.f70420l = pointF;
        this.f70421m = pointF2;
    }

    public int hashCode() {
        int iOrdinal = ((this.f70412d.ordinal() + (((int) (k0.a(this.f70410b, this.f70409a.hashCode() * 31, 31) + this.f70411c)) * 31)) * 31) + this.f70413e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f70414f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f70416h;
    }

    public b() {
    }
}