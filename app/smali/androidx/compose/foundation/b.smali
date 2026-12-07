.class public final synthetic Landroidx/compose/foundation/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/interaction/j;

.field public final synthetic b:Landroidx/compose/foundation/interaction/l$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/b;->a:Landroidx/compose/foundation/interaction/j;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/b;->b:Landroidx/compose/foundation/interaction/l$a;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/b;->a:Landroidx/compose/foundation/interaction/j;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/b;->b:Landroidx/compose/foundation/interaction/l$a;

    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    invoke-interface {v0, v1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p1
.end method
