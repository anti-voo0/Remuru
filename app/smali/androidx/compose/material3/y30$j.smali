.class final Landroidx/compose/material3/y30$j;
.super Ljava/lang/Object;
.source "TabRow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/y30;->E(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Ljava/util/List<",
        "+",
        "Landroidx/compose/material3/f30;",
        ">;",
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
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/y30$j;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/util/List;Landroidx/compose/runtime/h0;I)V
    .locals 8
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.TabRow.<anonymous> (TabRow.kt:1340)"

    .line 9
    const v1, 0x360b2308

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget p3, p0, Landroidx/compose/material3/y30$j;->a:I

    .line 18
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v0

    .line 22
    if-ge p3, v0, :cond_1

    .line 24
    const p3, 0x1a02cad6

    .line 27
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 30
    sget-object v0, Landroidx/compose/material3/k30;->a:Landroidx/compose/material3/k30;

    .line 32
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 34
    iget v1, p0, Landroidx/compose/material3/y30$j;->a:I

    .line 36
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroidx/compose/material3/f30;

    .line 42
    invoke-virtual {v0, p3, p1}, Landroidx/compose/material3/k30;->t(Landroidx/compose/ui/g0;Landroidx/compose/material3/f30;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x0

    .line 47
    const-wide/16 v3, 0x0

    .line 49
    const/16 v6, 0xc00

    .line 51
    const/4 v7, 0x6

    .line 52
    move-object v5, p2

    .line 53
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/material3/k30;->h(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 56
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v5, p2

    .line 61
    const p1, 0x1a05327a

    .line 64
    invoke-interface {v5, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 67
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 70
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 79
    :cond_2
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/util/List;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/y30$j;->d(Ljava/util/List;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
