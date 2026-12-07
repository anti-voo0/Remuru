.class public Lcom/google/android/material/carousel/MaskableFrameLayout;
.super Landroid/widget/FrameLayout;
.source "MaskableFrameLayout.java"

# interfaces
.implements Lcom/google/android/material/carousel/m;
.implements Lcom/google/android/material/shape/v;


# static fields
.field private static final j:I = -0x1


# instance fields
.field private a:F

.field private final b:Landroid/graphics/RectF;

.field private final c:Landroid/graphics/Rect;

.field private d:Lcom/google/android/material/carousel/q;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Lcom/google/android/material/shape/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final f:Lcom/google/android/material/shape/w;

.field private g:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroid/view/View$OnHoverListener;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/carousel/MaskableFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/carousel/MaskableFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/high16 v0, -0x40800000    # -1.0f

    .line 4
    iput v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 5
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 7
    invoke-static {p0}, Lcom/google/android/material/shape/w;->a(Landroid/view/View;)Lcom/google/android/material/shape/w;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->g:Ljava/lang/Boolean;

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 10
    invoke-static {p1, p2, p3, v0, v0}, Lcom/google/android/material/shape/r;->l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/MaskableFrameLayout;->n(Lcom/google/android/material/shape/r;)V

    return-void
.end method

.method public static synthetic g(Lcom/google/android/material/shape/e;)Lcom/google/android/material/shape/e;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/shape/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/google/android/material/shape/a;

    .line 7
    invoke-static {p0}, Lcom/google/android/material/shape/c;->b(Lcom/google/android/material/shape/a;)Lcom/google/android/material/shape/c;

    .line 10
    move-result-object p0

    .line 11
    :cond_0
    return-object p0
.end method

