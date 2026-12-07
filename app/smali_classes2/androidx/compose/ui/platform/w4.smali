.class public final Landroidx/compose/ui/platform/w4;
.super Ljava/lang/Object;
.source "Subcomposition.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0;",
        "container",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "Landroidx/compose/runtime/j7;",
        "b",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/j7;",
        "Landroidx/compose/runtime/s5;",
        "a",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/s5;",
        "ui"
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
.method public static final a(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/s5;
    .locals 1
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/b6;->a(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/a;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Landroidx/compose/runtime/p0;

    .line 7
    invoke-direct {v0, p1, p0}, Landroidx/compose/runtime/p0;-><init>(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V

    .line 10
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/m0;)Landroidx/compose/runtime/j7;
    .locals 1
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/b6;->a(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/a;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Landroidx/compose/runtime/p0;

    .line 7
    invoke-direct {v0, p1, p0}, Landroidx/compose/runtime/p0;-><init>(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V

    .line 10
    return-object v0
.end method
