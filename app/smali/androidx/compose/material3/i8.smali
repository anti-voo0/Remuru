.class public final synthetic Landroidx/compose/material3/i8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroidx/compose/material3/u7;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/i8;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/i8;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/i8;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/i8;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/i8;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/i8;->f:Z

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material3/i8;->g:Z

    .line 18
    iput-boolean p8, p0, Landroidx/compose/material3/i8;->h:Z

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/i8;->i:Ljava/lang/String;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/i8;->j:Landroidx/compose/material3/u7;

    .line 24
    iput p11, p0, Landroidx/compose/material3/i8;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i8;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/i8;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/i8;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/i8;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/i8;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/i8;->f:Z

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material3/i8;->g:Z

    .line 15
    iget-boolean v7, p0, Landroidx/compose/material3/i8;->h:Z

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/i8;->i:Ljava/lang/String;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/i8;->j:Landroidx/compose/material3/u7;

    .line 21
    iget v10, p0, Landroidx/compose/material3/i8;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/l9;->g(Ljava/lang/String;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
