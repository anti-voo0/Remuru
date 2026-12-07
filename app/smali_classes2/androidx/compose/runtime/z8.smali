.class public final Landroidx/compose/runtime/z8;
.super Ljava/lang/Object;
.source "SnapshotState.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a1\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "T",
        "value",
        "Landroidx/compose/runtime/r8;",
        "policy",
        "Landroidx/compose/runtime/snapshots/f0;",
        "a",
        "(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/snapshots/f0;",
        "runtime"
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
.method public static final a(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/snapshots/f0;
    .locals 1
    .param p1    # Landroidx/compose/runtime/r8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Landroidx/compose/runtime/r8<",
            "TT;>;)",
            "Landroidx/compose/runtime/snapshots/f0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/ParcelableSnapshotMutableState;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/runtime/q8;-><init>(Ljava/lang/Object;Landroidx/compose/runtime/r8;)V

    .line 6
    return-object v0
.end method
