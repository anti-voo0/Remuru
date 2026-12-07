.class public final synthetic Landroidx/compose/material3/s8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:J

.field public final synthetic c:I

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/material3/internal/h1;

.field public final synthetic g:Lkotlin/ranges/IntRange;

.field public final synthetic h:Landroidx/compose/material3/b8;

.field public final synthetic i:Landroidx/compose/material3/xw;

.field public final synthetic j:Landroidx/compose/material3/u7;

.field public final synthetic k:Landroidx/compose/ui/focus/k0;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/s8;->a:Ljava/lang/Long;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/s8;->b:J

    .line 8
    iput p4, p0, Landroidx/compose/material3/s8;->c:I

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/s8;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/s8;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/s8;->f:Landroidx/compose/material3/internal/h1;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/s8;->g:Lkotlin/ranges/IntRange;

    .line 18
    iput-object p9, p0, Landroidx/compose/material3/s8;->h:Landroidx/compose/material3/b8;

    .line 20
    iput-object p10, p0, Landroidx/compose/material3/s8;->i:Landroidx/compose/material3/xw;

    .line 22
    iput-object p11, p0, Landroidx/compose/material3/s8;->j:Landroidx/compose/material3/u7;

    .line 24
    iput-object p12, p0, Landroidx/compose/material3/s8;->k:Landroidx/compose/ui/focus/k0;

    .line 26
    iput p13, p0, Landroidx/compose/material3/s8;->l:I

    .line 28
    iput p14, p0, Landroidx/compose/material3/s8;->m:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/s8;->a:Ljava/lang/Long;

    .line 5
    iget-wide v2, v0, Landroidx/compose/material3/s8;->b:J

    .line 7
    iget v4, v0, Landroidx/compose/material3/s8;->c:I

    .line 9
    iget-object v5, v0, Landroidx/compose/material3/s8;->d:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v6, v0, Landroidx/compose/material3/s8;->e:Lkotlin/jvm/functions/Function1;

    .line 13
    iget-object v7, v0, Landroidx/compose/material3/s8;->f:Landroidx/compose/material3/internal/h1;

    .line 15
    iget-object v8, v0, Landroidx/compose/material3/s8;->g:Lkotlin/ranges/IntRange;

    .line 17
    iget-object v9, v0, Landroidx/compose/material3/s8;->h:Landroidx/compose/material3/b8;

    .line 19
    iget-object v10, v0, Landroidx/compose/material3/s8;->i:Landroidx/compose/material3/xw;

    .line 21
    iget-object v11, v0, Landroidx/compose/material3/s8;->j:Landroidx/compose/material3/u7;

    .line 23
    iget-object v12, v0, Landroidx/compose/material3/s8;->k:Landroidx/compose/ui/focus/k0;

    .line 25
    iget v13, v0, Landroidx/compose/material3/s8;->l:I

    .line 27
    iget v14, v0, Landroidx/compose/material3/s8;->m:I

    .line 29
    move-object/from16 v15, p1

    .line 31
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v16, p2

    .line 35
    check-cast v16, Ljava/lang/Integer;

    .line 37
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v16

    .line 41
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/l9;->b(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method
