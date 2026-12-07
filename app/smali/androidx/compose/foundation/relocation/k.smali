.class public final synthetic Landroidx/compose/foundation/relocation/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/relocation/l;

.field public final synthetic b:Landroidx/compose/ui/layout/j0;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/relocation/k;->a:Landroidx/compose/foundation/relocation/l;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/relocation/k;->b:Landroidx/compose/ui/layout/j0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/relocation/k;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/relocation/k;->a:Landroidx/compose/foundation/relocation/l;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/relocation/k;->b:Landroidx/compose/ui/layout/j0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/relocation/k;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/relocation/l;->gc(Landroidx/compose/foundation/relocation/l;Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;)Lo0/j;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
