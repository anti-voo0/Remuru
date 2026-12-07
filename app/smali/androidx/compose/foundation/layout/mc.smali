.class public final synthetic Landroidx/compose/foundation/layout/mc;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/e$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/mc;->a:Landroidx/compose/ui/e$b;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/mc;->a:Landroidx/compose/ui/e$b;

    .line 3
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 5
    check-cast p2, Landroidx/compose/ui/unit/x;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/layout/pc$a;->a(Landroidx/compose/ui/e$b;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/unit/r;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
