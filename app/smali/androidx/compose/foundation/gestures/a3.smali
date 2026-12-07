.class public final Landroidx/compose/foundation/gestures/a3;
.super Ljava/lang/Object;
.source "IndirectPointerInputDragCycleDetector.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/a3$a;,
        Landroidx/compose/foundation/gestures/a3$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n1#2:780\n88#3:781\n35#3,5:782\n89#3:787\n118#3:788\n35#3,5:789\n119#3:794\n118#3:795\n35#3,5:796\n119#3:801\n118#3:802\n35#3,5:803\n119#3:808\n88#3:810\n35#3,5:811\n89#3:816\n103#3:817\n35#3,5:818\n104#3:823\n118#3:824\n35#3,5:825\n119#3:830\n118#3:831\n35#3,5:832\n119#3:837\n273#4:809\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n*L\n173#1:781\n173#1:782,5\n173#1:787\n235#1:788\n235#1:789,5\n235#1:794\n244#1:795\n244#1:796,5\n244#1:801\n266#1:802\n266#1:803,5\n266#1:808\n360#1:810\n360#1:811,5\n360#1:816\n361#1:817\n361#1:818,5\n361#1:823\n402#1:824\n402#1:825,5\n402#1:830\n404#1:831\n404#1:832,5\n404#1:837\n291#1:809\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\'\u0010\u001c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010$\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\'\u0010\'\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010*\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\'\u0010-\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020,H\u0002\u00a2\u0006\u0004\u0008-\u0010.J1\u00104\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u000c2\u0006\u00100\u001a\u00020\u000c2\u0008\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u00084\u00105J)\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u000c2\u0008\u00102\u001a\u0004\u0018\u0001012\u0006\u00107\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u00088\u00109J!\u0010:\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u000c2\u0008\u00102\u001a\u0004\u0018\u000101H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008<\u0010\u001aJ\u001d\u0010=\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008=\u0010>J\r\u0010?\u001a\u00020\u0014\u00a2\u0006\u0004\u0008?\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010RR\u0016\u0010U\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010TR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010\\R\u0016\u0010^\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010TR\u0014\u0010`\u001a\u00020\"8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010_R\u0014\u0010b\u001a\u00020,8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010aR\u0014\u0010d\u001a\u00020&8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010cR\u0014\u0010f\u001a\u00020)8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010e\u00a8\u0006g"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/a3;",
        "",
        "Landroidx/compose/foundation/gestures/e2;",
        "node",
        "<init>",
        "(Landroidx/compose/foundation/gestures/e2;)V",
        "Landroidx/compose/foundation/gestures/o5;",
        "p",
        "()Landroidx/compose/foundation/gestures/o5;",
        "Lt0/h;",
        "q",
        "()Lt0/h;",
        "Ls0/f;",
        "initialDown",
        "Landroidx/compose/ui/input/pointer/e0;",
        "pointerId",
        "Lo0/g;",
        "initialTouchSlopPositionChange",
        "",
        "verifyConsumptionInFinalPass",
        "",
        "h",
        "(Ls0/f;JJZ)V",
        "j",
        "(J)V",
        "f",
        "()V",
        "touchSlopDetector",
        "g",
        "(Ls0/f;JLandroidx/compose/foundation/gestures/o5;)V",
        "Ls0/c;",
        "indirectPointerInputEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/foundation/gestures/a3$a$a;",
        "state",
        "o",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$a;)V",
        "Landroidx/compose/foundation/gestures/a3$a$c;",
        "l",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$c;)V",
        "Landroidx/compose/foundation/gestures/a3$a$b;",
        "k",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$b;)V",
        "Landroidx/compose/foundation/gestures/a3$a$d;",
        "m",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$d;)V",
        "down",
        "slopTriggerChange",
        "Ls0/d;",
        "primaryDirectionalMotionAxis",
        "overSlopOffset",
        "u",
        "(Ls0/f;Ls0/f;Ls0/d;J)V",
        "change",
        "dragAmount",
        "t",
        "(Ls0/f;Ls0/d;J)V",
        "v",
        "(Ls0/f;Ls0/d;)V",
        "s",
        "n",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V",
        "r",
        "a",
        "Landroidx/compose/foundation/gestures/e2;",
        "e",
        "()Landroidx/compose/foundation/gestures/e2;",
        "b",
        "Landroidx/compose/foundation/gestures/a3$a$a;",
        "_awaitDownState",
        "c",
        "Landroidx/compose/foundation/gestures/a3$a$d;",
        "_draggingState",
        "d",
        "Landroidx/compose/foundation/gestures/a3$a$c;",
        "_awaitTouchSlopState",
        "Landroidx/compose/foundation/gestures/a3$a$b;",
        "_awaitGesturePickupState",
        "Landroidx/compose/foundation/gestures/a3$a;",
        "Landroidx/compose/foundation/gestures/a3$a;",
        "currentDragState",
        "Lt0/h;",
        "velocityTracker",
        "J",
        "previousPositionOnScreen",
        "i",
        "Landroidx/compose/foundation/gestures/o5;",
        "Landroidx/compose/foundation/gestures/e3;",
        "Landroidx/compose/foundation/gestures/e3;",
        "touchSmooth",
        "Landroidx/compose/foundation/gestures/s3;",
        "Landroidx/compose/foundation/gestures/s3;",
        "offsetSmoother",
        "nodeOffset",
        "()Landroidx/compose/foundation/gestures/a3$a$a;",
        "awaitDownState",
        "()Landroidx/compose/foundation/gestures/a3$a$d;",
        "draggingState",
        "()Landroidx/compose/foundation/gestures/a3$a$c;",
        "awaitTouchSlopState",
        "()Landroidx/compose/foundation/gestures/a3$a$b;",
        "awaitGesturePickupState",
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
        "SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n1#2:780\n88#3:781\n35#3,5:782\n89#3:787\n118#3:788\n35#3,5:789\n119#3:794\n118#3:795\n35#3,5:796\n119#3:801\n118#3:802\n35#3,5:803\n119#3:808\n88#3:810\n35#3,5:811\n89#3:816\n103#3:817\n35#3,5:818\n104#3:823\n118#3:824\n35#3,5:825\n119#3:830\n118#3:831\n35#3,5:832\n119#3:837\n273#4:809\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n*L\n173#1:781\n173#1:782,5\n173#1:787\n235#1:788\n235#1:789,5\n235#1:794\n244#1:795\n244#1:796,5\n244#1:801\n266#1:802\n266#1:803,5\n266#1:808\n360#1:810\n360#1:811,5\n360#1:816\n361#1:817\n361#1:818,5\n361#1:823\n402#1:824\n402#1:825,5\n402#1:830\n404#1:831\n404#1:832,5\n404#1:837\n291#1:809\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/gestures/e2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/gestures/a3$a$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/foundation/gestures/a3$a$d;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/gestures/a3$a$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/foundation/gestures/a3$a$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/foundation/gestures/a3$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Lt0/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:J

