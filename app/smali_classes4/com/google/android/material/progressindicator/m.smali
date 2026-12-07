.class public final Lcom/google/android/material/progressindicator/m;
.super Lcom/google/android/material/progressindicator/j;
.source "IndeterminateDrawable.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/google/android/material/progressindicator/c;",
        ">",
        "Lcom/google/android/material/progressindicator/j;"
    }
.end annotation


# instance fields
.field private u:Lcom/google/android/material/progressindicator/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;"
        }
    .end annotation
.end field

.field private v:Lcom/google/android/material/progressindicator/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/progressindicator/l<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation
.end field

.field private w:Landroid/graphics/drawable/Drawable;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/l;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/material/progressindicator/l;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/c;",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;",
            "Lcom/google/android/material/progressindicator/l<",
            "Landroid/animation/ObjectAnimator;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/progressindicator/j;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;)V

    .line 4
    iput-object p3, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 6
    invoke-virtual {p0, p4}, Lcom/google/android/material/progressindicator/m;->J(Lcom/google/android/material/progressindicator/l;)V

    .line 9
    return-void
.end method

.method public static B(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/m;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ")",
            "Lcom/google/android/material/progressindicator/m<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/d;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/progressindicator/d;-><init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V

    .line 6
    invoke-static {p0, p1, v0}, Lcom/google/android/material/progressindicator/m;->C(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;Lcom/google/android/material/progressindicator/d;)Lcom/google/android/material/progressindicator/m;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method static C(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;Lcom/google/android/material/progressindicator/d;)Lcom/google/android/material/progressindicator/m;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            "Lcom/google/android/material/progressindicator/d;",
            ")",
            "Lcom/google/android/material/progressindicator/m<",
            "Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/m;

    .line 3
    iget v1, p1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->q:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 8
    new-instance v1, Lcom/google/android/material/progressindicator/f;

    .line 10
    invoke-direct {v1, p0, p1}, Lcom/google/android/material/progressindicator/f;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Lcom/google/android/material/progressindicator/e;

    .line 16
    invoke-direct {v1, p1}, Lcom/google/android/material/progressindicator/e;-><init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V

    .line 19
    :goto_0
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/google/android/material/progressindicator/m;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/l;)V

    .line 22
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    move-result-object p0

    .line 26
    sget p1, Lk5/a$g;->q:I

    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-static {p0, p1, p2}, Landroidx/vectordrawable/graphics/drawable/i;->e(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroidx/vectordrawable/graphics/drawable/i;

    .line 32
    move-result-object p0

    .line 33
    iput-object p0, v0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 35
    return-object v0
.end method

.method public static D(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/m;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ")",
            "Lcom/google/android/material/progressindicator/m<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/n;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/progressindicator/n;-><init>(Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V

    .line 6
    invoke-static {p0, p1, v0}, Lcom/google/android/material/progressindicator/m;->E(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;Lcom/google/android/material/progressindicator/n;)Lcom/google/android/material/progressindicator/m;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method static E(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;Lcom/google/android/material/progressindicator/n;)Lcom/google/android/material/progressindicator/m;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/progressindicator/n;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            "Lcom/google/android/material/progressindicator/n;",
            ")",
            "Lcom/google/android/material/progressindicator/m<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/progressindicator/m;

    .line 3
    iget v1, p1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->q:I

    .line 5
    if-nez v1, :cond_0

    .line 7
    new-instance v1, Lcom/google/android/material/progressindicator/o;

    .line 9
    invoke-direct {v1, p1}, Lcom/google/android/material/progressindicator/o;-><init>(Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Lcom/google/android/material/progressindicator/p;

    .line 15
    invoke-direct {v1, p0, p1}, Lcom/google/android/material/progressindicator/p;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V

    .line 18
    :goto_0
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/google/android/material/progressindicator/m;-><init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/c;Lcom/google/android/material/progressindicator/k;Lcom/google/android/material/progressindicator/l;)V

    .line 21
    return-object v0
.end method

.method private I()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->c:Lcom/google/android/material/progressindicator/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->a:Landroid/content/Context;

    .line 8
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v2}, Lcom/google/android/material/progressindicator/a;->a(Landroid/content/ContentResolver;)F

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    cmpl-float v0, v0, v2

    .line 19
    if-nez v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    return v1
.end method


# virtual methods
.method A(ZZZ)Z
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/progressindicator/j;->A(ZZZ)Z

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/m;->I()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->isRunning()Z

    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 26
    iget-object p2, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 28
    invoke-virtual {p2}, Lcom/google/android/material/progressindicator/l;->a()V

    .line 31
    :cond_1
    if-eqz p1, :cond_3

    .line 33
    if-nez p3, :cond_2

    .line 35
    return v0

    .line 36
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 38
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/l;->i()V

    .line 41
    :cond_3
    return v0
.end method

.method F()Lcom/google/android/material/progressindicator/l;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/progressindicator/l<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 3
    return-object v0
.end method

.method G()Lcom/google/android/material/progressindicator/k;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    return-object v0
.end method

.method public H()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 3
    return-object v0
.end method

.method J(Lcom/google/android/material/progressindicator/l;)V
    .locals 0
    .param p1    # Lcom/google/android/material/progressindicator/l;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/progressindicator/l<",
            "Landroid/animation/ObjectAnimator;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 3
    invoke-virtual {p1, p0}, Lcom/google/android/material/progressindicator/l;->e(Lcom/google/android/material/progressindicator/m;)V

    .line 6
    return-void
.end method

.method K(Lcom/google/android/material/progressindicator/k;)V
    .locals 0
    .param p1    # Lcom/google/android/material/progressindicator/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/progressindicator/k<",
            "TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    return-void
.end method

.method public L(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 3
    return-void
.end method

.method public bridge synthetic b(Landroidx/vectordrawable/graphics/drawable/b$a;)Z
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->b(Landroidx/vectordrawable/graphics/drawable/b$a;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic c(Landroidx/vectordrawable/graphics/drawable/b$a;)V
    .locals 0
    .param p1    # Landroidx/vectordrawable/graphics/drawable/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->c(Landroidx/vectordrawable/graphics/drawable/b$a;)V

    .line 4
    return-void
.end method

.method public bridge synthetic d()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->d()V

    .line 4
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 14
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object v1, p1

    .line 2
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_a

    .line 12
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_a

    .line 18
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->p:Landroid/graphics/Rect;

    .line 20
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto/16 :goto_5

    .line 28
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/m;->I()Z

    .line 31
    move-result v0

    .line 32
    const/4 v8, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 37
    if-eqz v0, :cond_1

    .line 39
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 46
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 48
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 50
    iget-object v2, v2, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 52
    aget v2, v2, v8

    .line 54
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 57
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->w:Landroid/graphics/drawable/Drawable;

    .line 59
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 62
    return-void

    .line 63
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 66
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 68
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->k()F

    .line 75
    move-result v3

    .line 76
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->q()Z

    .line 79
    move-result v4

    .line 80
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->p()Z

    .line 83
    move-result v5

    .line 84
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/progressindicator/k;->h(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 87
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 89
    iget v9, v0, Lcom/google/android/material/progressindicator/c;->i:I

    .line 91
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 94
    move-result v6

    .line 95
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 97
    instance-of v1, v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 99
    const/4 v2, 0x1

    .line 100
    if-nez v1, :cond_3

    .line 102
    instance-of v1, v0, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 104
    if-eqz v1, :cond_2

    .line 106
    move-object v1, v0

    .line 107
    check-cast v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;

    .line 109
    iget-boolean v1, v1, Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;->u:Z

    .line 111
    if-eqz v1, :cond_2

    .line 113
    goto :goto_0

    .line 114
    :cond_2
    move v10, v8

    .line 115
    goto :goto_1

    .line 116
    :cond_3
    :goto_0
    move v10, v2

    .line 117
    :goto_1
    if-eqz v10, :cond_4

    .line 119
    if-nez v9, :cond_4

    .line 121
    invoke-virtual {v0, v8}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_4

    .line 127
    move v11, v2

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    move v11, v8

    .line 130
    :goto_2
    if-eqz v11, :cond_5

    .line 132
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 134
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 136
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 138
    iget v5, v1, Lcom/google/android/material/progressindicator/c;->f:I

    .line 140
    const/4 v3, 0x0

    .line 141
    const/high16 v4, 0x3f800000    # 1.0f

    .line 143
    const/4 v7, 0x0

    .line 144
    move-object v1, p1

    .line 145
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 148
    :goto_3
    move v7, v9

    .line 149
    goto/16 :goto_4

    .line 151
    :cond_5
    if-eqz v10, :cond_7

    .line 153
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 155
    iget-object v0, v0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 157
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lcom/google/android/material/progressindicator/k$a;

    .line 163
    iget-object v1, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 165
    iget-object v1, v1, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 167
    invoke-static {v1, v2}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 170
    move-result-object v1

    .line 171
    move-object v12, v1

    .line 172
    check-cast v12, Lcom/google/android/material/progressindicator/k$a;

    .line 174
    iget-object v1, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 176
    instance-of v2, v1, Lcom/google/android/material/progressindicator/n;

    .line 178
    if-eqz v2, :cond_6

    .line 180
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 182
    iget v4, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 184
    iget-object v0, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 186
    iget v5, v0, Lcom/google/android/material/progressindicator/c;->f:I

    .line 188
    const/4 v3, 0x0

    .line 189
    move-object v0, v1

    .line 190
    move v7, v9

    .line 191
    move-object v1, p1

    .line 192
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 195
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 197
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 199
    iget v3, v12, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 201
    iget-object v1, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 203
    iget v5, v1, Lcom/google/android/material/progressindicator/c;->f:I

    .line 205
    const/high16 v4, 0x3f800000    # 1.0f

    .line 207
    move-object v1, p1

    .line 208
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 211
    goto :goto_4

    .line 212
    :cond_6
    move-object v1, p1

    .line 213
    move v7, v9

    .line 214
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 217
    iget v2, v12, Lcom/google/android/material/progressindicator/k$a;->g:F

    .line 219
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->rotate(F)V

    .line 222
    iget-object v2, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 224
    move-object v3, v2

    .line 225
    iget-object v2, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 227
    iget v4, v12, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 229
    iget v0, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 231
    const/high16 v5, 0x3f800000    # 1.0f

    .line 233
    add-float/2addr v0, v5

    .line 234
    iget-object v5, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 236
    iget v5, v5, Lcom/google/android/material/progressindicator/c;->f:I

    .line 238
    move v13, v4

    .line 239
    move v4, v0

    .line 240
    move-object v0, v3

    .line 241
    move v3, v13

    .line 242
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 245
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 248
    goto :goto_4

    .line 249
    :cond_7
    move-object v1, p1

    .line 250
    goto :goto_3

    .line 251
    :goto_4
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 253
    iget-object v0, v0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 255
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 258
    move-result v0

    .line 259
    if-ge v8, v0, :cond_9

    .line 261
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 263
    iget-object v0, v0, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 265
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Lcom/google/android/material/progressindicator/k$a;

    .line 271
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/j;->m()F

    .line 274
    move-result v2

    .line 275
    iput v2, v0, Lcom/google/android/material/progressindicator/k$a;->f:F

    .line 277
    iget-object v2, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 279
    iget-object v3, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 281
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 284
    move-result v4

    .line 285
    invoke-virtual {v2, p1, v3, v0, v4}, Lcom/google/android/material/progressindicator/k;->c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$a;I)V

    .line 288
    if-lez v8, :cond_8

    .line 290
    if-nez v11, :cond_8

    .line 292
    if-eqz v10, :cond_8

    .line 294
    iget-object v2, p0, Lcom/google/android/material/progressindicator/m;->v:Lcom/google/android/material/progressindicator/l;

    .line 296
    iget-object v2, v2, Lcom/google/android/material/progressindicator/l;->b:Ljava/util/List;

    .line 298
    add-int/lit8 v3, v8, -0x1

    .line 300
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 303
    move-result-object v2

    .line 304
    check-cast v2, Lcom/google/android/material/progressindicator/k$a;

    .line 306
    iget-object v3, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 308
    iget-object v4, p0, Lcom/google/android/material/progressindicator/j;->n:Landroid/graphics/Paint;

    .line 310
    iget v2, v2, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 312
    iget v0, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 314
    iget-object v5, p0, Lcom/google/android/material/progressindicator/j;->b:Lcom/google/android/material/progressindicator/c;

    .line 316
    iget v5, v5, Lcom/google/android/material/progressindicator/c;->f:I

    .line 318
    move-object v13, v4

    .line 319
    move v4, v0

    .line 320
    move-object v0, v3

    .line 321
    move v3, v2

    .line 322
    move-object v2, v13

    .line 323
    invoke-virtual/range {v0 .. v7}, Lcom/google/android/material/progressindicator/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 326
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 328
    move-object v1, p1

    .line 329
    goto :goto_4

    .line 330
    :cond_9
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 333
    :cond_a
    :goto_5
    return-void
.end method

.method public bridge synthetic getAlpha()I
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->getAlpha()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/k;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/m;->u:Lcom/google/android/material/progressindicator/k;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/progressindicator/k;->f()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public bridge synthetic isRunning()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->isRunning()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public n()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0, v0}, Lcom/google/android/material/progressindicator/m;->z(ZZZ)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public bridge synthetic p()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->p()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic q()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->q()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->setAlpha(I)V

    .line 4
    return-void
.end method

.method public bridge synthetic setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/j;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 4
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/m;->z(ZZZ)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public bridge synthetic start()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->start()V

    .line 4
    return-void
.end method

.method public bridge synthetic stop()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/progressindicator/j;->stop()V

    .line 4
    return-void
.end method

.method public bridge synthetic z(ZZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/material/progressindicator/j;->z(ZZZ)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method
