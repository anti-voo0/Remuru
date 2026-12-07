.class final Landroidx/compose/foundation/gestures/o;
.super Landroidx/compose/foundation/gestures/e2;
.source "AnchoredDraggable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/compose/foundation/gestures/e2;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1819:1\n1#2:1820\n30#3:1821\n53#4,3:1822\n70#4:1826\n60#4:1829\n69#5:1825\n65#5:1828\n23#6:1827\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n*L\n521#1:1821\n521#1:1822,3\n534#1:1826\n534#1:1829\n534#1:1825\n534#1:1828\n534#1:1827\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002BW\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008!\u0010\u001fJ\u0013\u0010\"\u001a\u00020\u0019*\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0013\u0010$\u001a\u00020\u0019*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008$\u0010#J\u0013\u0010%\u001a\u00020 *\u00020 H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0013\u0010\'\u001a\u00020\u001d*\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0015JO\u00103\u001a\u00020\u00132=\u00102\u001a9\u0008\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110,\u00a2\u0006\u000c\u0008-\u0012\u0008\u0008.\u0012\u0004\u0008\u0008(/\u0012\u0004\u0012\u00020\u00130+\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001300\u0012\u0006\u0012\u0004\u0018\u0001010*H\u0096@\u00a2\u0006\u0004\u00083\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u0010:\u001a\u00020\u00132\u0006\u00109\u001a\u000208H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008<\u0010=J]\u0010>\u001a\u00020\u00132\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\t\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008>\u0010\u0012R\u001c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010DR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\"\u0010N\u001a\u00020\u000f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008J\u0010I\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010\u0018R\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0014\u0010T\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010=\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/o;",
        "T",
        "Landroidx/compose/foundation/gestures/e2;",
        "Landroidx/compose/foundation/gestures/y;",
        "state",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "enabled",
        "reverseDirection",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "startDragImmediately",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "<init>",
        "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V",
        "",
        "Jd",
        "()V",
        "newFlingBehavior",
        "Kd",
        "(Landroidx/compose/foundation/gestures/y2;)V",
        "",
        "velocity",
        "yd",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lo0/g;",
        "Gd",
        "(F)J",
        "Landroidx/compose/ui/unit/d0;",
        "Hd",
        "Ed",
        "(J)F",
        "Fd",
        "Bd",
        "(J)J",
        "Cd",
        "Pb",
        "r0",
        "Lkotlin/Function2;",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/gestures/d1$b;",
        "Lkotlin/ParameterName;",
        "name",
        "dragDelta",
        "Lkotlin/coroutines/Continuation;",
        "",
        "forEachDelta",
        "yc",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "startedPosition",
        "Qc",
        "(J)V",
        "Landroidx/compose/foundation/gestures/d1$d;",
        "event",
        "Rc",
        "(Landroidx/compose/foundation/gestures/d1$d;)V",
        "ld",
        "()Z",
        "Id",
        "Y",
        "Landroidx/compose/foundation/gestures/y;",
        "Z",
        "Landroidx/compose/foundation/gestures/u3;",
        "p0",
        "Ljava/lang/Boolean;",
        "p1",
        "Landroidx/compose/foundation/f5;",
        "Q1",
        "p2",
        "Landroidx/compose/foundation/gestures/y2;",
        "w2",
        "zd",
        "()Landroidx/compose/foundation/gestures/y2;",
        "Dd",
        "resolvedFlingBehavior",
        "Landroidx/compose/ui/unit/e;",
        "x2",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Ad",
        "isReverseDirection",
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
        "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1819:1\n1#2:1820\n30#3:1821\n53#4,3:1822\n70#4:1826\n60#4:1829\n69#5:1825\n65#5:1828\n23#6:1827\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n*L\n521#1:1821\n521#1:1822,3\n534#1:1826\n534#1:1829\n534#1:1825\n534#1:1828\n534#1:1827\n*E\n"
    }
.end annotation


# instance fields
.field private Q1:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Y:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private Z:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p0:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p1:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p2:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field public w2:Landroidx/compose/foundation/gestures/y2;

