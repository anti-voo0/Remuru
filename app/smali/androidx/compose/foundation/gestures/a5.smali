.class public final Landroidx/compose/foundation/gestures/a5;
.super Landroidx/compose/foundation/gestures/e2;
.source "Scrollable.kt"

# interfaces
.implements Landroidx/compose/ui/input/key/h;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/foundation/gestures/t3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n59#2:1171\n54#2:1177\n90#3:1172\n53#3,3:1174\n85#3:1178\n53#3,3:1180\n30#4:1173\n30#4:1179\n103#5:1183\n35#5,5:1184\n104#5:1189\n1#6:1190\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n522#1:1171\n533#1:1177\n522#1:1172\n531#1:1174,3\n533#1:1178\n542#1:1180,3\n531#1:1173\n542#1:1179\n572#1:1183\n572#1:1184,5\n572#1:1189\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BO\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008 \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008!\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008$\u0010\u001aJO\u0010.\u001a\u00020\u00182=\u0010-\u001a9\u0008\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\'\u00a2\u0006\u000c\u0008(\u0012\u0008\u0008)\u0012\u0004\u0008\u0008(*\u0012\u0004\u0012\u00020\u00180&\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180+\u0012\u0006\u0012\u0004\u0018\u00010,0%H\u0096@\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u00081\u0010\u001aJ\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00086\u00107JU\u00108\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008:\u0010\u001dJ\u000f\u0010;\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008;\u0010\u001dJ\u0017\u0010=\u001a\u00020\r2\u0006\u00103\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010?\u001a\u00020\r2\u0006\u00103\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008?\u0010>J\'\u0010F\u001a\u00020\u00182\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0013\u0010I\u001a\u00020\u0018*\u00020HH\u0016\u00a2\u0006\u0004\u0008I\u0010JR\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u001a\u0010Q\u001a\u00020\r8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008O\u0010M\u001a\u0004\u0008P\u00107R\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010hRH\u0010o\u001a4\u0012\u0013\u0012\u00110j\u00a2\u0006\u000c\u0008(\u0012\u0008\u0008)\u0012\u0004\u0008\u0008(k\u0012\u0013\u0012\u00110j\u00a2\u0006\u000c\u0008(\u0012\u0008\u0008)\u0012\u0004\u0008\u0008(l\u0012\u0004\u0012\u00020\r\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR4\u0010q\u001a \u0008\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\"0+\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010|\u00a8\u0006~"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/a5;",
        "Landroidx/compose/foundation/gestures/e2;",
        "Landroidx/compose/ui/input/key/h;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/foundation/gestures/t3;",
        "Landroidx/compose/foundation/gestures/b5;",
        "state",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "enabled",
        "reverseDirection",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/gestures/k0;",
        "bringIntoViewSpec",
        "<init>",
        "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V",
        "Landroidx/compose/ui/unit/d0;",
        "velocity",
        "",
        "Cd",
        "(J)V",
        "Bd",
        "xd",
        "()V",
        "zd",
        "Hd",
        "Ed",
        "vd",
        "Lo0/g;",
        "delta",
        "S1",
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
        "Landroidx/compose/foundation/gestures/d1$d;",
        "event",
        "Rc",
        "(Landroidx/compose/foundation/gestures/d1$d;)V",
        "ld",
        "()Z",
        "Gd",
        "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V",
        "Pb",
        "r0",
        "Landroidx/compose/ui/input/key/c;",
        "G9",
        "(Landroid/view/KeyEvent;)Z",
        "p3",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Y",
        "Landroidx/compose/foundation/f5;",
        "Z",
        "Landroidx/compose/foundation/gestures/y2;",
        "p0",
        "Ib",
        "shouldAutoInvalidate",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "p1",
        "Landroidx/compose/ui/input/nestedscroll/b;",
        "nestedScrollDispatcher",
        "Landroidx/compose/foundation/gestures/p4;",
        "Q1",
        "Landroidx/compose/foundation/gestures/p4;",
        "defaultFlingBehavior",
        "Landroidx/compose/foundation/gestures/g5;",
        "p2",
        "Landroidx/compose/foundation/gestures/g5;",
        "scrollingLogic",
        "Landroidx/compose/foundation/gestures/v4;",
        "w2",
        "Landroidx/compose/foundation/gestures/v4;",
        "nestedScrollConnection",
        "Landroidx/compose/ui/focus/x0;",
        "x2",
        "Landroidx/compose/ui/focus/x0;",
        "focusTargetModifierNode",
        "Landroidx/compose/foundation/gestures/n0;",
        "y2",
        "Landroidx/compose/foundation/gestures/n0;",
        "contentInViewNode",
        "",
        "x",
        "y",
        "z2",
        "Lkotlin/jvm/functions/Function2;",
        "scrollByAction",
        "A2",
        "scrollByOffsetAction",
        "Landroidx/compose/foundation/gestures/j3;",
        "B2",
        "Landroidx/compose/foundation/gestures/j3;",
        "mouseWheelScrollingLogic",
        "Landroidx/compose/foundation/gestures/q5;",
        "C2",
        "Landroidx/compose/foundation/gestures/q5;",
        "trackpadScrollingLogic",
        "Landroidx/compose/foundation/gestures/o4;",
        "D2",
        "Landroidx/compose/foundation/gestures/o4;",
        "scrollableContainerNode",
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
        "SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n59#2:1171\n54#2:1177\n90#3:1172\n53#3,3:1174\n85#3:1178\n53#3,3:1180\n30#4:1173\n30#4:1179\n103#5:1183\n35#5,5:1184\n104#5:1189\n1#6:1190\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n522#1:1171\n533#1:1177\n522#1:1172\n531#1:1174,3\n533#1:1178\n542#1:1180,3\n531#1:1173\n542#1:1179\n572#1:1183\n572#1:1184,5\n572#1:1189\n*E\n"
    }
