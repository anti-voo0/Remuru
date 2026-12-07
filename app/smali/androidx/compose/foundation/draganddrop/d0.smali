.class public final synthetic Landroidx/compose/foundation/draganddrop/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/draganddrop/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/draganddrop/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/draganddrop/d0;->a:Landroidx/compose/foundation/draganddrop/e;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/d0;->a:Landroidx/compose/foundation/draganddrop/e;

    .line 3
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/draganddrop/e;->f(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
