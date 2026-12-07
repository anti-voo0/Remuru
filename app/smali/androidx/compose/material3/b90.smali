.class public final synthetic Landroidx/compose/material3/b90;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/unit/e;

.field public final synthetic d:Landroidx/compose/ui/window/v;

.field public final synthetic e:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/b90;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material3/b90;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/b90;->c:Landroidx/compose/ui/unit/e;

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/b90;->d:Landroidx/compose/ui/window/v;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/b90;->e:Landroidx/compose/runtime/e5;

    .line 14
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/b90;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/b90;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/b90;->c:Landroidx/compose/ui/unit/e;

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/b90;->d:Landroidx/compose/ui/window/v;

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/b90;->e:Landroidx/compose/runtime/e5;

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, Landroidx/compose/ui/layout/h1;

    .line 14
    move-object v7, p2

    .line 15
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 17
    move-object v8, p3

    .line 18
    check-cast v8, Landroidx/compose/ui/unit/c;

    .line 20
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/i90;->g(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
