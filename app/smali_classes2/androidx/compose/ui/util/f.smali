.class public final Landroidx/compose/ui/util/f;
.super Ljava/lang/Object;
.source "MathHelpers.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMathHelpers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,339:1\n69#1,6:341\n87#1,6:347\n105#1,6:353\n123#1,6:359\n306#1,4:366\n29#2:340\n23#2:365\n*S KotlinDebug\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n65#1:341,6\n83#1:347,6\n101#1:353,6\n119#1:359,6\n338#1:366,4\n31#1:340\n271#1:365\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u000e\n\u0002\u0010\u0006\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\n\u001a%\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a%\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a0\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a0\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0011\u001a$\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0005\u001a\u001c\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0016\u001a$\u0010\u0019\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0018H\u0086\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u001c\u0010\r\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0018H\u0086\u0008\u00a2\u0006\u0004\u0008\r\u0010\u001b\u001a\u001c\u0010\u001c\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0018H\u0086\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001b\u001a$\u0010\u001d\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u001c\u0010\u000f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u001f\u001a\u001c\u0010 \u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008 \u0010\u001f\u001a$\u0010!\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0086\u0008\u00a2\u0006\u0004\u0008!\u0010\"\u001a\u001c\u0010#\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0086\u0008\u00a2\u0006\u0004\u0008#\u0010$\u001a\u001c\u0010%\u001a\u00020\t*\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0086\u0008\u00a2\u0006\u0004\u0008%\u0010$\u001a\u0014\u0010\'\u001a\u00020&*\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008\'\u0010(\u001a\u0014\u0010)\u001a\u00020&*\u00020\u0018H\u0086\u0008\u00a2\u0006\u0004\u0008)\u0010*\u001a\u0015\u0010\u000c\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u000c\u0010,\u001a\u0018\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008.\u0010,\u001a\u0018\u0010/\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0086\u0008\u00a2\u0006\u0004\u0008/\u0010,\u00a8\u00060"
    }
    d2 = {
        "",
        "start",
        "stop",
        "fraction",
        "r",
        "(FFF)F",
        "",
        "s",
        "(IIF)I",
        "",
        "t",
        "(JJF)J",
        "a",
        "b",
        "c",
        "d",
        "q",
        "(FFFF)F",
        "p",
        "minimumValue",
        "maximumValue",
        "k",
        "(FF)F",
        "g",
        "",
        "j",
        "(DDD)D",
        "(DD)D",
        "f",
        "l",
        "(III)I",
        "(II)I",
        "h",
        "m",
        "(JJJ)J",
        "e",
        "(JJ)J",
        "i",
        "",
        "o",
        "(F)Z",
        "n",
        "(D)Z",
        "x",
        "(F)F",
        "normalizedDegrees",
        "v",
        "u",
        "ui-util"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMathHelpers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,339:1\n69#1,6:341\n87#1,6:347\n105#1,6:353\n123#1,6:359\n306#1,4:366\n29#2:340\n23#2:365\n*S KotlinDebug\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n65#1:341,6\n83#1:347,6\n101#1:353,6\n119#1:359,6\n338#1:366,4\n31#1:340\n271#1:365\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(F)F
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide v2, 0x1ffffffffL

    .line 11
    and-long/2addr v0, v2

    .line 12
    const/4 v2, 0x3

    .line 13
    int-to-long v2, v2

    .line 14
    div-long/2addr v0, v2

    .line 15
    long-to-int v0, v0

    .line 16
    const v1, 0x2a510554

    .line 19
    add-int/2addr v0, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v0

    .line 24
    mul-float v1, v0, v0

    .line 26
    div-float v1, p0, v1

    .line 28
    sub-float v1, v0, v1

    .line 30
    const v2, 0x3eaaaaab

    .line 33
    mul-float/2addr v1, v2

    .line 34
    sub-float/2addr v0, v1

    .line 35
    mul-float v1, v0, v0

    .line 37
    div-float/2addr p0, v1

    .line 38
    sub-float p0, v0, p0

    .line 40
    mul-float/2addr p0, v2

    .line 41
    sub-float/2addr v0, p0

    .line 42
    return v0
.end method

.method public static final b(DD)D
    .locals 1

    .prologue
    .line 1
    cmpg-double v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static final c(FF)F
    .locals 1

    .prologue
    .line 1
    cmpg-float v0, p0, p1

    .line 3
    if-gez v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    return p0
.end method

.method public static final d(II)I
    .locals 0

    .prologue
    .line 1
    if-ge p0, p1, :cond_0

    .line 3
    return p1

    .line 4
    :cond_0
    return p0
.end method

.method public static final e(JJ)J
    .locals 1

    .prologue
    .line 1
    cmp-long v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static final f(DD)D
    .locals 1

    .prologue
    .line 1
    cmpl-double v0, p0, p2

    .line 3
    if-lez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static final g(FF)F
    .locals 1

    .prologue
    .line 1
    cmpl-float v0, p0, p1

    .line 3
    if-lez v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    return p0
.end method

.method public static final h(II)I
    .locals 0

    .prologue
    .line 1
    if-le p0, p1, :cond_0

    .line 3
    return p1

    .line 4
    :cond_0
    return p0
.end method

.method public static final i(JJ)J
    .locals 1

    .prologue
    .line 1
    cmp-long v0, p0, p2

    .line 3
    if-lez v0, :cond_0

    .line 5
    return-wide p2

    .line 6
    :cond_0
    return-wide p0
.end method

.method public static final j(DDD)D
    .locals 1

    .prologue
    .line 1
    cmpg-double v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    move-wide p0, p2

    .line 6
    :cond_0
    cmpl-double p2, p0, p4

    .line 8
    if-lez p2, :cond_1

    .line 10
    return-wide p4

    .line 11
    :cond_1
    return-wide p0
.end method

.method public static final k(FFF)F
    .locals 1

    .prologue
    .line 1
    cmpg-float v0, p0, p1

    .line 3
    if-gez v0, :cond_0

    .line 5
    move p0, p1

    .line 6
    :cond_0
    cmpl-float p1, p0, p2

    .line 8
    if-lez p1, :cond_1

    .line 10
    return p2

    .line 11
    :cond_1
    return p0
.end method

.method public static final l(III)I
    .locals 0

    .prologue
    .line 1
    if-ge p0, p1, :cond_0

    .line 3
    move p0, p1

    .line 4
    :cond_0
    if-le p0, p2, :cond_1

    .line 6
    return p2

    .line 7
    :cond_1
    return p0
.end method

.method public static final m(JJJ)J
    .locals 1

    .prologue
    .line 1
    cmp-long v0, p0, p2

    .line 3
    if-gez v0, :cond_0

    .line 5
    move-wide p0, p2

    .line 6
    :cond_0
    cmp-long p2, p0, p4

    .line 8
    if-lez p2, :cond_1

    .line 10
    return-wide p4

    .line 11
    :cond_1
    return-wide p0
.end method

.method public static final n(D)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 4
    move-result-wide p0

    .line 5
    const-wide v0, 0x7fffffffffffffffL

    .line 10
    and-long/2addr p0, v0

    .line 11
    const-wide/high16 v0, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 13
    cmp-long p0, p0, v0

    .line 15
    if-gez p0, :cond_0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static final o(F)Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    move-result p0

    .line 5
    const v0, 0x7fffffff

    .line 8
    and-int/2addr p0, v0

    .line 9
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 11
    if-ge p0, v0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final p(FFFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3}, Ljava/lang/Math;->max(FF)F

    .line 4
    move-result p2

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Ljava/lang/Math;->max(FF)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final q(FFFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3}, Ljava/lang/Math;->min(FF)F

    .line 4
    move-result p2

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Ljava/lang/Math;->min(FF)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final r(FFF)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-float v0, v0

    .line 3
    sub-float/2addr v0, p2

    .line 4
    mul-float/2addr v0, p0

    .line 5
    mul-float/2addr p2, p1

    .line 6
    add-float/2addr p2, v0

    .line 7
    return p2
.end method

.method public static final s(IIF)I
    .locals 2

    .prologue
    .line 1
    sub-int/2addr p1, p0

    .line 2
    int-to-double v0, p1

    .line 3
    float-to-double p1, p2

    .line 4
    mul-double/2addr v0, p1

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 8
    move-result-wide p1

    .line 9
    long-to-int p1, p1

    .line 10
    add-int/2addr p0, p1

    .line 11
    return p0
.end method

.method public static final t(JJF)J
    .locals 2

    .prologue
    .line 1
    sub-long/2addr p2, p0

    .line 2
    long-to-double p2, p2

    .line 3
    float-to-double v0, p4

    .line 4
    mul-double/2addr p2, v0

    .line 5
    invoke-static {p2, p3}, Lkotlin/math/MathKt;->M0(D)J

    .line 8
    move-result-wide p2

    .line 9
    add-long/2addr p2, p0

    .line 10
    return-wide p2
.end method

.method public static final u(F)F
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x3e800000    # 0.25f

    .line 3
    add-float/2addr p0, v0

    .line 4
    const/high16 v0, 0x3f000000    # 0.5f

    .line 6
    add-float/2addr v0, p0

    .line 7
    float-to-double v0, v0

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float v0, v0

    .line 13
    sub-float/2addr p0, v0

    .line 14
    const/high16 v0, 0x40000000    # 2.0f

    .line 16
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 19
    move-result v1

    .line 20
    mul-float/2addr v1, v0

    .line 21
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    sub-float/2addr v0, v1

    .line 24
    const/high16 v2, 0x41000000    # 8.0f

    .line 26
    mul-float/2addr p0, v2

    .line 27
    mul-float/2addr p0, v0

    .line 28
    const/high16 v2, 0x3fa00000    # 1.25f

    .line 30
    mul-float/2addr v1, v0

    .line 31
    sub-float/2addr v2, v1

    .line 32
    div-float/2addr p0, v2

    .line 33
    return p0
.end method

.method public static final v(F)F
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 3
    add-float/2addr v0, p0

    .line 4
    float-to-double v0, v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 8
    move-result-wide v0

    .line 9
    double-to-float v0, v0

    .line 10
    sub-float/2addr p0, v0

    .line 11
    const/high16 v0, 0x40000000    # 2.0f

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result v1

    .line 17
    mul-float/2addr v1, v0

    .line 18
    const/high16 v0, 0x3f800000    # 1.0f

    .line 20
    sub-float/2addr v0, v1

    .line 21
    const/high16 v2, 0x41000000    # 8.0f

    .line 23
    mul-float/2addr p0, v2

    .line 24
    mul-float/2addr p0, v0

    .line 25
    const/high16 v2, 0x3fa00000    # 1.25f

    .line 27
    mul-float/2addr v1, v0

    .line 28
    sub-float/2addr v2, v1

    .line 29
    div-float/2addr p0, v2

    .line 30
    return p0
.end method
