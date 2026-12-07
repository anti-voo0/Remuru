.class public final synthetic Landroidx/compose/runtime/snapshots/n0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/snapshots/q0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/snapshots/q0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/snapshots/n0;->a:Landroidx/compose/runtime/snapshots/q0;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/n0;->a:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    check-cast p1, Ljava/util/Set;

    .line 5
    check-cast p2, Landroidx/compose/runtime/snapshots/m;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/runtime/snapshots/q0;->b(Landroidx/compose/runtime/snapshots/q0;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
