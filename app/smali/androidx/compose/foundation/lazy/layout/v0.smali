.class final Landroidx/compose/foundation/lazy/layout/v0;
.super Ljava/lang/Object;
.source "LazyLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/o3;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 3 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 4 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,174:1\n493#2:175\n301#3,7:176\n308#3,4:184\n1123#4:183\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n*L\n154#1:175\n154#1:176,7\n154#1:184,4\n154#1:183\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/v0;",
        "Landroidx/compose/ui/layout/o3;",
        "Landroidx/compose/foundation/lazy/layout/p0;",
        "factory",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/p0;)V",
        "Landroidx/compose/ui/layout/o3$a;",
        "slotIds",
        "",
        "a",
        "(Landroidx/compose/ui/layout/o3$a;)V",
        "",
        "slotId",
        "reusableSlotId",
        "",
        "b",
        "(Ljava/lang/Object;Ljava/lang/Object;)Z",
        "Landroidx/compose/foundation/lazy/layout/p0;",
        "Landroidx/collection/m2;",
        "Landroidx/collection/m2;",
        "countPerType",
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
        "SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 3 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 4 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,174:1\n493#2:175\n301#3,7:176\n308#3,4:184\n1123#4:183\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n*L\n154#1:175\n154#1:176,7\n154#1:184,4\n154#1:183\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/layout/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/m2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/p0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/v0;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 6
    invoke-static {}, Landroidx/collection/y2;->d()Landroidx/collection/m2;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/v0;->b:Landroidx/collection/m2;

    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/o3$a;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/o3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/v0;->b:Landroidx/collection/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/m2;->P()V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/layout/o3$a;->i()Landroidx/collection/p2;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, v0, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 12
    iget-object v2, v0, Landroidx/collection/d3;->c:[J

    .line 14
    iget v0, v0, Landroidx/collection/d3;->e:I

    .line 16
    :goto_0
    const v3, 0x7fffffff

    .line 19
    if-eq v0, v3, :cond_1

    .line 21
    aget-wide v3, v2, v0

    .line 23
    const/16 v5, 0x1f

    .line 25
    shr-long/2addr v3, v5

    .line 26
    const-wide/32 v5, 0x7fffffff

    .line 29
    and-long/2addr v3, v5

    .line 30
    long-to-int v3, v3

    .line 31
    aget-object v0, v1, v0

    .line 33
    iget-object v4, p0, Landroidx/compose/foundation/lazy/layout/v0;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 35
    invoke-virtual {v4, v0}, Landroidx/compose/foundation/lazy/layout/p0;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v4

    .line 39
    iget-object v5, p0, Landroidx/compose/foundation/lazy/layout/v0;->b:Landroidx/collection/m2;

    .line 41
    const/4 v6, 0x0

    .line 42
    invoke-virtual {v5, v4, v6}, Landroidx/collection/x2;->r(Ljava/lang/Object;I)I

    .line 45
    move-result v5

    .line 46
    const/4 v6, 0x7

    .line 47
    if-ne v5, v6, :cond_0

    .line 49
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/o3$a;->remove(Ljava/lang/Object;)Z

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/v0;->b:Landroidx/collection/m2;

    .line 55
    add-int/lit8 v5, v5, 0x1

    .line 57
    invoke-virtual {v0, v4, v5}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 60
    :goto_1
    move v0, v3

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
.end method

.method public b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/v0;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/lazy/layout/p0;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/v0;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 9
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/lazy/layout/p0;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p2

    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method
