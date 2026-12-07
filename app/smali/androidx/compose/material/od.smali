.class public final Landroidx/compose/material/od;
.super Ljava/lang/Object;
.source "ModalBottomSheet.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n113#2:591\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n*L\n519#1:591\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\u0008\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0007R\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108G\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/material/od;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "()F",
        "Elevation",
        "Landroidx/compose/animation/core/n;",
        "",
        "c",
        "Landroidx/compose/animation/core/n;",
        "a",
        "()Landroidx/compose/animation/core/n;",
        "AnimationSpec",
        "Landroidx/compose/ui/graphics/h2;",
        "(Landroidx/compose/runtime/h0;I)J",
        "scrimColor",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n113#2:591\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n*L\n519#1:591\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/od;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/od;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/od;->a:Landroidx/compose/material/od;

    .line 8
    const/16 v0, 0x10

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/material/od;->b:F

    .line 13
    invoke-static {}, Landroidx/compose/animation/core/v0;->d()Landroidx/compose/animation/core/l0;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x2

    .line 18
    const/4 v2, 0x0

    .line 19
    const/16 v3, 0x12c

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-static {v3, v4, v0, v1, v2}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Landroidx/compose/material/od;->c:Landroidx/compose/animation/core/n;

    .line 28
    const/16 v0, 0x8

    .line 30
    sput v0, Landroidx/compose/material/od;->d:I

    .line 32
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


# virtual methods
.method public final a()Landroidx/compose/animation/core/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/od;->c:Landroidx/compose/animation/core/n;

    .line 3
    return-object v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/od;->b:F

    .line 3
    return v0
.end method

.method public final c(Landroidx/compose/runtime/h0;I)J
    .locals 8
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x56c6
        key = -0x6b5b7fe
        startOffset = 0x5680
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getScrimColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material.ModalBottomSheetDefaults.<get-scrimColor> (ModalBottomSheet.kt:522)"

    .line 10
    const v2, -0x6b5b7fe

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material/a6;->i()J

    .line 26
    move-result-wide v0

    .line 27
    const/16 v6, 0xe

    .line 29
    const/4 v7, 0x0

    .line 30
    const v2, 0x3ea3d70a    # 0.32f

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 39
    move-result-wide p1

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    :cond_1
    return-wide p1
.end method
