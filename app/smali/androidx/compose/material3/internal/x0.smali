.class public final synthetic Landroidx/compose/material3/internal/x0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Landroidx/compose/material3/o90;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/x0;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/x0;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/x0;->c:Landroidx/compose/material3/o90;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/internal/x0;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/internal/x0;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/internal/x0;->f:Z

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material3/internal/x0;->g:Z

    .line 18
    iput-boolean p8, p0, Landroidx/compose/material3/internal/x0;->h:Z

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/internal/x0;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput p10, p0, Landroidx/compose/material3/internal/x0;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/internal/x0;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/x0;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/x0;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/x0;->c:Landroidx/compose/material3/o90;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/internal/x0;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/internal/x0;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/internal/x0;->f:Z

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material3/internal/x0;->g:Z

    .line 15
    iget-boolean v7, p0, Landroidx/compose/material3/internal/x0;->h:Z

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/internal/x0;->i:Lkotlin/jvm/functions/Function2;

    .line 19
    iget v9, p0, Landroidx/compose/material3/internal/x0;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/internal/x0;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/internal/c1;->f(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
