.class public final Landroidx/graphics/shapes/a0;
.super Ljava/lang/Object;
.source "Shapes.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a#\u0010\u000c\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/graphics/shapes/x;",
        "Landroid/graphics/Matrix;",
        "matrix",
        "g",
        "(Landroidx/graphics/shapes/x;Landroid/graphics/Matrix;)Landroidx/graphics/shapes/x;",
        "Landroid/graphics/Path;",
        "path",
        "d",
        "(Landroidx/graphics/shapes/x;Landroid/graphics/Path;)Landroid/graphics/Path;",
        "Landroidx/graphics/shapes/n;",
        "",
        "progress",
        "b",
        "(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;)Landroid/graphics/Path;",
        "",
        "Landroidx/graphics/shapes/d;",
        "cubics",
        "",
        "a",
        "(Landroid/graphics/Path;Ljava/util/List;)V",
        "graphics-shapes_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final a(Landroid/graphics/Path;Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Path;",
            "Ljava/util/List<",
            "+",
            "Landroidx/graphics/shapes/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/graphics/Path;->rewind()V

    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v3, v0, :cond_1

    .line 13
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Landroidx/graphics/shapes/d;

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->f()F

    .line 24
    move-result v1

    .line 25
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->g()F

    .line 28
    move-result v5

    .line 29
    invoke-virtual {p0, v1, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 32
    move v1, v2

    .line 33
    :cond_0
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->j()F

    .line 36
    move-result v6

    .line 37
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->k()F

    .line 40
    move-result v7

    .line 41
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->l()F

    .line 44
    move-result v8

    .line 45
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->m()F

    .line 48
    move-result v9

    .line 49
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->h()F

    .line 52
    move-result v10

    .line 53
    invoke-virtual {v4}, Landroidx/graphics/shapes/d;->i()F

    .line 56
    move-result v11

    .line 57
    move-object v5, p0

    .line 58
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    move-object v5, p0

    .line 65
    invoke-virtual {v5}, Landroid/graphics/Path;->close()V

    .line 68
    return-void
.end method

.method public static final b(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;)Landroid/graphics/Path;
    .locals 1
    .param p0    # Landroidx/graphics/shapes/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "path"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Landroidx/graphics/shapes/n;->a(F)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p2, p0}, Landroidx/graphics/shapes/a0;->a(Landroid/graphics/Path;Ljava/util/List;)V

    .line 18
    return-object p2
.end method

.method public static final c(Landroidx/graphics/shapes/x;)Landroid/graphics/Path;
    .locals 2
    .param p0    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {p0, v0, v1, v0}, Landroidx/graphics/shapes/a0;->f(Landroidx/graphics/shapes/x;Landroid/graphics/Path;ILjava/lang/Object;)Landroid/graphics/Path;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final d(Landroidx/graphics/shapes/x;Landroid/graphics/Path;)Landroid/graphics/Path;
    .locals 1
    .param p0    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Path;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "path"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Landroidx/graphics/shapes/x;->i()Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p1, p0}, Landroidx/graphics/shapes/a0;->a(Landroid/graphics/Path;Ljava/util/List;)V

    .line 18
    return-object p1
.end method

.method public static synthetic e(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;ILjava/lang/Object;)Landroid/graphics/Path;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    new-instance p2, Landroid/graphics/Path;

    .line 7
    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    .line 10
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/graphics/shapes/a0;->b(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;)Landroid/graphics/Path;

    .line 13
    return-object p2
.end method

.method public static synthetic f(Landroidx/graphics/shapes/x;Landroid/graphics/Path;ILjava/lang/Object;)Landroid/graphics/Path;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    new-instance p1, Landroid/graphics/Path;

    .line 7
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 10
    :cond_0
    invoke-static {p0, p1}, Landroidx/graphics/shapes/a0;->d(Landroidx/graphics/shapes/x;Landroid/graphics/Path;)Landroid/graphics/Path;

    .line 13
    return-object p1
.end method

.method public static final g(Landroidx/graphics/shapes/x;Landroid/graphics/Matrix;)Landroidx/graphics/shapes/x;
    .locals 2
    .param p0    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "matrix"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [F

    .line 14
    new-instance v1, Landroidx/graphics/shapes/a0$a;

    .line 16
    invoke-direct {v1, v0, p1}, Landroidx/graphics/shapes/a0$a;-><init>([FLandroid/graphics/Matrix;)V

    .line 19
    invoke-virtual {p0, v1}, Landroidx/graphics/shapes/x;->l(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/x;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
