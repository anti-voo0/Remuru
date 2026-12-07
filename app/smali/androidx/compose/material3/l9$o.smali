.class final Landroidx/compose/material3/l9$o;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->g0(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/l90;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/l9$o;->a:Ljava/lang/String;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/l90;Landroidx/compose/runtime/h0;I)V
    .locals 16
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v12, p2

    .line 5
    and-int/lit8 v1, p3, 0x6

    .line 7
    if-nez v1, :cond_2

    .line 9
    and-int/lit8 v1, p3, 0x8

    .line 11
    if-nez v1, :cond_0

    .line 13
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    :goto_0
    if-eqz v1, :cond_1

    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v1, 0x2

    .line 27
    :goto_1
    or-int v1, p3, v1

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move/from16 v1, p3

    .line 32
    :goto_2
    and-int/lit8 v2, v1, 0x13

    .line 34
    const/16 v3, 0x12

    .line 36
    const/4 v4, 0x1

    .line 37
    if-eq v2, v3, :cond_3

    .line 39
    move v2, v4

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    const/4 v2, 0x0

    .line 42
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 44
    invoke-interface {v12, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_6

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_4

    .line 56
    const/4 v2, -0x1

    .line 57
    const-string v3, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2283)"

    .line 59
    const v5, -0x1b322ab2

    .line 62
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 65
    :cond_4
    new-instance v2, Landroidx/compose/material3/l9$o$a;

    .line 67
    move-object/from16 v15, p0

    .line 69
    iget-object v3, v15, Landroidx/compose/material3/l9$o;->a:Ljava/lang/String;

    .line 71
    invoke-direct {v2, v3}, Landroidx/compose/material3/l9$o$a;-><init>(Ljava/lang/String;)V

    .line 74
    const/16 v3, 0x36

    .line 76
    const v5, 0x719a85bc

    .line 79
    invoke-static {v5, v4, v2, v12, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 82
    move-result-object v11

    .line 83
    and-int/lit8 v1, v1, 0xe

    .line 85
    const/high16 v2, 0x30000000

    .line 87
    or-int v13, v1, v2

    .line 89
    const/16 v14, 0xff

    .line 91
    const/4 v1, 0x0

    .line 92
    const/4 v2, 0x0

    .line 93
    const/4 v3, 0x0

    .line 94
    const/4 v4, 0x0

    .line 95
    const-wide/16 v5, 0x0

    .line 97
    const-wide/16 v7, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    const/4 v10, 0x0

    .line 101
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_5

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 113
    :cond_5
    return-void

    .line 114
    :cond_6
    move-object/from16 v15, p0

    .line 116
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->E()V

    .line 119
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/l90;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/l9$o;->d(Landroidx/compose/material3/l90;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
