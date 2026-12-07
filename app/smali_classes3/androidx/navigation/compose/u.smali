.class public final Landroidx/navigation/compose/u;
.super Ljava/lang/Object;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "androidx/navigation/compose/v",
        "androidx/navigation/compose/z"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/navigation/y0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 0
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
    invoke-static {p0, p1, p2}, Landroidx/navigation/compose/v;->a(Landroidx/navigation/y0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b([Landroidx/navigation/t3;Landroidx/compose/runtime/h0;I)Landroidx/navigation/t2;
    .locals 0
    .param p0    # [Landroidx/navigation/t3;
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
            "([",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/navigation/t2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/navigation/compose/z;->h([Landroidx/navigation/t3;Landroidx/compose/runtime/h0;I)Landroidx/navigation/t2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
