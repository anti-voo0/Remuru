.class public final synthetic Landroidx/compose/material3/za;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/o1;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/material3/internal/h1;

.field public final synthetic g:Lkotlin/ranges/IntRange;

.field public final synthetic h:Landroidx/compose/material3/b8;

.field public final synthetic i:Landroidx/compose/material3/xw;

.field public final synthetic j:Landroidx/compose/material3/u7;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/o1;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/za;->a:Landroidx/compose/foundation/lazy/o1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/za;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/za;->c:Ljava/lang/Long;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/za;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/za;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/za;->f:Landroidx/compose/material3/internal/h1;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/za;->g:Lkotlin/ranges/IntRange;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/za;->h:Landroidx/compose/material3/b8;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/za;->i:Landroidx/compose/material3/xw;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/za;->j:Landroidx/compose/material3/u7;

    .line 24
    iput p11, p0, Landroidx/compose/material3/za;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/za;->a:Landroidx/compose/foundation/lazy/o1;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/za;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/za;->c:Ljava/lang/Long;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/za;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/za;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/za;->f:Landroidx/compose/material3/internal/h1;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/za;->g:Lkotlin/ranges/IntRange;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/za;->h:Landroidx/compose/material3/b8;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/za;->i:Landroidx/compose/material3/xw;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/za;->j:Landroidx/compose/material3/u7;

    .line 21
    iget v10, p0, Landroidx/compose/material3/za;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/cb;->b(Landroidx/compose/foundation/lazy/o1;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
