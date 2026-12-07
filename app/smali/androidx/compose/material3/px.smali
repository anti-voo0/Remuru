.class public final synthetic Landroidx/compose/material3/px;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/px;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/px;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/px;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/px;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/px;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-boolean v1, p0, Landroidx/compose/material3/px;->a:Z

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/px;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/px;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v5, p0, Landroidx/compose/material3/px;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-boolean v6, p0, Landroidx/compose/material3/px;->e:Z

    .line 11
    move-object v4, p1

    .line 12
    check-cast v4, Landroidx/compose/material3/ux;

    .line 14
    new-instance v0, Landroidx/compose/material3/sx;

    .line 16
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/sx;-><init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;Z)V

    .line 19
    return-object v0
.end method
