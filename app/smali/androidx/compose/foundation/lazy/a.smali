.class final Landroidx/compose/foundation/lazy/a;
.super Ljava/lang/Object;
.source "LazyListPrefetchStrategy.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/w0;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001b\u0010\u000c\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ#\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001dR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010$R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001dR\u0016\u0010(\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/a;",
        "Landroidx/compose/foundation/lazy/w0;",
        "",
        "initialNestedPrefetchItemCount",
        "<init>",
        "(I)V",
        "",
        "h",
        "()V",
        "Landroidx/compose/foundation/lazy/i0;",
        "",
        "scrollingForward",
        "d",
        "(Landroidx/compose/foundation/lazy/i0;Z)I",
        "currentPrefetchingIndex",
        "f",
        "(Landroidx/compose/foundation/lazy/i0;IZ)V",
        "Landroidx/compose/foundation/lazy/v0;",
        "",
        "delta",
        "layoutInfo",
        "e",
        "(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V",
        "g",
        "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "firstVisibleItemIndex",
        "a",
        "(Landroidx/compose/foundation/lazy/layout/z2;I)V",
        "I",
        "b",
        "indexToPrefetch",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "c",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "currentPrefetchHandle",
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


# instance fields
.field private final a:I

.field private b:I

.field private c:Landroidx/compose/foundation/lazy/layout/t1$b;
    .annotation build Lqd/m;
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

    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/foundation/lazy/a;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/lazy/a;->a:I

    const/4 p1, -0x1

    .line 4
    iput p1, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 5
    iput p1, p0, Landroidx/compose/foundation/lazy/a;->e:I

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x2

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/a;-><init>(I)V

    return-void
.end method

.method private final d(Landroidx/compose/foundation/lazy/i0;Z)I
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 13
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 16
    move-result p1

    .line 17
    add-int/lit8 p1, p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 30
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method private final f(Landroidx/compose/foundation/lazy/i0;IZ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 4
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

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
    invoke-direct {p0, p1, p3}, Landroidx/compose/foundation/lazy/a;->d(Landroidx/compose/foundation/lazy/i0;Z)I

    .line 19
    move-result p1

    .line 20
    if-eq p2, p1, :cond_0

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/a;->h()V

    .line 25
    :cond_0
    return-void
.end method

.method private final h()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 14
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
    iget v0, p0, Landroidx/compose/foundation/lazy/a;->a:I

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

.method public e(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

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
    if-gez v0, :cond_0

    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-direct {p0, p3, v0}, Landroidx/compose/foundation/lazy/a;->d(Landroidx/compose/foundation/lazy/i0;Z)I

    .line 24
    move-result v1

    .line 25
    if-ltz v1, :cond_4

    .line 27
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 30
    move-result v2

    .line 31
    if-ge v1, v2, :cond_4

    .line 33
    iget v2, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 35
    if-eq v1, v2, :cond_2

    .line 37
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/a;->d:Z

    .line 39
    if-eq v2, v0, :cond_1

    .line 41
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/a;->h()V

    .line 44
    :cond_1
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/a;->d:Z

    .line 46
    iput v1, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 48
    const/4 v2, 0x2

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static {p1, v1, v3, v2, v3}, Landroidx/compose/foundation/lazy/v0;->b(Landroidx/compose/foundation/lazy/v0;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 56
    :cond_2
    if-eqz v0, :cond_3

    .line 58
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 68
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->h()I

    .line 71
    move-result v0

    .line 72
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 75
    move-result v1

    .line 76
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->m()I

    .line 79
    move-result p1

    .line 80
    add-int/2addr p1, v1

    .line 81
    add-int/2addr p1, v0

    .line 82
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->f()I

    .line 85
    move-result p3

    .line 86
    sub-int/2addr p1, p3

    .line 87
    int-to-float p1, p1

    .line 88
    neg-float p3, p2

    .line 89
    cmpg-float p1, p1, p3

    .line 91
    if-gez p1, :cond_4

    .line 93
    iget-object p1, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 95
    if-eqz p1, :cond_4

    .line 97
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 104
    move-result-object p1

    .line 105
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Landroidx/compose/foundation/lazy/x;

    .line 111
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/i0;->e()I

    .line 114
    move-result p3

    .line 115
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 118
    move-result p1

    .line 119
    sub-int/2addr p3, p1

    .line 120
    int-to-float p1, p3

    .line 121
    cmpg-float p1, p1, p2

    .line 123
    if-gez p1, :cond_4

    .line 125
    iget-object p1, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 127
    if-eqz p1, :cond_4

    .line 129
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 132
    :cond_4
    :goto_1
    iput p2, p0, Landroidx/compose/foundation/lazy/a;->f:F

    .line 134
    return-void
.end method

.method public g(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/a;->d:Z

    .line 5
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/foundation/lazy/a;->f(Landroidx/compose/foundation/lazy/i0;IZ)V

    .line 8
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 11
    move-result v0

    .line 12
    iget v1, p0, Landroidx/compose/foundation/lazy/a;->e:I

    .line 14
    const/4 v2, -0x1

    .line 15
    if-eq v1, v2, :cond_2

    .line 17
    iget v2, p0, Landroidx/compose/foundation/lazy/a;->f:F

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
    if-eq v1, v0, :cond_2

    .line 27
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Collection;

    .line 33
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_2

    .line 39
    iget v1, p0, Landroidx/compose/foundation/lazy/a;->f:F

    .line 41
    cmpg-float v1, v1, v3

    .line 43
    if-gez v1, :cond_1

    .line 45
    const/4 v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v1, 0x0

    .line 48
    :goto_0
    invoke-direct {p0, p2, v1}, Landroidx/compose/foundation/lazy/a;->d(Landroidx/compose/foundation/lazy/i0;Z)I

    .line 51
    move-result p2

    .line 52
    if-ltz p2, :cond_2

    .line 54
    if-ge p2, v0, :cond_2

    .line 56
    iput p2, p0, Landroidx/compose/foundation/lazy/a;->b:I

    .line 58
    const/4 v1, 0x2

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static {p1, p2, v2, v1, v2}, Landroidx/compose/foundation/lazy/v0;->b(Landroidx/compose/foundation/lazy/v0;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Landroidx/compose/foundation/lazy/a;->c:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 66
    :cond_2
    :goto_1
    iput v0, p0, Landroidx/compose/foundation/lazy/a;->e:I

    .line 68
    return-void
.end method
