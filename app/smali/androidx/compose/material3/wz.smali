.class public final synthetic Landroidx/compose/material3/wz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/s00;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/material3/jy;

.field public final synthetic f:Landroidx/compose/foundation/interaction/j;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/wz;->a:Landroidx/compose/material3/s00;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wz;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/wz;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/wz;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/wz;->e:Landroidx/compose/material3/jy;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/wz;->f:Landroidx/compose/foundation/interaction/j;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/wz;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/wz;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p9, p0, Landroidx/compose/material3/wz;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/material3/wz;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/wz;->a:Landroidx/compose/material3/s00;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wz;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/wz;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/wz;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/wz;->e:Landroidx/compose/material3/jy;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/wz;->f:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/wz;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/wz;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v8, p0, Landroidx/compose/material3/wz;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/material3/wz;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/i00;->a(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
