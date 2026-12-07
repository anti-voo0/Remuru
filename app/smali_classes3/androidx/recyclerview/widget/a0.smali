.class public Landroidx/recyclerview/widget/a0;
.super Landroidx/recyclerview/widget/e0;
.source "PagerSnapHelper.java"


# static fields
.field private static final g:I = 0x64


# instance fields
.field private e:Landroidx/recyclerview/widget/z;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/recyclerview/widget/z;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/e0;-><init>()V

    .line 4
    return-void
.end method

.method private m(Landroid/view/View;Landroidx/recyclerview/widget/z;)I
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/z;->g(Landroid/view/View;)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/z;->e(Landroid/view/View;)I

    .line 8
    move-result p1

    .line 9
    div-int/lit8 p1, p1, 0x2

    .line 11
    add-int/2addr p1, v0

    .line 12
    invoke-virtual {p2}, Landroidx/recyclerview/widget/z;->n()I

    .line 15
    move-result v0

    .line 16
    invoke-virtual {p2}, Landroidx/recyclerview/widget/z;->o()I

    .line 19
    move-result p2

    .line 20
    div-int/lit8 p2, p2, 0x2

    .line 22
    add-int/2addr p2, v0

    .line 23
    sub-int/2addr p1, p2

    .line 24
    return p1
.end method

.method private n(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/z;)Landroid/view/View;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/z;->n()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p2}, Landroidx/recyclerview/widget/z;->o()I

    .line 16
    move-result v3

    .line 17
    div-int/lit8 v3, v3, 0x2

    .line 19
    add-int/2addr v3, v2

    .line 20
    const v2, 0x7fffffff

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v0, :cond_2

    .line 26
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/z;->g(Landroid/view/View;)I

    .line 33
    move-result v6

    .line 34
    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/z;->e(Landroid/view/View;)I

    .line 37
    move-result v7

    .line 38
    div-int/lit8 v7, v7, 0x2

    .line 40
    add-int/2addr v7, v6

    .line 41
    sub-int/2addr v7, v3

    .line 42
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 45
    move-result v6

    .line 46
    if-ge v6, v2, :cond_1

    .line 48
    move-object v1, v5

    .line 49
    move v2, v6

    .line 50
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-object v1
.end method

