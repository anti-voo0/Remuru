.class public Landroidx/camera/core/internal/k;
.super Ljava/lang/Object;
.source "SupportedOutputSizesSorter.java"


# static fields
.field private static final f:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/camera/core/impl/h0;

.field private final b:I

.field private final c:I

.field private final d:Landroid/util/Rational;

.field private final e:Landroidx/camera/core/internal/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SupportedOutputSizesCollector"

    sput-object v0, Landroidx/camera/core/internal/k;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/impl/h0;Landroid/util/Size;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Size;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/internal/k;->a:Landroidx/camera/core/impl/h0;

    .line 6
    invoke-interface {p1}, Landroidx/camera/core/v;->t()I

    .line 9
    move-result v0

    .line 10
    iput v0, p0, Landroidx/camera/core/internal/k;->b:I

    .line 12
    invoke-interface {p1}, Landroidx/camera/core/v;->l()I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/camera/core/internal/k;->c:I

    .line 18
    if-eqz p2, :cond_0

    .line 20
    invoke-direct {p0, p2}, Landroidx/camera/core/internal/k;->h(Landroid/util/Size;)Landroid/util/Rational;

    .line 23
    move-result-object p2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0, p1}, Landroidx/camera/core/internal/k;->i(Landroidx/camera/core/impl/h0;)Landroid/util/Rational;

    .line 28
    move-result-object p2

    .line 29
    :goto_0
    iput-object p2, p0, Landroidx/camera/core/internal/k;->d:Landroid/util/Rational;

    .line 31
    new-instance v0, Landroidx/camera/core/internal/l;

    .line 33
    invoke-direct {v0, p1, p2}, Landroidx/camera/core/internal/l;-><init>(Landroidx/camera/core/impl/h0;Landroid/util/Rational;)V

    .line 36
    iput-object v0, p0, Landroidx/camera/core/internal/k;->e:Landroidx/camera/core/internal/l;

    .line 38
    return-void
.end method

