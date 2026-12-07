.class Landroidx/core/view/insets/f;
.super Ljava/lang/Object;
.source "ProtectionGroup.java"

# interfaces
.implements Landroidx/core/view/insets/i$c;


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/view/insets/e;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Landroidx/core/view/insets/i;

.field private c:Landroidx/core/graphics/m;

.field private d:Landroidx/core/graphics/m;

.field private e:I

.field private f:Z


# direct methods
.method constructor <init>(Landroidx/core/view/insets/i;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/insets/i;",
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 11
    sget-object v0, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 13
    iput-object v0, p0, Landroidx/core/view/insets/f;->c:Landroidx/core/graphics/m;

    .line 15
    iput-object v0, p0, Landroidx/core/view/insets/f;->d:Landroidx/core/graphics/m;

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, p2, v0}, Landroidx/core/view/insets/f;->f(Ljava/util/List;Z)V

    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-direct {p0, p2, v0}, Landroidx/core/view/insets/f;->f(Ljava/util/List;Z)V

    .line 25
    invoke-virtual {p1, p0}, Landroidx/core/view/insets/i;->g(Landroidx/core/view/insets/i$c;)V

    .line 28
    iput-object p1, p0, Landroidx/core/view/insets/f;->b:Landroidx/core/view/insets/i;

    .line 30
    return-void
.end method

