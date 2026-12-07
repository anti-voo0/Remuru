.class public final Landroidx/compose/ui/window/a;
.super Ljava/lang/Object;
.source "Popup.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,164:1\n32#2:165\n80#3:166\n*S KotlinDebug\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n*L\n109#1:165\n109#1:166\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/window/a;",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/e;",
        "alignment",
        "Landroidx/compose/ui/unit/r;",
        "offset",
        "<init>",
        "(Landroidx/compose/ui/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/t;",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "Landroidx/compose/ui/e;",
        "b",
        "()Landroidx/compose/ui/e;",
        "J",
        "c",
        "()J",
        "ui"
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
        "SMAP\nPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,164:1\n32#2:165\n80#3:166\n*S KotlinDebug\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n*L\n109#1:165\n109#1:166\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/e;J)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/window/a;->a:Landroidx/compose/ui/e;

    iput-wide p2, p0, Landroidx/compose/ui/window/a;->b:J

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/window/a;-><init>(Landroidx/compose/ui/e;J)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 7
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/a;->a:Landroidx/compose/ui/e;

    .line 3
    sget-object p2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->z()J

    .line 15
    move-result-wide v3

    .line 16
    move-object v5, p4

    .line 17
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 20
    move-result-wide p3

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/window/a;->a:Landroidx/compose/ui/e;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 29
    move-result-wide v1

    .line 30
    move-wide v3, p5

    .line 31
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 34
    move-result-wide p5

    .line 35
    invoke-static {p5, p6}, Landroidx/compose/ui/unit/r;->w(J)J

    .line 38
    move-result-wide p5

    .line 39
    iget-wide v0, p0, Landroidx/compose/ui/window/a;->b:J

    .line 41
    const/16 p2, 0x20

    .line 43
    shr-long v2, v0, p2

    .line 45
    long-to-int v2, v2

    .line 46
    sget-object v3, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 48
    if-ne v5, v3, :cond_0

    .line 50
    const/4 v3, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v3, -0x1

    .line 53
    :goto_0
    mul-int/2addr v2, v3

    .line 54
    const-wide v3, 0xffffffffL

    .line 59
    and-long/2addr v0, v3

    .line 60
    long-to-int v0, v0

    .line 61
    int-to-long v1, v2

    .line 62
    shl-long/2addr v1, p2

    .line 63
    int-to-long v5, v0

    .line 64
    and-long/2addr v3, v5

    .line 65
    or-long v0, v1, v3

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->E()J

    .line 70
    move-result-wide p1

    .line 71
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 74
    move-result-wide p1

    .line 75
    invoke-static {p1, p2, p5, p6}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 78
    move-result-wide p1

    .line 79
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 82
    move-result-wide p1

    .line 83
    return-wide p1
.end method

.method public final b()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/a;->a:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/window/a;->b:J

    .line 3
    return-wide v0
.end method
