.class final Landroidx/compose/foundation/lazy/grid/a;
.super Ljava/lang/Object;
.source "LazyGridPrefetchStrategy.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/grid/e1;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridPrefetchStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,341:1\n1107#2:342\n1085#2,2:343\n424#3,8:345\n136#3:353\n424#3,8:354\n424#3,8:362\n136#3:370\n424#3,8:371\n*S KotlinDebug\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n*L\n164#1:342\n164#1:343,2\n192#1:345,8\n197#1:353\n208#1:354,8\n217#1:362,8\n246#1:370\n303#1:371,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\r\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001eR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u001eR\u001a\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0016\u0010\'\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010&R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u001eR\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010)\u00a8\u0006+"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/a;",
        "Landroidx/compose/foundation/lazy/grid/e1;",
        "",
        "initialNestedPrefetchItemCount",
        "<init>",
        "(I)V",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "currentPrefetchingLineIndex",
        "",
        "scrollingForward",
        "",
        "h",
        "(Landroidx/compose/foundation/lazy/grid/o0;IZ)V",
        "g",
        "(Landroidx/compose/foundation/lazy/grid/o0;Z)I",
        "e",
        "i",
        "()V",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "",
        "delta",
        "layoutInfo",
        "d",
        "(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V",
        "f",
        "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "firstVisibleItemIndex",
        "a",
        "(Landroidx/compose/foundation/lazy/layout/z2;I)V",
        "I",
        "b",
        "lineToPrefetch",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "c",
        "Landroidx/compose/runtime/collection/d;",
        "currentLinePrefetchHandles",
        "Z",
        "wasScrollingForward",
        "previousPassItemCount",
        "F",
        "previousPassDelta",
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
        "SMAP\nLazyGridPrefetchStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,341:1\n1107#2:342\n1085#2,2:343\n424#3,8:345\n136#3:353\n424#3,8:354\n424#3,8:362\n136#3:370\n424#3,8:371\n*S KotlinDebug\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n*L\n164#1:342\n164#1:343,2\n192#1:345,8\n197#1:353\n208#1:354,8\n217#1:362,8\n246#1:370\n303#1:371,8\n*E\n"
    }
.end annotation


# instance fields
.field private final a:I

.field private b:I

.field private final c:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/lazy/layout/t1$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z

.field private e:I

