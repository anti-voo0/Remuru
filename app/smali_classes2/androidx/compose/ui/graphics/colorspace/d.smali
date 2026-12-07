.class public final Landroidx/compose/ui/graphics/colorspace/d;
.super Ljava/lang/Object;
.source "ColorSpace.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 2 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n+ 3 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,717:1\n326#2:718\n728#3:719\n1#4:720\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n401#1:718\n401#1:719\n401#1:720\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\r\u001a\'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a%\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\u0007\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0016\u001aO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001b\u001a?\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0016\u001a?\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0016\u001a!\u0010\u0014\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001d2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001dH\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008 \u0010!\u001a\u001f\u0010#\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u0008#\u0010$\u001a\u0017\u0010%\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u0008%\u0010&\u001a\u001f\u0010)\u001a\u00020\"2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u0008)\u0010*\u001a\u001f\u0010+\u001a\u00020\"2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u0008+\u0010*\u001a0\u00100\u001a\u00020,2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\u0008\u00a2\u0006\u0004\u00080\u00101\u001a0\u00102\u001a\u00020,2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\u0008\u00a2\u0006\u0004\u00082\u00101\u001a0\u00103\u001a\u00020,2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0080\u0008\u00a2\u0006\u0004\u00083\u00101\u001a\u001f\u00104\u001a\u00020\"2\u0006\u0010\'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u00084\u0010*\u001a\'\u0010\u0019\u001a\u00020\"2\u0006\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\"H\u0000\u00a2\u0006\u0004\u0008\u0019\u00108\u00a8\u00069"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/colorspace/c;",
        "source",
        "destination",
        "Landroidx/compose/ui/graphics/colorspace/r;",
        "intent",
        "Landroidx/compose/ui/graphics/colorspace/l;",
        "l",
        "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;",
        "j",
        "Landroidx/compose/ui/graphics/colorspace/o0;",
        "whitePoint",
        "Landroidx/compose/ui/graphics/colorspace/a;",
        "adaptation",
        "d",
        "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;)Landroidx/compose/ui/graphics/colorspace/c;",
        "",
        "x",
        "a",
        "b",
        "c",
        "g",
        "t",
        "(DDDDDD)D",
        "v",
        "e",
        "f",
        "u",
        "(DDDDDDDD)D",
        "w",
        "Landroidx/compose/ui/graphics/colorspace/m0;",
        "",
        "(Landroidx/compose/ui/graphics/colorspace/m0;Landroidx/compose/ui/graphics/colorspace/m0;)Z",
        "h",
        "(Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/o0;)Z",
        "",
        "i",
        "([F[F)Z",
        "m",
        "([F)[F",
        "lhs",
        "rhs",
        "n",
        "([F[F)[F",
        "p",
        "",
        "r0",
        "r1",
        "r2",
        "q",
        "([FFFF)F",
        "r",
        "s",
        "o",
        "matrix",
        "srcWhitePoint",
        "dstWhitePoint",
        "([F[F[F)[F",
        "ui-graphics"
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
        "SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 2 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n+ 3 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,717:1\n326#2:718\n728#3:719\n1#4:720\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n401#1:718\n401#1:719\n401#1:720\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(DDDDDD)D
    .locals 16

    .prologue
    .line 1
    move-wide/from16 v0, p0

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmpg-double v2, v0, v2

    .line 7
    if-gez v2, :cond_0

    .line 9
    neg-double v2, v0

    .line 10
    move-wide v4, v2

    .line 11
    :goto_0
    move-wide/from16 v6, p2

    .line 13
    move-wide/from16 v8, p4

    .line 15
    move-wide/from16 v10, p6

    .line 17
    move-wide/from16 v12, p8

    .line 19
    move-wide/from16 v14, p10

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide v4, v0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-static/range {v4 .. v15}, Landroidx/compose/ui/graphics/colorspace/d;->t(DDDDDD)D

    .line 27
    move-result-wide v2

    .line 28
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->copySign(DD)D

    .line 31
    move-result-wide v0

    .line 32
    return-wide v0
.end method

