.class public final synthetic Landroidx/compose/material3/c90;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Lkotlin/jvm/functions/Function3;

.field public final synthetic c:Landroidx/compose/material3/o90;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/c90;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/c90;->b:Lkotlin/jvm/functions/Function3;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/c90;->c:Landroidx/compose/material3/o90;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/c90;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/c90;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/c90;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/c90;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput p8, p0, Landroidx/compose/material3/c90;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/c90;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/c90;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/c90;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/c90;->c:Landroidx/compose/material3/o90;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/c90;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/c90;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/c90;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/c90;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget v7, p0, Landroidx/compose/material3/c90;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/c90;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/i90;->h(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
