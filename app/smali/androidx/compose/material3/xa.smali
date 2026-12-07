.class public final synthetic Landroidx/compose/material3/xa;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Lkotlin/ranges/IntRange;

.field public final synthetic e:I

.field public final synthetic f:Landroidx/compose/material3/xw;

.field public final synthetic g:Ljava/util/Locale;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/xa;->a:Ljava/lang/Long;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/xa;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/xa;->c:Ljava/lang/Long;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/xa;->d:Lkotlin/ranges/IntRange;

    .line 12
    iput p5, p0, Landroidx/compose/material3/xa;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/xa;->f:Landroidx/compose/material3/xw;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/xa;->g:Ljava/util/Locale;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/xa;->a:Ljava/lang/Long;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/xa;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/xa;->c:Ljava/lang/Long;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/xa;->d:Lkotlin/ranges/IntRange;

    .line 9
    iget v4, p0, Landroidx/compose/material3/xa;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/xa;->f:Landroidx/compose/material3/xw;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/xa;->g:Ljava/util/Locale;

    .line 15
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/cb;->d(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/material3/nb;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method
