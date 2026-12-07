.class public final synthetic Landroidx/compose/material3/hu;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlinx/coroutines/r0;

.field public final synthetic c:Landroidx/compose/material3/xv;


# direct methods
.method public synthetic constructor <init>(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/hu;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/hu;->b:Lkotlinx/coroutines/r0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/hu;->c:Landroidx/compose/material3/xv;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/hu;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/hu;->b:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/hu;->c:Landroidx/compose/material3/xv;

    .line 7
    check-cast p1, Landroidx/compose/ui/focus/v0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/ju;->o(ZLkotlinx/coroutines/r0;Landroidx/compose/material3/xv;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
