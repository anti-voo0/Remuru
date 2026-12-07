.class public final synthetic Landroidx/compose/material/ro;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Z

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(FJLkotlin/jvm/functions/Function2;ZJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/ro;->a:F

    .line 6
    iput-wide p2, p0, Landroidx/compose/material/ro;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material/ro;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-boolean p5, p0, Landroidx/compose/material/ro;->d:Z

    .line 12
    iput-wide p6, p0, Landroidx/compose/material/ro;->e:J

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/ro;->a:F

    .line 3
    iget-wide v1, p0, Landroidx/compose/material/ro;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material/ro;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-boolean v4, p0, Landroidx/compose/material/ro;->d:Z

    .line 9
    iget-wide v5, p0, Landroidx/compose/material/ro;->e:J

    .line 11
    move-object v7, p1

    .line 12
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v8

    .line 20
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/yo$a;->j(FJLkotlin/jvm/functions/Function2;ZJLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
