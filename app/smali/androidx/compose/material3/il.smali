.class public final synthetic Landroidx/compose/material3/il;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material3/sx;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material3/sx;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/il;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/il;->b:Landroidx/compose/material3/sx;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/il;->c:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/il;->d:Ljava/lang/String;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/il;->e:Ljava/lang/String;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/il;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/il;->g:Lkotlinx/coroutines/r0;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/il;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/il;->b:Landroidx/compose/material3/sx;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/il;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/il;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/il;->e:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/il;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/il;->g:Lkotlinx/coroutines/r0;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/ui/semantics/k0;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/el$l$a;->i(ZLandroidx/compose/material3/sx;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
