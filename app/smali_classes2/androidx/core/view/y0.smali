.class public Landroidx/core/view/y0;
.super Ljava/lang/Object;
.source "NestedScrollingChildHelper.java"


# instance fields
.field private a:Landroid/view/ViewParent;

.field private b:Landroid/view/ViewParent;

.field private final c:Landroid/view/View;

.field private d:Z

.field private e:[I


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 6
    return-void
.end method

.method private h(IIII[II[I)Z
    .locals 13

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    invoke-virtual {p0}, Landroidx/core/view/y0;->m()Z

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_6

    .line 10
    move/from16 v9, p6

    .line 12
    invoke-direct {p0, v9}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_0

    .line 18
    goto :goto_3

    .line 19
    :cond_0
    const/4 v1, 0x1

    .line 20
    if-nez p1, :cond_2

    .line 22
    if-nez p2, :cond_2

    .line 24
    if-nez p3, :cond_2

    .line 26
    if-eqz p4, :cond_1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz v0, :cond_6

    .line 31
    aput v2, v0, v2

    .line 33
    aput v2, v0, v1

    .line 35
    return v2

    .line 36
    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    .line 38
    iget-object v4, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 40
    invoke-virtual {v4, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 43
    aget v4, v0, v2

    .line 45
    aget v5, v0, v1

    .line 47
    move v11, v4

    .line 48
    move v12, v5

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    move v11, v2

    .line 51
    move v12, v11

    .line 52
    :goto_1
    if-nez p7, :cond_4

    .line 54
    invoke-direct {p0}, Landroidx/core/view/y0;->j()[I

    .line 57
    move-result-object v4

    .line 58
    aput v2, v4, v2

    .line 60
    aput v2, v4, v1

    .line 62
    move-object v10, v4

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    move-object/from16 v10, p7

    .line 66
    :goto_2
    iget-object v4, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 68
    move v5, p1

    .line 69
    move v6, p2

    .line 70
    move/from16 v7, p3

    .line 72
    move/from16 v8, p4

    .line 74
    invoke-static/range {v3 .. v10}, Landroidx/core/view/j2;->i(Landroid/view/ViewParent;Landroid/view/View;IIIII[I)V

    .line 77
    if-eqz v0, :cond_5

    .line 79
    iget-object p1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 84
    aget p1, v0, v2

    .line 86
    sub-int/2addr p1, v11

    .line 87
    aput p1, v0, v2

    .line 89
    aget p1, v0, v1

    .line 91
    sub-int/2addr p1, v12

    .line 92
    aput p1, v0, v1

    .line 94
    :cond_5
    return v1

    .line 95
    :cond_6
    :goto_3
    return v2
.end method

.method private i(I)Landroid/view/ViewParent;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/core/view/y0;->b:Landroid/view/ViewParent;

    .line 10
    return-object p1

    .line 11
    :cond_1
    iget-object p1, p0, Landroidx/core/view/y0;->a:Landroid/view/ViewParent;

    .line 13
    return-object p1
.end method

.method private j()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/y0;->e:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [I

    .line 8
    iput-object v0, p0, Landroidx/core/view/y0;->e:[I

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/core/view/y0;->e:[I

    .line 12
    return-object v0
.end method

.method private q(ILandroid/view/ViewParent;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 6
    return-void

    .line 7
    :cond_0
    iput-object p2, p0, Landroidx/core/view/y0;->b:Landroid/view/ViewParent;

    .line 9
    return-void

    .line 10
    :cond_1
    iput-object p2, p0, Landroidx/core/view/y0;->a:Landroid/view/ViewParent;

    .line 12
    return-void
.end method


# virtual methods
.method public a(FFZ)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/view/y0;->m()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0, v1}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 16
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/core/view/j2;->c(Landroid/view/ViewParent;Landroid/view/View;FFZ)Z

    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    return v1
.end method

.method public b(FF)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/view/y0;->m()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0, v1}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 16
    invoke-static {v0, v1, p1, p2}, Landroidx/core/view/j2;->d(Landroid/view/ViewParent;Landroid/view/View;FF)Z

    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    return v1
.end method

.method public c(II[I[I)Z
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroidx/core/view/y0;->d(II[I[II)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public d(II[I[II)Z
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/view/y0;->m()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 8
    invoke-direct {p0, p5}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_0

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    if-nez p1, :cond_2

    .line 18
    if-eqz p2, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-eqz p4, :cond_7

    .line 23
    aput v1, p4, v1

    .line 25
    aput v1, p4, v0

    .line 27
    return v1

    .line 28
    :cond_2
    :goto_0
    if-eqz p4, :cond_3

    .line 30
    iget-object v3, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 32
    invoke-virtual {v3, p4}, Landroid/view/View;->getLocationInWindow([I)V

    .line 35
    aget v3, p4, v1

    .line 37
    aget v4, p4, v0

    .line 39
    move v8, v3

    .line 40
    move v9, v4

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move v8, v1

    .line 43
    move v9, v8

    .line 44
    :goto_1
    if-nez p3, :cond_4

    .line 46
    invoke-direct {p0}, Landroidx/core/view/y0;->j()[I

    .line 49
    move-result-object p3

    .line 50
    :cond_4
    move-object v6, p3

    .line 51
    aput v1, v6, v1

    .line 53
    aput v1, v6, v0

    .line 55
    iget-object v3, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 57
    move v4, p1

    .line 58
    move v5, p2

    .line 59
    move v7, p5

    .line 60
    invoke-static/range {v2 .. v7}, Landroidx/core/view/j2;->f(Landroid/view/ViewParent;Landroid/view/View;II[II)V

    .line 63
    if-eqz p4, :cond_5

    .line 65
    iget-object p1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 67
    invoke-virtual {p1, p4}, Landroid/view/View;->getLocationInWindow([I)V

    .line 70
    aget p1, p4, v1

    .line 72
    sub-int/2addr p1, v8

    .line 73
    aput p1, p4, v1

    .line 75
    aget p1, p4, v0

    .line 77
    sub-int/2addr p1, v9

    .line 78
    aput p1, p4, v0

    .line 80
    :cond_5
    aget p1, v6, v1

    .line 82
    if-nez p1, :cond_6

    .line 84
    aget p1, v6, v0

    .line 86
    if-eqz p1, :cond_7

    .line 88
    :cond_6
    return v0

    .line 89
    :cond_7
    :goto_2
    return v1
.end method

.method public e(IIII[II[I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/core/view/y0;->h(IIII[II[I)Z

    .line 4
    return-void
.end method

.method public f(IIII[I)Z
    .locals 8

    .prologue
    .line 1
    const/4 v6, 0x0

    .line 2
    const/4 v7, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move-object v5, p5

    .line 9
    invoke-direct/range {v0 .. v7}, Landroidx/core/view/y0;->h(IIII[II[I)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public g(IIII[II)Z
    .locals 8

    .prologue
    .line 1
    const/4 v7, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-direct/range {v0 .. v7}, Landroidx/core/view/y0;->h(IIII[II[I)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/core/view/y0;->l(I)Z

    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public l(I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/view/y0;->d:Z

    .line 3
    return v0
.end method

.method public n()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 3
    invoke-static {v0}, Landroidx/core/view/y1;->Q2(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public o(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 3
    invoke-static {p1}, Landroidx/core/view/y1;->Q2(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public p(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/view/y0;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 7
    invoke-static {v0}, Landroidx/core/view/y1;->Q2(Landroid/view/View;)V

    .line 10
    :cond_0
    iput-boolean p1, p0, Landroidx/core/view/y0;->d:Z

    .line 12
    return-void
.end method

.method public r(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/core/view/y0;->s(II)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public s(II)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/core/view/y0;->l(I)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/core/view/y0;->m()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 15
    iget-object v0, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 23
    :goto_0
    if-eqz v0, :cond_3

    .line 25
    iget-object v3, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 27
    invoke-static {v0, v2, v3, p1, p2}, Landroidx/core/view/j2;->m(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)Z

    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 33
    invoke-direct {p0, p2, v0}, Landroidx/core/view/y0;->q(ILandroid/view/ViewParent;)V

    .line 36
    iget-object v3, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 38
    invoke-static {v0, v2, v3, p1, p2}, Landroidx/core/view/j2;->k(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)V

    .line 41
    return v1

    .line 42
    :cond_1
    instance-of v3, v0, Landroid/view/View;

    .line 44
    if-eqz v3, :cond_2

    .line 46
    move-object v2, v0

    .line 47
    check-cast v2, Landroid/view/View;

    .line 49
    :cond_2
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const/4 p1, 0x0

    .line 55
    return p1
.end method

.method public t()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/core/view/y0;->u(I)V

    .line 5
    return-void
.end method

.method public u(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/y0;->i(I)Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/core/view/y0;->c:Landroid/view/View;

    .line 9
    invoke-static {v0, v1, p1}, Landroidx/core/view/j2;->o(Landroid/view/ViewParent;Landroid/view/View;I)V

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, p1, v0}, Landroidx/core/view/y0;->q(ILandroid/view/ViewParent;)V

    .line 16
    :cond_0
    return-void
.end method
