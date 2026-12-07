.class public Landroidx/core/view/insets/ProtectionLayout;
.super Landroid/widget/FrameLayout;
.source "ProtectionLayout.java"


# static fields
.field private static final c:Ljava/lang/Object;


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/core/view/insets/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/core/view/insets/ProtectionLayout;->c:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Landroidx/core/view/insets/ProtectionLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p3    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/core/view/insets/ProtectionLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .param p3    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    .line 9
    invoke-virtual {p0, p2}, Landroidx/core/view/insets/ProtectionLayout;->f(Ljava/util/List;)V

    return-void
.end method

.method private a(Landroid/content/Context;ILandroidx/core/view/insets/e;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/core/view/insets/e;->j()Landroidx/core/view/insets/e$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p3}, Landroidx/core/view/insets/e;->m()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x4

    .line 11
    const/4 v4, -0x1

    .line 12
    if-eq v1, v2, :cond_3

    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v1, v2, :cond_2

    .line 17
    if-eq v1, v3, :cond_1

    .line 19
    const/16 v2, 0x8

    .line 21
    if-ne v1, v2, :cond_0

    .line 23
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->m()I

    .line 26
    move-result p3

    .line 27
    const/16 v1, 0x50

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    new-instance p2, Ljava/lang/StringBuilder;

    .line 34
    const-string v0, "Unexpected side: "

    .line 36
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-virtual {p3}, Landroidx/core/view/insets/e;->m()I

    .line 42
    move-result p3

    .line 43
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object p2

    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_1
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->q()I

    .line 57
    move-result p3

    .line 58
    const/4 v1, 0x5

    .line 59
    :goto_0
    move v5, v4

    .line 60
    move v4, p3

    .line 61
    move p3, v5

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->m()I

    .line 66
    move-result p3

    .line 67
    const/16 v1, 0x30

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->q()I

    .line 73
    move-result p3

    .line 74
    const/4 v1, 0x3

    .line 75
    goto :goto_0

    .line 76
    :goto_1
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 78
    invoke-direct {v2, v4, p3, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 81
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->n()Landroidx/core/graphics/m;

    .line 84
    move-result-object p3

    .line 85
    iget v1, p3, Landroidx/core/graphics/m;->a:I

    .line 87
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 89
    iget v1, p3, Landroidx/core/graphics/m;->b:I

    .line 91
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 93
    iget v1, p3, Landroidx/core/graphics/m;->c:I

    .line 95
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 97
    iget p3, p3, Landroidx/core/graphics/m;->d:I

    .line 99
    iput p3, v2, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 101
    new-instance p3, Landroid/view/View;

    .line 103
    invoke-direct {p3, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 106
    sget-object p1, Landroidx/core/view/insets/ProtectionLayout;->c:Ljava/lang/Object;

    .line 108
    invoke-virtual {p3, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 111
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->o()F

    .line 114
    move-result p1

    .line 115
    invoke-virtual {p3, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 118
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->p()F

    .line 121
    move-result p1

    .line 122
    invoke-virtual {p3, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 125
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->k()F

    .line 128
    move-result p1

    .line 129
    invoke-virtual {p3, p1}, Landroid/view/View;->setAlpha(F)V

    .line 132
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->r()Z

    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_4

    .line 138
    const/4 v3, 0x0

    .line 139
    :cond_4
    invoke-virtual {p3, v3}, Landroid/view/View;->setVisibility(I)V

    .line 142
    invoke-virtual {v0}, Landroidx/core/view/insets/e$a;->l()Landroid/graphics/drawable/Drawable;

    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p3, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 149
    new-instance p1, Landroidx/core/view/insets/ProtectionLayout$a;

    .line 151
    invoke-direct {p1, p0, v2, p3}, Landroidx/core/view/insets/ProtectionLayout$a;-><init>(Landroidx/core/view/insets/ProtectionLayout;Landroid/widget/FrameLayout$LayoutParams;Landroid/view/View;)V

    .line 154
    invoke-virtual {v0, p1}, Landroidx/core/view/insets/e$a;->t(Landroidx/core/view/insets/e$a$a;)V

    .line 157
    invoke-virtual {p0, p3, p2, v2}, Landroidx/core/view/insets/ProtectionLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 160
    return-void
.end method

.method private b()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->c()Landroidx/core/view/insets/i;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Landroidx/core/view/insets/f;

    .line 16
    iget-object v2, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    .line 18
    invoke-direct {v1, v0, v2}, Landroidx/core/view/insets/f;-><init>(Landroidx/core/view/insets/i;Ljava/util/List;)V

    .line 21
    iput-object v1, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 23
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 29
    invoke-virtual {v1}, Landroidx/core/view/insets/f;->i()I

    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    if-ge v2, v1, :cond_1

    .line 36
    iget-object v3, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 38
    invoke-virtual {v3, v2}, Landroidx/core/view/insets/f;->h(I)Landroidx/core/view/insets/e;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    move-result-object v4

    .line 46
    add-int v5, v2, v0

    .line 48
    invoke-direct {p0, v4, v5, v3}, Landroidx/core/view/insets/ProtectionLayout;->a(Landroid/content/Context;ILandroidx/core/view/insets/e;)V

    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    return-void
.end method

.method private c()Landroidx/core/view/insets/i;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    sget v1, Lk1/a$e;->p0:I

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Landroidx/core/view/insets/i;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    check-cast v1, Landroidx/core/view/insets/i;

    .line 19
    return-object v1

    .line 20
    :cond_0
    new-instance v1, Landroidx/core/view/insets/i;

    .line 22
    invoke-direct {v1, v0}, Landroidx/core/view/insets/i;-><init>(Landroid/view/ViewGroup;)V

    .line 25
    sget v2, Lk1/a$e;->p0:I

    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 30
    return-object v1
.end method

.method private d()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    sget v1, Lk1/a$e;->p0:I

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Landroidx/core/view/insets/i;

    .line 15
    if-nez v2, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    check-cast v1, Landroidx/core/view/insets/i;

    .line 20
    invoke-virtual {v1}, Landroidx/core/view/insets/i;->k()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    :goto_0
    return-void

    .line 27
    :cond_1
    invoke-virtual {v1}, Landroidx/core/view/insets/i;->h()V

    .line 30
    sget v1, Lk1/a$e;->p0:I

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 36
    return-void
.end method

.method private e()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 11
    invoke-virtual {v1}, Landroidx/core/view/insets/f;->i()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object v1, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 18
    invoke-virtual {v1}, Landroidx/core/view/insets/f;->i()I

    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->removeViews(II)V

    .line 25
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 27
    invoke-virtual {v0}, Landroidx/core/view/insets/f;->i()I

    .line 30
    move-result v0

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    const/4 v2, 0x0

    .line 33
    if-ge v1, v0, :cond_0

    .line 35
    iget-object v3, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 37
    invoke-virtual {v3, v1}, Landroidx/core/view/insets/f;->h(I)Landroidx/core/view/insets/e;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Landroidx/core/view/insets/e;->j()Landroidx/core/view/insets/e$a;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, v2}, Landroidx/core/view/insets/e$a;->t(Landroidx/core/view/insets/e$a$a;)V

    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 53
    invoke-virtual {v0}, Landroidx/core/view/insets/f;->g()V

    .line 56
    iput-object v2, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 58
    :cond_1
    return-void
.end method


# virtual methods
.method public addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/core/view/insets/ProtectionLayout;->c:Ljava/lang/Object;

    .line 9
    if-eq v0, v1, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroidx/core/view/insets/f;->i()I

    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 24
    move-result v1

    .line 25
    sub-int/2addr v1, v0

    .line 26
    if-gt p2, v1, :cond_1

    .line 28
    if-gez p2, :cond_2

    .line 30
    :cond_1
    move p2, v1

    .line 31
    :cond_2
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 34
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/view/insets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->a:Ljava/util/List;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->e()V

    .line 20
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->b()V

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    .line 26
    :cond_0
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 4
    iget-object v0, p0, Landroidx/core/view/insets/ProtectionLayout;->b:Landroidx/core/view/insets/f;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->e()V

    .line 11
    :cond_0
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->b()V

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    .line 17
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 4
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->e()V

    .line 7
    invoke-direct {p0}, Landroidx/core/view/insets/ProtectionLayout;->d()V

    .line 10
    return-void
.end method
