.class public final synthetic Landroidx/compose/foundation/text/w7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;

.field public final synthetic b:Landroidx/compose/foundation/interaction/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;Landroidx/compose/foundation/interaction/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/w7;->a:Landroidx/compose/runtime/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/w7;->b:Landroidx/compose/foundation/interaction/j;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/w7;->a:Landroidx/compose/runtime/e5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/w7;->b:Landroidx/compose/foundation/interaction/j;

    .line 5
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 7
    new-instance p1, Landroidx/compose/foundation/text/y7$b;

    .line 9
    invoke-direct {p1, v0, v1}, Landroidx/compose/foundation/text/y7$b;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/foundation/interaction/j;)V

    .line 12
    return-object p1
.end method
