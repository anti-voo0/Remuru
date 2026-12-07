.class public Lcom/google/android/material/overflow/OverflowLinearLayout;
.super Landroid/widget/LinearLayout;
.source "OverflowLinearLayout.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;
    }
.end annotation


# static fields
.field private static final d:I


# instance fields
.field private final a:Lcom/google/android/material/button/MaterialButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private b:Z

.field private final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget v0, Lk5/a$n;->Gh:I

    .line 3
    sput v0, Lcom/google/android/material/overflow/OverflowLinearLayout;->d:I

    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/overflow/OverflowLinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    .line 2
    sget v0, Lk5/a$c;->ya:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/overflow/OverflowLinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7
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
    sget v4, Lcom/google/android/material/overflow/OverflowLinearLayout;->d:I

    invoke-static {p1, p2, p3, v4}, Lq5/a;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->b:Z

    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 7
    sget-object v2, Lk5/a$o;->ra:[I

    new-array v5, p1, [I

    move-object v1, p2

    move v3, p3

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/google/android/material/internal/c0;->l(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroidx/appcompat/widget/w1;

    move-result-object p2

    .line 9
    sget p3, Lk5/a$o;->sa:I

    .line 10
    invoke-virtual {p2, p3}, Landroidx/appcompat/widget/w1;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    .line 11
    invoke-virtual {p2}, Landroidx/appcompat/widget/w1;->I()V

    .line 12
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    sget v1, Lk5/a$k;->w:I

    .line 13
    invoke-virtual {p2, v1, p0, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    iput-object v3, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lk5/a$m;->B:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 15
    invoke-virtual {p0, p3}, Lcom/google/android/material/overflow/OverflowLinearLayout;->l(Landroid/graphics/drawable/Drawable;)V

    .line 16
    invoke-virtual {v3}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object p1

    if-nez p1, :cond_0

    .line 17
    sget p1, Lk5/a$m;->A:I

    .line 18
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 19
    invoke-virtual {v3, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 20
    :cond_0
    sget p1, Lk5/a$c;->xa:I

    .line 21
    invoke-static {p0, p1}, Lcom/google/android/material/resources/b;->n(Landroid/view/View;I)Landroid/util/TypedValue;

    move-result-object p1

    iget v6, p1, Landroid/util/TypedValue;->data:I

    .line 22
    new-instance v1, Landroidx/appcompat/widget/i1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/16 v4, 0x11

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v6}, Landroidx/appcompat/widget/i1;-><init>(Landroid/content/Context;Landroid/view/View;III)V

    .line 23
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lk5/a$f;->eb:I

    .line 24
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p1

    .line 25
    new-instance p2, Lcom/google/android/material/overflow/b;

    invoke-direct {p2, p0, v1, p1}, Lcom/google/android/material/overflow/b;-><init>(Lcom/google/android/material/overflow/OverflowLinearLayout;Landroidx/appcompat/widget/i1;I)V

    invoke-virtual {v3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public static synthetic a(Landroid/view/View;Landroid/view/MenuItem;Landroid/view/MenuItem;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->performClick()Z

    .line 4
    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    .line 7
    move-result p0

    .line 8
    const/4 p2, 0x1

    .line 9
    if-eqz p0, :cond_0

    .line 11
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    .line 14
    move-result p0

    .line 15
    xor-int/2addr p0, p2

    .line 16
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 19
    :cond_0
    return p2
.end method

.method public static synthetic b(Lcom/google/android/material/overflow/OverflowLinearLayout;Landroidx/appcompat/widget/i1;ILandroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/overflow/OverflowLinearLayout;->j(Landroidx/appcompat/widget/i1;I)V

    .line 4
    return-void
.end method

.method private f(ZLandroid/view/View;II)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3, p4}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    move-result p4

    .line 16
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 18
    add-int/2addr p4, v0

    .line 19
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 21
    :goto_0
    add-int/2addr p4, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 26
    move-result p4

    .line 27
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 29
    add-int/2addr p4, v0

    .line 30
    iget v0, p3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    if-nez p4, :cond_2

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-virtual {p2}, Landroid/view/View;->getMinimumWidth()I

    .line 40
    move-result p1

    .line 41
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 43
    add-int/2addr p1, p2

    .line 44
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 46
    :goto_2
    add-int/2addr p1, p2

    .line 47
    return p1

    .line 48
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getMinimumHeight()I

    .line 51
    move-result p1

    .line 52
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 54
    add-int/2addr p1, p2

    .line 55
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    return p4
.end method

.method private h(ZLandroid/view/View;II)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3, p4}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Landroid/widget/LinearLayout$LayoutParams;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    move-result p1

    .line 16
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 18
    add-int/2addr p1, p2

    .line 19
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 21
    :goto_0
    add-int/2addr p1, p2

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 26
    move-result p1

    .line 27
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 29
    add-int/2addr p1, p2

    .line 30
    iget p2, p3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 32
    goto :goto_0
.end method

.method private j(Landroidx/appcompat/widget/i1;I)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/widget/i1;->d()Landroid/view/Menu;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/i1;->h(Z)V

    .line 12
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 14
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroid/view/View;

    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 36
    iget-object v3, v2, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;->b:Ljava/lang/CharSequence;

    .line 38
    invoke-static {v1, v3}, Lcom/google/android/material/button/MaterialButtonGroup$c;->a(Landroid/view/View;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {p1}, Landroidx/appcompat/widget/i1;->d()Landroid/view/Menu;

    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v4, v3}, Landroid/view/Menu;->add(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 49
    move-result-object v3

    .line 50
    iget-object v5, v2, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;->a:Landroid/graphics/drawable/Drawable;

    .line 52
    if-eqz v5, :cond_0

    .line 54
    new-instance v4, Landroid/graphics/drawable/InsetDrawable;

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v9, 0x0

    .line 58
    move v8, p2

    .line 59
    move v6, p2

    .line 60
    invoke-direct/range {v4 .. v9}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 63
    invoke-interface {v3, v4}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    move v6, p2

    .line 68
    :goto_1
    instance-of p2, v1, Lcom/google/android/material/button/MaterialButton;

    .line 70
    if-eqz p2, :cond_1

    .line 72
    move-object p2, v1

    .line 73
    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    .line 75
    invoke-virtual {p2}, Lcom/google/android/material/button/MaterialButton;->l0()Z

    .line 78
    move-result v2

    .line 79
    invoke-interface {v3, v2}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    .line 82
    invoke-virtual {p2}, Lcom/google/android/material/button/MaterialButton;->isChecked()Z

    .line 85
    move-result p2

    .line 86
    invoke-interface {v3, p2}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 89
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 92
    move-result p2

    .line 93
    invoke-interface {v3, p2}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 96
    new-instance p2, Lcom/google/android/material/overflow/a;

    .line 98
    invoke-direct {p2, v1, v3}, Lcom/google/android/material/overflow/a;-><init>(Landroid/view/View;Landroid/view/MenuItem;)V

    .line 101
    invoke-interface {v3, p2}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 104
    move p2, v6

    .line 105
    goto :goto_0

    .line 106
    :cond_2
    invoke-virtual {p1}, Landroidx/appcompat/widget/i1;->l()V

    .line 109
    return-void
.end method


# virtual methods
.method protected c()Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x2

    .line 6
    if-nez v0, :cond_0

    .line 8
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 10
    invoke-direct {v0, v1, v1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(II)V

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 16
    const/4 v2, -0x1

    .line 17
    invoke-direct {v0, v2, v1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(II)V

    .line 20
    return-object v0
.end method

.method protected checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of p1, p1, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 3
    return p1
.end method

.method public d(Landroid/util/AttributeSet;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;
    .locals 2
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    return-object v0
.end method

.method protected e(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;
    .locals 1
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 7
    invoke-direct {v0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    return-object v0

    .line 11
    :cond_0
    instance-of v0, p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 17
    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 19
    invoke-direct {v0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(Landroid/widget/LinearLayout$LayoutParams;)V

    .line 22
    return-object v0

    .line 23
    :cond_1
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 25
    if-eqz v0, :cond_2

    .line 27
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 29
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 31
    invoke-direct {v0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 34
    return-object v0

    .line 35
    :cond_2
    new-instance v0, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    .line 37
    invoke-direct {v0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 40
    return-object v0
.end method

.method public g()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/button/MaterialButton;->L()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/overflow/OverflowLinearLayout;->c()Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic generateDefaultLayoutParams()Landroid/widget/LinearLayout$LayoutParams;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/overflow/OverflowLinearLayout;->c()Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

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
    invoke-virtual {p0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->d(Landroid/util/AttributeSet;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->e(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/LinearLayout$LayoutParams;
    .locals 0
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->d(Landroid/util/AttributeSet;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/LinearLayout$LayoutParams;
    .locals 0
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->e(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/overflow/OverflowLinearLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public i()Ljava/util/Set;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 3
    return-object v0
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method public l(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/button/MaterialButton;->J0(Landroid/graphics/drawable/Drawable;)V

    .line 6
    return-void
.end method

.method public m(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/button/MaterialButton;->M0(I)V

    .line 6
    return-void
.end method

.method protected onMeasure(II)V
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    iget-boolean v3, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->b:Z

    .line 14
    if-eqz v3, :cond_1

    .line 16
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    move-result v3

    .line 20
    sub-int/2addr v3, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    move-result v3

    .line 26
    :goto_1
    if-eqz v0, :cond_2

    .line 28
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 31
    move-result v4

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 36
    move-result v4

    .line 37
    :goto_2
    iget-object v5, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 39
    invoke-direct {p0, v0, v5, p1, p2}, Lcom/google/android/material/overflow/OverflowLinearLayout;->h(ZLandroid/view/View;II)I

    .line 42
    move-result v5

    .line 43
    iget-object v6, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 45
    const/16 v7, 0x8

    .line 47
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 50
    iget-object v6, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 52
    invoke-interface {v6}, Ljava/util/Set;->clear()V

    .line 55
    move v6, v1

    .line 56
    move v8, v6

    .line 57
    :goto_3
    if-ge v6, v3, :cond_8

    .line 59
    invoke-virtual {p0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 66
    invoke-direct {p0, v0, v9, p1, p2}, Lcom/google/android/material/overflow/OverflowLinearLayout;->f(ZLandroid/view/View;II)I

    .line 69
    move-result v10

    .line 70
    add-int/2addr v8, v10

    .line 71
    add-int v10, v8, v5

    .line 73
    if-le v10, v4, :cond_3

    .line 75
    iget-object v10, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 77
    invoke-interface {v10, v9}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 80
    :cond_3
    if-le v8, v4, :cond_7

    .line 82
    add-int/2addr v6, v2

    .line 83
    :goto_4
    if-ge v6, v3, :cond_4

    .line 85
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 87
    invoke-virtual {p0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 90
    move-result-object v4

    .line 91
    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 94
    add-int/lit8 v6, v6, 0x1

    .line 96
    goto :goto_4

    .line 97
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 99
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 102
    move-result-object v0

    .line 103
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_5

    .line 109
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Landroid/view/View;

    .line 115
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 118
    goto :goto_5

    .line 119
    :cond_5
    iget-boolean v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->b:Z

    .line 121
    if-nez v0, :cond_6

    .line 123
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 125
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 128
    iput-boolean v2, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->b:Z

    .line 130
    :cond_6
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 135
    goto :goto_6

    .line 136
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 138
    goto :goto_3

    .line 139
    :cond_8
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->a:Lcom/google/android/material/button/MaterialButton;

    .line 141
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 144
    iget-object v0, p0, Lcom/google/android/material/overflow/OverflowLinearLayout;->c:Ljava/util/Set;

    .line 146
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 149
    :goto_6
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    .line 152
    return-void
.end method
