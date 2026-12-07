.class public interface abstract Landroidx/compose/foundation/lazy/grid/e1;
.super Ljava/lang/Object;
.source "LazyGridPrefetchStrategy.kt"


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008g\u0018\u00002\u00020\u0001J#\u0010\u0008\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u0007*\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0012\u0010\u0013\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0017\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/e1;",
        "",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "",
        "delta",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "layoutInfo",
        "",
        "d",
        "(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V",
        "f",
        "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "",
        "firstVisibleItemIndex",
        "a",
        "(Landroidx/compose/foundation/lazy/layout/z2;I)V",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "c",
        "()Landroidx/compose/foundation/lazy/layout/h3;",
        "b",
        "()V",
        "prefetchScheduler",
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


# direct methods
.method public static synthetic b()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Customization of PrefetchScheduler is no longer supported. LazyLayout will attach an appropriate scheduler internally."
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public abstract a(Landroidx/compose/foundation/lazy/layout/z2;I)V
    .param p1    # Landroidx/compose/foundation/lazy/layout/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public c()Landroidx/compose/foundation/lazy/layout/h3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract d(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V
    .param p1    # Landroidx/compose/foundation/lazy/grid/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract f(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V
    .param p1    # Landroidx/compose/foundation/lazy/grid/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method
