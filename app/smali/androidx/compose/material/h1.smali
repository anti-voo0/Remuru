.class public final synthetic Landroidx/compose/material/h1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material/l2;

.field public final synthetic c:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material/l2;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/h1;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/h1;->b:Landroidx/compose/material/l2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/h1;->c:Lkotlinx/coroutines/r0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/h1;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/h1;->b:Landroidx/compose/material/l2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/h1;->c:Lkotlinx/coroutines/r0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material/e2;->q(ZLandroidx/compose/material/l2;Lkotlinx/coroutines/r0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
