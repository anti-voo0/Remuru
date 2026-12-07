.class public final synthetic Landroidx/compose/material/i3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/i3;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material/i3;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material/i3;->c:J

    .line 10
    iput p6, p0, Landroidx/compose/material/i3;->d:F

    .line 12
    iput-object p7, p0, Landroidx/compose/material/i3;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput p8, p0, Landroidx/compose/material/i3;->f:I

    .line 16
    iput p9, p0, Landroidx/compose/material/i3;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/i3;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material/i3;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material/i3;->c:J

    .line 7
    iget v5, p0, Landroidx/compose/material/i3;->d:F

    .line 9
    iget-object v6, p0, Landroidx/compose/material/i3;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget v7, p0, Landroidx/compose/material/i3;->f:I

    .line 13
    iget v8, p0, Landroidx/compose/material/i3;->g:I

    .line 15
    move-object v9, p1

    .line 16
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v10

    .line 24
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/q3;->a(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
