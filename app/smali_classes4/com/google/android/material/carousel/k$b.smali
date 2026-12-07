.class public final Lcom/google/android/material/carousel/k$b;
.super Ljava/lang/Object;
.source "KeylineState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/carousel/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field private static final j:I = -0x1

.field private static final k:F = 1.4E-45f


# instance fields
.field private final a:F

.field private final b:I

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lcom/google/android/material/carousel/k$c;

.field private e:Lcom/google/android/material/carousel/k$c;

.field private f:I

.field private g:I

.field private h:F

.field private i:I


# direct methods
.method public constructor <init>(FI)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/google/android/material/carousel/k$b;->f:I

    .line 14
    iput v0, p0, Lcom/google/android/material/carousel/k$b;->g:I

    .line 16
    const/4 v1, 0x0

    .line 17
    iput v1, p0, Lcom/google/android/material/carousel/k$b;->h:F

    .line 19
    iput v0, p0, Lcom/google/android/material/carousel/k$b;->i:I

    .line 21
    iput p1, p0, Lcom/google/android/material/carousel/k$b;->a:F

    .line 23
    iput p2, p0, Lcom/google/android/material/carousel/k$b;->b:I

    .line 25
    return-void
.end method

.method private static j(FFII)F
    .locals 0

    .prologue
    .line 1
    int-to-float p2, p2

    .line 2
    mul-float/2addr p2, p1

    .line 3
    sub-float/2addr p0, p2

    .line 4
    int-to-float p2, p3

    .line 5
    mul-float/2addr p2, p1

    .line 6
    add-float/2addr p2, p0

    .line 7
    return p2
.end method


# virtual methods
.method public a(FFF)Lcom/google/android/material/carousel/k$b;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x1

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 10
    return-object v0
.end method

.method public b(FFF)Lcom/google/android/material/carousel/k$b;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 10
    return-object v0
.end method

.method public c(FFFZ)Lcom/google/android/material/carousel/k$b;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 10
    return-object v0
.end method

.method public d(FFFZZ)Lcom/google/android/material/carousel/k$b;
    .locals 8
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 3
    div-float v0, p3, v0

    .line 5
    sub-float v1, p1, v0

    .line 7
    add-float/2addr v0, p1

    .line 8
    iget v2, p0, Lcom/google/android/material/carousel/k$b;->b:I

    .line 10
    int-to-float v3, v2

    .line 11
    cmpl-float v3, v0, v3

    .line 13
    if-lez v3, :cond_1

    .line 15
    sub-float v1, v0, p3

    .line 17
    int-to-float v2, v2

    .line 18
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 21
    move-result v1

    .line 22
    sub-float/2addr v0, v1

    .line 23
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 26
    move-result v0

    .line 27
    :cond_0
    :goto_0
    move-object v1, p0

    .line 28
    move v2, p1

    .line 29
    move v3, p2

    .line 30
    move v4, p3

    .line 31
    move v5, p4

    .line 32
    move v6, p5

    .line 33
    move v7, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    cmpg-float v2, v1, v0

    .line 38
    if-gez v2, :cond_0

    .line 40
    add-float v2, v1, p3

    .line 42
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 45
    move-result v0

    .line 46
    sub-float/2addr v1, v0

    .line 47
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 50
    move-result v0

    .line 51
    goto :goto_0

    .line 52
    :goto_1
    invoke-virtual/range {v1 .. v7}, Lcom/google/android/material/carousel/k$b;->e(FFFZZF)Lcom/google/android/material/carousel/k$b;

    .line 55
    return-object v1
.end method

.method public e(FFFZZF)Lcom/google/android/material/carousel/k$b;
    .locals 9
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v7, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    move v6, p6

    .line 10
    invoke-virtual/range {v0 .. v8}, Lcom/google/android/material/carousel/k$b;->f(FFFZZFFF)Lcom/google/android/material/carousel/k$b;

    .line 13
    return-object v0
.end method

