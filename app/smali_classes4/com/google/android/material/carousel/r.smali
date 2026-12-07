.class public final Lcom/google/android/material/carousel/r;
.super Lcom/google/android/material/carousel/g;
.source "UncontainedCarouselStrategy.java"


# static fields
.field private static final c:F = 0.85f


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private k(FFF)F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 3
    mul-float/2addr v0, p3

    .line 4
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 7
    move-result p1

    .line 8
    const v0, 0x3f59999a    # 0.85f

    .line 11
    mul-float/2addr v0, p2

    .line 12
    cmpl-float v1, p1, v0

    .line 14
    if-lez v1, :cond_0

    .line 16
    const p1, 0x3f99999a    # 1.2f

    .line 19
    mul-float/2addr p3, p1

    .line 20
    invoke-static {v0, p3}, Ljava/lang/Math;->max(FF)F

    .line 23
    move-result p1

    .line 24
    :cond_0
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method private l(IFFIFFF)Lcom/google/android/material/carousel/k;
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move/from16 v3, p3

    .line 5
    move/from16 v7, p5

    .line 7
    move/from16 v1, p6

    .line 9
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 12
    move-result v11

    .line 13
    invoke-static {v11, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 16
    move-result v10

    .line 17
    invoke-static {v7, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 20
    move-result v2

    .line 21
    const/4 v0, 0x0

    .line 22
    add-float v0, p7, v0

    .line 24
    const/high16 v1, 0x40000000    # 2.0f

    .line 26
    div-float v14, v7, v1

    .line 28
    sub-float v5, v0, v14

    .line 30
    add-float v0, v5, v14

    .line 32
    sub-float v4, v5, v14

    .line 34
    div-float v15, v11, v1

    .line 36
    sub-float v9, v4, v15

    .line 38
    div-float v1, v3, v1

    .line 40
    add-float/2addr v1, v0

    .line 41
    move/from16 v4, p4

    .line 43
    int-to-float v6, v4

    .line 44
    mul-float/2addr v6, v3

    .line 45
    add-float v16, v6, v0

    .line 47
    new-instance v0, Lcom/google/android/material/carousel/k$b;

    .line 49
    move/from16 v6, p1

    .line 51
    invoke-direct {v0, v3, v6}, Lcom/google/android/material/carousel/k$b;-><init>(FI)V

    .line 54
    const/4 v12, 0x0

    .line 55
    const/4 v13, 0x1

    .line 56
    move-object v8, v0

    .line 57
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 60
    const/4 v9, 0x0

    .line 61
    const/4 v8, 0x0

    .line 62
    move-object v4, v0

    .line 63
    move v6, v2

    .line 64
    invoke-virtual/range {v4 .. v9}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 67
    const/4 v5, 0x1

    .line 68
    const/4 v2, 0x0

    .line 69
    move/from16 v4, p4

    .line 71
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 74
    add-float v1, v16, v14

    .line 76
    add-float v16, v16, p5

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    move/from16 v3, p5

    .line 82
    move v2, v6

    .line 83
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 86
    add-float v1, v16, v15

    .line 88
    invoke-virtual {v0, v1, v10, v11}, Lcom/google/android/material/carousel/k$b;->a(FFF)Lcom/google/android/material/carousel/k$b;

    .line 91
    invoke-virtual {v0}, Lcom/google/android/material/carousel/k$b;->i()Lcom/google/android/material/carousel/k;

    .line 94
    move-result-object v0

    .line 95
    return-object v0
.end method

.method private m(Landroid/content/Context;FIFIFIF)Lcom/google/android/material/carousel/k;
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move/from16 v3, p4

    .line 5
    move/from16 v6, p6

    .line 7
    move/from16 v1, p8

    .line 9
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 12
    move-result v7

    .line 13
    const/high16 v1, 0x3f000000    # 0.5f

    .line 15
    mul-float/2addr v1, v6

    .line 16
    invoke-static {v7, v1}, Ljava/lang/Math;->max(FF)F

    .line 19
    move-result v11

    .line 20
    invoke-static {v11, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 23
    move-result v10

    .line 24
    invoke-static {v7, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 27
    move-result v14

    .line 28
    invoke-static {v6, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 31
    move-result v15

    .line 32
    const/high16 v16, 0x40000000    # 2.0f

    .line 34
    div-float v0, v11, v16

    .line 36
    const/4 v1, 0x0

    .line 37
    sub-float v9, v1, v0

    .line 39
    move v0, v1

    .line 40
    div-float v1, v3, v16

    .line 42
    move/from16 v4, p5

    .line 44
    int-to-float v2, v4

    .line 45
    mul-float/2addr v2, v3

    .line 46
    add-float v17, v2, v0

    .line 48
    new-instance v0, Lcom/google/android/material/carousel/k$b;

    .line 50
    move/from16 v2, p3

    .line 52
    invoke-direct {v0, v3, v2}, Lcom/google/android/material/carousel/k$b;-><init>(FI)V

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v13, 0x1

    .line 57
    move-object v8, v0

    .line 58
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 61
    const/4 v5, 0x1

    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 66
    if-lez p7, :cond_0

    .line 68
    div-float v1, v6, v16

    .line 70
    add-float v1, v1, v17

    .line 72
    add-float v17, v17, v6

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v4, 0x0

    .line 76
    move v3, v6

    .line 77
    move v2, v15

    .line 78
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 81
    :cond_0
    invoke-static/range {p1 .. p1}, Lcom/google/android/material/carousel/h;->f(Landroid/content/Context;)F

    .line 84
    move-result v1

    .line 85
    div-float v1, v1, v16

    .line 87
    add-float v1, v1, v17

    .line 89
    invoke-virtual {v0, v1, v14, v7}, Lcom/google/android/material/carousel/k$b;->a(FFF)Lcom/google/android/material/carousel/k$b;

    .line 92
    invoke-virtual {v0}, Lcom/google/android/material/carousel/k$b;->i()Lcom/google/android/material/carousel/k;

    .line 95
    move-result-object v0

    .line 96
    return-object v0
.end method


# virtual methods
.method e()Lcom/google/android/material/carousel/g$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/carousel/g$a;->UNCONTAINED:Lcom/google/android/material/carousel/g$a;

    .line 3
    return-object v0
.end method

.method public g(Lcom/google/android/material/carousel/b;Landroid/view/View;)Lcom/google/android/material/carousel/k;
    .locals 10
    .param p1    # Lcom/google/android/material/carousel/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->d()I

    .line 10
    move-result v0

    .line 11
    :goto_0
    move v2, v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->b()I

    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    .line 24
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 26
    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 28
    add-int/2addr v1, v3

    .line 29
    int-to-float v1, v1

    .line 30
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 33
    move-result v3

    .line 34
    int-to-float v3, v3

    .line 35
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 41
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 43
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 45
    add-int/2addr v1, v0

    .line 46
    int-to-float v1, v1

    .line 47
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 50
    move-result v0

    .line 51
    int-to-float v3, v0

    .line 52
    :cond_1
    move v0, v3

    .line 53
    move v3, v1

    .line 54
    add-float v4, v0, v3

    .line 56
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lcom/google/android/material/carousel/h;->f(Landroid/content/Context;)F

    .line 63
    move-result v0

    .line 64
    add-float/2addr v0, v3

    .line 65
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    move-result-object v1

    .line 69
    invoke-static {v1}, Lcom/google/android/material/carousel/h;->f(Landroid/content/Context;)F

    .line 72
    move-result v1

    .line 73
    add-float v7, v1, v3

    .line 75
    int-to-float v1, v2

    .line 76
    div-float v5, v1, v4

    .line 78
    float-to-double v5, v5

    .line 79
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 82
    move-result-wide v5

    .line 83
    double-to-int v5, v5

    .line 84
    const/4 v6, 0x1

    .line 85
    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    .line 88
    move-result v5

    .line 89
    int-to-float v8, v5

    .line 90
    mul-float/2addr v8, v4

    .line 91
    sub-float/2addr v1, v8

    .line 92
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->f()I

    .line 95
    move-result p1

    .line 96
    if-ne p1, v6, :cond_2

    .line 98
    const/high16 p1, 0x40000000    # 2.0f

    .line 100
    div-float v8, v1, p1

    .line 102
    invoke-virtual {p0}, Lcom/google/android/material/carousel/g;->d()F

    .line 105
    move-result p1

    .line 106
    add-float/2addr p1, v3

    .line 107
    const/high16 p2, 0x40400000    # 3.0f

    .line 109
    mul-float/2addr p2, v8

    .line 110
    invoke-static {p2, v4}, Ljava/lang/Math;->min(FF)F

    .line 113
    move-result p2

    .line 114
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 117
    move-result v6

    .line 118
    move-object v1, p0

    .line 119
    invoke-direct/range {v1 .. v8}, Lcom/google/android/material/carousel/r;->l(IFFIFFF)Lcom/google/android/material/carousel/k;

    .line 122
    move-result-object p1

    .line 123
    move-object v2, v1

    .line 124
    return-object p1

    .line 125
    :cond_2
    move p1, v6

    .line 126
    move v6, v5

    .line 127
    move v5, v4

    .line 128
    move v4, v2

    .line 129
    move-object v2, p0

    .line 130
    const/4 v8, 0x0

    .line 131
    cmpl-float v8, v1, v8

    .line 133
    if-lez v8, :cond_3

    .line 135
    :goto_2
    move v8, p1

    .line 136
    goto :goto_3

    .line 137
    :cond_3
    const/4 p1, 0x0

    .line 138
    goto :goto_2

    .line 139
    :goto_3
    invoke-direct {p0, v0, v5, v1}, Lcom/google/android/material/carousel/r;->k(FFF)F

    .line 142
    move-result p1

    .line 143
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 146
    move-result-object p2

    .line 147
    move-object v1, v2

    .line 148
    move v9, v7

    .line 149
    move v7, p1

    .line 150
    move-object v2, p2

    .line 151
    invoke-direct/range {v1 .. v9}, Lcom/google/android/material/carousel/r;->m(Landroid/content/Context;FIFIFIF)Lcom/google/android/material/carousel/k;

    .line 154
    move-result-object p1

    .line 155
    return-object p1
.end method
