.class public final Lcom/google/android/material/carousel/k;
.super Ljava/lang/Object;
.source "KeylineState.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/carousel/k$c;,
        Lcom/google/android/material/carousel/k$b;
    }
.end annotation


# instance fields
.field private final a:F

.field private b:I

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;"
        }
    .end annotation
.end field

.field private final d:I

.field private final e:I

.field private final f:I


# direct methods
.method private constructor <init>(FLjava/util/List;III)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;III)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/google/android/material/carousel/k;->a:F

    .line 4
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 5
    iput p3, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 6
    iput p4, p0, Lcom/google/android/material/carousel/k;->e:I

    :goto_0
    if-gt p3, p4, :cond_1

    .line 7
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/carousel/k$c;

    iget p1, p1, Lcom/google/android/material/carousel/k$c;->f:F

    const/4 v0, 0x0

    cmpl-float p1, p1, v0

    if-nez p1, :cond_0

    .line 8
    iget p1, p0, Lcom/google/android/material/carousel/k;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/google/android/material/carousel/k;->b:I

    :cond_0
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    .line 9
    :cond_1
    iput p5, p0, Lcom/google/android/material/carousel/k;->f:I

    return-void
.end method

.method synthetic constructor <init>(FLjava/util/List;IIILcom/google/android/material/carousel/k$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/google/android/material/carousel/k;-><init>(FLjava/util/List;III)V

    return-void
.end method

.method static o(Lcom/google/android/material/carousel/k;Lcom/google/android/material/carousel/k;F)Lcom/google/android/material/carousel/k;
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->a:F

    .line 3
    iget v1, p1, Lcom/google/android/material/carousel/k;->a:F

    .line 5
    cmpl-float v0, v0, v1

    .line 7
    if-nez v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 11
    iget-object v1, p1, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v2

    .line 17
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 20
    move-result v3

    .line 21
    if-ne v2, v3, :cond_1

    .line 23
    new-instance v6, Ljava/util/ArrayList;

    .line 25
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 31
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 34
    move-result v3

    .line 35
    if-ge v2, v3, :cond_0

    .line 37
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/google/android/material/carousel/k$c;

    .line 43
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lcom/google/android/material/carousel/k$c;

    .line 49
    invoke-static {v3, v4, p2}, Lcom/google/android/material/carousel/k$c;->a(Lcom/google/android/material/carousel/k$c;Lcom/google/android/material/carousel/k$c;F)Lcom/google/android/material/carousel/k$c;

    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget v0, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 61
    iget v1, p1, Lcom/google/android/material/carousel/k;->d:I

    .line 63
    invoke-static {v0, v1, p2}, Lcom/google/android/material/animation/c;->c(IIF)I

    .line 66
    move-result v7

    .line 67
    iget v0, p0, Lcom/google/android/material/carousel/k;->e:I

    .line 69
    iget p1, p1, Lcom/google/android/material/carousel/k;->e:I

    .line 71
    invoke-static {v0, p1, p2}, Lcom/google/android/material/animation/c;->c(IIF)I

    .line 74
    move-result v8

    .line 75
    new-instance v4, Lcom/google/android/material/carousel/k;

    .line 77
    iget v5, p0, Lcom/google/android/material/carousel/k;->a:F

    .line 79
    iget v9, p0, Lcom/google/android/material/carousel/k;->f:I

    .line 81
    invoke-direct/range {v4 .. v9}, Lcom/google/android/material/carousel/k;-><init>(FLjava/util/List;III)V

    .line 84
    return-object v4

    .line 85
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 87
    const-string p1, "Keylines being linearly interpolated must have the same number of keylines."

    .line 89
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p0

    .line 93
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 95
    const-string p1, "Keylines being linearly interpolated must have the same item size."

    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p0
.end method

.method static p(Lcom/google/android/material/carousel/k;I)Lcom/google/android/material/carousel/k;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/carousel/k$b;

    .line 3
    iget v1, p0, Lcom/google/android/material/carousel/k;->a:F

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/google/android/material/carousel/k$b;-><init>(FI)V

    .line 8
    int-to-float p1, p1

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/carousel/k;->k()Lcom/google/android/material/carousel/k$c;

    .line 12
    move-result-object v1

    .line 13
    iget v1, v1, Lcom/google/android/material/carousel/k$c;->b:F

    .line 15
    sub-float/2addr p1, v1

    .line 16
    invoke-virtual {p0}, Lcom/google/android/material/carousel/k;->k()Lcom/google/android/material/carousel/k$c;

    .line 19
    move-result-object v1

    .line 20
    iget v1, v1, Lcom/google/android/material/carousel/k$c;->d:F

    .line 22
    const/high16 v6, 0x40000000    # 2.0f

    .line 24
    div-float/2addr v1, v6

    .line 25
    sub-float/2addr p1, v1

    .line 26
    iget-object v1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 31
    move-result v1

    .line 32
    const/4 v7, 0x1

    .line 33
    sub-int/2addr v1, v7

    .line 34
    move v8, v1

    .line 35
    :goto_0
    if-ltz v8, :cond_1

    .line 37
    iget-object v1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 39
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v1

    .line 43
    move-object v9, v1

    .line 44
    check-cast v9, Lcom/google/android/material/carousel/k$c;

    .line 46
    iget v3, v9, Lcom/google/android/material/carousel/k$c;->d:F

    .line 48
    div-float v1, v3, v6

    .line 50
    add-float/2addr v1, p1

    .line 51
    iget v2, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 53
    if-lt v8, v2, :cond_0

    .line 55
    iget v2, p0, Lcom/google/android/material/carousel/k;->e:I

    .line 57
    if-gt v8, v2, :cond_0

    .line 59
    move v4, v7

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    const/4 v2, 0x0

    .line 62
    move v4, v2

    .line 63
    :goto_1
    iget v2, v9, Lcom/google/android/material/carousel/k$c;->c:F

    .line 65
    iget-boolean v5, v9, Lcom/google/android/material/carousel/k$c;->e:Z

    .line 67
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 70
    iget v1, v9, Lcom/google/android/material/carousel/k$c;->d:F

    .line 72
    add-float/2addr p1, v1

    .line 73
    add-int/lit8 v8, v8, -0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/material/carousel/k$b;->i()Lcom/google/android/material/carousel/k;

    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method


# virtual methods
.method a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->f:I

    .line 3
    return v0
.end method

.method b()Lcom/google/android/material/carousel/k$c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    iget v1, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/carousel/k$c;

    .line 11
    return-object v0
.end method

.method c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 3
    return v0
.end method

.method d()Lcom/google/android/material/carousel/k$c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/carousel/k$c;

    .line 10
    return-object v0
.end method

.method e()Lcom/google/android/material/carousel/k$c;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/google/android/material/carousel/k$c;

    .line 18
    iget-boolean v2, v1, Lcom/google/android/material/carousel/k$c;->e:Z

    .line 20
    if-nez v2, :cond_0

    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return-object v0
.end method

.method f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    iget v1, p0, Lcom/google/android/material/carousel/k;->d:I

    .line 5
    iget v2, p0, Lcom/google/android/material/carousel/k;->e:I

    .line 7
    add-int/lit8 v2, v2, 0x1

    .line 9
    invoke-interface {v0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->a:F

    .line 3
    return v0
.end method

.method h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method i()Lcom/google/android/material/carousel/k$c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    iget v1, p0, Lcom/google/android/material/carousel/k;->e:I

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/carousel/k$c;

    .line 11
    return-object v0
.end method

.method j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->e:I

    .line 3
    return v0
.end method

.method k()Lcom/google/android/material/carousel/k$c;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/carousel/k$c;

    .line 10
    return-object v0
.end method

.method l()Lcom/google/android/material/carousel/k$c;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 11
    iget-object v1, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/google/android/material/carousel/k$c;

    .line 19
    iget-boolean v2, v1, Lcom/google/android/material/carousel/k$c;->e:Z

    .line 21
    if-nez v2, :cond_0

    .line 23
    return-object v1

    .line 24
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    return-object v0
.end method

.method m()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/google/android/material/carousel/k$c;

    .line 20
    iget-boolean v2, v2, Lcom/google/android/material/carousel/k$c;->e:Z

    .line 22
    if-eqz v2, :cond_0

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/carousel/k;->c:Ljava/util/List;

    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 32
    move-result v0

    .line 33
    sub-int/2addr v0, v1

    .line 34
    return v0
.end method

.method n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/k;->b:I

    .line 3
    return v0
.end method
