.class public final synthetic Landroidx/compose/material3/k0;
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

.field public final synthetic i:Landroidx/compose/material3/r2;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/k0;->a:Lkotlin/jvm/functions/Function3;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/k0;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/k0;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/k0;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/k0;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/k0;->f:F

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/k0;->g:Landroidx/compose/foundation/layout/g8;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/k0;->h:Landroidx/compose/foundation/layout/qa;

    .line 20
    iput-object p11, p0, Landroidx/compose/material3/k0;->i:Landroidx/compose/material3/r2;

    .line 22
    iput p12, p0, Landroidx/compose/material3/k0;->j:I

    .line 24
    iput p13, p0, Landroidx/compose/material3/k0;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/k0;->a:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/k0;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/k0;->c:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-wide v4, v0, Landroidx/compose/material3/k0;->d:J

    .line 11
    iget-wide v6, v0, Landroidx/compose/material3/k0;->e:J

    .line 13
    iget v8, v0, Landroidx/compose/material3/k0;->f:F

    .line 15
    iget-object v9, v0, Landroidx/compose/material3/k0;->g:Landroidx/compose/foundation/layout/g8;

    .line 17
    iget-object v10, v0, Landroidx/compose/material3/k0;->h:Landroidx/compose/foundation/layout/qa;

    .line 19
    iget-object v11, v0, Landroidx/compose/material3/k0;->i:Landroidx/compose/material3/r2;

    .line 21
    iget v12, v0, Landroidx/compose/material3/k0;->j:I

    .line 23
    iget v13, v0, Landroidx/compose/material3/k0;->k:I

    .line 25
    move-object/from16 v14, p1

    .line 27
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 29
    move-object/from16 v15, p2

    .line 31
    check-cast v15, Ljava/lang/Integer;

    .line 33
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v15

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/p1;->p(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method
