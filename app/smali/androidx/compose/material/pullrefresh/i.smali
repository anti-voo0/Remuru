.class public final synthetic Landroidx/compose/material/pullrefresh/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material/pullrefresh/r;

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/pullrefresh/r;JLandroidx/compose/ui/g0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pullrefresh/i;->a:Landroidx/compose/material/pullrefresh/r;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material/pullrefresh/i;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material/pullrefresh/i;->c:Landroidx/compose/ui/g0;

    .line 10
    iput p5, p0, Landroidx/compose/material/pullrefresh/i;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/pullrefresh/i;->a:Landroidx/compose/material/pullrefresh/r;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material/pullrefresh/i;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material/pullrefresh/i;->c:Landroidx/compose/ui/g0;

    .line 7
    iget v4, p0, Landroidx/compose/material/pullrefresh/i;->d:I

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v6

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/pullrefresh/j;->e(Landroidx/compose/material/pullrefresh/r;JLandroidx/compose/ui/g0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
