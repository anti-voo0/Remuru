.class Lcom/google/android/material/shape/y;
.super Lcom/google/android/material/shape/w;
.source "ShapeableDelegateV22.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x16
.end annotation


# instance fields
.field private f:Z

.field private g:F


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/w;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/shape/y;->f:Z

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 10
    invoke-direct {p0, p1}, Lcom/google/android/material/shape/y;->o(Landroid/view/View;)V

    .line 13
    return-void
.end method

.method static synthetic l(Lcom/google/android/material/shape/y;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 3
    return p0
.end method

.method private n()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, v0, Lcom/google/android/material/shape/r;->f:Lcom/google/android/material/shape/e;

    .line 12
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method private o(Landroid/view/View;)V
    .locals 1
    .annotation build Landroidx/annotation/u;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/shape/y$a;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/shape/y$a;-><init>(Lcom/google/android/material/shape/y;)V

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 9
    return-void
.end method

.method private p()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 16
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method private q()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_4

    .line 9
    iget-object v0, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 11
    if-eqz v0, :cond_4

    .line 13
    iget-boolean v1, p0, Lcom/google/android/material/shape/w;->b:Z

    .line 15
    if-eqz v1, :cond_4

    .line 17
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 19
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/r;->E(Landroid/graphics/RectF;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_4

    .line 25
    iget-object v0, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 27
    invoke-static {v0}, Lcom/google/android/material/shape/y;->r(Lcom/google/android/material/shape/r;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 33
    goto/16 :goto_1

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 37
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->A()Lcom/google/android/material/shape/e;

    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 43
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 46
    move-result v0

    .line 47
    iget-object v1, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 49
    invoke-virtual {v1}, Lcom/google/android/material/shape/r;->C()Lcom/google/android/material/shape/e;

    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 55
    invoke-interface {v1, v2}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 58
    move-result v1

    .line 59
    iget-object v2, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 61
    invoke-virtual {v2}, Lcom/google/android/material/shape/r;->s()Lcom/google/android/material/shape/e;

    .line 64
    move-result-object v2

    .line 65
    iget-object v3, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 67
    invoke-interface {v2, v3}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 70
    move-result v2

    .line 71
    iget-object v3, p0, Lcom/google/android/material/shape/w;->c:Lcom/google/android/material/shape/r;

    .line 73
    invoke-virtual {v3}, Lcom/google/android/material/shape/r;->u()Lcom/google/android/material/shape/e;

    .line 76
    move-result-object v3

    .line 77
    iget-object v4, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 79
    invoke-interface {v3, v4}, Lcom/google/android/material/shape/e;->a(Landroid/graphics/RectF;)F

    .line 82
    move-result v3

    .line 83
    const/4 v4, 0x0

    .line 84
    cmpl-float v5, v0, v4

    .line 86
    if-nez v5, :cond_1

    .line 88
    cmpl-float v6, v2, v4

    .line 90
    if-nez v6, :cond_1

    .line 92
    cmpl-float v6, v1, v3

    .line 94
    if-nez v6, :cond_1

    .line 96
    iget-object v0, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 98
    iget v2, v0, Landroid/graphics/RectF;->left:F

    .line 100
    sub-float/2addr v2, v1

    .line 101
    iget v3, v0, Landroid/graphics/RectF;->top:F

    .line 103
    iget v4, v0, Landroid/graphics/RectF;->right:F

    .line 105
    iget v5, v0, Landroid/graphics/RectF;->bottom:F

    .line 107
    invoke-virtual {v0, v2, v3, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 110
    iput v1, p0, Lcom/google/android/material/shape/y;->g:F

    .line 112
    goto :goto_0

    .line 113
    :cond_1
    if-nez v5, :cond_2

    .line 115
    cmpl-float v5, v1, v4

    .line 117
    if-nez v5, :cond_2

    .line 119
    cmpl-float v5, v2, v3

    .line 121
    if-nez v5, :cond_2

    .line 123
    iget-object v0, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 125
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 127
    iget v3, v0, Landroid/graphics/RectF;->top:F

    .line 129
    sub-float/2addr v3, v2

    .line 130
    iget v4, v0, Landroid/graphics/RectF;->right:F

    .line 132
    iget v5, v0, Landroid/graphics/RectF;->bottom:F

    .line 134
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 137
    iput v2, p0, Lcom/google/android/material/shape/y;->g:F

    .line 139
    goto :goto_0

    .line 140
    :cond_2
    cmpl-float v5, v1, v4

    .line 142
    if-nez v5, :cond_3

    .line 144
    cmpl-float v5, v3, v4

    .line 146
    if-nez v5, :cond_3

    .line 148
    cmpl-float v5, v0, v2

    .line 150
    if-nez v5, :cond_3

    .line 152
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 154
    iget v2, v1, Landroid/graphics/RectF;->left:F

    .line 156
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 158
    iget v4, v1, Landroid/graphics/RectF;->right:F

    .line 160
    add-float/2addr v4, v0

    .line 161
    iget v5, v1, Landroid/graphics/RectF;->bottom:F

    .line 163
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 166
    iput v0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 168
    goto :goto_0

    .line 169
    :cond_3
    cmpl-float v2, v2, v4

    .line 171
    if-nez v2, :cond_4

    .line 173
    cmpl-float v2, v3, v4

    .line 175
    if-nez v2, :cond_4

    .line 177
    cmpl-float v1, v0, v1

    .line 179
    if-nez v1, :cond_4

    .line 181
    iget-object v1, p0, Lcom/google/android/material/shape/w;->d:Landroid/graphics/RectF;

    .line 183
    iget v2, v1, Landroid/graphics/RectF;->left:F

    .line 185
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 187
    iget v4, v1, Landroid/graphics/RectF;->right:F

    .line 189
    iget v5, v1, Landroid/graphics/RectF;->bottom:F

    .line 191
    add-float/2addr v5, v0

    .line 192
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 195
    iput v0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 197
    :goto_0
    const/4 v0, 0x1

    .line 198
    return v0

    .line 199
    :cond_4
    :goto_1
    const/4 v0, 0x0

    .line 200
    return v0
.end method

.method private static r(Lcom/google/android/material/shape/r;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->z()Lcom/google/android/material/shape/f;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->B()Lcom/google/android/material/shape/f;

    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->r()Lcom/google/android/material/shape/f;

    .line 20
    move-result-object v0

    .line 21
    instance-of v0, v0, Lcom/google/android/material/shape/p;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {p0}, Lcom/google/android/material/shape/r;->t()Lcom/google/android/material/shape/f;

    .line 28
    move-result-object p0

    .line 29
    instance-of p0, p0, Lcom/google/android/material/shape/p;

    .line 31
    if-eqz p0, :cond_0

    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method


# virtual methods
.method b(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/y;->n()F

    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/shape/y;->p()Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/shape/y;->q()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    move v0, v1

    .line 24
    :goto_1
    iput-boolean v0, p0, Lcom/google/android/material/shape/y;->f:Z

    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/shape/y;->j()Z

    .line 29
    move-result v0

    .line 30
    xor-int/2addr v0, v1

    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 34
    invoke-virtual {p0}, Lcom/google/android/material/shape/y;->j()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 40
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 43
    return-void

    .line 44
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->invalidateOutline()V

    .line 47
    return-void
.end method

.method j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/shape/y;->f:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-boolean v0, p0, Lcom/google/android/material/shape/w;->a:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method m()F
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/shape/y;->g:F

    .line 3
    return v0
.end method
