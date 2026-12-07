.class public final synthetic Landroidx/compose/material3/o30;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:F

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/o30;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/o30;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/o30;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/o30;->d:J

    .line 12
    iput p7, p0, Landroidx/compose/material3/o30;->e:F

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/o30;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/o30;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/o30;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput p11, p0, Landroidx/compose/material3/o30;->i:I

    .line 22
    iput p12, p0, Landroidx/compose/material3/o30;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/o30;->a:I

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/o30;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/o30;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/compose/material3/o30;->d:J

    .line 9
    iget v6, p0, Landroidx/compose/material3/o30;->e:F

    .line 11
    iget-object v7, p0, Landroidx/compose/material3/o30;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget-object v8, p0, Landroidx/compose/material3/o30;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v9, p0, Landroidx/compose/material3/o30;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget v10, p0, Landroidx/compose/material3/o30;->i:I

    .line 19
    iget v11, p0, Landroidx/compose/material3/o30;->j:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/y30;->d(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