.field private i:Landroidx/compose/foundation/gestures/o5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/foundation/gestures/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/foundation/gestures/s3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/e2;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/gestures/e2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 6
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->b()J

    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 17
    new-instance v0, Landroidx/compose/foundation/gestures/e3;

    .line 19
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/e3;-><init>()V

    .line 22
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->j:Landroidx/compose/foundation/gestures/e3;

    .line 24
    new-instance v0, Landroidx/compose/foundation/gestures/s3;

    .line 26
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/s3;-><init>()V

    .line 29
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->k:Landroidx/compose/foundation/gestures/s3;

    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Lo0/g;->c()J

    .line 37
    move-result-wide v0

    .line 38
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 40
    return-void
.end method

.method private final a()Landroidx/compose/foundation/gestures/a3$a$a;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->b:Landroidx/compose/foundation/gestures/a3$a$a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/a3$a$a;

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x3

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2, v3}, Landroidx/compose/foundation/gestures/a3$a$a;-><init>(Landroidx/compose/foundation/gestures/a3$a$a$a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->b:Landroidx/compose/foundation/gestures/a3$a$a;

    .line 15
    :cond_0
    return-object v0
.end method

.method private final b()Landroidx/compose/foundation/gestures/a3$a$b;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->e:Landroidx/compose/foundation/gestures/a3$a$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/gestures/a3$a$b;

    .line 7
    const/4 v6, 0x7

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/gestures/a3$a$b;-><init>(Ls0/f;JLandroidx/compose/foundation/gestures/o5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v1, p0, Landroidx/compose/foundation/gestures/a3;->e:Landroidx/compose/foundation/gestures/a3$a$b;

    .line 18
    return-object v1

    .line 19
    :cond_0
    return-object v0
.end method

.method private final c()Landroidx/compose/foundation/gestures/a3$a$c;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->d:Landroidx/compose/foundation/gestures/a3$a$c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/gestures/a3$a$c;

    .line 7
    const/4 v6, 0x7

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/gestures/a3$a$c;-><init>(Ls0/f;JZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v1, p0, Landroidx/compose/foundation/gestures/a3;->d:Landroidx/compose/foundation/gestures/a3$a$c;

    .line 18
    return-object v1

    .line 19
    :cond_0
    return-object v0
.end method

.method private final d()Landroidx/compose/foundation/gestures/a3$a$d;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->c:Landroidx/compose/foundation/gestures/a3$a$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/a3$a$d;

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const-wide/16 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v4, v1, v2}, Landroidx/compose/foundation/gestures/a3$a$d;-><init>(JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->c:Landroidx/compose/foundation/gestures/a3$a$d;

    .line 16
    :cond_0
    return-object v0
.end method

.method private final f()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->a()Landroidx/compose/foundation/gestures/a3$a$a;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/a3$a$a$a;->NotInitialized:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/a3$a$a;->c(Landroidx/compose/foundation/gestures/a3$a$a$a;)V

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/a3$a$a;->d(Z)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 16
    return-void
.end method

.method private final g(Ls0/f;JLandroidx/compose/foundation/gestures/o5;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->b()Landroidx/compose/foundation/gestures/a3$a$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/a3$a$b;->d(Ls0/f;)V

    .line 8
    invoke-virtual {v0, p2, p3}, Landroidx/compose/foundation/gestures/a3$a$b;->e(J)V

    .line 11
    const/4 p1, 0x1

    .line 12
    const/4 p2, 0x0

    .line 13
    const-wide/16 v1, 0x0

    .line 15
    invoke-static {p4, v1, v2, p1, p2}, Landroidx/compose/foundation/gestures/o5;->i(Landroidx/compose/foundation/gestures/o5;JILjava/lang/Object;)V

    .line 18
    invoke-virtual {v0, p4}, Landroidx/compose/foundation/gestures/a3$a$b;->f(Landroidx/compose/foundation/gestures/o5;)V

    .line 21
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 23
    return-void
.end method

.method private final h(Ls0/f;JJZ)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->c()Landroidx/compose/foundation/gestures/a3$a$c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/a3$a$c;->d(Ls0/f;)V

    .line 8
    invoke-virtual {v0, p2, p3}, Landroidx/compose/foundation/gestures/a3$a$c;->e(J)V

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 13
    if-nez p1, :cond_0

    .line 15
    new-instance v1, Landroidx/compose/foundation/gestures/o5;

    .line 17
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 22
    move-result-object v2

    .line 23
    const/4 v5, 0x2

    .line 24
    const/4 v6, 0x0

    .line 25
    const-wide/16 v3, 0x0

    .line 27
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/o5;-><init>(Landroidx/compose/foundation/gestures/u3;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    iput-object v1, p0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    if-eqz p1, :cond_1

    .line 35
    iget-object p2, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 37
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/o5;->j(Landroidx/compose/foundation/gestures/u3;)V

    .line 44
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 46
    if-eqz p1, :cond_2

    .line 48
    invoke-virtual {p1, p4, p5}, Landroidx/compose/foundation/gestures/o5;->h(J)V

    .line 51
    :cond_2
    :goto_0
    invoke-virtual {v0, p6}, Landroidx/compose/foundation/gestures/a3$a$c;->f(Z)V

    .line 54
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 56
    return-void
.end method

.method static i(Landroidx/compose/foundation/gestures/a3;Ls0/f;JJZILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x4

    .line 3
    if-eqz p8, :cond_0

    .line 5
    sget-object p4, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->c()J

    .line 13
    move-result-wide p4

    .line 14
    :cond_0
    move-wide v4, p4

    .line 15
    and-int/lit8 p4, p7, 0x8

    .line 17
    if-eqz p4, :cond_1

    .line 19
    const/4 p6, 0x0

    .line 20
    :cond_1
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-wide v2, p2

    .line 23
    move v6, p6

    .line 24
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/a3;->h(Ls0/f;JJZ)V

    .line 27
    return-void
.end method

.method private final j(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->d()Landroidx/compose/foundation/gestures/a3$a$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/gestures/a3$a$d;->b(J)V

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 10
    return-void
.end method

.method private final k(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$b;)V
    .locals 11

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 3
    if-eq p2, v0, :cond_0

    .line 5
    goto/16 :goto_3

    .line 7
    :cond_0
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 10
    move-result-object p2

    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    move v2, v1

    .line 20
    :goto_0
    if-ge v2, v0, :cond_2

    .line 22
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Ls0/f;

    .line 28
    invoke-virtual {v3}, Ls0/f;->j()Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    move p2, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 p2, 0x1

    .line 40
    :goto_1
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 43
    move-result-object v0

    .line 44
    move-object v2, v0

    .line 45
    check-cast v2, Ljava/util/Collection;

    .line 47
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 50
    move-result v2

    .line 51
    :goto_2
    if-ge v1, v2, :cond_7

    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ls0/f;

    .line 59
    invoke-virtual {v3}, Ls0/f;->d()Z

    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_6

    .line 65
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_3

    .line 75
    goto :goto_4

    .line 76
    :cond_3
    if-eqz p2, :cond_5

    .line 78
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Ls0/f;

    .line 88
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 90
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 93
    move-result-object v0

    .line 94
    invoke-interface {p1}, Ls0/c;->a()I

    .line 97
    move-result v1

    .line 98
    invoke-static {v1}, Ls0/d;->d(I)Ls0/d;

    .line 101
    move-result-object v1

    .line 102
    invoke-static {p2, v0, v1}, Landroidx/compose/foundation/gestures/b3;->e(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 105
    move-result-wide v0

    .line 106
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$b;->a()Ls0/f;

    .line 109
    move-result-object p2

    .line 110
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 113
    iget-object v2, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 115
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 118
    move-result-object v2

    .line 119
    invoke-interface {p1}, Ls0/c;->a()I

    .line 122
    move-result p1

    .line 123
    invoke-static {p1}, Ls0/d;->d(I)Ls0/d;

    .line 126
    move-result-object p1

    .line 127
    invoke-static {p2, v2, p1}, Landroidx/compose/foundation/gestures/b3;->e(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 130
    move-result-wide p1

    .line 131
    invoke-static {v0, v1, p1, p2}, Lo0/g;->v(JJ)J

    .line 134
    move-result-wide v6

    .line 135
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$b;->a()Ls0/f;

    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_4

    .line 141
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$b;->b()J

    .line 144
    move-result-wide v4

    .line 145
    const/4 v10, 0x0

    .line 146
    const/4 v8, 0x0

    .line 147
    const/16 v9, 0x8

    .line 149
    move-object v2, p0

    .line 150
    invoke-static/range {v2 .. v10}, Landroidx/compose/foundation/gestures/a3;->i(Landroidx/compose/foundation/gestures/a3;Ls0/f;JJZILjava/lang/Object;)V

    .line 153
    return-void

    .line 154
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 156
    const-string p2, "AwaitGesturePickup.initialDown was not initialized."

    .line 158
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    throw p1

    .line 162
    :cond_5
    :goto_3
    return-void

    .line 163
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 165
    goto :goto_2

    .line 166
    :cond_7
    :goto_4
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->f()V

    .line 169
    return-void
.end method

.method private final l(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$c;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p2

    .line 5
    move-object/from16 v7, p3

    .line 7
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 9
    if-ne v6, v1, :cond_0

    .line 11
    goto/16 :goto_7

    .line 13
    :cond_0
    invoke-interface/range {p1 .. p1}, Ls0/c;->c()Ljava/util/List;

    .line 16
    move-result-object v1

    .line 17
    move-object v2, v1

    .line 18
    check-cast v2, Ljava/util/Collection;

    .line 20
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 23
    move-result v2

    .line 24
    const/4 v8, 0x0

    .line 25
    move v3, v8

    .line 26
    :goto_0
    const/4 v4, 0x0

    .line 27
    if-ge v3, v2, :cond_2

    .line 29
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v5

    .line 33
    move-object v9, v5

    .line 34
    check-cast v9, Ls0/f;

    .line 36
    invoke-virtual {v9}, Ls0/f;->b()J

    .line 39
    move-result-wide v9

    .line 40
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->b()J

    .line 43
    move-result-wide v11

    .line 44
    invoke-static {v9, v10, v11, v12}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    move-object v5, v4

    .line 55
    :goto_1
    check-cast v5, Ls0/f;

    .line 57
    if-nez v5, :cond_6

    .line 59
    invoke-interface/range {p1 .. p1}, Ls0/c;->c()Ljava/util/List;

    .line 62
    move-result-object v1

    .line 63
    move-object v2, v1

    .line 64
    check-cast v2, Ljava/util/Collection;

    .line 66
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 69
    move-result v2

    .line 70
    move v3, v8

    .line 71
    :goto_2
    if-ge v3, v2, :cond_4

    .line 73
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    move-result-object v5

    .line 77
    move-object v9, v5

    .line 78
    check-cast v9, Ls0/f;

    .line 80
    invoke-virtual {v9}, Ls0/f;->d()Z

    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_3

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object v5, v4

    .line 91
    :goto_3
    check-cast v5, Ls0/f;

    .line 93
    if-nez v5, :cond_5

    .line 95
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/a3;->f()V

    .line 98
    return-void

    .line 99
    :cond_5
    invoke-virtual {v5}, Ls0/f;->b()J

    .line 102
    move-result-wide v1

    .line 103
    invoke-virtual {v7, v1, v2}, Landroidx/compose/foundation/gestures/a3$a$c;->e(J)V

    .line 106
    :cond_6
    move-object v2, v5

    .line 107
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 109
    const-string v9, "AwaitTouchSlop.touchSlopDetector was not initialized"

    .line 111
    const-string v10, "AwaitTouchSlop.initialDown was not initialized"

    .line 113
    if-ne v6, v1, :cond_f

    .line 115
    invoke-virtual {v2}, Ls0/f;->j()Z

    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_c

    .line 121
    invoke-static {v2}, Landroidx/compose/foundation/gestures/b3;->b(Ls0/f;)Z

    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_a

    .line 127
    invoke-interface/range {p1 .. p1}, Ls0/c;->c()Ljava/util/List;

    .line 130
    move-result-object v1

    .line 131
    move-object v3, v1

    .line 132
    check-cast v3, Ljava/util/Collection;

    .line 134
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 137
    move-result v3

    .line 138
    move v5, v8

    .line 139
    :goto_4
    if-ge v5, v3, :cond_8

    .line 141
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v11

    .line 145
    move-object v12, v11

    .line 146
    check-cast v12, Ls0/f;

    .line 148
    invoke-virtual {v12}, Ls0/f;->d()Z

    .line 151
    move-result v12

    .line 152
    if-eqz v12, :cond_7

    .line 154
    move-object v4, v11

    .line 155
    goto :goto_5

    .line 156
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 158
    goto :goto_4

    .line 159
    :cond_8
    :goto_5
    check-cast v4, Ls0/f;

    .line 161
    if-nez v4, :cond_9

    .line 163
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/a3;->f()V

    .line 166
    goto/16 :goto_6

    .line 168
    :cond_9
    invoke-virtual {v4}, Ls0/f;->b()J

    .line 171
    move-result-wide v3

    .line 172
    invoke-virtual {v7, v3, v4}, Landroidx/compose/foundation/gestures/a3$a$c;->e(J)V

    .line 175
    goto/16 :goto_6

    .line 177
    :cond_a
    iget-object v1, v0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 179
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 182
    move-result-object v3

    .line 183
    invoke-static {v1, v3}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Landroidx/compose/ui/platform/l5;

    .line 189
    sget-object v3, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 191
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 197
    move-result v3

    .line 198
    invoke-static {v1, v3}, Landroidx/compose/foundation/gestures/x1;->r0(Landroidx/compose/ui/platform/l5;I)F

    .line 201
    move-result v14

    .line 202
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/a3;->p()Landroidx/compose/foundation/gestures/o5;

    .line 205
    move-result-object v11

    .line 206
    iget-object v1, v0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 208
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 211
    move-result-object v1

    .line 212
    invoke-interface/range {p1 .. p1}, Ls0/c;->a()I

    .line 215
    move-result v3

    .line 216
    invoke-static {v3}, Ls0/d;->d(I)Ls0/d;

    .line 219
    move-result-object v3

    .line 220
    invoke-static {v2, v1, v3}, Landroidx/compose/foundation/gestures/b3;->d(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 223
    move-result-wide v12

    .line 224
    const/16 v17, 0x0

    .line 226
    const/4 v15, 0x0

    .line 227
    const/16 v16, 0x4

    .line 229
    invoke-static/range {v11 .. v17}, Landroidx/compose/foundation/gestures/o5;->e(Landroidx/compose/foundation/gestures/o5;JFZILjava/lang/Object;)J

    .line 232
    move-result-wide v4

    .line 233
    const-wide v11, 0x7fffffff7fffffffL

    .line 238
    and-long/2addr v11, v4

    .line 239
    const-wide v13, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 244
    cmp-long v1, v11, v13

    .line 246
    if-eqz v1, :cond_b

    .line 248
    invoke-virtual {v2}, Ls0/f;->a()V

    .line 251
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->a()Ls0/f;

    .line 254
    move-result-object v1

    .line 255
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 258
    invoke-interface/range {p1 .. p1}, Ls0/c;->a()I

    .line 261
    move-result v3

    .line 262
    invoke-static {v3}, Ls0/d;->d(I)Ls0/d;

    .line 265
    move-result-object v3

    .line 266
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/a3;->u(Ls0/f;Ls0/f;Ls0/d;J)V

    .line 269
    invoke-interface/range {p1 .. p1}, Ls0/c;->a()I

    .line 272
    move-result v1

    .line 273
    invoke-static {v1}, Ls0/d;->d(I)Ls0/d;

    .line 276
    move-result-object v1

    .line 277
    invoke-direct {v0, v2, v1, v4, v5}, Landroidx/compose/foundation/gestures/a3;->t(Ls0/f;Ls0/d;J)V

    .line 280
    invoke-virtual {v2}, Ls0/f;->b()J

    .line 283
    move-result-wide v3

    .line 284
    invoke-direct {v0, v3, v4}, Landroidx/compose/foundation/gestures/a3;->j(J)V

    .line 287
    goto :goto_6

    .line 288
    :cond_b
    const/4 v1, 0x1

    .line 289
    invoke-virtual {v7, v1}, Landroidx/compose/foundation/gestures/a3$a$c;->f(Z)V

    .line 292
    goto :goto_6

    .line 293
    :cond_c
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->a()Ls0/f;

    .line 296
    move-result-object v1

    .line 297
    if-eqz v1, :cond_e

    .line 299
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->b()J

    .line 302
    move-result-wide v3

    .line 303
    iget-object v5, v0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 305
    if-eqz v5, :cond_d

    .line 307
    invoke-direct {v0, v1, v3, v4, v5}, Landroidx/compose/foundation/gestures/a3;->g(Ls0/f;JLandroidx/compose/foundation/gestures/o5;)V

    .line 310
    goto :goto_6

    .line 311
    :cond_d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 313
    invoke-direct {v1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 316
    throw v1

    .line 317
    :cond_e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 319
    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 322
    throw v1

    .line 323
    :cond_f
    :goto_6
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 325
    if-ne v6, v1, :cond_13

    .line 327
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->c()Z

    .line 330
    move-result v1

    .line 331
    if-eqz v1, :cond_13

    .line 333
    invoke-virtual {v2}, Ls0/f;->j()Z

    .line 336
    move-result v1

    .line 337
    if-eqz v1, :cond_12

    .line 339
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->a()Ls0/f;

    .line 342
    move-result-object v1

    .line 343
    if-eqz v1, :cond_11

    .line 345
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/a3$a$c;->b()J

    .line 348
    move-result-wide v2

    .line 349
    iget-object v4, v0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 351
    if-eqz v4, :cond_10

    .line 353
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/gestures/a3;->g(Ls0/f;JLandroidx/compose/foundation/gestures/o5;)V

    .line 356
    return-void

    .line 357
    :cond_10
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 359
    invoke-direct {v1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 362
    throw v1

    .line 363
    :cond_11
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 365
    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 368
    throw v1

    .line 369
    :cond_12
    invoke-virtual {v7, v8}, Landroidx/compose/foundation/gestures/a3$a$c;->f(Z)V

    .line 372
    :cond_13
    :goto_7
    return-void
.end method

.method private final m(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$d;)V
    .locals 9

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 3
    if-eq p2, v0, :cond_0

    .line 5
    goto/16 :goto_5

    .line 7
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$d;->a()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 14
    move-result-object p2

    .line 15
    move-object v2, p2

    .line 16
    check-cast v2, Ljava/util/Collection;

    .line 18
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    move v4, v3

    .line 24
    :goto_0
    const/4 v5, 0x0

    .line 25
    if-ge v4, v2, :cond_2

    .line 27
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v6

    .line 31
    move-object v7, v6

    .line 32
    check-cast v7, Ls0/f;

    .line 34
    invoke-virtual {v7}, Ls0/f;->b()J

    .line 37
    move-result-wide v7

    .line 38
    invoke-static {v7, v8, v0, v1}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object v6, v5

    .line 49
    :goto_1
    check-cast v6, Ls0/f;

    .line 51
    if-nez v6, :cond_3

    .line 53
    goto/16 :goto_5

    .line 55
    :cond_3
    invoke-static {v6}, Landroidx/compose/foundation/gestures/b3;->b(Ls0/f;)Z

    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_8

    .line 61
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 64
    move-result-object p2

    .line 65
    move-object v0, p2

    .line 66
    check-cast v0, Ljava/util/Collection;

    .line 68
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 71
    move-result v0

    .line 72
    :goto_2
    if-ge v3, v0, :cond_5

    .line 74
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v1

    .line 78
    move-object v2, v1

    .line 79
    check-cast v2, Ls0/f;

    .line 81
    invoke-virtual {v2}, Ls0/f;->d()Z

    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_4

    .line 87
    move-object v5, v1

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    :goto_3
    check-cast v5, Ls0/f;

    .line 94
    if-nez v5, :cond_7

    .line 96
    invoke-virtual {v6}, Ls0/f;->j()Z

    .line 99
    move-result p2

    .line 100
    if-nez p2, :cond_6

    .line 102
    invoke-static {v6}, Landroidx/compose/foundation/gestures/b3;->b(Ls0/f;)Z

    .line 105
    move-result p2

    .line 106
    if-eqz p2, :cond_6

    .line 108
    invoke-interface {p1}, Ls0/c;->a()I

    .line 111
    move-result p1

    .line 112
    invoke-static {p1}, Ls0/d;->d(I)Ls0/d;

    .line 115
    move-result-object p1

    .line 116
    invoke-direct {p0, v6, p1}, Landroidx/compose/foundation/gestures/a3;->v(Ls0/f;Ls0/d;)V

    .line 119
    goto :goto_4

    .line 120
    :cond_6
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->s()V

    .line 123
    :goto_4
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->f()V

    .line 126
    return-void

    .line 127
    :cond_7
    invoke-virtual {v5}, Ls0/f;->b()J

    .line 130
    move-result-wide p1

    .line 131
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/gestures/a3$a$d;->b(J)V

    .line 134
    return-void

    .line 135
    :cond_8
    invoke-virtual {v6}, Ls0/f;->j()Z

    .line 138
    move-result p2

    .line 139
    if-eqz p2, :cond_9

    .line 141
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->s()V

    .line 144
    return-void

    .line 145
    :cond_9
    iget-object p2, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 147
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 150
    move-result-object p2

    .line 151
    invoke-interface {p1}, Ls0/c;->a()I

    .line 154
    move-result p3

    .line 155
    invoke-static {p3}, Ls0/d;->d(I)Ls0/d;

    .line 158
    move-result-object p3

    .line 159
    invoke-static {v6, p2, p3}, Landroidx/compose/foundation/gestures/b3;->d(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 162
    move-result-wide p2

    .line 163
    invoke-static {p2, p3}, Lo0/g;->m(J)F

    .line 166
    move-result p2

    .line 167
    const/4 p3, 0x0

    .line 168
    cmpg-float p2, p2, p3

    .line 170
    if-nez p2, :cond_a

    .line 172
    :goto_5
    return-void

    .line 173
    :cond_a
    iget-object p2, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 175
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 178
    move-result-object p2

    .line 179
    invoke-interface {p1}, Ls0/c;->a()I

    .line 182
    move-result p3

    .line 183
    invoke-static {p3}, Ls0/d;->d(I)Ls0/d;

    .line 186
    move-result-object p3

    .line 187
    invoke-static {v6, p2, p3}, Landroidx/compose/foundation/gestures/b3;->c(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 190
    move-result-wide p2

    .line 191
    invoke-interface {p1}, Ls0/c;->a()I

    .line 194
    move-result p1

    .line 195
    invoke-static {p1}, Ls0/d;->d(I)Ls0/d;

    .line 198
    move-result-object p1

    .line 199
    invoke-direct {p0, v6, p1, p2, p3}, Landroidx/compose/foundation/gestures/a3;->t(Ls0/f;Ls0/d;J)V

    .line 202
    invoke-virtual {v6}, Ls0/f;->a()V

    .line 205
    return-void
.end method

.method private final o(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$a;)V
    .locals 10

    .prologue
    .line 1
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    :cond_0
    :goto_0
    move-object v1, p0

    .line 12
    goto/16 :goto_3

    .line 14
    :cond_1
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 17
    move-result-object v0

    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, Ljava/util/Collection;

    .line 21
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_1
    if-ge v2, v1, :cond_3

    .line 28
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ls0/f;

    .line 34
    invoke-static {v3}, Landroidx/compose/foundation/gestures/b3;->h(Ls0/f;)Z

    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    move-object v2, v0

    .line 53
    check-cast v2, Ls0/f;

    .line 55
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$a;->a()Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 58
    move-result-object v0

    .line 59
    sget-object v1, Landroidx/compose/foundation/gestures/a3$b;->a:[I

    .line 61
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 64
    move-result v0

    .line 65
    aget v0, v1, v0

    .line 67
    const/4 v1, 0x1

    .line 68
    if-ne v0, v1, :cond_5

    .line 70
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 72
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->ld()Z

    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 78
    sget-object v0, Landroidx/compose/foundation/gestures/a3$a$a$a;->Yes:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    sget-object v0, Landroidx/compose/foundation/gestures/a3$a$a$a;->No:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$a;->a()Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 87
    move-result-object v0

    .line 88
    :goto_2
    invoke-virtual {p3, v0}, Landroidx/compose/foundation/gestures/a3$a$a;->c(Landroidx/compose/foundation/gestures/a3$a$a$a;)V

    .line 91
    sget-object v3, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 93
    if-ne p2, v3, :cond_6

    .line 95
    sget-object v3, Landroidx/compose/foundation/gestures/a3$a$a$a;->No:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 97
    if-ne v0, v3, :cond_6

    .line 99
    invoke-virtual {v2}, Ls0/f;->a()V

    .line 102
    invoke-virtual {p3, v1}, Landroidx/compose/foundation/gestures/a3$a$a;->d(Z)V

    .line 105
    :cond_6
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 107
    if-ne p2, v1, :cond_0

    .line 109
    sget-object p2, Landroidx/compose/foundation/gestures/a3$a$a$a;->Yes:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 111
    if-ne v0, p2, :cond_7

    .line 113
    invoke-virtual {v2}, Ls0/f;->b()J

    .line 116
    move-result-wide v3

    .line 117
    const-wide/16 v5, 0x0

    .line 119
    const/4 v7, 0x0

    .line 120
    const/16 v8, 0xc

    .line 122
    const/4 v9, 0x0

    .line 123
    move-object v1, p0

    .line 124
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/gestures/a3;->i(Landroidx/compose/foundation/gestures/a3;Ls0/f;JJZILjava/lang/Object;)V

    .line 127
    return-void

    .line 128
    :cond_7
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/a3$a$a;->b()Z

    .line 131
    move-result p2

    .line 132
    if-eqz p2, :cond_0

    .line 134
    invoke-interface {p1}, Ls0/c;->a()I

    .line 137
    move-result p2

    .line 138
    invoke-static {p2}, Ls0/d;->d(I)Ls0/d;

    .line 141
    move-result-object v4

    .line 142
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 144
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    invoke-static {}, Lo0/g;->c()J

    .line 150
    move-result-wide v5

    .line 151
    move-object v3, v2

    .line 152
    move-object v1, p0

    .line 153
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/a3;->u(Ls0/f;Ls0/f;Ls0/d;J)V

    .line 156
    invoke-interface {p1}, Ls0/c;->a()I

    .line 159
    move-result p1

    .line 160
    invoke-static {p1}, Ls0/d;->d(I)Ls0/d;

    .line 163
    move-result-object p1

    .line 164
    invoke-static {}, Lo0/g;->c()J

    .line 167
    move-result-wide p2

    .line 168
    invoke-direct {p0, v2, p1, p2, p3}, Landroidx/compose/foundation/gestures/a3;->t(Ls0/f;Ls0/d;J)V

    .line 171
    invoke-virtual {v2}, Ls0/f;->b()J

    .line 174
    move-result-wide p1

    .line 175
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a3;->j(J)V

    .line 178
    :goto_3
    return-void
.end method

.method private final p()Landroidx/compose/foundation/gestures/o5;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->i:Landroidx/compose/foundation/gestures/o5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Touch slop detector not initialized."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final q()Lt0/h;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->g:Lt0/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Velocity Tracker not initialized."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final s()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/d1$a;->b:Landroidx/compose/foundation/gestures/d1$a;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/e2;->Pc(Landroidx/compose/foundation/gestures/d1;)V

    .line 8
    return-void
.end method

.method private final t(Ls0/f;Ls0/d;J)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 13
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 15
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Lo0/g;->b()J

    .line 21
    move-result-wide v4

    .line 22
    invoke-static {v2, v3, v4, v5}, Lo0/g;->l(JJ)Z

    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_0

    .line 28
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 30
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 36
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 38
    invoke-static {v0, v1, v2, v3}, Lo0/g;->v(JJ)J

    .line 41
    move-result-wide v2

    .line 42
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 44
    invoke-static {v4, v5, v2, v3}, Lo0/g;->w(JJ)J

    .line 47
    move-result-wide v2

    .line 48
    iput-wide v2, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 50
    :cond_0
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 52
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 54
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 61
    invoke-static {p3, p4, v0}, Landroidx/compose/foundation/gestures/u2;->j(JLandroidx/compose/foundation/gestures/u3;)F

    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 68
    move-result v0

    .line 69
    const/high16 v1, 0x40000000    # 2.0f

    .line 71
    cmpl-float v0, v0, v1

    .line 73
    if-lez v0, :cond_1

    .line 75
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->q()Lt0/h;

    .line 78
    move-result-object v1

    .line 79
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 81
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 84
    move-result-object v3

    .line 85
    iget-object v5, p0, Landroidx/compose/foundation/gestures/a3;->j:Landroidx/compose/foundation/gestures/e3;

    .line 87
    iget-wide v6, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 89
    move-object v2, p1

    .line 90
    move-object v4, p2

    .line 91
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/gestures/b3;->a(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V

    .line 94
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 96
    new-instance p2, Landroidx/compose/foundation/gestures/d1$b;

    .line 98
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->k:Landroidx/compose/foundation/gestures/s3;

    .line 100
    invoke-virtual {v0, p3, p4}, Landroidx/compose/foundation/gestures/s3;->d(J)J

    .line 103
    move-result-wide p3

    .line 104
    const/4 v0, 0x1

    .line 105
    const/4 v1, 0x0

    .line 106
    invoke-direct {p2, p3, p4, v0, v1}, Landroidx/compose/foundation/gestures/d1$b;-><init>(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 109
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/e2;->Pc(Landroidx/compose/foundation/gestures/d1;)V

    .line 112
    :cond_1
    return-void
.end method

.method private final u(Ls0/f;Ls0/f;Ls0/d;J)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->g:Lt0/h;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lt0/h;

    .line 7
    invoke-direct {v0}, Lt0/h;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->g:Lt0/h;

    .line 12
    :cond_0
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Lo0/g;->c()J

    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 23
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->q()Lt0/h;

    .line 26
    move-result-object v2

    .line 27
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 32
    move-result-object v4

    .line 33
    iget-object v6, p0, Landroidx/compose/foundation/gestures/a3;->j:Landroidx/compose/foundation/gestures/e3;

    .line 35
    iget-wide v7, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 37
    move-object v3, p1

    .line 38
    move-object v5, p3

    .line 39
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/gestures/b3;->a(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V

    .line 42
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 44
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {p2, p1, v5}, Landroidx/compose/foundation/gestures/b3;->e(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J

    .line 51
    move-result-wide p1

    .line 52
    invoke-static {p1, p2, p4, p5}, Lo0/g;->v(JJ)J

    .line 55
    move-result-wide p1

    .line 56
    iget-object p3, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 58
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/e2;->Cc()Lkotlin/jvm/functions/Function1;

    .line 61
    move-result-object p3

    .line 62
    sget-object p4, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 64
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 70
    move-result p4

    .line 71
    invoke-static {p4}, Landroidx/compose/ui/input/pointer/t0;->f(I)Landroidx/compose/ui/input/pointer/t0;

    .line 74
    move-result-object p4

    .line 75
    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object p3

    .line 79
    check-cast p3, Ljava/lang/Boolean;

    .line 81
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    move-result p3

    .line 85
    if-eqz p3, :cond_1

    .line 87
    iget-object p3, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 89
    invoke-static {p3}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 92
    move-result-object p3

    .line 93
    invoke-static {p3}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 96
    move-result-wide p3

    .line 97
    iput-wide p3, p0, Landroidx/compose/foundation/gestures/a3;->h:J

    .line 99
    iget-object p3, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 101
    new-instance p4, Landroidx/compose/foundation/gestures/d1$c;

    .line 103
    const/4 p5, 0x0

    .line 104
    invoke-direct {p4, p1, p2, p5}, Landroidx/compose/foundation/gestures/d1$c;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 107
    invoke-virtual {p3, p4}, Landroidx/compose/foundation/gestures/e2;->Pc(Landroidx/compose/foundation/gestures/d1;)V

    .line 110
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->k:Landroidx/compose/foundation/gestures/s3;

    .line 112
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/s3;->c()V

    .line 115
    return-void
.end method

.method private final v(Ls0/f;Ls0/d;)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->q()Lt0/h;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/e2;->Gc()Landroidx/compose/foundation/gestures/u3;

    .line 10
    move-result-object v2

    .line 11
    iget-object v4, p0, Landroidx/compose/foundation/gestures/a3;->j:Landroidx/compose/foundation/gestures/e3;

    .line 13
    iget-wide v5, p0, Landroidx/compose/foundation/gestures/a3;->l:J

    .line 15
    move-object v1, p1

    .line 16
    move-object v3, p2

    .line 17
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/b3;->a(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V

    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 22
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/compose/ui/platform/l5;

    .line 32
    invoke-interface {p1}, Landroidx/compose/ui/platform/l5;->m()F

    .line 35
    move-result p1

    .line 36
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->q()Lt0/h;

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p1, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 43
    move-result-wide v0

    .line 44
    invoke-virtual {p2, v0, v1}, Lt0/h;->c(J)J

    .line 47
    move-result-wide p1

    .line 48
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->q()Lt0/h;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lt0/h;->e()V

    .line 55
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 57
    new-instance v1, Landroidx/compose/foundation/gestures/d1$d;

    .line 59
    invoke-static {p1, p2}, Landroidx/compose/foundation/gestures/u2;->l(J)J

    .line 62
    move-result-wide p1

    .line 63
    const/4 v2, 0x1

    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-direct {v1, p1, p2, v2, v3}, Landroidx/compose/foundation/gestures/d1$d;-><init>(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 68
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/e2;->Pc(Landroidx/compose/foundation/gestures/d1;)V

    .line 71
    return-void
.end method


# virtual methods
.method public final e()Landroidx/compose/foundation/gestures/e2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 3
    return-object v0
.end method

.method public final n(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V
    .locals 2
    .param p1    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->a()Landroidx/compose/foundation/gestures/a3$a$a;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->f:Landroidx/compose/foundation/gestures/a3$a;

    .line 13
    if-eqz v0, :cond_5

    .line 15
    instance-of v1, v0, Landroidx/compose/foundation/gestures/a3$a$a;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    check-cast v0, Landroidx/compose/foundation/gestures/a3$a$a;

    .line 21
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a3;->o(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$a;)V

    .line 24
    return-void

    .line 25
    :cond_1
    instance-of v1, v0, Landroidx/compose/foundation/gestures/a3$a$c;

    .line 27
    if-eqz v1, :cond_2

    .line 29
    check-cast v0, Landroidx/compose/foundation/gestures/a3$a$c;

    .line 31
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a3;->l(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$c;)V

    .line 34
    return-void

    .line 35
    :cond_2
    instance-of v1, v0, Landroidx/compose/foundation/gestures/a3$a$b;

    .line 37
    if-eqz v1, :cond_3

    .line 39
    check-cast v0, Landroidx/compose/foundation/gestures/a3$a$b;

    .line 41
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a3;->k(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$b;)V

    .line 44
    return-void

    .line 45
    :cond_3
    instance-of v1, v0, Landroidx/compose/foundation/gestures/a3$a$d;

    .line 47
    if-eqz v1, :cond_4

    .line 49
    check-cast v0, Landroidx/compose/foundation/gestures/a3$a$d;

    .line 51
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a3;->m(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$d;)V

    .line 54
    return-void

    .line 55
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 57
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 60
    throw p1

    .line 61
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    const-string p2, "currentDragState should not be null"

    .line 65
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    throw p1
.end method

.method public final r()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->f()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->a:Landroidx/compose/foundation/gestures/e2;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/e2;->Ic()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a3;->s()V

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a3;->g:Lt0/h;

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3;->k:Landroidx/compose/foundation/gestures/s3;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/s3;->c()V

    .line 23
    return-void
.end method
