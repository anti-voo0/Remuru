.class public final synthetic Landroidx/compose/material3/q9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/r0;

.field public final synthetic b:Landroidx/compose/runtime/e5;

.field public final synthetic c:Landroidx/compose/foundation/lazy/o1;

.field public final synthetic d:Lkotlin/ranges/IntRange;

.field public final synthetic e:Landroidx/compose/material3/internal/l1;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/lazy/o1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/internal/l1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/q9;->a:Lkotlinx/coroutines/r0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/q9;->b:Landroidx/compose/runtime/e5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/q9;->c:Landroidx/compose/foundation/lazy/o1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/q9;->d:Lkotlin/ranges/IntRange;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/q9;->e:Landroidx/compose/material3/internal/l1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/q9;->a:Lkotlinx/coroutines/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/q9;->b:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/q9;->c:Landroidx/compose/foundation/lazy/o1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/q9;->d:Lkotlin/ranges/IntRange;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/q9;->e:Landroidx/compose/material3/internal/l1;

    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result v5

    .line 17
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/l9$i;->d(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/lazy/o1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/internal/l1;I)Lkotlin/Unit;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
