.class public final Landroidx/compose/material/w6;
.super Ljava/lang/Object;
.source "SnackbarHost.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/w6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material/tj;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/w6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/w6;->a:Landroidx/compose/material/w6;

    .line 8
    new-instance v0, Landroidx/compose/material/v6;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 15
    const v2, 0x70a8a731

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 22
    sput-object v1, Landroidx/compose/material/w6;->b:Lkotlin/jvm/functions/Function3;

    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/w6;->c(Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x19a1
        key = 0x70a8a731
        startOffset = 0x1991
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p2, 0x6

    .line 3
    if-nez v1, :cond_2

    .line 5
    and-int/lit8 v1, p2, 0x8

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v1, 0x2

    .line 23
    :goto_1
    or-int v1, p2, v1

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move/from16 v1, p2

    .line 28
    :goto_2
    and-int/lit8 v2, v1, 0x13

    .line 30
    const/16 v3, 0x12

    .line 32
    if-eq v2, v3, :cond_3

    .line 34
    const/4 v2, 0x1

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    const/4 v2, 0x0

    .line 37
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 39
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_5

    .line 45
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 51
    const/4 v2, -0x1

    .line 52
    const-string v3, "androidx.compose.material.ComposableSingletons$SnackbarHostKt.lambda$1890101041.<anonymous> (SnackbarHost.kt:154)"

    .line 54
    const v4, 0x70a8a731

    .line 57
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 60
    :cond_4
    and-int/lit8 v12, v1, 0xe

    .line 62
    const/16 v13, 0xfe

    .line 64
    const/4 v1, 0x0

    .line 65
    const/4 v2, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    const-wide/16 v4, 0x0

    .line 69
    const-wide/16 v6, 0x0

    .line 71
    const-wide/16 v8, 0x0

    .line 73
    const/4 v10, 0x0

    .line 74
    move-object v0, p0

    .line 75
    move-object v11, p1

    .line 76
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/uk;->r(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJFLandroidx/compose/runtime/h0;II)V

    .line 79
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_6

    .line 85
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 88
    goto :goto_4

    .line 89
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 92
    :cond_6
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    return-object v0
.end method


# virtual methods
.method public final b()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material/tj;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/w6;->b:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method
