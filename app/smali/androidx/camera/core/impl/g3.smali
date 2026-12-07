.class public final Landroidx/camera/core/impl/g3;
.super Ljava/lang/Object;
.source "SurfaceCombination.java"


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 11
    return-void
.end method

.method private static b(Ljava/util/List;I[II)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[I>;I[II)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    if-lt p3, v0, :cond_0

    .line 4
    invoke-virtual {p2}, [I->clone()Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [I

    .line 10
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    move v1, v0

    .line 16
    :goto_0
    if-ge v1, p1, :cond_3

    .line 18
    move v2, v0

    .line 19
    :goto_1
    if-ge v2, p3, :cond_2

    .line 21
    aget v3, p2, v2

    .line 23
    if-ne v1, v3, :cond_1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    aput v1, p2, p3

    .line 31
    add-int/lit8 v2, p3, 0x1

    .line 33
    invoke-static {p0, p1, p2, v2}, Landroidx/camera/core/impl/g3;->b(Ljava/util/List;I[II)V

    .line 36
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    return-void
.end method

.method private c(I)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "[I>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-array v1, p1, [I

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {v0, p1, v1, v2}, Landroidx/camera/core/impl/g3;->b(Ljava/util/List;I[II)V

    .line 12
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/camera/core/impl/h3;)Z
    .locals 1
    .param p1    # Landroidx/camera/core/impl/h3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Ljava/util/List;)Ljava/util/List;
    .locals 12
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 19
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eq v0, v1, :cond_1

    .line 26
    return-object v2

    .line 27
    :cond_1
    iget-object v0, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 32
    move-result v0

    .line 33
    invoke-direct {p0, v0}, Landroidx/camera/core/impl/g3;->c(I)Ljava/util/List;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    move-result v1

    .line 41
    new-array v1, v1, [Landroidx/camera/core/impl/h3;

    .line 43
    check-cast v0, Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result v3

    .line 49
    const/4 v4, 0x0

    .line 50
    move v5, v4

    .line 51
    :cond_2
    if-ge v5, v3, :cond_6

    .line 53
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v6

    .line 57
    add-int/lit8 v5, v5, 0x1

    .line 59
    check-cast v6, [I

    .line 61
    const/4 v7, 0x1

    .line 62
    move v8, v4

    .line 63
    move v9, v7

    .line 64
    :goto_0
    iget-object v10, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 66
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 69
    move-result v10

    .line 70
    if-ge v8, v10, :cond_5

    .line 72
    aget v10, v6, v8

    .line 74
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 77
    move-result v11

    .line 78
    if-ge v10, v11, :cond_4

    .line 80
    iget-object v10, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 82
    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v10

    .line 86
    check-cast v10, Landroidx/camera/core/impl/h3;

    .line 88
    aget v11, v6, v8

    .line 90
    invoke-interface {p1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v11

    .line 94
    check-cast v11, Landroidx/camera/core/impl/h3;

    .line 96
    invoke-virtual {v10, v11}, Landroidx/camera/core/impl/h3;->g(Landroidx/camera/core/impl/h3;)Z

    .line 99
    move-result v10

    .line 100
    and-int/2addr v9, v10

    .line 101
    if-nez v9, :cond_3

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    aget v10, v6, v8

    .line 106
    iget-object v11, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 108
    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    move-result-object v11

    .line 112
    check-cast v11, Landroidx/camera/core/impl/h3;

    .line 114
    aput-object v11, v1, v10

    .line 116
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 118
    goto :goto_0

    .line 119
    :cond_5
    :goto_1
    if-eqz v9, :cond_2

    .line 121
    move v4, v7

    .line 122
    :cond_6
    if-eqz v4, :cond_7

    .line 124
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :cond_7
    return-object v2
.end method

.method public e()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public f(Landroidx/camera/core/impl/h3;)Z
    .locals 1
    .param p1    # Landroidx/camera/core/impl/h3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/g3;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
