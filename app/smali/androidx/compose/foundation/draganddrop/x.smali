.class public final synthetic Landroidx/compose/foundation/draganddrop/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/draganddrop/y;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/draganddrop/y;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/draganddrop/x;->a:Landroidx/compose/foundation/draganddrop/y;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/x;->a:Landroidx/compose/foundation/draganddrop/y;

    .line 3
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/foundation/draganddrop/y;->rc(Landroidx/compose/foundation/draganddrop/y;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