.method private o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/a0;->f:Landroidx/recyclerview/widget/z;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 7
    if-eq v0, p1, :cond_1

    .line 9
    :cond_0
    invoke-static {p1}, Landroidx/recyclerview/widget/z;->a(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/recyclerview/widget/a0;->f:Landroidx/recyclerview/widget/z;

    .line 15
    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/a0;->f:Landroidx/recyclerview/widget/z;

    .line 17
    return-object p1
.end method

.method private p(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->t()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->s()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method private q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/a0;->e:Landroidx/recyclerview/widget/z;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 7
    if-eq v0, p1, :cond_1

    .line 9
    :cond_0
    invoke-static {p1}, Landroidx/recyclerview/widget/z;->c(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/recyclerview/widget/a0;->e:Landroidx/recyclerview/widget/z;

    .line 15
    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/a0;->e:Landroidx/recyclerview/widget/z;

    .line 17
    return-object p1
.end method

.method private r(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->s()Z

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p1, :cond_1

    .line 9
    if-lez p2, :cond_0

    .line 11
    return v1

    .line 12
    :cond_0
    return v0

    .line 13
    :cond_1
    if-lez p3, :cond_2

    .line 15
    return v1

    .line 16
    :cond_2
    return v0
.end method

.method private s(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->a()I

    .line 4
    move-result v0

    .line 5
    instance-of v1, p1, Landroidx/recyclerview/widget/RecyclerView$z$b;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$z$b;

    .line 11
    const/4 v1, 0x1

    .line 12
    sub-int/2addr v0, v1

    .line 13
    invoke-interface {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$z$b;->c(I)Landroid/graphics/PointF;

    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 19
    iget v0, p1, Landroid/graphics/PointF;->x:F

    .line 21
    const/4 v2, 0x0

    .line 22
    cmpg-float v0, v0, v2

    .line 24
    if-ltz v0, :cond_0

    .line 26
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 28
    cmpg-float p1, p1, v2

    .line 30
    if-gez p1, :cond_1

    .line 32
    :cond_0
    return v1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return p1
.end method


# virtual methods
.method public c(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;)[I
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 4
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->s()Z

    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 14
    move-result-object v1

    .line 15
    invoke-direct {p0, p2, v1}, Landroidx/recyclerview/widget/a0;->m(Landroid/view/View;Landroidx/recyclerview/widget/z;)I

    .line 18
    move-result v1

    .line 19
    aput v1, v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    aput v2, v0, v2

    .line 24
    :goto_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->t()Z

    .line 27
    move-result v1

    .line 28
    const/4 v3, 0x1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p2, p1}, Landroidx/recyclerview/widget/a0;->m(Landroid/view/View;Landroidx/recyclerview/widget/z;)I

    .line 38
    move-result p1

    .line 39
    aput p1, v0, v3

    .line 41
    return-object v0

    .line 42
    :cond_1
    aput v2, v0, v3

    .line 44
    return-object v0
.end method

.method protected e(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/RecyclerView$z;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of p1, p1, Landroidx/recyclerview/widget/RecyclerView$z$b;

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    new-instance p1, Landroidx/recyclerview/widget/a0$a;

    .line 9
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p1, p0, v0}, Landroidx/recyclerview/widget/a0$a;-><init>(Landroidx/recyclerview/widget/a0;Landroid/content/Context;)V

    .line 18
    return-object p1
.end method

.method public h(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View;
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->t()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/a0;->n(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/z;)Landroid/view/View;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->s()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/a0;->n(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/z;)Landroid/view/View;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public i(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)I
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto/16 :goto_3

    .line 10
    :cond_0
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->p(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/z;

    .line 13
    move-result-object v2

    .line 14
    if-nez v2, :cond_1

    .line 16
    goto/16 :goto_3

    .line 18
    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x0

    .line 23
    const/high16 v5, -0x80000000

    .line 25
    const v6, 0x7fffffff

    .line 28
    const/4 v7, 0x0

    .line 29
    move v8, v7

    .line 30
    move v7, v6

    .line 31
    move v6, v5

    .line 32
    move-object v5, v4

    .line 33
    :goto_0
    if-ge v8, v3, :cond_5

    .line 35
    invoke-virtual {p1, v8}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 38
    move-result-object v9

    .line 39
    if-nez v9, :cond_2

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-direct {p0, v9, v2}, Landroidx/recyclerview/widget/a0;->m(Landroid/view/View;Landroidx/recyclerview/widget/z;)I

    .line 45
    move-result v10

    .line 46
    if-gtz v10, :cond_3

    .line 48
    if-le v10, v6, :cond_3

    .line 50
    move-object v5, v9

    .line 51
    move v6, v10

    .line 52
    :cond_3
    if-ltz v10, :cond_4

    .line 54
    if-ge v10, v7, :cond_4

    .line 56
    move-object v4, v9

    .line 57
    move v7, v10

    .line 58
    :cond_4
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_5
    invoke-direct {p0, p1, p2, p3}, Landroidx/recyclerview/widget/a0;->r(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)Z

    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_6

    .line 67
    if-eqz v4, :cond_6

    .line 69
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 72
    move-result p1

    .line 73
    return p1

    .line 74
    :cond_6
    if-nez p2, :cond_7

    .line 76
    if-eqz v5, :cond_7

    .line 78
    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 81
    move-result p1

    .line 82
    return p1

    .line 83
    :cond_7
    if-eqz p2, :cond_8

    .line 85
    move-object v4, v5

    .line 86
    :cond_8
    if-nez v4, :cond_9

    .line 88
    goto :goto_3

    .line 89
    :cond_9
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 92
    move-result p3

    .line 93
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/a0;->s(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Z

    .line 96
    move-result p1

    .line 97
    if-ne p1, p2, :cond_a

    .line 99
    move p1, v1

    .line 100
    goto :goto_2

    .line 101
    :cond_a
    const/4 p1, 0x1

    .line 102
    :goto_2
    add-int/2addr p3, p1

    .line 103
    if-ltz p3, :cond_c

    .line 105
    if-lt p3, v0, :cond_b

    .line 107
    goto :goto_3

    .line 108
    :cond_b
    return p3

    .line 109
    :cond_c
    :goto_3
    return v1
.end method
