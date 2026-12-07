.class public final synthetic Landroidx/compose/material/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:Landroidx/compose/foundation/layout/g8;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/foundation/layout/qa;

.field public final synthetic g:Landroidx/compose/ui/g0;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/q0;->a:J

    .line 6
    iput-wide p3, p0, Landroidx/compose/material/q0;->b:J

    .line 8
    iput p5, p0, Landroidx/compose/material/q0;->c:F

    .line 10
    iput-object p6, p0, Landroidx/compose/material/q0;->d:Landroidx/compose/foundation/layout/g8;

    .line 12
    iput-object p7, p0, Landroidx/compose/material/q0;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p8, p0, Landroidx/compose/material/q0;->f:Landroidx/compose/foundation/layout/qa;

    .line 16
    iput-object p9, p0, Landroidx/compose/material/q0;->g:Landroidx/compose/ui/g0;

    .line 18
    iput-object p10, p0, Landroidx/compose/material/q0;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p11, p0, Landroidx/compose/material/q0;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material/q0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/q0;->a:J

    .line 3
    iget-wide v2, p0, Landroidx/compose/material/q0;->b:J

    .line 5
    iget v4, p0, Landroidx/compose/material/q0;->c:F

    .line 7
    iget-object v5, p0, Landroidx/compose/material/q0;->d:Landroidx/compose/foundation/layout/g8;

    .line 9
    iget-object v6, p0, Landroidx/compose/material/q0;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v7, p0, Landroidx/compose/material/q0;->f:Landroidx/compose/foundation/layout/qa;

    .line 13
    iget-object v8, p0, Landroidx/compose/material/q0;->g:Landroidx/compose/ui/g0;

    .line 15
    iget-object v9, p0, Landroidx/compose/material/q0;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v10, p0, Landroidx/compose/material/q0;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material/q0;->j:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/y0;->a(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
