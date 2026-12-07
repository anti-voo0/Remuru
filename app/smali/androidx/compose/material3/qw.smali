.class public final synthetic Landroidx/compose/material3/qw;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/qw;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/qw;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/qw;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/qw;->b:Z

    .line 5
    check-cast p1, Landroidx/compose/ui/layout/h1;

    .line 7
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 9
    check-cast p3, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/material3/uw;->d(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
