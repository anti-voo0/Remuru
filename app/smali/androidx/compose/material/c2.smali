.class public final synthetic Landroidx/compose/material/c2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/l2;

.field public final synthetic b:Landroidx/compose/ui/unit/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/l2;Landroidx/compose/ui/unit/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/c2;->a:Landroidx/compose/material/l2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/c2;->b:Landroidx/compose/ui/unit/e;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/c2;->a:Landroidx/compose/material/l2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/c2;->b:Landroidx/compose/ui/unit/e;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/material/e2;->x(Landroidx/compose/material/l2;Landroidx/compose/ui/unit/e;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
