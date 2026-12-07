.class public final Landroidx/compose/foundation/lazy/e1$a;
.super Ljava/lang/Object;
.source "LazyListScrollScope.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/x1;
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/e1;->a(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n118#2:68\n35#2,5:69\n119#2:74\n*S KotlinDebug\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n*L\n61#1:68\n61#1:69,5\n61#1:74\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\r*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0012\u00a8\u0006\u001a"
    }
    d2 = {
        "androidx/compose/foundation/lazy/e1$a",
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
        "SMAP\nLazyListScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,67:1\n118#2:68\n35#2,5:69\n119#2:74\n*S KotlinDebug\n*F\n+ 1 LazyListScrollScope.kt\nandroidx/compose/foundation/lazy/LazyListScrollScopeKt$LazyLayoutScrollScope$1\n*L\n61#1:68\n61#1:69,5\n61#1:74\n*E\n"
    }
.end annotation


# instance fields
.field private final synthetic a:Landroidx/compose/foundation/gestures/d4;

.field final synthetic b:Landroidx/compose/foundation/lazy/o1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/d4;Landroidx/compose/foundation/lazy/o1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/lazy/e1$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->I()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/x;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/x;->getIndex()I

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/foundation/lazy/o1;->q0(IIZ)V

    .line 7
    return-void
.end method

.method public f(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->a:Landroidx/compose/foundation/gestures/d4;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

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
    iget-object v1, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->I()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/e1$a;->d()I

    .line 28
    move-result v3

    .line 29
    if-gt p1, v3, :cond_3

    .line 31
    if-gt v1, p1, :cond_3

    .line 33
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 36
    move-result-object v0

    .line 37
    move-object v1, v0

    .line 38
    check-cast v1, Ljava/util/Collection;

    .line 40
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 43
    move-result v1

    .line 44
    move v3, v2

    .line 45
    :goto_0
    if-ge v3, v1, :cond_2

    .line 47
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    move-object v5, v4

    .line 52
    check-cast v5, Landroidx/compose/foundation/lazy/x;

    .line 54
    invoke-interface {v5}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 57
    move-result v5

    .line 58
    if-ne v5, p1, :cond_1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 v4, 0x0

    .line 65
    :goto_1
    check-cast v4, Landroidx/compose/foundation/lazy/x;

    .line 67
    if-eqz v4, :cond_4

    .line 69
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 72
    move-result v2

    .line 73
    goto :goto_2

    .line 74
    :cond_3
    invoke-static {v0}, Landroidx/compose/foundation/lazy/j0;->c(Landroidx/compose/foundation/lazy/i0;)I

    .line 77
    move-result v0

    .line 78
    iget-object v1, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 80
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->I()I

    .line 83
    move-result v1

    .line 84
    sub-int/2addr p1, v1

    .line 85
    mul-int/2addr p1, v0

    .line 86
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 88
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->J()I

    .line 91
    move-result v0

    .line 92
    sub-int v2, p1, v0

    .line 94
    :cond_4
    :goto_2
    add-int/2addr v2, p2

    .line 95
    return v2
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/e1$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->J()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
