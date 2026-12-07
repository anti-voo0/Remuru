.class Lcom/google/android/material/listitem/ListItemLayout$a;
.super Landroidx/customview/widget/d$d;
.source "ListItemLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/listitem/ListItemLayout;->v()Landroidx/customview/widget/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/listitem/ListItemLayout;


# direct methods
.method constructor <init>(Lcom/google/android/material/listitem/ListItemLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method private n(Lcom/google/android/material/listitem/e;)I
    .locals 2
    .param p1    # Lcom/google/android/material/listitem/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroid/view/View;

    .line 4
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 10
    invoke-interface {p1}, Lcom/google/android/material/listitem/e;->c()I

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 18
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 28
    check-cast p1, Landroid/view/View;

    .line 30
    invoke-static {p1}, Lcom/google/android/material/listitem/c;->a(Landroid/view/View;)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 36
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 41
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 43
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 50
    move-result v0

    .line 51
    add-int/2addr v0, p1

    .line 52
    return v0

    .line 53
    :cond_1
    invoke-interface {p1}, Lcom/google/android/material/listitem/e;->b()I

    .line 56
    move-result p1

    .line 57
    invoke-virtual {v0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 60
    move-result v1

    .line 61
    add-int/2addr v1, p1

    .line 62
    invoke-virtual {v0}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 65
    move-result p1

    .line 66
    add-int/2addr p1, v1

    .line 67
    return p1
.end method

.method private o(ILcom/google/android/material/listitem/e;FI)I
    .locals 6
    .param p2    # Lcom/google/android/material/listitem/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->f(Lcom/google/android/material/listitem/ListItemLayout;I)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    if-ne p1, v1, :cond_1

    .line 13
    :goto_0
    move v2, p3

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    neg-float p3, p3

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 19
    invoke-static {p3, p1}, Lcom/google/android/material/listitem/ListItemLayout;->g(Lcom/google/android/material/listitem/ListItemLayout;I)I

    .line 22
    move-result v4

    .line 23
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 25
    invoke-static {p3, p1}, Lcom/google/android/material/listitem/ListItemLayout;->h(Lcom/google/android/material/listitem/ListItemLayout;I)I

    .line 28
    move-result v5

    .line 29
    move-object v0, p0

    .line 30
    move-object v3, p2

    .line 31
    move v1, p4

    .line 32
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/listitem/ListItemLayout$a;->p(IFLcom/google/android/material/listitem/e;II)I

    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method private p(IFLcom/google/android/material/listitem/e;II)I
    .locals 4
    .param p3    # Lcom/google/android/material/listitem/e;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p3}, Lcom/google/android/material/listitem/e;->c()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    invoke-interface {p3}, Lcom/google/android/material/listitem/e;->c()I

    .line 15
    move-result p3

    .line 16
    const/4 v3, 0x2

    .line 17
    if-ne p3, v3, :cond_1

    .line 19
    move v1, v2

    .line 20
    :cond_1
    const/high16 p3, 0x43fa0000    # 500.0f

    .line 22
    cmpl-float p3, p2, p3

    .line 24
    const/4 v2, 0x3

    .line 25
    const/4 v3, 0x5

    .line 26
    if-lez p3, :cond_2

    .line 28
    if-eqz v0, :cond_7

    .line 30
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 32
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->i(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 35
    move-result p1

    .line 36
    if-ne p1, v2, :cond_6

    .line 38
    if-nez v1, :cond_6

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/high16 p3, -0x3c060000    # -500.0f

    .line 43
    cmpg-float p2, p2, p3

    .line 45
    if-gez p2, :cond_3

    .line 47
    if-nez v1, :cond_8

    .line 49
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 51
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->i(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 54
    move-result p1

    .line 55
    if-ne p1, v3, :cond_8

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    if-eqz v0, :cond_4

    .line 60
    sub-int p2, p1, p5

    .line 62
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 65
    move-result p2

    .line 66
    sub-int p3, p1, p4

    .line 68
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 71
    move-result p3

    .line 72
    if-ge p2, p3, :cond_4

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    if-eqz v0, :cond_5

    .line 77
    if-eqz v1, :cond_5

    .line 79
    move p4, p5

    .line 80
    :cond_5
    sub-int p2, p1, p4

    .line 82
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 85
    move-result p2

    .line 86
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 88
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->j(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 91
    move-result p3

    .line 92
    sub-int/2addr p1, p3

    .line 93
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 96
    move-result p1

    .line 97
    if-ge p2, p1, :cond_8

    .line 99
    if-eqz v0, :cond_7

    .line 101
    if-eqz v1, :cond_7

    .line 103
    :cond_6
    :goto_1
    return v3

    .line 104
    :cond_7
    :goto_2
    const/4 p1, 0x4

    .line 105
    return p1

    .line 106
    :cond_8
    return v2
.end method


# virtual methods
.method public a(Landroid/view/View;II)I
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/google/android/material/listitem/f;

    .line 9
    if-eqz p1, :cond_3

    .line 11
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 13
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->n(Lcom/google/android/material/listitem/ListItemLayout;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 22
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/google/android/material/listitem/f;

    .line 28
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 30
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 33
    move-result p3

    .line 34
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 36
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 42
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 45
    move-result-object v1

    .line 46
    instance-of v1, v1, Lcom/google/android/material/listitem/e;

    .line 48
    if-eqz v1, :cond_1

    .line 50
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 52
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Lcom/google/android/material/listitem/e;

    .line 58
    invoke-direct {p0, p3}, Lcom/google/android/material/listitem/ListItemLayout$a;->n(Lcom/google/android/material/listitem/e;)I

    .line 61
    move-result p3

    .line 62
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 64
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 67
    move-result v1

    .line 68
    invoke-interface {p1}, Lcom/google/android/material/listitem/f;->d()I

    .line 71
    move-result v2

    .line 72
    add-int/2addr v2, p3

    .line 73
    sub-int p3, v1, v2

    .line 75
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 77
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 80
    move-result-object v1

    .line 81
    instance-of v1, v1, Lcom/google/android/material/listitem/e;

    .line 83
    if-eqz v1, :cond_2

    .line 85
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 87
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 93
    invoke-direct {p0, v0}, Lcom/google/android/material/listitem/ListItemLayout$a;->n(Lcom/google/android/material/listitem/e;)I

    .line 96
    move-result v0

    .line 97
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 99
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 102
    move-result v1

    .line 103
    invoke-interface {p1}, Lcom/google/android/material/listitem/f;->d()I

    .line 106
    move-result p1

    .line 107
    add-int/2addr p1, v0

    .line 108
    add-int v0, p1, v1

    .line 110
    :cond_2
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 113
    move-result p1

    .line 114
    invoke-static {p3, p1}, Ljava/lang/Math;->max(II)I

    .line 117
    move-result p1

    .line 118
    return p1

    .line 119
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 120
    return p1
.end method

.method public d(Landroid/view/View;)I
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/google/android/material/listitem/f;

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_1

    .line 12
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 14
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/google/android/material/listitem/f;

    .line 20
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 22
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 25
    move-result-object v1

    .line 26
    instance-of v1, v1, Lcom/google/android/material/listitem/e;

    .line 28
    if-eqz v1, :cond_0

    .line 30
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 32
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 38
    invoke-interface {v0}, Lcom/google/android/material/listitem/e;->b()I

    .line 41
    move-result v0

    .line 42
    invoke-interface {p1}, Lcom/google/android/material/listitem/f;->d()I

    .line 45
    move-result v1

    .line 46
    add-int/2addr v0, v1

    .line 47
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 49
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 52
    move-result-object v1

    .line 53
    instance-of v1, v1, Lcom/google/android/material/listitem/e;

    .line 55
    if-eqz v1, :cond_1

    .line 57
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 59
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lcom/google/android/material/listitem/e;

    .line 65
    invoke-interface {v1}, Lcom/google/android/material/listitem/e;->b()I

    .line 68
    move-result v1

    .line 69
    invoke-interface {p1}, Lcom/google/android/material/listitem/f;->d()I

    .line 72
    move-result p1

    .line 73
    add-int/2addr p1, v1

    .line 74
    add-int/2addr p1, v0

    .line 75
    return p1

    .line 76
    :cond_1
    return v0
.end method

.method public k(Landroid/view/View;IIII)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 14
    move-result-object p1

    .line 15
    instance-of p1, p1, Lcom/google/android/material/listitem/f;

    .line 17
    if-eqz p1, :cond_1

    .line 19
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 21
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->n(Lcom/google/android/material/listitem/ListItemLayout;)Z

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 30
    invoke-static {p1, p2}, Lcom/google/android/material/listitem/ListItemLayout;->r(Lcom/google/android/material/listitem/ListItemLayout;I)V

    .line 33
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 35
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroidx/customview/widget/d;->H()I

    .line 42
    move-result p1

    .line 43
    const/4 p2, 0x1

    .line 44
    if-ne p1, p2, :cond_1

    .line 46
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 48
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->c(Lcom/google/android/material/listitem/ListItemLayout;)Lcom/google/android/material/listitem/e;

    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 54
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 56
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->c(Lcom/google/android/material/listitem/ListItemLayout;)Lcom/google/android/material/listitem/e;

    .line 59
    move-result-object p3

    .line 60
    check-cast p3, Landroid/view/View;

    .line 62
    invoke-static {p1, p3}, Lcom/google/android/material/listitem/ListItemLayout;->d(Lcom/google/android/material/listitem/ListItemLayout;Landroid/view/View;)I

    .line 65
    move-result p3

    .line 66
    invoke-static {p1, p2, p3}, Lcom/google/android/material/listitem/ListItemLayout;->l(Lcom/google/android/material/listitem/ListItemLayout;II)V

    .line 69
    :cond_1
    :goto_0
    return-void
.end method

.method public l(Landroid/view/View;FF)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 6
    move-result-object p3

    .line 7
    instance-of p3, p3, Lcom/google/android/material/listitem/f;

    .line 9
    if-eqz p3, :cond_4

    .line 11
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 13
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->n(Lcom/google/android/material/listitem/ListItemLayout;)Z

    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_4

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 22
    move-result p1

    .line 23
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 25
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 28
    move-result p3

    .line 29
    if-ne p1, p3, :cond_0

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    iget-object p3, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 34
    invoke-static {p3}, Lcom/google/android/material/listitem/ListItemLayout;->o(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 37
    move-result p3

    .line 38
    const/4 v0, 0x3

    .line 39
    if-le p1, p3, :cond_1

    .line 41
    move p3, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p3, 0x5

    .line 44
    :goto_0
    if-ne p3, v0, :cond_2

    .line 46
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 48
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 57
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/google/android/material/listitem/e;

    .line 63
    :goto_1
    if-nez v0, :cond_3

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-direct {p0, p3, v0, p2, p1}, Lcom/google/android/material/listitem/ListItemLayout$a;->o(ILcom/google/android/material/listitem/e;FI)I

    .line 69
    move-result p1

    .line 70
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 72
    invoke-static {p2}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 75
    move-result-object v0

    .line 76
    invoke-static {p2, v0, p1, p3}, Lcom/google/android/material/listitem/ListItemLayout;->e(Lcom/google/android/material/listitem/ListItemLayout;Landroid/view/View;II)V

    .line 79
    :cond_4
    :goto_2
    return-void
.end method

.method public m(Landroid/view/View;I)Z
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/google/android/material/listitem/f;

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 14
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/google/android/material/listitem/f;

    .line 20
    invoke-interface {p1}, Lcom/google/android/material/listitem/f;->m()Z

    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 29
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->n(Lcom/google/android/material/listitem/ListItemLayout;)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 37
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 43
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 45
    invoke-static {p1}, Lcom/google/android/material/listitem/ListItemLayout;->b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;

    .line 48
    move-result-object p1

    .line 49
    iget-object v1, p0, Lcom/google/android/material/listitem/ListItemLayout$a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 51
    invoke-static {v1}, Lcom/google/android/material/listitem/ListItemLayout;->m(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p1, v1, p2}, Landroidx/customview/widget/d;->e(Landroid/view/View;I)V

    .line 58
    :cond_1
    :goto_0
    return v0
.end method
