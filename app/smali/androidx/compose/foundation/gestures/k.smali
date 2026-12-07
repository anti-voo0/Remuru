.class public final Landroidx/compose/foundation/gestures/k;
.super Ljava/lang/Object;
.source "AnchoredDraggable.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1819:1\n1815#1,4:1821\n1#2:1820\n118#3:1825\n118#3:1826\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1347#1:1821,4\n1757#1:1825\n1714#1:1826\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u001ac\u0010\u000f\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001ao\u0010\u0012\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00042\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a[\u0010\u0014\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001ag\u0010\u0016\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00042\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001aX\u0010!\u001a\u00020\u001f\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u001826\u0010 \u001a2\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(\u001c\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(\u001e\u0012\u0004\u0012\u00020\u001f0\u0019H\u0086\u0008\u00a2\u0006\u0004\u0008!\u0010\"\u001a<\u0010(\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0018\"\u0008\u0008\u0000\u0010\u0000*\u00020#2\u001d\u0010\'\u001a\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u001f0$\u00a2\u0006\u0002\u0008&\u00a2\u0006\u0004\u0008(\u0010)\u001a\u0095\u0001\u00105\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010*\u001a\u00028\u00002!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(+\u0012\u0004\u0012\u00020\u001d0$2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u001d0-2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/2\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u001d012#\u0008\u0002\u00104\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(3\u0012\u0004\u0012\u00020\u00040$H\u0007\u00a2\u0006\u0004\u00085\u00106\u001a\u00a3\u0001\u00108\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010*\u001a\u00028\u00002\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(+\u0012\u0004\u0012\u00020\u001d0$2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u001d0-2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/2\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u001d012#\u0008\u0002\u00104\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(3\u0012\u0004\u0012\u00020\u00040$H\u0007\u00a2\u0006\u0004\u00088\u00109\u001a(\u0010;\u001a\u00020\u001f\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u0000H\u0086@\u00a2\u0006\u0004\u0008;\u0010<\u001aT\u0010A\u001a\u00020\u001f\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010=\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020>2\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010@\u001a\u00028\u00002\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/H\u0082@\u00a2\u0006\u0004\u0008A\u0010B\u001a8\u0010D\u001a\u00020\u001f\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u00002\u000e\u0008\u0002\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/H\u0086@\u00a2\u0006\u0004\u0008D\u0010E\u001aP\u0010F\u001a\u00020\u001d\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u00002\u0006\u0010=\u001a\u00020\u001d2\u000e\u0008\u0002\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/2\u000e\u0008\u0002\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u001d01H\u0086@\u00a2\u0006\u0004\u0008F\u0010G\u001a`\u0010I\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010H\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001d2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(+\u0012\u0004\u0012\u00020\u001d0$2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u001d0-H\u0002\u00a2\u0006\u0004\u0008I\u0010J\u001a\u001b\u0010L\u001a\u00020\u001d*\u00020\u001d2\u0006\u0010K\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008L\u0010M\u001aH\u0010\u0000\u001a\u00020\u001f\"\u0004\u0008\u0000\u0010D2\u000c\u0010N\u001a\u0008\u0012\u0004\u0012\u00028\u00000-2\"\u0010 \u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001f0O\u0012\u0006\u0012\u0004\u0018\u00010#0\u0019H\u0082@\u00a2\u0006\u0004\u0008\u0000\u0010P\u001a\u001b\u0010R\u001a\u0008\u0012\u0004\u0012\u00028\u00000Q\"\u0004\u0008\u0000\u0010\u0000H\u0002\u00a2\u0006\u0004\u0008R\u0010S\u001a\\\u0010W\u001a\u00020V\"\u0004\u0008\u0000\u0010\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010U\u001a\u00020T2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(+\u0012\u0004\u0012\u00020\u001d0$2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001d0/H\u0000\u00a2\u0006\u0004\u0008W\u0010X\u001aT\u0010Z\u001a\u00020Y\"\u0004\u0008\u0000\u0010\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d\u00a2\u0006\u000c\u0008\u001a\u0012\u0008\u0008\u001b\u0012\u0004\u0008\u0008(+\u0012\u0004\u0012\u00020\u001d0$2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u001d0-H\u0002\u00a2\u0006\u0004\u0008Z\u0010[\u001a\u001e\u0010^\u001a\u00020\u001f2\u000c\u0010]\u001a\u0008\u0012\u0004\u0012\u00020\\0-H\u0082\u0008\u00a2\u0006\u0004\u0008^\u0010_\" \u0010c\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010b\" \u0010f\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u001d0$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010b\"\u001a\u0010k\u001a\u00020g8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008h\u0010W\u001a\u0004\u0008i\u0010j\"\u0014\u0010n\u001a\u00020\\8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008l\u0010m\"\u0014\u0010p\u001a\u00020\\8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008o\u0010m\"\u0014\u0010r\u001a\u00020\\8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008q\u0010m\"\u0014\u0010t\u001a\u00020\\8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008s\u0010m\"\u001a\u0010v\u001a\u0008\u0012\u0004\u0012\u00020\u001d018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010u\"\u0014\u0010x\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00088\u0010w\u00a8\u0006y"
    }
    d2 = {
        "T",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/y;",
        "state",
        "",
        "reverseDirection",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "z",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;",
        "startDragImmediately",
        "A",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;",
        "x",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;",
        "y",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/p2;",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "key",
        "",
        "position",
        "",
        "block",
        "R",
        "(Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function2;)V",
        "",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/gestures/q2;",
        "Lkotlin/ExtensionFunctionType;",
        "builder",
        "o",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/p2;",
        "initialValue",
        "totalDistance",
        "positionalThreshold",
        "Lkotlin/Function0;",
        "velocityThreshold",
        "Landroidx/compose/animation/core/n;",
        "snapAnimationSpec",
        "Landroidx/compose/animation/core/g0;",
        "decayAnimationSpec",
        "newValue",
        "confirmValueChange",
        "j",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;",
        "anchors",
        "i",
        "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;",
        "targetValue",
        "U",
        "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "velocity",
        "Landroidx/compose/foundation/gestures/a;",
        "anchoredDragScope",
        "latestTarget",
        "H",
        "(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "animationSpec",
        "I",
        "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "L",
        "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "currentOffset",
        "O",
        "(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "target",
        "N",
        "(FF)F",
        "inputs",
        "Lkotlin/coroutines/Continuation;",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/s0;",
        "Q",
        "()Landroidx/compose/foundation/gestures/s0;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/foundation/gestures/l5;",
        "F",
        "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;",
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "h",
        "(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/gestures/snapping/n;",
        "",
        "generateMsg",
        "P",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/input/pointer/t0;",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "AlwaysDrag",
        "",
        "b",
        "GetOrNan",
        "Landroidx/compose/ui/unit/i;",
        "c",
        "S",
        "()F",
        "AnchoredDraggableMinFlingVelocity",
        "d",
        "Ljava/lang/String;",
        "ConfigurationMovedToModifier",
        "e",
        "SettleWithVelocityDeprecated",
        "f",
        "StartDragImmediatelyDeprecated",
        "g",
        "ConfirmValueChangeDeprecated",
        "Landroidx/compose/animation/core/g0;",
        "NoOpDecayAnimationSpec",
        "Z",
        "DEBUG",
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
        "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1819:1\n1815#1,4:1821\n1#2:1820\n118#3:1825\n118#3:1826\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1347#1:1821,4\n1757#1:1825\n1714#1:1826\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:F

.field private static final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:Landroidx/compose/animation/core/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable."

    sput-object v0, Landroidx/compose/foundation/gestures/k;->d:Ljava/lang/String;

    const-string v0, "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages."

    sput-object v0, Landroidx/compose/foundation/gestures/k;->e:Ljava/lang/String;

    const-string v0, "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running."

    sput-object v0, Landroidx/compose/foundation/gestures/k;->f:Ljava/lang/String;

    const-string v0, "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."

    sput-object v0, Landroidx/compose/foundation/gestures/k;->g:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/h;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/gestures/k;->a:Lkotlin/jvm/functions/Function1;

    .line 8
    new-instance v0, Landroidx/compose/foundation/gestures/i;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/foundation/gestures/k;->b:Lkotlin/jvm/functions/Function1;

    .line 15
    const/16 v0, 0x7d

    .line 17
    int-to-float v0, v0

    .line 18
    sput v0, Landroidx/compose/foundation/gestures/k;->c:F

    .line 20
    new-instance v0, Landroidx/compose/foundation/gestures/k$b;

    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    invoke-static {v0}, Landroidx/compose/animation/core/i0;->e(Landroidx/compose/animation/core/b1;)Landroidx/compose/animation/core/g0;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/compose/foundation/gestures/k;->h:Landroidx/compose/animation/core/g0;

    .line 31
    return-void
.end method

.method public static final A(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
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
    .param p8    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;Z",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Z",
            "Landroidx/compose/foundation/gestures/y2;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/d;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v4

    .line 7
    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object v6

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p3

    .line 13
    move v3, p4

    .line 14
    move-object v5, p5

    .line 15
    move-object v7, p6

    .line 16
    move-object/from16 v8, p8

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/d;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V

    .line 21
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static synthetic B(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x4

    .line 3
    if-eqz p8, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    move v3, p3

    .line 7
    and-int/lit8 p3, p7, 0x8

    .line 9
    const/4 p8, 0x0

    .line 10
    if-eqz p3, :cond_1

    .line 12
    move-object v4, p8

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v4, p4

    .line 15
    :goto_0
    and-int/lit8 p3, p7, 0x10

    .line 17
    if-eqz p3, :cond_2

    .line 19
    move-object v5, p8

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v5, p5

    .line 22
    :goto_1
    and-int/lit8 p3, p7, 0x20

    .line 24
    if-eqz p3, :cond_3

    .line 26
    move-object v6, p8

    .line 27
    :goto_2
    move-object v0, p0

    .line 28
    move-object v1, p1

    .line 29
    move-object v2, p2

    .line 30
    goto :goto_3

    .line 31
    :cond_3
    move-object v6, p6

    .line 32
    goto :goto_2

    .line 33
    :goto_3
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k;->x(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static synthetic C(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    move v3, p3

    .line 7
    and-int/lit8 p3, p8, 0x8

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p3, :cond_1

    .line 12
    move-object v4, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v4, p4

    .line 15
    :goto_0
    and-int/lit8 p3, p8, 0x10

    .line 17
    if-eqz p3, :cond_2

    .line 19
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v5, p5

    .line 22
    :goto_1
    and-int/lit8 p3, p8, 0x20

    .line 24
    if-eqz p3, :cond_3

    .line 26
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->L()Z

    .line 29
    move-result p6

    .line 30
    :cond_3
    move v6, p6

    .line 31
    and-int/lit8 p3, p8, 0x40

    .line 33
    if-eqz p3, :cond_4

    .line 35
    move-object v7, v0

    .line 36
    move-object v1, p1

    .line 37
    move-object v2, p2

    .line 38
    move-object v0, p0

    .line 39
    goto :goto_2

    .line 40
    :cond_4
    move-object v7, p7

    .line 41
    move-object v0, p0

    .line 42
    move-object v1, p1

    .line 43
    move-object v2, p2

    .line 44
    :goto_2
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/k;->y(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static synthetic D(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x8

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p4, 0x1

    .line 6
    :cond_0
    move v4, p4

    .line 7
    and-int/lit8 p4, p8, 0x10

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p4, :cond_1

    .line 12
    move-object v5, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v5, p5

    .line 15
    :goto_0
    and-int/lit8 p4, p8, 0x20

    .line 17
    if-eqz p4, :cond_2

    .line 19
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v6, p6

    .line 22
    :goto_1
    and-int/lit8 p4, p8, 0x40

    .line 24
    if-eqz p4, :cond_3

    .line 26
    move-object v7, v0

    .line 27
    move-object v1, p1

    .line 28
    move v2, p2

    .line 29
    move-object v3, p3

    .line 30
    move-object v0, p0

    .line 31
    goto :goto_2

    .line 32
    :cond_3
    move-object v7, p7

    .line 33
    move-object v0, p0

    .line 34
    move-object v1, p1

    .line 35
    move v2, p2

    .line 36
    move-object v3, p3

    .line 37
    :goto_2
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/k;->z(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static synthetic E(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 9

    .prologue
    .line 1
    move/from16 v0, p9

    .line 3
    and-int/lit8 v1, v0, 0x8

    .line 5
    if-eqz v1, :cond_0

    .line 7
    const/4 p4, 0x1

    .line 8
    :cond_0
    move v4, p4

    .line 9
    and-int/lit8 p4, v0, 0x10

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p4, :cond_1

    .line 14
    move-object v5, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v5, p5

    .line 17
    :goto_0
    and-int/lit8 p4, v0, 0x20

    .line 19
    if-eqz p4, :cond_2

    .line 21
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    move-object v6, p6

    .line 24
    :goto_1
    and-int/lit8 p4, v0, 0x40

    .line 26
    if-eqz p4, :cond_3

    .line 28
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->L()Z

    .line 31
    move-result p4

    .line 32
    move v7, p4

    .line 33
    goto :goto_2

    .line 34
    :cond_3
    move/from16 v7, p7

    .line 36
    :goto_2
    and-int/lit16 p4, v0, 0x80

    .line 38
    if-eqz p4, :cond_4

    .line 40
    move-object v8, v1

    .line 41
    move-object v0, p0

    .line 42
    move v2, p2

    .line 43
    move-object v3, p3

    .line 44
    move-object v1, p1

    .line 45
    goto :goto_3

    .line 46
    :cond_4
    move-object/from16 v8, p8

    .line 48
    move-object v0, p0

    .line 49
    move-object v1, p1

    .line 50
    move v2, p2

    .line 51
    move-object v3, p3

    .line 52
    :goto_3
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/gestures/k;->A(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static final F(Landroidx/compose/foundation/gestures/y;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;
    .locals 2
    .param p0    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/foundation/gestures/l5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/k;->h:Landroidx/compose/animation/core/g0;

    .line 3
    new-instance v1, Landroidx/compose/foundation/gestures/j;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/foundation/gestures/j;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 8
    new-instance p1, Landroidx/compose/foundation/gestures/k$a;

    .line 10
    invoke-direct {p1, p0, p2, v1}, Landroidx/compose/foundation/gestures/k$a;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 13
    invoke-static {p1, v0, p3}, Landroidx/compose/foundation/gestures/snapping/m;->t(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static final G(Landroidx/compose/ui/unit/e;)F
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x7d

    .line 3
    int-to-float v0, v0

    .line 4
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method private static final H(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;F",
            "Landroidx/compose/foundation/gestures/a;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;TT;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p3, p4}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 4
    move-result p3

    .line 5
    new-instance p4, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    invoke-direct {p4}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 10
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 13
    move-result v0

    .line 14
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    const/4 p0, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 25
    move-result p0

    .line 26
    :goto_0
    iput p0, p4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 28
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_2

    .line 34
    iget p0, p4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 36
    cmpg-float v0, p0, p3

    .line 38
    if-nez v0, :cond_1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object v0, p4

    .line 42
    new-instance p4, Landroidx/compose/foundation/gestures/f;

    .line 44
    invoke-direct {p4, p2, v0}, Landroidx/compose/foundation/gestures/f;-><init>(Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 47
    move p2, p1

    .line 48
    move p1, p3

    .line 49
    move-object p3, p5

    .line 50
    move-object p5, p6

    .line 51
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/h3;->l(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 57
    if-ne p0, p1, :cond_2

    .line 59
    return-object p0

    .line 60
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    return-object p0
.end method

.method public static final I(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;TT;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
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
    new-instance v3, Landroidx/compose/foundation/gestures/k$c;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p0, p2, v0}, Landroidx/compose/foundation/gestures/k$c;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v5, 0x2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v4, p3

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/y;->o(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    if-ne p0, p1, :cond_0

    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method

.method public static synthetic J(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->I()Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->F()Landroidx/compose/animation/core/n;

    .line 14
    move-result-object p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    .line 18
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/c;->f()Landroidx/compose/animation/core/n;

    .line 21
    move-result-object p2

    .line 22
    :cond_1
    :goto_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/k;->I(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method private static final K(Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p2, p3}, Landroidx/compose/foundation/gestures/a;->a(FF)V

    .line 4
    iput p2, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method

.method public static final L(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .param p0    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;TT;F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v1, p5, Landroidx/compose/foundation/gestures/k$d;

    .line 3
    if-eqz v1, :cond_0

    .line 5
    move-object v1, p5

    .line 6
    check-cast v1, Landroidx/compose/foundation/gestures/k$d;

    .line 8
    iget v3, v1, Landroidx/compose/foundation/gestures/k$d;->d:I

    .line 10
    const/high16 v4, -0x80000000

    .line 12
    and-int v5, v3, v4

    .line 14
    if-eqz v5, :cond_0

    .line 16
    sub-int/2addr v3, v4

    .line 17
    iput v3, v1, Landroidx/compose/foundation/gestures/k$d;->d:I

    .line 19
    :goto_0
    move-object v7, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v1, Landroidx/compose/foundation/gestures/k$d;

    .line 23
    invoke-direct {v1, p5}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, v7, Landroidx/compose/foundation/gestures/k$d;->c:Ljava/lang/Object;

    .line 29
    sget-object v9, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v7, Landroidx/compose/foundation/gestures/k$d;->d:I

    .line 33
    const/4 v8, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 36
    if-ne v1, v8, :cond_1

    .line 38
    iget v1, v7, Landroidx/compose/foundation/gestures/k$d;->a:F

    .line 40
    iget-object v2, v7, Landroidx/compose/foundation/gestures/k$d;->b:Ljava/lang/Object;

    .line 42
    check-cast v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 44
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0

    .line 56
    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    new-instance v4, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 61
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 64
    iput p2, v4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 66
    new-instance v0, Landroidx/compose/foundation/gestures/k$e;

    .line 68
    const/4 v6, 0x0

    .line 69
    move-object v1, p0

    .line 70
    move v2, p2

    .line 71
    move-object v3, p3

    .line 72
    move-object v5, p4

    .line 73
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k$e;-><init>(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/animation/core/n;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)V

    .line 76
    move-object v5, v0

    .line 77
    move-object v0, v4

    .line 78
    iput-object v0, v7, Landroidx/compose/foundation/gestures/k$d;->b:Ljava/lang/Object;

    .line 80
    iput p2, v7, Landroidx/compose/foundation/gestures/k$d;->a:F

    .line 82
    iput v8, v7, Landroidx/compose/foundation/gestures/k$d;->d:I

    .line 84
    const/4 v4, 0x0

    .line 85
    move-object v6, v7

    .line 86
    const/4 v7, 0x2

    .line 87
    const/4 v8, 0x0

    .line 88
    move-object v2, p0

    .line 89
    move-object v3, p1

    .line 90
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/gestures/y;->o(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 93
    move-result-object v2

    .line 94
    if-ne v2, v9, :cond_3

    .line 96
    return-object v9

    .line 97
    :cond_3
    move v1, p2

    .line 98
    move-object v2, v0

    .line 99
    :goto_2
    iget v0, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 101
    sub-float/2addr v1, v0

    .line 102
    new-instance v0, Ljava/lang/Float;

    .line 104
    invoke-direct {v0, v1}, Ljava/lang/Float;-><init>(F)V

    .line 107
    return-object v0
.end method

.method public static synthetic M(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 3
    if-eqz p7, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->I()Z

    .line 8
    move-result p3

    .line 9
    if-eqz p3, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->F()Landroidx/compose/animation/core/n;

    .line 14
    move-result-object p3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p3, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    .line 18
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c;->f()Landroidx/compose/animation/core/n;

    .line 21
    move-result-object p3

    .line 22
    :cond_1
    :goto_0
    move-object v3, p3

    .line 23
    and-int/lit8 p3, p6, 0x8

    .line 25
    if-eqz p3, :cond_3

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->I()Z

    .line 30
    move-result p3

    .line 31
    if-eqz p3, :cond_2

    .line 33
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->w()Landroidx/compose/animation/core/g0;

    .line 36
    move-result-object p3

    .line 37
    :goto_1
    move-object p4, p3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    sget-object p3, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    .line 41
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c;->d()Landroidx/compose/animation/core/g0;

    .line 44
    move-result-object p3

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    :goto_2
    move-object v0, p0

    .line 47
    move-object v1, p1

    .line 48
    move v2, p2

    .line 49
    move-object v4, p4

    .line 50
    move-object v5, p5

    .line 51
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/k;->L(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method private static final N(FF)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    cmpl-float v0, p1, v0

    .line 9
    if-lez v0, :cond_1

    .line 11
    cmpl-float v0, p0, p1

    .line 13
    if-lez v0, :cond_2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    cmpg-float v0, p0, p1

    .line 18
    if-gez v0, :cond_2

    .line 20
    :goto_0
    return p1

    .line 21
    :cond_2
    return p0
.end method

.method private static final O(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;FF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_a

    .line 7
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpl-float v0, v0, v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-lez v0, :cond_0

    .line 18
    move v0, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    cmpl-float v1, p2, v1

    .line 25
    if-lez v1, :cond_1

    .line 27
    move v1, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v2

    .line 30
    :goto_1
    if-nez v0, :cond_2

    .line 32
    invoke-interface {p0, p1}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    return-object p0

    .line 40
    :cond_2
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 43
    move-result p2

    .line 44
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 47
    move-result-object p4

    .line 48
    check-cast p4, Ljava/lang/Number;

    .line 50
    invoke-virtual {p4}, Ljava/lang/Number;->floatValue()F

    .line 53
    move-result p4

    .line 54
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 57
    move-result p4

    .line 58
    cmpl-float p2, p2, p4

    .line 60
    if-ltz p2, :cond_3

    .line 62
    invoke-interface {p0, p1, v1}, Landroidx/compose/foundation/gestures/p2;->a(FZ)Ljava/lang/Object;

    .line 65
    move-result-object p0

    .line 66
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 69
    return-object p0

    .line 70
    :cond_3
    invoke-interface {p0, p1, v2}, Landroidx/compose/foundation/gestures/p2;->a(FZ)Ljava/lang/Object;

    .line 73
    move-result-object p2

    .line 74
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 77
    invoke-interface {p0, p2}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 80
    move-result p4

    .line 81
    invoke-interface {p0, p1, v3}, Landroidx/compose/foundation/gestures/p2;->a(FZ)Ljava/lang/Object;

    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-interface {p0, v0}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 91
    move-result p0

    .line 92
    sub-float v4, p4, p0

    .line 94
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 97
    move-result v4

    .line 98
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 101
    move-result-object v4

    .line 102
    invoke-interface {p3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    move-result-object p3

    .line 106
    check-cast p3, Ljava/lang/Number;

    .line 108
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 111
    move-result p3

    .line 112
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 115
    move-result p3

    .line 116
    if-eqz v1, :cond_4

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    move p4, p0

    .line 120
    :goto_2
    sub-float/2addr p4, p1

    .line 121
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 124
    move-result p0

    .line 125
    cmpl-float p0, p0, p3

    .line 127
    if-ltz p0, :cond_5

    .line 129
    move v2, v3

    .line 130
    :cond_5
    if-ne v2, v3, :cond_6

    .line 132
    if-eqz v1, :cond_7

    .line 134
    goto :goto_3

    .line 135
    :cond_6
    if-nez v2, :cond_9

    .line 137
    if-eqz v1, :cond_8

    .line 139
    :cond_7
    return-object p2

    .line 140
    :cond_8
    :goto_3
    return-object v0

    .line 141
    :cond_9
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 143
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 146
    throw p0

    .line 147
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 149
    const-string p1, "The offset provided to computeTarget must not be NaN."

    .line 151
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 154
    throw p0
.end method

.method private static final P(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final Q()Landroidx/compose/foundation/gestures/s0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Landroidx/compose/foundation/gestures/s0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/s0;

    .line 3
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v2, v2, [F

    .line 8
    invoke-direct {v0, v1, v2}, Landroidx/compose/foundation/gestures/s0;-><init>(Ljava/util/List;[F)V

    .line 11
    return-object v0
.end method

.method public static final R(Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function2;)V
    .locals 4
    .param p0    # Landroidx/compose/foundation/gestures/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/gestures/p2;->m()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-interface {p0, v1}, Landroidx/compose/foundation/gestures/p2;->e(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    invoke-interface {p0, v1}, Landroidx/compose/foundation/gestures/p2;->g(I)F

    .line 17
    move-result v3

    .line 18
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 21
    move-result-object v3

    .line 22
    invoke-interface {p1, v2, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string p0, "There was no key at index "

    .line 30
    const-string p1, ". Please report a bug."

    .line 32
    invoke-static {p0, v1, p1}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw p1

    .line 46
    :cond_1
    return-void
.end method

.method public static final S()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/gestures/k;->c:F

    .line 3
    return v0
.end method

.method private static final T(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+TI;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-TI;-",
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

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/k$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/k$f;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/k$f;->b:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/k$f;->b:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/k$f;

    .line 22
    invoke-direct {v0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/gestures/k$f;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/k$f;->b:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/compose/foundation/gestures/AnchoredDragFinishedSignal; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    :try_start_1
    new-instance p2, Landroidx/compose/foundation/gestures/k$g;

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-direct {p2, p0, p1, v2}, Landroidx/compose/foundation/gestures/k$g;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 57
    iput v3, v0, Landroidx/compose/foundation/gestures/k$f;->b:I

    .line 59
    invoke-static {p2, v0}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p0
    :try_end_1
    .catch Landroidx/compose/foundation/gestures/AnchoredDragFinishedSignal; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    if-ne p0, v1, :cond_3

    .line 65
    return-object v1

    .line 66
    :catch_0
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    return-object p0
.end method

.method public static final U(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;TT;",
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
    new-instance v3, Landroidx/compose/foundation/gestures/k$h;

    .line 3
    const/4 v0, 0x4

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-direct {v3, v0, v1}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v4, p2

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/y;->o(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p0, p1, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static synthetic a(I)F
    .locals 0

    .prologue
    .line 1
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 3
    return p0
.end method

.method public static synthetic b(Landroidx/compose/ui/input/pointer/t0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic c(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic d(Landroidx/compose/ui/unit/e;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/k;->G(Landroidx/compose/ui/unit/e;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/k;->K(Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/input/pointer/t0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final h(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/gestures/snapping/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/foundation/gestures/snapping/n;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/k$a;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/gestures/k$a;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static final i(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-direct {v0, p0, p1, p6}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;)V

    .line 6
    iput-object p2, v0, Landroidx/compose/foundation/gestures/y;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, v0, Landroidx/compose/foundation/gestures/y;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, v0, Landroidx/compose/foundation/gestures/y;->d:Landroidx/compose/animation/core/n;

    .line 12
    iput-object p5, v0, Landroidx/compose/foundation/gestures/y;->e:Landroidx/compose/animation/core/g0;

    .line 14
    return-object v0
.end method

.method public static final j(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-direct {v0, p0, p5}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 6
    iput-object p1, v0, Landroidx/compose/foundation/gestures/y;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p2, v0, Landroidx/compose/foundation/gestures/y;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p3, v0, Landroidx/compose/foundation/gestures/y;->d:Landroidx/compose/animation/core/n;

    .line 12
    iput-object p4, v0, Landroidx/compose/foundation/gestures/y;->e:Landroidx/compose/animation/core/g0;

    .line 14
    return-object v0
.end method

.method public static synthetic k(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/gestures/y;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p7, p7, 0x40

    .line 3
    if-eqz p7, :cond_0

    .line 5
    new-instance p6, Landroidx/compose/foundation/gestures/e;

    .line 7
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p4

    .line 15
    move-object v5, p5

    .line 16
    move-object v6, p6

    .line 17
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k;->i(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic l(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/gestures/y;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x20

    .line 3
    if-eqz p6, :cond_0

    .line 5
    new-instance p5, Landroidx/compose/foundation/gestures/g;

    .line 7
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p4

    .line 15
    move-object v5, p5

    .line 16
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/k;->j(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static final m(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final n(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final o(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/p2;
    .locals 2
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/q2<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/q2;

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/q2;-><init>()V

    .line 6
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance p0, Landroidx/compose/foundation/gestures/s0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/q2;->b()Ljava/util/List;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/q2;->c()[F

    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v1, v0}, Landroidx/compose/foundation/gestures/s0;-><init>(Ljava/util/List;[F)V

    .line 22
    return-object p0
.end method

.method private static final p(I)F
    .locals 0

    .prologue
    .line 1
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 3
    return p0
.end method

.method public static final synthetic q(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/gestures/k;->H(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic r(FF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/k;->N(FF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic s(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/k;->O(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic t()Landroidx/compose/foundation/gestures/s0;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/gestures/k;->Q()Landroidx/compose/foundation/gestures/s0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic u()Lkotlin/jvm/functions/Function1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/k;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public static final synthetic v()Lkotlin/jvm/functions/Function1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/k;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public static final synthetic w(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/k;->T(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final x(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;
    .locals 11
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Landroidx/compose/foundation/gestures/y2;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/d;

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    const/16 v9, 0x20

    .line 7
    const/4 v10, 0x0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v7, p5

    .line 14
    move-object/from16 v8, p6

    .line 16
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/gestures/d;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final y(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Z",
            "Landroidx/compose/foundation/gestures/y2;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/d;

    .line 3
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v6

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v7, p5

    .line 13
    move-object/from16 v8, p7

    .line 15
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/d;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V

    .line 18
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final z(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;
    .locals 11
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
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
    .param p7    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;Z",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/f5;",
            "Landroidx/compose/foundation/gestures/y2;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/d;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v4

    .line 7
    const/4 v10, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/16 v9, 0x20

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p3

    .line 13
    move v3, p4

    .line 14
    move-object/from16 v5, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    move-object/from16 v8, p7

    .line 20
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/gestures/d;-><init>(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
