.class public final synthetic Landroidx/compose/material/ke;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/animation/core/n;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ke;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ke;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ke;->c:Landroidx/compose/animation/core/n;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/ke;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v2, p0, Landroidx/compose/material/ke;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget-object v3, p0, Landroidx/compose/material/ke;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v4, p0, Landroidx/compose/material/ke;->c:Landroidx/compose/animation/core/n;

    .line 7
    iget-boolean v5, p0, Landroidx/compose/material/ke;->d:Z

    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Landroidx/compose/material/me;

    .line 12
    new-instance v0, Landroidx/compose/material/le;

    .line 14
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/le;-><init>(Landroidx/compose/material/me;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Z)V

    .line 17
    return-object v0
.end method
