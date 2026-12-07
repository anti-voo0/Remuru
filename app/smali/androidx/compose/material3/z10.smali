.class public final synthetic Landroidx/compose/material3/z10;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/m20;

.field public final synthetic b:Lkotlin/jvm/functions/Function3;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/z10;->a:Landroidx/compose/material3/m20;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/z10;->b:Lkotlin/jvm/functions/Function3;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/z10;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/z10;->d:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/z10;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/z10;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/z10;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput p8, p0, Landroidx/compose/material3/z10;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/z10;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/z10;->a:Landroidx/compose/material3/m20;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/z10;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/z10;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/z10;->d:Z

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/z10;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/z10;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/z10;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget v7, p0, Landroidx/compose/material3/z10;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/z10;->i:I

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
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/f20;->i(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
