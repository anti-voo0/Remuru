.class final Landroidx/compose/foundation/v4;
.super Landroidx/compose/ui/g0$d;
.source "BasicMarquee.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/focus/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/v4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n78#2:547\n111#2,2:548\n78#2:550\n111#2,2:551\n85#3:553\n117#3,2:554\n85#3:556\n117#3,2:557\n85#3:559\n117#3,2:560\n85#3:562\n118#4:563\n61#5:564\n61#5:574\n70#6:565\n80#6:568\n70#6:575\n23#7:566\n23#7:576\n30#8:567\n202#9,5:569\n207#9,3:577\n249#9,9:580\n119#9,4:589\n119#9,8:593\n119#9,8:601\n124#9,3:609\n259#9,4:612\n1#10:616\n*S KotlinDebug\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n*L\n210#1:547\n210#1:548,2\n211#1:550\n211#1:551,2\n212#1:553\n212#1:554,2\n215#1:556\n215#1:557,2\n216#1:559\n216#1:560,2\n224#1:562\n332#1:563\n349#1:564\n355#1:574\n349#1:565\n351#1:568\n355#1:575\n349#1:566\n355#1:576\n351#1:567\n355#1:569,5\n355#1:577,3\n355#1:580,9\n356#1:589,4\n369#1:593,8\n376#1:601,8\n356#1:609,3\n355#1:612,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J=\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ#\u0010$\u001a\u00020#*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008$\u0010%J#\u0010)\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020\'2\u0006\u0010(\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008)\u0010*J#\u0010+\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020\'2\u0006\u0010(\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008+\u0010*J#\u0010-\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020\'2\u0006\u0010,\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008-\u0010*J#\u0010.\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020\'2\u0006\u0010,\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008.\u0010*J\u0013\u00100\u001a\u00020\u0011*\u00020/H\u0016\u00a2\u0006\u0004\u00080\u00101R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00103R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00103R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R+\u0010?\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00058B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R+\u0010C\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00058B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008@\u0010:\u001a\u0004\u0008A\u0010<\"\u0004\u0008B\u0010>R+\u0010K\u001a\u00020D2\u0006\u00108\u001a\u00020D8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\"\u0004\u0008I\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR+\u0010\u000c\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008T\u0010F\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR+\u0010\u0008\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008Y\u0010F\u001a\u0004\u0008Z\u0010<\"\u0004\u0008[\u0010>R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\\8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u001b\u0010e\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010<\u00a8\u0006f"
    }
    d2 = {
        "Landroidx/compose/foundation/v4;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/focus/m;",
        "",
        "iterations",
        "Landroidx/compose/foundation/p4;",
        "animationMode",
        "delayMillis",
        "initialDelayMillis",
        "Landroidx/compose/foundation/y4;",
        "spacing",
        "Landroidx/compose/ui/unit/i;",
        "velocity",
        "<init>",
        "(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "Bc",
        "()V",
        "Cc",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Pb",
        "Qb",
        "Jc",
        "(IIIILandroidx/compose/foundation/y4;F)V",
        "Landroidx/compose/ui/focus/v0;",
        "focusState",
        "e0",
        "(Landroidx/compose/ui/focus/v0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "height",
        "Y",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "b0",
        "width",
        "q0",
        "j0",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "p",
        "I",
        "q",
        "r",
        "s",
        "F",
        "<set-?>",
        "t",
        "Landroidx/compose/runtime/c5;",
        "wc",
        "()I",
        "Fc",
        "(I)V",
        "contentWidth",
        "u",
        "vc",
        "Ec",
        "containerWidth",
        "",
        "v",
        "Landroidx/compose/runtime/e5;",
        "xc",
        "()Z",
        "Gc",
        "(Z)V",
        "hasFocus",
        "Lkotlinx/coroutines/m2;",
        "w",
        "Lkotlinx/coroutines/m2;",
        "animationJob",
        "Landroidx/compose/ui/graphics/layer/c;",
        "x",
        "Landroidx/compose/ui/graphics/layer/c;",
        "marqueeLayer",
        "y",
        "yc",
        "()Landroidx/compose/foundation/y4;",
        "Hc",
        "(Landroidx/compose/foundation/y4;)V",
        "z",
        "uc",
        "Dc",
        "Landroidx/compose/animation/core/c;",
        "",
        "Landroidx/compose/animation/core/r;",
        "A",
        "Landroidx/compose/animation/core/c;",
        "offset",
        "B",
        "Landroidx/compose/runtime/d9;",
        "zc",
        "spacingPx",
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
        "SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n78#2:547\n111#2,2:548\n78#2:550\n111#2,2:551\n85#3:553\n117#3,2:554\n85#3:556\n117#3,2:557\n85#3:559\n117#3,2:560\n85#3:562\n118#4:563\n61#5:564\n61#5:574\n70#6:565\n80#6:568\n70#6:575\n23#7:566\n23#7:576\n30#8:567\n202#9,5:569\n207#9,3:577\n249#9,9:580\n119#9,4:589\n119#9,8:593\n119#9,8:601\n124#9,3:609\n259#9,4:612\n1#10:616\n*S KotlinDebug\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n*L\n210#1:547\n210#1:548,2\n211#1:550\n211#1:551,2\n212#1:553\n212#1:554,2\n215#1:556\n215#1:557,2\n216#1:559\n216#1:560,2\n224#1:562\n332#1:563\n349#1:564\n355#1:574\n349#1:565\n351#1:568\n355#1:575\n349#1:566\n355#1:576\n351#1:567\n355#1:569,5\n355#1:577,3\n355#1:580,9\n356#1:589,4\n369#1:593,8\n376#1:601,8\n356#1:609,3\n355#1:612,4\n*E\n"
    }
