.class public final Lcom/google/android/material/loadingindicator/b;
.super Landroid/graphics/drawable/Drawable;
.source "LoadingIndicatorDrawable.java"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;


# instance fields
.field a:Lcom/google/android/material/progressindicator/a;

.field private final b:Landroid/content/Context;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final c:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private d:Lcom/google/android/material/loadingindicator/c;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private e:Lcom/google/android/material/loadingindicator/a;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field f:Landroid/graphics/Paint;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field g:I
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
        to = 0xffL
    .end annotation
.end field

.field private h:Landroid/graphics/drawable/Drawable;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;Lcom/google/android/material/loadingindicator/c;Lcom/google/android/material/loadingindicator/a;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/loadingindicator/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/material/loadingindicator/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->b:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/loadingindicator/b;->c:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 8
    iput-object p3, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 10
    iput-object p4, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 12
    new-instance p1, Lcom/google/android/material/progressindicator/a;

    .line 14
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->a:Lcom/google/android/material/progressindicator/a;

    .line 19
    new-instance p1, Landroid/graphics/Paint;

    .line 21
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 24
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->f:Landroid/graphics/Paint;

    .line 26
    invoke-virtual {p4, p0}, Lcom/google/android/material/loadingindicator/a;->j(Lcom/google/android/material/loadingindicator/b;)V

    .line 29
    const/16 p1, 0xff

    .line 31
    invoke-virtual {p0, p1}, Lcom/google/android/material/loadingindicator/b;->setAlpha(I)V

    .line 34
    return-void
.end method

.method public static a(Landroid/content/Context;Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;)Lcom/google/android/material/loadingindicator/b;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/loadingindicator/b;

    .line 3
    new-instance v1, Lcom/google/android/material/loadingindicator/c;

    .line 5
    invoke-direct {v1, p1}, Lcom/google/android/material/loadingindicator/c;-><init>(Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;)V

    .line 8
    new-instance v2, Lcom/google/android/material/loadingindicator/a;

    .line 10
    invoke-direct {v2, p1}, Lcom/google/android/material/loadingindicator/a;-><init>(Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;)V

    .line 13
    invoke-direct {v0, p0, p1, v1, v2}, Lcom/google/android/material/loadingindicator/b;-><init>(Landroid/content/Context;Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;Lcom/google/android/material/loadingindicator/c;Lcom/google/android/material/loadingindicator/a;)V

    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    move-result-object p0

    .line 20
    sget p1, Lk5/a$g;->q:I

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p0, p1, v1}, Landroidx/vectordrawable/graphics/drawable/i;->e(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroidx/vectordrawable/graphics/drawable/i;

    .line 26
    move-result-object p0

    .line 27
    iput-object p0, v0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 29
    return-object v0
.end method

.method private e()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->a:Lcom/google/android/material/progressindicator/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v2, p0, Lcom/google/android/material/loadingindicator/b;->b:Landroid/content/Context;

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
.method b()Lcom/google/android/material/loadingindicator/a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 3
    return-object v0
.end method

.method c()Lcom/google/android/material/loadingindicator/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 3
    return-object v0
.end method

.method public d()Landroid/graphics/drawable/Drawable;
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
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 3
    return-object v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 4
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_2

    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/loadingindicator/b;->e()Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 37
    if-eqz v0, :cond_1

    .line 39
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 42
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 44
    iget-object v1, p0, Lcom/google/android/material/loadingindicator/b;->c:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 46
    iget-object v1, v1, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->e:[I

    .line 48
    const/4 v2, 0x0

    .line 49
    aget v1, v1, v2

    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 54
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 56
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 59
    return-void

    .line 60
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 63
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 65
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/loadingindicator/c;->a(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    .line 68
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 70
    iget-object v1, p0, Lcom/google/android/material/loadingindicator/b;->f:Landroid/graphics/Paint;

    .line 72
    iget-object v2, p0, Lcom/google/android/material/loadingindicator/b;->c:Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;

    .line 74
    iget v2, v2, Lcom/google/android/material/loadingindicator/LoadingIndicatorSpec;->f:I

    .line 76
    iget v3, p0, Lcom/google/android/material/loadingindicator/b;->g:I

    .line 78
    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/google/android/material/loadingindicator/c;->b(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    .line 81
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 83
    iget-object v1, p0, Lcom/google/android/material/loadingindicator/b;->f:Landroid/graphics/Paint;

    .line 85
    iget-object v2, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 87
    iget-object v2, v2, Lcom/google/android/material/loadingindicator/a;->h:Lcom/google/android/material/loadingindicator/c$a;

    .line 89
    iget v3, p0, Lcom/google/android/material/loadingindicator/b;->g:I

    .line 91
    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/google/android/material/loadingindicator/c;->c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/loadingindicator/c$a;I)V

    .line 94
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 97
    :cond_2
    :goto_0
    return-void
.end method

.method f(Lcom/google/android/material/loadingindicator/a;)V
    .locals 0
    .param p1    # Lcom/google/android/material/loadingindicator/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 3
    invoke-virtual {p1, p0}, Lcom/google/android/material/loadingindicator/a;->j(Lcom/google/android/material/loadingindicator/b;)V

    .line 6
    return-void
.end method

.method g(Lcom/google/android/material/loadingindicator/c;)V
    .locals 0
    .param p1    # Lcom/google/android/material/loadingindicator/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 3
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/b;->g:I

    .line 3
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/loadingindicator/c;->d()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->d:Lcom/google/android/material/loadingindicator/c;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/loadingindicator/c;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public h(Landroid/graphics/drawable/Drawable;)V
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
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/b;->h:Landroid/graphics/drawable/Drawable;

    .line 3
    return-void
.end method

.method public i(ZZZ)Z
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 4
    move-result p2

    .line 5
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/loadingindicator/a;->e()V

    .line 10
    if-eqz p1, :cond_0

    .line 12
    if-eqz p3, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/google/android/material/loadingindicator/b;->e()Z

    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    iget-object p1, p0, Lcom/google/android/material/loadingindicator/b;->e:Lcom/google/android/material/loadingindicator/a;

    .line 22
    invoke-virtual {p1}, Lcom/google/android/material/loadingindicator/a;->o()V

    .line 25
    :cond_0
    return p2
.end method

.method public invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 10
    :cond_0
    return-void
.end method

.method public scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1, p0, p2, p3, p4}, Landroid/graphics/drawable/Drawable$Callback;->scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V

    .line 10
    :cond_0
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/loadingindicator/b;->g:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/loadingindicator/b;->g:I

    .line 7
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/b;->f:Landroid/graphics/Paint;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p1}, Lcom/google/android/material/loadingindicator/b;->i(ZZZ)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1, p0, p2}, Landroid/graphics/drawable/Drawable$Callback;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V

    .line 10
    :cond_0
    return-void
.end method