.method public f(FFFZZFFF)Lcom/google/android/material/carousel/k$b;
    .locals 10
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p3, v0

    .line 4
    if-gtz v0, :cond_0

    .line 6
    return-object p0

    .line 7
    :cond_0
    const/4 v0, -0x1

    .line 8
    if-eqz p5, :cond_4

    .line 10
    if-nez p4, :cond_3

    .line 12
    iget v1, p0, Lcom/google/android/material/carousel/k$b;->i:I

    .line 14
    if-eq v1, v0, :cond_2

    .line 16
    if-nez v1, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    const-string p2, "Anchor keylines must be either the first or last keyline."

    .line 23
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 29
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 32
    move-result v1

    .line 33
    iput v1, p0, Lcom/google/android/material/carousel/k$b;->i:I

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string p2, "Anchor keylines cannot be focal."

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_4
    :goto_1
    new-instance v1, Lcom/google/android/material/carousel/k$c;

    .line 46
    const/4 v2, 0x1

    .line 47
    move v3, p1

    .line 48
    move v4, p2

    .line 49
    move v5, p3

    .line 50
    move v6, p5

    .line 51
    move/from16 v7, p6

    .line 53
    move/from16 v8, p7

    .line 55
    move/from16 v9, p8

    .line 57
    invoke-direct/range {v1 .. v9}, Lcom/google/android/material/carousel/k$c;-><init>(FFFFZFFF)V

    .line 60
    if-eqz p4, :cond_9

    .line 62
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 64
    if-nez p1, :cond_5

    .line 66
    iput-object v1, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 68
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 70
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lcom/google/android/material/carousel/k$b;->f:I

    .line 76
    :cond_5
    iget p1, p0, Lcom/google/android/material/carousel/k$b;->g:I

    .line 78
    if-eq p1, v0, :cond_7

    .line 80
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 82
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 85
    move-result p1

    .line 86
    iget p2, p0, Lcom/google/android/material/carousel/k$b;->g:I

    .line 88
    sub-int/2addr p1, p2

    .line 89
    const/4 p2, 0x1

    .line 90
    if-gt p1, p2, :cond_6

    .line 92
    goto :goto_2

    .line 93
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 95
    const-string p2, "Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines."

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1

    .line 101
    :cond_7
    :goto_2
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 103
    iget p1, p1, Lcom/google/android/material/carousel/k$c;->d:F

    .line 105
    cmpl-float p1, p3, p1

    .line 107
    if-nez p1, :cond_8

    .line 109
    iput-object v1, p0, Lcom/google/android/material/carousel/k$b;->e:Lcom/google/android/material/carousel/k$c;

    .line 111
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 113
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 116
    move-result p1

    .line 117
    iput p1, p0, Lcom/google/android/material/carousel/k$b;->g:I

    .line 119
    goto :goto_4

    .line 120
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 122
    const-string p2, "Keylines that are marked as focal must all have the same masked item size."

    .line 124
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    throw p1

    .line 128
    :cond_9
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 130
    if-nez p1, :cond_b

    .line 132
    iget p1, p0, Lcom/google/android/material/carousel/k$b;->h:F

    .line 134
    cmpg-float p1, p3, p1

    .line 136
    if-ltz p1, :cond_a

    .line 138
    goto :goto_3

    .line 139
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 141
    const-string p2, "Keylines before the first focal keyline must be ordered by incrementing masked item size."

    .line 143
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 146
    throw p1

    .line 147
    :cond_b
    :goto_3
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->e:Lcom/google/android/material/carousel/k$c;

    .line 149
    if-eqz p1, :cond_d

    .line 151
    iget p1, p0, Lcom/google/android/material/carousel/k$b;->h:F

    .line 153
    cmpl-float p1, p3, p1

    .line 155
    if-gtz p1, :cond_c

    .line 157
    goto :goto_4

    .line 158
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 160
    const-string p2, "Keylines after the last focal keyline must be ordered by decreasing masked item size."

    .line 162
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 165
    throw p1

    .line 166
    :cond_d
    :goto_4
    iput p3, p0, Lcom/google/android/material/carousel/k$b;->h:F

    .line 168
    iget-object p1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 170
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 173
    return-object p0
