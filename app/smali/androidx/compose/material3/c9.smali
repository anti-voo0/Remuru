.class public final synthetic Landroidx/compose/material3/c9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:J

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Landroidx/compose/material3/internal/h1;

.field public final synthetic f:Lkotlin/ranges/IntRange;

.field public final synthetic g:Landroidx/compose/material3/b8;

.field public final synthetic h:Landroidx/compose/material3/xw;

.field public final synthetic i:Landroidx/compose/material3/u7;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/c9;->a:Ljava/lang/Long;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/c9;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/c9;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/c9;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/c9;->e:Landroidx/compose/material3/internal/h1;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/c9;->f:Lkotlin/ranges/IntRange;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/c9;->g:Landroidx/compose/material3/b8;

    .line 18
    iput-object p9, p0, Landroidx/compose/material3/c9;->h:Landroidx/compose/material3/xw;

    .line 20
    iput-object p10, p0, Landroidx/compose/material3/c9;->i:Landroidx/compose/material3/u7;

    .line 22
    iput p11, p0, Landroidx/compose/material3/c9;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/c9;->a:Ljava/lang/Long;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/c9;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/c9;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/c9;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/c9;->e:Landroidx/compose/material3/internal/h1;

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/c9;->f:Lkotlin/ranges/IntRange;

    .line 13
    iget-object v7, p0, Landroidx/compose/material3/c9;->g:Landroidx/compose/material3/b8;

    .line 15
    iget-object v8, p0, Landroidx/compose/material3/c9;->h:Landroidx/compose/material3/xw;

    .line 17
    iget-object v9, p0, Landroidx/compose/material3/c9;->i:Landroidx/compose/material3/u7;

    .line 19
    iget v10, p0, Landroidx/compose/material3/c9;->j:I

    .line 21
    move-object v11, p1

    .line 22
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v12

    .line 30
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/l9;->l(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
