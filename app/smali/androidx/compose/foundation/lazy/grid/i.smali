.class final Landroidx/compose/foundation/lazy/grid/i;
.super Ljava/lang/Object;
.source "LazyGridCacheWindowStrategy.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/k;


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n231#2,2:175\n35#2,5:177\n233#2:182\n35#2,5:183\n231#2,2:188\n35#2,5:190\n233#2:195\n1#3:196\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n*L\n132#1:175,2\n132#1:177,5\n132#1:182\n133#1:183,5\n145#1:188,2\n145#1:190,5\n145#1:195\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J7\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0008\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\u0014\u0010(\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010\u0016R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010\u0016R\u0014\u00101\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00080\u0010\u0016R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010\u0016R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010\u0016R\u0016\u00108\u001a\u0004\u0018\u0001068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u00107R\u0014\u0010:\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010\u0016R\u0015\u0010\u0005\u001a\u00020\u0004*\u00020;8F\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010=\u00a8\u0006>"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/i;",
        "Landroidx/compose/foundation/lazy/layout/k;",
        "<init>",
        "()V",
        "",
        "lineIndex",
        "Lkotlin/Function2;",
        "",
        "onItemPrefetched",
        "",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "c",
        "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;",
        "indexInVisibleLines",
        "e",
        "(I)I",
        "",
        "o",
        "(I)Ljava/lang/Object;",
        "i",
        "k",
        "g",
        "()I",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "a",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "q",
        "()Landroidx/compose/foundation/lazy/grid/o0;",
        "u",
        "(Landroidx/compose/foundation/lazy/grid/o0;)V",
        "layoutInfo",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "b",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "s",
        "()Landroidx/compose/foundation/lazy/grid/d1;",
        "v",
        "(Landroidx/compose/foundation/lazy/grid/d1;)V",
        "prefetchScope",
        "d",
        "totalItemsCount",
        "",
        "()Z",
        "hasVisibleItems",
        "m",
        "mainAxisExtraSpaceStart",
        "n",
        "mainAxisExtraSpaceEnd",
        "h",
        "firstVisibleLineIndex",
        "l",
        "lastVisibleLineIndex",
        "f",
        "mainAxisViewportSize",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "j",
        "visibleLineCount",
        "Landroidx/compose/foundation/lazy/grid/x;",
        "r",
        "(Landroidx/compose/foundation/lazy/grid/x;)I",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n231#2,2:175\n35#2,5:177\n233#2:182\n35#2,5:183\n231#2,2:188\n35#2,5:190\n233#2:195\n1#3:196\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n*L\n132#1:175,2\n132#1:177,5\n132#1:182\n133#1:183,5\n145#1:188,2\n145#1:190,5\n145#1:195\n*E\n"
    }
.end annotation


# instance fields
.field public a:Landroidx/compose/foundation/lazy/grid/o0;

