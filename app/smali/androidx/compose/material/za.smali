.class public final synthetic Landroidx/compose/material/za;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/uq;

.field public final synthetic b:Landroidx/compose/ui/node/h2;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/runtime/c5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/uq;Landroidx/compose/ui/node/h2;ILandroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/za;->a:Landroidx/compose/material/uq;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/za;->b:Landroidx/compose/ui/node/h2;

    .line 8
    iput p3, p0, Landroidx/compose/material/za;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material/za;->d:Landroidx/compose/runtime/c5;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/za;->a:Landroidx/compose/material/uq;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/za;->b:Landroidx/compose/ui/node/h2;

    .line 5
    iget v2, p0, Landroidx/compose/material/za;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material/za;->d:Landroidx/compose/runtime/c5;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material/cb;->h(Landroidx/compose/material/uq;Landroidx/compose/ui/node/h2;ILandroidx/compose/runtime/c5;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
