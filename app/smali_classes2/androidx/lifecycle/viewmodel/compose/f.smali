.class public final synthetic Landroidx/lifecycle/viewmodel/compose/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/saveable/d0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/saveable/d0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/lifecycle/viewmodel/compose/f;->a:Landroidx/compose/runtime/saveable/d0;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/viewmodel/compose/f;->a:Landroidx/compose/runtime/saveable/d0;

    .line 3
    check-cast p1, Landroidx/compose/runtime/saveable/h0;

    .line 5
    check-cast p2, Landroidx/compose/runtime/e5;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/k;->b(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/e5;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
