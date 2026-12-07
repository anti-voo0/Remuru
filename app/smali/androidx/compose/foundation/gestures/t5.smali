.class public final Landroidx/compose/foundation/gestures/t5;
.super Ljava/lang/Object;
.source "TransformGestureDetector.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,269:1\n134#2,2:270\n35#2,5:272\n136#2:277\n35#2,5:278\n35#2,5:288\n35#2,5:293\n65#3:283\n69#3:286\n60#4:284\n70#4:287\n23#5:285\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n*L\n116#1:270,2\n116#1:272,5\n116#1:277\n131#1:278,5\n217#1:288,5\n256#1:293,5\n162#1:283\n162#1:286\n162#1:284\n162#1:287\n162#1:285\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0080\u0001\u0010\u000e\u001a\u00020\u000c*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012`\u0010\r\u001a\\\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\n\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u0003H\u0086@\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\t*\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\t*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\t*\u00020\u0010\u00a2\u0006\u0004\u0008\u0015\u0010\u0012\u001a\u0011\u0010\u0016\u001a\u00020\u0004*\u00020\u0010\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\t*\u00020\u00102\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a1\u0010 \u001a\u00020\u0004*\u00020\u00102\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001dH\u0000\u00a2\u0006\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/n0;",
        "",
        "panZoomLock",
        "Lkotlin/Function4;",
        "Lo0/g;",
        "Lkotlin/ParameterName;",
        "name",
        "centroid",
        "pan",
        "",
        "zoom",
        "rotation",
        "",
        "onGesture",
        "m",
        "(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/s;",
        "k",
        "(Landroidx/compose/ui/input/pointer/s;)F",
        "b",
        "(J)F",
        "l",
        "j",
        "(Landroidx/compose/ui/input/pointer/s;)J",
        "useCurrent",
        "h",
        "(Landroidx/compose/ui/input/pointer/s;Z)F",
        "c",
        "(Landroidx/compose/ui/input/pointer/s;Z)J",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/input/pointer/f0;",
        "pointerInputChangeMatcher",
        "d",
        "(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;)J",
        "foundation"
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
        "SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,269:1\n134#2,2:270\n35#2,5:272\n136#2:277\n35#2,5:278\n35#2,5:288\n35#2,5:293\n65#3:283\n69#3:286\n60#4:284\n70#4:287\n23#5:285\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n*L\n116#1:270,2\n116#1:272,5\n116#1:277\n131#1:278,5\n217#1:288,5\n256#1:293,5\n162#1:283\n162#1:286\n162#1:284\n162#1:287\n162#1:285\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/t5;->g(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(J)F
    .locals 7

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
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    cmpg-float v1, v1, v2

    .line 13
    const-wide v3, 0xffffffffL

    .line 18
    if-nez v1, :cond_0

    .line 20
    and-long v5, p0, v3

    .line 22
    long-to-int v1, v5

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result v1

    .line 27
    cmpg-float v1, v1, v2

    .line 29
    if-nez v1, :cond_0

    .line 31
    return v2

    .line 32
    :cond_0
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result v0

    .line 36
    and-long/2addr p0, v3

    .line 37
    long-to-int p0, p0

    .line 38
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result p0

    .line 42
    float-to-double v0, v0

    .line 43
    float-to-double p0, p0

    .line 44
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->atan2(DD)D

    .line 47
    move-result-wide p0

    .line 48
    double-to-float p0, p0

    .line 49
    neg-float p0, p0

    .line 50
    const/high16 p1, 0x43340000    # 180.0f

    .line 52
    mul-float/2addr p0, p1

    .line 53
    const p1, 0x40490fdb    # (float)Math.PI

    .line 56
    div-float/2addr p0, p1

    .line 57
    return p0
.end method

