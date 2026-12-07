.class public final synthetic Landroidx/compose/material/r0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/foundation/layout/g8;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/r0;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material/r0;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material/r0;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/material/r0;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput p7, p0, Landroidx/compose/material/r0;->e:F

    .line 14
    iput-object p8, p0, Landroidx/compose/material/r0;->f:Landroidx/compose/foundation/layout/g8;

    .line 16
    iput-object p9, p0, Landroidx/compose/material/r0;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput p10, p0, Landroidx/compose/material/r0;->h:I

    .line 20
    iput p11, p0, Landroidx/compose/material/r0;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/r0;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material/r0;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material/r0;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/material/r0;->d:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget v6, p0, Landroidx/compose/material/r0;->e:F

    .line 11
    iget-object v7, p0, Landroidx/compose/material/r0;->f:Landroidx/compose/foundation/layout/g8;

    .line 13
    iget-object v8, p0, Landroidx/compose/material/r0;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget v9, p0, Landroidx/compose/material/r0;->h:I

    .line 17
    iget v10, p0, Landroidx/compose/material/r0;->i:I

    .line 19
    move-object v11, p1

    .line 20
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v12

    .line 28
    invoke-static/range {v0 .. v12}, Landroidx/compose/material/y0;->f(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
