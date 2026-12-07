.class public final synthetic Landroidx/compose/material/o1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material/l2;

.field public final synthetic b:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/l2;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/o1;->a:Landroidx/compose/material/l2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/o1;->b:Lkotlinx/coroutines/r0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/o1;->a:Landroidx/compose/material/l2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/o1;->b:Lkotlinx/coroutines/r0;

    .line 5
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material/e2;->z(Landroidx/compose/material/l2;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
