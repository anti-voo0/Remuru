.class Lcom/google/android/material/button/k;
.super Ljava/lang/Object;
.source "MaterialButtonHelper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/android/material/button/MaterialButton;

.field private b:Lcom/google/android/material/shape/q;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private c:Landroidx/dynamicanimation/animation/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Lcom/google/android/material/shape/k$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:Landroid/graphics/PorterDuff$Mode;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Z

.field private q:Z

.field private r:Z

.field private s:Z

.field private t:Z

.field private u:Landroid/graphics/drawable/RippleDrawable;

.field private v:I


# direct methods
.method constructor <init>(Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/shape/q;)V
    .locals 1
    .param p2    # Lcom/google/android/material/shape/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->p:Z

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->q:Z

    .line 9
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->r:Z

    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->t:Z

    .line 14
    iput-object p1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 16
    iput-object p2, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 18
    return-void
.end method

.method private G(IIII)V
    .locals 9
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 18
    move-result v2

    .line 19
    iget-object v3, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 21
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 24
    move-result v3

    .line 25
    iget v4, p0, Lcom/google/android/material/button/k;->e:I

    .line 27
    iget v5, p0, Lcom/google/android/material/button/k;->g:I

    .line 29
    iget v6, p0, Lcom/google/android/material/button/k;->f:I

    .line 31
    iget v7, p0, Lcom/google/android/material/button/k;->h:I

    .line 33
    iput p1, p0, Lcom/google/android/material/button/k;->e:I

    .line 35
    iput p2, p0, Lcom/google/android/material/button/k;->g:I

    .line 37
    iput p3, p0, Lcom/google/android/material/button/k;->f:I

    .line 39
    iput p4, p0, Lcom/google/android/material/button/k;->h:I

    .line 41
    iget-boolean v8, p0, Lcom/google/android/material/button/k;->q:Z

    .line 43
    if-nez v8, :cond_0

    .line 45
    invoke-direct {p0}, Lcom/google/android/material/button/k;->P()V

    .line 48
    :cond_0
    iget-object v8, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 50
    add-int/2addr v0, p1

    .line 51
    sub-int/2addr v0, v4

    .line 52
    add-int/2addr v1, p2

    .line 53
    sub-int/2addr v1, v5

    .line 54
    add-int/2addr v2, p3

    .line 55
    sub-int/2addr v2, v6

    .line 56
    add-int/2addr v3, p4

    .line 57
    sub-int/2addr v3, v7

    .line 58
    invoke-virtual {v8, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 61
    return-void
.end method

.method private P()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/button/k;->a()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->V0(Landroid/graphics/drawable/Drawable;)V

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget v1, p0, Lcom/google/android/material/button/k;->v:I

    .line 18
    int-to-float v1, v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->C0(F)V

    .line 22
    iget-object v1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 31
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 33
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lcom/google/android/material/focus/FocusRingDrawable;->m(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 43
    invoke-virtual {v1, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->T(Lcom/google/android/material/shape/k;)V

    .line 46
    :cond_1
    return-void
.end method

.method private Q()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->S0(Lcom/google/android/material/shape/q;)V

    .line 12
    iget-object v1, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    invoke-direct {p0, v0}, Lcom/google/android/material/button/k;->j(Z)Lcom/google/android/material/shape/k;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 28
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->S0(Lcom/google/android/material/shape/q;)V

    .line 31
    iget-object v1, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 33
    if-eqz v1, :cond_1

    .line 35
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 38
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->h()Lcom/google/android/material/shape/v;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_3

    .line 44
    instance-of v1, v0, Lcom/google/android/material/shape/k;

    .line 46
    if-eqz v1, :cond_2

    .line 48
    check-cast v0, Lcom/google/android/material/shape/k;

    .line 50
    iget-object v1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 52
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->S0(Lcom/google/android/material/shape/q;)V

    .line 55
    iget-object v1, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 57
    if-eqz v1, :cond_3

    .line 59
    invoke-virtual {v0, v1}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 62
    return-void

    .line 63
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 65
    invoke-interface {v1}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v0, v1}, Lcom/google/android/material/shape/v;->n(Lcom/google/android/material/shape/r;)V

    .line 72
    :cond_3
    return-void
.end method

.method private S()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {p0, v1}, Lcom/google/android/material/button/k;->j(Z)Lcom/google/android/material/shape/k;

    .line 9
    move-result-object v1

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget v2, p0, Lcom/google/android/material/button/k;->j:I

    .line 14
    int-to-float v2, v2

    .line 15
    iget-object v3, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 17
    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/shape/k;->W0(FLandroid/content/res/ColorStateList;)V

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget v0, p0, Lcom/google/android/material/button/k;->j:I

    .line 24
    int-to-float v0, v0

    .line 25
    iget-boolean v2, p0, Lcom/google/android/material/button/k;->p:Z

    .line 27
    if-eqz v2, :cond_0

    .line 29
    iget-object v2, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 31
    sget v3, Lk5/a$c;->s2:I

    .line 33
    invoke-static {v2, v3}, Lcom/google/android/material/color/u;->d(Landroid/view/View;I)I

    .line 36
    move-result v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v2, 0x0

    .line 39
    :goto_0
    invoke-virtual {v1, v0, v2}, Lcom/google/android/material/shape/k;->V0(FI)V

    .line 42
    :cond_1
    return-void
.end method

.method private T(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/InsetDrawable;
    .locals 6
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/drawable/InsetDrawable;

    .line 3
    iget v2, p0, Lcom/google/android/material/button/k;->e:I

    .line 5
    iget v3, p0, Lcom/google/android/material/button/k;->g:I

    .line 7
    iget v4, p0, Lcom/google/android/material/button/k;->f:I

    .line 9
    iget v5, p0, Lcom/google/android/material/button/k;->h:I

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 15
    return-object v0
.end method

.method private a()Landroid/graphics/drawable/Drawable;
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lcom/google/android/material/shape/k;

    .line 4
    iget-object v2, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 6
    invoke-direct {v1, v2}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/q;)V

    .line 9
    iget-object v2, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-virtual {v1, v2}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 16
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/button/k;->d:Lcom/google/android/material/shape/k$e;

    .line 18
    if-eqz v2, :cond_1

    .line 20
    invoke-virtual {v1, v2}, Lcom/google/android/material/shape/k;->F0(Lcom/google/android/material/shape/k$e;)V

    .line 23
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 25
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 32
    iget-object v3, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 34
    invoke-virtual {v1, v3}, Lcom/google/android/material/shape/k;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 37
    iget-object v3, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 39
    if-eqz v3, :cond_2

    .line 41
    invoke-virtual {v1, v3}, Lcom/google/android/material/shape/k;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 44
    :cond_2
    iget v3, p0, Lcom/google/android/material/button/k;->j:I

    .line 46
    int-to-float v3, v3

    .line 47
    iget-object v4, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 49
    invoke-virtual {v1, v3, v4}, Lcom/google/android/material/shape/k;->W0(FLandroid/content/res/ColorStateList;)V

    .line 52
    new-instance v3, Lcom/google/android/material/shape/k;

    .line 54
    iget-object v4, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 56
    invoke-direct {v3, v4}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/q;)V

    .line 59
    iget-object v4, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 61
    if-eqz v4, :cond_3

    .line 63
    invoke-virtual {v3, v4}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 66
    :cond_3
    invoke-virtual {v3, v0}, Lcom/google/android/material/shape/k;->setTint(I)V

    .line 69
    iget v4, p0, Lcom/google/android/material/button/k;->j:I

    .line 71
    int-to-float v4, v4

    .line 72
    iget-boolean v5, p0, Lcom/google/android/material/button/k;->p:Z

    .line 74
    if-eqz v5, :cond_4

    .line 76
    iget-object v5, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 78
    sget v6, Lk5/a$c;->s2:I

    .line 80
    invoke-static {v5, v6}, Lcom/google/android/material/color/u;->d(Landroid/view/View;I)I

    .line 83
    move-result v5

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    move v5, v0

    .line 86
    :goto_0
    invoke-virtual {v3, v4, v5}, Lcom/google/android/material/shape/k;->V0(FI)V

    .line 89
    new-instance v4, Lcom/google/android/material/shape/k;

    .line 91
    iget-object v5, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 93
    invoke-direct {v4, v5}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/q;)V

    .line 96
    iput-object v4, p0, Lcom/google/android/material/button/k;->o:Landroid/graphics/drawable/Drawable;

    .line 98
    iget-object v5, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 100
    if-eqz v5, :cond_5

    .line 102
    invoke-virtual {v4, v5}, Lcom/google/android/material/shape/k;->A0(Landroidx/dynamicanimation/animation/o;)V

    .line 105
    :cond_5
    iget-object v4, p0, Lcom/google/android/material/button/k;->o:Landroid/graphics/drawable/Drawable;

    .line 107
    const/4 v5, -0x1

    .line 108
    invoke-virtual {v4, v5}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 111
    new-instance v4, Landroid/graphics/drawable/RippleDrawable;

    .line 113
    iget-object v5, p0, Lcom/google/android/material/button/k;->n:Landroid/content/res/ColorStateList;

    .line 115
    invoke-static {v5}, Lcom/google/android/material/ripple/b;->e(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 118
    move-result-object v5

    .line 119
    new-instance v6, Landroid/graphics/drawable/LayerDrawable;

    .line 121
    const/4 v7, 0x2

    .line 122
    new-array v7, v7, [Landroid/graphics/drawable/Drawable;

    .line 124
    aput-object v3, v7, v0

    .line 126
    const/4 v0, 0x1

    .line 127
    aput-object v1, v7, v0

    .line 129
    invoke-direct {v6, v7}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 132
    invoke-direct {p0, v6}, Lcom/google/android/material/button/k;->T(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/InsetDrawable;

    .line 135
    move-result-object v0

    .line 136
    iget-object v1, p0, Lcom/google/android/material/button/k;->o:Landroid/graphics/drawable/Drawable;

    .line 138
    invoke-direct {v4, v5, v0, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 141
    iput-object v4, p0, Lcom/google/android/material/button/k;->u:Landroid/graphics/drawable/RippleDrawable;

    .line 143
    invoke-static {v2, v4}, Lcom/google/android/material/focus/FocusRingDrawable;->H(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 146
    iget-object v0, p0, Lcom/google/android/material/button/k;->u:Landroid/graphics/drawable/RippleDrawable;

    .line 148
    return-object v0
.end method

.method private j(Z)Lcom/google/android/material/shape/k;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->u:Landroid/graphics/drawable/RippleDrawable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/android/material/button/k;->u:Landroid/graphics/drawable/RippleDrawable;

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/graphics/drawable/InsetDrawable;

    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/DrawableWrapper;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/graphics/drawable/LayerDrawable;

    .line 26
    xor-int/lit8 p1, p1, 0x1

    .line 28
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/google/android/material/shape/k;

    .line 34
    return-object p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method private r()Lcom/google/android/material/shape/k;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/material/button/k;->j(Z)Lcom/google/android/material/shape/k;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method


# virtual methods
.method A(Lcom/google/android/material/shape/k$e;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/k$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/button/k;->d:Lcom/google/android/material/shape/k$e;

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/k;->F0(Lcom/google/android/material/shape/k$e;)V

    .line 12
    :cond_0
    return-void
.end method

.method B(Landroidx/dynamicanimation/animation/o;)V
    .locals 0
    .param p1    # Landroidx/dynamicanimation/animation/o;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 3
    iget-object p1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 5
    instance-of p1, p1, Lcom/google/android/material/shape/b0;

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/button/k;->Q()V

    .line 12
    :cond_0
    return-void
.end method

.method public C(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->e:I

    .line 3
    iget v1, p0, Lcom/google/android/material/button/k;->g:I

    .line 5
    iget v2, p0, Lcom/google/android/material/button/k;->f:I

    .line 7
    invoke-direct {p0, v0, v1, v2, p1}, Lcom/google/android/material/button/k;->G(IIII)V

    .line 10
    return-void
.end method

.method public D(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->g:I

    .line 3
    iget v1, p0, Lcom/google/android/material/button/k;->f:I

    .line 5
    iget v2, p0, Lcom/google/android/material/button/k;->h:I

    .line 7
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/google/android/material/button/k;->G(IIII)V

    .line 10
    return-void
.end method

.method public E(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->e:I

    .line 3
    iget v1, p0, Lcom/google/android/material/button/k;->g:I

    .line 5
    iget v2, p0, Lcom/google/android/material/button/k;->h:I

    .line 7
    invoke-direct {p0, v0, v1, p1, v2}, Lcom/google/android/material/button/k;->G(IIII)V

    .line 10
    return-void
.end method

.method public F(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->e:I

    .line 3
    iget v1, p0, Lcom/google/android/material/button/k;->f:I

    .line 5
    iget v2, p0, Lcom/google/android/material/button/k;->h:I

    .line 7
    invoke-direct {p0, v0, p1, v1, v2}, Lcom/google/android/material/button/k;->G(IIII)V

    .line 10
    return-void
.end method

.method H(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->n:Landroid/content/res/ColorStateList;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/k;->n:Landroid/content/res/ColorStateList;

    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Landroid/graphics/drawable/RippleDrawable;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 25
    invoke-static {p1}, Lcom/google/android/material/ripple/b;->e(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 32
    :cond_0
    return-void
.end method

.method I(Lcom/google/android/material/shape/q;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/button/k;->Q()V

    .line 6
    return-void
.end method

.method J(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/button/k;->p:Z

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/button/k;->S()V

    .line 6
    return-void
.end method

.method K(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/button/k;->S()V

    .line 10
    :cond_0
    return-void
.end method

.method L(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->j:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/button/k;->j:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/button/k;->S()V

    .line 10
    :cond_0
    return-void
.end method

.method M(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 19
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/k;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 22
    :cond_0
    return-void
.end method

.method N(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget-object p1, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 23
    invoke-virtual {p1, v0}, Lcom/google/android/material/shape/k;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 26
    :cond_0
    return-void
.end method

.method O(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/button/k;->t:Z

    .line 3
    return-void
.end method

.method R(II)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->o:Landroid/graphics/drawable/Drawable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v1, p0, Lcom/google/android/material/button/k;->e:I

    .line 7
    iget v2, p0, Lcom/google/android/material/button/k;->g:I

    .line 9
    iget v3, p0, Lcom/google/android/material/button/k;->f:I

    .line 11
    sub-int/2addr p2, v3

    .line 12
    iget v3, p0, Lcom/google/android/material/button/k;->h:I

    .line 14
    sub-int/2addr p1, v3

    .line 15
    invoke-virtual {v0, v1, v2, p2, p1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 18
    :cond_0
    return-void
.end method

.method b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->i:I

    .line 3
    return v0
.end method

.method c()Landroidx/dynamicanimation/animation/o;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->c:Landroidx/dynamicanimation/animation/o;

    .line 3
    return-object v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->h:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->e:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->f:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->g:I

    .line 3
    return v0
.end method

.method public h()Lcom/google/android/material/shape/v;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->u:Landroid/graphics/drawable/RippleDrawable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const v1, 0x102002e

    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/LayerDrawable;->findDrawableByLayerId(I)Landroid/graphics/drawable/Drawable;

    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Lcom/google/android/material/shape/v;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    check-cast v0, Lcom/google/android/material/shape/v;

    .line 18
    return-object v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method i()Lcom/google/android/material/shape/k;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/android/material/button/k;->j(Z)Lcom/google/android/material/shape/k;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method k()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->n:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method l()Lcom/google/android/material/shape/q;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 3
    return-object v0
.end method

.method m()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 3
    invoke-interface {v0}, Lcom/google/android/material/shape/q;->d()Lcom/google/android/material/shape/r;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method n()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/button/k;->j:I

    .line 3
    return v0
.end method

.method p()Landroid/content/res/ColorStateList;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method q()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 3
    return-object v0
.end method

.method s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/k;->q:Z

    .line 3
    return v0
.end method

.method t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/k;->s:Z

    .line 3
    return v0
.end method

.method u()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/k;->t:Z

    .line 3
    return v0
.end method

.method v(Landroid/content/res/TypedArray;)V
    .locals 5
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$o;->J5:I

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/google/android/material/button/k;->e:I

    .line 10
    sget v0, Lk5/a$o;->K5:I

    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/google/android/material/button/k;->f:I

    .line 18
    sget v0, Lk5/a$o;->L5:I

    .line 20
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/google/android/material/button/k;->g:I

    .line 26
    sget v0, Lk5/a$o;->M5:I

    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lcom/google/android/material/button/k;->h:I

    .line 34
    sget v0, Lk5/a$o;->Q5:I

    .line 36
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 39
    move-result v0

    .line 40
    const/4 v2, 0x1

    .line 41
    const/4 v3, -0x1

    .line 42
    if-eqz v0, :cond_0

    .line 44
    sget v0, Lk5/a$o;->Q5:I

    .line 46
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lcom/google/android/material/button/k;->i:I

    .line 52
    iget-object v4, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 54
    int-to-float v0, v0

    .line 55
    invoke-interface {v4, v0}, Lcom/google/android/material/shape/q;->a(F)Lcom/google/android/material/shape/r;

    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, Lcom/google/android/material/button/k;->I(Lcom/google/android/material/shape/q;)V

    .line 62
    iput-boolean v2, p0, Lcom/google/android/material/button/k;->r:Z

    .line 64
    :cond_0
    sget v0, Lk5/a$o;->h6:I

    .line 66
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/google/android/material/button/k;->j:I

    .line 72
    sget v0, Lk5/a$o;->P5:I

    .line 74
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 77
    move-result v0

    .line 78
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 80
    invoke-static {v0, v3}, Lcom/google/android/material/internal/g0;->t(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 86
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 88
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    move-result-object v0

    .line 92
    sget v3, Lk5/a$o;->O5:I

    .line 94
    invoke-static {v0, p1, v3}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 97
    move-result-object v0

    .line 98
    iput-object v0, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 100
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 102
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 105
    move-result-object v0

    .line 106
    sget v3, Lk5/a$o;->g6:I

    .line 108
    invoke-static {v0, p1, v3}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, Lcom/google/android/material/button/k;->m:Landroid/content/res/ColorStateList;

    .line 114
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 116
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    move-result-object v0

    .line 120
    sget v3, Lk5/a$o;->Z5:I

    .line 122
    invoke-static {v0, p1, v3}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 125
    move-result-object v0

    .line 126
    iput-object v0, p0, Lcom/google/android/material/button/k;->n:Landroid/content/res/ColorStateList;

    .line 128
    sget v0, Lk5/a$o;->N5:I

    .line 130
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 133
    move-result v0

    .line 134
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->s:Z

    .line 136
    sget v0, Lk5/a$o;->R5:I

    .line 138
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 141
    move-result v0

    .line 142
    iput v0, p0, Lcom/google/android/material/button/k;->v:I

    .line 144
    sget v0, Lk5/a$o;->i6:I

    .line 146
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 149
    move-result v0

    .line 150
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->t:Z

    .line 152
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 154
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 157
    move-result v0

    .line 158
    iget-object v1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 160
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 163
    move-result v1

    .line 164
    iget-object v2, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 166
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 169
    move-result v2

    .line 170
    iget-object v3, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 172
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 175
    move-result v3

    .line 176
    sget v4, Lk5/a$o;->H5:I

    .line 178
    invoke-virtual {p1, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_1

    .line 184
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->x()V

    .line 187
    goto :goto_0

    .line 188
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/button/k;->P()V

    .line 191
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 193
    iget v4, p0, Lcom/google/android/material/button/k;->e:I

    .line 195
    add-int/2addr v0, v4

    .line 196
    iget v4, p0, Lcom/google/android/material/button/k;->g:I

    .line 198
    add-int/2addr v1, v4

    .line 199
    iget v4, p0, Lcom/google/android/material/button/k;->f:I

    .line 201
    add-int/2addr v2, v4

    .line 202
    iget v4, p0, Lcom/google/android/material/button/k;->h:I

    .line 204
    add-int/2addr v3, v4

    .line 205
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 208
    return-void
.end method

.method w(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/button/k;->i()Lcom/google/android/material/shape/k;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/shape/k;->setTint(I)V

    .line 14
    :cond_0
    return-void
.end method

.method x()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->q:Z

    .line 4
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 6
    iget-object v1, p0, Lcom/google/android/material/button/k;->l:Landroid/content/res/ColorStateList;

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->p(Landroid/content/res/ColorStateList;)V

    .line 11
    iget-object v0, p0, Lcom/google/android/material/button/k;->a:Lcom/google/android/material/button/MaterialButton;

    .line 13
    iget-object v1, p0, Lcom/google/android/material/button/k;->k:Landroid/graphics/PorterDuff$Mode;

    .line 15
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->j(Landroid/graphics/PorterDuff$Mode;)V

    .line 18
    return-void
.end method

.method y(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/button/k;->s:Z

    .line 3
    return-void
.end method

.method z(I)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/k;->r:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v0, p0, Lcom/google/android/material/button/k;->i:I

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    iput p1, p0, Lcom/google/android/material/button/k;->i:I

    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/google/android/material/button/k;->r:Z

    .line 16
    iget-object v0, p0, Lcom/google/android/material/button/k;->b:Lcom/google/android/material/shape/q;

    .line 18
    int-to-float p1, p1

    .line 19
    invoke-interface {v0, p1}, Lcom/google/android/material/shape/q;->a(F)Lcom/google/android/material/shape/r;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/k;->I(Lcom/google/android/material/shape/q;)V

    .line 26
    return-void
.end method
