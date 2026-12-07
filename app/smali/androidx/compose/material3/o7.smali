.class public final synthetic Landroidx/compose/material3/o7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/material3/internal/h1;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:I

.field public final synthetic h:Landroidx/compose/material3/s7;

.field public final synthetic i:Landroidx/compose/material3/internal/t1;

.field public final synthetic j:Ljava/util/Locale;

.field public final synthetic k:Landroidx/compose/material3/u7;

.field public final synthetic l:Landroidx/compose/ui/focus/k0;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/s7;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/o7;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/o7;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/o7;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/o7;->d:Landroidx/compose/material3/internal/h1;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/o7;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/o7;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput p7, p0, Landroidx/compose/material3/o7;->g:I

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/o7;->h:Landroidx/compose/material3/s7;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/o7;->i:Landroidx/compose/material3/internal/t1;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/o7;->j:Ljava/util/Locale;

    .line 24
    iput-object p11, p0, Landroidx/compose/material3/o7;->k:Landroidx/compose/material3/u7;

    .line 26
    iput-object p12, p0, Landroidx/compose/material3/o7;->l:Landroidx/compose/ui/focus/k0;

    .line 28
    iput p13, p0, Landroidx/compose/material3/o7;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/material3/o7;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/o7;->a:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/o7;->b:Ljava/lang/Long;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/o7;->c:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, v0, Landroidx/compose/material3/o7;->d:Landroidx/compose/material3/internal/h1;

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/o7;->e:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, v0, Landroidx/compose/material3/o7;->f:Lkotlin/jvm/functions/Function2;

    .line 15
    iget v7, v0, Landroidx/compose/material3/o7;->g:I

    .line 17
    iget-object v8, v0, Landroidx/compose/material3/o7;->h:Landroidx/compose/material3/s7;

    .line 19
    iget-object v9, v0, Landroidx/compose/material3/o7;->i:Landroidx/compose/material3/internal/t1;

    .line 21
    iget-object v10, v0, Landroidx/compose/material3/o7;->j:Ljava/util/Locale;

    .line 23
    iget-object v11, v0, Landroidx/compose/material3/o7;->k:Landroidx/compose/material3/u7;

    .line 25
    iget-object v12, v0, Landroidx/compose/material3/o7;->l:Landroidx/compose/ui/focus/k0;

    .line 27
    iget v13, v0, Landroidx/compose/material3/o7;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/material3/o7;->n:I

    .line 31
    move-object/from16 v15, p1

    .line 33
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v16, p2

    .line 37
    check-cast v16, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v16

    .line 43
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/q7;->e(Landroidx/compose/ui/g0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/s7;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method
