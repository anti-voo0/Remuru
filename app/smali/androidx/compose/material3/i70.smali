.class public final synthetic Landroidx/compose/material3/i70;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/r0;

.field public final synthetic b:Landroidx/compose/material3/k;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/runtime/e5;

.field public final synthetic f:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/k;FZLandroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/i70;->a:Lkotlinx/coroutines/r0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/i70;->b:Landroidx/compose/material3/k;

    .line 8
    iput p3, p0, Landroidx/compose/material3/i70;->c:F

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/i70;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/i70;->e:Landroidx/compose/runtime/e5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/i70;->f:Landroidx/compose/runtime/e5;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i70;->a:Lkotlinx/coroutines/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/i70;->b:Landroidx/compose/material3/k;

    .line 5
    iget v2, p0, Landroidx/compose/material3/i70;->c:F

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/i70;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/i70;->e:Landroidx/compose/runtime/e5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/i70;->f:Landroidx/compose/runtime/e5;

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/t70;->E(Lkotlinx/coroutines/r0;Landroidx/compose/material3/k;FZLandroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;)Z

    .line 16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    return-object v0
.end method