.method public static final c(Landroidx/compose/ui/input/pointer/s;Z)J
    .locals 1
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/s5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p0, p1, v0}, Landroidx/compose/foundation/gestures/t5;->d(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final d(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;)J
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/s;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            "Ljava/lang/Boolean;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->c()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    move-object v2, p0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v3

    .line 23
    :goto_0
    if-ge v3, v2, :cond_2

    .line 25
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v5

    .line 29
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 31
    invoke-interface {p2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    check-cast v6, Ljava/lang/Boolean;

    .line 37
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_1

    .line 43
    if-eqz p1, :cond_0

    .line 45
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 48
    move-result-wide v5

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 53
    move-result-wide v5

    .line 54
    :goto_1
    invoke-static {v0, v1, v5, v6}, Lo0/g;->w(JJ)J

    .line 57
    move-result-wide v0

    .line 58
    add-int/lit8 v4, v4, 0x1

    .line 60
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    if-nez v4, :cond_3

    .line 65
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 67
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Lo0/g;->b()J

    .line 73
    move-result-wide p0

    .line 74
    return-wide p0

    .line 75
    :cond_3
    int-to-float p0, v4

    .line 76
    invoke-static {v0, v1, p0}, Lo0/g;->j(JF)J

    .line 79
    move-result-wide p0

    .line 80
    return-wide p0
.end method

.method public static synthetic e(Landroidx/compose/ui/input/pointer/s;ZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static synthetic f(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/t5;->d(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method private static final g(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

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

.method public static final h(Landroidx/compose/ui/input/pointer/s;Z)F
    .locals 8
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->b()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 21
    return v3

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 25
    move-result-object p0

    .line 26
    move-object v2, p0

    .line 27
    check-cast v2, Ljava/util/Collection;

    .line 29
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 32
    move-result v2

    .line 33
    const/4 v4, 0x0

    .line 34
    move v5, v4

    .line 35
    :goto_0
    if-ge v4, v2, :cond_3

    .line 37
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 43
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_2

    .line 49
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_2

    .line 55
    if-eqz p1, :cond_1

    .line 57
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 60
    move-result-wide v6

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 65
    move-result-wide v6

    .line 66
    :goto_1
    invoke-static {v6, v7, v0, v1}, Lo0/g;->v(JJ)J

    .line 69
    move-result-wide v6

    .line 70
    invoke-static {v6, v7}, Lo0/g;->m(J)F

    .line 73
    move-result v6

    .line 74
    add-float/2addr v6, v3

    .line 75
    add-int/lit8 v5, v5, 0x1

    .line 77
    move v3, v6

    .line 78
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    int-to-float p0, v5

    .line 82
    div-float/2addr v3, p0

    .line 83
    return v3
.end method

.method public static synthetic i(Landroidx/compose/ui/input/pointer/s;ZILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/t5;->h(Landroidx/compose/ui/input/pointer/s;Z)F

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final j(Landroidx/compose/ui/input/pointer/s;)J
    .locals 5
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 5
    move-result-wide v0

    .line 6
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->b()J

    .line 14
    move-result-wide v3

    .line 15
    invoke-static {v0, v1, v3, v4}, Lo0/g;->l(JJ)Z

    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->c()J

    .line 27
    move-result-wide v0

    .line 28
    return-wide v0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    invoke-static {p0, v2}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 33
    move-result-wide v2

    .line 34
    invoke-static {v0, v1, v2, v3}, Lo0/g;->v(JJ)J

    .line 37
    move-result-wide v0

    .line 38
    return-wide v0
.end method

.method public static final k(Landroidx/compose/ui/input/pointer/s;)F
    .locals 15
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Ljava/util/Collection;

    .line 8
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    move v4, v3

    .line 15
    :goto_0
    const/4 v5, 0x1

    .line 16
    if-ge v3, v1, :cond_1

    .line 18
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 24
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 27
    move-result v7

    .line 28
    if-eqz v7, :cond_0

    .line 30
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move v5, v2

    .line 38
    :goto_1
    add-int/2addr v4, v5

    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x2

    .line 43
    const/4 v1, 0x0

    .line 44
    if-ge v4, v0, :cond_2

    .line 46
    return v1

    .line 47
    :cond_2
    invoke-static {p0, v5}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 50
    move-result-wide v3

    .line 51
    invoke-static {p0, v2}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 54
    move-result-wide v5

    .line 55
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 58
    move-result-object p0

    .line 59
    move-object v0, p0

    .line 60
    check-cast v0, Ljava/util/Collection;

    .line 62
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 65
    move-result v0

    .line 66
    move v7, v1

    .line 67
    move v8, v7

    .line 68
    :goto_2
    if-ge v2, v0, :cond_6

    .line 70
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    move-result-object v9

    .line 74
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 76
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 79
    move-result v10

    .line 80
    if-eqz v10, :cond_5

    .line 82
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_5

    .line 88
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 91
    move-result-wide v10

    .line 92
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 95
    move-result-wide v12

    .line 96
    invoke-static {v12, v13, v5, v6}, Lo0/g;->v(JJ)J

    .line 99
    move-result-wide v12

    .line 100
    invoke-static {v10, v11, v3, v4}, Lo0/g;->v(JJ)J

    .line 103
    move-result-wide v9

    .line 104
    invoke-static {v12, v13}, Landroidx/compose/foundation/gestures/t5;->b(J)F

    .line 107
    move-result v11

    .line 108
    invoke-static {v9, v10}, Landroidx/compose/foundation/gestures/t5;->b(J)F

    .line 111
    move-result v14

    .line 112
    sub-float/2addr v14, v11

    .line 113
    invoke-static {v9, v10, v12, v13}, Lo0/g;->w(JJ)J

    .line 116
    move-result-wide v9

    .line 117
    invoke-static {v9, v10}, Lo0/g;->m(J)F

    .line 120
    move-result v9

    .line 121
    const/high16 v10, 0x40000000    # 2.0f

    .line 123
    div-float/2addr v9, v10

    .line 124
    const/high16 v10, 0x43340000    # 180.0f

    .line 126
    cmpl-float v10, v14, v10

    .line 128
    const/high16 v11, 0x43b40000    # 360.0f

    .line 130
    if-lez v10, :cond_3

    .line 132
    sub-float/2addr v14, v11

    .line 133
    goto :goto_3

    .line 134
    :cond_3
    const/high16 v10, -0x3ccc0000    # -180.0f

    .line 136
    cmpg-float v10, v14, v10

    .line 138
    if-gez v10, :cond_4

    .line 140
    add-float/2addr v14, v11

    .line 141
    :cond_4
    :goto_3
    mul-float/2addr v14, v9

    .line 142
    add-float/2addr v8, v14

    .line 143
    add-float/2addr v7, v9

    .line 144
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 146
    goto :goto_2

    .line 147
    :cond_6
    cmpg-float p0, v7, v1

    .line 149
    if-nez p0, :cond_7

    .line 151
    return v1

    .line 152
    :cond_7
    div-float/2addr v8, v7

    .line 153
    return v8
.end method

.method public static final l(Landroidx/compose/ui/input/pointer/s;)F
    .locals 3
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/t5;->h(Landroidx/compose/ui/input/pointer/s;Z)F

    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1}, Landroidx/compose/foundation/gestures/t5;->h(Landroidx/compose/ui/input/pointer/s;Z)F

    .line 10
    move-result p0

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpg-float v2, v0, v1

    .line 14
    if-nez v2, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    cmpg-float v1, p0, v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    :goto_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 23
    return p0

    .line 24
    :cond_1
    div-float/2addr v0, p0

    .line 25
    return v0
.end method

.method public static final m(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p0    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Z",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lo0/g;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/t5$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Landroidx/compose/foundation/gestures/t5$a;-><init>(ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {p0, v0, p3}, Landroidx/compose/foundation/gestures/z2;->e(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p0, p1, :cond_0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/t5;->m(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
