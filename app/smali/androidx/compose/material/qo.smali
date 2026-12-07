.class public final synthetic Landroidx/compose/material/qo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/ui/text/v4;

.field public final synthetic c:Ljava/lang/Float;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/ui/text/v4;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/qo;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material/qo;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p4, p0, Landroidx/compose/material/qo;->c:Ljava/lang/Float;

    .line 10
    iput-object p5, p0, Landroidx/compose/material/qo;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p6, p0, Landroidx/compose/material/qo;->e:I

    .line 14
    iput p7, p0, Landroidx/compose/material/qo;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/qo;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material/qo;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iget-object v3, p0, Landroidx/compose/material/qo;->c:Ljava/lang/Float;

    .line 7
    iget-object v4, p0, Landroidx/compose/material/qo;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v5, p0, Landroidx/compose/material/qo;->e:I

    .line 11
    iget v6, p0, Landroidx/compose/material/qo;->f:I

    .line 13
    move-object v7, p1

    .line 14
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v8

    .line 22
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/yo;->d(JLandroidx/compose/ui/text/v4;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
