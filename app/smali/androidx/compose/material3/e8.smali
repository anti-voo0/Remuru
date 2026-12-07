.class public final synthetic Landroidx/compose/material3/e8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Lkotlin/ranges/IntRange;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/compose/material3/xw;

.field public final synthetic f:Ljava/util/Locale;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/e8;->a:Ljava/lang/Long;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/e8;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/e8;->c:Lkotlin/ranges/IntRange;

    .line 10
    iput p4, p0, Landroidx/compose/material3/e8;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/e8;->e:Landroidx/compose/material3/xw;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/e8;->f:Ljava/util/Locale;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/e8;->a:Ljava/lang/Long;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/e8;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/e8;->c:Lkotlin/ranges/IntRange;

    .line 7
    iget v3, p0, Landroidx/compose/material3/e8;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/e8;->e:Landroidx/compose/material3/xw;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/e8;->f:Ljava/util/Locale;

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/l9;->s(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/material3/ea;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
