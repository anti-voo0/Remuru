.class public final synthetic Landroidx/compose/foundation/text/input/internal/r5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/j6;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/j6;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r5;->a:Landroidx/compose/foundation/text/input/internal/j6;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r5;->a:Landroidx/compose/foundation/text/input/internal/j6;

    .line 3
    check-cast p1, Landroidx/compose/ui/platform/f1;

    .line 5
    check-cast p2, Landroidx/compose/ui/platform/g1;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6;->sc(Landroidx/compose/foundation/text/input/internal/j6;Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;)Z

    .line 10
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    return-object p1
.end method