.method private static a(Ljava/util/List;Landroidx/camera/core/resolutionselector/a;Landroid/util/Rational;)Ljava/util/LinkedHashMap;
    .locals 0
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/resolutionselector/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroidx/camera/core/resolutionselector/a;",
            "Landroid/util/Rational;",
            ")",
            "Ljava/util/LinkedHashMap<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/core/internal/k;->o(Ljava/util/List;)Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/camera/core/internal/k;->b(Ljava/util/Map;Landroidx/camera/core/resolutionselector/a;Landroid/util/Rational;)Ljava/util/LinkedHashMap;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static b(Ljava/util/Map;Landroidx/camera/core/resolutionselector/a;Landroid/util/Rational;)Ljava/util/LinkedHashMap;
    .locals 7
    .param p0    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/resolutionselector/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;",
            "Landroidx/camera/core/resolutionselector/a;",
            "Landroid/util/Rational;",
            ")",
            "Ljava/util/LinkedHashMap<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_1

    .line 5
    invoke-virtual {p2}, Landroid/util/Rational;->getNumerator()I

    .line 8
    move-result v2

    .line 9
    invoke-virtual {p2}, Landroid/util/Rational;->getDenominator()I

    .line 12
    move-result v3

    .line 13
    if-lt v2, v3, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v0

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/camera/core/resolutionselector/a;->b()I

    .line 20
    move-result v2

    .line 21
    invoke-static {v2, v1}, Landroidx/camera/core/internal/k;->n(IZ)Landroid/util/Rational;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1}, Landroidx/camera/core/resolutionselector/a;->a()I

    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_3

    .line 31
    invoke-virtual {p1}, Landroidx/camera/core/resolutionselector/a;->b()I

    .line 34
    move-result p1

    .line 35
    invoke-static {p1, v1}, Landroidx/camera/core/internal/k;->n(IZ)Landroid/util/Rational;

    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 41
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 44
    move-result-object v3

    .line 45
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 48
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 51
    move-result v3

    .line 52
    move v4, v0

    .line 53
    :cond_2
    :goto_1
    if-ge v4, v3, :cond_3

    .line 55
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v5

    .line 59
    add-int/lit8 v4, v4, 0x1

    .line 61
    check-cast v5, Landroid/util/Rational;

    .line 63
    invoke-virtual {v5, p1}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v6

    .line 67
    if-nez v6, :cond_2

    .line 69
    invoke-interface {p0, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    new-instance p1, Ljava/util/ArrayList;

    .line 75
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 78
    move-result-object v1

    .line 79
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 82
    new-instance v1, Landroidx/camera/core/impl/utils/b$a;

    .line 84
    invoke-direct {v1, v2, p2}, Landroidx/camera/core/impl/utils/b$a;-><init>(Landroid/util/Rational;Landroid/util/Rational;)V

    .line 87
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 90
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 92
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 95
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 98
    move-result v1

    .line 99
    :goto_2
    if-ge v0, v1, :cond_4

    .line 101
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    move-result-object v2

    .line 105
    add-int/lit8 v0, v0, 0x1

    .line 107
    check-cast v2, Landroid/util/Rational;

    .line 109
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Ljava/util/List;

    .line 115
    invoke-virtual {p2, v2, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    return-object p2
.end method

.method private c(Ljava/util/List;Landroidx/camera/core/resolutionselector/c;I)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/resolutionselector/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroidx/camera/core/resolutionselector/c;",
            "I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/camera/core/resolutionselector/c;->a()I

    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 8
    new-instance p2, Ljava/util/ArrayList;

    .line 10
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 16
    iget-object p1, p0, Landroidx/camera/core/internal/k;->a:Landroidx/camera/core/impl/h0;

    .line 18
    invoke-interface {p1, p3}, Landroidx/camera/core/impl/h0;->x(I)Ljava/util/List;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 25
    new-instance p1, Landroidx/camera/core/impl/utils/g;

    .line 27
    invoke-direct {p1, v0}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 30
    invoke-static {p2, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 33
    return-object p2

    .line 34
    :cond_0
    return-object p1
.end method

.method private static d(Ljava/util/LinkedHashMap;Landroid/util/Size;)V
    .locals 6
    .param p0    # Ljava/util/LinkedHashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedHashMap<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;",
            "Landroid/util/Size;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/util/Rational;

    .line 25
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/util/List;

    .line 31
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object v3

    .line 40
    :cond_0
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 46
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Landroid/util/Size;

    .line 52
    invoke-static {v4}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 55
    move-result v5

    .line 56
    if-gt v5, p1, :cond_0

    .line 58
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 65
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    return-void
.end method

.method private static e(Ljava/util/List;Landroidx/camera/core/resolutionselector/b;III)Ljava/util/List;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/resolutionselector/b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroidx/camera/core/resolutionselector/b;",
            "III)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-static {p2}, Landroidx/camera/core/impl/utils/e;->c(I)I

    .line 7
    move-result p2

    .line 8
    const/4 v0, 0x1

    .line 9
    if-ne p4, v0, :cond_1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {p2, p3, v0}, Landroidx/camera/core/impl/utils/e;->b(IIZ)I

    .line 16
    move-result p2

    .line 17
    new-instance p3, Ljava/util/ArrayList;

    .line 19
    invoke-direct {p3, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    invoke-interface {p1, p3, p2}, Landroidx/camera/core/resolutionselector/b;->a(Ljava/util/List;I)Ljava/util/List;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p0, p1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_2

    .line 32
    return-object p1

    .line 33
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    const-string p1, "The returned sizes list of the resolution filter must be a subset of the provided sizes list."

    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p0
.end method

.method private static f(Ljava/util/LinkedHashMap;Landroidx/camera/core/resolutionselector/d;)V
    .locals 2
    .param p0    # Ljava/util/LinkedHashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/resolutionselector/d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedHashMap<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;",
            "Landroidx/camera/core/resolutionselector/d;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroid/util/Rational;

    .line 24
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/List;

    .line 30
    invoke-static {v1, p1}, Landroidx/camera/core/internal/k;->g(Ljava/util/List;Landroidx/camera/core/resolutionselector/d;)V

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method

.method private static g(Ljava/util/List;Landroidx/camera/core/resolutionselector/d;)V
    .locals 4
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/camera/core/resolutionselector/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroidx/camera/core/resolutionselector/d;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/camera/core/resolutionselector/d;->b()I

    .line 11
    move-result v0

    .line 12
    sget-object v1, Landroidx/camera/core/resolutionselector/d;->c:Landroidx/camera/core/resolutionselector/d;

    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p1}, Landroidx/camera/core/resolutionselector/d;->a()Landroid/util/Size;

    .line 24
    move-result-object p1

    .line 25
    if-eqz v0, :cond_6

    .line 27
    const/4 v1, 0x1

    .line 28
    if-eq v0, v1, :cond_5

    .line 30
    const/4 v2, 0x2

    .line 31
    const/4 v3, 0x0

    .line 32
    if-eq v0, v2, :cond_4

    .line 34
    const/4 v2, 0x3

    .line 35
    if-eq v0, v2, :cond_3

    .line 37
    const/4 v1, 0x4

    .line 38
    if-eq v0, v1, :cond_2

    .line 40
    :goto_0
    return-void

    .line 41
    :cond_2
    invoke-static {p0, p1, v3}, Landroidx/camera/core/internal/k;->r(Ljava/util/List;Landroid/util/Size;Z)V

    .line 44
    return-void

    .line 45
    :cond_3
    invoke-static {p0, p1, v1}, Landroidx/camera/core/internal/k;->r(Ljava/util/List;Landroid/util/Size;Z)V

    .line 48
    return-void

    .line 49
    :cond_4
    invoke-static {p0, p1, v3}, Landroidx/camera/core/internal/k;->q(Ljava/util/List;Landroid/util/Size;Z)V

    .line 52
    return-void

    .line 53
    :cond_5
    invoke-static {p0, p1, v1}, Landroidx/camera/core/internal/k;->q(Ljava/util/List;Landroid/util/Size;Z)V

    .line 56
    return-void

    .line 57
    :cond_6
    invoke-static {p0, p1}, Landroidx/camera/core/internal/k;->s(Ljava/util/List;Landroid/util/Size;)V

    .line 60
    return-void
.end method

.method private h(Landroid/util/Size;)Landroid/util/Rational;
    .locals 2
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/Rational;

    .line 3
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 10
    move-result p1

    .line 11
    invoke-direct {v0, v1, p1}, Landroid/util/Rational;-><init>(II)V

    .line 14
    return-object v0
.end method

.method private i(Landroidx/camera/core/impl/h0;)Landroid/util/Rational;
    .locals 2
    .param p1    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x100

    .line 3
    invoke-interface {p1, v0}, Landroidx/camera/core/impl/h0;->B(I)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance v0, Landroidx/camera/core/impl/utils/g;

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 21
    invoke-static {p1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/util/Size;

    .line 27
    new-instance v0, Landroid/util/Rational;

    .line 29
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 32
    move-result v1

    .line 33
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 36
    move-result p1

    .line 37
    invoke-direct {v0, v1, p1}, Landroid/util/Rational;-><init>(II)V

    .line 40
    return-object v0
.end method

.method private j(Ljava/util/List;I)Ljava/util/List;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "[",
            "Landroid/util/Size;",
            ">;>;I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/internal/k;->l(Ljava/util/List;I)Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/camera/core/internal/k;->a:Landroidx/camera/core/impl/h0;

    .line 9
    invoke-interface {p1, p2}, Landroidx/camera/core/impl/h0;->B(I)Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    new-instance p1, Landroidx/camera/core/impl/utils/g;

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {p1, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 24
    invoke-static {v0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    const-string v1, "The retrieved supported resolutions from camera info internal is empty. Format is "

    .line 37
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    const-string p2, "."

    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    const-string p2, "SupportedOutputSizesCollector"

    .line 54
    invoke-static {p2, p1}, Landroidx/camera/core/j2;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    :cond_1
    return-object v0
.end method

.method static k(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Rational;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    sget-object v1, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    sget-object v1, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object p0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_3

    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroid/util/Size;

    .line 32
    new-instance v2, Landroid/util/Rational;

    .line 34
    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    .line 37
    move-result v3

    .line 38
    invoke-virtual {v1}, Landroid/util/Size;->getHeight()I

    .line 41
    move-result v4

    .line 42
    invoke-direct {v2, v3, v4}, Landroid/util/Rational;-><init>(II)V

    .line 45
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_0

    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    move-result v3

    .line 55
    const/4 v4, 0x0

    .line 56
    :cond_1
    if-ge v4, v3, :cond_2

    .line 58
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v5

    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 64
    check-cast v5, Landroid/util/Rational;

    .line 66
    sget-object v6, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 68
    invoke-static {v1, v5, v6}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    return-object v0
.end method

.method private l(Ljava/util/List;I)Ljava/util/List;
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "[",
            "Landroid/util/Size;",
            ">;>;I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    move-result-object p1

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/util/Pair;

    .line 20
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 22
    check-cast v2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v2

    .line 28
    if-ne v2, p2, :cond_0

    .line 30
    iget-object p1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 32
    check-cast p1, [Landroid/util/Size;

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object p1, v0

    .line 36
    :goto_0
    if-nez p1, :cond_2

    .line 38
    return-object v0

    .line 39
    :cond_2
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method static n(IZ)Landroid/util/Rational;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eq p0, v0, :cond_4

    .line 5
    if-eqz p0, :cond_2

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    const-string v0, "Undefined target aspect ratio: "

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    const-string p1, "SupportedOutputSizesCollector"

    .line 26
    invoke-static {p1, p0}, Landroidx/camera/core/j2;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    return-object v1

    .line 30
    :cond_0
    if-eqz p1, :cond_1

    .line 32
    sget-object p0, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 34
    return-object p0

    .line 35
    :cond_1
    sget-object p0, Landroidx/camera/core/impl/utils/b;->d:Landroid/util/Rational;

    .line 37
    return-object p0

    .line 38
    :cond_2
    if-eqz p1, :cond_3

    .line 40
    sget-object p0, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 42
    return-object p0

    .line 43
    :cond_3
    sget-object p0, Landroidx/camera/core/impl/utils/b;->b:Landroid/util/Rational;

    .line 45
    return-object p0

    .line 46
    :cond_4
    return-object v1
.end method

.method static o(Ljava/util/List;)Ljava/util/Map;
    .locals 6
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/Map<",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    invoke-static {p0}, Landroidx/camera/core/internal/k;->k(Ljava/util/List;)Ljava/util/List;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v2, :cond_0

    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 25
    check-cast v4, Landroid/util/Rational;

    .line 27
    new-instance v5, Ljava/util/ArrayList;

    .line 29
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 32
    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object p0

    .line 40
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/util/Size;

    .line 52
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v2

    .line 60
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_1

    .line 66
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Landroid/util/Rational;

    .line 72
    sget-object v4, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 74
    invoke-static {v1, v3, v4}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_2

    .line 80
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Ljava/util/List;

    .line 86
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    return-object v0
.end method

.method public static p(Landroidx/camera/core/resolutionselector/c;Ljava/util/List;Landroid/util/Size;ILandroid/util/Rational;II)Ljava/util/List;
    .locals 2
    .param p0    # Landroidx/camera/core/resolutionselector/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Size;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/resolutionselector/c;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            "I",
            "Landroid/util/Rational;",
            "II)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/resolutionselector/c;->b()Landroidx/camera/core/resolutionselector/a;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0, p4}, Landroidx/camera/core/internal/k;->a(Ljava/util/List;Landroidx/camera/core/resolutionselector/a;Landroid/util/Rational;)Ljava/util/LinkedHashMap;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-static {p1, p2}, Landroidx/camera/core/internal/k;->d(Ljava/util/LinkedHashMap;Landroid/util/Size;)V

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/resolutionselector/c;->d()Landroidx/camera/core/resolutionselector/d;

    .line 17
    move-result-object p2

    .line 18
    invoke-static {p1, p2}, Landroidx/camera/core/internal/k;->f(Ljava/util/LinkedHashMap;Landroidx/camera/core/resolutionselector/d;)V

    .line 21
    new-instance p2, Ljava/util/ArrayList;

    .line 23
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    move-result p4

    .line 38
    if-eqz p4, :cond_3

    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    move-result-object p4

    .line 44
    check-cast p4, Ljava/util/List;

    .line 46
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    move-result-object p4

    .line 50
    :cond_2
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 56
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/util/Size;

    .line 62
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 68
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-virtual {p0}, Landroidx/camera/core/resolutionselector/c;->c()Landroidx/camera/core/resolutionselector/b;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {p2, p0, p3, p5, p6}, Landroidx/camera/core/internal/k;->e(Ljava/util/List;Landroidx/camera/core/resolutionselector/b;III)Ljava/util/List;

    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method static q(Ljava/util/List;Landroid/util/Size;Z)V
    .locals 5
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 9
    move-result v1

    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 12
    :goto_0
    if-ltz v1, :cond_1

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/util/Size;

    .line 20
    invoke-virtual {v2}, Landroid/util/Size;->getWidth()I

    .line 23
    move-result v3

    .line 24
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 27
    move-result v4

    .line 28
    if-lt v3, v4, :cond_0

    .line 30
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 33
    move-result v3

    .line 34
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 37
    move-result v4

    .line 38
    if-ge v3, v4, :cond_1

    .line 40
    :cond_0
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v0, v3, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 44
    add-int/lit8 v1, v1, -0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-interface {p0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 50
    invoke-static {p0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 53
    if-eqz p2, :cond_2

    .line 55
    invoke-interface {p0, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 58
    :cond_2
    return-void
.end method

.method private static r(Ljava/util/List;Landroid/util/Size;Z)V
    .locals 6
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_1

    .line 14
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroid/util/Size;

    .line 20
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 23
    move-result v4

    .line 24
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 27
    move-result v5

    .line 28
    if-gt v4, v5, :cond_0

    .line 30
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 33
    move-result v4

    .line 34
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 37
    move-result v5

    .line 38
    if-le v4, v5, :cond_1

    .line 40
    :cond_0
    invoke-virtual {v0, v1, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-interface {p0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 49
    if-eqz p2, :cond_2

    .line 51
    invoke-interface {p0, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 54
    :cond_2
    return-void
.end method

.method private static s(Ljava/util/List;Landroid/util/Size;)V
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public m(Landroidx/camera/core/impl/s3;)Ljava/util/List;
    .locals 12
    .param p1    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroidx/camera/core/impl/u1;

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u1;->C(Ljava/util/List;)Ljava/util/List;

    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    return-object v2

    .line 12
    :cond_0
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u1;->a0(Landroidx/camera/core/resolutionselector/c;)Landroidx/camera/core/resolutionselector/c;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u1;->m(Ljava/util/List;)Ljava/util/List;

    .line 19
    move-result-object v3

    .line 20
    invoke-interface {p1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 23
    move-result v4

    .line 24
    invoke-direct {p0, v3, v4}, Landroidx/camera/core/internal/k;->j(Ljava/util/List;I)Ljava/util/List;

    .line 27
    move-result-object v3

    .line 28
    if-nez v2, :cond_1

    .line 30
    iget-object v0, p0, Landroidx/camera/core/internal/k;->e:Landroidx/camera/core/internal/l;

    .line 32
    invoke-virtual {v0, v3, p1}, Landroidx/camera/core/internal/l;->f(Ljava/util/List;Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_1
    move-object v4, p1

    .line 38
    check-cast v4, Landroidx/camera/core/impl/u1;

    .line 40
    invoke-interface {v4, v1}, Landroidx/camera/core/impl/u1;->k(Landroid/util/Size;)Landroid/util/Size;

    .line 43
    move-result-object v7

    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u1;->z(I)I

    .line 48
    move-result v8

    .line 49
    invoke-interface {p1, v1}, Landroidx/camera/core/impl/s3;->M(Z)Z

    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_2

    .line 55
    invoke-interface {p1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 58
    move-result p1

    .line 59
    invoke-direct {p0, v3, v2, p1}, Landroidx/camera/core/internal/k;->c(Ljava/util/List;Landroidx/camera/core/resolutionselector/c;I)Ljava/util/List;

    .line 62
    move-result-object v3

    .line 63
    :cond_2
    move-object v6, v3

    .line 64
    invoke-interface {v0}, Landroidx/camera/core/impl/u1;->S()Landroidx/camera/core/resolutionselector/c;

    .line 67
    move-result-object v5

    .line 68
    iget-object v9, p0, Landroidx/camera/core/internal/k;->d:Landroid/util/Rational;

    .line 70
    iget v10, p0, Landroidx/camera/core/internal/k;->b:I

    .line 72
    iget v11, p0, Landroidx/camera/core/internal/k;->c:I

    .line 74
    invoke-static/range {v5 .. v11}, Landroidx/camera/core/internal/k;->p(Landroidx/camera/core/resolutionselector/c;Ljava/util/List;Landroid/util/Size;ILandroid/util/Rational;II)Ljava/util/List;

    .line 77
    move-result-object p1

    .line 78
    return-object p1
.end method
