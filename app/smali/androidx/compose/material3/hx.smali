.class public final synthetic Landroidx/compose/material3/hx;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/compose/material3/ux;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/hx;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/hx;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/hx;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/hx;->d:Landroidx/compose/material3/ux;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/hx;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/hx;->f:Z

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/hx;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/hx;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/hx;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/hx;->d:Landroidx/compose/material3/ux;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/hx;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/hx;->f:Z

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/jx;->c(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/material3/sx;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
