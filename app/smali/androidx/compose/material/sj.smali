.class public final synthetic Landroidx/compose/material/sj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/r0;

.field public final synthetic b:Landroidx/compose/foundation/gestures/x2;

.field public final synthetic c:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/sj;->a:Lkotlinx/coroutines/r0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/sj;->b:Landroidx/compose/foundation/gestures/x2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/sj;->c:Landroidx/compose/runtime/d9;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/sj;->a:Lkotlinx/coroutines/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/sj;->b:Landroidx/compose/foundation/gestures/x2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/sj;->c:Landroidx/compose/runtime/d9;

    .line 7
    check-cast p1, Lo0/g;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material/oj$m;->a(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;Lo0/g;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
