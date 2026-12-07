.class public final synthetic Landroidx/compose/material3/wf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/runtime/c5;

.field public final synthetic c:Landroidx/compose/runtime/c5;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/wf;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wf;->b:Landroidx/compose/runtime/c5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/wf;->c:Landroidx/compose/runtime/c5;

    .line 10
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/wf;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wf;->b:Landroidx/compose/runtime/c5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/wf;->c:Landroidx/compose/runtime/c5;

    .line 7
    move-object v3, p1

    .line 8
    check-cast v3, Landroidx/compose/ui/layout/h1;

    .line 10
    move-object v4, p2

    .line 11
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 13
    move-object v5, p3

    .line 14
    check-cast v5, Landroidx/compose/ui/unit/c;

    .line 16
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/ag$a;->w(ZLandroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
