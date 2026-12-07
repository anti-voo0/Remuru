.class public final Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;
.super Ljava/lang/Object;
.source "LazyStaggeredGridScrollScope.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/x1;
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/staggeredgrid/s0;->a(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,76:1\n1#2:77\n118#3:78\n35#3,5:79\n119#3:84\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n60#1:78\n60#1:79,5\n60#1:84\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\r*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0012\u00a8\u0006\u001a"
    }
    d2 = {
        "androidx/compose/foundation/lazy/staggeredgrid/s0$a",
        "Landroidx/compose/foundation/lazy/layout/x1;",
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "index",
        "offset",
        "",
        "e",
        "(II)V",
        "targetIndex",
        "targetOffset",
        "g",
        "(II)I",
        "",
        "pixels",
        "f",
        "(F)F",
        "c",
        "()I",
        "firstVisibleItemIndex",
        "i",
        "firstVisibleItemScrollOffset",
        "d",
        "lastVisibleItemIndex",
        "a",
        "itemCount",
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
        "SMAP\nLazyStaggeredGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,76:1\n1#2:77\n118#3:78\n35#3,5:79\n119#3:84\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridScrollScope.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n60#1:78\n60#1:79,5\n60#1:84\n*E\n"
    }
.end annotation


# instance fields
.field private final synthetic a:Landroidx/compose/foundation/gestures/d4;

.field final synthetic b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/d4;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->d()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->I()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->getIndex()I

    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return v0
.end method

.method public e(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q0(IIZ)V

    .line 7
    return-void
.end method

.method public f(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(II)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 18
    return v2

    .line 19
    :cond_0
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 22
    move-result-object v1

    .line 23
    move-object v3, v1

    .line 24
    check-cast v3, Ljava/util/Collection;

    .line 26
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 29
    move-result v3

    .line 30
    :goto_0
    if-ge v2, v3, :cond_2

    .line 32
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v4

    .line 36
    move-object v5, v4

    .line 37
    check-cast v5, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 39
    invoke-interface {v5}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->getIndex()I

    .line 42
    move-result v5

    .line 43
    if-ne v5, p1, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v4, 0x0

    .line 50
    :goto_1
    check-cast v4, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 52
    if-nez v4, :cond_3

    .line 54
    invoke-static {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->g(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I

    .line 57
    move-result v0

    .line 58
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 60
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->N()I

    .line 63
    move-result v1

    .line 64
    div-int/2addr p1, v1

    .line 65
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 67
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->I()I

    .line 70
    move-result v2

    .line 71
    div-int/2addr v2, v1

    .line 72
    sub-int/2addr p1, v2

    .line 73
    mul-int/2addr p1, v0

    .line 74
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 76
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->J()I

    .line 79
    move-result v0

    .line 80
    sub-int/2addr p1, v0

    .line 81
    goto :goto_3

    .line 82
    :cond_3
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 85
    move-result-object p1

    .line 86
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 88
    if-ne p1, v0, :cond_4

    .line 90
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->c()J

    .line 93
    move-result-wide v0

    .line 94
    const-wide v2, 0xffffffffL

    .line 99
    and-long/2addr v0, v2

    .line 100
    :goto_2
    long-to-int p1, v0

    .line 101
    goto :goto_3

    .line 102
    :cond_4
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->c()J

    .line 105
    move-result-wide v0

    .line 106
    const/16 p1, 0x20

    .line 108
    shr-long/2addr v0, p1

    .line 109
    goto :goto_2

    .line 110
    :goto_3
    add-int/2addr p1, p2

    .line 111
    return p1
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s0$a;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->J()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
