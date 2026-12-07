.class public final synthetic Landroidx/compose/material/v3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material/q4;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/graphics/j5;

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:Landroidx/compose/ui/g0;

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/q4;ZLandroidx/compose/ui/graphics/j5;FJJFLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/v3;->a:Landroidx/compose/material/q4;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/v3;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/v3;->c:Landroidx/compose/ui/graphics/j5;

    .line 10
    iput p4, p0, Landroidx/compose/material/v3;->d:F

    .line 12
    iput-wide p5, p0, Landroidx/compose/material/v3;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material/v3;->f:J

    .line 16
    iput p9, p0, Landroidx/compose/material/v3;->g:F

    .line 18
    iput-object p10, p0, Landroidx/compose/material/v3;->h:Landroidx/compose/ui/g0;

    .line 20
    iput-object p11, p0, Landroidx/compose/material/v3;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput p12, p0, Landroidx/compose/material/v3;->j:I

    .line 24
    iput p13, p0, Landroidx/compose/material/v3;->k:I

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
    iget-object v1, v0, Landroidx/compose/material/v3;->a:Landroidx/compose/material/q4;

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material/v3;->b:Z

    .line 7
    iget-object v3, v0, Landroidx/compose/material/v3;->c:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget v4, v0, Landroidx/compose/material/v3;->d:F

    .line 11
    iget-wide v5, v0, Landroidx/compose/material/v3;->e:J

    .line 13
    iget-wide v7, v0, Landroidx/compose/material/v3;->f:J

    .line 15
    iget v9, v0, Landroidx/compose/material/v3;->g:F

    .line 17
    iget-object v10, v0, Landroidx/compose/material/v3;->h:Landroidx/compose/ui/g0;

    .line 19
    iget-object v11, v0, Landroidx/compose/material/v3;->i:Lkotlin/jvm/functions/Function3;

    .line 21
    iget v12, v0, Landroidx/compose/material/v3;->j:I

    .line 23
    iget v13, v0, Landroidx/compose/material/v3;->k:I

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
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/i4;->g(Landroidx/compose/material/q4;ZLandroidx/compose/ui/graphics/j5;FJJFLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method
