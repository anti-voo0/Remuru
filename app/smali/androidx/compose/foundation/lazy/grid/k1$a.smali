.class public final Landroidx/compose/foundation/lazy/grid/k1$a;
.super Ljava/lang/Object;
.source "LazyGridScrollScope.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/x1;
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/grid/k1;->a(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,75:1\n118#2:76\n35#2,5:77\n119#2:82\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n65#1:76\n65#1:77,5\n65#1:82\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\r*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0012\u00a8\u0006\u001a"
    }
    d2 = {
        "androidx/compose/foundation/lazy/grid/k1$a",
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
        "SMAP\nLazyGridScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,75:1\n118#2:76\n35#2,5:77\n119#2:82\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollScope.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollScopeKt$LazyLayoutScrollScope$1\n*L\n65#1:76\n65#1:77,5\n65#1:82\n*E\n"
    }
.end annotation


# instance fields
.field private final synthetic a:Landroidx/compose/foundation/gestures/d4;

.field final synthetic b:Landroidx/compose/foundation/lazy/grid/y1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/d4;Landroidx/compose/foundation/lazy/grid/y1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->J()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/grid/x;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/foundation/lazy/grid/y1;->r0(IIZ)V

    .line 7
    return-void
.end method

.method public f(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(II)I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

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
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/y1;->J()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/k1$a;->d()I

    .line 28
    move-result v3

    .line 29
    if-gt p1, v3, :cond_5

    .line 31
    if-gt v1, p1, :cond_5

    .line 33
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 36
    move-result-object v1

    .line 37
    move-object v3, v1

    .line 38
    check-cast v3, Ljava/util/Collection;

    .line 40
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 43
    move-result v3

    .line 44
    move v4, v2

    .line 45
    :goto_0
    const/4 v5, 0x0

    .line 46
    if-ge v4, v3, :cond_2

    .line 48
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v6

    .line 52
    move-object v7, v6

    .line 53
    check-cast v7, Landroidx/compose/foundation/lazy/grid/x;

    .line 55
    invoke-interface {v7}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 58
    move-result v7

    .line 59
    if-ne v7, p1, :cond_1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move-object v6, v5

    .line 66
    :goto_1
    check-cast v6, Landroidx/compose/foundation/lazy/grid/x;

    .line 68
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 71
    move-result-object p1

    .line 72
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 74
    if-ne p1, v0, :cond_3

    .line 76
    if-eqz v6, :cond_4

    .line 78
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/grid/x;->c()J

    .line 81
    move-result-wide v0

    .line 82
    const-wide v3, 0xffffffffL

    .line 87
    and-long/2addr v0, v3

    .line 88
    long-to-int p1, v0

    .line 89
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    move-result-object v5

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    if-eqz v6, :cond_4

    .line 96
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/grid/x;->c()J

    .line 99
    move-result-wide v0

    .line 100
    const/16 p1, 0x20

    .line 102
    shr-long/2addr v0, p1

    .line 103
    long-to-int p1, v0

    .line 104
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    move-result-object v5

    .line 108
    :cond_4
    :goto_2
    if-eqz v5, :cond_8

    .line 110
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 113
    move-result v2

    .line 114
    goto :goto_3

    .line 115
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 117
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/y1;->f0()I

    .line 120
    move-result v1

    .line 121
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->d(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 124
    move-result v0

    .line 125
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 127
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/grid/y1;->J()I

    .line 130
    move-result v3

    .line 131
    const/4 v4, 0x1

    .line 132
    if-ge p1, v3, :cond_6

    .line 134
    move v2, v4

    .line 135
    :cond_6
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 137
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/grid/y1;->J()I

    .line 140
    move-result v3

    .line 141
    sub-int/2addr p1, v3

    .line 142
    add-int/lit8 v3, v1, -0x1

    .line 144
    if-eqz v2, :cond_7

    .line 146
    const/4 v4, -0x1

    .line 147
    :cond_7
    mul-int/2addr v3, v4

    .line 148
    add-int/2addr v3, p1

    .line 149
    div-int/2addr v3, v1

    .line 150
    mul-int/2addr v3, v0

    .line 151
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 153
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/y1;->K()I

    .line 156
    move-result p1

    .line 157
    sub-int v2, v3, p1

    .line 159
    :cond_8
    :goto_3
    add-int/2addr v2, p2

    .line 160
    return v2
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/k1$a;->b:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->K()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
