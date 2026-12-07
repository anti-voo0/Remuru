.class public final synthetic Landroidx/compose/foundation/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/a0;

.field public final synthetic b:Landroidx/compose/ui/graphics/drawscope/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/a0;Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/z;->a:Landroidx/compose/foundation/a0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/z;->b:Landroidx/compose/ui/graphics/drawscope/c;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/z;->a:Landroidx/compose/foundation/a0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/z;->b:Landroidx/compose/ui/graphics/drawscope/c;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/a0;->gc(Landroidx/compose/foundation/a0;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
