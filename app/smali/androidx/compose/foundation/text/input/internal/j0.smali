.class public final synthetic Landroidx/compose/foundation/text/input/internal/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/r0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j0;->a:Landroidx/compose/foundation/text/input/internal/r0;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j0;->a:Landroidx/compose/foundation/text/input/internal/r0;

    .line 3
    check-cast p1, Landroidx/compose/ui/autofill/b0;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/internal/r0;->vc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/autofill/b0;)Z

    .line 8
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    return-object p1
.end method
