.class public final synthetic Landroidx/compose/material/e3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/qa;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:F

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/e3;->a:Landroidx/compose/foundation/layout/qa;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/e3;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material/e3;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material/e3;->d:J

    .line 12
    iput p7, p0, Landroidx/compose/material/e3;->e:F

    .line 14
    iput-object p8, p0, Landroidx/compose/material/e3;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput p9, p0, Landroidx/compose/material/e3;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material/e3;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/e3;->a:Landroidx/compose/foundation/layout/qa;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/e3;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material/e3;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/compose/material/e3;->d:J

    .line 9
    iget v6, p0, Landroidx/compose/material/e3;->e:F

    .line 11
    iget-object v7, p0, Landroidx/compose/material/e3;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget v8, p0, Landroidx/compose/material/e3;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material/e3;->h:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/q3;->c(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
