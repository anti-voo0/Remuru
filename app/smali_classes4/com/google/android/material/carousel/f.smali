.class public Lcom/google/android/material/carousel/f;
.super Landroidx/recyclerview/widget/e0;
.source "CarouselSnapHelper.java"


# static fields
.field private static final g:F = 100.0f

.field private static final h:F = 50.0f


# instance fields
.field private final e:Z

.field private f:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/google/android/material/carousel/f;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/e0;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/google/android/material/carousel/f;->e:Z

    return-void
.end method

.method static synthetic m(Lcom/google/android/material/carousel/f;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/carousel/f;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    return-object p0
.end method

.method static synthetic n(Lcom/google/android/material/carousel/f;Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Z)[I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/carousel/f;->o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Z)[I

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Z)[I
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    filled-new-array {v1, v1}, [I

    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 14
    invoke-direct {p0, p2, v0, p3}, Lcom/google/android/material/carousel/f;->p(Landroid/view/View;Lcom/google/android/material/carousel/CarouselLayoutManager;Z)I

    .line 17
    move-result p2

    .line 18
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->s()Z

    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_1

    .line 24
    filled-new-array {p2, v1}, [I

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->t()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 35
    filled-new-array {v1, p2}, [I

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    filled-new-array {v1, v1}, [I

    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method private p(Landroid/view/View;Lcom/google/android/material/carousel/CarouselLayoutManager;Z)I
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2, p1, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->T2(IZ)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View;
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
    if-eqz v0, :cond_2

    .line 8
    instance-of v2, p1, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 10
    if-nez v2, :cond_0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    move-object v2, p1

    .line 14
    check-cast v2, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 16
    const/4 v3, 0x0

    .line 17
    const v4, 0x7fffffff

    .line 20
    move v5, v3

    .line 21
    :goto_0
    if-ge v5, v0, :cond_2

    .line 23
    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {p1, v6}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 30
    move-result v7

    .line 31
    invoke-virtual {v2, v7, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->T2(IZ)I

    .line 34
    move-result v7

    .line 35
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 38
    move-result v7

    .line 39
    if-ge v7, v4, :cond_1

    .line 41
    move-object v1, v6

    .line 42
    move v4, v7

    .line 43
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    :goto_1
    return-object v1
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
.method public b(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/e0;->b(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/carousel/f;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    return-void
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;)[I
    .locals 1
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
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/carousel/f;->o(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Z)[I

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method protected e(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/RecyclerView$z;
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView$z$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/google/android/material/carousel/f$a;

    .line 7
    iget-object v1, p0, Lcom/google/android/material/carousel/f;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, p0, v1, p1}, Lcom/google/android/material/carousel/f$a;-><init>(Lcom/google/android/material/carousel/f;Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public h(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/carousel/f;->q(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)I
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/carousel/f;->e:Z

    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    goto/16 :goto_3

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->a()I

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    goto/16 :goto_3

    .line 16
    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/high16 v5, -0x80000000

    .line 24
    const v6, 0x7fffffff

    .line 27
    move v8, v3

    .line 28
    move v7, v6

    .line 29
    move v6, v5

    .line 30
    move-object v5, v4

    .line 31
    :goto_0
    if-ge v8, v2, :cond_5

    .line 33
    invoke-virtual {p1, v8}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 36
    move-result-object v9

    .line 37
    if-nez v9, :cond_2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v10, p1

    .line 41
    check-cast v10, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 43
    invoke-virtual {v10, v9}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 46
    move-result v11

    .line 47
    invoke-virtual {v10, v11, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->T2(IZ)I

    .line 50
    move-result v10

    .line 51
    if-gtz v10, :cond_3

    .line 53
    if-le v10, v6, :cond_3

    .line 55
    move-object v5, v9

    .line 56
    move v6, v10

    .line 57
    :cond_3
    if-ltz v10, :cond_4

    .line 59
    if-ge v10, v7, :cond_4

    .line 61
    move-object v4, v9

    .line 62
    move v7, v10

    .line 63
    :cond_4
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/carousel/f;->r(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)Z

    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_6

    .line 72
    if-eqz v4, :cond_6

    .line 74
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_6
    if-nez p2, :cond_7

    .line 81
    if-eqz v5, :cond_7

    .line 83
    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 86
    move-result p1

    .line 87
    return p1

    .line 88
    :cond_7
    if-eqz p2, :cond_8

    .line 90
    move-object v4, v5

    .line 91
    :cond_8
    if-nez v4, :cond_9

    .line 93
    goto :goto_3

    .line 94
    :cond_9
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->w0(Landroid/view/View;)I

    .line 97
    move-result p3

    .line 98
    invoke-direct {p0, p1}, Lcom/google/android/material/carousel/f;->s(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Z

    .line 101
    move-result p1

    .line 102
    if-ne p1, p2, :cond_a

    .line 104
    move p1, v1

    .line 105
    goto :goto_2

    .line 106
    :cond_a
    const/4 p1, 0x1

    .line 107
    :goto_2
    add-int/2addr p3, p1

    .line 108
    if-ltz p3, :cond_c

    .line 110
    if-lt p3, v0, :cond_b

    .line 112
    goto :goto_3

    .line 113
    :cond_b
    return p3

    .line 114
    :cond_c
    :goto_3
    return v1
.end method
