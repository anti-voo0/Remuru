.class public final Landroidx/compose/ui/node/p0;
.super Ljava/lang/Object;
.source "LayoutNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1611:1\n78#2,5:1612\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n*L\n1600#1:1612,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a,\u0010\u0005\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0013\u0010\u0008\u001a\u00020\u0007*\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001b\u0010\u000c\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "T",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Lkotlin/Function0;",
        "block",
        "d",
        "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "Landroidx/compose/ui/node/z1;",
        "c",
        "(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;",
        "child",
        "",
        "b",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)V",
        "",
        "a",
        "Z",
        "DebugChanges",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/e;",
        "DefaultDensity",
        "ui"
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
        "SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1611:1\n78#2,5:1612\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n*L\n1600#1:1612,5\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Z

.field private static final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/unit/g;->b(FFILjava/lang/Object;)Landroidx/compose/ui/unit/e;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/compose/ui/node/p0;->b:Landroidx/compose/ui/unit/e;

    .line 12
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/ui/unit/e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/p0;->b:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/node/l0;->Z0(ILandroidx/compose/ui/node/l0;)V

    .line 12
    return-void
.end method

.method public static final c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;
    .locals 0
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "LayoutNode should be attached to an owner"

    .line 10
    invoke-static {p0}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 13
    move-result-object p0

    .line 14
    throw p0
.end method

.method public static final d(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 0
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/node/l0;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/l0;->d2(Ljava/lang/Throwable;)Ljava/lang/Void;

    .line 10
    const/4 p0, 0x0

    .line 11
    throw p0
.end method
