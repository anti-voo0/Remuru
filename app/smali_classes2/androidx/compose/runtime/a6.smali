.class public final Landroidx/compose/runtime/a6;
.super Ljava/lang/Object;
.source "SnapshotFloatState.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "androidx/compose/runtime/b6"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/runtime/d2;Ljava/lang/Object;Lkotlin/reflect/KProperty;)F
    .locals 0
    .param p0    # Landroidx/compose/runtime/d2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/reflect/KProperty;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d2;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KProperty<",
            "*>;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d2;->d()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(F)Landroidx/compose/runtime/b5;
    .locals 1
    .annotation build Landroidx/compose/runtime/snapshots/v0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/ParcelableSnapshotMutableFloatState;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/k8;-><init>(F)V

    .line 6
    return-object v0
.end method

.method public static final c(Landroidx/compose/runtime/b5;Ljava/lang/Object;Lkotlin/reflect/KProperty;F)V
    .locals 0
    .param p0    # Landroidx/compose/runtime/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/reflect/KProperty;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/b5;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KProperty<",
            "*>;F)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p3}, Landroidx/compose/runtime/b5;->A(F)V

    .line 4
    return-void
.end method
