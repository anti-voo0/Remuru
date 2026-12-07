.class public final synthetic Landroidx/compose/foundation/text/u1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/w3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/w3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/u1;->a:Landroidx/compose/foundation/text/selection/w3;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/u1;->a:Landroidx/compose/foundation/text/selection/w3;

    .line 3
    check-cast p1, Landroidx/compose/runtime/saveable/h0;

    .line 5
    check-cast p2, Ljava/lang/Long;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v0, p1, v1, v2}, Landroidx/compose/foundation/text/y1;->u(Landroidx/compose/foundation/text/selection/w3;Landroidx/compose/runtime/saveable/h0;J)Ljava/lang/Long;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
