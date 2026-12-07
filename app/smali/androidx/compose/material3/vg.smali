.class public final synthetic Landroidx/compose/material3/vg;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/ui/graphics/j5;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:Landroidx/compose/material3/ng;

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/vg;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vg;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vg;->c:Landroidx/compose/ui/graphics/j5;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/vg;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/vg;->e:J

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/vg;->f:Landroidx/compose/material3/ng;

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/vg;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/vg;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p11, p0, Landroidx/compose/material3/vg;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material3/vg;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/vg;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/vg;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/vg;->c:Landroidx/compose/ui/graphics/j5;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/vg;->d:J

    .line 9
    iget-wide v5, p0, Landroidx/compose/material3/vg;->e:J

    .line 11
    iget-object v7, p0, Landroidx/compose/material3/vg;->f:Landroidx/compose/material3/ng;

    .line 13
    iget-object v8, p0, Landroidx/compose/material3/vg;->g:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget-object v9, p0, Landroidx/compose/material3/vg;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v10, p0, Landroidx/compose/material3/vg;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material3/vg;->j:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/xg;->a(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
