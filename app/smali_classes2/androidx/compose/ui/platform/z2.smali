.class public final Landroidx/compose/ui/platform/z2;
.super Ljava/lang/Object;
.source "NestedScrollInteropConnection.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,285:1\n65#2:286\n69#2:289\n65#2:292\n65#2:295\n65#2:298\n69#2:301\n69#2:304\n69#2:307\n65#2:314\n69#2:317\n60#3:287\n70#3:290\n60#3:293\n60#3:296\n60#3:299\n70#3:302\n70#3:305\n70#3:308\n53#3,3:311\n60#3:315\n70#3:318\n23#4:288\n23#4:291\n23#4:294\n23#4:297\n23#4:300\n23#4:303\n23#4:306\n23#4:309\n23#4:316\n23#4:319\n30#5:310\n75#6:320\n75#6:321\n1047#7,6:322\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n194#1:286\n201#1:289\n205#1:292\n206#1:295\n208#1:298\n212#1:301\n213#1:304\n215#1:307\n237#1:314\n240#1:317\n194#1:287\n201#1:290\n205#1:293\n206#1:296\n208#1:299\n212#1:302\n213#1:305\n215#1:308\n218#1:311,3\n237#1:315\n240#1:318\n194#1:288\n201#1:291\n205#1:294\n206#1:297\n208#1:300\n212#1:303\n213#1:306\n215#1:309\n237#1:316\n240#1:319\n218#1:310\n278#1:320\n280#1:321\n281#1:322,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0005\u001a\u0013\u0010\u0008\u001a\u00020\u0000*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0002\u001a/\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0003*\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0019\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001aH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \"\u0018\u0010$\u001a\u00020\u0003*\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "",
        "e",
        "(F)F",
        "",
        "g",
        "(F)I",
        "offset",
        "f",
        "j",
        "(I)F",
        "n",
        "dx",
        "dy",
        "",
        "consumed",
        "Lo0/g;",
        "available",
        "l",
        "(II[IJ)J",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "m",
        "(I)I",
        "Landroidx/compose/ui/unit/d0;",
        "minFlingVelocity",
        "k",
        "(JF)I",
        "Landroid/view/View;",
        "hostView",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "i",
        "(Landroid/view/View;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/input/nestedscroll/a;",
        "a",
        "F",
        "ScrollingAxesThreshold",
        "h",
        "(J)I",
        "scrollAxes",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "NestedScrollInteropConnectionKt"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,285:1\n65#2:286\n69#2:289\n65#2:292\n65#2:295\n65#2:298\n69#2:301\n69#2:304\n69#2:307\n65#2:314\n69#2:317\n60#3:287\n70#3:290\n60#3:293\n60#3:296\n60#3:299\n70#3:302\n70#3:305\n70#3:308\n53#3,3:311\n60#3:315\n70#3:318\n23#4:288\n23#4:291\n23#4:294\n23#4:297\n23#4:300\n23#4:303\n23#4:306\n23#4:309\n23#4:316\n23#4:319\n30#5:310\n75#6:320\n75#6:321\n1047#7,6:322\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n194#1:286\n201#1:289\n205#1:292\n206#1:295\n208#1:298\n212#1:301\n213#1:304\n215#1:307\n237#1:314\n240#1:317\n194#1:287\n201#1:290\n205#1:293\n206#1:296\n208#1:299\n212#1:302\n213#1:305\n215#1:308\n218#1:311,3\n237#1:315\n240#1:318\n194#1:288\n201#1:291\n205#1:294\n206#1:297\n208#1:300\n212#1:303\n213#1:306\n215#1:309\n237#1:316\n240#1:319\n218#1:310\n278#1:320\n280#1:321\n281#1:322,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 0.5f


