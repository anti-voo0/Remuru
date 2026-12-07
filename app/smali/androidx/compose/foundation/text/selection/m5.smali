.class public final synthetic Landroidx/compose/foundation/text/selection/m5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic b:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/m5;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/m5;->b:Landroidx/compose/runtime/e5;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/m5;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/m5;->b:Landroidx/compose/runtime/e5;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s5;->k(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)Lo0/g;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
