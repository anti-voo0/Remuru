.class final Landroidx/compose/material3/a7$a;
.super Ljava/lang/Object;
.source "SnackbarHost.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/a7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/t00;",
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


# static fields
.field public static final a:Landroidx/compose/material3/a7$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/a7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/a7$a;->a:Landroidx/compose/material3/a7$a;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/t00;Landroidx/compose/runtime/h0;I)V
    .locals 17
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v14, p2

    .line 3
    and-int/lit8 v0, p3, 0x6

    .line 5
    if-nez v0, :cond_1

    .line 7
    move-object/from16 v0, p1

    .line 9
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const/4 v1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x2

    .line 18
    :goto_0
    or-int v1, p3, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v0, p1

    .line 23
    move/from16 v1, p3

    .line 25
    :goto_1
    and-int/lit8 v2, v1, 0x13

    .line 27
    const/16 v3, 0x12

    .line 29
    if-eq v2, v3, :cond_2

    .line 31
    const/4 v2, 0x1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const/4 v2, 0x0

    .line 34
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 36
    invoke-interface {v14, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_5

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 48
    const/4 v2, -0x1

    .line 49
    const-string v3, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda$-1548712596.<anonymous> (SnackbarHost.kt:219)"

    .line 51
    const v4, -0x5c4f7a94

    .line 54
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 57
    :cond_3
    and-int/lit8 v15, v1, 0xe

    .line 59
    const/16 v16, 0x1fe

    .line 61
    const/4 v1, 0x0

    .line 62
    const/4 v2, 0x0

    .line 63
    const/4 v3, 0x0

    .line 64
    const-wide/16 v4, 0x0

    .line 66
    const-wide/16 v6, 0x0

    .line 68
    const-wide/16 v8, 0x0

    .line 70
    const-wide/16 v10, 0x0

    .line 72
    const-wide/16 v12, 0x0

    .line 74
    invoke-static/range {v0 .. v16}, Landroidx/compose/material3/k10;->j(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJLandroidx/compose/runtime/h0;II)V

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_4

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 86
    :cond_4
    return-void

    .line 87
    :cond_5
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->E()V

    .line 90
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/t00;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/a7$a;->d(Landroidx/compose/material3/t00;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
