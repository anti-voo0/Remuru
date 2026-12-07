.class public final synthetic Landroidx/compose/material3/v8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Landroidx/compose/material3/u7;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/v8;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/v8;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/v8;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/v8;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/v8;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/v8;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/v8;->g:Ljava/lang/String;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/v8;->h:Landroidx/compose/material3/u7;

    .line 20
    iput p9, p0, Landroidx/compose/material3/v8;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/v8;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/v8;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/v8;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/v8;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/v8;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/v8;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/v8;->g:Ljava/lang/String;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/v8;->h:Landroidx/compose/material3/u7;

    .line 17
    iget v8, p0, Landroidx/compose/material3/v8;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/l9;->c(Ljava/lang/String;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
