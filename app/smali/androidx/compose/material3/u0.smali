.class public final synthetic Landroidx/compose/material3/u0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function3;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/foundation/layout/g8;

.field public final synthetic h:Landroidx/compose/foundation/layout/qa;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/u0;->a:Lkotlin/jvm/functions/Function3;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/u0;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/u0;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/u0;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/u0;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/u0;->f:F

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/u0;->g:Landroidx/compose/foundation/layout/g8;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/u0;->h:Landroidx/compose/foundation/layout/qa;

    .line 20
    iput p11, p0, Landroidx/compose/material3/u0;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material3/u0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u0;->a:Lkotlin/jvm/functions/Function3;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/u0;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/u0;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/u0;->d:J

    .line 9
    iget-wide v5, p0, Landroidx/compose/material3/u0;->e:J

    .line 11
    iget v7, p0, Landroidx/compose/material3/u0;->f:F

    .line 13
    iget-object v8, p0, Landroidx/compose/material3/u0;->g:Landroidx/compose/foundation/layout/g8;

    .line 15
    iget-object v9, p0, Landroidx/compose/material3/u0;->h:Landroidx/compose/foundation/layout/qa;

    .line 17
    iget v10, p0, Landroidx/compose/material3/u0;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material3/u0;->j:I

    .line 21
    move-object v12, p1

    .line 22
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 24
    move-object/from16 p1, p2

    .line 26
    check-cast p1, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v13

    .line 32
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/p1;->F(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
