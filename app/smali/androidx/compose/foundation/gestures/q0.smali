.class public final Landroidx/compose/foundation/gestures/q0;
.super Ljava/lang/Object;
.source "ContentInViewNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,499:1\n30#2:500\n80#3:501\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n*L\n495#1:500\n495#1:501\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\u001a\"\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0001H\u0082\u0008\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0008\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\n\"\u0014\u0010\u000f\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/unit/v;",
        "Lkotlin/Function0;",
        "other",
        "b",
        "(JLkotlin/jvm/functions/Function0;)J",
        "",
        "a",
        "Z",
        "DEBUG",
        "",
        "Ljava/lang/String;",
        "TAG",
        "",
        "c",
        "F",
        "MinScrollThreshold",
        "d",
        "J",
        "UnspecifiedIntSize",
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
        "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,499:1\n30#2:500\n80#3:501\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n*L\n495#1:500\n495#1:501\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Z = false

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:F = 0.5f

.field private static final d:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    const-string v0, "ContentInViewModifier"

    sput-object v0, Landroidx/compose/foundation/gestures/q0;->b:Ljava/lang/String;

    .line 1
    const/4 v0, -0x1

    .line 2
    int-to-long v0, v0

    .line 3
    const/16 v2, 0x20

    .line 5
    shl-long v2, v0, v2

    .line 7
    const-wide v4, 0xffffffffL

    .line 12
    and-long/2addr v0, v4

    .line 13
    or-long/2addr v0, v2

    .line 14
    sput-wide v0, Landroidx/compose/foundation/gestures/q0;->d:J

    .line 16
    return-void
.end method

.method public static final synthetic a()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/gestures/q0;->d:J

    .line 3
    return-wide v0
.end method

.method private static final b(JLkotlin/jvm/functions/Function0;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/unit/v;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/gestures/q0;->d:J

    .line 3
    invoke-static {p0, p1, v0, v1}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroidx/compose/ui/unit/v;

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/unit/v;->q()J

    .line 18
    move-result-wide p0

    .line 19
    :cond_0
    return-wide p0
.end method
