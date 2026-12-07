.class public abstract Lcom/google/android/material/progressindicator/c;
.super Ljava/lang/Object;
.source "BaseProgressIndicatorSpec.java"


# instance fields
.field public a:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public b:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public c:F

.field public d:Z

.field public e:[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public f:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field public g:I

.field public h:I

.field public i:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public j:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public k:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public l:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public m:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field public n:F
    .annotation build Landroidx/annotation/x;
        from = 0.10000000149011612
        to = 10.0
    .end annotation
.end field

.field public o:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field public p:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v1, v0, [I

    .line 7
    iput-object v1, p0, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    move-result-object v1

    .line 13
    sget v2, Lk5/a$f;->ph:I

    .line 15
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 18
    move-result v1

    .line 19
    sget-object v4, Lk5/a$o;->W:[I

    .line 21
    new-array v7, v0, [I

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, p2

    .line 25
    move v5, p3

    .line 26
    move v6, p4

    .line 27
    invoke-static/range {v2 .. v7}, Lcom/google/android/material/internal/c0;->k(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 30
    move-result-object p1

    .line 31
    sget p2, Lk5/a$o;->h0:I

    .line 33
    invoke-static {v2, p1, p2, v1}, Lcom/google/android/material/resources/c;->d(Landroid/content/Context;Landroid/content/res/TypedArray;II)I

    .line 36
    move-result p2

    .line 37
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->a:I

    .line 39
    sget p2, Lk5/a$o;->g0:I

    .line 41
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 44
    move-result-object p2

    .line 45
    const/high16 p3, 0x3f800000    # 1.0f

    .line 47
    if-eqz p2, :cond_1

    .line 49
    iget p4, p2, Landroid/util/TypedValue;->type:I

    .line 51
    const/4 v1, 0x5

    .line 52
    if-ne p4, v1, :cond_0

    .line 54
    iget p2, p2, Landroid/util/TypedValue;->data:I

    .line 56
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 59
    move-result-object p4

    .line 60
    invoke-virtual {p4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 63
    move-result-object p4

    .line 64
    invoke-static {p2, p4}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    .line 67
    move-result p2

    .line 68
    iget p4, p0, Lcom/google/android/material/progressindicator/c;->a:I

    .line 70
    div-int/lit8 p4, p4, 0x2

    .line 72
    invoke-static {p2, p4}, Ljava/lang/Math;->min(II)I

    .line 75
    move-result p2

    .line 76
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->b:I

    .line 78
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/c;->d:Z

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/4 v1, 0x6

    .line 82
    if-ne p4, v1, :cond_1

    .line 84
    invoke-virtual {p2, p3, p3}, Landroid/util/TypedValue;->getFraction(FF)F

    .line 87
    move-result p2

    .line 88
    const/high16 p4, 0x3f000000    # 0.5f

    .line 90
    invoke-static {p2, p4}, Ljava/lang/Math;->min(FF)F

    .line 93
    move-result p2

    .line 94
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->c:F

    .line 96
    const/4 p2, 0x1

    .line 97
    iput-boolean p2, p0, Lcom/google/android/material/progressindicator/c;->d:Z

    .line 99
    :cond_1
    :goto_0
    sget p2, Lk5/a$o;->d0:I

    .line 101
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 104
    move-result p2

    .line 105
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->g:I

    .line 107
    sget p2, Lk5/a$o;->Y:I

    .line 109
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 112
    move-result p2

    .line 113
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->h:I

    .line 115
    sget p2, Lk5/a$o;->b0:I

    .line 117
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 120
    move-result p2

    .line 121
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->i:I

    .line 123
    sget p2, Lk5/a$o;->m0:I

    .line 125
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 128
    move-result p2

    .line 129
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 132
    move-result p2

    .line 133
    sget p4, Lk5/a$o;->n0:I

    .line 135
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 138
    move-result p4

    .line 139
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 142
    move-result p4

    .line 143
    iput p4, p0, Lcom/google/android/material/progressindicator/c;->j:I

    .line 145
    sget p4, Lk5/a$o;->o0:I

    .line 147
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 150
    move-result p2

    .line 151
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 154
    move-result p2

    .line 155
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->k:I

    .line 157
    sget p2, Lk5/a$o;->i0:I

    .line 159
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 162
    move-result p2

    .line 163
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 166
    move-result p2

    .line 167
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->l:I

    .line 169
    sget p2, Lk5/a$o;->l0:I

    .line 171
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 174
    move-result p2

    .line 175
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->m:I

    .line 177
    sget p2, Lk5/a$o;->Z:I

    .line 179
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 182
    move-result p2

    .line 183
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->n:F

    .line 185
    sget p2, Lk5/a$o;->k0:I

    .line 187
    const p3, 0x3dcccccd    # 0.1f

    .line 190
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 193
    move-result p2

    .line 194
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->o:F

    .line 196
    sget p2, Lk5/a$o;->j0:I

    .line 198
    const p3, 0x3f666666    # 0.9f

    .line 201
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 204
    move-result p2

    .line 205
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->p:F

    .line 207
    invoke-direct {p0, v2, p1}, Lcom/google/android/material/progressindicator/c;->e(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 210
    invoke-direct {p0, v2, p1}, Lcom/google/android/material/progressindicator/c;->f(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 213
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 216
    return-void
.end method

.method private e(Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$o;->a0:I

    .line 3
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    sget p2, Ld/a$b;->J0:I

    .line 12
    invoke-static {p1, p2, v1}, Lcom/google/android/material/color/u;->b(Landroid/content/Context;II)I

    .line 15
    move-result p1

    .line 16
    filled-new-array {p1}, [I

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 22
    return-void

    .line 23
    :cond_0
    sget v0, Lk5/a$o;->a0:I

    .line 25
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 28
    move-result-object v0

    .line 29
    iget v0, v0, Landroid/util/TypedValue;->type:I

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eq v0, v2, :cond_1

    .line 34
    sget p1, Lk5/a$o;->a0:I

    .line 36
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 39
    move-result p1

    .line 40
    filled-new-array {p1}, [I

    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 46
    return-void

    .line 47
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    move-result-object p1

    .line 51
    sget v0, Lk5/a$o;->a0:I

    .line 53
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 56
    move-result p2

    .line 57
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 63
    array-length p1, p1

    .line 64
    if-eqz p1, :cond_2

    .line 66
    return-void

    .line 67
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    const-string p2, "indicatorColors cannot be empty when indicatorColor is not used."

    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p1
.end method

.method private f(Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$o;->f0:I

    .line 3
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget p1, Lk5/a$o;->f0:I

    .line 11
    const/4 v0, -0x1

    .line 12
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/google/android/material/progressindicator/c;->f:I

    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 21
    const/4 v0, 0x0

    .line 22
    aget p2, p2, v0

    .line 24
    iput p2, p0, Lcom/google/android/material/progressindicator/c;->f:I

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 29
    move-result-object p1

    .line 30
    const p2, 0x1010033

    .line 33
    filled-new-array {p2}, [I

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1, p2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 40
    move-result-object p1

    .line 41
    const p2, 0x3e4ccccd    # 0.2f

    .line 44
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 47
    move-result p2

    .line 48
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 51
    const/high16 p1, 0x437f0000    # 255.0f

    .line 53
    mul-float/2addr p2, p1

    .line 54
    float-to-int p1, p2

    .line 55
    iget p2, p0, Lcom/google/android/material/progressindicator/c;->f:I

    .line 57
    invoke-static {p2, p1}, Lcom/google/android/material/color/u;->a(II)I

    .line 60
    move-result p1

    .line 61
    iput p1, p0, Lcom/google/android/material/progressindicator/c;->f:I

    .line 63
    return-void
.end method


# virtual methods
.method public a()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/c;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->a:I

    .line 7
    int-to-float v0, v0

    .line 8
    iget v1, p0, Lcom/google/android/material/progressindicator/c;->c:F

    .line 10
    mul-float/2addr v0, v1

    .line 11
    float-to-int v0, v0

    .line 12
    return v0

    .line 13
    :cond_0
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->b:I

    .line 15
    return v0
.end method

.method public b(Z)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->l:I

    .line 3
    if-lez v0, :cond_2

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->k:I

    .line 9
    if-gtz v0, :cond_1

    .line 11
    :cond_0
    if-eqz p1, :cond_2

    .line 13
    iget p1, p0, Lcom/google/android/material/progressindicator/c;->j:I

    .line 15
    if-lez p1, :cond_2

    .line 17
    :cond_1
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_2
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->h:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->g:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public g()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/c;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->c:F

    .line 7
    const/high16 v1, 0x3f000000    # 0.5f

    .line 9
    cmpl-float v0, v0, v1

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method h()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/c;->i:I

    .line 3
    if-ltz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "indicatorTrackGapSize must be >= 0."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method
