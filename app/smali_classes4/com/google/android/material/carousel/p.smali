.class public final Lcom/google/android/material/carousel/p;
.super Lcom/google/android/material/carousel/g;
.source "MultiBrowseCarouselStrategy.java"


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
    sput-object v1, Lcom/google/android/material/carousel/p;->d:[I

    .line 8
    const/4 v1, 0x0

    .line 9
    filled-new-array {v0, v1}, [I

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/android/material/carousel/p;->e:[I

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
    iput v0, p0, Lcom/google/android/material/carousel/p;->c:I

    .line 7
    return-void
.end method


# virtual methods
.method public g(Lcom/google/android/material/carousel/b;Landroid/view/View;)Lcom/google/android/material/carousel/k;
    .locals 19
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
    move-object/from16 v0, p0

    .line 3
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->b()I

    .line 6
    move-result v1

    .line 7
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->d()I

    .line 16
    move-result v1

    .line 17
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    .line 23
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 25
    iget v4, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 27
    add-int/2addr v3, v4

    .line 28
    int-to-float v3, v3

    .line 29
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 32
    move-result v4

    .line 33
    int-to-float v4, v4

    .line 34
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->i()Z

    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 40
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 42
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 44
    add-int/2addr v3, v2

    .line 45
    int-to-float v3, v3

    .line 46
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 49
    move-result v2

    .line 50
    int-to-float v4, v2

    .line 51
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/material/carousel/g;->d()F

    .line 54
    move-result v2

    .line 55
    add-float v7, v2, v3

    .line 57
    invoke-virtual {v0}, Lcom/google/android/material/carousel/g;->c()F

    .line 60
    move-result v2

    .line 61
    add-float/2addr v2, v3

    .line 62
    invoke-static {v2, v7}, Ljava/lang/Math;->max(FF)F

    .line 65
    move-result v8

    .line 66
    add-float v2, v4, v3

    .line 68
    int-to-float v5, v1

    .line 69
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 72
    move-result v12

    .line 73
    const/high16 v2, 0x40400000    # 3.0f

    .line 75
    div-float/2addr v4, v2

    .line 76
    add-float/2addr v4, v3

    .line 77
    add-float v2, v7, v3

    .line 79
    add-float v6, v8, v3

    .line 81
    invoke-static {v4, v2, v6}, Lo1/a;->d(FFF)F

    .line 84
    move-result v6

    .line 85
    add-float v2, v12, v6

    .line 87
    const/high16 v4, 0x40000000    # 2.0f

    .line 89
    div-float v10, v2, v4

    .line 91
    sget-object v2, Lcom/google/android/material/carousel/p;->d:[I

    .line 93
    mul-float/2addr v4, v7

    .line 94
    cmpg-float v9, v5, v4

    .line 96
    const/4 v14, 0x1

    .line 97
    const/4 v11, 0x0

    .line 98
    if-gtz v9, :cond_2

    .line 100
    new-array v2, v14, [I

    .line 102
    aput v11, v2, v11

    .line 104
    :cond_2
    sget-object v9, Lcom/google/android/material/carousel/p;->e:[I

    .line 106
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->f()I

    .line 109
    move-result v13

    .line 110
    if-ne v13, v14, :cond_3

    .line 112
    invoke-static {v2}, Lcom/google/android/material/carousel/g;->a([I)[I

    .line 115
    move-result-object v2

    .line 116
    invoke-static {v9}, Lcom/google/android/material/carousel/g;->a([I)[I

    .line 119
    move-result-object v9

    .line 120
    :cond_3
    move-object/from16 v18, v9

    .line 122
    move-object v9, v2

    .line 123
    move v2, v11

    .line 124
    move-object/from16 v11, v18

    .line 126
    invoke-static {v11}, Lcom/google/android/material/carousel/h;->i([I)I

    .line 129
    move-result v13

    .line 130
    int-to-float v13, v13

    .line 131
    mul-float/2addr v13, v10

    .line 132
    sub-float v13, v5, v13

    .line 134
    invoke-static {v9}, Lcom/google/android/material/carousel/h;->i([I)I

    .line 137
    move-result v15

    .line 138
    int-to-float v15, v15

    .line 139
    invoke-static {v8, v15, v13, v12}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 142
    move-result v13

    .line 143
    move v15, v3

    .line 144
    float-to-double v2, v13

    .line 145
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 148
    move-result-wide v2

    .line 149
    move/from16 v16, v14

    .line 151
    move/from16 v17, v15

    .line 153
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 155
    invoke-static {v14, v15, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 158
    move-result-wide v2

    .line 159
    double-to-int v2, v2

    .line 160
    div-float v3, v5, v12

    .line 162
    float-to-double v13, v3

    .line 163
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 166
    move-result-wide v13

    .line 167
    double-to-int v3, v13

    .line 168
    sub-int v2, v3, v2

    .line 170
    add-int/lit8 v2, v2, 0x1

    .line 172
    new-array v13, v2, [I

    .line 174
    const/4 v14, 0x0

    .line 175
    :goto_0
    if-ge v14, v2, :cond_4

    .line 177
    sub-int v15, v3, v14

    .line 179
    aput v15, v13, v14

    .line 181
    add-int/lit8 v14, v14, 0x1

    .line 183
    goto :goto_0

    .line 184
    :cond_4
    invoke-static/range {v5 .. v13}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v2}, Lcom/google/android/material/carousel/a;->e()I

    .line 191
    move-result v3

    .line 192
    iput v3, v0, Lcom/google/android/material/carousel/p;->c:I

    .line 194
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 197
    move-result v3

    .line 198
    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/carousel/p;->k(Lcom/google/android/material/carousel/a;I)Z

    .line 201
    move-result v3

    .line 202
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 204
    if-nez v9, :cond_5

    .line 206
    iget v11, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 208
    if-nez v11, :cond_5

    .line 210
    cmpl-float v4, v5, v4

    .line 212
    if-lez v4, :cond_5

    .line 214
    move/from16 v4, v16

    .line 216
    iput v4, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 218
    move v14, v4

    .line 219
    goto :goto_1

    .line 220
    :cond_5
    move v14, v3

    .line 221
    :goto_1
    if-eqz v14, :cond_6

    .line 223
    iget v3, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 225
    filled-new-array {v3}, [I

    .line 228
    move-result-object v3

    .line 229
    filled-new-array {v9}, [I

    .line 232
    move-result-object v11

    .line 233
    iget v2, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 235
    filled-new-array {v2}, [I

    .line 238
    move-result-object v13

    .line 239
    move-object v9, v3

    .line 240
    invoke-static/range {v5 .. v13}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    .line 243
    move-result-object v2

    .line 244
    :cond_6
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 247
    move-result-object v3

    .line 248
    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->f()I

    .line 251
    move-result v4

    .line 252
    move/from16 v15, v17

    .line 254
    invoke-static {v3, v15, v1, v2, v4}, Lcom/google/android/material/carousel/h;->d(Landroid/content/Context;FILcom/google/android/material/carousel/a;I)Lcom/google/android/material/carousel/k;

    .line 257
    move-result-object v1

    .line 258
    return-object v1
.end method

.method public j(Lcom/google/android/material/carousel/b;I)Z
    .locals 2
    .param p1    # Lcom/google/android/material/carousel/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/p;->c:I

    .line 3
    if-ge p2, v0, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lcom/google/android/material/carousel/p;->c:I

    .line 11
    if-ge v0, v1, :cond_1

    .line 13
    :cond_0
    iget v0, p0, Lcom/google/android/material/carousel/p;->c:I

    .line 15
    if-lt p2, v0, :cond_2

    .line 17
    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->a()I

    .line 20
    move-result p1

    .line 21
    iget p2, p0, Lcom/google/android/material/carousel/p;->c:I

    .line 23
    if-ge p1, p2, :cond_2

    .line 25
    :cond_1
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_2
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method k(Lcom/google/android/material/carousel/a;I)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/android/material/carousel/a;->e()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p2

    .line 6
    const/4 p2, 0x1

    .line 7
    if-lez v0, :cond_1

    .line 9
    iget v1, p1, Lcom/google/android/material/carousel/a;->c:I

    .line 11
    if-gtz v1, :cond_0

    .line 13
    iget v1, p1, Lcom/google/android/material/carousel/a;->d:I

    .line 15
    if-le v1, p2, :cond_1

    .line 17
    :cond_0
    move v1, p2

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-lez v0, :cond_4

    .line 22
    iget v2, p1, Lcom/google/android/material/carousel/a;->c:I

    .line 24
    if-lez v2, :cond_2

    .line 26
    add-int/lit8 v2, v2, -0x1

    .line 28
    iput v2, p1, Lcom/google/android/material/carousel/a;->c:I

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    iget v2, p1, Lcom/google/android/material/carousel/a;->d:I

    .line 33
    if-le v2, p2, :cond_3

    .line 35
    add-int/lit8 v2, v2, -0x1

    .line 37
    iput v2, p1, Lcom/google/android/material/carousel/a;->d:I

    .line 39
    :cond_3
    :goto_1
    add-int/lit8 v0, v0, -0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_4
    return v1
.end method
