.class public final synthetic Landroidx/compose/material3/ua;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function1;

.field public final synthetic g:Landroidx/compose/material3/internal/h1;

.field public final synthetic h:Lkotlin/ranges/IntRange;

.field public final synthetic i:Landroidx/compose/material3/b8;

.field public final synthetic j:Landroidx/compose/material3/xw;

.field public final synthetic k:Landroidx/compose/material3/u7;

.field public final synthetic l:Landroidx/compose/ui/focus/k0;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ua;->a:Ljava/lang/Long;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ua;->b:Ljava/lang/Long;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/ua;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material3/ua;->d:I

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/ua;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/ua;->f:Lkotlin/jvm/functions/Function1;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/ua;->g:Landroidx/compose/material3/internal/h1;

    .line 18
    iput-object p9, p0, Landroidx/compose/material3/ua;->h:Lkotlin/ranges/IntRange;

    .line 20
    iput-object p10, p0, Landroidx/compose/material3/ua;->i:Landroidx/compose/material3/b8;

    .line 22
    iput-object p11, p0, Landroidx/compose/material3/ua;->j:Landroidx/compose/material3/xw;

    .line 24
    iput-object p12, p0, Landroidx/compose/material3/ua;->k:Landroidx/compose/material3/u7;

    .line 26
    iput-object p13, p0, Landroidx/compose/material3/ua;->l:Landroidx/compose/ui/focus/k0;

    .line 28
    iput p14, p0, Landroidx/compose/material3/ua;->m:I

    .line 30
    iput p15, p0, Landroidx/compose/material3/ua;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/ua;->a:Ljava/lang/Long;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/ua;->b:Ljava/lang/Long;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/ua;->c:J

    .line 9
    iget v5, v0, Landroidx/compose/material3/ua;->d:I

    .line 11
    iget-object v6, v0, Landroidx/compose/material3/ua;->e:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v7, v0, Landroidx/compose/material3/ua;->f:Lkotlin/jvm/functions/Function1;

    .line 15
    iget-object v8, v0, Landroidx/compose/material3/ua;->g:Landroidx/compose/material3/internal/h1;

    .line 17
    iget-object v9, v0, Landroidx/compose/material3/ua;->h:Lkotlin/ranges/IntRange;

    .line 19
    iget-object v10, v0, Landroidx/compose/material3/ua;->i:Landroidx/compose/material3/b8;

    .line 21
    iget-object v11, v0, Landroidx/compose/material3/ua;->j:Landroidx/compose/material3/xw;

    .line 23
    iget-object v12, v0, Landroidx/compose/material3/ua;->k:Landroidx/compose/material3/u7;

    .line 25
    iget-object v13, v0, Landroidx/compose/material3/ua;->l:Landroidx/compose/ui/focus/k0;

    .line 27
    iget v14, v0, Landroidx/compose/material3/ua;->m:I

    .line 29
    iget v15, v0, Landroidx/compose/material3/ua;->n:I

    .line 31
    move-object/from16 v16, p1

    .line 33
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v17, p2

    .line 37
    check-cast v17, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v17

    .line 43
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/cb;->f(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method
