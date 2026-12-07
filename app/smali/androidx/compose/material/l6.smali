.class public final Landroidx/compose/material/l6;
.super Ljava/lang/Object;
.source "BottomSheetScaffold.kt"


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
.field public static final a:Landroidx/compose/material/l6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material/gk;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static c:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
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
    new-instance v0, Landroidx/compose/material/l6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/l6;->a:Landroidx/compose/material/l6;

    .line 8
    new-instance v0, Landroidx/compose/material/i6;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 15
    const v2, 0x37ded188

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 22
    sput-object v1, Landroidx/compose/material/l6;->b:Lkotlin/jvm/functions/Function3;

    .line 24
    new-instance v0, Landroidx/compose/material/j6;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 31
    const v2, -0x1e201649

    .line 34
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 37
    sput-object v1, Landroidx/compose/material/l6;->c:Lkotlin/jvm/functions/Function2;

    .line 39
    new-instance v0, Landroidx/compose/material/k6;

    .line 41
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 44
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 46
    const v2, 0x28f6557a

    .line 49
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 52
    sput-object v1, Landroidx/compose/material/l6;->d:Lkotlin/jvm/functions/Function2;

    .line 54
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

.method public static synthetic a(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/l6;->i(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/l6;->g(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/l6;->h(Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 2
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4df6
        key = 0x28f6557a
        startOffset = 0x4df4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p1, 0x1

    .line 11
    invoke-interface {p0, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 23
    const/4 p0, -0x1

    .line 24
    const-string v0, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$687232378.<anonymous> (BottomSheetScaffold.kt:476)"

    .line 26
    const v1, 0x28f6557a

    .line 29
    invoke-static {v1, p1, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_3

    .line 38
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->E()V

    .line 45
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    return-object p0
.end method

.method private static final h(Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x34f3
        key = 0x37ded188
        startOffset = 0x34df
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p2, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p2, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    :goto_1
    and-int/lit8 v1, p2, 0x1

    .line 26
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_4

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    const/4 v0, -0x1

    .line 39
    const-string v1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$937349512.<anonymous> (BottomSheetScaffold.kt:324)"

    .line 41
    const v2, 0x37ded188

    .line 44
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 47
    :cond_3
    and-int/lit8 v7, p2, 0xe

    .line 49
    const/4 v8, 0x6

    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v5, 0x0

    .line 52
    move-object v3, p0

    .line 53
    move-object v6, p1

    .line 54
    invoke-static/range {v3 .. v8}, Landroidx/compose/material/fk;->r(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_5

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    move-object v6, p1

    .line 68
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 71
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    return-object p0
.end method

.method private static final i(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 2
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4d97
        key = -0x1e201649
        startOffset = 0x4d95
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p1, 0x1

    .line 11
    invoke-interface {p0, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 23
    const/4 p0, -0x1

    .line 24
    const-string v0, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda$-505419337.<anonymous> (BottomSheetScaffold.kt:473)"

    .line 26
    const v1, -0x1e201649

    .line 29
    invoke-static {v1, p1, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_3

    .line 38
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->E()V

    .line 45
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    return-object p0
.end method


# virtual methods
.method public final d()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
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
    sget-object v0, Landroidx/compose/material/l6;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final e()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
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
    sget-object v0, Landroidx/compose/material/l6;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final f()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material/gk;",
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
    sget-object v0, Landroidx/compose/material/l6;->b:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method
