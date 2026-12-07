.class Landroidx/recyclerview/widget/RecyclerView$d0;
.super Ljava/lang/Object;
.source "RecyclerView.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "d0"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field c:Landroid/widget/OverScroller;

.field d:Landroid/view/animation/Interpolator;

.field private e:Z

.field private f:Z

.field final synthetic g:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object v0, Landroidx/recyclerview/widget/RecyclerView;->U3:Landroid/view/animation/Interpolator;

    .line 8
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->d:Landroid/view/animation/Interpolator;

    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->e:Z

    .line 13
    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->f:Z

    .line 15
    new-instance v1, Landroid/widget/OverScroller;

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v1, p1, v0}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 24
    iput-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 26
    return-void
.end method

.method private a(II)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 4
    move-result p1

    .line 5
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 8
    move-result p2

    .line 9
    if-le p1, p2, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 21
    move-result v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 26
    move-result v1

    .line 27
    :goto_1
    if-eqz v0, :cond_2

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move p1, p2

    .line 31
    :goto_2
    int-to-float p1, p1

    .line 32
    int-to-float p2, v1

    .line 33
    div-float/2addr p1, p2

    .line 34
    const/high16 p2, 0x3f800000    # 1.0f

    .line 36
    add-float/2addr p1, p2

    .line 37
    const/high16 p2, 0x43960000    # 300.0f

    .line 39
    mul-float/2addr p1, p2

    .line 40
    float-to-int p1, p1

    .line 41
    const/16 p2, 0x7d0

    .line 43
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 46
    move-result p1

    .line 47
    return p1
.end method

.method private c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-static {v0, p0}, Landroidx/core/view/y1;->w1(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method


# virtual methods
.method public b(II)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->v2(I)V

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->b:I

    .line 10
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->a:I

    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->d:Landroid/view/animation/Interpolator;

    .line 14
    sget-object v1, Landroidx/recyclerview/widget/RecyclerView;->U3:Landroid/view/animation/Interpolator;

    .line 16
    if-eq v0, v1, :cond_0

    .line 18
    iput-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->d:Landroid/view/animation/Interpolator;

    .line 20
    new-instance v0, Landroid/widget/OverScroller;

    .line 22
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v0, v2, v1}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 31
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 33
    :cond_0
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 35
    const/high16 v10, -0x80000000

    .line 37
    const v11, 0x7fffffff

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/high16 v8, -0x80000000

    .line 44
    const v9, 0x7fffffff

    .line 47
    move v6, p1

    .line 48
    move v7, p2

    .line 49
    invoke-virtual/range {v3 .. v11}, Landroid/widget/OverScroller;->fling(IIIIIIII)V

    .line 52
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$d0;->d()V

    .line 55
    return-void
.end method

.method d()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->f:Z

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$d0;->c()V

    .line 12
    return-void
.end method

.method public e(IIILandroid/view/animation/Interpolator;)V
    .locals 6
    .param p4    # Landroid/view/animation/Interpolator;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    if-ne p3, v0, :cond_0

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$d0;->a(II)I

    .line 8
    move-result p3

    .line 9
    :cond_0
    move v5, p3

    .line 10
    if-nez p4, :cond_1

    .line 12
    sget-object p4, Landroidx/recyclerview/widget/RecyclerView;->U3:Landroid/view/animation/Interpolator;

    .line 14
    :cond_1
    iget-object p3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->d:Landroid/view/animation/Interpolator;

    .line 16
    if-eq p3, p4, :cond_2

    .line 18
    iput-object p4, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->d:Landroid/view/animation/Interpolator;

    .line 20
    new-instance p3, Landroid/widget/OverScroller;

    .line 22
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p3, v0, p4}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 31
    iput-object p3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 33
    :cond_2
    const/4 p3, 0x0

    .line 34
    iput p3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->b:I

    .line 36
    iput p3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->a:I

    .line 38
    iget-object p3, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    const/4 p4, 0x2

    .line 41
    invoke-virtual {p3, p4}, Landroidx/recyclerview/widget/RecyclerView;->v2(I)V

    .line 44
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 46
    const/4 v1, 0x0

    .line 47
    const/4 v2, 0x0

    .line 48
    move v3, p1

    .line 49
    move v4, p2

    .line 50
    invoke-virtual/range {v0 .. v5}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    .line 53
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$d0;->d()V

    .line 56
    return-void
.end method

.method public f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 8
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 11
    return-void
.end method

