.class final Landroidx/compose/material3/q80$b;
.super Ljava/lang/Object;
.source "AppBarDsl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/q80;->b(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/q80;


# direct methods
.method constructor <init>(Landroidx/compose/material3/q80;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/q80$b;->a:Landroidx/compose/material3/q80;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 11
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material3.ToggleableAppBarItem.AppbarContent.<anonymous> (AppBarDsl.kt:201)"

    .line 26
    const v2, 0x295df3ad

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/q80$b;->a:Landroidx/compose/material3/q80;

    .line 34
    invoke-static {p2}, Landroidx/compose/material3/q80;->i(Landroidx/compose/material3/q80;)Z

    .line 37
    move-result v0

    .line 38
    iget-object p2, p0, Landroidx/compose/material3/q80$b;->a:Landroidx/compose/material3/q80;

    .line 40
    invoke-static {p2}, Landroidx/compose/material3/q80;->m(Landroidx/compose/material3/q80;)Lkotlin/jvm/functions/Function1;

    .line 43
    move-result-object v1

    .line 44
    iget-object p2, p0, Landroidx/compose/material3/q80$b;->a:Landroidx/compose/material3/q80;

    .line 46
    invoke-static {p2}, Landroidx/compose/material3/q80;->j(Landroidx/compose/material3/q80;)Z

    .line 49
    move-result v3

    .line 50
    iget-object p2, p0, Landroidx/compose/material3/q80$b;->a:Landroidx/compose/material3/q80;

    .line 52
    invoke-static {p2}, Landroidx/compose/material3/q80;->k(Landroidx/compose/material3/q80;)Lkotlin/jvm/functions/Function2;

    .line 55
    move-result-object v7

    .line 56
    const/4 v9, 0x0

    .line 57
    const/16 v10, 0x74

    .line 59
    const/4 v2, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v6, 0x0

    .line 63
    move-object v8, p1

    .line 64
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ei;->J(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 67
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 76
    :cond_2
    return-void

    .line 77
    :cond_3
    move-object v8, p1

    .line 78
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 81
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/q80$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
