.class public final synthetic Landroidx/compose/material3/ru;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/graphics/j5;

.field public final synthetic b:Landroidx/compose/ui/graphics/j5;

.field public final synthetic c:Landroidx/compose/ui/unit/e;

.field public final synthetic d:Landroidx/compose/material3/xv;

.field public final synthetic e:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/unit/e;Landroidx/compose/material3/xv;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ru;->a:Landroidx/compose/ui/graphics/j5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ru;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ru;->c:Landroidx/compose/ui/unit/e;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ru;->d:Landroidx/compose/material3/xv;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ru;->e:Landroidx/compose/runtime/e5;

    .line 14
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ru;->a:Landroidx/compose/ui/graphics/j5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ru;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ru;->c:Landroidx/compose/ui/unit/e;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ru;->d:Landroidx/compose/material3/xv;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ru;->e:Landroidx/compose/runtime/e5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/graphics/d4;

    .line 14
    move-object v6, p2

    .line 15
    check-cast v6, Lo0/n;

    .line 17
    move-object v7, p3

    .line 18
    check-cast v7, Landroidx/compose/ui/unit/x;

    .line 20
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/nv;->y(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/unit/e;Landroidx/compose/material3/xv;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/d4;Lo0/n;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