.end annotation


# static fields
.field public static final E2:I = 0x8


# instance fields
.field private A2:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lo0/g;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private B2:Landroidx/compose/foundation/gestures/j3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C2:Landroidx/compose/foundation/gestures/q5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D2:Landroidx/compose/foundation/gestures/o4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final Q1:Landroidx/compose/foundation/gestures/p4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private Y:Landroidx/compose/foundation/f5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Z:Landroidx/compose/foundation/gestures/y2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p0:Z

.field private final p1:Landroidx/compose/ui/input/nestedscroll/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p2:Landroidx/compose/foundation/gestures/g5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w2:Landroidx/compose/foundation/gestures/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x2:Landroidx/compose/ui/focus/x0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y2:Landroidx/compose/foundation/gestures/n0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z2:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V
    .locals 9
    .param p1    # Landroidx/compose/foundation/gestures/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->f()Lkotlin/jvm/functions/Function1;

    .line 4
    move-result-object v0

    .line 5
    move-object/from16 v1, p7

    .line 7
    invoke-direct {p0, v0, p5, v1, p4}, Landroidx/compose/foundation/gestures/e2;-><init>(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V

    .line 10
    iput-object p2, p0, Landroidx/compose/foundation/gestures/a5;->Y:Landroidx/compose/foundation/f5;

    .line 12
    iput-object p3, p0, Landroidx/compose/foundation/gestures/a5;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 14
    new-instance v6, Landroidx/compose/ui/input/nestedscroll/b;

    .line 16
    invoke-direct {v6}, Landroidx/compose/ui/input/nestedscroll/b;-><init>()V

    .line 19
    iput-object v6, p0, Landroidx/compose/foundation/gestures/a5;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 21
    invoke-static {}, Landroidx/compose/foundation/gestures/e5;->a()Landroidx/compose/foundation/gestures/p4;

    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->Q1:Landroidx/compose/foundation/gestures/p4;

    .line 27
    iget-object v2, p0, Landroidx/compose/foundation/gestures/a5;->Y:Landroidx/compose/foundation/f5;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 31
    if-nez v1, :cond_0

    .line 33
    move-object v3, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v3, v1

    .line 36
    :goto_0
    new-instance v0, Landroidx/compose/foundation/gestures/g5;

    .line 38
    new-instance v8, Landroidx/compose/foundation/gestures/w4;

    .line 40
    invoke-direct {v8, p0}, Landroidx/compose/foundation/gestures/w4;-><init>(Landroidx/compose/foundation/gestures/a5;)V

    .line 43
    move-object v7, p0

    .line 44
    move-object v1, p1

    .line 45
    move-object v4, p4

    .line 46
    move v5, p6

    .line 47
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/g5;-><init>(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/input/nestedscroll/b;Landroidx/compose/foundation/gestures/t3;Lkotlin/jvm/functions/Function0;)V

    .line 50
    move-object v3, v0

    .line 51
    move-object v0, v6

    .line 52
    iput-object v3, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 54
    new-instance v8, Landroidx/compose/foundation/gestures/v4;

    .line 56
    invoke-direct {v8, v3, p5}, Landroidx/compose/foundation/gestures/v4;-><init>(Landroidx/compose/foundation/gestures/c4;Z)V

    .line 59
    iput-object v8, p0, Landroidx/compose/foundation/gestures/a5;->w2:Landroidx/compose/foundation/gestures/v4;

    .line 61
    sget-object v1, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/focus/d1;->b()I

    .line 69
    move-result v1

    .line 70
    const/4 v2, 0x2

    .line 71
    const/4 v4, 0x0

    .line 72
    invoke-static {v1, v4, v2, v4}, Landroidx/compose/ui/focus/y0;->c(ILkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/compose/ui/focus/x0;

    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 79
    check-cast v1, Landroidx/compose/ui/focus/x0;

    .line 81
    iput-object v1, p0, Landroidx/compose/foundation/gestures/a5;->x2:Landroidx/compose/ui/focus/x0;

    .line 83
    new-instance v1, Landroidx/compose/foundation/gestures/n0;

    .line 85
    new-instance v6, Landroidx/compose/foundation/gestures/x4;

    .line 87
    invoke-direct {v6, p0}, Landroidx/compose/foundation/gestures/x4;-><init>(Landroidx/compose/foundation/gestures/a5;)V

    .line 90
    move-object v2, p4

    .line 91
    move v4, p6

    .line 92
    move-object/from16 v5, p8

    .line 94
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/n0;-><init>(Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/g5;ZLandroidx/compose/foundation/gestures/k0;Lkotlin/jvm/functions/Function0;)V

    .line 97
    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 100
    iput-object v1, p0, Landroidx/compose/foundation/gestures/a5;->y2:Landroidx/compose/foundation/gestures/n0;

    .line 102
    new-instance v2, Landroidx/compose/ui/input/nestedscroll/e;

    .line 104
    invoke-direct {v2, v8, v0}, Landroidx/compose/ui/input/nestedscroll/e;-><init>(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V

    .line 107
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 110
    new-instance v0, Landroidx/compose/foundation/relocation/l;

    .line 112
    invoke-direct {v0, v1}, Landroidx/compose/foundation/relocation/l;-><init>(Landroidx/compose/foundation/relocation/i;)V

    .line 115
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 118
    sget-boolean v0, Landroidx/compose/foundation/k2;->j:Z

    .line 120
    if-nez v0, :cond_1

    .line 122
    new-instance v0, Landroidx/compose/foundation/gestures/o4;

    .line 124
    invoke-direct {v0, p5}, Landroidx/compose/foundation/gestures/o4;-><init>(Z)V

    .line 127
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 130
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->D2:Landroidx/compose/foundation/gestures/o4;

    .line 132
    :cond_1
    return-void
.end method

.method private static final synthetic Ad(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a5;->Bd(J)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final Bd(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/input/nestedscroll/b;->f()Lkotlinx/coroutines/r0;

    .line 6
    move-result-object v1

    .line 7
    new-instance v4, Landroidx/compose/foundation/gestures/a5$f;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a5$f;-><init>(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    return-void
.end method

.method private final Cd(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/input/nestedscroll/b;->f()Lkotlinx/coroutines/r0;

    .line 6
    move-result-object v1

    .line 7
    new-instance v4, Landroidx/compose/foundation/gestures/a5$g;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/a5$g;-><init>(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    return-void
.end method

.method private static final Dd(Landroidx/compose/foundation/gestures/a5;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final Ed()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/y4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/y4;-><init>(Landroidx/compose/foundation/gestures/a5;)V

    .line 6
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->z2:Lkotlin/jvm/functions/Function2;

    .line 8
    new-instance v0, Landroidx/compose/foundation/gestures/a5$i;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Landroidx/compose/foundation/gestures/a5$i;-><init>(Landroidx/compose/foundation/gestures/a5;Lkotlin/coroutines/Continuation;)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->A2:Lkotlin/jvm/functions/Function2;

    .line 16
    return-void
.end method

.method private static final Fd(Landroidx/compose/foundation/gestures/a5;FF)Z
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/foundation/gestures/a5$h;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, p1, p2, v1}, Landroidx/compose/foundation/gestures/a5$h;-><init>(Landroidx/compose/foundation/gestures/a5;FFLkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private final Hd()V
    .locals 2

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
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->Q1:Landroidx/compose/foundation/gestures/p4;

    .line 18
    invoke-interface {v1, v0}, Landroidx/compose/foundation/gestures/p4;->d(Landroidx/compose/ui/unit/e;)V

    .line 21
    return-void
.end method

.method public static pd(Landroidx/compose/foundation/gestures/a5;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/a5;->x2:Landroidx/compose/ui/focus/x0;

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/focus/y0;->d(Landroidx/compose/ui/focus/x0;)Lo0/j;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic qd(Landroidx/compose/foundation/gestures/a5;FF)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/a5;->Fd(Landroidx/compose/foundation/gestures/a5;FF)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static rd(Landroidx/compose/foundation/gestures/a5;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic sd(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a5;->Cd(J)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic td(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a5;->Bd(J)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic ud(Landroidx/compose/foundation/gestures/a5;)Landroidx/compose/foundation/gestures/g5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 3
    return-object p0
.end method

.method private final vd()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->z2:Lkotlin/jvm/functions/Function2;

    .line 4
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->A2:Lkotlin/jvm/functions/Function2;

    .line 6
    return-void
.end method

.method private static final wd(Landroidx/compose/foundation/gestures/a5;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/a5;->x2:Landroidx/compose/ui/focus/x0;

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/focus/y0;->d(Landroidx/compose/ui/focus/x0;)Lo0/j;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final xd()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/j3;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 9
    invoke-static {p0}, Landroidx/compose/foundation/gestures/c0;->a(Landroidx/compose/ui/node/h;)Landroidx/compose/foundation/gestures/y3;

    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Landroidx/compose/foundation/gestures/a5$b;

    .line 15
    invoke-direct {v3, p0}, Landroidx/compose/foundation/gestures/a5$b;-><init>(Ljava/lang/Object;)V

    .line 18
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 25
    move-result-object v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/gestures/j3;-><init>(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/y3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V

    .line 29
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 31
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 33
    if-eqz v0, :cond_1

    .line 35
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/j3;->k(Lkotlinx/coroutines/r0;)V

    .line 42
    :cond_1
    return-void
.end method

.method private static final synthetic yd(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a5;->Cd(J)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final zd()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/q5;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 9
    new-instance v2, Landroidx/compose/foundation/gestures/a5$c;

    .line 11
    invoke-direct {v2, p0}, Landroidx/compose/foundation/gestures/a5$c;-><init>(Ljava/lang/Object;)V

    .line 14
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 21
    move-result-object v3

    .line 22
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/foundation/gestures/q5;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V

    .line 25
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/q5;->k(Lkotlinx/coroutines/r0;)V

    .line 38
    :cond_1
    return-void
.end method


# virtual methods
.method public G9(Landroid/view/KeyEvent;)Z
    .locals 10
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 7
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 10
    move-result-wide v0

    .line 11
    sget-object v2, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 19
    move-result-wide v3

    .line 20
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 29
    move-result v0

    .line 30
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 33
    move-result-wide v0

    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 40
    move-result-wide v3

    .line 41
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 47
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 50
    move-result v0

    .line 51
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 59
    move-result v1

    .line 60
    if-ne v0, v1, :cond_4

    .line 62
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_4

    .line 68
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 70
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/g5;->v()Z

    .line 73
    move-result v0

    .line 74
    const/4 v1, 0x0

    .line 75
    const/16 v3, 0x20

    .line 77
    const-wide v4, 0xffffffffL

    .line 82
    if-eqz v0, :cond_2

    .line 84
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->y2:Landroidx/compose/foundation/gestures/n0;

    .line 86
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 89
    move-result-wide v6

    .line 90
    and-long/2addr v6, v4

    .line 91
    long-to-int v0, v6

    .line 92
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 95
    move-result p1

    .line 96
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 99
    move-result-wide v6

    .line 100
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 106
    move-result-wide v8

    .line 107
    invoke-static {v6, v7, v8, v9}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_1

    .line 113
    int-to-float p1, v0

    .line 114
    goto :goto_0

    .line 115
    :cond_1
    int-to-float p1, v0

    .line 116
    neg-float p1, p1

    .line 117
    :goto_0
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 120
    move-result v0

    .line 121
    int-to-long v0, v0

    .line 122
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 125
    move-result p1

    .line 126
    int-to-long v6, p1

    .line 127
    shl-long/2addr v0, v3

    .line 128
    and-long v2, v6, v4

    .line 130
    or-long/2addr v0, v2

    .line 131
    goto :goto_2

    .line 132
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->y2:Landroidx/compose/foundation/gestures/n0;

    .line 134
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n0;->vc()J

    .line 137
    move-result-wide v6

    .line 138
    shr-long/2addr v6, v3

    .line 139
    long-to-int v0, v6

    .line 140
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 143
    move-result p1

    .line 144
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 147
    move-result-wide v6

    .line 148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 154
    move-result-wide v8

    .line 155
    invoke-static {v6, v7, v8, v9}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_3

    .line 161
    int-to-float p1, v0

    .line 162
    goto :goto_1

    .line 163
    :cond_3
    int-to-float p1, v0

    .line 164
    neg-float p1, p1

    .line 165
    :goto_1
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 168
    move-result p1

    .line 169
    int-to-long v6, p1

    .line 170
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 173
    move-result p1

    .line 174
    int-to-long v0, p1

    .line 175
    shl-long v2, v6, v3

    .line 177
    and-long/2addr v0, v4

    .line 178
    or-long/2addr v0, v2

    .line 179
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 182
    move-result-object v2

    .line 183
    new-instance v5, Landroidx/compose/foundation/gestures/a5$e;

    .line 185
    const/4 p1, 0x0

    .line 186
    invoke-direct {v5, p0, v0, v1, p1}, Landroidx/compose/foundation/gestures/a5$e;-><init>(Landroidx/compose/foundation/gestures/a5;JLkotlin/coroutines/Continuation;)V

    .line 189
    const/4 v6, 0x3

    .line 190
    const/4 v7, 0x0

    .line 191
    const/4 v3, 0x0

    .line 192
    const/4 v4, 0x0

    .line 193
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 196
    const/4 p1, 0x1

    .line 197
    return p1

    .line 198
    :cond_4
    const/4 p1, 0x0

    .line 199
    return p1
.end method

.method public final Gd(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V
    .locals 14
    .param p1    # Landroidx/compose/foundation/gestures/b5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v2, p4

    .line 3
    move-object/from16 v0, p6

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 8
    move-result v1

    .line 9
    if-eq v1, v2, :cond_1

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->w2:Landroidx/compose/foundation/gestures/v4;

    .line 13
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/gestures/v4;->c(Z)V

    .line 16
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->D2:Landroidx/compose/foundation/gestures/o4;

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/gestures/o4;->hc(Z)V

    .line 23
    :cond_0
    const/4 v1, 0x1

    .line 24
    :goto_0
    move v6, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    if-nez v0, :cond_2

    .line 30
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->Q1:Landroidx/compose/foundation/gestures/p4;

    .line 32
    move-object v12, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move-object v12, v0

    .line 35
    :goto_2
    iget-object v7, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 37
    iget-object v13, p0, Landroidx/compose/foundation/gestures/a5;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 39
    move-object v8, p1

    .line 40
    move-object/from16 v9, p2

    .line 42
    move-object/from16 v10, p3

    .line 44
    move/from16 v11, p5

    .line 46
    invoke-virtual/range {v7 .. v13}, Landroidx/compose/foundation/gestures/g5;->M(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z

    .line 49
    move-result v5

    .line 50
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a5;->y2:Landroidx/compose/foundation/gestures/n0;

    .line 52
    move-object/from16 v1, p8

    .line 54
    invoke-virtual {p1, v9, v11, v1}, Landroidx/compose/foundation/gestures/n0;->Cc(Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/gestures/k0;)V

    .line 57
    iput-object v10, p0, Landroidx/compose/foundation/gestures/a5;->Y:Landroidx/compose/foundation/f5;

    .line 59
    iput-object v0, p0, Landroidx/compose/foundation/gestures/a5;->Z:Landroidx/compose/foundation/gestures/y2;

    .line 61
    invoke-static {}, Landroidx/compose/foundation/gestures/t4;->f()Lkotlin/jvm/functions/Function1;

    .line 64
    move-result-object v1

    .line 65
    iget-object p1, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 67
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/g5;->v()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 73
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 75
    :goto_3
    move-object v0, p0

    .line 76
    move-object v4, p1

    .line 77
    move-object/from16 v3, p7

    .line 79
    goto :goto_4

    .line 80
    :cond_3
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 82
    goto :goto_3

    .line 83
    :goto_4
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/gestures/e2;->nd(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;Z)V

    .line 86
    if-eqz v6, :cond_4

    .line 88
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->vd()V

    .line 91
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 98
    :cond_4
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/a5;->p0:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->Hd()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/n3;->l(Landroidx/compose/ui/unit/e;)V

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/n3;->l(Landroidx/compose/ui/unit/e;)V

    .line 34
    :cond_1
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p1:Landroidx/compose/ui/input/nestedscroll/b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/input/nestedscroll/b;->f()Lkotlinx/coroutines/r0;

    .line 6
    move-result-object v1

    .line 7
    new-instance v4, Landroidx/compose/foundation/gestures/a5$d;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p1, p0, v0}, Landroidx/compose/foundation/gestures/a5$d;-><init>(Landroidx/compose/foundation/gestures/d1$d;Landroidx/compose/foundation/gestures/a5;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    return-void
.end method

.method public S1(J)V
    .locals 1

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
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/z1;->n0(J)V

    .line 15
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 5
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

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
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Cc()Lkotlin/jvm/functions/Function1;

    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 28
    move-result v3

    .line 29
    invoke-static {v3}, Landroidx/compose/ui/input/pointer/t0;->f(I)Landroidx/compose/ui/input/pointer/t0;

    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Boolean;

    .line 39
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/e2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Hc()V

    .line 55
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_7

    .line 61
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 63
    if-ne p2, v0, :cond_2

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 68
    move-result v1

    .line 69
    sget-object v2, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->l()I

    .line 77
    move-result v2

    .line 78
    if-ne v1, v2, :cond_2

    .line 80
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->xd()V

    .line 83
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 85
    if-eqz v1, :cond_3

    .line 87
    invoke-virtual {v1, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/j3;->h(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 90
    :cond_3
    if-ne p2, v0, :cond_6

    .line 92
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 95
    move-result v0

    .line 96
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->f()I

    .line 104
    move-result v2

    .line 105
    if-ne v0, v2, :cond_4

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 111
    move-result v0

    .line 112
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->e()I

    .line 118
    move-result v2

    .line 119
    if-ne v0, v2, :cond_5

    .line 121
    goto :goto_2

    .line 122
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 125
    move-result v0

    .line 126
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 132
    move-result v1

    .line 133
    if-ne v0, v1, :cond_6

    .line 135
    :goto_2
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->zd()V

    .line 138
    :cond_6
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 140
    if-eqz v0, :cond_7

    .line 142
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/q5;->h(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 145
    :cond_7
    return-void
.end method

.method public ld()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/g5;->E()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p3(Landroid/view/KeyEvent;)Z
    .locals 0
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public r0()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->s4()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->Hd()V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->B2:Landroidx/compose/foundation/gestures/j3;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/n3;->l(Landroidx/compose/ui/unit/e;)V

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->C2:Landroidx/compose/foundation/gestures/q5;

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/n3;->l(Landroidx/compose/ui/unit/e;)V

    .line 37
    :cond_1
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Ec()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->z2:Lkotlin/jvm/functions/Function2;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->A2:Lkotlin/jvm/functions/Function2;

    .line 13
    if-nez v0, :cond_1

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/a5;->Ed()V

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->z2:Lkotlin/jvm/functions/Function2;

    .line 20
    if-eqz v0, :cond_2

    .line 22
    const/4 v1, 0x1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {p1, v2, v0, v1, v2}, Landroidx/compose/ui/semantics/h0;->u1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 27
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->A2:Lkotlin/jvm/functions/Function2;

    .line 29
    if-eqz v0, :cond_3

    .line 31
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->v1(Landroidx/compose/ui/semantics/k0;Lkotlin/jvm/functions/Function2;)V

    .line 34
    :cond_3
    return-void
.end method

.method public yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a5;->p2:Landroidx/compose/foundation/gestures/g5;

    .line 3
    sget-object v1, Landroidx/compose/foundation/z4;->UserInput:Landroidx/compose/foundation/z4;

    .line 5
    new-instance v2, Landroidx/compose/foundation/gestures/a5$a;

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v2, p1, v0, v3}, Landroidx/compose/foundation/gestures/a5$a;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-virtual {v0, v1, v2, p2}, Landroidx/compose/foundation/gestures/g5;->B(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p1, p2, :cond_0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method
