.class public final synthetic Landroidx/compose/material3/dp;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/ui/text/v4;

.field public final synthetic c:Landroidx/compose/ui/text/v4;

.field public final synthetic d:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/dp;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/dp;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/dp;->c:Landroidx/compose/ui/text/v4;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/dp;->d:Landroidx/compose/runtime/d9;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/dp;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/dp;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/dp;->c:Landroidx/compose/ui/text/v4;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/dp;->d:Landroidx/compose/runtime/d9;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/sp;->p(ZLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/d9;)Landroidx/compose/ui/text/v4;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
