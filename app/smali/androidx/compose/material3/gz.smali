.class public final synthetic Landroidx/compose/material3/gz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material3/ct;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material3/ct;JJJJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/gz;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/gz;->b:Landroidx/compose/material3/ct;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/gz;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/gz;->d:J

    .line 12
    iput-wide p7, p0, Landroidx/compose/material3/gz;->e:J

    .line 14
    iput-wide p9, p0, Landroidx/compose/material3/gz;->f:J

    .line 16
    iput p11, p0, Landroidx/compose/material3/gz;->g:F

    .line 18
    iput p12, p0, Landroidx/compose/material3/gz;->h:F

    .line 20
    iput-object p13, p0, Landroidx/compose/material3/gz;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p14, p0, Landroidx/compose/material3/gz;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/material3/gz;->a:F

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/gz;->b:Landroidx/compose/material3/ct;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/gz;->c:J

    .line 9
    iget-wide v5, v0, Landroidx/compose/material3/gz;->d:J

    .line 11
    iget-wide v7, v0, Landroidx/compose/material3/gz;->e:J

    .line 13
    iget-wide v9, v0, Landroidx/compose/material3/gz;->f:J

    .line 15
    iget v11, v0, Landroidx/compose/material3/gz;->g:F

    .line 17
    iget v12, v0, Landroidx/compose/material3/gz;->h:F

    .line 19
    iget-object v13, v0, Landroidx/compose/material3/gz;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v14, v0, Landroidx/compose/material3/gz;->j:Lkotlin/jvm/functions/Function3;

    .line 23
    move-object/from16 v15, p1

    .line 25
    check-cast v15, Landroidx/compose/ui/graphics/drawscope/f;

    .line 27
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/jz;->i(FLandroidx/compose/material3/ct;JJJJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 30
    move-result-object v1

    .line 31
    return-object v1
.end method
