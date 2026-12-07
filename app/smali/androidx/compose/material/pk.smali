.class public final synthetic Landroidx/compose/material/pk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pk;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/pk;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/pk;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/pk;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-wide p5, p0, Landroidx/compose/material/pk;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material/pk;->f:J

    .line 16
    iput p9, p0, Landroidx/compose/material/pk;->g:F

    .line 18
    iput-object p10, p0, Landroidx/compose/material/pk;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput p11, p0, Landroidx/compose/material/pk;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material/pk;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/pk;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/pk;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/pk;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material/pk;->d:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget-wide v4, p0, Landroidx/compose/material/pk;->e:J

    .line 11
    iget-wide v6, p0, Landroidx/compose/material/pk;->f:J

    .line 13
    iget v8, p0, Landroidx/compose/material/pk;->g:F

    .line 15
    iget-object v9, p0, Landroidx/compose/material/pk;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget v10, p0, Landroidx/compose/material/pk;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material/pk;->j:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/uk;->j(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
