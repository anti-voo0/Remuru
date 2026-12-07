.class public Lcom/airbnb/lottie/animation/keyframe/n;
.super Lcom/airbnb/lottie/animation/keyframe/a;
.source "SplitDimensionPathKeyframeAnimation.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/lottie/animation/keyframe/a<",
        "Landroid/graphics/PointF;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# instance fields
.field private final i:Landroid/graphics/PointF;

.field private final j:Landroid/graphics/PointF;

.field private final k:Lcom/airbnb/lottie/animation/keyframe/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/lottie/animation/keyframe/a<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Lcom/airbnb/lottie/animation/keyframe/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/lottie/animation/keyframe/a<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field protected m:Lcom/airbnb/lottie/value/j;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/lottie/value/j<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field protected n:Lcom/airbnb/lottie/value/j;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/lottie/value/j<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/airbnb/lottie/animation/keyframe/a;Lcom/airbnb/lottie/animation/keyframe/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/animation/keyframe/a<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lcom/airbnb/lottie/animation/keyframe/a<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/animation/keyframe/a;-><init>(Ljava/util/List;)V

    .line 6
    new-instance v0, Landroid/graphics/PointF;

    .line 8
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 11
    iput-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->i:Landroid/graphics/PointF;

    .line 13
    new-instance v0, Landroid/graphics/PointF;

    .line 15
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 18
    iput-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 20
    iput-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->k:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 22
    iput-object p2, p0, Lcom/airbnb/lottie/animation/keyframe/n;->l:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 24
    invoke-virtual {p0}, Lcom/airbnb/lottie/animation/keyframe/a;->f()F

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/animation/keyframe/n;->m(F)V

    .line 31
    return-void
.end method


# virtual methods
.method public bridge synthetic h()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/animation/keyframe/n;->p()Landroid/graphics/PointF;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method bridge synthetic i(Lcom/airbnb/lottie/value/a;F)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/animation/keyframe/n;->q(Lcom/airbnb/lottie/value/a;F)Landroid/graphics/PointF;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->k:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 3
    invoke-virtual {v0, p1}, Lcom/airbnb/lottie/animation/keyframe/a;->m(F)V

    .line 6
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->l:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 8
    invoke-virtual {v0, p1}, Lcom/airbnb/lottie/animation/keyframe/a;->m(F)V

    .line 11
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->i:Landroid/graphics/PointF;

    .line 13
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->k:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 15
    invoke-virtual {v0}, Lcom/airbnb/lottie/animation/keyframe/a;->h()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Float;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->l:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 27
    invoke-virtual {v1}, Lcom/airbnb/lottie/animation/keyframe/a;->h()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Float;

    .line 33
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 36
    move-result v1

    .line 37
    invoke-virtual {p1, v0, v1}, Landroid/graphics/PointF;->set(FF)V

    .line 40
    const/4 p1, 0x0

    .line 41
    :goto_0
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/a;->a:Ljava/util/List;

    .line 43
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 46
    move-result v0

    .line 47
    if-ge p1, v0, :cond_0

    .line 49
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/a;->a:Ljava/util/List;

    .line 51
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/airbnb/lottie/animation/keyframe/a$b;

    .line 57
    invoke-interface {v0}, Lcom/airbnb/lottie/animation/keyframe/a$b;->d()V

    .line 60
    add-int/lit8 p1, p1, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    return-void
.end method

