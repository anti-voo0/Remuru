.class public final Landroidx/compose/material/z6;
.super Ljava/lang/Object;
.source "TabRow.kt"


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
.field public static final a:Landroidx/compose/material/z6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Lkotlin/jvm/functions/Function2;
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


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/z6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/z6;->a:Landroidx/compose/material/z6;

    .line 8
    new-instance v0, Landroidx/compose/material/x6;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 15
    const v2, -0x4887c353

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 22
    sput-object v1, Landroidx/compose/material/z6;->b:Lkotlin/jvm/functions/Function2;

    .line 24
    new-instance v0, Landroidx/compose/material/y6;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 31
    const v2, -0xd3c177c

    .line 34
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 37
    sput-object v1, Landroidx/compose/material/z6;->c:Lkotlin/jvm/functions/Function2;

    .line 39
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
    invoke-static {p0, p1}, Landroidx/compose/material/z6;->e(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/z6;->f(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1bea
        key = -0x4887c353
        startOffset = 0x1bce
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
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
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda$-1216856915.<anonymous> (TabRow.kt:143)"

    .line 26
    const v2, -0x4887c353

    .line 29
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object v3, Landroidx/compose/material/kn;->a:Landroidx/compose/material/kn;

    .line 34
    const/16 v9, 0xc00

    .line 36
    const/4 v10, 0x7

    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    const-wide/16 v6, 0x0

    .line 41
    move-object v8, p0

    .line 42
    invoke-virtual/range {v3 .. v10}, Landroidx/compose/material/kn;->e(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 45
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v8, p0

    .line 56
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 59
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    return-object p0
.end method

.method private static final f(Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2e3a
        key = -0xd3c177c
        startOffset = 0x2e1e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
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
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda$-222041980.<anonymous> (TabRow.kt:234)"

    .line 26
    const v2, -0xd3c177c

    .line 29
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object v3, Landroidx/compose/material/kn;->a:Landroidx/compose/material/kn;

    .line 34
    const/16 v9, 0xc00

    .line 36
    const/4 v10, 0x7

    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    const-wide/16 v6, 0x0

    .line 41
    move-object v8, p0

    .line 42
    invoke-virtual/range {v3 .. v10}, Landroidx/compose/material/kn;->e(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 45
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v8, p0

    .line 56
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 59
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    return-object p0
.end method


# virtual methods
.method public final c()Lkotlin/jvm/functions/Function2;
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
    sget-object v0, Landroidx/compose/material/z6;->b:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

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
    sget-object v0, Landroidx/compose/material/z6;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method
