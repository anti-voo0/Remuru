.class public final synthetic Landroidx/compose/animation/core/n1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/j1;

.field public final synthetic b:Landroidx/compose/animation/core/j1$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/j1;Landroidx/compose/animation/core/j1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/n1;->a:Landroidx/compose/animation/core/j1;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/n1;->b:Landroidx/compose/animation/core/j1$a;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n1;->a:Landroidx/compose/animation/core/j1;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/n1;->b:Landroidx/compose/animation/core/j1$a;

    .line 5
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/animation/core/o1;->b(Landroidx/compose/animation/core/j1;Landroidx/compose/animation/core/j1$a;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
