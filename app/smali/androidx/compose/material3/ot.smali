.class public final synthetic Landroidx/compose/material3/ot;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function3;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Landroidx/compose/foundation/layout/qa;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/ot;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ot;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ot;->c:Lkotlin/jvm/functions/Function3;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ot;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ot;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ot;->f:Landroidx/compose/foundation/layout/qa;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/ot;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput p8, p0, Landroidx/compose/material3/ot;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ot;->a:I

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ot;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ot;->c:Lkotlin/jvm/functions/Function3;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ot;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ot;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ot;->f:Landroidx/compose/foundation/layout/qa;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/ot;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget v7, p0, Landroidx/compose/material3/ot;->h:I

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
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/qt;->a(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
