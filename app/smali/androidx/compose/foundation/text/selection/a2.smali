.class public final Landroidx/compose/foundation/text/selection/a2;
.super Ljava/lang/Object;
.source "SelectionGestures.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionGestures.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,38:1\n88#2:39\n35#2,5:40\n89#2:45\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n*L\n31#1:39\n31#1:40,5\n31#1:45\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\"\u001a\u0010\u0008\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/s;",
        "",
        "b",
        "(Landroidx/compose/ui/input/pointer/s;)Z",
        "Landroidx/compose/foundation/text/selection/c1;",
        "a",
        "Landroidx/compose/foundation/text/selection/c1;",
        "()Landroidx/compose/foundation/text/selection/c1;",
        "FirstLongPressSelectionAdjustment",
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
        "SMAP\nSelectionGestures.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,38:1\n88#2:39\n35#2,5:40\n89#2:45\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n*L\n31#1:39\n31#1:40,5\n31#1:45\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/text/selection/c1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/compose/foundation/text/selection/a2;->a:Landroidx/compose/foundation/text/selection/c1;

    .line 9
    return-void
.end method

.method public static final a()Landroidx/compose/foundation/text/selection/c1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/a2;->a:Landroidx/compose/foundation/text/selection/c1;

    .line 3
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/input/pointer/s;)Z
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Ljava/util/Collection;

    .line 8
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    const/4 v4, 0x1

    .line 15
    if-ge v3, v1, :cond_3

    .line 17
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v5

    .line 21
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 23
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 26
    move-result v5

    .line 27
    sget-object v6, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 29
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 35
    move-result v6

    .line 36
    if-ne v5, v6, :cond_0

    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->i()Landroid/view/MotionEvent;

    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_1

    .line 47
    const/16 v1, 0x2002

    .line 49
    invoke-virtual {v0, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 52
    move-result v0

    .line 53
    if-ne v0, v4, :cond_1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/s;->i()Landroid/view/MotionEvent;

    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_2

    .line 62
    const v0, 0x100008

    .line 65
    invoke-virtual {p0, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 68
    move-result p0

    .line 69
    if-ne p0, v4, :cond_2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    return v2

    .line 73
    :cond_3
    :goto_1
    return v4
.end method
