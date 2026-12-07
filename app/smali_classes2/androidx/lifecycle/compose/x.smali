.class public final Landroidx/lifecycle/compose/x;
.super Ljava/lang/Object;
.source "LifecycleExt.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/lifecycle/d0;",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/lifecycle/d0$b;",
        "a",
        "(Landroidx/lifecycle/d0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "lifecycle-runtime-compose_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/lifecycle/d0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 3
    .param p0    # Landroidx/lifecycle/d0;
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
            "Landroidx/lifecycle/d0;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/lifecycle/d0$b;",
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
    const-string v0, "androidx.lifecycle.compose.currentStateAsState (LifecycleExt.kt:32)"

    .line 9
    const v1, -0x70cb1500

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->e()Lkotlinx/coroutines/flow/x0;

    .line 19
    move-result-object p0

    .line 20
    const/4 p2, 0x1

    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p0, v0, p1, v1, p2}, Landroidx/compose/runtime/t8;->b(Lkotlinx/coroutines/flow/x0;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method