.method public static synthetic h(Lcom/google/android/material/carousel/MaskableFrameLayout;Landroid/graphics/Canvas;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 4
    return-void
.end method

.method private i(Landroid/graphics/drawable/Drawable;Lcom/google/android/material/shape/r;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/focus/FocusRingDrawable;->n(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1, p2}, Lcom/google/android/material/focus/FocusRingDrawable;->X(Lcom/google/android/material/shape/q;)V

    .line 10
    :cond_0
    return-void
.end method

.method private j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 5
    invoke-virtual {v0, p0, v1}, Lcom/google/android/material/shape/w;->f(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->d:Lcom/google/android/material/carousel/q;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/material/carousel/q;->a(Landroid/graphics/RectF;)V

    .line 17
    :cond_0
    return-void
.end method

.method private l()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    cmpl-float v0, v0, v1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    move-result v0

    .line 13
    int-to-float v0, v0

    .line 14
    const/high16 v1, 0x40000000    # 2.0f

    .line 16
    div-float/2addr v0, v1

    .line 17
    const/high16 v1, 0x3f800000    # 1.0f

    .line 19
    iget v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {v3, v0, v3, v1, v2}, Lcom/google/android/material/animation/c;->b(FFFFF)F

    .line 25
    move-result v0

    .line 26
    new-instance v1, Landroid/graphics/RectF;

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    sub-float/2addr v2, v0

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 37
    move-result v4

    .line 38
    int-to-float v4, v4

    .line 39
    invoke-direct {v1, v0, v3, v2, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 42
    invoke-virtual {p0, v1}, Lcom/google/android/material/carousel/MaskableFrameLayout;->d(Landroid/graphics/RectF;)V

    .line 45
    :cond_0
    return-void
.end method


# virtual methods
.method public a(F)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {p1, v0, v1}, Lo1/a;->d(FFF)F

    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 10
    cmpl-float v0, v0, p1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iput p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 16
    invoke-direct {p0}, Lcom/google/android/material/carousel/MaskableFrameLayout;->l()V

    .line 19
    :cond_0
    return-void
.end method

.method public b()Landroid/graphics/RectF;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 3
    return-object v0
.end method

.method public c()F
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 3
    return v0
.end method

.method public d(Landroid/graphics/RectF;)V
    .locals 1
    .param p1    # Landroid/graphics/RectF;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/carousel/MaskableFrameLayout;->j()V

    .line 9
    return-void
.end method

.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 3
    new-instance v1, Lcom/google/android/material/carousel/o;

    .line 5
    invoke-direct {v1, p0}, Lcom/google/android/material/carousel/o;-><init>(Lcom/google/android/material/carousel/MaskableFrameLayout;)V

    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/shape/w;->e(Landroid/graphics/Canvas;Ll5/a$a;)V

    .line 11
    return-void
.end method

.method public e(Lcom/google/android/material/carousel/q;)V
    .locals 0
    .param p1    # Lcom/google/android/material/carousel/q;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->d:Lcom/google/android/material/carousel/q;

    .line 3
    return-void
.end method

.method public f()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->e:Lcom/google/android/material/shape/r;

    .line 3
    return-object v0
.end method

.method public getFocusedRect(Landroid/graphics/Rect;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 3
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 5
    float-to-int v1, v1

    .line 6
    iget v2, v0, Landroid/graphics/RectF;->top:F

    .line 8
    float-to-int v2, v2

    .line 9
    iget v3, v0, Landroid/graphics/RectF;->right:F

    .line 11
    float-to-int v3, v3

    .line 12
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 14
    float-to-int v0, v0

    .line 15
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/Rect;->set(IIII)V

    .line 18
    return-void
.end method

.method public k(Z)V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/google/android/material/shape/w;->h(Landroid/view/View;Z)V

    .line 6
    return-void
.end method

.method public n(Lcom/google/android/material/shape/r;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/carousel/n;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/r;->G(Lcom/google/android/material/shape/r$c;)Lcom/google/android/material/shape/r;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->e:Lcom/google/android/material/shape/r;

    .line 12
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 14
    invoke-virtual {v0, p0, p1}, Lcom/google/android/material/shape/w;->g(Landroid/view/View;Lcom/google/android/material/shape/r;)V

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->e:Lcom/google/android/material/shape/r;

    .line 23
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/carousel/MaskableFrameLayout;->i(Landroid/graphics/drawable/Drawable;Lcom/google/android/material/shape/r;)V

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->e:Lcom/google/android/material/shape/r;

    .line 32
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/carousel/MaskableFrameLayout;->i(Landroid/graphics/drawable/Drawable;Lcom/google/android/material/shape/r;)V

    .line 35
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->g:Ljava/lang/Boolean;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    move-result v0

    .line 14
    invoke-virtual {v1, p0, v0}, Lcom/google/android/material/shape/w;->h(Landroid/view/View;Z)V

    .line 17
    :cond_0
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/shape/w;->c()Z

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->g:Ljava/lang/Boolean;

    .line 13
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->f:Lcom/google/android/material/shape/w;

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, p0, v1}, Lcom/google/android/material/shape/w;->h(Landroid/view/View;Z)V

    .line 19
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 22
    return-void
.end method

.method public onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 7
    invoke-virtual {v1}, Landroid/graphics/RectF;->isEmpty()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x7

    .line 12
    const/16 v3, 0x9

    .line 14
    if-nez v1, :cond_2

    .line 16
    const/16 v1, 0xa

    .line 18
    if-eq v0, v3, :cond_0

    .line 20
    if-eq v0, v1, :cond_0

    .line 22
    if-ne v0, v2, :cond_2

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 27
    move-result v4

    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 31
    move-result v5

    .line 32
    iget-object v6, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 34
    invoke-virtual {v6, v4, v5}, Landroid/graphics/RectF;->contains(FF)Z

    .line 37
    move-result v4

    .line 38
    if-nez v4, :cond_2

    .line 40
    iget-boolean v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 42
    if-eqz v0, :cond_1

    .line 44
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->h:Landroid/view/View$OnHoverListener;

    .line 46
    if-eqz v0, :cond_1

    .line 48
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->setAction(I)V

    .line 51
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->h:Landroid/view/View$OnHoverListener;

    .line 53
    invoke-interface {v0, p0, p1}, Landroid/view/View$OnHoverListener;->onHover(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 56
    :cond_1
    const/4 p1, 0x0

    .line 57
    iput-boolean p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 59
    return p1

    .line 60
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->h:Landroid/view/View$OnHoverListener;

    .line 62
    if-eqz v1, :cond_6

    .line 64
    iget-boolean v1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 66
    const/4 v4, 0x1

    .line 67
    if-nez v1, :cond_3

    .line 69
    if-ne v0, v2, :cond_3

    .line 71
    invoke-virtual {p1, v3}, Landroid/view/MotionEvent;->setAction(I)V

    .line 74
    iput-boolean v4, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 76
    :cond_3
    if-eq v0, v2, :cond_4

    .line 78
    if-ne v0, v3, :cond_5

    .line 80
    :cond_4
    iput-boolean v4, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->i:Z

    .line 82
    :cond_5
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->h:Landroid/view/View$OnHoverListener;

    .line 84
    invoke-interface {v0, p0, p1}, Landroid/view/View$OnHoverListener;->onHover(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 87
    :cond_6
    invoke-super {p0, p1}, Landroid/view/View;->onHoverEvent(Landroid/view/MotionEvent;)Z

    .line 90
    move-result p1

    .line 91
    return p1
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 4

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getX()F

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    cmpl-float v0, v0, v1

    .line 16
    if-lez v0, :cond_0

    .line 18
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 20
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 22
    int-to-float v2, v2

    .line 23
    iget-object v3, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 25
    iget v3, v3, Landroid/graphics/RectF;->left:F

    .line 27
    add-float/2addr v2, v3

    .line 28
    float-to-int v2, v2

    .line 29
    iput v2, v0, Landroid/graphics/Rect;->left:I

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 34
    move-result v0

    .line 35
    cmpl-float v0, v0, v1

    .line 37
    if-lez v0, :cond_1

    .line 39
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 41
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 43
    int-to-float v1, v1

    .line 44
    iget-object v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 46
    iget v2, v2, Landroid/graphics/RectF;->top:F

    .line 48
    add-float/2addr v1, v2

    .line 49
    float-to-int v1, v1

    .line 50
    iput v1, v0, Landroid/graphics/Rect;->top:I

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 54
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 56
    iget-object v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 58
    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    .line 61
    move-result v2

    .line 62
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 65
    move-result v2

    .line 66
    add-int/2addr v2, v1

    .line 67
    iput v2, v0, Landroid/graphics/Rect;->right:I

    .line 69
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 71
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 73
    iget-object v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 75
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 78
    move-result v2

    .line 79
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 82
    move-result v2

    .line 83
    add-int/2addr v2, v1

    .line 84
    iput v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 86
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->c:Landroid/graphics/Rect;

    .line 88
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 91
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 19
    invoke-virtual {v2, v0, v1}, Landroid/graphics/RectF;->contains(FF)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    iget p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->a:F

    .line 6
    const/high16 p2, -0x40800000    # -1.0f

    .line 8
    cmpl-float p1, p1, p2

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-direct {p0}, Lcom/google/android/material/carousel/MaskableFrameLayout;->l()V

    .line 15
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->b:Landroid/graphics/RectF;

    .line 25
    invoke-virtual {v2, v0, v1}, Landroid/graphics/RectF;->contains(FF)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public setOnHoverListener(Landroid/view/View$OnHoverListener;)V
    .locals 0
    .param p1    # Landroid/view/View$OnHoverListener;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/carousel/MaskableFrameLayout;->h:Landroid/view/View$OnHoverListener;

    .line 3
    return-void
.end method
