.class public final Landroidx/compose/foundation/gestures/n0;
.super Landroidx/compose/ui/g0$d;
.source "ContentInViewNode.kt"

# interfaces
.implements Landroidx/compose/foundation/relocation/i;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/e1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/n0$a;,
        Landroidx/compose/foundation/gestures/n0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n+ 2 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,499:1\n498#2:500\n51#3,4:501\n51#3,4:524\n351#4,11:505\n59#5:516\n54#5:520\n54#5:565\n59#5:567\n90#6:517\n80#6:519\n85#6:521\n80#6:523\n70#6:529\n60#6:532\n60#6:546\n70#6:549\n70#6:552\n53#6,3:555\n60#6:559\n53#6,3:562\n85#6:566\n90#6:568\n60#6:570\n70#6:573\n32#7:518\n32#7:522\n61#8:528\n57#8:531\n61#8:551\n57#8:558\n57#8:569\n61#8:572\n23#9:530\n23#9:533\n23#9:547\n23#9:550\n23#9:553\n23#9:560\n23#9:571\n23#9:574\n108#10:534\n109#10:543\n448#11,8:535\n150#12:544\n65#12:545\n69#12:548\n30#13:554\n30#13:561\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n*L\n111#1:500\n116#1:501,4\n200#1:524,4\n132#1:505,11\n159#1:516\n161#1:520\n452#1:565\n453#1:567\n159#1:517\n159#1:519\n161#1:521\n161#1:523\n345#1:529\n351#1:532\n405#1:546\n406#1:549\n433#1:552\n426#1:555,3\n443#1:559\n437#1:562,3\n452#1:566\n453#1:568\n458#1:570\n459#1:573\n159#1:518\n161#1:522\n345#1:528\n351#1:531\n433#1:551\n443#1:558\n458#1:569\n459#1:572\n345#1:530\n351#1:533\n405#1:547\n406#1:550\n433#1:553\n443#1:560\n458#1:571\n459#1:574\n359#1:534\n359#1:543\n359#1:535,8\n387#1:544\n405#1:545\n406#1:548\n426#1:554\n437#1:561\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001TB9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\'\u0010$\u001a\u00020\t*\u00020\u000e2\u0008\u0008\u0002\u0010\"\u001a\u00020!2\u0008\u0008\u0002\u0010#\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\'\u0010(\u001a\u00020\'2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001c\u0010,\u001a\u00020+*\u00020!2\u0006\u0010*\u001a\u00020!H\u0082\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u001c\u0010/\u001a\u00020+*\u00020.2\u0006\u0010*\u001a\u00020.H\u0082\u0002\u00a2\u0006\u0004\u0008/\u0010-J\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00081\u0010 J \u00102\u001a\u00020\u00162\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0096@\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u00084\u0010\u0018J\'\u00105\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u00085\u00106R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u001a\u0010D\u001a\u00020\t8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008A\u0010<\u001a\u0004\u0008B\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010<R$\u0010O\u001a\u00020!2\u0006\u0010J\u001a\u00020!8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010<R\u0014\u0010S\u001a\u00020!8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010N\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/n0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/foundation/relocation/i;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/e1;",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/foundation/gestures/g5;",
        "scrollingLogic",
        "",
        "reverseDirection",
        "Landroidx/compose/foundation/gestures/k0;",
        "bringIntoViewSpec",
        "Lkotlin/Function0;",
        "Lo0/j;",
        "getFocusedRect",
        "<init>",
        "(Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/g5;ZLandroidx/compose/foundation/gestures/k0;Lkotlin/jvm/functions/Function0;)V",
        "Bc",
        "()Landroidx/compose/foundation/gestures/k0;",
        "Landroidx/compose/ui/unit/r;",
        "viewportAdjustmentForReverseScroll",
        "",
        "yc",
        "(J)V",
        "",
        "pc",
        "(Landroidx/compose/foundation/gestures/k0;J)F",
        "tc",
        "()Lo0/j;",
        "childBounds",
        "sc",
        "(Lo0/j;)Lo0/j;",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "containerOffset",
        "wc",
        "(Lo0/j;JJ)Z",
        "containerSize",
        "Lo0/g;",
        "Ac",
        "(Lo0/j;JJ)J",
        "other",
        "",
        "qc",
        "(JJ)I",
        "Lo0/n;",
        "rc",
        "localRect",
        "B8",
        "wa",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "w",
        "Cc",
        "(Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/gestures/k0;)V",
        "p",
        "Landroidx/compose/foundation/gestures/u3;",
        "q",
        "Landroidx/compose/foundation/gestures/g5;",
        "r",
        "Z",
        "s",
        "Landroidx/compose/foundation/gestures/k0;",
        "t",
        "Lkotlin/jvm/functions/Function0;",
        "u",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "Landroidx/compose/foundation/gestures/j0;",
        "v",
        "Landroidx/compose/foundation/gestures/j0;",
        "bringIntoViewRequests",
        "trackingFocusedChild",
        "value",
        "x",
        "J",
        "uc",
        "()J",
        "viewportSize",
        "y",
        "isAnimationRunning",
        "vc",
        "viewportSizeOrZero",
        "a",
        "foundation"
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
        "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n+ 2 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,499:1\n498#2:500\n51#3,4:501\n51#3,4:524\n351#4,11:505\n59#5:516\n54#5:520\n54#5:565\n59#5:567\n90#6:517\n80#6:519\n85#6:521\n80#6:523\n70#6:529\n60#6:532\n60#6:546\n70#6:549\n70#6:552\n53#6,3:555\n60#6:559\n53#6,3:562\n85#6:566\n90#6:568\n60#6:570\n70#6:573\n32#7:518\n32#7:522\n61#8:528\n57#8:531\n61#8:551\n57#8:558\n57#8:569\n61#8:572\n23#9:530\n23#9:533\n23#9:547\n23#9:550\n23#9:553\n23#9:560\n23#9:571\n23#9:574\n108#10:534\n109#10:543\n448#11,8:535\n150#12:544\n65#12:545\n69#12:548\n30#13:554\n30#13:561\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n*L\n111#1:500\n116#1:501,4\n200#1:524,4\n132#1:505,11\n159#1:516\n161#1:520\n452#1:565\n453#1:567\n159#1:517\n159#1:519\n161#1:521\n161#1:523\n345#1:529\n351#1:532\n405#1:546\n406#1:549\n433#1:552\n426#1:555,3\n443#1:559\n437#1:562,3\n452#1:566\n453#1:568\n458#1:570\n459#1:573\n159#1:518\n161#1:522\n345#1:528\n351#1:531\n433#1:551\n443#1:558\n458#1:569\n459#1:572\n345#1:530\n351#1:533\n405#1:547\n406#1:550\n433#1:553\n443#1:560\n458#1:571\n459#1:574\n359#1:534\n359#1:543\n359#1:535,8\n387#1:544\n405#1:545\n406#1:548\n426#1:554\n437#1:561\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I = 0x8


