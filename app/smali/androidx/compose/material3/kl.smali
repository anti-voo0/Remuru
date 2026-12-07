.class public final synthetic Landroidx/compose/material3/kl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:Lkotlinx/coroutines/r0;

.field public final synthetic c:Landroidx/compose/material3/sx;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/kl;->a:Landroidx/compose/material3/sx;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/kl;->b:Lkotlinx/coroutines/r0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/kl;->c:Landroidx/compose/material3/sx;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/kl;->a:Landroidx/compose/material3/sx;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/kl;->b:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/kl;->c:Landroidx/compose/material3/sx;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/el$l$a;->j(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;)Z

    .line 10
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    return-object v0
.end method
