.class public final synthetic Landroidx/compose/material3/e9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/l1;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:J

.field public final synthetic d:Ljava/lang/Long;

.field public final synthetic e:Ljava/lang/Long;

.field public final synthetic f:Landroidx/compose/material3/yw;

.field public final synthetic g:Landroidx/compose/material3/b8;

.field public final synthetic h:Landroidx/compose/material3/xw;

.field public final synthetic i:Landroidx/compose/material3/u7;

.field public final synthetic j:Ljava/util/Locale;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/l1;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/yw;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Ljava/util/Locale;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/e9;->a:Landroidx/compose/material3/internal/l1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/e9;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/e9;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/e9;->d:Ljava/lang/Long;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/e9;->e:Ljava/lang/Long;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/e9;->f:Landroidx/compose/material3/yw;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/e9;->g:Landroidx/compose/material3/b8;

    .line 18
    iput-object p9, p0, Landroidx/compose/material3/e9;->h:Landroidx/compose/material3/xw;

    .line 20
    iput-object p10, p0, Landroidx/compose/material3/e9;->i:Landroidx/compose/material3/u7;

    .line 22
    iput-object p11, p0, Landroidx/compose/material3/e9;->j:Ljava/util/Locale;

    .line 24
    iput p12, p0, Landroidx/compose/material3/e9;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/e9;->a:Landroidx/compose/material3/internal/l1;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/e9;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/e9;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/e9;->d:Ljava/lang/Long;

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/e9;->e:Ljava/lang/Long;

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/e9;->f:Landroidx/compose/material3/yw;

    .line 13
    iget-object v7, p0, Landroidx/compose/material3/e9;->g:Landroidx/compose/material3/b8;

    .line 15
    iget-object v8, p0, Landroidx/compose/material3/e9;->h:Landroidx/compose/material3/xw;

    .line 17
    iget-object v9, p0, Landroidx/compose/material3/e9;->i:Landroidx/compose/material3/u7;

    .line 19
    iget-object v10, p0, Landroidx/compose/material3/e9;->j:Ljava/util/Locale;

    .line 21
    iget v11, p0, Landroidx/compose/material3/e9;->k:I

    .line 23
    move-object v12, p1

    .line 24
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 26
    move-object/from16 p1, p2

    .line 28
    check-cast p1, Ljava/lang/Integer;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v13

    .line 34
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/l9;->C(Landroidx/compose/material3/internal/l1;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/yw;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Ljava/util/Locale;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method
