.class public final Landroidx/compose/runtime/tooling/u;
.super Ljava/lang/Object;
.source "CompositionObserver.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001d\u0010\u0008\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/runtime/w6;",
        "Landroidx/compose/runtime/tooling/v;",
        "observer",
        "Landroidx/compose/runtime/tooling/t;",
        "a",
        "(Landroidx/compose/runtime/w6;Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;",
        "Landroidx/compose/runtime/l0;",
        "Landroidx/compose/runtime/tooling/s;",
        "b",
        "(Landroidx/compose/runtime/l0;Landroidx/compose/runtime/tooling/s;)Landroidx/compose/runtime/tooling/t;",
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
.method public static final a(Landroidx/compose/runtime/w6;Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;
    .locals 0
    .param p0    # Landroidx/compose/runtime/w6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/tooling/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/w6;->q0(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/runtime/l0;Landroidx/compose/runtime/tooling/s;)Landroidx/compose/runtime/tooling/t;
    .locals 1
    .param p0    # Landroidx/compose/runtime/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/tooling/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/q0;->f()Landroidx/compose/runtime/d1;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/runtime/q0;->e(Landroidx/compose/runtime/l0;Landroidx/compose/runtime/d1;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/compose/runtime/tooling/b0;

    .line 11
    if-eqz p0, :cond_0

    .line 13
    invoke-interface {p0, p1}, Landroidx/compose/runtime/tooling/b0;->g(Landroidx/compose/runtime/tooling/s;)Landroidx/compose/runtime/tooling/t;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
