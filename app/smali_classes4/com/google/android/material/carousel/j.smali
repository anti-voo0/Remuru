.class public Lcom/google/android/material/carousel/j;
.super Lcom/google/android/material/carousel/g;
.source "HeroCarouselStrategy.java"


# static fields
.field private static final d:[I

.field private static final e:[I


# instance fields
.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    filled-new-array {v0}, [I

    .line 5
    move-result-object v1

    .line 6
    sput-object v1, Lcom/google/android/material/carousel/j;->d:[I

    .line 8
    const/4 v1, 0x0

    .line 9
    filled-new-array {v1, v0}, [I

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/android/material/carousel/j;->e:[I

    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/material/carousel/j;->c:I

    .line 7
    return-void
.end method


# virtual methods
.method public g(Lcom/google/android/material/carousel/b;Landroid/view/View;)Lcom/google/android/material/carousel/k;
    .locals 16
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
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->d()I

    .line 14
    move-result v0

    .line 15
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    .line 21
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 23
    iget v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 25
    add-int/2addr v2, v3

    .line 26
    int-to-float v2, v2

    .line 27
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 30
    move-result v3

    .line 31
    mul-int/lit8 v3, v3, 0x2

    .line 33
    int-to-float v3, v3

    .line 34
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 40
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 42
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 44
    add-int/2addr v2, v1

    .line 45
    int-to-float v2, v2

    .line 46
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 49
    move-result v1

    .line 50
    mul-int/lit8 v1, v1, 0x2

    .line 52
    int-to-float v3, v1

    .line 53
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/g;->d()F

    .line 56
    move-result v1

    .line 57
    add-float v6, v1, v2

    .line 59
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/g;->c()F

    .line 62
    move-result v1

    .line 63
    add-float/2addr v1, v2

    .line 64
    invoke-static {v1, v6}, Ljava/lang/Math;->max(FF)F

    .line 67
    move-result v7

    .line 68
    add-float v1, v3, v2

    .line 70
    int-to-float v4, v0

    .line 71
    invoke-static {v1, v4}, Ljava/lang/Math;->min(FF)F

    .line 74
    move-result v11

    .line 75
    const/high16 v1, 0x40400000    # 3.0f

    .line 77
    div-float/2addr v3, v1

    .line 78
    add-float/2addr v3, v2

    .line 79
    add-float v1, v6, v2

    .line 81
    add-float v5, v7, v2

    .line 83
    invoke-static {v3, v1, v5}, Lo1/a;->d(FFF)F

    .line 86
    move-result v5

    .line 87
    add-float v1, v11, v5

    .line 89
    const/high16 v3, 0x40000000    # 2.0f

    .line 91
    div-float v9, v1, v3

    .line 93
    sget-object v1, Lcom/google/android/material/carousel/j;->d:[I

    .line 95
    mul-float/2addr v3, v6

    .line 96
    cmpg-float v3, v4, v3

    .line 98
    const/4 v8, 0x1

    .line 99
    const/4 v13, 0x0

    .line 100
    if-gez v3, :cond_2

    .line 102
    new-array v3, v8, [I

    .line 104
    aput v13, v3, v13

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    move-object v3, v1

    .line 108
    :goto_0
    invoke-static {v1}, Lcom/google/android/material/carousel/h;->i([I)I

    .line 111
    move-result v1

    .line 112
    int-to-float v1, v1

    .line 113
    invoke-static {v7, v1, v4, v11}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 116
    move-result v1

    .line 117
    float-to-double v14, v1

    .line 118
    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    .line 121
    move-result-wide v14

    .line 122
    move v10, v8

    .line 123
    move v1, v9

    .line 124
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 126
    invoke-static {v8, v9, v14, v15}, Ljava/lang/Math;->max(DD)D

    .line 129
    move-result-wide v8

    .line 130
    double-to-int v8, v8

    .line 131
    div-float v9, v4, v11

    .line 133
    float-to-double v14, v9

    .line 134
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 137
    move-result-wide v14

    .line 138
    double-to-int v9, v14

    .line 139
    sub-int/2addr v9, v8

    .line 140
    add-int/2addr v9, v10

    .line 141
    new-array v12, v9, [I

    .line 143
    move v14, v13

    .line 144
    :goto_1
    if-ge v14, v9, :cond_3

    .line 146
    add-int v15, v8, v14

    .line 148
    aput v15, v12, v14

    .line 150
    add-int/lit8 v14, v14, 0x1

    .line 152
    goto :goto_1

    .line 153
    :cond_3
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->f()I

    .line 156
    move-result v8

    .line 157
    if-ne v8, v10, :cond_4

    .line 159
    move v14, v10

    .line 160
    goto :goto_2

    .line 161
    :cond_4
    move v14, v13

    .line 162
    :goto_2
    if-eqz v14, :cond_5

    .line 164
    invoke-static {v3}, Lcom/google/android/material/carousel/g;->a([I)[I

    .line 167
    move-result-object v8

    .line 168
    goto :goto_3

    .line 169
    :cond_5
    move-object v8, v3

    .line 170
    :goto_3
    if-eqz v14, :cond_6

    .line 172
    sget-object v9, Lcom/google/android/material/carousel/j;->e:[I

    .line 174
    invoke-static {v9}, Lcom/google/android/material/carousel/g;->a([I)[I

    .line 177
    move-result-object v9

    .line 178
    :goto_4
    move-object v10, v9

    .line 179
    move v9, v1

    .line 180
    goto :goto_5

    .line 181
    :cond_6
    sget-object v9, Lcom/google/android/material/carousel/j;->e:[I

    .line 183
    goto :goto_4

    .line 184
    :goto_5
    invoke-static/range {v4 .. v12}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1}, Lcom/google/android/material/carousel/a;->e()I

    .line 191
    move-result v8

    .line 192
    move-object/from16 v15, p0

    .line 194
    iput v8, v15, Lcom/google/android/material/carousel/j;->c:I

    .line 196
    invoke-virtual {v1}, Lcom/google/android/material/carousel/a;->e()I

    .line 199
    move-result v8

    .line 200
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 203
    move-result v10

    .line 204
    if-le v8, v10, :cond_7

    .line 206
    sget-object v10, Lcom/google/android/material/carousel/j;->e:[I

    .line 208
    move-object v8, v3

    .line 209
    invoke-static/range {v4 .. v12}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    .line 212
    move-result-object v1

    .line 213
    goto :goto_6

    .line 214
    :cond_7
    move v13, v14

    .line 215
    :goto_6
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 218
    move-result-object v3

    .line 219
    invoke-static {v3, v2, v0, v1, v13}, Lcom/google/android/material/carousel/h;->d(Landroid/content/Context;FILcom/google/android/material/carousel/a;I)Lcom/google/android/material/carousel/k;

    .line 222
    move-result-object v0

    .line 223
    return-object v0
.end method

.method public j(Lcom/google/android/material/carousel/b;I)Z
    .locals 3
    .param p1    # Lcom/google/android/material/carousel/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->f()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_2

    .line 8
    iget v0, p0, Lcom/google/android/material/carousel/j;->c:I

    .line 10
    if-ge p2, v0, :cond_0

    .line 12
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lcom/google/android/material/carousel/j;->c:I

    .line 18
    if-ge v0, v2, :cond_1

    .line 20
    :cond_0
    iget v0, p0, Lcom/google/android/material/carousel/j;->c:I

    .line 22
    if-lt p2, v0, :cond_2

    .line 24
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 27
    move-result p1

    .line 28
    iget p2, p0, Lcom/google/android/material/carousel/j;->c:I

    .line 30
    if-ge p1, p2, :cond_2

    .line 32
    :cond_1
    return v1

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    return p1
.end method