.end method

.method public g(FFFI)Lcom/google/android/material/carousel/k$b;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 10
    return-object v0
.end method

.method public h(FFFIZ)Lcom/google/android/material/carousel/k$b;
    .locals 8
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    if-lez p4, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    cmpg-float v0, p3, v0

    .line 6
    if-gtz v0, :cond_1

    .line 8
    :cond_0
    move-object v2, p0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-ge v0, p4, :cond_0

    .line 13
    int-to-float v1, v0

    .line 14
    mul-float/2addr v1, p3

    .line 15
    add-float v3, v1, p1

    .line 17
    const/4 v7, 0x0

    .line 18
    move-object v2, p0

    .line 19
    move v4, p2

    .line 20
    move v5, p3

    .line 21
    move v6, p5

    .line 22
    invoke-virtual/range {v2 .. v7}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 27
    move p2, v4

    .line 28
    move p3, v5

    .line 29
    move p5, v6

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    return-object v2
.end method

.method public i()Lcom/google/android/material/carousel/k;
    .locals 13
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v3, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 13
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_0

    .line 19
    iget-object v1, p0, Lcom/google/android/material/carousel/k$b;->c:Ljava/util/List;

    .line 21
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/android/material/carousel/k$c;

    .line 27
    new-instance v4, Lcom/google/android/material/carousel/k$c;

    .line 29
    iget-object v2, p0, Lcom/google/android/material/carousel/k$b;->d:Lcom/google/android/material/carousel/k$c;

    .line 31
    iget v2, v2, Lcom/google/android/material/carousel/k$c;->b:F

    .line 33
    iget v5, p0, Lcom/google/android/material/carousel/k$b;->a:F

    .line 35
    iget v6, p0, Lcom/google/android/material/carousel/k$b;->f:I

    .line 37
    invoke-static {v2, v5, v6, v0}, Lcom/google/android/material/carousel/k$b;->j(FFII)F

    .line 40
    move-result v5

    .line 41
    iget v6, v1, Lcom/google/android/material/carousel/k$c;->b:F

    .line 43
    iget v7, v1, Lcom/google/android/material/carousel/k$c;->c:F

    .line 45
    iget v8, v1, Lcom/google/android/material/carousel/k$c;->d:F

    .line 47
    iget-boolean v9, v1, Lcom/google/android/material/carousel/k$c;->e:Z

    .line 49
    iget v10, v1, Lcom/google/android/material/carousel/k$c;->f:F

    .line 51
    iget v11, v1, Lcom/google/android/material/carousel/k$c;->g:F

    .line 53
    iget v12, v1, Lcom/google/android/material/carousel/k$c;->h:F

    .line 55
    invoke-direct/range {v4 .. v12}, Lcom/google/android/material/carousel/k$c;-><init>(FFFFZFFF)V

    .line 58
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    add-int/lit8 v0, v0, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance v1, Lcom/google/android/material/carousel/k;

    .line 66
    iget v2, p0, Lcom/google/android/material/carousel/k$b;->a:F

    .line 68
    iget v4, p0, Lcom/google/android/material/carousel/k$b;->f:I

    .line 70
    iget v5, p0, Lcom/google/android/material/carousel/k$b;->g:I

    .line 72
    iget v6, p0, Lcom/google/android/material/carousel/k$b;->b:I

    .line 74
    const/4 v7, 0x0

    .line 75
    invoke-direct/range {v1 .. v7}, Lcom/google/android/material/carousel/k;-><init>(FLjava/util/List;IIILcom/google/android/material/carousel/k$a;)V

    .line 78
    return-object v1

    .line 79
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    const-string v1, "There must be a keyline marked as focal."

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    throw v0
.end method
