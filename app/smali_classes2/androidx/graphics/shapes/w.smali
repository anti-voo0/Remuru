.class final Landroidx/graphics/shapes/w;
.super Ljava/lang/Object;
.source "RoundedPolygon.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0008\"\u0008\u0002\u0018\u00002\u00020\u0001B7\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJf\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0015\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0016\u001a\u00020\u000bH\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019JJ\u0010\u001c\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001b\u001a\u00060\u0002j\u0002`\u0003H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00170 2\u0006\u0010\u001e\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008!\u0010\"R!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008\r\u0010#\u001a\u0004\u0008$\u0010%R!\u0010\u0005\u001a\u00060\u0002j\u0002`\u00038\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010#\u001a\u0004\u0008&\u0010%R!\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008\'\u0010#\u001a\u0004\u0008(\u0010%R\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R!\u0010\u001b\u001a\u00060\u0002j\u0002`\u00038\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008-\u0010#\u001a\u0004\u0008.\u0010%R!\u00101\u001a\u00060\u0002j\u0002`\u00038\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008/\u0010#\u001a\u0004\u00080\u0010%R\u0017\u00104\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u00102\u001a\u0004\u0008)\u00103R\u0017\u00107\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00102\u001a\u0004\u00086\u00103R\u0017\u00108\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u00102\u001a\u0004\u0008-\u00103R\u0017\u0010:\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00102\u001a\u0004\u00089\u00103R\u0017\u0010=\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u00102\u001a\u0004\u0008<\u00103R,\u0010@\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0012\n\u0004\u0008<\u0010#\u001a\u0004\u0008\'\u0010%\"\u0004\u0008>\u0010?R\u0011\u0010A\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u00103\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006B"
    }
    d2 = {
        "Landroidx/graphics/shapes/w;",
        "",
        "Landroidx/collection/t;",
        "Landroidx/graphics/shapes/Point;",
        "p0",
        "p1",
        "p2",
        "Landroidx/graphics/shapes/c;",
        "rounding",
        "<init>",
        "(JJJLandroidx/graphics/shapes/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "allowedCut",
        "a",
        "(F)F",
        "actualRoundCut",
        "actualSmoothingValues",
        "corner",
        "sideStart",
        "circleSegmentIntersection",
        "otherCircleSegmentIntersection",
        "circleCenter",
        "actualR",
        "Landroidx/graphics/shapes/d;",
        "b",
        "(FFJJJJJF)Landroidx/graphics/shapes/d;",
        "d0",
        "d1",
        "s",
        "(JJJJ)Landroidx/collection/t;",
        "allowedCut0",
        "allowedCut1",
        "",
        "g",
        "(FF)Ljava/util/List;",
        "J",
        "m",
        "()J",
        "n",
        "c",
        "o",
        "d",
        "Landroidx/graphics/shapes/c;",
        "p",
        "()Landroidx/graphics/shapes/c;",
        "e",
        "i",
        "f",
        "j",
        "d2",
        "F",
        "()F",
        "cornerRadius",
        "h",
        "r",
        "smoothing",
        "cosAngle",
        "q",
        "sinAngle",
        "k",
        "l",
        "expectedRoundCut",
        "t",
        "(J)V",
        "center",
        "expectedCut",
        "graphics-shapes_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:Landroidx/graphics/shapes/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:J

.field private final f:J

.field private final g:F

.field private final h:F

.field private final i:F

.field private final j:F

.field private final k:F

.field private l:J


# direct methods
.method private constructor <init>(JJJLandroidx/graphics/shapes/c;)V
    .locals 4

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/graphics/shapes/w;->a:J

    .line 5
    iput-wide p3, p0, Landroidx/graphics/shapes/w;->b:J

    .line 6
    iput-wide p5, p0, Landroidx/graphics/shapes/w;->c:J

    .line 7
    iput-object p7, p0, Landroidx/graphics/shapes/w;->d:Landroidx/graphics/shapes/c;

    .line 8
    invoke-static {p1, p2, p3, p4}, Landroidx/graphics/shapes/r;->m(JJ)J

    move-result-wide p1

    invoke-static {p1, p2}, Landroidx/graphics/shapes/r;->g(J)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/graphics/shapes/w;->e:J

    .line 9
    invoke-static {p5, p6, p3, p4}, Landroidx/graphics/shapes/r;->m(JJ)J

    move-result-wide p3

    invoke-static {p3, p4}, Landroidx/graphics/shapes/r;->g(J)J

    move-result-wide p3

    iput-wide p3, p0, Landroidx/graphics/shapes/w;->f:J

    const/4 p5, 0x0

    if-eqz p7, :cond_0

    .line 10
    invoke-virtual {p7}, Landroidx/graphics/shapes/c;->a()F

    move-result p6

    goto :goto_0

    :cond_0
    move p6, p5

    :goto_0
    iput p6, p0, Landroidx/graphics/shapes/w;->g:F

    if-eqz p7, :cond_1

    .line 11
    invoke-virtual {p7}, Landroidx/graphics/shapes/c;->b()F

    move-result p7

    goto :goto_1

    :cond_1
    move p7, p5

    :goto_1
    iput p7, p0, Landroidx/graphics/shapes/w;->h:F

    .line 12
    invoke-static {p1, p2, p3, p4}, Landroidx/graphics/shapes/r;->f(JJ)F

    move-result p1

    iput p1, p0, Landroidx/graphics/shapes/w;->i:F

    const/4 p2, 0x1

    int-to-float p2, p2

    .line 13
    invoke-static {p1}, Landroidx/graphics/shapes/b0;->q(F)F

    move-result p3

    sub-float p3, p2, p3

    float-to-double p3, p3

    invoke-static {p3, p4}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide p3

    double-to-float p3, p3

    iput p3, p0, Landroidx/graphics/shapes/w;->j:F

    float-to-double v0, p3

    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    cmpl-double p4, v0, v2

    if-lez p4, :cond_2

    add-float/2addr p1, p2

    mul-float/2addr p1, p6

    div-float/2addr p1, p3

    goto :goto_2

    :cond_2
    move p1, p5

    .line 14
    :goto_2
    iput p1, p0, Landroidx/graphics/shapes/w;->k:F

    .line 15
    invoke-static {p5, p5}, Landroidx/collection/t;->d(FF)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/graphics/shapes/w;->l:J

    return-void
.end method

.method public synthetic constructor <init>(JJJLandroidx/graphics/shapes/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    .prologue
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v8, v0

    :goto_0
    move-object v1, p0

    move-wide v2, p1

    move-wide v4, p3

    move-wide v6, p5

    goto :goto_1

    :cond_0
    move-object/from16 v8, p7

    goto :goto_0

    .line 1
    :goto_1
    invoke-direct/range {v1 .. v8}, Landroidx/graphics/shapes/w;-><init>(JJJLandroidx/graphics/shapes/c;)V

    return-void
.end method

.method public synthetic constructor <init>(JJJLandroidx/graphics/shapes/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct/range {p0 .. p7}, Landroidx/graphics/shapes/w;-><init>(JJJLandroidx/graphics/shapes/c;)V

    return-void
.end method

.method private final a(F)F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/graphics/shapes/w;->k()F

    .line 4
    move-result v0

    .line 5
    cmpl-float v0, p1, v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    iget p1, p0, Landroidx/graphics/shapes/w;->h:F

    .line 11
    return p1

    .line 12
    :cond_0
    iget v0, p0, Landroidx/graphics/shapes/w;->k:F

    .line 14
    cmpl-float v1, p1, v0

    .line 16
    if-lez v1, :cond_1

    .line 18
    iget v1, p0, Landroidx/graphics/shapes/w;->h:F

    .line 20
    sub-float/2addr p1, v0

    .line 21
    mul-float/2addr p1, v1

    .line 22
    invoke-virtual {p0}, Landroidx/graphics/shapes/w;->k()F

    .line 25
    move-result v0

    .line 26
    iget v1, p0, Landroidx/graphics/shapes/w;->k:F

    .line 28
    sub-float/2addr v0, v1

    .line 29
    div-float/2addr p1, v0

    .line 30
    return p1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method private final b(FFJJJJJF)Landroidx/graphics/shapes/d;
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move-wide/from16 v1, p3

    .line 5
    move-wide/from16 v3, p11

    .line 7
    move-wide/from16 v5, p5

    .line 9
    invoke-static {v5, v6, v1, v2}, Landroidx/graphics/shapes/r;->m(JJ)J

    .line 12
    move-result-wide v7

    .line 13
    invoke-static {v7, v8}, Landroidx/graphics/shapes/r;->g(J)J

    .line 16
    move-result-wide v7

    .line 17
    move/from16 v9, p1

    .line 19
    invoke-static {v7, v8, v9}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 22
    move-result-wide v9

    .line 23
    const/4 v11, 0x1

    .line 24
    int-to-float v11, v11

    .line 25
    add-float/2addr v11, v0

    .line 26
    invoke-static {v9, v10, v11}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 29
    move-result-wide v9

    .line 30
    invoke-static {v1, v2, v9, v10}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 33
    move-result-wide v9

    .line 34
    invoke-static/range {p7 .. p10}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 37
    move-result-wide v1

    .line 38
    const/high16 v11, 0x40000000    # 2.0f

    .line 40
    invoke-static {v1, v2, v11}, Landroidx/graphics/shapes/r;->d(JF)J

    .line 43
    move-result-wide v1

    .line 44
    move-wide/from16 v12, p7

    .line 46
    invoke-static {v12, v13, v1, v2, v0}, Landroidx/graphics/shapes/r;->l(JJF)J

    .line 49
    move-result-wide v0

    .line 50
    invoke-static {v0, v1}, Landroidx/graphics/shapes/r;->j(J)F

    .line 53
    move-result v2

    .line 54
    invoke-static {v3, v4}, Landroidx/graphics/shapes/r;->j(J)F

    .line 57
    move-result v14

    .line 58
    sub-float/2addr v2, v14

    .line 59
    invoke-static {v0, v1}, Landroidx/graphics/shapes/r;->k(J)F

    .line 62
    move-result v0

    .line 63
    invoke-static {v3, v4}, Landroidx/graphics/shapes/r;->k(J)F

    .line 66
    move-result v1

    .line 67
    sub-float/2addr v0, v1

    .line 68
    invoke-static {v2, v0}, Landroidx/graphics/shapes/b0;->d(FF)J

    .line 71
    move-result-wide v0

    .line 72
    move/from16 v2, p13

    .line 74
    invoke-static {v0, v1, v2}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 77
    move-result-wide v0

    .line 78
    invoke-static {v3, v4, v0, v1}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 81
    move-result-wide v0

    .line 82
    invoke-static {v0, v1, v3, v4}, Landroidx/graphics/shapes/r;->m(JJ)J

    .line 85
    move-result-wide v2

    .line 86
    invoke-static {v2, v3}, Landroidx/graphics/shapes/b0;->p(J)J

    .line 89
    move-result-wide v2

    .line 90
    move-wide v15, v7

    .line 91
    move-wide v7, v2

    .line 92
    move-wide v3, v15

    .line 93
    move-wide v15, v0

    .line 94
    move-object/from16 v0, p0

    .line 96
    move-wide v1, v5

    .line 97
    move-wide v5, v15

    .line 98
    invoke-direct/range {v0 .. v8}, Landroidx/graphics/shapes/w;->s(JJJJ)Landroidx/collection/t;

    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_0

    .line 104
    iget-wide v0, v1, Landroidx/collection/t;->a:J

    .line 106
    move-wide v12, v0

    .line 107
    :cond_0
    invoke-static {v12, v13, v11}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 110
    move-result-wide v0

    .line 111
    invoke-static {v9, v10, v0, v1}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 114
    move-result-wide v0

    .line 115
    const/high16 v2, 0x40400000    # 3.0f

    .line 117
    invoke-static {v0, v1, v2}, Landroidx/graphics/shapes/r;->d(JF)J

    .line 120
    move-result-wide v0

    .line 121
    new-instance v2, Landroidx/graphics/shapes/d;

    .line 123
    const/4 v3, 0x0

    .line 124
    move-wide/from16 p4, v0

    .line 126
    move-object/from16 p1, v2

    .line 128
    move-object/from16 p10, v3

    .line 130
    move-wide/from16 p8, v5

    .line 132
    move-wide/from16 p2, v9

    .line 134
    move-wide/from16 p6, v12

    .line 136
    invoke-direct/range {p1 .. p10}, Landroidx/graphics/shapes/d;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 139
    move-object/from16 v0, p1

    .line 141
    return-object v0
.end method

.method public static synthetic h(Landroidx/graphics/shapes/w;FFILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/graphics/shapes/w;->g(FF)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final s(JJJJ)Landroidx/collection/t;
    .locals 4

    .prologue
    .line 1
    invoke-static {p7, p8}, Landroidx/graphics/shapes/b0;->p(J)J

    .line 4
    move-result-wide p7

    .line 5
    invoke-static {p3, p4, p7, p8}, Landroidx/graphics/shapes/r;->f(JJ)F

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 12
    move-result v1

    .line 13
    const v2, 0x38d1b717    # 1.0E-4f

    .line 16
    cmpg-float v1, v1, v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-gez v1, :cond_0

    .line 21
    return-object v3

    .line 22
    :cond_0
    invoke-static {p5, p6, p1, p2}, Landroidx/graphics/shapes/r;->m(JJ)J

    .line 25
    move-result-wide p5

    .line 26
    invoke-static {p5, p6, p7, p8}, Landroidx/graphics/shapes/r;->f(JJ)F

    .line 29
    move-result p5

    .line 30
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 33
    move-result p6

    .line 34
    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    .line 37
    move-result p7

    .line 38
    mul-float/2addr p7, v2

    .line 39
    cmpg-float p6, p6, p7

    .line 41
    if-gez p6, :cond_1

    .line 43
    return-object v3

    .line 44
    :cond_1
    div-float/2addr p5, v0

    .line 45
    invoke-static {p3, p4, p5}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 48
    move-result-wide p3

    .line 49
    invoke-static {p1, p2, p3, p4}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 52
    move-result-wide p1

    .line 53
    invoke-static {p1, p2}, Landroidx/collection/t;->a(J)Landroidx/collection/t;

    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method


# virtual methods
.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->l:J

    .line 3
    return-wide v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/w;->g:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/w;->i:F

    .line 3
    return v0
.end method

.method public final f(F)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Ljava/util/List<",
            "Landroidx/graphics/shapes/d;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, p1, v2, v0, v1}, Landroidx/graphics/shapes/w;->h(Landroidx/graphics/shapes/w;FFILjava/lang/Object;)Ljava/util/List;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final g(FF)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF)",
            "Ljava/util/List<",
            "Landroidx/graphics/shapes/d;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->min(FF)F

    .line 6
    move-result v1

    .line 7
    iget v2, v0, Landroidx/graphics/shapes/w;->k:F

    .line 9
    const v3, 0x38d1b717    # 1.0E-4f

    .line 12
    cmpg-float v4, v2, v3

    .line 14
    if-ltz v4, :cond_1

    .line 16
    cmpg-float v4, v1, v3

    .line 18
    if-ltz v4, :cond_1

    .line 20
    iget v4, v0, Landroidx/graphics/shapes/w;->g:F

    .line 22
    cmpg-float v3, v4, v3

    .line 24
    if-gez v3, :cond_0

    .line 26
    goto/16 :goto_0

    .line 28
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 31
    move-result v1

    .line 32
    invoke-direct/range {p0 .. p1}, Landroidx/graphics/shapes/w;->a(F)F

    .line 35
    move-result v2

    .line 36
    move/from16 v3, p2

    .line 38
    invoke-direct {v0, v3}, Landroidx/graphics/shapes/w;->a(F)F

    .line 41
    move-result v14

    .line 42
    iget v3, v0, Landroidx/graphics/shapes/w;->g:F

    .line 44
    mul-float/2addr v3, v1

    .line 45
    iget v4, v0, Landroidx/graphics/shapes/w;->k:F

    .line 47
    div-float v13, v3, v4

    .line 49
    invoke-static {v13}, Landroidx/graphics/shapes/b0;->q(F)F

    .line 52
    move-result v3

    .line 53
    mul-float v4, v1, v1

    .line 55
    add-float/2addr v4, v3

    .line 56
    float-to-double v3, v4

    .line 57
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 60
    move-result-wide v3

    .line 61
    double-to-float v3, v3

    .line 62
    iget-wide v4, v0, Landroidx/graphics/shapes/w;->b:J

    .line 64
    iget-wide v6, v0, Landroidx/graphics/shapes/w;->e:J

    .line 66
    iget-wide v8, v0, Landroidx/graphics/shapes/w;->f:J

    .line 68
    invoke-static {v6, v7, v8, v9}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 71
    move-result-wide v6

    .line 72
    const/high16 v8, 0x40000000    # 2.0f

    .line 74
    invoke-static {v6, v7, v8}, Landroidx/graphics/shapes/r;->d(JF)J

    .line 77
    move-result-wide v6

    .line 78
    invoke-static {v6, v7}, Landroidx/graphics/shapes/r;->g(J)J

    .line 81
    move-result-wide v6

    .line 82
    invoke-static {v6, v7, v3}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 85
    move-result-wide v6

    .line 86
    invoke-static {v4, v5, v6, v7}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 89
    move-result-wide v3

    .line 90
    iput-wide v3, v0, Landroidx/graphics/shapes/w;->l:J

    .line 92
    iget-wide v3, v0, Landroidx/graphics/shapes/w;->b:J

    .line 94
    iget-wide v5, v0, Landroidx/graphics/shapes/w;->e:J

    .line 96
    invoke-static {v5, v6, v1}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-static {v3, v4, v5, v6}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 103
    move-result-wide v7

    .line 104
    iget-wide v3, v0, Landroidx/graphics/shapes/w;->b:J

    .line 106
    iget-wide v5, v0, Landroidx/graphics/shapes/w;->f:J

    .line 108
    invoke-static {v5, v6, v1}, Landroidx/graphics/shapes/r;->p(JF)J

    .line 111
    move-result-wide v5

    .line 112
    invoke-static {v3, v4, v5, v6}, Landroidx/graphics/shapes/r;->n(JJ)J

    .line 115
    move-result-wide v9

    .line 116
    iget-wide v3, v0, Landroidx/graphics/shapes/w;->b:J

    .line 118
    iget-wide v5, v0, Landroidx/graphics/shapes/w;->a:J

    .line 120
    iget-wide v11, v0, Landroidx/graphics/shapes/w;->l:J

    .line 122
    invoke-direct/range {v0 .. v13}, Landroidx/graphics/shapes/w;->b(FFJJJJJF)Landroidx/graphics/shapes/d;

    .line 125
    move-result-object v15

    .line 126
    iget-wide v3, v0, Landroidx/graphics/shapes/w;->b:J

    .line 128
    iget-wide v5, v0, Landroidx/graphics/shapes/w;->c:J

    .line 130
    iget-wide v11, v0, Landroidx/graphics/shapes/w;->l:J

    .line 132
    move-wide/from16 v16, v9

    .line 134
    move-wide v9, v7

    .line 135
    move-wide/from16 v7, v16

    .line 137
    move v2, v14

    .line 138
    invoke-direct/range {v0 .. v13}, Landroidx/graphics/shapes/w;->b(FFJJJJJF)Landroidx/graphics/shapes/d;

    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Landroidx/graphics/shapes/d;->q()Landroidx/graphics/shapes/d;

    .line 145
    move-result-object v1

    .line 146
    sget-object v2, Landroidx/graphics/shapes/d;->b:Landroidx/graphics/shapes/d$a;

    .line 148
    iget-wide v3, v0, Landroidx/graphics/shapes/w;->l:J

    .line 150
    invoke-static {v3, v4}, Landroidx/graphics/shapes/r;->j(J)F

    .line 153
    move-result v3

    .line 154
    iget-wide v4, v0, Landroidx/graphics/shapes/w;->l:J

    .line 156
    invoke-static {v4, v5}, Landroidx/graphics/shapes/r;->k(J)F

    .line 159
    move-result v4

    .line 160
    invoke-virtual {v15}, Landroidx/graphics/shapes/d;->h()F

    .line 163
    move-result v5

    .line 164
    invoke-virtual {v15}, Landroidx/graphics/shapes/d;->i()F

    .line 167
    move-result v6

    .line 168
    invoke-virtual {v1}, Landroidx/graphics/shapes/d;->f()F

    .line 171
    move-result v7

    .line 172
    invoke-virtual {v1}, Landroidx/graphics/shapes/d;->g()F

    .line 175
    move-result v8

    .line 176
    invoke-virtual/range {v2 .. v8}, Landroidx/graphics/shapes/d$a;->a(FFFFFF)Landroidx/graphics/shapes/d;

    .line 179
    move-result-object v2

    .line 180
    filled-new-array {v15, v2, v1}, [Landroidx/graphics/shapes/d;

    .line 183
    move-result-object v1

    .line 184
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 187
    move-result-object v1

    .line 188
    return-object v1

    .line 189
    :cond_1
    :goto_0
    iget-wide v1, v0, Landroidx/graphics/shapes/w;->b:J

    .line 191
    iput-wide v1, v0, Landroidx/graphics/shapes/w;->l:J

    .line 193
    sget-object v3, Landroidx/graphics/shapes/d;->b:Landroidx/graphics/shapes/d$a;

    .line 195
    invoke-static {v1, v2}, Landroidx/graphics/shapes/r;->j(J)F

    .line 198
    move-result v1

    .line 199
    iget-wide v4, v0, Landroidx/graphics/shapes/w;->b:J

    .line 201
    invoke-static {v4, v5}, Landroidx/graphics/shapes/r;->k(J)F

    .line 204
    move-result v2

    .line 205
    iget-wide v4, v0, Landroidx/graphics/shapes/w;->b:J

    .line 207
    invoke-static {v4, v5}, Landroidx/graphics/shapes/r;->j(J)F

    .line 210
    move-result v4

    .line 211
    iget-wide v5, v0, Landroidx/graphics/shapes/w;->b:J

    .line 213
    invoke-static {v5, v6}, Landroidx/graphics/shapes/r;->k(J)F

    .line 216
    move-result v5

    .line 217
    invoke-virtual {v3, v1, v2, v4, v5}, Landroidx/graphics/shapes/d$a;->b(FFFF)Landroidx/graphics/shapes/d;

    .line 220
    move-result-object v1

    .line 221
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 224
    move-result-object v1

    .line 225
    return-object v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->e:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->f:J

    .line 3
    return-wide v0
.end method

.method public final k()F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-float v0, v0

    .line 3
    iget v1, p0, Landroidx/graphics/shapes/w;->h:F

    .line 5
    add-float/2addr v0, v1

    .line 6
    iget v1, p0, Landroidx/graphics/shapes/w;->k:F

    .line 8
    mul-float/2addr v0, v1

    .line 9
    return v0
.end method

.method public final l()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/w;->k:F

    .line 3
    return v0
.end method

.method public final m()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->a:J

    .line 3
    return-wide v0
.end method

.method public final n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->b:J

    .line 3
    return-wide v0
.end method

.method public final o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/w;->c:J

    .line 3
    return-wide v0
.end method

.method public final p()Landroidx/graphics/shapes/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/graphics/shapes/w;->d:Landroidx/graphics/shapes/c;

    .line 3
    return-object v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/w;->j:F

    .line 3
    return v0
.end method

.method public final r()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/w;->h:F

    .line 3
    return v0
.end method

.method public final t(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/graphics/shapes/w;->l:J

    .line 3
    return-void
.end method
