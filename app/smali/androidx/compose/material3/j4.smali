.class public final synthetic Landroidx/compose/material3/j4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/ui/graphics/j5;

.field public final synthetic c:Landroidx/compose/material3/e4;

.field public final synthetic d:Landroidx/compose/material3/g4;

.field public final synthetic e:Landroidx/compose/foundation/l1;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Landroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j4;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j4;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/j4;->c:Landroidx/compose/material3/e4;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/j4;->d:Landroidx/compose/material3/g4;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/j4;->e:Landroidx/compose/foundation/l1;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/j4;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput p7, p0, Landroidx/compose/material3/j4;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/material3/j4;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j4;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/j4;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/j4;->c:Landroidx/compose/material3/e4;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/j4;->d:Landroidx/compose/material3/g4;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/j4;->e:Landroidx/compose/foundation/l1;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/j4;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget v6, p0, Landroidx/compose/material3/j4;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/material3/j4;->h:I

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
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/n4;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e4;Landroidx/compose/material3/g4;Landroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
