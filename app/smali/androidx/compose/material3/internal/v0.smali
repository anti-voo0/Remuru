.class public final synthetic Landroidx/compose/material3/internal/v0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Landroidx/compose/material3/o90;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Lkotlinx/coroutines/r0;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/runtime/e5;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/v0;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/v0;->b:Landroidx/compose/material3/o90;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/v0;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/internal/v0;->d:Lkotlinx/coroutines/r0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/internal/v0;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/internal/v0;->f:Landroidx/compose/runtime/e5;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/internal/v0;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput p8, p0, Landroidx/compose/material3/internal/v0;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/v0;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/v0;->b:Landroidx/compose/material3/o90;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/v0;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/internal/v0;->d:Lkotlinx/coroutines/r0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/internal/v0;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/internal/v0;->f:Landroidx/compose/runtime/e5;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/internal/v0;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget v7, p0, Landroidx/compose/material3/internal/v0;->h:I

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/internal/c1;->b(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
