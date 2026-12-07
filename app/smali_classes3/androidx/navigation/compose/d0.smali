.class public final synthetic Landroidx/navigation/compose/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/collection/l2;

.field public final synthetic b:Landroidx/navigation/compose/e;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/collection/l2;Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/d0;->a:Landroidx/collection/l2;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/d0;->b:Landroidx/navigation/compose/e;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/d0;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/navigation/compose/d0;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p5, p0, Landroidx/navigation/compose/d0;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/navigation/compose/d0;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-object p7, p0, Landroidx/navigation/compose/d0;->g:Landroidx/compose/runtime/e5;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/d0;->a:Landroidx/collection/l2;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/d0;->b:Landroidx/navigation/compose/e;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/d0;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/navigation/compose/d0;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, p0, Landroidx/navigation/compose/d0;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/navigation/compose/d0;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v6, p0, Landroidx/navigation/compose/d0;->g:Landroidx/compose/runtime/e5;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/animation/m;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/navigation/compose/e1;->d(Landroidx/collection/l2;Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Landroidx/compose/animation/m;)Landroidx/compose/animation/f0;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
