.class public final Landroidx/compose/runtime/t5;
.super Ljava/lang/Object;
.source "PausableComposition.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\u0008\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "Landroidx/compose/runtime/s5;",
        "a",
        "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/s5;",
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
.method public static final a(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/s5;
    .locals 1
    .param p0    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/compose/runtime/m0;",
            ")",
            "Landroidx/compose/runtime/s5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/p0;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/runtime/p0;-><init>(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V

    .line 6
    return-object v0
.end method