.end annotation


# instance fields
.field private final A:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final B:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:I

.field private q:I

.field private r:I

.field private s:F

.field private final t:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(IIIILandroidx/compose/foundation/y4;F)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/v4;->p:I

    .line 4
    iput p3, p0, Landroidx/compose/foundation/v4;->q:I

    .line 5
    iput p4, p0, Landroidx/compose/foundation/v4;->r:I

    .line 6
    iput p6, p0, Landroidx/compose/foundation/v4;->s:F

    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 8
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 9
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p3, 0x0

    const/4 p4, 0x2

    invoke-static {p1, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->v:Landroidx/compose/runtime/e5;

    .line 10
    invoke-static {p5, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->y:Landroidx/compose/runtime/e5;

    .line 11
    invoke-static {p2}, Landroidx/compose/foundation/p4;->c(I)Landroidx/compose/foundation/p4;

    move-result-object p1

    invoke-static {p1, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->z:Landroidx/compose/runtime/e5;

    const/4 p1, 0x0

    .line 12
    invoke-static {p1, p1, p4, p3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 13
    new-instance p1, Landroidx/compose/foundation/u4;

    invoke-direct {p1, p5, p0}, Landroidx/compose/foundation/u4;-><init>(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)V

    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/v4;->B:Landroidx/compose/runtime/d9;

    return-void
.end method

.method public synthetic constructor <init>(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/v4;-><init>(IIIILandroidx/compose/foundation/y4;F)V

    return-void
.end method

.method private static final Ac(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    const/16 v6, 0xc

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v1, p0

    .line 9
    move-object v0, p1

    .line 10
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/t2$a;->F0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private final Bc()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->w:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 19
    move-result-object v3

    .line 20
    new-instance v6, Landroidx/compose/foundation/v4$b;

    .line 22
    invoke-direct {v6, v0, p0, v1}, Landroidx/compose/foundation/v4$b;-><init>(Lkotlinx/coroutines/m2;Landroidx/compose/foundation/v4;Lkotlin/coroutines/Continuation;)V

    .line 25
    const/4 v7, 0x3

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/compose/foundation/v4;->w:Lkotlinx/coroutines/m2;

    .line 35
    :cond_1
    return-void
.end method

.method private final Cc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/v4;->p:I

    .line 3
    if-gtz v0, :cond_0

    .line 5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    return-object p1

    .line 8
    :cond_0
    sget-object v0, Landroidx/compose/foundation/x2;->a:Landroidx/compose/foundation/x2;

    .line 10
    new-instance v1, Landroidx/compose/foundation/v4$c;

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2}, Landroidx/compose/foundation/v4$c;-><init>(Landroidx/compose/foundation/v4;Lkotlin/coroutines/Continuation;)V

    .line 16
    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    if-ne p1, v0, :cond_1

    .line 24
    return-object p1

    .line 25
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p1
.end method

.method private final Ec(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final Fc(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final Gc(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private static final Ic(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/node/k;->v(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/unit/e;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p1, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 10
    move-result v1

    .line 11
    iget-object p1, p1, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 13
    invoke-interface {p1}, Landroidx/compose/runtime/b3;->h()I

    .line 16
    move-result p1

    .line 17
    invoke-interface {p0, v0, v1, p1}, Landroidx/compose/foundation/y4;->a(Landroidx/compose/ui/unit/e;II)I

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static synthetic gc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/v4;->Ac(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static hc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic ic(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/v4;->Ic(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final jc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final kc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final synthetic lc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/v4;->q:I

    .line 3
    return p0
.end method

.method public static final synthetic mc(Landroidx/compose/foundation/v4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->xc()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic nc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/v4;->r:I

    .line 3
    return p0
.end method

.method public static final synthetic oc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/v4;->p:I

    .line 3
    return p0
.end method

.method public static final synthetic pc(Landroidx/compose/foundation/v4;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic qc(Landroidx/compose/foundation/v4;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->zc()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic rc(Landroidx/compose/foundation/v4;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/foundation/v4;->s:F

    .line 3
    return p0
.end method

.method public static final synthetic sc(Landroidx/compose/foundation/v4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/v4;->Cc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final tc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final vc()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final wc()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final xc()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private final zc()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->B:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method


# virtual methods
.method public final Dc(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->z:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Landroidx/compose/foundation/p4;->c(I)Landroidx/compose/foundation/p4;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final Hc(Landroidx/compose/foundation/y4;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/y4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final Jc(IIIILandroidx/compose/foundation/y4;F)V
    .locals 0
    .param p5    # Landroidx/compose/foundation/y4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p5}, Landroidx/compose/foundation/v4;->Hc(Landroidx/compose/foundation/y4;)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/v4;->Dc(I)V

    .line 7
    iget p2, p0, Landroidx/compose/foundation/v4;->p:I

    .line 9
    if-ne p2, p1, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/foundation/v4;->q:I

    .line 13
    if-ne p2, p3, :cond_1

    .line 15
    iget p2, p0, Landroidx/compose/foundation/v4;->r:I

    .line 17
    if-ne p2, p4, :cond_1

    .line 19
    iget p2, p0, Landroidx/compose/foundation/v4;->s:F

    .line 21
    invoke-static {p2, p6}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    :goto_0
    iput p1, p0, Landroidx/compose/foundation/v4;->p:I

    .line 31
    iput p3, p0, Landroidx/compose/foundation/v4;->q:I

    .line 33
    iput p4, p0, Landroidx/compose/foundation/v4;->r:I

    .line 35
    iput p6, p0, Landroidx/compose/foundation/v4;->s:F

    .line 37
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->Bc()V

    .line 40
    return-void
.end method

.method public Pb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 10
    move-result-object v1

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 16
    :cond_0
    invoke-interface {v1}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->Bc()V

    .line 25
    return-void
.end method

.method public Qb()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->w:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/v4;->w:Lkotlinx/coroutines/m2;

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 27
    iput-object v1, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 29
    :cond_1
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 14
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/v4;->s:F

    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v2, v1

    .line 5
    invoke-static {v0, v2}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-lez v0, :cond_2

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 16
    move-result-object v0

    .line 17
    sget-object v4, Landroidx/compose/foundation/v4$a;->a:[I

    .line 19
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    move-result v0

    .line 23
    aget v0, v4, v0

    .line 25
    if-eq v0, v3, :cond_1

    .line 27
    if-ne v0, v2, :cond_0

    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Number;

    .line 37
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 40
    move-result v0

    .line 41
    neg-float v0, v0

    .line 42
    iget-object v4, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 44
    invoke-interface {v4}, Landroidx/compose/runtime/b3;->h()I

    .line 47
    move-result v4

    .line 48
    mul-int/2addr v4, v2

    .line 49
    int-to-float v2, v4

    .line 50
    add-float/2addr v0, v2

    .line 51
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->zc()I

    .line 54
    move-result v2

    .line 55
    int-to-float v2, v2

    .line 56
    add-float/2addr v0, v2

    .line 57
    iget-object v2, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 59
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 62
    move-result v2

    .line 63
    :goto_0
    int-to-float v2, v2

    .line 64
    sub-float/2addr v0, v2

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 68
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 71
    throw p1

    .line 72
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 74
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/lang/Number;

    .line 80
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 83
    move-result v0

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 88
    move-result-object v0

    .line 89
    sget-object v4, Landroidx/compose/foundation/v4$a;->a:[I

    .line 91
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 94
    move-result v0

    .line 95
    aget v0, v4, v0

    .line 97
    if-eq v0, v3, :cond_4

    .line 99
    if-ne v0, v2, :cond_3

    .line 101
    iget-object v0, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 103
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Ljava/lang/Number;

    .line 109
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 112
    move-result v0

    .line 113
    iget-object v2, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 115
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 118
    move-result v2

    .line 119
    int-to-float v2, v2

    .line 120
    add-float/2addr v0, v2

    .line 121
    iget-object v2, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 123
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 126
    move-result v2

    .line 127
    goto :goto_0

    .line 128
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 130
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 133
    throw p1

    .line 134
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/v4;->A:Landroidx/compose/animation/core/c;

    .line 136
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Ljava/lang/Number;

    .line 142
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 145
    move-result v0

    .line 146
    neg-float v0, v0

    .line 147
    iget-object v2, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 149
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 152
    move-result v2

    .line 153
    int-to-float v2, v2

    .line 154
    add-float/2addr v0, v2

    .line 155
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->zc()I

    .line 158
    move-result v2

    .line 159
    int-to-float v2, v2

    .line 160
    add-float/2addr v0, v2

    .line 161
    :goto_1
    iget-object v2, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 163
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 166
    move-result v2

    .line 167
    int-to-float v2, v2

    .line 168
    cmpg-float v2, v0, v2

    .line 170
    if-gez v2, :cond_5

    .line 172
    move v2, v3

    .line 173
    goto :goto_2

    .line 174
    :cond_5
    move v2, v1

    .line 175
    :goto_2
    iget-object v4, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 177
    invoke-interface {v4}, Landroidx/compose/runtime/b3;->h()I

    .line 180
    move-result v4

    .line 181
    int-to-float v4, v4

    .line 182
    add-float/2addr v4, v0

    .line 183
    iget-object v5, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 185
    invoke-interface {v5}, Landroidx/compose/runtime/b3;->h()I

    .line 188
    move-result v5

    .line 189
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->zc()I

    .line 192
    move-result v6

    .line 193
    add-int/2addr v5, v6

    .line 194
    int-to-float v5, v5

    .line 195
    cmpl-float v4, v4, v5

    .line 197
    if-lez v4, :cond_6

    .line 199
    move v1, v3

    .line 200
    :cond_6
    iget-object v3, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 202
    invoke-interface {v3}, Landroidx/compose/runtime/b3;->h()I

    .line 205
    move-result v3

    .line 206
    invoke-direct {p0}, Landroidx/compose/foundation/v4;->zc()I

    .line 209
    move-result v4

    .line 210
    add-int/2addr v3, v4

    .line 211
    int-to-float v3, v3

    .line 212
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 215
    move-result-wide v4

    .line 216
    const-wide v6, 0xffffffffL

    .line 221
    and-long/2addr v4, v6

    .line 222
    long-to-int v4, v4

    .line 223
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 226
    move-result v4

    .line 227
    iget-object v5, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 229
    if-eqz v5, :cond_7

    .line 231
    iget-object v8, p0, Landroidx/compose/foundation/v4;->t:Landroidx/compose/runtime/c5;

    .line 233
    invoke-interface {v8}, Landroidx/compose/runtime/b3;->h()I

    .line 236
    move-result v8

    .line 237
    invoke-static {v4}, Lkotlin/math/MathKt;->L0(F)I

    .line 240
    move-result v4

    .line 241
    int-to-long v8, v8

    .line 242
    const/16 v10, 0x20

    .line 244
    shl-long/2addr v8, v10

    .line 245
    int-to-long v10, v4

    .line 246
    and-long/2addr v10, v6

    .line 247
    or-long/2addr v8, v10

    .line 248
    new-instance v4, Landroidx/compose/foundation/s4;

    .line 250
    invoke-direct {v4, p1}, Landroidx/compose/foundation/s4;-><init>(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 253
    invoke-interface {p1, v5, v8, v9, v4}, Landroidx/compose/ui/graphics/drawscope/f;->M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V

    .line 256
    :cond_7
    iget-object v4, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 258
    invoke-interface {v4}, Landroidx/compose/runtime/b3;->h()I

    .line 261
    move-result v4

    .line 262
    int-to-float v11, v4

    .line 263
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 266
    move-result-wide v4

    .line 267
    and-long/2addr v4, v6

    .line 268
    long-to-int v4, v4

    .line 269
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 272
    move-result v12

    .line 273
    sget-object v4, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 275
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 281
    move-result v13

    .line 282
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 285
    move-result-object v4

    .line 286
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 289
    move-result-wide v5

    .line 290
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 293
    move-result-object v7

    .line 294
    invoke-interface {v7}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 297
    :try_start_0
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 300
    move-result-object v8

    .line 301
    const/4 v9, 0x0

    .line 302
    const/4 v10, 0x0

    .line 303
    invoke-interface/range {v8 .. v13}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 306
    neg-float v7, v0

    .line 307
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 310
    move-result-object v0

    .line 311
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 314
    move-result-object v0

    .line 315
    const/4 v8, 0x0

    .line 316
    invoke-interface {v0, v7, v8}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 319
    const/high16 v9, -0x80000000

    .line 321
    :try_start_1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 323
    if-eqz v0, :cond_9

    .line 325
    if-eqz v2, :cond_8

    .line 327
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 330
    goto :goto_3

    .line 331
    :catchall_0
    move-exception v0

    .line 332
    goto :goto_5

    .line 333
    :cond_8
    :goto_3
    if-eqz v1, :cond_b

    .line 335
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 338
    move-result-object v1

    .line 339
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v1, v3, v8}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 346
    :try_start_2
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 349
    :try_start_3
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 356
    move-result-object v0

    .line 357
    neg-float v1, v3

    .line 358
    invoke-interface {v0, v1, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 361
    goto :goto_4

    .line 362
    :catchall_1
    move-exception v0

    .line 363
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 366
    move-result-object v1

    .line 367
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 370
    move-result-object v1

    .line 371
    neg-float v2, v3

    .line 372
    invoke-interface {v1, v2, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 375
    throw v0

    .line 376
    :cond_9
    if-eqz v2, :cond_a

    .line 378
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 381
    :cond_a
    if-eqz v1, :cond_b

    .line 383
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 386
    move-result-object v0

    .line 387
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 390
    move-result-object v0

    .line 391
    invoke-interface {v0, v3, v8}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 394
    :try_start_4
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 397
    :try_start_5
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 400
    move-result-object v0

    .line 401
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 404
    move-result-object v0

    .line 405
    neg-float v1, v3

    .line 406
    invoke-interface {v0, v1, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 409
    goto :goto_4

    .line 410
    :catchall_2
    move-exception v0

    .line 411
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 414
    move-result-object v1

    .line 415
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 418
    move-result-object v1

    .line 419
    neg-float v2, v3

    .line 420
    invoke-interface {v1, v2, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 423
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 424
    :cond_b
    :goto_4
    :try_start_6
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 427
    move-result-object p1

    .line 428
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 431
    move-result-object p1

    .line 432
    neg-float v0, v7

    .line 433
    invoke-interface {p1, v0, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 436
    invoke-static {v4, v5, v6}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 439
    return-void

    .line 440
    :catchall_3
    move-exception v0

    .line 441
    move-object p1, v0

    .line 442
    goto :goto_6

    .line 443
    :goto_5
    :try_start_7
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 446
    move-result-object p1

    .line 447
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 450
    move-result-object p1

    .line 451
    neg-float v1, v7

    .line 452
    invoke-interface {p1, v1, v9}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 455
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 456
    :goto_6
    invoke-static {v4, v5, v6}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 459
    throw p1
.end method

.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public e0(Landroidx/compose/ui/focus/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->c()Z

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/foundation/v4;->Gc(Z)V

    .line 8
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 8
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const v3, 0x7fffffff

    .line 7
    const/16 v6, 0xd

    .line 9
    const/4 v7, 0x0

    .line 10
    move-wide v0, p3

    .line 11
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 14
    move-result-wide p3

    .line 15
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 22
    move-result p3

    .line 23
    invoke-static {v0, v1, p3}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 26
    move-result p3

    .line 27
    invoke-direct {p0, p3}, Landroidx/compose/foundation/v4;->Ec(I)V

    .line 30
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 33
    move-result p3

    .line 34
    invoke-direct {p0, p3}, Landroidx/compose/foundation/v4;->Fc(I)V

    .line 37
    iget-object p3, p0, Landroidx/compose/foundation/v4;->u:Landroidx/compose/runtime/c5;

    .line 39
    invoke-interface {p3}, Landroidx/compose/runtime/b3;->h()I

    .line 42
    move-result v1

    .line 43
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 46
    move-result v2

    .line 47
    new-instance v4, Landroidx/compose/foundation/t4;

    .line 49
    invoke-direct {v4, p2}, Landroidx/compose/foundation/t4;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v5, 0x4

    .line 55
    move-object v0, p1

    .line 56
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    invoke-interface {p2, p1}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    invoke-interface {p2, p1}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public final uc()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->z:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/p4;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/p4;->i()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final yc()Landroidx/compose/foundation/y4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/v4;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/y4;

    .line 9
    return-object v0
.end method
