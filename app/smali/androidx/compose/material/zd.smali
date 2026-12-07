.class public final synthetic Landroidx/compose/material/zd;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/me;

.field public final synthetic b:Landroidx/compose/ui/unit/e;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/animation/core/n;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/me;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/zd;->a:Landroidx/compose/material/me;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/zd;->b:Landroidx/compose/ui/unit/e;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/zd;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/zd;->d:Landroidx/compose/animation/core/n;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material/zd;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/zd;->a:Landroidx/compose/material/me;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/zd;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/zd;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/zd;->d:Landroidx/compose/animation/core/n;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material/zd;->e:Z

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/material/ee;->e(Landroidx/compose/material/me;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Z)Landroidx/compose/material/le;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