.method private f(Ljava/util/List;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/core/view/insets/e;

    .line 14
    invoke-virtual {v2}, Landroidx/core/view/insets/e;->o()Z

    .line 17
    move-result v3

    .line 18
    if-eq v3, p2, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {v2}, Landroidx/core/view/insets/e;->k()Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    if-nez v3, :cond_1

    .line 27
    invoke-virtual {v2, p0}, Landroidx/core/view/insets/e;->r(Ljava/lang/Object;)V

    .line 30
    iget-object v3, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 40
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    const-string v0, " is already controlled by "

    .line 50
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p2

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_2
    return-void
.end method

.method private j()V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 3
    iget-object v1, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    :goto_0
    if-ltz v1, :cond_0

    .line 13
    iget-object v2, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/core/view/insets/e;

    .line 21
    iget-object v3, p0, Landroidx/core/view/insets/f;->c:Landroidx/core/graphics/m;

    .line 23
    iget-object v4, p0, Landroidx/core/view/insets/f;->d:Landroidx/core/graphics/m;

    .line 25
    invoke-virtual {v2, v3, v4, v0}, Landroidx/core/view/insets/e;->h(Landroidx/core/graphics/m;Landroidx/core/graphics/m;Landroidx/core/graphics/m;)Landroidx/core/graphics/m;

    .line 28
    move-result-object v2

    .line 29
    invoke-static {v0, v2}, Landroidx/core/graphics/m;->b(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)Landroidx/core/graphics/m;

    .line 32
    move-result-object v0

    .line 33
    add-int/lit8 v1, v1, -0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/view/insets/f;->e:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-lez v0, :cond_0

    .line 6
    move v2, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    sub-int/2addr v0, v1

    .line 10
    iput v0, p0, Landroidx/core/view/insets/f;->e:I

    .line 12
    if-eqz v2, :cond_1

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-direct {p0}, Landroidx/core/view/insets/f;->j()V

    .line 19
    :cond_1
    return-void
.end method

.method public b(ILandroidx/core/graphics/m;Landroid/graphics/RectF;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/f;->d:Landroidx/core/graphics/m;

    .line 3
    iget-object v1, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    sub-int/2addr v1, v2

    .line 11
    :goto_0
    if-ltz v1, :cond_9

    .line 13
    iget-object v3, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/core/view/insets/e;

    .line 21
    invoke-virtual {v3}, Landroidx/core/view/insets/e;->m()I

    .line 24
    move-result v4

    .line 25
    and-int v5, v4, p1

    .line 27
    if-nez v5, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {v3, v2}, Landroidx/core/view/insets/e;->x(Z)V

    .line 33
    if-eq v4, v2, :cond_7

    .line 35
    const/4 v5, 0x2

    .line 36
    if-eq v4, v5, :cond_5

    .line 38
    const/4 v5, 0x4

    .line 39
    if-eq v4, v5, :cond_3

    .line 41
    const/16 v5, 0x8

    .line 43
    if-eq v4, v5, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v4, v0, Landroidx/core/graphics/m;->d:I

    .line 48
    if-lez v4, :cond_2

    .line 50
    iget v5, p2, Landroidx/core/graphics/m;->d:I

    .line 52
    int-to-float v5, v5

    .line 53
    int-to-float v4, v4

    .line 54
    div-float/2addr v5, v4

    .line 55
    invoke-virtual {v3, v5}, Landroidx/core/view/insets/e;->w(F)V

    .line 58
    :cond_2
    iget v4, p3, Landroid/graphics/RectF;->bottom:F

    .line 60
    invoke-virtual {v3, v4}, Landroidx/core/view/insets/e;->v(F)V

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    iget v4, v0, Landroidx/core/graphics/m;->c:I

    .line 66
    if-lez v4, :cond_4

    .line 68
    iget v5, p2, Landroidx/core/graphics/m;->c:I

    .line 70
    int-to-float v5, v5

    .line 71
    int-to-float v4, v4

    .line 72
    div-float/2addr v5, v4

    .line 73
    invoke-virtual {v3, v5}, Landroidx/core/view/insets/e;->w(F)V

    .line 76
    :cond_4
    iget v4, p3, Landroid/graphics/RectF;->right:F

    .line 78
    invoke-virtual {v3, v4}, Landroidx/core/view/insets/e;->v(F)V

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    iget v4, v0, Landroidx/core/graphics/m;->b:I

    .line 84
    if-lez v4, :cond_6

    .line 86
    iget v5, p2, Landroidx/core/graphics/m;->b:I

    .line 88
    int-to-float v5, v5

    .line 89
    int-to-float v4, v4

    .line 90
    div-float/2addr v5, v4

    .line 91
    invoke-virtual {v3, v5}, Landroidx/core/view/insets/e;->w(F)V

    .line 94
    :cond_6
    iget v4, p3, Landroid/graphics/RectF;->top:F

    .line 96
    invoke-virtual {v3, v4}, Landroidx/core/view/insets/e;->v(F)V

    .line 99
    goto :goto_1

    .line 100
    :cond_7
    iget v4, v0, Landroidx/core/graphics/m;->a:I

    .line 102
    if-lez v4, :cond_8

    .line 104
    iget v5, p2, Landroidx/core/graphics/m;->a:I

    .line 106
    int-to-float v5, v5

    .line 107
    int-to-float v4, v4

    .line 108
    div-float/2addr v5, v4

    .line 109
    invoke-virtual {v3, v5}, Landroidx/core/view/insets/e;->w(F)V

    .line 112
    :cond_8
    iget v4, p3, Landroid/graphics/RectF;->left:F

    .line 114
    invoke-virtual {v3, v4}, Landroidx/core/view/insets/e;->v(F)V

    .line 117
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 119
    goto :goto_0

    .line 120
    :cond_9
    return-void
.end method

.method public c(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/view/insets/f;->c:Landroidx/core/graphics/m;

    .line 3
    iput-object p2, p0, Landroidx/core/view/insets/f;->d:Landroidx/core/graphics/m;

    .line 5
    invoke-direct {p0}, Landroidx/core/view/insets/f;->j()V

    .line 8
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/view/insets/f;->e:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/core/view/insets/f;->e:I

    .line 7
    return-void
.end method

.method public e(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    :goto_0
    if-ltz v0, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/core/view/insets/e;

    .line 19
    invoke-virtual {v1, p1}, Landroidx/core/view/insets/e;->g(I)V

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method g()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/view/insets/f;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/core/view/insets/f;->f:Z

    .line 9
    iget-object v1, p0, Landroidx/core/view/insets/f;->b:Landroidx/core/view/insets/i;

    .line 11
    invoke-virtual {v1, p0}, Landroidx/core/view/insets/i;->l(Landroidx/core/view/insets/i$c;)V

    .line 14
    iget-object v1, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v1

    .line 20
    sub-int/2addr v1, v0

    .line 21
    :goto_0
    if-ltz v1, :cond_1

    .line 23
    iget-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/core/view/insets/e;

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {v0, v2}, Landroidx/core/view/insets/e;->r(Ljava/lang/Object;)V

    .line 35
    add-int/lit8 v1, v1, -0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 43
    return-void
.end method

.method h(I)Landroidx/core/view/insets/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/core/view/insets/e;

    .line 9
    return-object p1
.end method

.method i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/f;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
