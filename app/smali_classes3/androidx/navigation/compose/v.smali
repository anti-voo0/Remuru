.class final synthetic Landroidx/navigation/compose/v;
.super Ljava/lang/Object;
.source "NavHostController.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/navigation/y0;",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/navigation/p0;",
        "a",
        "(Landroidx/navigation/y0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "navigation-compose_release"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "androidx/navigation/compose/NavHostControllerKt"
.end annotation


# direct methods
.method public static final a(Landroidx/navigation/y0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 9
    .param p0    # Landroidx/navigation/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/y0;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/navigation/p0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.navigation.compose.currentBackStackEntryAsState (NavHostController.kt:41)"

    .line 10
    const v2, -0x72cc7a3

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/navigation/y0;->I()Lkotlinx/coroutines/flow/i;

    .line 19
    move-result-object v3

    .line 20
    const/16 v7, 0x30

    .line 22
    const/4 v8, 0x2

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v6, p1

    .line 26
    invoke-static/range {v3 .. v8}, Landroidx/compose/runtime/t8;->a(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 29
    move-result-object p0

    .line 30
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 39
    :cond_1
    return-object p0
.end method