.method public run()V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->n:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 7
    if-nez v2, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->f()V

    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    iput-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->f:Z

    .line 16
    const/4 v3, 0x1

    .line 17
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->e:Z

    .line 19
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->L()V

    .line 22
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->c:Landroid/widget/OverScroller;

    .line 24
    invoke-virtual {v1}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_17

    .line 30
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrX()I

    .line 33
    move-result v4

    .line 34
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrY()I

    .line 37
    move-result v5

    .line 38
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->a:I

    .line 40
    sub-int v6, v4, v6

    .line 42
    iget v7, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->b:I

    .line 44
    sub-int v7, v5, v7

    .line 46
    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->a:I

    .line 48
    iput v5, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->b:I

    .line 50
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    invoke-virtual {v4, v6}, Landroidx/recyclerview/widget/RecyclerView;->I(I)I

    .line 55
    move-result v9

    .line 56
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    invoke-virtual {v4, v7}, Landroidx/recyclerview/widget/RecyclerView;->K(I)I

    .line 61
    move-result v10

    .line 62
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 64
    iget-object v11, v8, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 66
    aput v2, v11, v2

    .line 68
    aput v2, v11, v3

    .line 70
    const/4 v12, 0x0

    .line 71
    const/4 v13, 0x1

    .line 72
    invoke-virtual/range {v8 .. v13}, Landroidx/recyclerview/widget/RecyclerView;->a(II[I[II)Z

    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_1

    .line 78
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 80
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 82
    aget v5, v4, v2

    .line 84
    sub-int/2addr v9, v5

    .line 85
    aget v4, v4, v3

    .line 87
    sub-int/2addr v10, v4

    .line 88
    :cond_1
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 90
    invoke-virtual {v4}, Landroid/view/View;->getOverScrollMode()I

    .line 93
    move-result v4

    .line 94
    const/4 v5, 0x2

    .line 95
    if-eq v4, v5, :cond_2

    .line 97
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 99
    invoke-virtual {v4, v9, v10}, Landroidx/recyclerview/widget/RecyclerView;->H(II)V

    .line 102
    :cond_2
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 104
    iget-object v6, v4, Landroidx/recyclerview/widget/RecyclerView;->m:Landroidx/recyclerview/widget/RecyclerView$h;

    .line 106
    if-eqz v6, :cond_6

    .line 108
    iget-object v6, v4, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 110
    aput v2, v6, v2

    .line 112
    aput v2, v6, v3

    .line 114
    invoke-virtual {v4, v9, v10, v6}, Landroidx/recyclerview/widget/RecyclerView;->c2(II[I)V

    .line 117
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 119
    iget-object v6, v4, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 121
    aget v7, v6, v2

    .line 123
    aget v6, v6, v3

    .line 125
    sub-int/2addr v9, v7

    .line 126
    sub-int/2addr v10, v6

    .line 127
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->n:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 129
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->g:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 131
    if-eqz v4, :cond_5

    .line 133
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$z;->h()Z

    .line 136
    move-result v8

    .line 137
    if-nez v8, :cond_5

    .line 139
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$z;->i()Z

    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_5

    .line 145
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 147
    iget-object v8, v8, Landroidx/recyclerview/widget/RecyclerView;->M2:Landroidx/recyclerview/widget/RecyclerView$a0;

    .line 149
    invoke-virtual {v8}, Landroidx/recyclerview/widget/RecyclerView$a0;->d()I

    .line 152
    move-result v8

    .line 153
    if-nez v8, :cond_3

    .line 155
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$z;->s()V

    .line 158
    goto :goto_0

    .line 159
    :cond_3
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$z;->f()I

    .line 162
    move-result v11

    .line 163
    if-lt v11, v8, :cond_4

    .line 165
    sub-int/2addr v8, v3

    .line 166
    invoke-virtual {v4, v8}, Landroidx/recyclerview/widget/RecyclerView$z;->q(I)V

    .line 169
    invoke-virtual {v4, v7, v6}, Landroidx/recyclerview/widget/RecyclerView$z;->k(II)V

    .line 172
    goto :goto_0

    .line 173
    :cond_4
    invoke-virtual {v4, v7, v6}, Landroidx/recyclerview/widget/RecyclerView$z;->k(II)V

    .line 176
    :cond_5
    :goto_0
    move v13, v6

    .line 177
    move v12, v7

    .line 178
    :goto_1
    move v14, v9

    .line 179
    move v15, v10

    .line 180
    goto :goto_2

    .line 181
    :cond_6
    move v12, v2

    .line 182
    move v13, v12

    .line 183
    goto :goto_1

    .line 184
    :goto_2
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 186
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->q:Ljava/util/ArrayList;

    .line 188
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 191
    move-result v4

    .line 192
    if-nez v4, :cond_7

    .line 194
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 196
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    .line 199
    :cond_7
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 201
    iget-object v4, v11, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 203
    aput v2, v4, v2

    .line 205
    aput v2, v4, v3

    .line 207
    const/16 v16, 0x0

    .line 209
    const/16 v17, 0x1

    .line 211
    move-object/from16 v18, v4

    .line 213
    invoke-virtual/range {v11 .. v18}, Landroidx/recyclerview/widget/RecyclerView;->e(IIII[II[I)V

    .line 216
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 218
    iget-object v6, v4, Landroidx/recyclerview/widget/RecyclerView;->Z2:[I

    .line 220
    aget v7, v6, v2

    .line 222
    sub-int/2addr v14, v7

    .line 223
    aget v6, v6, v3

    .line 225
    sub-int/2addr v15, v6

    .line 226
    if-nez v12, :cond_8

    .line 228
    if-eqz v13, :cond_9

    .line 230
    :cond_8
    invoke-virtual {v4, v12, v13}, Landroidx/recyclerview/widget/RecyclerView;->X(II)V

    .line 233
    :cond_9
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 235
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView;->l(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 238
    move-result v4

    .line 239
    if-nez v4, :cond_a

    .line 241
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 243
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    .line 246
    :cond_a
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrX()I

    .line 249
    move-result v4

    .line 250
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getFinalX()I

    .line 253
    move-result v6

    .line 254
    if-ne v4, v6, :cond_b

    .line 256
    move v4, v3

    .line 257
    goto :goto_3

    .line 258
    :cond_b
    move v4, v2

    .line 259
    :goto_3
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrY()I

    .line 262
    move-result v6

    .line 263
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getFinalY()I

    .line 266
    move-result v7

    .line 267
    if-ne v6, v7, :cond_c

    .line 269
    move v6, v3

    .line 270
    goto :goto_4

    .line 271
    :cond_c
    move v6, v2

    .line 272
    :goto_4
    invoke-virtual {v1}, Landroid/widget/OverScroller;->isFinished()Z

    .line 275
    move-result v7

    .line 276
    if-nez v7, :cond_f

    .line 278
    if-nez v4, :cond_d

    .line 280
    if-eqz v14, :cond_e

    .line 282
    :cond_d
    if-nez v6, :cond_f

    .line 284
    if-eqz v15, :cond_e

    .line 286
    goto :goto_5

    .line 287
    :cond_e
    move v4, v2

    .line 288
    goto :goto_6

    .line 289
    :cond_f
    :goto_5
    move v4, v3

    .line 290
    :goto_6
    iget-object v6, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 292
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView;->n:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 294
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->g:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 296
    if-eqz v6, :cond_10

    .line 298
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$z;->h()Z

    .line 301
    move-result v6

    .line 302
    if-eqz v6, :cond_10

    .line 304
    goto :goto_9

    .line 305
    :cond_10
    if-eqz v4, :cond_16

    .line 307
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 309
    invoke-virtual {v4}, Landroid/view/View;->getOverScrollMode()I

    .line 312
    move-result v4

    .line 313
    if-eq v4, v5, :cond_15

    .line 315
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrVelocity()F

    .line 318
    move-result v1

    .line 319
    float-to-int v1, v1

    .line 320
    if-gez v14, :cond_11

    .line 322
    neg-int v4, v1

    .line 323
    goto :goto_7

    .line 324
    :cond_11
    if-lez v14, :cond_12

    .line 326
    move v4, v1

    .line 327
    goto :goto_7

    .line 328
    :cond_12
    move v4, v2

    .line 329
    :goto_7
    if-gez v15, :cond_13

    .line 331
    neg-int v1, v1

    .line 332
    goto :goto_8

    .line 333
    :cond_13
    if-lez v15, :cond_14

    .line 335
    goto :goto_8

    .line 336
    :cond_14
    move v1, v2

    .line 337
    :goto_8
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 339
    invoke-virtual {v5, v4, v1}, Landroidx/recyclerview/widget/RecyclerView;->i(II)V

    .line 342
    :cond_15
    sget-boolean v1, Landroidx/recyclerview/widget/RecyclerView;->r3:Z

    .line 344
    if-eqz v1, :cond_17

    .line 346
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 348
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView;->L2:Landroidx/recyclerview/widget/n$b;

    .line 350
    invoke-virtual {v1}, Landroidx/recyclerview/widget/n$b;->b()V

    .line 353
    goto :goto_a

    .line 354
    :cond_16
    :goto_9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->d()V

    .line 357
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 359
    iget-object v4, v1, Landroidx/recyclerview/widget/RecyclerView;->K2:Landroidx/recyclerview/widget/n;

    .line 361
    if-eqz v4, :cond_17

    .line 363
    invoke-virtual {v4, v1, v12, v13}, Landroidx/recyclerview/widget/n;->f(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 366
    :cond_17
    :goto_a
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 368
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView;->n:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 370
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->g:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 372
    if-eqz v1, :cond_18

    .line 374
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$z;->h()Z

    .line 377
    move-result v4

    .line 378
    if-eqz v4, :cond_18

    .line 380
    invoke-virtual {v1, v2, v2}, Landroidx/recyclerview/widget/RecyclerView$z;->k(II)V

    .line 383
    :cond_18
    iput-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->e:Z

    .line 385
    iget-boolean v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->f:Z

    .line 387
    if-eqz v1, :cond_19

    .line 389
    invoke-direct {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->c()V

    .line 392
    return-void

    .line 393
    :cond_19
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 395
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->v2(I)V

    .line 398
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 400
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->b(I)V

    .line 403
    return-void
.end method
