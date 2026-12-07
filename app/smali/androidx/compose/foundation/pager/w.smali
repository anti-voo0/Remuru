.class final Landroidx/compose/foundation/pager/w;
.super Ljava/lang/Object;
.source "PagerCacheWindowLogic.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/k;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0000\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J7\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\r\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R\u0014\u0010-\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010\u0018R\u0014\u00100\u001a\u00020.8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010/R\u0014\u00102\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u0010\u0018R\u0014\u00104\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u0010\u0018R\u0014\u00106\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u0010\u0018R\u0014\u00108\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u0010\u0018R\u0014\u0010:\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010\u0018R\u0016\u0010=\u001a\u0004\u0018\u00010;8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010<R\u0014\u0010?\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010\u0018\u00a8\u0006@"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/w;",
        "Landroidx/compose/foundation/lazy/layout/k;",
        "Lkotlin/Function0;",
        "",
        "itemCount",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;)V",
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
        "",
        "o",
        "(I)Ljava/lang/Object;",
        "k",
        "g",
        "()I",
        "a",
        "Lkotlin/jvm/functions/Function0;",
        "q",
        "()Lkotlin/jvm/functions/Function0;",
        "Landroidx/compose/foundation/pager/z0;",
        "b",
        "Landroidx/compose/foundation/pager/z0;",
        "r",
        "()Landroidx/compose/foundation/pager/z0;",
        "u",
        "(Landroidx/compose/foundation/pager/z0;)V",
        "layoutInfo",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "s",
        "()Landroidx/compose/foundation/lazy/layout/t1;",
        "v",
        "(Landroidx/compose/foundation/lazy/layout/t1;)V",
        "state",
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


# instance fields
.field private final a:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public b:Landroidx/compose/foundation/pager/z0;

.field public c:Landroidx/compose/foundation/lazy/layout/t1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/w;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    return-void
.end method

