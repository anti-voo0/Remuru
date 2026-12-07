.class public final synthetic Landroidx/compose/material3/x60;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/ui/graphics/j5;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/compose/material3/v50;

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/v50;Lkotlin/jvm/functions/Function3;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/x60;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/x60;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/x60;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/x60;->d:Landroidx/compose/material3/v50;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/x60;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput p6, p0, Landroidx/compose/material3/x60;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/x60;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/x60;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/x60;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/x60;->d:Landroidx/compose/material3/v50;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/x60;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget v5, p0, Landroidx/compose/material3/x60;->f:I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v7

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/t70;->u(ZLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/v50;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
