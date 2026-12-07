package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.v0;
import androidx.compose.foundation.layout.c5;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.x1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b\"\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b&\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010.R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00101R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b6\u00101R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b7\u0010!R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010!R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b:\u00101R\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b;\u00101R\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b<\u00101R\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b=\u00101¨\u0006>"}, d2 = {"Landroidx/compose/ui/graphics/vector/w;", "Landroidx/compose/ui/graphics/vector/t;", "", "name", "", "Landroidx/compose/ui/graphics/vector/h;", "pathData", "Landroidx/compose/ui/graphics/f4;", "pathFillType", "Landroidx/compose/ui/graphics/x1;", "fill", "", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/n5;", "strokeLineCap", "Landroidx/compose/ui/graphics/o5;", "strokeLineJoin", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "<init>", "(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;FFIIFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "d", "I", "j", "Landroidx/compose/ui/graphics/x1;", "()Landroidx/compose/ui/graphics/x1;", "f", "F", "()F", "g", "l", "h", "m", "s", "n", "k", "o", "q", "x", "t", "w", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f33396p = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f33397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<h> f33398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final x1 f33400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f33401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final x1 f33402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f33403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f33404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f33405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f33406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f33407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f33408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f33409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f33410o;

    public /* synthetic */ w(String str, List list, int i10, x1 x1Var, float f10, x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i10, x1Var, f10, x1Var2, f11, f12, i11, i12, f13, f14, f15, f16);
    }

    @qd.m
    public final x1 b() {
        return this.f33400e;
    }

    public final float c() {
        return this.f33401f;
    }

    @qd.l
    public final String e() {
        return this.f33397b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w.class == obj.getClass()) {
            w wVar = (w) obj;
            return Intrinsics.g(this.f33397b, wVar.f33397b) && Intrinsics.g(this.f33400e, wVar.f33400e) && this.f33401f == wVar.f33401f && Intrinsics.g(this.f33402g, wVar.f33402g) && this.f33403h == wVar.f33403h && this.f33404i == wVar.f33404i && this.f33405j == wVar.f33405j && this.f33406k == wVar.f33406k && this.f33407l == wVar.f33407l && this.f33408m == wVar.f33408m && this.f33409n == wVar.f33409n && this.f33410o == wVar.f33410o && this.f33399d == wVar.f33399d && Intrinsics.g(this.f33398c, wVar.f33398c);
        }
        return false;
    }

    public int hashCode() {
        int iA = c5.a(this.f33398c, this.f33397b.hashCode() * 31, 31);
        x1 x1Var = this.f33400e;
        int iA2 = v0.a(this.f33401f, (iA + (x1Var != null ? x1Var.hashCode() : 0)) * 31, 31);
        x1 x1Var2 = this.f33402g;
        return Integer.hashCode(this.f33399d) + v0.a(this.f33410o, v0.a(this.f33409n, v0.a(this.f33408m, v0.a(this.f33407l, r1.a(this.f33406k, r1.a(this.f33405j, v0.a(this.f33404i, v0.a(this.f33403h, (iA2 + (x1Var2 != null ? x1Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final List<h> i() {
        return this.f33398c;
    }

    public final int j() {
        return this.f33399d;
    }

    @qd.m
    public final x1 l() {
        return this.f33402g;
    }

    public final float m() {
        return this.f33403h;
    }

    public final int n() {
        return this.f33405j;
    }

    public final int o() {
        return this.f33406k;
    }

    public final float q() {
        return this.f33407l;
    }

    public final float s() {
        return this.f33404i;
    }

    public final float t() {
        return this.f33409n;
    }

    public final float w() {
        return this.f33410o;
    }

    public final float x() {
        return this.f33408m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private w(String str, List<? extends h> list, int i10, x1 x1Var, float f10, x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        super(null);
        this.f33397b = str;
        this.f33398c = list;
        this.f33399d = i10;
        this.f33400e = x1Var;
        this.f33401f = f10;
        this.f33402g = x1Var2;
        this.f33403h = f11;
        this.f33404i = f12;
        this.f33405j = i11;
        this.f33406k = i12;
        this.f33407l = f13;
        this.f33408m = f14;
        this.f33409n = f15;
        this.f33410o = f16;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ w(java.lang.String r18, java.util.List r19, int r20, androidx.compose.ui.graphics.x1 r21, float r22, androidx.compose.ui.graphics.x1 r23, float r24, float r25, int r26, int r27, float r28, float r29, float r30, float r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
        /*
            r17 = this;
            r0 = r32
            r1 = r0 & 1
            if (r1 == 0) goto La
            java.lang.String r1 = ""
            r3 = r1
            goto Lc
        La:
            r3 = r18
        Lc:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L13
            r6 = r2
            goto L15
        L13:
            r6 = r21
        L15:
            r1 = r0 & 16
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L1d
            r7 = r4
            goto L1f
        L1d:
            r7 = r22
        L1f:
            r1 = r0 & 32
            if (r1 == 0) goto L25
            r8 = r2
            goto L27
        L25:
            r8 = r23
        L27:
            r1 = r0 & 64
            if (r1 == 0) goto L2d
            r9 = r4
            goto L2f
        L2d:
            r9 = r24
        L2f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L36
            r10 = r2
            goto L38
        L36:
            r10 = r25
        L38:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L42
            int r1 = androidx.compose.ui.graphics.vector.s.d()
            r11 = r1
            goto L44
        L42:
            r11 = r26
        L44:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L4e
            int r1 = androidx.compose.ui.graphics.vector.s.e()
            r12 = r1
            goto L50
        L4e:
            r12 = r27
        L50:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L58
            r1 = 1082130432(0x40800000, float:4.0)
            r13 = r1
            goto L5a
        L58:
            r13 = r28
        L5a:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L60
            r14 = r2
            goto L62
        L60:
            r14 = r29
        L62:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L68
            r15 = r4
            goto L6a
        L68:
            r15 = r30
        L6a:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L77
            r16 = r2
            r4 = r19
            r5 = r20
            r2 = r17
            goto L7f
        L77:
            r16 = r31
            r2 = r17
            r4 = r19
            r5 = r20
        L7f:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.w.<init>(java.lang.String, java.util.List, int, androidx.compose.ui.graphics.x1, float, androidx.compose.ui.graphics.x1, float, float, int, int, float, float, float, float, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}