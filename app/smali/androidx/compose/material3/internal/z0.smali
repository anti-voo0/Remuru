.class public final synthetic Landroidx/compose/material3/internal/z0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lkotlinx/coroutines/r0;

.field public final synthetic c:Landroidx/compose/material3/o90;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/z0;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/z0;->b:Lkotlinx/coroutines/r0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/z0;->c:Landroidx/compose/material3/o90;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/z0;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/z0;->b:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/z0;->c:Landroidx/compose/material3/o90;

    .line 7
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/internal/c1;->d(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
