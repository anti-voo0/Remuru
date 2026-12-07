.class public final Landroidx/compose/foundation/lazy/p;
.super Ljava/lang/Object;
.source "LazyListCacheWindowStrategy.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/k;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J7\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0008\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\u0014\u0010(\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010\u0016R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010\u0016R\u0014\u00101\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00080\u0010\u0016R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010\u0016R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010\u0016R\u0016\u00108\u001a\u0004\u0018\u0001068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u00107R\u0014\u0010:\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010\u0016\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/p;",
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
        "i",
        "k",
        "",
        "o",
        "(I)Ljava/lang/Object;",
        "g",
        "()I",
        "Landroidx/compose/foundation/lazy/i0;",
        "a",
        "Landroidx/compose/foundation/lazy/i0;",
        "q",
        "()Landroidx/compose/foundation/lazy/i0;",
        "t",
        "(Landroidx/compose/foundation/lazy/i0;)V",
        "layoutInfo",
        "Landroidx/compose/foundation/lazy/v0;",
        "b",
        "Landroidx/compose/foundation/lazy/v0;",
        "r",
        "()Landroidx/compose/foundation/lazy/v0;",
        "u",
        "(Landroidx/compose/foundation/lazy/v0;)V",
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


# static fields
.field public static final c:I = 0x8


# instance fields
.field public a:Landroidx/compose/foundation/lazy/i0;

.field public b:Landroidx/compose/foundation/lazy/v0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic p(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/lazy/t0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/p;->s(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/lazy/t0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final s(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/lazy/t0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/t0;->getIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/t0;->a()I

    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method


# virtual methods
.method public a()Landroidx/compose/ui/unit/e;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/compose/foundation/lazy/p0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    check-cast v0, Landroidx/compose/foundation/lazy/p0;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/p0;->z()Landroidx/compose/ui/unit/e;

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
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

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
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->r()Landroidx/compose/foundation/lazy/v0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/foundation/lazy/o;

    .line 7
    invoke-direct {v1, p2}, Landroidx/compose/foundation/lazy/o;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 10
    invoke-interface {v0, p1, v1}, Landroidx/compose/foundation/lazy/v0;->a(ILkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public e(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->m()I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/gestures/snapping/f;->d(Landroidx/compose/foundation/lazy/i0;)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->d()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->d()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public i(I)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public k(I)I
    .locals 0

    .prologue
    .line 1
    return p1
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public m()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/i0;->g()I

    .line 26
    move-result v1

    .line 27
    add-int/2addr v1, v0

    .line 28
    if-lez v1, :cond_0

    .line 30
    const/4 v1, 0x0

    .line 31
    :cond_0
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public n()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 18
    move-result v1

    .line 19
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->m()I

    .line 22
    move-result v0

    .line 23
    add-int/2addr v0, v1

    .line 24
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/i0;->h()I

    .line 31
    move-result v1

    .line 32
    add-int/2addr v1, v0

    .line 33
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->f()I

    .line 40
    move-result v0

    .line 41
    sub-int/2addr v1, v0

    .line 42
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 45
    move-result v0

    .line 46
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/p;->q()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 15
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->getKey()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final q()Landroidx/compose/foundation/lazy/i0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p;->a:Landroidx/compose/foundation/lazy/i0;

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

.method public final r()Landroidx/compose/foundation/lazy/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p;->b:Landroidx/compose/foundation/lazy/v0;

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

.method public final t(Landroidx/compose/foundation/lazy/i0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/p;->a:Landroidx/compose/foundation/lazy/i0;

    .line 3
    return-void
.end method

.method public final u(Landroidx/compose/foundation/lazy/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/p;->b:Landroidx/compose/foundation/lazy/v0;

    .line 3
    return-void
.end method