# direct methods
.method public static final synthetic a(J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/z2;->h(J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(II[IJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/z2;->l(II[IJ)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic c(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/z2;->m(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final d(F)F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    mul-float/2addr p0, v0

    .line 4
    return p0
.end method

.method private static final e(F)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p0, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    float-to-double v0, p0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 10
    move-result-wide v0

    .line 11
    :goto_0
    double-to-float p0, v0

    .line 12
    return p0

    .line 13
    :cond_0
    float-to-double v0, p0

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 17
    move-result-wide v0

    .line 18
    goto :goto_0
.end method

.method public static final f(F)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 4
    move-result p0

    .line 5
    mul-int/lit8 p0, p0, -0x1

    .line 7
    return p0
.end method

.method private static final g(F)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h(J)I
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p0, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 13
    move-result v0

    .line 14
    const/high16 v1, 0x3f000000    # 0.5f

    .line 16
    cmpl-float v0, v0, v1

    .line 18
    if-ltz v0, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    const-wide v2, 0xffffffffL

    .line 28
    and-long/2addr p0, v2

    .line 29
    long-to-int p0, p0

    .line 30
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 37
    move-result p0

    .line 38
    cmpl-float p0, p0, v1

    .line 40
    if-ltz p0, :cond_1

    .line 42
    or-int/lit8 p0, v0, 0x2

    .line 44
    return p0

    .line 45
    :cond_1
    return v0
.end method

.method public static final i(Landroid/view/View;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/input/nestedscroll/a;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29f9
        key = 0x40209863
        startOffset = 0x28be
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/view/View;

    .line 15
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_1

    .line 21
    const-string p3, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:278)"

    .line 23
    const v0, 0x40209863

    .line 26
    const/4 v1, -0x1

    .line 27
    invoke-static {v0, p2, v1, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 30
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroidx/compose/ui/platform/l5;

    .line 40
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 43
    move-result p3

    .line 44
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v0

    .line 48
    or-int/2addr p3, v0

    .line 49
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    if-nez p3, :cond_2

    .line 55
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 57
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 60
    move-result-object p3

    .line 61
    if-ne v0, p3, :cond_3

    .line 63
    :cond_2
    new-instance v0, Landroidx/compose/ui/platform/y2;

    .line 65
    invoke-interface {p2}, Landroidx/compose/ui/platform/l5;->k()F

    .line 68
    move-result p2

    .line 69
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/platform/y2;-><init>(Landroid/view/View;F)V

    .line 72
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 75
    :cond_3
    check-cast v0, Landroidx/compose/ui/platform/y2;

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_4

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 86
    :cond_4
    return-object v0
.end method

.method private static final j(I)F
    .locals 1

    .prologue
    .line 1
    int-to-float p0, p0

    .line 2
    const/high16 v0, -0x40800000    # -1.0f

    .line 4
    mul-float/2addr p0, v0

    .line 5
    return p0
.end method

.method private static final k(JF)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 8
    move-result v0

    .line 9
    cmpl-float v0, v0, p2

    .line 11
    if-ltz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 23
    move-result p0

    .line 24
    cmpl-float p0, p0, p2

    .line 26
    if-ltz p0, :cond_1

    .line 28
    or-int/lit8 p0, v0, 0x2

    .line 30
    return p0

    .line 31
    :cond_1
    return v0
.end method

.method private static final l(II[IJ)J
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p2, v0

    .line 4
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 7
    move-result v1

    .line 8
    const/16 v2, 0x20

    .line 10
    const/4 v3, 0x0

    .line 11
    const/high16 v4, -0x40800000    # -1.0f

    .line 13
    if-nez v1, :cond_0

    .line 15
    move v1, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    shr-long v5, p3, v2

    .line 19
    long-to-int v1, v5

    .line 20
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v1

    .line 24
    int-to-float p0, p0

    .line 25
    mul-float/2addr p0, v4

    .line 26
    sub-float/2addr v1, p0

    .line 27
    :goto_0
    const/4 p0, 0x1

    .line 28
    aget v5, p2, p0

    .line 30
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 33
    move-result v5

    .line 34
    const-wide v6, 0xffffffffL

    .line 39
    if-nez v5, :cond_1

    .line 41
    move v5, v3

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    and-long v8, p3, v6

    .line 45
    long-to-int v5, v8

    .line 46
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result v5

    .line 50
    int-to-float p1, p1

    .line 51
    mul-float/2addr p1, v4

    .line 52
    sub-float/2addr v5, p1

    .line 53
    :goto_1
    shr-long v8, p3, v2

    .line 55
    long-to-int p1, v8

    .line 56
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    move-result v8

    .line 60
    cmpl-float v8, v8, v3

    .line 62
    if-ltz v8, :cond_2

    .line 64
    aget v0, p2, v0

    .line 66
    int-to-float v0, v0

    .line 67
    mul-float/2addr v0, v4

    .line 68
    add-float/2addr v0, v1

    .line 69
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    move-result p1

    .line 73
    cmpl-float v1, v0, p1

    .line 75
    if-lez v1, :cond_3

    .line 77
    :goto_2
    move v0, p1

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    aget v0, p2, v0

    .line 81
    int-to-float v0, v0

    .line 82
    mul-float/2addr v0, v4

    .line 83
    add-float/2addr v0, v1

    .line 84
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 87
    move-result p1

    .line 88
    cmpg-float v1, v0, p1

    .line 90
    if-gez v1, :cond_3

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    :goto_3
    and-long/2addr p3, v6

    .line 94
    long-to-int p1, p3

    .line 95
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 98
    move-result p3

    .line 99
    cmpl-float p3, p3, v3

    .line 101
    if-ltz p3, :cond_4

    .line 103
    aget p0, p2, p0

    .line 105
    int-to-float p0, p0

    .line 106
    mul-float/2addr p0, v4

    .line 107
    add-float/2addr p0, v5

    .line 108
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 111
    move-result p1

    .line 112
    cmpl-float p2, p0, p1

    .line 114
    if-lez p2, :cond_5

    .line 116
    :goto_4
    move p0, p1

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    aget p0, p2, p0

    .line 120
    int-to-float p0, p0

    .line 121
    mul-float/2addr p0, v4

    .line 122
    add-float/2addr p0, v5

    .line 123
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 126
    move-result p1

    .line 127
    cmpg-float p2, p0, p1

    .line 129
    if-gez p2, :cond_5

    .line 131
    goto :goto_4

    .line 132
    :cond_5
    :goto_5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 135
    move-result p1

    .line 136
    int-to-long p1, p1

    .line 137
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 140
    move-result p0

    .line 141
    int-to-long p3, p0

    .line 142
    shl-long p0, p1, v2

    .line 144
    and-long p2, p3, v6

    .line 146
    or-long/2addr p0, p2

    .line 147
    return-wide p0
.end method

.method private static final m(I)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    move p0, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    xor-int/2addr p0, v1

    .line 17
    return p0
.end method

.method private static final n(F)F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    mul-float/2addr p0, v0

    .line 4
    return p0
.end method