.field private x2:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/gestures/y2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/gestures/k;->u()Lkotlin/jvm/functions/Function1;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p3, p5, p2}, Landroidx/compose/foundation/gestures/e2;-><init>(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 10
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 12
    iput-object p4, p0, Landroidx/compose/foundation/gestures/o;->p0:Ljava/lang/Boolean;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/gestures/o;->p1:Landroidx/compose/foundation/f5;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/gestures/o;->Q1:Ljava/lang/Boolean;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/gestures/o;->p2:Landroidx/compose/foundation/gestures/y2;

    .line 20
    return-void
.end method

.method private final Ad()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->p0:Ljava/lang/Boolean;

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 19
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0

    .line 27
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    move-result v0

    .line 34
    return v0
.end method

.method private final Bd(J)J
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/o;->Ad()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/high16 v0, -0x40800000    # -1.0f

    .line 9
    :goto_0
    invoke-static {p1, p2, v0}, Landroidx/compose/ui/unit/d0;->s(JF)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1

    .line 14
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    goto :goto_0
.end method

.method private final Cd(J)J
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/o;->Ad()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/high16 v0, -0x40800000    # -1.0f

    .line 9
    :goto_0
    invoke-static {p1, p2, v0}, Lo0/g;->y(JF)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1

    .line 14
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    goto :goto_0
.end method

.method private final Ed(J)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method private final Fd(J)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const-wide v0, 0xffffffffL

    .line 12
    and-long/2addr p1, v0

    .line 13
    :goto_0
    long-to-int p1, p1

    .line 14
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_0
    const/16 v0, 0x20

    .line 21
    shr-long/2addr p1, v0

    .line 22
    goto :goto_0
.end method

.method private final Gd(F)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    move v1, p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v2

    .line 11
    :goto_0
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 13
    if-ne v0, v3, :cond_1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move p1, v2

    .line 17
    :goto_1
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 20
    move-result v0

    .line 21
    int-to-long v0, v0

    .line 22
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    move-result p1

    .line 26
    int-to-long v2, p1

    .line 27
    const/16 p1, 0x20

    .line 29
    shl-long/2addr v0, p1

    .line 30
    const-wide v4, 0xffffffffL

    .line 35
    and-long/2addr v2, v4

    .line 36
    or-long/2addr v0, v2

    .line 37
    return-wide v0
.end method

.method private final Hd(F)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    move v1, p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v2

    .line 11
    :goto_0
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 13
    if-ne v0, v3, :cond_1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move p1, v2

    .line 17
    :goto_1
    invoke-static {v1, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method private final Jd()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o;->x2:Landroidx/compose/ui/unit/e;

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/gestures/o;->x2:Landroidx/compose/ui/unit/e;

    .line 23
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->p2:Landroidx/compose/foundation/gestures/y2;

    .line 25
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/o;->Kd(Landroidx/compose/foundation/gestures/y2;)V

    .line 28
    return-void
.end method

.method private final Kd(Landroidx/compose/foundation/gestures/y2;)V
    .locals 3

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/c;->f()Landroidx/compose/animation/core/n;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/c;->e()Lkotlin/jvm/functions/Function1;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 20
    move-result-object v1

    .line 21
    iput-object v1, p0, Landroidx/compose/foundation/gestures/o;->x2:Landroidx/compose/ui/unit/e;

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 25
    invoke-static {v2, v1, p1, v0}, Landroidx/compose/foundation/gestures/k;->F(Landroidx/compose/foundation/gestures/y;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;

    .line 28
    move-result-object p1

    .line 29
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o;->w2:Landroidx/compose/foundation/gestures/y2;

    .line 31
    return-void
.end method

.method public static final synthetic pd(Landroidx/compose/foundation/gestures/o;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/o;->yd(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic qd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/f5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/o;->p1:Landroidx/compose/foundation/f5;

    .line 3
    return-object p0
.end method

.method public static final synthetic rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 3
    return-object p0
.end method

.method public static final synthetic sd(Landroidx/compose/foundation/gestures/o;J)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/o;->Bd(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic td(Landroidx/compose/foundation/gestures/o;J)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/o;->Cd(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic ud(Landroidx/compose/foundation/gestures/o;J)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/o;->Ed(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic vd(Landroidx/compose/foundation/gestures/o;J)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/o;->Fd(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic wd(Landroidx/compose/foundation/gestures/o;F)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/o;->Gd(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic xd(Landroidx/compose/foundation/gestures/o;F)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/o;->Hd(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private final yd(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/o$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/o$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/o$b;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/o$b;->d:I

    .line 19
    :goto_0
    move-object v4, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/o$b;

    .line 23
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/gestures/o$b;-><init>(Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v4, Landroidx/compose/foundation/gestures/o$b;->b:Ljava/lang/Object;

    .line 29
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v4, Landroidx/compose/foundation/gestures/o$b;->d:I

    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_3

    .line 37
    if-eq v1, v3, :cond_2

    .line 39
    if-ne v1, v2, :cond_1

    .line 41
    iget-object p1, v4, Landroidx/compose/foundation/gestures/o$b;->a:Ljava/lang/Object;

    .line 43
    check-cast p1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 45
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    return-object p2

    .line 61
    :cond_3
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object p2, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 66
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/y;->I()Z

    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_5

    .line 72
    iget-object p2, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 74
    iput v3, v4, Landroidx/compose/foundation/gestures/o$b;->d:I

    .line 76
    invoke-virtual {p2, p1, v4}, Landroidx/compose/foundation/gestures/y;->b0(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    return-object p1

    .line 84
    :cond_5
    new-instance p2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 86
    invoke-direct {p2}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 89
    iput p1, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 91
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 93
    new-instance v3, Landroidx/compose/foundation/gestures/o$c;

    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-direct {v3, p0, p2, p1, v5}, Landroidx/compose/foundation/gestures/o$c;-><init>(Landroidx/compose/foundation/gestures/o;Lkotlin/jvm/internal/Ref$FloatRef;FLkotlin/coroutines/Continuation;)V

    .line 99
    iput-object p2, v4, Landroidx/compose/foundation/gestures/o$b;->a:Ljava/lang/Object;

    .line 101
    iput v2, v4, Landroidx/compose/foundation/gestures/o$b;->d:I

    .line 103
    const/4 v2, 0x0

    .line 104
    const/4 v5, 0x1

    .line 105
    const/4 v6, 0x0

    .line 106
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/y;->n(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 109
    move-result-object p1

    .line 110
    if-ne p1, v0, :cond_6

    .line 112
    :goto_2
    return-object v0

    .line 113
    :cond_6
    move-object p1, p2

    .line 114
    :goto_3
    iget p1, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 116
    new-instance p2, Ljava/lang/Float;

    .line 118
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 121
    return-object p2
.end method


# virtual methods
.method public final Dd(Landroidx/compose/foundation/gestures/y2;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o;->w2:Landroidx/compose/foundation/gestures/y2;

    .line 3
    return-void
.end method

.method public final Id(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V
    .locals 8
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Ljava/lang/Boolean;",
            "Landroidx/compose/foundation/gestures/y2;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p8

    .line 3
    iput-object v3, p0, Landroidx/compose/foundation/gestures/o;->p2:Landroidx/compose/foundation/gestures/y2;

    .line 5
    iget-object v5, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 7
    invoke-static {v5, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v5

    .line 11
    const/4 v6, 0x1

    .line 12
    if-nez v5, :cond_0

    .line 14
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 16
    invoke-direct {p0, v3}, Landroidx/compose/foundation/gestures/o;->Kd(Landroidx/compose/foundation/gestures/y2;)V

    .line 19
    move v1, v6

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 24
    if-eq v3, p2, :cond_1

    .line 26
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o;->Z:Landroidx/compose/foundation/gestures/u3;

    .line 28
    move v1, v6

    .line 29
    :cond_1
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o;->p0:Ljava/lang/Boolean;

    .line 31
    invoke-static {v3, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 37
    iput-object p4, p0, Landroidx/compose/foundation/gestures/o;->p0:Ljava/lang/Boolean;

    .line 39
    move v5, v6

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v5, v1

    .line 42
    :goto_1
    iput-object p7, p0, Landroidx/compose/foundation/gestures/o;->Q1:Ljava/lang/Boolean;

    .line 44
    iput-object p6, p0, Landroidx/compose/foundation/gestures/o;->p1:Landroidx/compose/foundation/f5;

    .line 46
    const/4 v6, 0x1

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v1, 0x0

    .line 49
    move-object v0, p0

    .line 50
    move-object v4, p2

    .line 51
    move v2, p3

    .line 52
    move-object v3, p5

    .line 53
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/e2;->od(Landroidx/compose/foundation/gestures/e2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;ZILjava/lang/Object;)V

    .line 56
    return-void
.end method

.method public Pb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->p2:Landroidx/compose/foundation/gestures/y2;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/o;->Kd(Landroidx/compose/foundation/gestures/y2;)V

    .line 6
    return-void
.end method

.method public Qc(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public Rc(Landroidx/compose/foundation/gestures/d1$d;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/gestures/d1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 11
    move-result-object v1

    .line 12
    new-instance v4, Landroidx/compose/foundation/gestures/o$d;

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {v4, p0, p1, v0}, Landroidx/compose/foundation/gestures/o$d;-><init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)V

    .line 18
    const/4 v5, 0x3

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 25
    return-void
.end method

.method public ld()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Q1:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->L()Z

    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public r0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->s4()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/o;->Jd()V

    .line 13
    :cond_0
    return-void
.end method

.method public yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function2;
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/d1$b;",
            "Lkotlin/Unit;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->Y:Landroidx/compose/foundation/gestures/y;

    .line 3
    new-instance v2, Landroidx/compose/foundation/gestures/o$a;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p1, p0, v1}, Landroidx/compose/foundation/gestures/o$a;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v3, p2

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/y;->n(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p1, p2, :cond_0

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p1
.end method

.method public final zd()Landroidx/compose/foundation/gestures/y2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o;->w2:Landroidx/compose/foundation/gestures/y2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "resolvedFlingBehavior"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method
