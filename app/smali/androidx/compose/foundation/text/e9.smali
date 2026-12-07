.class public final synthetic Landroidx/compose/foundation/text/e9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/g9;

.field public final synthetic b:Landroidx/compose/ui/text/f$e;

.field public final synthetic c:Landroidx/compose/ui/platform/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/platform/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/e9;->a:Landroidx/compose/foundation/text/g9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/e9;->b:Landroidx/compose/ui/text/f$e;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/e9;->c:Landroidx/compose/ui/platform/e5;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/e9;->a:Landroidx/compose/foundation/text/g9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/e9;->b:Landroidx/compose/ui/text/f$e;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/e9;->c:Landroidx/compose/ui/platform/e5;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/g9;->e(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/platform/e5;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