.field private f:F


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/foundation/lazy/grid/a;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/a;->a:I

    const/4 p1, -0x1

    .line 4
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 5
    new-instance v0, Landroidx/compose/runtime/collection/d;

    const/16 v1, 0x10

    new-array v1, v1, [Landroidx/compose/foundation/lazy/layout/t1$b;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 6
    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 7
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/a;->e:I

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x2

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/grid/a;-><init>(I)V

    return-void
.end method

.method private final e(Landroidx/compose/foundation/lazy/grid/o0;Z)I
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/compose/foundation/lazy/grid/x;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 16
    move-result p1

    .line 17
    add-int/lit8 p1, p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroidx/compose/foundation/lazy/grid/x;

    .line 30
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method private final g(Landroidx/compose/foundation/lazy/grid/o0;Z)I
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Landroidx/compose/foundation/lazy/grid/x;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 19
    if-ne p1, v0, :cond_0

    .line 21
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/x;->l()I

    .line 24
    move-result p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/x;->i()I

    .line 29
    move-result p1

    .line 30
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 36
    move-result-object p2

    .line 37
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Landroidx/compose/foundation/lazy/grid/x;

    .line 43
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 49
    if-ne p1, v0, :cond_2

    .line 51
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/x;->l()I

    .line 54
    move-result p1

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/x;->i()I

    .line 59
    move-result p1

    .line 60
    :goto_1
    add-int/lit8 p1, p1, -0x1

    .line 62
    return p1
.end method

.method private final h(Landroidx/compose/foundation/lazy/grid/o0;IZ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 4
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-direct {p0, p1, p3}, Landroidx/compose/foundation/lazy/grid/a;->g(Landroidx/compose/foundation/lazy/grid/o0;Z)I

    .line 19
    move-result p1

    .line 20
    if-eq p2, p1, :cond_0

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/a;->i()V

    .line 25
    :cond_0
    return-void
.end method

.method private final i()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 6
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v0, :cond_0

    .line 15
    aget-object v3, v1, v2

    .line 17
    check-cast v3, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 19
    invoke-interface {v3}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 30
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/lazy/layout/z2;I)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/z2;->e()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/a;->a:I

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/z2;->e()I

    .line 14
    move-result v0

    .line 15
    :goto_0
    const/4 v1, 0x0

    .line 16
    :goto_1
    if-ge v1, v0, :cond_1

    .line 18
    add-int v2, p2, v1

    .line 20
    invoke-interface {p1, v2}, Landroidx/compose/foundation/lazy/layout/z2;->d(I)V

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    return-void
.end method

.method public d(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/lazy/grid/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/Collection;

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_4

    .line 13
    const/4 v0, 0x0

    .line 14
    cmpg-float v0, p2, v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-gez v0, :cond_0

    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    invoke-direct {p0, p3, v0}, Landroidx/compose/foundation/lazy/grid/a;->g(Landroidx/compose/foundation/lazy/grid/o0;Z)I

    .line 25
    move-result v2

    .line 26
    invoke-direct {p0, p3, v0}, Landroidx/compose/foundation/lazy/grid/a;->e(Landroidx/compose/foundation/lazy/grid/o0;Z)I

    .line 29
    move-result v3

    .line 30
    if-ltz v3, :cond_4

    .line 32
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 35
    move-result v4

    .line 36
    if-ge v3, v4, :cond_4

    .line 38
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 40
    if-eq v2, v3, :cond_2

    .line 42
    if-ltz v2, :cond_2

    .line 44
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/a;->d:Z

    .line 46
    if-eq v3, v0, :cond_1

    .line 48
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 50
    iget-object v4, v3, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 52
    invoke-virtual {v3}, Landroidx/compose/runtime/collection/d;->J()I

    .line 55
    move-result v3

    .line 56
    move v5, v1

    .line 57
    :goto_1
    if-ge v5, v3, :cond_1

    .line 59
    aget-object v6, v4, v5

    .line 61
    check-cast v6, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 63
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 66
    add-int/lit8 v5, v5, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/a;->d:Z

    .line 71
    iput v2, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 73
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 75
    invoke-virtual {v3}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 78
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 80
    invoke-interface {p1, v2}, Landroidx/compose/foundation/lazy/grid/d1;->b(I)Ljava/util/List;

    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v3}, Landroidx/compose/runtime/collection/d;->J()I

    .line 87
    move-result v2

    .line 88
    invoke-virtual {v3, v2, p1}, Landroidx/compose/runtime/collection/d;->c(ILjava/util/List;)Z

    .line 91
    :cond_2
    if-eqz v0, :cond_3

    .line 93
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Landroidx/compose/foundation/lazy/grid/x;

    .line 103
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 106
    move-result-object v0

    .line 107
    invoke-static {p1, v0}, Landroidx/compose/foundation/gestures/snapping/e;->f(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 110
    move-result v0

    .line 111
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->h()I

    .line 114
    move-result v2

    .line 115
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 118
    move-result-object v3

    .line 119
    invoke-static {p1, v3}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 122
    move-result p1

    .line 123
    add-int/2addr p1, v0

    .line 124
    add-int/2addr p1, v2

    .line 125
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->f()I

    .line 128
    move-result p3

    .line 129
    sub-int/2addr p1, p3

    .line 130
    int-to-float p1, p1

    .line 131
    neg-float p3, p2

    .line 132
    cmpg-float p1, p1, p3

    .line 134
    if-gez p1, :cond_4

    .line 136
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 138
    iget-object p3, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 140
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 143
    move-result p1

    .line 144
    :goto_2
    if-ge v1, p1, :cond_4

    .line 146
    aget-object v0, p3, v1

    .line 148
    check-cast v0, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 150
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 153
    add-int/lit8 v1, v1, 0x1

    .line 155
    goto :goto_2

    .line 156
    :cond_3
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 159
    move-result-object p1

    .line 160
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 163
    move-result-object p1

    .line 164
    check-cast p1, Landroidx/compose/foundation/lazy/grid/x;

    .line 166
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->e()I

    .line 169
    move-result v0

    .line 170
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 173
    move-result-object p3

    .line 174
    invoke-static {p1, p3}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 177
    move-result p1

    .line 178
    sub-int/2addr v0, p1

    .line 179
    int-to-float p1, v0

    .line 180
    cmpg-float p1, p1, p2

    .line 182
    if-gez p1, :cond_4

    .line 184
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 186
    iget-object p3, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 188
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 191
    move-result p1

    .line 192
    :goto_3
    if-ge v1, p1, :cond_4

    .line 194
    aget-object v0, p3, v1

    .line 196
    check-cast v0, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 198
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 201
    add-int/lit8 v1, v1, 0x1

    .line 203
    goto :goto_3

    .line 204
    :cond_4
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/a;->f:F

    .line 206
    return-void
.end method

.method public f(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V
    .locals 6
    .param p1    # Landroidx/compose/foundation/lazy/grid/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/grid/a;->d:Z

    .line 5
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/foundation/lazy/grid/a;->h(Landroidx/compose/foundation/lazy/grid/o0;IZ)V

    .line 8
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 11
    move-result v0

    .line 12
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/a;->e:I

    .line 14
    const/4 v2, -0x1

    .line 15
    if-eq v1, v2, :cond_3

    .line 17
    iget v2, p0, Landroidx/compose/foundation/lazy/grid/a;->f:F

    .line 19
    const/4 v3, 0x0

    .line 20
    cmpg-float v2, v2, v3

    .line 22
    if-nez v2, :cond_0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    if-eq v1, v0, :cond_3

    .line 27
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Collection;

    .line 33
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 39
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/a;->f:F

    .line 41
    cmpg-float v1, v1, v3

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v4, 0x1

    .line 45
    if-gez v1, :cond_1

    .line 47
    move v1, v4

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move v1, v2

    .line 50
    :goto_0
    invoke-direct {p0, p2, v1}, Landroidx/compose/foundation/lazy/grid/a;->g(Landroidx/compose/foundation/lazy/grid/o0;Z)I

    .line 53
    move-result v1

    .line 54
    iget v5, p0, Landroidx/compose/foundation/lazy/grid/a;->f:F

    .line 56
    cmpg-float v3, v5, v3

    .line 58
    if-gez v3, :cond_2

    .line 60
    move v2, v4

    .line 61
    :cond_2
    invoke-direct {p0, p2, v2}, Landroidx/compose/foundation/lazy/grid/a;->e(Landroidx/compose/foundation/lazy/grid/o0;Z)I

    .line 64
    move-result v2

    .line 65
    if-ltz v2, :cond_3

    .line 67
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 70
    move-result p2

    .line 71
    if-ge v2, p2, :cond_3

    .line 73
    iget p2, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 75
    if-eq v1, p2, :cond_3

    .line 77
    if-ltz v1, :cond_3

    .line 79
    iput v1, p0, Landroidx/compose/foundation/lazy/grid/a;->b:I

    .line 81
    iget-object p2, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 83
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 86
    iget-object p2, p0, Landroidx/compose/foundation/lazy/grid/a;->c:Landroidx/compose/runtime/collection/d;

    .line 88
    invoke-interface {p1, v1}, Landroidx/compose/foundation/lazy/grid/d1;->b(I)Ljava/util/List;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 95
    move-result v1

    .line 96
    invoke-virtual {p2, v1, p1}, Landroidx/compose/runtime/collection/d;->c(ILjava/util/List;)Z

    .line 99
    :cond_3
    :goto_1
    iput v0, p0, Landroidx/compose/foundation/lazy/grid/a;->e:I

    .line 101
    return-void
.end method
