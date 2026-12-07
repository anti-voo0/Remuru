.class public final synthetic Landroidx/compose/material3/pulltorefresh/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/pulltorefresh/i;

.field public final synthetic b:Landroidx/compose/material3/pulltorefresh/s;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/f;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/f;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/pulltorefresh/f;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/f;->d:Landroidx/compose/ui/g0;

    .line 12
    iput p5, p0, Landroidx/compose/material3/pulltorefresh/f;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/pulltorefresh/f;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-wide p7, p0, Landroidx/compose/material3/pulltorefresh/f;->g:J

    .line 18
    iput p9, p0, Landroidx/compose/material3/pulltorefresh/f;->h:F

    .line 20
    iput-object p10, p0, Landroidx/compose/material3/pulltorefresh/f;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput p11, p0, Landroidx/compose/material3/pulltorefresh/f;->j:I

    .line 24
    iput p12, p0, Landroidx/compose/material3/pulltorefresh/f;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/f;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/f;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/pulltorefresh/f;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/pulltorefresh/f;->d:Landroidx/compose/ui/g0;

    .line 9
    iget v4, p0, Landroidx/compose/material3/pulltorefresh/f;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/pulltorefresh/f;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v6, p0, Landroidx/compose/material3/pulltorefresh/f;->g:J

    .line 15
    iget v8, p0, Landroidx/compose/material3/pulltorefresh/f;->h:F

    .line 17
    iget-object v9, p0, Landroidx/compose/material3/pulltorefresh/f;->i:Lkotlin/jvm/functions/Function3;

    .line 19
    iget v10, p0, Landroidx/compose/material3/pulltorefresh/f;->j:I

    .line 21
    iget v11, p0, Landroidx/compose/material3/pulltorefresh/f;->k:I

    .line 23
    move-object v12, p1

    .line 24
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 26
    move-object/from16 p1, p2

    .line 28
    check-cast p1, Ljava/lang/Integer;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v13

    .line 34
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/pulltorefresh/i;->a(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method
