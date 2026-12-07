.class public final Landroidx/compose/material3/v10;
.super Ljava/lang/Object;
.source "SwipeToDismissBox.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,394:1\n75#2:395\n1#3:396\n1282#4,6:397\n113#5:403\n*S KotlinDebug\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxDefaults\n*L\n363#1:395\n363#1:397,6\n363#1:403\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R,\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u00050\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material3/v10;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "totalDistance",
        "c",
        "(Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function1;",
        "positionalThreshold",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,394:1\n75#2:395\n1#3:396\n1282#4,6:397\n113#5:403\n*S KotlinDebug\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxDefaults\n*L\n363#1:395\n363#1:397,6\n363#1:403\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/v10;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/v10;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/v10;->a:Landroidx/compose/material3/v10;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/v10;->b(Landroidx/compose/ui/unit/e;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(Landroidx/compose/ui/unit/e;F)F
    .locals 0

    .prologue
    .line 1
    const/16 p1, 0x38

    .line 3
    int-to-float p1, p1

    .line 4
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 7
    move-result p0

    .line 8
    return p0
.end method


# virtual methods
.method public final c(Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function1;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getPositionalThreshold"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.SwipeToDismissBoxDefaults.<get-positionalThreshold> (SwipeToDismissBox.kt:362)"

    .line 9
    const v1, 0x5c23f999

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const p2, -0x1cf405f8

    .line 19
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 22
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/compose/ui/unit/e;

    .line 32
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    if-nez v0, :cond_1

    .line 42
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    if-ne v1, v0, :cond_2

    .line 50
    :cond_1
    new-instance v1, Landroidx/compose/material3/u10;

    .line 52
    invoke-direct {v1, p2}, Landroidx/compose/material3/u10;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 55
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 58
    :cond_2
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 60
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_3

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 72
    :cond_3
    return-object v1
.end method