# instance fields
.field private p:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/foundation/gestures/g5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Z

.field private s:Landroidx/compose/foundation/gestures/k0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Z

.field private final v:Landroidx/compose/foundation/gestures/j0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Z

.field private x:J

.field private y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/g5;ZLandroidx/compose/foundation/gestures/k0;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/u3;",
            "Landroidx/compose/foundation/gestures/g5;",
            "Z",
            "Landroidx/compose/foundation/gestures/k0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/n0;->q:Landroidx/compose/foundation/gestures/g5;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/gestures/n0;->r:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/n0;->s:Landroidx/compose/foundation/gestures/k0;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/gestures/n0;->t:Lkotlin/jvm/functions/Function0;

    .line 14
    new-instance p1, Landroidx/compose/foundation/gestures/j0;

    .line 16
    invoke-direct {p1}, Landroidx/compose/foundation/gestures/j0;-><init>()V

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/gestures/n0;->v:Landroidx/compose/foundation/gestures/j0;

    .line 21
    invoke-static {}, Landroidx/compose/foundation/gestures/q0;->a()J

    .line 24
    move-result-wide p1

    .line 25
    iput-wide p1, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 27
    return-void
.end method

.method private final Ac(Lo0/j;JJ)J
    .locals 6

    .prologue
    .line 1
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 4
    move-result-wide p2

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 7
    sget-object v1, Landroidx/compose/foundation/gestures/n0$b;->a:[I

    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const-wide v3, 0xffffffffL

    .line 22
    const/16 v5, 0x20

    .line 24
    if-eq v0, v1, :cond_1

    .line 26
    const/4 v1, 0x2

    .line 27
    if-ne v0, v1, :cond_0

    .line 29
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/n0;->Bc()Landroidx/compose/foundation/gestures/k0;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 36
    move-result v1

    .line 37
    shr-long/2addr p4, v5

    .line 38
    long-to-int p4, p4

    .line 39
    int-to-float p4, p4

    .line 40
    sub-float/2addr v1, p4

    .line 41
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 44
    move-result p4

    .line 45
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 48
    move-result p1

    .line 49
    sub-float/2addr p4, p1

    .line 50
    shr-long p1, p2, v5

    .line 52
    long-to-int p1, p1

    .line 53
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    move-result p1

    .line 57
    invoke-interface {v0, v1, p4, p1}, Landroidx/compose/foundation/gestures/k0;->b(FFF)F

    .line 60
    move-result p1

    .line 61
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    move-result p1

    .line 65
    int-to-long p1, p1

    .line 66
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 69
    move-result p3

    .line 70
    int-to-long p3, p3

    .line 71
    shl-long/2addr p1, v5

    .line 72
    and-long/2addr p3, v3

    .line 73
    :goto_0
    or-long/2addr p1, p3

    .line 74
    return-wide p1

    .line 75
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 77
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 80
    throw p1

    .line 81
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/n0;->Bc()Landroidx/compose/foundation/gestures/k0;

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 88
    move-result v1

    .line 89
    and-long/2addr p4, v3

    .line 90
    long-to-int p4, p4

    .line 91
    int-to-float p4, p4

    .line 92
    sub-float/2addr v1, p4

    .line 93
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 96
    move-result p4

    .line 97
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 100
    move-result p1

    .line 101
    sub-float/2addr p4, p1

    .line 102
    and-long p1, p2, v3

    .line 104
    long-to-int p1, p1

    .line 105
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 108
    move-result p1

    .line 109
    invoke-interface {v0, v1, p4, p1}, Landroidx/compose/foundation/gestures/k0;->b(FFF)F

    .line 112
    move-result p1

    .line 113
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 116
    move-result p2

    .line 117
    int-to-long p2, p2

    .line 118
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 121
    move-result p1

    .line 122
    int-to-long p4, p1

    .line 123
    shl-long p1, p2, v5

    .line 125
    and-long p3, p4, v3

    .line 127
    goto :goto_0
.end method

.method private final Bc()Landroidx/compose/foundation/gestures/k0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->s:Landroidx/compose/foundation/gestures/k0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/foundation/gestures/m0;->c()Landroidx/compose/runtime/g6;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/gestures/k0;

    .line 15
    :cond_0
    return-object v0
.end method

.method public static final synthetic gc(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;J)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/n0;->pc(Landroidx/compose/foundation/gestures/k0;J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic hc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/n0;->v:Landroidx/compose/foundation/gestures/j0;

    .line 3
    return-object p0
.end method

.method public static final synthetic ic(Landroidx/compose/foundation/gestures/n0;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/n0;->t:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic jc(Landroidx/compose/foundation/gestures/n0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/gestures/n0;->r:Z

    .line 3
    return p0
.end method

.method public static final synthetic kc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/g5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/n0;->q:Landroidx/compose/foundation/gestures/g5;

    .line 3
    return-object p0
.end method

.method public static final synthetic lc(Landroidx/compose/foundation/gestures/n0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/gestures/n0;->w:Z

    .line 3
    return p0
.end method

.method public static final synthetic mc(Landroidx/compose/foundation/gestures/n0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/gestures/n0;->y:Z

    .line 3
    return p0
.end method

.method public static final synthetic nc(Landroidx/compose/foundation/gestures/n0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/n0;->y:Z

    .line 3
    return-void
.end method

.method public static final synthetic oc(Landroidx/compose/foundation/gestures/n0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/n0;->w:Z

    .line 3
    return-void
.end method

.method private final pc(Landroidx/compose/foundation/gestures/k0;J)F
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 3
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/n0;->tc()Lo0/j;

    .line 6
    move-result-object v2

    .line 7
    if-nez v2, :cond_1

    .line 9
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/n0;->w:Z

    .line 11
    if-eqz v2, :cond_0

    .line 13
    iget-object v2, p0, Landroidx/compose/foundation/gestures/n0;->t:Lkotlin/jvm/functions/Function0;

    .line 15
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lo0/j;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-nez v2, :cond_1

    .line 25
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 30
    move-result-wide v0

    .line 31
    iget-object v3, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 33
    sget-object v4, Landroidx/compose/foundation/gestures/n0$b;->a:[I

    .line 35
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 38
    move-result v3

    .line 39
    aget v3, v4, v3

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eq v3, v4, :cond_3

    .line 44
    const/4 v4, 0x2

    .line 45
    if-ne v3, v4, :cond_2

    .line 47
    invoke-virtual {v2}, Lo0/j;->t()F

    .line 50
    move-result v3

    .line 51
    const/16 v4, 0x20

    .line 53
    shr-long/2addr p2, v4

    .line 54
    long-to-int p2, p2

    .line 55
    int-to-float p2, p2

    .line 56
    sub-float/2addr v3, p2

    .line 57
    invoke-virtual {v2}, Lo0/j;->x()F

    .line 60
    move-result p2

    .line 61
    invoke-virtual {v2}, Lo0/j;->t()F

    .line 64
    move-result p3

    .line 65
    sub-float/2addr p2, p3

    .line 66
    shr-long/2addr v0, v4

    .line 67
    long-to-int p3, v0

    .line 68
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 71
    move-result p3

    .line 72
    invoke-interface {p1, v3, p2, p3}, Landroidx/compose/foundation/gestures/k0;->b(FFF)F

    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 79
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 82
    throw p1

    .line 83
    :cond_3
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 86
    move-result v3

    .line 87
    const-wide v4, 0xffffffffL

    .line 92
    and-long/2addr p2, v4

    .line 93
    long-to-int p2, p2

    .line 94
    int-to-float p2, p2

    .line 95
    sub-float/2addr v3, p2

    .line 96
    invoke-virtual {v2}, Lo0/j;->j()F

    .line 99
    move-result p2

    .line 100
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 103
    move-result p3

    .line 104
    sub-float/2addr p2, p3

    .line 105
    and-long/2addr v0, v4

    .line 106
    long-to-int p3, v0

    .line 107
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 110
    move-result p3

    .line 111
    invoke-interface {p1, v3, p2, p3}, Landroidx/compose/foundation/gestures/k0;->b(FFF)F

    .line 114
    move-result p1

    .line 115
    return p1
.end method

.method private final qc(JJ)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/n0$b;->a:[I

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    const/16 v0, 0x20

    .line 19
    shr-long/2addr p1, v0

    .line 20
    long-to-int p1, p1

    .line 21
    shr-long p2, p3, v0

    .line 23
    long-to-int p2, p2

    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 31
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 34
    throw p1

    .line 35
    :cond_1
    const-wide v0, 0xffffffffL

    .line 40
    and-long/2addr p1, v0

    .line 41
    long-to-int p1, p1

    .line 42
    and-long p2, p3, v0

    .line 44
    long-to-int p2, p2

    .line 45
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 48
    move-result p1

    .line 49
    return p1
.end method

.method private final rc(JJ)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/n0$b;->a:[I

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    const/16 v0, 0x20

    .line 19
    shr-long/2addr p1, v0

    .line 20
    long-to-int p1, p1

    .line 21
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    move-result p1

    .line 25
    shr-long p2, p3, v0

    .line 27
    long-to-int p2, p2

    .line 28
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result p2

    .line 32
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 39
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 42
    throw p1

    .line 43
    :cond_1
    const-wide v0, 0xffffffffL

    .line 48
    and-long/2addr p1, v0

    .line 49
    long-to-int p1, p1

    .line 50
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    move-result p1

    .line 54
    and-long p2, p3, v0

    .line 56
    long-to-int p2, p2

    .line 57
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 60
    move-result p2

    .line 61
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method private final sc(Lo0/j;)Lo0/j;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 4
    move-result-wide v2

    .line 5
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 13
    move-result-wide v4

    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/n0;->Ac(Lo0/j;JJ)J

    .line 19
    move-result-wide v2

    .line 20
    const-wide v4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 25
    xor-long/2addr v2, v4

    .line 26
    invoke-virtual {v1, v2, v3}, Lo0/j;->T(J)Lo0/j;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method private final tc()Lo0/j;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->v:Landroidx/compose/foundation/gestures/j0;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/gestures/j0;->b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 10
    move-result v1

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 13
    iget-object v0, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 15
    array-length v2, v0

    .line 16
    const/4 v3, 0x0

    .line 17
    if-ge v1, v2, :cond_3

    .line 19
    :goto_0
    if-ltz v1, :cond_3

    .line 21
    aget-object v2, v0, v1

    .line 23
    check-cast v2, Landroidx/compose/foundation/gestures/n0$a;

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lo0/j;

    .line 35
    if-eqz v2, :cond_2

    .line 37
    invoke-virtual {v2}, Lo0/j;->z()J

    .line 40
    move-result-wide v4

    .line 41
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 44
    move-result-wide v6

    .line 45
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 48
    move-result-wide v6

    .line 49
    invoke-direct {p0, v4, v5, v6, v7}, Landroidx/compose/foundation/gestures/n0;->rc(JJ)I

    .line 52
    move-result v4

    .line 53
    if-gtz v4, :cond_0

    .line 55
    move-object v3, v2

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    if-nez v3, :cond_1

    .line 59
    return-object v2

    .line 60
    :cond_1
    return-object v3

    .line 61
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    return-object v3
.end method

.method private final wc(Lo0/j;JJ)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/gestures/n0;->Ac(Lo0/j;JJ)J

    .line 4
    move-result-wide p1

    .line 5
    const/16 p3, 0x20

    .line 7
    shr-long p3, p1, p3

    .line 9
    long-to-int p3, p3

    .line 10
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    move-result p3

    .line 14
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 17
    move-result p3

    .line 18
    const/high16 p4, 0x3f000000    # 0.5f

    .line 20
    cmpg-float p3, p3, p4

    .line 22
    if-gtz p3, :cond_0

    .line 24
    const-wide v0, 0xffffffffL

    .line 29
    and-long/2addr p1, v0

    .line 30
    long-to-int p1, p1

    .line 31
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result p1

    .line 35
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 38
    move-result p1

    .line 39
    cmpg-float p1, p1, p4

    .line 41
    if-gtz p1, :cond_0

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method static xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 8
    move-result-wide p2

    .line 9
    :cond_0
    move-wide v2, p2

    .line 10
    and-int/lit8 p2, p6, 0x2

    .line 12
    if-eqz p2, :cond_1

    .line 14
    sget-object p2, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 22
    move-result-wide p4

    .line 23
    :cond_1
    move-object v0, p0

    .line 24
    move-object v1, p1

    .line 25
    move-wide v4, p4

    .line 26
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/n0;->wc(Lo0/j;JJ)Z

    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method private final yc(J)V
    .locals 10

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/n0;->Bc()Landroidx/compose/foundation/gestures/k0;

    .line 4
    move-result-object v3

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/n0;->y:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string v0, "launchAnimation called when previous animation was running"

    .line 11
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 14
    :cond_0
    new-instance v2, Landroidx/compose/foundation/gestures/m6;

    .line 16
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/n0;->Bc()Landroidx/compose/foundation/gestures/k0;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/k0;->a()Landroidx/compose/animation/core/n;

    .line 23
    move-result-object v0

    .line 24
    invoke-direct {v2, v0}, Landroidx/compose/foundation/gestures/m6;-><init>(Landroidx/compose/animation/core/n;)V

    .line 27
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 30
    move-result-object v7

    .line 31
    sget-object v8, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 33
    new-instance v0, Landroidx/compose/foundation/gestures/n0$c;

    .line 35
    const/4 v6, 0x0

    .line 36
    move-object v1, p0

    .line 37
    move-wide v4, p1

    .line 38
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/n0$c;-><init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;JLkotlin/coroutines/Continuation;)V

    .line 41
    move-object v6, v8

    .line 42
    const/4 v8, 0x1

    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    move-object v4, v7

    .line 46
    move-object v7, v0

    .line 47
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 50
    return-void
.end method

.method static zc(Landroidx/compose/foundation/gestures/n0;JILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0;->yc(J)V

    .line 17
    return-void
.end method


# virtual methods
.method public B8(Lo0/j;)Lo0/j;
    .locals 4
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 3
    invoke-static {}, Landroidx/compose/foundation/gestures/q0;->a()J

    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const-string v0, "Expected BringIntoViewRequester to not be used before parents are placed."

    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 18
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/n0;->sc(Lo0/j;)Lo0/j;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final Cc(Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/gestures/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/n0;->r:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/n0;->s:Landroidx/compose/foundation/gestures/k0;

    .line 7
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/n0;->u:Z

    .line 3
    return v0
.end method

.method public final uc()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 3
    return-wide v0
.end method

.method public final vc()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 3
    invoke-static {}, Landroidx/compose/foundation/gestures/q0;->a()J

    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 21
    move-result-wide v0

    .line 22
    :cond_0
    return-wide v0
.end method

.method public w(J)V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 4
    move-result-wide v2

    .line 5
    iput-wide p1, p0, Landroidx/compose/foundation/gestures/n0;->x:J

    .line 7
    invoke-direct {p0, p1, p2, v2, v3}, Landroidx/compose/foundation/gestures/n0;->qc(JJ)I

    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_1

    .line 13
    :cond_0
    move-object v0, p0

    .line 14
    goto :goto_3

    .line 15
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/n0;->r:Z

    .line 17
    if-nez v0, :cond_3

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 21
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v5, 0x20

    .line 26
    const-wide v6, 0xffffffffL

    .line 31
    if-ne v0, v1, :cond_2

    .line 33
    and-long v0, v2, v6

    .line 35
    long-to-int v0, v0

    .line 36
    and-long/2addr p1, v6

    .line 37
    long-to-int p1, p1

    .line 38
    sub-int/2addr v0, p1

    .line 39
    int-to-long p1, v4

    .line 40
    shl-long/2addr p1, v5

    .line 41
    int-to-long v0, v0

    .line 42
    :goto_0
    and-long/2addr v0, v6

    .line 43
    or-long/2addr p1, v0

    .line 44
    :goto_1
    move-wide v8, p1

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    shr-long v0, v2, v5

    .line 48
    long-to-int v0, v0

    .line 49
    shr-long/2addr p1, v5

    .line 50
    long-to-int p1, p1

    .line 51
    sub-int/2addr v0, p1

    .line 52
    int-to-long p1, v0

    .line 53
    shl-long/2addr p1, v5

    .line 54
    int-to-long v0, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 64
    move-result-wide p1

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0;->t:Lkotlin/jvm/functions/Function0;

    .line 68
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    move-object v1, p1

    .line 73
    check-cast v1, Lo0/j;

    .line 75
    if-eqz v1, :cond_0

    .line 77
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/n0;->y:Z

    .line 79
    if-nez p1, :cond_0

    .line 81
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/n0;->w:Z

    .line 83
    if-nez p1, :cond_0

    .line 85
    const/4 v6, 0x2

    .line 86
    const/4 v7, 0x0

    .line 87
    const-wide/16 v4, 0x0

    .line 89
    move-object v0, p0

    .line 90
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/n0;->xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z

    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_0

    .line 96
    const/4 v10, 0x1

    .line 97
    const/4 v11, 0x0

    .line 98
    const-wide/16 v6, 0x0

    .line 100
    move-object v4, p0

    .line 101
    move-object v5, v1

    .line 102
    invoke-static/range {v4 .. v11}, Landroidx/compose/foundation/gestures/n0;->xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z

    .line 105
    move-result p1

    .line 106
    move-object v0, v4

    .line 107
    if-nez p1, :cond_4

    .line 109
    const/4 p1, 0x1

    .line 110
    iput-boolean p1, v0, Landroidx/compose/foundation/gestures/n0;->w:Z

    .line 112
    invoke-direct {p0, v8, v9}, Landroidx/compose/foundation/gestures/n0;->yc(J)V

    .line 115
    :cond_4
    :goto_3
    return-void
.end method

.method public wa(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Lo0/j;

    .line 8
    if-eqz v2, :cond_2

    .line 10
    const/4 v7, 0x3

    .line 11
    const/4 v8, 0x0

    .line 12
    const-wide/16 v3, 0x0

    .line 14
    const-wide/16 v5, 0x0

    .line 16
    move-object v1, p0

    .line 17
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/gestures/n0;->xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_3

    .line 23
    new-instance v0, Lkotlinx/coroutines/p;

    .line 25
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 28
    move-result-object p2

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-direct {v0, p2, v2}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 33
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 36
    new-instance p2, Landroidx/compose/foundation/gestures/n0$a;

    .line 38
    invoke-direct {p2, p1, v0}, Landroidx/compose/foundation/gestures/n0$a;-><init>(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/n;)V

    .line 41
    iget-object p1, v1, Landroidx/compose/foundation/gestures/n0;->v:Landroidx/compose/foundation/gestures/j0;

    .line 43
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/j0;->d(Landroidx/compose/foundation/gestures/n0$a;)Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_0

    .line 49
    iget-boolean p1, v1, Landroidx/compose/foundation/gestures/n0;->y:Z

    .line 51
    if-nez p1, :cond_0

    .line 53
    const-wide/16 p1, 0x0

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-static {p0, p1, p2, v2, v3}, Landroidx/compose/foundation/gestures/n0;->zc(Landroidx/compose/foundation/gestures/n0;JILjava/lang/Object;)V

    .line 59
    :cond_0
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 65
    if-ne p1, p2, :cond_1

    .line 67
    return-object p1

    .line 68
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p1

    .line 71
    :cond_2
    move-object v1, p0

    .line 72
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    return-object p1
.end method
