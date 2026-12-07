.class final synthetic Landroidx/compose/runtime/w7;
.super Ljava/lang/Object;
.source "SnapshotDoubleState.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\u0008\u00030\u0008H\u0086\n\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a2\u0010\r\u001a\u00020\u000c*\u00020\u00022\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\u0008\u00030\u00082\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\n\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "",
        "value",
        "Landroidx/compose/runtime/a5;",
        "b",
        "(D)Landroidx/compose/runtime/a5;",
        "Landroidx/compose/runtime/u1;",
        "",
        "thisObj",
        "Lkotlin/reflect/KProperty;",
        "property",
        "a",
        "(Landroidx/compose/runtime/u1;Ljava/lang/Object;Lkotlin/reflect/KProperty;)D",
        "",
        "c",
        "(Landroidx/compose/runtime/a5;Ljava/lang/Object;Lkotlin/reflect/KProperty;D)V",
        "runtime"
    }
    k = 0x5
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
    xs = "androidx/compose/runtime/SnapshotDoubleStateKt"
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
