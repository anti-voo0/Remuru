.class public final synthetic Landroidx/compose/material3/q20;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/material3/o20;

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/q20;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/q20;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/q20;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/q20;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/q20;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/q20;->f:Landroidx/compose/material3/o20;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/q20;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput p8, p0, Landroidx/compose/material3/q20;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/q20;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/q20;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/q20;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/q20;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/q20;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/q20;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/q20;->f:Landroidx/compose/material3/o20;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/q20;->g:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget v7, p0, Landroidx/compose/material3/q20;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/q20;->i:I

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
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/s20;->b(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
