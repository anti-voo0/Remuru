.class public final Landroidx/compose/foundation/lazy/layout/x0;
.super Ljava/lang/Object;
.source "LazyLayoutKeyIndexMap.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lkotlin/ranges/IntRange;",
        "itemIndexRange",
        "Landroidx/compose/foundation/lazy/layout/d0;",
        "intervalContent",
        "Landroidx/compose/foundation/lazy/layout/w0;",
        "a",
        "(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)Landroidx/compose/foundation/lazy/layout/w0;",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)Landroidx/compose/foundation/lazy/layout/w0;
    .locals 1
    .param p0    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/lazy/layout/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/IntRange;",
            "Landroidx/compose/foundation/lazy/layout/d0<",
            "*>;)",
            "Landroidx/compose/foundation/lazy/layout/w0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/y2;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/layout/y2;-><init>(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)V

    .line 6
    return-object v0
.end method
