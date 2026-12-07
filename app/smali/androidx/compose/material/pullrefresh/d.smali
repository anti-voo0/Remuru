.class public final synthetic Landroidx/compose/material/pullrefresh/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/material/pullrefresh/r;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/material/pullrefresh/r;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/pullrefresh/d;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material/pullrefresh/d;->b:Landroidx/compose/material/pullrefresh/r;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/pullrefresh/d;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material/pullrefresh/d;->b:Landroidx/compose/material/pullrefresh/r;

    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result v3

    .line 11
    move-object v4, p2

    .line 12
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p3, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v5

    .line 20
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/pullrefresh/j;->f(JLandroidx/compose/material/pullrefresh/r;ZLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
