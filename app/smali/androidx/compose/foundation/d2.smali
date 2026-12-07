.class public final Landroidx/compose/foundation/d2;
.super Ljava/lang/Object;
.source "ClipScrollableContainer.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,99:1\n118#2:100\n*S KotlinDebug\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n*L\n62#1:100\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/i;",
        "F",
        "b",
        "()F",
        "MaxSupportedElevation",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,99:1\n118#2:100\n*S KotlinDebug\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n*L\n62#1:100\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x1e

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/foundation/d2;->a:F

    .line 6
    return-void
.end method

.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 7
    sget-object v0, Landroidx/compose/foundation/b7;->b:Landroidx/compose/foundation/b7;

    .line 9
    invoke-static {p1, v0}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 16
    sget-object v0, Landroidx/compose/foundation/o3;->b:Landroidx/compose/foundation/o3;

    .line 18
    invoke-static {p1, v0}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p1

    .line 22
    :goto_0
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/d2;->a:F

    .line 3
    return v0
.end method
