.class public final synthetic Landroidx/compose/material/p1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:J

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/material/l2;

.field public final synthetic f:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/functions/Function2;JZLandroidx/compose/material/l2;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/p1;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material/p1;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material/p1;->c:J

    .line 10
    iput-boolean p5, p0, Landroidx/compose/material/p1;->d:Z

    .line 12
    iput-object p6, p0, Landroidx/compose/material/p1;->e:Landroidx/compose/material/l2;

    .line 14
    iput-object p7, p0, Landroidx/compose/material/p1;->f:Lkotlinx/coroutines/r0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/p1;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material/p1;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material/p1;->c:J

    .line 7
    iget-boolean v4, p0, Landroidx/compose/material/p1;->d:Z

    .line 9
    iget-object v5, p0, Landroidx/compose/material/p1;->e:Landroidx/compose/material/l2;

    .line 11
    iget-object v6, p0, Landroidx/compose/material/p1;->f:Lkotlinx/coroutines/r0;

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
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/e2;->s(FLkotlin/jvm/functions/Function2;JZLandroidx/compose/material/l2;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