.field public b:Landroidx/compose/foundation/lazy/grid/d1;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic p(Lkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/lazy/grid/b1;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/i;->t(Lkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/lazy/grid/b1;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final t(Lkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/lazy/grid/b1;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/b1;->c()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 7
    const/4 v2, 0x0

    .line 8
    move v4, v1

    .line 9
    move v3, v2

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 12
    invoke-interface {p2, v3}, Landroidx/compose/foundation/lazy/grid/b1;->a(I)I

    .line 15
    move-result v4

    .line 16
    new-array v5, v2, [I

    .line 18
    invoke-static {v4, v5}, Lkotlin/comparisons/ComparisonsKt;->T(I[I)I

    .line 21
    move-result v4

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-eq v4, v1, :cond_1

    .line 27
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
.end method


# virtual methods
.method public a()Landroidx/compose/ui/unit/e;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->q()Landroidx/compose/ui/unit/e;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_1
    return-object v2
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Collection;

    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 17
    return v0
.end method

.method public c(ILkotlin/jvm/functions/Function2;)Ljava/util/List;
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/t1$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->s()Landroidx/compose/foundation/lazy/grid/d1;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/foundation/lazy/grid/h;

    .line 7
    invoke-direct {v1, p2, p1}, Landroidx/compose/foundation/lazy/grid/h;-><init>(Lkotlin/jvm/functions/Function2;I)V

    .line 10
    invoke-interface {v0, p1, v1}, Landroidx/compose/foundation/lazy/grid/d1;->a(ILkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public e(I)I
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->h()I

    .line 4
    move-result v0

    .line 5
    add-int/2addr p1, v0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Ljava/util/Collection;

    .line 26
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x0

    .line 31
    move v4, v3

    .line 32
    :goto_0
    if-ge v4, v2, :cond_1

    .line 34
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v5

    .line 38
    move-object v6, v5

    .line 39
    check-cast v6, Landroidx/compose/foundation/lazy/grid/x;

    .line 41
    invoke-virtual {p0, v6}, Landroidx/compose/foundation/lazy/grid/i;->r(Landroidx/compose/foundation/lazy/grid/x;)I

    .line 44
    move-result v6

    .line 45
    if-ne v6, p1, :cond_0

    .line 47
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 56
    move-result p1

    .line 57
    move v0, v3

    .line 58
    :goto_1
    if-ge v3, p1, :cond_2

    .line 60
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Landroidx/compose/foundation/lazy/grid/x;

    .line 66
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 73
    move-result-object v4

    .line 74
    invoke-static {v2, v4}, Landroidx/compose/foundation/gestures/snapping/e;->f(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 77
    move-result v2

    .line 78
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 81
    move-result v0

    .line 82
    add-int/lit8 v3, v3, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->c(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public g()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const/4 v1, -0x1

    .line 14
    if-nez v0, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->d()I

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_2

    .line 23
    return v1

    .line 24
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->t()Lkotlin/jvm/functions/Function1;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->d()I

    .line 31
    move-result v1

    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Number;

    .line 44
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 47
    move-result v0

    .line 48
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/grid/x;

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/lazy/grid/i;->r(Landroidx/compose/foundation/lazy/grid/x;)I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public i(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->h()I

    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public j()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->l()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->h()I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 12
    return v0
.end method

.method public k(I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const/4 v1, -0x1

    .line 14
    if-nez v0, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->u()Lkotlin/jvm/functions/Function1;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object p1

    .line 25
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/util/List;

    .line 31
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    return v1

    .line 38
    :cond_2
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lkotlin/Pair;

    .line 44
    invoke-virtual {v0}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Number;

    .line 50
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 53
    move-result v0

    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    move-result p1

    .line 58
    add-int/2addr p1, v0

    .line 59
    add-int/lit8 p1, p1, -0x1

    .line 61
    return p1
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/grid/x;

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/lazy/grid/i;->r(Landroidx/compose/foundation/lazy/grid/x;)I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public m()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/grid/x;

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/grid/o0;->g()I

    .line 34
    move-result v1

    .line 35
    add-int/2addr v1, v0

    .line 36
    if-lez v1, :cond_0

    .line 38
    const/4 v1, 0x0

    .line 39
    :cond_0
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 42
    move-result v0

    .line 43
    return v0
.end method

.method public n()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/grid/x;

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 34
    move-result-object v2

    .line 35
    invoke-static {v0, v2}, Landroidx/compose/foundation/gestures/snapping/e;->f(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 38
    move-result v0

    .line 39
    add-int/2addr v0, v1

    .line 40
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/grid/o0;->h()I

    .line 47
    move-result v1

    .line 48
    add-int/2addr v1, v0

    .line 49
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->f()I

    .line 56
    move-result v0

    .line 57
    sub-int/2addr v1, v0

    .line 58
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 61
    move-result v0

    .line 62
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->h()I

    .line 4
    move-result v0

    .line 5
    add-int/2addr p1, v0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Ljava/util/Collection;

    .line 26
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_0
    if-ge v3, v2, :cond_1

    .line 33
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v4

    .line 37
    move-object v5, v4

    .line 38
    check-cast v5, Landroidx/compose/foundation/lazy/grid/x;

    .line 40
    invoke-virtual {p0, v5}, Landroidx/compose/foundation/lazy/grid/i;->r(Landroidx/compose/foundation/lazy/grid/x;)I

    .line 43
    move-result v5

    .line 44
    if-ne v5, p1, :cond_0

    .line 46
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroidx/compose/foundation/lazy/grid/x;

    .line 58
    if-eqz p1, :cond_2

    .line 60
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/x;->getKey()Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 66
    return-object p1

    .line 67
    :cond_2
    sget-object p1, Landroidx/compose/foundation/lazy/layout/l;->c:Landroidx/compose/foundation/lazy/layout/l$a;

    .line 69
    return-object p1
.end method

.method public final q()Landroidx/compose/foundation/lazy/grid/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/i;->a:Landroidx/compose/foundation/lazy/grid/o0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "layoutInfo"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final r(Landroidx/compose/foundation/lazy/grid/x;)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/grid/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i;->q()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Landroidx/compose/foundation/lazy/grid/y;->a(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final s()Landroidx/compose/foundation/lazy/grid/d1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/i;->b:Landroidx/compose/foundation/lazy/grid/d1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "prefetchScope"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final u(Landroidx/compose/foundation/lazy/grid/o0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/i;->a:Landroidx/compose/foundation/lazy/grid/o0;

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/foundation/lazy/grid/d1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/grid/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/i;->b:Landroidx/compose/foundation/lazy/grid/d1;

    .line 3
    return-void
.end method