.method public static synthetic p(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/pager/w;->t(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final t(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/layout/t1$c;->getIndex()I

    .line 4
    move-result p2

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, p2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method


# virtual methods
.method public a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->o()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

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
    .locals 7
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
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->k()J

    .line 8
    move-result-wide v3

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->s()Landroidx/compose/foundation/lazy/layout/t1;

    .line 12
    move-result-object v1

    .line 13
    new-instance v6, Landroidx/compose/foundation/pager/v;

    .line 15
    invoke-direct {v6, p2, p0}, Landroidx/compose/foundation/pager/v;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;)V

    .line 18
    const/4 v5, 0x1

    .line 19
    move v2, p1

    .line 20
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/foundation/lazy/layout/t1;->o(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/w;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public e(I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/pager/m0;->b(Landroidx/compose/foundation/pager/l0;)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, -0x1

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->d()I

    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 23
    return v0
.end method

.method public h()I
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, -0x1

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/foundation/pager/n;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 34
    move-result v0

    .line 35
    int-to-long v0, v0

    .line 36
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/z0;->Z()I

    .line 43
    move-result v2

    .line 44
    int-to-long v2, v2

    .line 45
    sub-long/2addr v0, v2

    .line 46
    const-wide/16 v2, 0x0

    .line 48
    cmp-long v4, v0, v2

    .line 50
    if-gez v4, :cond_1

    .line 52
    move-wide v0, v2

    .line 53
    :cond_1
    long-to-int v0, v0

    .line 54
    return v0
.end method

.method public i(I)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->q()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    move-result v1

    .line 25
    if-ge p1, v0, :cond_0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->q()Ljava/util/List;

    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 41
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_0
    if-lt p1, v0, :cond_1

    .line 48
    add-int v2, v0, v1

    .line 50
    if-ge p1, v2, :cond_1

    .line 52
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 59
    move-result-object v1

    .line 60
    sub-int/2addr p1, v0

    .line 61
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 67
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 70
    move-result p1

    .line 71
    return p1

    .line 72
    :cond_1
    add-int v2, v0, v1

    .line 74
    if-lt p1, v2, :cond_2

    .line 76
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/z0;->p()Ljava/util/List;

    .line 83
    move-result-object v2

    .line 84
    sub-int/2addr p1, v0

    .line 85
    sub-int/2addr p1, v1

    .line 86
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 92
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 95
    move-result p1

    .line 96
    return p1

    .line 97
    :cond_2
    const/4 p1, -0x1

    .line 98
    return p1
.end method

.method public j()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->q()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    move-result v1

    .line 25
    add-int/2addr v1, v0

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->p()Ljava/util/List;

    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    move-result v0

    .line 38
    add-int/2addr v0, v1

    .line 39
    return v0
.end method

.method public k(I)I
    .locals 0

    .prologue
    .line 1
    return p1
.end method

.method public l()I
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, -0x1

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/foundation/pager/n;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 34
    move-result v0

    .line 35
    int-to-long v0, v0

    .line 36
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/z0;->Z()I

    .line 43
    move-result v2

    .line 44
    int-to-long v2, v2

    .line 45
    add-long/2addr v0, v2

    .line 46
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->d()I

    .line 49
    move-result v2

    .line 50
    int-to-long v2, v2

    .line 51
    const-wide/16 v4, 0x1

    .line 53
    sub-long/2addr v2, v4

    .line 54
    cmp-long v4, v0, v2

    .line 56
    if-lez v4, :cond_1

    .line 58
    move-wide v0, v2

    .line 59
    :cond_1
    long-to-int v0, v0

    .line 60
    return v0
.end method

.method public m()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/foundation/pager/n;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->b()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/z0;->g()I

    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v0

    .line 44
    if-lez v2, :cond_1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v1, v2

    .line 48
    :goto_0
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 51
    move-result v0

    .line 52
    return v0
.end method

.method public n()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/foundation/pager/n;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->b()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 42
    move-result v1

    .line 43
    add-int/2addr v1, v0

    .line 44
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->Y()I

    .line 51
    move-result v0

    .line 52
    add-int/2addr v0, v1

    .line 53
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->f()I

    .line 60
    move-result v1

    .line 61
    sub-int/2addr v0, v1

    .line 62
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 65
    move-result v0

    .line 66
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->q()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    move-result v1

    .line 25
    if-ge p1, v0, :cond_0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->q()Ljava/util/List;

    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 41
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getKey()Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_0
    if-lt p1, v0, :cond_1

    .line 48
    add-int v2, v0, v1

    .line 50
    if-ge p1, v2, :cond_1

    .line 52
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 59
    move-result-object v1

    .line 60
    sub-int/2addr p1, v0

    .line 61
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 67
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getKey()Ljava/lang/Object;

    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_1
    add-int v2, v0, v1

    .line 74
    if-lt p1, v2, :cond_2

    .line 76
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/w;->r()Landroidx/compose/foundation/pager/z0;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/z0;->p()Ljava/util/List;

    .line 83
    move-result-object v2

    .line 84
    sub-int/2addr p1, v0

    .line 85
    sub-int/2addr p1, v1

    .line 86
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroidx/compose/foundation/pager/n;

    .line 92
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/n;->getKey()Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    return-object p1

    .line 97
    :cond_2
    sget-object p1, Landroidx/compose/foundation/lazy/layout/l;->c:Landroidx/compose/foundation/lazy/layout/l$a;

    .line 99
    return-object p1
.end method

.method public final q()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/w;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/foundation/pager/z0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/w;->b:Landroidx/compose/foundation/pager/z0;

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

.method public final s()Landroidx/compose/foundation/lazy/layout/t1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/w;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "state"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final u(Landroidx/compose/foundation/pager/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/pager/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/pager/w;->b:Landroidx/compose/foundation/pager/z0;

    .line 3
    return-void
.end method

.method public final v(Landroidx/compose/foundation/lazy/layout/t1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/t1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/pager/w;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    return-void
.end method
