.class public final synthetic Landroidx/compose/material/o0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/foundation/layout/qa;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/o0;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/o0;->b:Landroidx/compose/foundation/layout/qa;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/o0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/o0;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/o0;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material/o0;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material/o0;->g:J

    .line 18
    iput p10, p0, Landroidx/compose/material/o0;->h:F

    .line 20
    iput p11, p0, Landroidx/compose/material/o0;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material/o0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/o0;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/o0;->b:Landroidx/compose/foundation/layout/qa;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/o0;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/o0;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/o0;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget-wide v5, p0, Landroidx/compose/material/o0;->f:J

    .line 13
    iget-wide v7, p0, Landroidx/compose/material/o0;->g:J

    .line 15
    iget v9, p0, Landroidx/compose/material/o0;->h:F

    .line 17
    iget v10, p0, Landroidx/compose/material/o0;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material/o0;->j:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/y0;->h(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
