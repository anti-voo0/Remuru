.class public final synthetic Landroidx/compose/material3/internal/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/channels/p;

.field public final synthetic b:Landroidx/compose/foundation/shape/n;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/shape/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/d0;->a:Lkotlinx/coroutines/channels/p;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/d0;->b:Landroidx/compose/foundation/shape/n;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/d0;->a:Lkotlinx/coroutines/channels/p;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/d0;->b:Landroidx/compose/foundation/shape/n;

    .line 5
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method
