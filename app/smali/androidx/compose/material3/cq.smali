.class public final synthetic Landroidx/compose/material3/cq;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Lkotlin/jvm/functions/Function3;

.field public final synthetic e:Landroidx/compose/foundation/layout/qa;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/cq;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/cq;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/cq;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/material3/cq;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    iput-object p7, p0, Landroidx/compose/material3/cq;->e:Landroidx/compose/foundation/layout/qa;

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/cq;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput p9, p0, Landroidx/compose/material3/cq;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material3/cq;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cq;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/cq;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/cq;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/material3/cq;->d:Lkotlin/jvm/functions/Function3;

    .line 9
    iget-object v6, p0, Landroidx/compose/material3/cq;->e:Landroidx/compose/foundation/layout/qa;

    .line 11
    iget-object v7, p0, Landroidx/compose/material3/cq;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget v8, p0, Landroidx/compose/material3/cq;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material3/cq;->h:I

    .line 17
    move-object v10, p1

    .line 18
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v11

    .line 26
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/gq;->g(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
