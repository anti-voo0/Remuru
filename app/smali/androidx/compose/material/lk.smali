.class public final synthetic Landroidx/compose/material/lk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material/tj;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/lk;->a:Landroidx/compose/material/tj;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/lk;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/lk;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/lk;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-wide p5, p0, Landroidx/compose/material/lk;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material/lk;->f:J

    .line 16
    iput-wide p9, p0, Landroidx/compose/material/lk;->g:J

    .line 18
    iput p11, p0, Landroidx/compose/material/lk;->h:F

    .line 20
    iput p12, p0, Landroidx/compose/material/lk;->i:I

    .line 22
    iput p13, p0, Landroidx/compose/material/lk;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/lk;->a:Landroidx/compose/material/tj;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/lk;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material/lk;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material/lk;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-wide v5, v0, Landroidx/compose/material/lk;->e:J

    .line 13
    iget-wide v7, v0, Landroidx/compose/material/lk;->f:J

    .line 15
    iget-wide v9, v0, Landroidx/compose/material/lk;->g:J

    .line 17
    iget v11, v0, Landroidx/compose/material/lk;->h:F

    .line 19
    iget v12, v0, Landroidx/compose/material/lk;->i:I

    .line 21
    iget v13, v0, Landroidx/compose/material/lk;->j:I

    .line 23
    move-object/from16 v14, p1

    .line 25
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 27
    move-object/from16 v15, p2

    .line 29
    check-cast v15, Ljava/lang/Integer;

    .line 31
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 34
    move-result v15

    .line 35
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/uk;->a(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 38
    move-result-object v1

    .line 39
    return-object v1
.end method