.method public p()Landroid/graphics/PointF;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/lottie/animation/keyframe/n;->q(Lcom/airbnb/lottie/value/a;F)Landroid/graphics/PointF;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method q(Lcom/airbnb/lottie/value/a;F)Landroid/graphics/PointF;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/value/a<",
            "Landroid/graphics/PointF;",
            ">;F)",
            "Landroid/graphics/PointF;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->m:Lcom/airbnb/lottie/value/j;

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->k:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 8
    invoke-virtual {p1}, Lcom/airbnb/lottie/animation/keyframe/a;->b()Lcom/airbnb/lottie/value/a;

    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object v1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->k:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 16
    invoke-virtual {v1}, Lcom/airbnb/lottie/animation/keyframe/a;->d()F

    .line 19
    move-result v9

    .line 20
    iget-object v1, p1, Lcom/airbnb/lottie/value/a;->h:Ljava/lang/Float;

    .line 22
    iget-object v2, p0, Lcom/airbnb/lottie/animation/keyframe/n;->m:Lcom/airbnb/lottie/value/j;

    .line 24
    iget v3, p1, Lcom/airbnb/lottie/value/a;->g:F

    .line 26
    if-nez v1, :cond_0

    .line 28
    move v4, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 33
    move-result v1

    .line 34
    move v4, v1

    .line 35
    :goto_0
    iget-object v1, p1, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 37
    move-object v5, v1

    .line 38
    check-cast v5, Ljava/lang/Float;

    .line 40
    iget-object p1, p1, Lcom/airbnb/lottie/value/a;->c:Ljava/lang/Object;

    .line 42
    move-object v6, p1

    .line 43
    check-cast v6, Ljava/lang/Float;

    .line 45
    move v8, p2

    .line 46
    move v7, p2

    .line 47
    invoke-virtual/range {v2 .. v9}, Lcom/airbnb/lottie/value/j;->b(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    move v6, v7

    .line 52
    check-cast p1, Ljava/lang/Float;

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v6, p2

    .line 56
    move-object p1, v0

    .line 57
    :goto_1
    iget-object p2, p0, Lcom/airbnb/lottie/animation/keyframe/n;->n:Lcom/airbnb/lottie/value/j;

    .line 59
    if-eqz p2, :cond_3

    .line 61
    iget-object p2, p0, Lcom/airbnb/lottie/animation/keyframe/n;->l:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 63
    invoke-virtual {p2}, Lcom/airbnb/lottie/animation/keyframe/a;->b()Lcom/airbnb/lottie/value/a;

    .line 66
    move-result-object p2

    .line 67
    if-eqz p2, :cond_3

    .line 69
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->l:Lcom/airbnb/lottie/animation/keyframe/a;

    .line 71
    invoke-virtual {v0}, Lcom/airbnb/lottie/animation/keyframe/a;->d()F

    .line 74
    move-result v8

    .line 75
    iget-object v0, p2, Lcom/airbnb/lottie/value/a;->h:Ljava/lang/Float;

    .line 77
    iget-object v1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->n:Lcom/airbnb/lottie/value/j;

    .line 79
    iget v2, p2, Lcom/airbnb/lottie/value/a;->g:F

    .line 81
    if-nez v0, :cond_2

    .line 83
    move v3, v2

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 88
    move-result v0

    .line 89
    move v3, v0

    .line 90
    :goto_2
    iget-object v0, p2, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 92
    move-object v4, v0

    .line 93
    check-cast v4, Ljava/lang/Float;

    .line 95
    iget-object p2, p2, Lcom/airbnb/lottie/value/a;->c:Ljava/lang/Object;

    .line 97
    move-object v5, p2

    .line 98
    check-cast v5, Ljava/lang/Float;

    .line 100
    move v7, v6

    .line 101
    invoke-virtual/range {v1 .. v8}, Lcom/airbnb/lottie/value/j;->b(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    .line 104
    move-result-object p2

    .line 105
    move-object v0, p2

    .line 106
    check-cast v0, Ljava/lang/Float;

    .line 108
    :cond_3
    const/4 p2, 0x0

    .line 109
    if-nez p1, :cond_4

    .line 111
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 113
    iget-object v1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->i:Landroid/graphics/PointF;

    .line 115
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 117
    invoke-virtual {p1, v1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    iget-object v1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 123
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 126
    move-result p1

    .line 127
    invoke-virtual {v1, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 130
    :goto_3
    if-nez v0, :cond_5

    .line 132
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 134
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 136
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->i:Landroid/graphics/PointF;

    .line 138
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 140
    invoke-virtual {p1, p2, v0}, Landroid/graphics/PointF;->set(FF)V

    .line 143
    goto :goto_4

    .line 144
    :cond_5
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 146
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 148
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 151
    move-result v0

    .line 152
    invoke-virtual {p1, p2, v0}, Landroid/graphics/PointF;->set(FF)V

    .line 155
    :goto_4
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->j:Landroid/graphics/PointF;

    .line 157
    return-object p1
.end method

.method public r(Lcom/airbnb/lottie/value/j;)V
    .locals 2
    .param p1    # Lcom/airbnb/lottie/value/j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/value/j<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->m:Lcom/airbnb/lottie/value/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/value/j;->c(Lcom/airbnb/lottie/animation/keyframe/a;)V

    .line 9
    :cond_0
    iput-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->m:Lcom/airbnb/lottie/value/j;

    .line 11
    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p1, p0}, Lcom/airbnb/lottie/value/j;->c(Lcom/airbnb/lottie/animation/keyframe/a;)V

    .line 16
    :cond_1
    return-void
.end method

.method public s(Lcom/airbnb/lottie/value/j;)V
    .locals 2
    .param p1    # Lcom/airbnb/lottie/value/j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/value/j<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/animation/keyframe/n;->n:Lcom/airbnb/lottie/value/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/value/j;->c(Lcom/airbnb/lottie/animation/keyframe/a;)V

    .line 9
    :cond_0
    iput-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/n;->n:Lcom/airbnb/lottie/value/j;

    .line 11
    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p1, p0}, Lcom/airbnb/lottie/value/j;->c(Lcom/airbnb/lottie/animation/keyframe/a;)V

    .line 16
    :cond_1
    return-void
.end method
