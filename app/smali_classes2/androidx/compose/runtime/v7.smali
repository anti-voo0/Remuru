.class public final Landroidx/compose/runtime/v7;
.super Ljava/lang/Object;
.source "SnapshotDoubleState.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "androidx/compose/runtime/w7"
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
.method public static final a(Landroidx/compose/runtime/u1;Ljava/lang/Object;Lkotlin/reflect/KProperty;)D
    .locals 0
    .param p0    # Landroidx/compose/runtime/u1;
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
            "Landroidx/compose/runtime/u1;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KProperty<",
            "*>;)D"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/u1;->q0()D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final b(D)Landroidx/compose/runtime/a5;
    .locals 1
    .annotation build Landroidx/compose/runtime/snapshots/v0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/ParcelableSnapshotMutableDoubleState;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/runtime/i8;-><init>(D)V

    .line 6
    return-object v0
.end method

.method public static final c(Landroidx/compose/runtime/a5;Ljava/lang/Object;Lkotlin/reflect/KProperty;D)V
    .locals 0
    .param p0    # Landroidx/compose/runtime/a5;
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
            "Landroidx/compose/runtime/a5;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KProperty<",
            "*>;D)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p3, p4}, Landroidx/compose/runtime/a5;->J(D)V

    .line 4
    return-void
.end method