.method public static final b(DDDDDD)D
    .locals 16

    .prologue
    .line 1
    move-wide/from16 v0, p0

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmpg-double v2, v0, v2

    .line 7
    if-gez v2, :cond_0

    .line 9
    neg-double v2, v0

    .line 10
    move-wide v4, v2

    .line 11
    :goto_0
    move-wide/from16 v6, p2

    .line 13
    move-wide/from16 v8, p4

    .line 15
    move-wide/from16 v10, p6

    .line 17
    move-wide/from16 v12, p8

    .line 19
    move-wide/from16 v14, p10

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide v4, v0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-static/range {v4 .. v15}, Landroidx/compose/ui/graphics/colorspace/d;->v(DDDDDD)D

    .line 27
    move-result-wide v2

    .line 28
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->copySign(DD)D

    .line 31
    move-result-wide v0

    .line 32
    return-wide v0
.end method

.method public static final c(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;)Landroidx/compose/ui/graphics/colorspace/c;
    .locals 2
    .param p0    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/colorspace/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/compose/ui/graphics/colorspace/d;->e(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;ILjava/lang/Object;)Landroidx/compose/ui/graphics/colorspace/c;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final d(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;)Landroidx/compose/ui/graphics/colorspace/c;
    .locals 4
    .param p0    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/colorspace/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/colorspace/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/graphics/colorspace/b;->b:Landroidx/compose/ui/graphics/colorspace/b$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move-object v0, p0

    .line 21
    check-cast v0, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/j0;->a0()Landroidx/compose/ui/graphics/colorspace/o0;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1, p1}, Landroidx/compose/ui/graphics/colorspace/d;->h(Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/o0;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/o0;->g()[F

    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/colorspace/a;->d()[F

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/j0;->a0()Landroidx/compose/ui/graphics/colorspace/o0;

    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/o0;->g()[F

    .line 49
    move-result-object v1

    .line 50
    invoke-static {p2, v1, p0}, Landroidx/compose/ui/graphics/colorspace/d;->f([F[F[F)[F

    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/j0;->Z()[F

    .line 57
    move-result-object p2

    .line 58
    invoke-static {p0, p2}, Landroidx/compose/ui/graphics/colorspace/d;->n([F[F)[F

    .line 61
    move-result-object p0

    .line 62
    new-instance p2, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 64
    invoke-direct {p2, v0, p0, p1}, Landroidx/compose/ui/graphics/colorspace/j0;-><init>(Landroidx/compose/ui/graphics/colorspace/j0;[FLandroidx/compose/ui/graphics/colorspace/o0;)V

    .line 67
    return-object p2

    .line 68
    :cond_1
    :goto_0
    return-object p0
.end method

.method public static e(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;ILjava/lang/Object;)Landroidx/compose/ui/graphics/colorspace/c;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/graphics/colorspace/a;->b:Landroidx/compose/ui/graphics/colorspace/a$d;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/a;->a()Landroidx/compose/ui/graphics/colorspace/a;

    .line 13
    move-result-object p2

    .line 14
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/colorspace/d;->d(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/a;)Landroidx/compose/ui/graphics/colorspace/c;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final f([F[F[F)[F
    .locals 5
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/colorspace/d;->p([F[F)[F

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p2}, Landroidx/compose/ui/graphics/colorspace/d;->p([F[F)[F

    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x0

    .line 10
    aget v1, p2, v0

    .line 12
    aget v2, p1, v0

    .line 14
    div-float/2addr v1, v2

    .line 15
    const/4 v2, 0x1

    .line 16
    aget v3, p2, v2

    .line 18
    aget v4, p1, v2

    .line 20
    div-float/2addr v3, v4

    .line 21
    const/4 v4, 0x2

    .line 22
    aget p2, p2, v4

    .line 24
    aget p1, p1, v4

    .line 26
    div-float/2addr p2, p1

    .line 27
    const/4 p1, 0x3

    .line 28
    new-array p1, p1, [F

    .line 30
    aput v1, p1, v0

    .line 32
    aput v3, p1, v2

    .line 34
    aput p2, p1, v4

    .line 36
    invoke-static {p0}, Landroidx/compose/ui/graphics/colorspace/d;->m([F)[F

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p1, p0}, Landroidx/compose/ui/graphics/colorspace/d;->o([F[F)[F

    .line 43
    move-result-object p0

    .line 44
    invoke-static {p2, p0}, Landroidx/compose/ui/graphics/colorspace/d;->n([F[F)[F

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static final g(Landroidx/compose/ui/graphics/colorspace/m0;Landroidx/compose/ui/graphics/colorspace/m0;)Z
    .locals 6
    .param p0    # Landroidx/compose/ui/graphics/colorspace/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/colorspace/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->j()D

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->j()D

    .line 10
    move-result-wide v2

    .line 11
    sub-double/2addr v0, v2

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 15
    move-result-wide v0

    .line 16
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    .line 21
    cmpg-double v0, v0, v2

    .line 23
    if-gez v0, :cond_0

    .line 25
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->k()D

    .line 28
    move-result-wide v0

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->k()D

    .line 32
    move-result-wide v4

    .line 33
    sub-double/2addr v0, v4

    .line 34
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 37
    move-result-wide v0

    .line 38
    cmpg-double v0, v0, v2

    .line 40
    if-gez v0, :cond_0

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->l()D

    .line 45
    move-result-wide v0

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->l()D

    .line 49
    move-result-wide v4

    .line 50
    sub-double/2addr v0, v4

    .line 51
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 54
    move-result-wide v0

    .line 55
    cmpg-double v0, v0, v2

    .line 57
    if-gez v0, :cond_0

    .line 59
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->m()D

    .line 62
    move-result-wide v0

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->m()D

    .line 66
    move-result-wide v4

    .line 67
    sub-double/2addr v0, v4

    .line 68
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 71
    move-result-wide v0

    .line 72
    const-wide v4, 0x3f60624dd2f1a9fcL    # 0.002

    .line 77
    cmpg-double v0, v0, v4

    .line 79
    if-gez v0, :cond_0

    .line 81
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->n()D

    .line 84
    move-result-wide v0

    .line 85
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->n()D

    .line 88
    move-result-wide v4

    .line 89
    sub-double/2addr v0, v4

    .line 90
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 93
    move-result-wide v0

    .line 94
    cmpg-double v0, v0, v2

    .line 96
    if-gez v0, :cond_0

    .line 98
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->o()D

    .line 101
    move-result-wide v0

    .line 102
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->o()D

    .line 105
    move-result-wide v4

    .line 106
    sub-double/2addr v0, v4

    .line 107
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 110
    move-result-wide v0

    .line 111
    cmpg-double v0, v0, v2

    .line 113
    if-gez v0, :cond_0

    .line 115
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/m0;->p()D

    .line 118
    move-result-wide v0

    .line 119
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/m0;->p()D

    .line 122
    move-result-wide p0

    .line 123
    sub-double/2addr v0, p0

    .line 124
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 127
    move-result-wide p0

    .line 128
    cmpg-double p0, p0, v2

    .line 130
    if-gez p0, :cond_0

    .line 132
    const/4 p0, 0x1

    .line 133
    return p0

    .line 134
    :cond_0
    const/4 p0, 0x0

    .line 135
    return p0
.end method

.method public static final h(Landroidx/compose/ui/graphics/colorspace/o0;Landroidx/compose/ui/graphics/colorspace/o0;)Z
    .locals 3
    .param p0    # Landroidx/compose/ui/graphics/colorspace/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/colorspace/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/o0;->e()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/o0;->e()F

    .line 12
    move-result v2

    .line 13
    sub-float/2addr v1, v2

    .line 14
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 17
    move-result v1

    .line 18
    const v2, 0x3a83126f    # 0.001f

    .line 21
    cmpg-float v1, v1, v2

    .line 23
    if-gez v1, :cond_1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/o0;->f()F

    .line 28
    move-result p0

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/o0;->f()F

    .line 32
    move-result p1

    .line 33
    sub-float/2addr p0, p1

    .line 34
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 37
    move-result p0

    .line 38
    cmpg-float p0, p0, v2

    .line 40
    if-gez p0, :cond_1

    .line 42
    return v0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public static final i([F[F)Z
    .locals 6
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    array-length v1, p0

    .line 6
    const/4 v2, 0x0

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v3, v1, :cond_2

    .line 10
    aget v4, p0, v3

    .line 12
    aget v5, p1, v3

    .line 14
    invoke-static {v4, v5}, Ljava/lang/Float;->compare(FF)I

    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_1

    .line 20
    aget v4, p0, v3

    .line 22
    aget v5, p1, v3

    .line 24
    sub-float/2addr v4, v5

    .line 25
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 28
    move-result v4

    .line 29
    const v5, 0x3a83126f    # 0.001f

    .line 32
    cmpl-float v4, v4, v5

    .line 34
    if-lez v4, :cond_1

    .line 36
    return v2

    .line 37
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return v0
.end method

.method public static final j(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;
    .locals 3
    .param p0    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/c;->d()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/c;->d()I

    .line 8
    move-result v1

    .line 9
    or-int v2, v0, v1

    .line 11
    if-gez v2, :cond_0

    .line 13
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/colorspace/d;->l(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/m;->b()Landroidx/collection/a2;

    .line 21
    move-result-object v2

    .line 22
    shl-int/lit8 v1, v1, 0x6

    .line 24
    or-int/2addr v0, v1

    .line 25
    shl-int/lit8 v1, p2, 0xc

    .line 27
    or-int/2addr v0, v1

    .line 28
    invoke-virtual {v2, v0}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_1

    .line 34
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/colorspace/d;->l(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v2, v0, v1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 41
    :cond_1
    check-cast v1, Landroidx/compose/ui/graphics/colorspace/l;

    .line 43
    return-object v1
.end method

.method public static k(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;IILjava/lang/Object;)Landroidx/compose/ui/graphics/colorspace/l;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 13
    if-eqz p3, :cond_1

    .line 15
    sget-object p2, Landroidx/compose/ui/graphics/colorspace/r;->b:Landroidx/compose/ui/graphics/colorspace/r$a;

    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/r;->b()I

    .line 23
    move-result p2

    .line 24
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/colorspace/d;->j(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static final l(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)Landroidx/compose/ui/graphics/colorspace/l;
    .locals 7

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    sget-object p1, Landroidx/compose/ui/graphics/colorspace/l;->g:Landroidx/compose/ui/graphics/colorspace/l$a;

    .line 5
    invoke-virtual {p1, p0}, Landroidx/compose/ui/graphics/colorspace/l$a;->c(Landroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/colorspace/l;

    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 13
    move-result-wide v0

    .line 14
    sget-object v2, Landroidx/compose/ui/graphics/colorspace/b;->b:Landroidx/compose/ui/graphics/colorspace/b$a;

    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 22
    move-result-wide v3

    .line 23
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 40
    move-result-wide v5

    .line 41
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 47
    new-instance v0, Landroidx/compose/ui/graphics/colorspace/l$b;

    .line 49
    check-cast p0, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 51
    check-cast p1, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 53
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/compose/ui/graphics/colorspace/l$b;-><init>(Landroidx/compose/ui/graphics/colorspace/j0;Landroidx/compose/ui/graphics/colorspace/j0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 56
    return-object v0

    .line 57
    :cond_1
    new-instance v0, Landroidx/compose/ui/graphics/colorspace/l;

    .line 59
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/compose/ui/graphics/colorspace/l;-><init>(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 62
    return-object v0
.end method

.method public static final m([F)[F
    .locals 25
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 6
    const/4 v3, 0x3

    .line 7
    aget v4, v0, v3

    .line 9
    const/4 v5, 0x6

    .line 10
    aget v6, v0, v5

    .line 12
    const/4 v7, 0x1

    .line 13
    aget v8, v0, v7

    .line 15
    const/4 v9, 0x4

    .line 16
    aget v10, v0, v9

    .line 18
    const/4 v11, 0x7

    .line 19
    aget v12, v0, v11

    .line 21
    const/4 v13, 0x2

    .line 22
    aget v14, v0, v13

    .line 24
    const/4 v15, 0x5

    .line 25
    move/from16 v16, v1

    .line 27
    aget v1, v0, v15

    .line 29
    const/16 v17, 0x8

    .line 31
    move/from16 v18, v3

    .line 33
    aget v3, v0, v17

    .line 35
    mul-float v19, v10, v3

    .line 37
    mul-float v20, v12, v1

    .line 39
    sub-float v19, v19, v20

    .line 41
    mul-float v20, v12, v14

    .line 43
    mul-float v21, v8, v3

    .line 45
    sub-float v20, v20, v21

    .line 47
    mul-float v21, v8, v1

    .line 49
    mul-float v22, v10, v14

    .line 51
    sub-float v21, v21, v22

    .line 53
    mul-float v22, v2, v19

    .line 55
    mul-float v23, v4, v20

    .line 57
    add-float v23, v23, v22

    .line 59
    mul-float v22, v6, v21

    .line 61
    move/from16 v24, v5

    .line 63
    add-float v5, v22, v23

    .line 65
    array-length v0, v0

    .line 66
    new-array v0, v0, [F

    .line 68
    div-float v19, v19, v5

    .line 70
    aput v19, v0, v16

    .line 72
    div-float v20, v20, v5

    .line 74
    aput v20, v0, v7

    .line 76
    div-float v21, v21, v5

    .line 78
    aput v21, v0, v13

    .line 80
    mul-float v7, v6, v1

    .line 82
    invoke-static {v4, v3, v7, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 85
    move-result v7

    .line 86
    aput v7, v0, v18

    .line 88
    mul-float/2addr v3, v2

    .line 89
    invoke-static {v6, v14, v3, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 92
    move-result v3

    .line 93
    aput v3, v0, v9

    .line 95
    mul-float/2addr v14, v4

    .line 96
    invoke-static {v2, v1, v14, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 99
    move-result v1

    .line 100
    aput v1, v0, v15

    .line 102
    mul-float v1, v4, v12

    .line 104
    invoke-static {v6, v10, v1, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 107
    move-result v1

    .line 108
    aput v1, v0, v24

    .line 110
    mul-float/2addr v6, v8

    .line 111
    invoke-static {v2, v12, v6, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 114
    move-result v1

    .line 115
    aput v1, v0, v11

    .line 117
    mul-float/2addr v2, v10

    .line 118
    invoke-static {v4, v8, v2, v5}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 121
    move-result v1

    .line 122
    aput v1, v0, v17

    .line 124
    return-object v0
.end method

.method public static final n([F[F)[F
    .locals 21
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/16 v2, 0x9

    .line 7
    new-array v3, v2, [F

    .line 9
    array-length v4, v0

    .line 10
    if-ge v4, v2, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    array-length v4, v1

    .line 14
    if-ge v4, v2, :cond_1

    .line 16
    :goto_0
    return-object v3

    .line 17
    :cond_1
    const/4 v2, 0x0

    .line 18
    aget v4, v0, v2

    .line 20
    aget v5, v1, v2

    .line 22
    mul-float/2addr v4, v5

    .line 23
    const/4 v5, 0x3

    .line 24
    aget v6, v0, v5

    .line 26
    const/4 v7, 0x1

    .line 27
    aget v8, v1, v7

    .line 29
    mul-float v9, v6, v8

    .line 31
    add-float/2addr v9, v4

    .line 32
    const/4 v4, 0x6

    .line 33
    aget v10, v0, v4

    .line 35
    const/4 v11, 0x2

    .line 36
    aget v12, v1, v11

    .line 38
    mul-float v13, v10, v12

    .line 40
    add-float/2addr v13, v9

    .line 41
    aput v13, v3, v2

    .line 43
    aget v9, v0, v7

    .line 45
    aget v13, v1, v2

    .line 47
    mul-float/2addr v9, v13

    .line 48
    const/4 v14, 0x4

    .line 49
    aget v15, v0, v14

    .line 51
    mul-float/2addr v8, v15

    .line 52
    add-float/2addr v8, v9

    .line 53
    const/4 v9, 0x7

    .line 54
    aget v16, v0, v9

    .line 56
    mul-float v17, v16, v12

    .line 58
    add-float v17, v17, v8

    .line 60
    aput v17, v3, v7

    .line 62
    aget v8, v0, v11

    .line 64
    mul-float/2addr v8, v13

    .line 65
    const/4 v13, 0x5

    .line 66
    aget v17, v0, v13

    .line 68
    aget v18, v1, v7

    .line 70
    mul-float v18, v18, v17

    .line 72
    add-float v18, v18, v8

    .line 74
    const/16 v8, 0x8

    .line 76
    aget v19, v0, v8

    .line 78
    mul-float v12, v12, v19

    .line 80
    add-float v12, v12, v18

    .line 82
    aput v12, v3, v11

    .line 84
    aget v2, v0, v2

    .line 86
    aget v12, v1, v5

    .line 88
    mul-float/2addr v12, v2

    .line 89
    aget v18, v1, v14

    .line 91
    mul-float v6, v6, v18

    .line 93
    add-float/2addr v6, v12

    .line 94
    aget v12, v1, v13

    .line 96
    mul-float v20, v10, v12

    .line 98
    add-float v20, v20, v6

    .line 100
    aput v20, v3, v5

    .line 102
    aget v6, v0, v7

    .line 104
    aget v7, v1, v5

    .line 106
    mul-float v20, v6, v7

    .line 108
    mul-float v15, v15, v18

    .line 110
    add-float v15, v15, v20

    .line 112
    mul-float v18, v16, v12

    .line 114
    add-float v18, v18, v15

    .line 116
    aput v18, v3, v14

    .line 118
    aget v11, v0, v11

    .line 120
    mul-float/2addr v7, v11

    .line 121
    aget v15, v1, v14

    .line 123
    mul-float v17, v17, v15

    .line 125
    add-float v17, v17, v7

    .line 127
    mul-float v12, v12, v19

    .line 129
    add-float v12, v12, v17

    .line 131
    aput v12, v3, v13

    .line 133
    aget v7, v1, v4

    .line 135
    mul-float/2addr v2, v7

    .line 136
    aget v5, v0, v5

    .line 138
    aget v7, v1, v9

    .line 140
    mul-float/2addr v5, v7

    .line 141
    add-float/2addr v5, v2

    .line 142
    aget v2, v1, v8

    .line 144
    mul-float/2addr v10, v2

    .line 145
    add-float/2addr v10, v5

    .line 146
    aput v10, v3, v4

    .line 148
    aget v4, v1, v4

    .line 150
    mul-float/2addr v6, v4

    .line 151
    aget v5, v0, v14

    .line 153
    mul-float/2addr v5, v7

    .line 154
    add-float/2addr v5, v6

    .line 155
    mul-float v16, v16, v2

    .line 157
    add-float v16, v16, v5

    .line 159
    aput v16, v3, v9

    .line 161
    mul-float/2addr v11, v4

    .line 162
    aget v0, v0, v13

    .line 164
    aget v1, v1, v9

    .line 166
    mul-float/2addr v0, v1

    .line 167
    add-float/2addr v0, v11

    .line 168
    mul-float v19, v19, v2

    .line 170
    add-float v19, v19, v0

    .line 172
    aput v19, v3, v8

    .line 174
    return-object v3
.end method

.method public static final o([F[F)[F
    .locals 19
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p0, v0

    .line 4
    aget v2, p1, v0

    .line 6
    mul-float/2addr v2, v1

    .line 7
    const/4 v3, 0x1

    .line 8
    aget v4, p0, v3

    .line 10
    aget v5, p1, v3

    .line 12
    mul-float/2addr v5, v4

    .line 13
    const/4 v6, 0x2

    .line 14
    aget v7, p0, v6

    .line 16
    aget v8, p1, v6

    .line 18
    mul-float/2addr v8, v7

    .line 19
    const/4 v9, 0x3

    .line 20
    aget v10, p1, v9

    .line 22
    mul-float/2addr v10, v1

    .line 23
    const/4 v11, 0x4

    .line 24
    aget v12, p1, v11

    .line 26
    mul-float/2addr v12, v4

    .line 27
    const/4 v13, 0x5

    .line 28
    aget v14, p1, v13

    .line 30
    mul-float/2addr v14, v7

    .line 31
    const/4 v15, 0x6

    .line 32
    aget v16, p1, v15

    .line 34
    mul-float v1, v1, v16

    .line 36
    const/16 v16, 0x7

    .line 38
    aget v17, p1, v16

    .line 40
    mul-float v4, v4, v17

    .line 42
    const/16 v17, 0x8

    .line 44
    aget v18, p1, v17

    .line 46
    mul-float v7, v7, v18

    .line 48
    move/from16 v18, v0

    .line 50
    const/16 v0, 0x9

    .line 52
    new-array v0, v0, [F

    .line 54
    aput v2, v0, v18

    .line 56
    aput v5, v0, v3

    .line 58
    aput v8, v0, v6

    .line 60
    aput v10, v0, v9

    .line 62
    aput v12, v0, v11

    .line 64
    aput v14, v0, v13

    .line 66
    aput v1, v0, v15

    .line 68
    aput v4, v0, v16

    .line 70
    aput v7, v0, v17

    .line 72
    return-object v0
.end method

.method public static final p([F[F)[F
    .locals 8
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x9

    .line 4
    if-ge v0, v1, :cond_0

    .line 6
    return-object p1

    .line 7
    :cond_0
    array-length v0, p1

    .line 8
    const/4 v1, 0x3

    .line 9
    if-ge v0, v1, :cond_1

    .line 11
    return-object p1

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    aget v2, p1, v0

    .line 15
    const/4 v3, 0x1

    .line 16
    aget v4, p1, v3

    .line 18
    const/4 v5, 0x2

    .line 19
    aget v6, p1, v5

    .line 21
    aget v7, p0, v0

    .line 23
    mul-float/2addr v7, v2

    .line 24
    aget v1, p0, v1

    .line 26
    mul-float/2addr v1, v4

    .line 27
    add-float/2addr v1, v7

    .line 28
    const/4 v7, 0x6

    .line 29
    aget v7, p0, v7

    .line 31
    mul-float/2addr v7, v6

    .line 32
    add-float/2addr v7, v1

    .line 33
    aput v7, p1, v0

    .line 35
    aget v0, p0, v3

    .line 37
    mul-float/2addr v0, v2

    .line 38
    const/4 v1, 0x4

    .line 39
    aget v1, p0, v1

    .line 41
    mul-float/2addr v1, v4

    .line 42
    add-float/2addr v1, v0

    .line 43
    const/4 v0, 0x7

    .line 44
    aget v0, p0, v0

    .line 46
    mul-float/2addr v0, v6

    .line 47
    add-float/2addr v0, v1

    .line 48
    aput v0, p1, v3

    .line 50
    aget v0, p0, v5

    .line 52
    mul-float/2addr v0, v2

    .line 53
    const/4 v1, 0x5

    .line 54
    aget v1, p0, v1

    .line 56
    mul-float/2addr v1, v4

    .line 57
    add-float/2addr v1, v0

    .line 58
    const/16 v0, 0x8

    .line 60
    aget p0, p0, v0

    .line 62
    mul-float/2addr p0, v6

    .line 63
    add-float/2addr p0, v1

    .line 64
    aput p0, p1, v5

    .line 66
    return-object p1
.end method

.method public static final q([FFFF)F
    .locals 1
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget v0, p0, v0

    .line 4
    mul-float/2addr v0, p1

    .line 5
    const/4 p1, 0x3

    .line 6
    aget p1, p0, p1

    .line 8
    mul-float/2addr p1, p2

    .line 9
    add-float/2addr p1, v0

    .line 10
    const/4 p2, 0x6

    .line 11
    aget p0, p0, p2

    .line 13
    mul-float/2addr p0, p3

    .line 14
    add-float/2addr p0, p1

    .line 15
    return p0
.end method

.method public static final r([FFFF)F
    .locals 1
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p0, v0

    .line 4
    mul-float/2addr v0, p1

    .line 5
    const/4 p1, 0x4

    .line 6
    aget p1, p0, p1

    .line 8
    mul-float/2addr p1, p2

    .line 9
    add-float/2addr p1, v0

    .line 10
    const/4 p2, 0x7

    .line 11
    aget p0, p0, p2

    .line 13
    mul-float/2addr p0, p3

    .line 14
    add-float/2addr p0, p1

    .line 15
    return p0
.end method

.method public static final s([FFFF)F
    .locals 1
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    aget v0, p0, v0

    .line 4
    mul-float/2addr v0, p1

    .line 5
    const/4 p1, 0x5

    .line 6
    aget p1, p0, p1

    .line 8
    mul-float/2addr p1, p2

    .line 9
    add-float/2addr p1, v0

    .line 10
    const/16 p2, 0x8

    .line 12
    aget p0, p0, p2

    .line 14
    mul-float/2addr p0, p3

    .line 15
    add-float/2addr p0, p1

    .line 16
    return p0
.end method

.method public static final t(DDDDDD)D
    .locals 0

    .prologue
    .line 1
    mul-double/2addr p8, p6

    .line 2
    cmpl-double p8, p0, p8

    .line 4
    if-ltz p8, :cond_0

    .line 6
    const-wide/high16 p6, 0x3ff0000000000000L    # 1.0

    .line 8
    div-double/2addr p6, p10

    .line 9
    invoke-static {p0, p1, p6, p7}, Ljava/lang/Math;->pow(DD)D

    .line 12
    move-result-wide p0

    .line 13
    sub-double/2addr p0, p4

    .line 14
    div-double/2addr p0, p2

    .line 15
    return-wide p0

    .line 16
    :cond_0
    div-double/2addr p0, p6

    .line 17
    return-wide p0
.end method

.method public static final u(DDDDDDDD)D
    .locals 0

    .prologue
    .line 1
    mul-double/2addr p8, p6

    .line 2
    cmpl-double p8, p0, p8

    .line 4
    if-ltz p8, :cond_0

    .line 6
    sub-double/2addr p0, p10

    .line 7
    const-wide/high16 p6, 0x3ff0000000000000L    # 1.0

    .line 9
    div-double/2addr p6, p14

    .line 10
    invoke-static {p0, p1, p6, p7}, Ljava/lang/Math;->pow(DD)D

    .line 13
    move-result-wide p0

    .line 14
    sub-double/2addr p0, p4

    .line 15
    div-double/2addr p0, p2

    .line 16
    return-wide p0

    .line 17
    :cond_0
    sub-double/2addr p0, p12

    .line 18
    div-double/2addr p0, p6

    .line 19
    return-wide p0
.end method

.method public static final v(DDDDDD)D
    .locals 0

    .prologue
    .line 1
    cmpl-double p8, p0, p8

    .line 3
    if-ltz p8, :cond_0

    .line 5
    mul-double/2addr p2, p0

    .line 6
    add-double/2addr p2, p4

    .line 7
    invoke-static {p2, p3, p10, p11}, Ljava/lang/Math;->pow(DD)D

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0

    .line 12
    :cond_0
    mul-double/2addr p6, p0

    .line 13
    return-wide p6
.end method

.method public static final w(DDDDDDDD)D
    .locals 0

    .prologue
    .line 1
    cmpl-double p8, p0, p8

    .line 3
    if-ltz p8, :cond_0

    .line 5
    mul-double/2addr p2, p0

    .line 6
    add-double/2addr p2, p4

    .line 7
    invoke-static {p2, p3, p14, p15}, Ljava/lang/Math;->pow(DD)D

    .line 10
    move-result-wide p0

    .line 11
    add-double/2addr p0, p10

    .line 12
    return-wide p0

    .line 13
    :cond_0
    mul-double/2addr p6, p0

    .line 14
    add-double/2addr p6, p12

    .line 15
    return-wide p6
.end method
