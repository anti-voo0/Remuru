.class public final Landroidx/compose/foundation/gestures/y;
.super Ljava/lang/Object;
.source "AnchoredDraggable.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1819:1\n85#2:1820\n117#2,2:1821\n85#2:1823\n117#2,2:1824\n85#2:1826\n85#2:1834\n85#2:1838\n117#2,2:1839\n85#2:1841\n117#2,2:1842\n80#3:1827\n113#3,2:1828\n80#3:1835\n113#3,2:1836\n51#4,4:1830\n97#4,4:1844\n188#5,9:1848\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n855#1:1820\n855#1:1821,2\n864#1:1823\n864#1:1824,2\n871#1:1826\n974#1:1834\n993#1:1838\n993#1:1839,2\n995#1:1841\n995#1:1842,2\n916#1:1827\n916#1:1828,2\n990#1:1835\n990#1:1836,2\n927#1:1830,4\n1063#1:1844,4\n1260#1:1848,9\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u000f\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008&\n\u0002\u0008\u000b*\u0002\u0088\u0001\u0008\u0007\u0018\u0000 \u0013*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u001f\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B4\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\u0004\u0008\u0004\u0010\u000fBD\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0008\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\u0004\u0008\u0004\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0000H\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ%\u0010\"\u001a\u00020!2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00062\u0008\u0008\u0002\u0010 \u001a\u00028\u0000\u00a2\u0006\u0004\u0008\"\u0010#J\u001e\u0010&\u001a\u00020!2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00110$H\u0086@\u00a2\u0006\u0004\u0008&\u0010\'J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011H\u0087@\u00a2\u0006\u0004\u0008)\u0010*J^\u00102\u001a\u00020!2\u0008\u0008\u0002\u0010,\u001a\u00020+2B\u00101\u001a>\u0008\u0001\u0012\u0004\u0012\u00020.\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0/\u0012\u0006\u0012\u0004\u0018\u00010\u00020-\u00a2\u0006\u0002\u00080H\u0086@\u00a2\u0006\u0004\u00082\u00103J{\u00106\u001a\u00020!2\u0006\u0010\u0016\u001a\u00028\u00002\u0008\u0008\u0002\u0010,\u001a\u00020+2W\u00101\u001aS\u0008\u0001\u0012\u0004\u0012\u00020.\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(5\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0/\u0012\u0006\u0012\u0004\u0018\u00010\u000204\u00a2\u0006\u0002\u00080H\u0086@\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011\u00a2\u0006\u0004\u0008;\u0010:R=\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR=\u0010F\u001a\u001d\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(B\u0012\u0004\u0012\u00020\u00110\t8\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u0008C\u0010=\u001a\u0004\u0008D\u0010?\"\u0004\u0008E\u0010AR(\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u00110G8\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR<\u0010X\u001a\u0008\u0012\u0004\u0012\u00020\u00110$2\u000c\u0010O\u001a\u0008\u0012\u0004\u0012\u00020\u00110$8\u0006@@X\u0087.\u00a2\u0006\u0018\n\u0004\u0008P\u0010Q\u0012\u0004\u0008V\u0010W\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR<\u0010`\u001a\u0008\u0012\u0004\u0012\u00020\u00110Y2\u000c\u0010O\u001a\u0008\u0012\u0004\u0012\u00020\u00110Y8\u0006@@X\u0087.\u00a2\u0006\u0018\n\u0004\u0008Z\u0010[\u0012\u0004\u0008_\u0010W\u001a\u0004\u0008\\\u0010]\"\u0004\u0008\u0001\u0010^R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR+\u0010k\u001a\u00028\u00002\u0006\u0010e\u001a\u00028\u00008F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008f\u0010g\u001a\u0004\u0008h\u0010i\"\u0004\u0008j\u0010\u0005R+\u0010o\u001a\u00028\u00002\u0006\u0010e\u001a\u00028\u00008F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008l\u0010g\u001a\u0004\u0008m\u0010i\"\u0004\u0008n\u0010\u0005R\u001b\u0010\u0016\u001a\u00028\u00008FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008p\u0010q\u001a\u0004\u0008r\u0010iR+\u0010x\u001a\u00020\u00112\u0006\u0010e\u001a\u00020\u00118G@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008s\u0010t\u001a\u0004\u0008u\u0010\u001a\"\u0004\u0008v\u0010wR!\u0010|\u001a\u00020\u00118GX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\u0008y\u0010q\u0012\u0004\u0008{\u0010W\u001a\u0004\u0008z\u0010\u001aR+\u0010\u007f\u001a\u00020\u00112\u0006\u0010e\u001a\u00020\u00118F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00082\u0010t\u001a\u0004\u0008}\u0010\u001a\"\u0004\u0008~\u0010wR2\u0010\u0082\u0001\u001a\u0004\u0018\u00018\u00002\u0008\u0010e\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002\u00a2\u0006\u0014\n\u0004\u00086\u0010g\u001a\u0005\u0008\u0080\u0001\u0010i\"\u0005\u0008\u0081\u0001\u0010\u0005R<\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00062\u000c\u0010e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00068F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u0083\u0001\u0010g\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001\"\u0006\u0008\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008f\u0001\u001a\u00020\r8@X\u0080\u0004\u00a2\u0006\u000f\u0012\u0005\u0008\u008e\u0001\u0010W\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u0014\u0010\u0091\u0001\u001a\u00020\r8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0090\u0001\u0010\u008d\u0001\u00a8\u0006\u0092\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/y;",
        "T",
        "",
        "initialValue",
        "<init>",
        "(Ljava/lang/Object;)V",
        "Landroidx/compose/foundation/gestures/p2;",
        "anchors",
        "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;)V",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "newValue",
        "",
        "confirmValueChange",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
        "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;)V",
        "",
        "currentOffset",
        "p",
        "(F)Ljava/lang/Object;",
        "q",
        "targetValue",
        "e0",
        "(Ljava/lang/Object;)Z",
        "P",
        "()F",
        "from",
        "to",
        "N",
        "(Ljava/lang/Object;Ljava/lang/Object;)F",
        "newAnchors",
        "newTarget",
        "",
        "f0",
        "(Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;)V",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "c0",
        "(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "velocity",
        "b0",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/z4;",
        "dragPriority",
        "Lkotlin/Function3;",
        "Landroidx/compose/foundation/gestures/a;",
        "Lkotlin/coroutines/Continuation;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "l",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function4;",
        "anchor",
        "m",
        "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delta",
        "M",
        "(F)F",
        "s",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "u",
        "()Lkotlin/jvm/functions/Function1;",
        "R",
        "(Lkotlin/jvm/functions/Function1;)V",
        "totalDistance",
        "b",
        "B",
        "X",
        "positionalThreshold",
        "Lkotlin/Function0;",
        "c",
        "Lkotlin/jvm/functions/Function0;",
        "K",
        "()Lkotlin/jvm/functions/Function0;",
        "a0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "velocityThreshold",
        "value",
        "d",
        "Landroidx/compose/animation/core/n;",
        "F",
        "()Landroidx/compose/animation/core/n;",
        "Z",
        "(Landroidx/compose/animation/core/n;)V",
        "G",
        "()V",
        "snapAnimationSpec",
        "Landroidx/compose/animation/core/g0;",
        "e",
        "Landroidx/compose/animation/core/g0;",
        "w",
        "()Landroidx/compose/animation/core/g0;",
        "(Landroidx/compose/animation/core/g0;)V",
        "x",
        "decayAnimationSpec",
        "Landroidx/compose/foundation/a5;",
        "f",
        "Landroidx/compose/foundation/a5;",
        "dragMutex",
        "<set-?>",
        "g",
        "Landroidx/compose/runtime/e5;",
        "v",
        "()Ljava/lang/Object;",
        "S",
        "currentValue",
        "h",
        "E",
        "Y",
        "settledValue",
        "i",
        "Landroidx/compose/runtime/d9;",
        "H",
        "j",
        "Landroidx/compose/runtime/b5;",
        "A",
        "W",
        "(F)V",
        "offset",
        "k",
        "C",
        "D",
        "progress",
        "z",
        "V",
        "lastVelocity",
        "y",
        "U",
        "dragTarget",
        "n",
        "t",
        "()Landroidx/compose/foundation/gestures/p2;",
        "Q",
        "(Landroidx/compose/foundation/gestures/p2;)V",
        "androidx/compose/foundation/gestures/y$e",
        "o",
        "Landroidx/compose/foundation/gestures/y$e;",
        "anchoredDragScope",
        "I",
        "()Z",
        "J",
        "usePreModifierChangeBehavior",
        "L",
        "isAnimationRunning",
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
        "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1819:1\n85#2:1820\n117#2,2:1821\n85#2:1823\n117#2,2:1824\n85#2:1826\n85#2:1834\n85#2:1838\n117#2,2:1839\n85#2:1841\n117#2,2:1842\n80#3:1827\n113#3,2:1828\n80#3:1835\n113#3,2:1836\n51#4,4:1830\n97#4,4:1844\n188#5,9:1848\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n855#1:1820\n855#1:1821,2\n864#1:1823\n864#1:1824,2\n871#1:1826\n974#1:1834\n993#1:1838\n993#1:1839,2\n995#1:1841\n995#1:1842,2\n916#1:1827\n916#1:1828,2\n990#1:1835\n990#1:1836,2\n927#1:1830,4\n1063#1:1844,4\n1260#1:1848,9\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/compose/foundation/gestures/y$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I


# instance fields
.field private a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroidx/compose/animation/core/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/a5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/foundation/gestures/y$e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/y$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/gestures/y;->p:Landroidx/compose/foundation/gestures/y$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/compose/foundation/gestures/p;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    new-instance v0, Landroidx/compose/foundation/a5;

    invoke-direct {v0}, Landroidx/compose/foundation/a5;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/gestures/y;->f:Landroidx/compose/foundation/a5;

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 4
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v2

    iput-object v2, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 5
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->h:Landroidx/compose/runtime/e5;

    .line 6
    new-instance p1, Landroidx/compose/foundation/gestures/q;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/q;-><init>(Landroidx/compose/foundation/gestures/y;)V

    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->i:Landroidx/compose/runtime/d9;

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 7
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 8
    invoke-static {}, Landroidx/compose/runtime/t8;->A()Landroidx/compose/runtime/r8;

    move-result-object p1

    new-instance v2, Landroidx/compose/foundation/gestures/r;

    invoke-direct {v2, p0}, Landroidx/compose/foundation/gestures/r;-><init>(Landroidx/compose/foundation/gestures/y;)V

    invoke-static {p1, v2}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->k:Landroidx/compose/runtime/d9;

    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->l:Landroidx/compose/runtime/b5;

    .line 10
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->m:Landroidx/compose/runtime/e5;

    .line 11
    invoke-static {}, Landroidx/compose/foundation/gestures/k;->t()Landroidx/compose/foundation/gestures/s0;

    move-result-object p1

    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->n:Landroidx/compose/runtime/e5;

    .line 12
    new-instance p1, Landroidx/compose/foundation/gestures/y$e;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/y$e;-><init>(Landroidx/compose/foundation/gestures/y;)V

    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->o:Landroidx/compose/foundation/gestures/y$e;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;)V
    .locals 0
    .param p2    # Landroidx/compose/foundation/gestures/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;)V

    .line 14
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/y;->Q(Landroidx/compose/foundation/gestures/p2;)V

    .line 15
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->e0(Ljava/lang/Object;)Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p2    # Landroidx/compose/foundation/gestures/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."
    .end annotation

    .prologue
    .line 20
    invoke-direct {p0, p1, p3}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 21
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/y;->Q(Landroidx/compose/foundation/gestures/p2;)V

    .line 22
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->e0(Ljava/lang/Object;)Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 18
    new-instance p3, Landroidx/compose/foundation/gestures/p;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 19
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."
    .end annotation

    .prologue
    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;-><init>(Ljava/lang/Object;)V

    .line 17
    iput-object p2, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public static synthetic D()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Use the progress function to query the progress between two specified anchors."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "progress(state.settledValue, state.targetValue)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic G()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic J()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final O(Landroidx/compose/foundation/gestures/y;)F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y;->h:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y;->i:Landroidx/compose/runtime/d9;

    .line 21
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v1, v2}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 28
    move-result v1

    .line 29
    sub-float/2addr v1, v0

    .line 30
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_2

    .line 40
    const v3, 0x358637bd    # 1.0E-6f

    .line 43
    cmpl-float v2, v2, v3

    .line 45
    if-lez v2, :cond_2

    .line 47
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 50
    move-result p0

    .line 51
    sub-float/2addr p0, v0

    .line 52
    div-float/2addr p0, v1

    .line 53
    cmpg-float v0, p0, v3

    .line 55
    if-gez v0, :cond_0

    .line 57
    const/4 p0, 0x0

    .line 58
    return p0

    .line 59
    :cond_0
    const v0, 0x3f7fffef    # 0.999999f

    .line 62
    cmpl-float v0, p0, v0

    .line 64
    if-lez v0, :cond_1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return p0

    .line 68
    :cond_2
    :goto_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 70
    return p0
.end method

.method private final Q(Landroidx/compose/foundation/gestures/p2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final S(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final U(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final V(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->l:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final W(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final Y(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/gestures/y;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/y;->d0(Landroidx/compose/foundation/gestures/y;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;)Z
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

.method public static synthetic d(Landroidx/compose/foundation/gestures/y;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/y;->O(Landroidx/compose/foundation/gestures/y;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d0(Landroidx/compose/foundation/gestures/y;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 14
    move-result v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/y;->p(F)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    return-object v0
.end method

.method private static final e(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private final e0(Ljava/lang/Object;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->f:Landroidx/compose/foundation/a5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/a5;->h()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    :try_start_0
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y;->o:Landroidx/compose/foundation/gestures/y$e;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 14
    move-result-object v3

    .line 15
    invoke-interface {v3, p1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 18
    move-result v3

    .line 19
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x2

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/compose/foundation/gestures/a;->b(Landroidx/compose/foundation/gestures/a;FFILjava/lang/Object;)V

    .line 31
    invoke-direct {p0, v6}, Landroidx/compose/foundation/gestures/y;->U(Ljava/lang/Object;)V

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->S(Ljava/lang/Object;)V

    .line 40
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->Y(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-virtual {v0}, Landroidx/compose/foundation/a5;->k()V

    .line 46
    return v1

    .line 47
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/foundation/a5;->k()V

    .line 50
    throw p1

    .line 51
    :cond_1
    return v1
.end method

.method public static final synthetic f(Landroidx/compose/foundation/gestures/y;)Landroidx/compose/foundation/gestures/y$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/y;->o:Landroidx/compose/foundation/gestures/y$e;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->S(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static g0(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_1

    .line 5
    iget-object p2, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 7
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 10
    move-result p2

    .line 11
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 17
    iget-object p2, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 19
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 22
    move-result p2

    .line 23
    invoke-interface {p1, p2}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 26
    move-result-object p2

    .line 27
    if-nez p2, :cond_1

    .line 29
    iget-object p2, p0, Landroidx/compose/foundation/gestures/y;->i:Landroidx/compose/runtime/d9;

    .line 31
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object p2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p2, p0, Landroidx/compose/foundation/gestures/y;->i:Landroidx/compose/runtime/d9;

    .line 38
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/y;->f0(Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;)V

    .line 45
    return-void
.end method

.method public static final synthetic h(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->U(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final synthetic i(Landroidx/compose/foundation/gestures/y;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->V(F)V

    .line 4
    return-void
.end method

.method public static final synthetic j(Landroidx/compose/foundation/gestures/y;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->W(F)V

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->Y(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static synthetic n(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/y;->l(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/y;->m(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final p(F)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->q(F)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    if-nez p1, :cond_1

    .line 26
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 28
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    :cond_1
    return-object p1

    .line 33
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 35
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method private final q(F)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 13
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v0, v1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 27
    cmpg-float v0, p1, v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    if-nez p1, :cond_1

    .line 42
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 44
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    :cond_1
    return-object p1

    .line 49
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 51
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 58
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method private static final r(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic x()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final y()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final A()F
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final B()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "positionalThreshold"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final C()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->k:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final E()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final F()Landroidx/compose/animation/core/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->d:Landroidx/compose/animation/core/n;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "snapAnimationSpec"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final H()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->i:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final I()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->d:Landroidx/compose/animation/core/n;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->e:Landroidx/compose/animation/core/g0;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final K()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "velocityThreshold"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final L()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final M(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 17
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 20
    move-result v0

    .line 21
    :goto_0
    add-float/2addr v0, p1

    .line 22
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Landroidx/compose/foundation/gestures/p2;->h()F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Landroidx/compose/foundation/gestures/p2;->f()F

    .line 37
    move-result v1

    .line 38
    invoke-static {v0, p1, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final N(Ljava/lang/Object;Ljava/lang/Object;)F
    .locals 3
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .annotation build Ld0/b;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p2}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 16
    move-result p2

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 19
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 22
    move-result v0

    .line 23
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 26
    move-result v1

    .line 27
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 30
    move-result v2

    .line 31
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 34
    move-result v0

    .line 35
    sub-float/2addr v0, p1

    .line 36
    sub-float/2addr p2, p1

    .line 37
    div-float/2addr v0, p2

    .line 38
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 41
    move-result p1

    .line 42
    const/high16 p2, 0x3f800000    # 1.0f

    .line 44
    if-nez p1, :cond_2

    .line 46
    const p1, 0x358637bd    # 1.0E-6f

    .line 49
    cmpg-float p1, v0, p1

    .line 51
    if-gez p1, :cond_0

    .line 53
    const/4 p1, 0x0

    .line 54
    return p1

    .line 55
    :cond_0
    const p1, 0x3f7fffef    # 0.999999f

    .line 58
    cmpl-float p1, v0, p1

    .line 60
    if-lez p1, :cond_1

    .line 62
    return p2

    .line 63
    :cond_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :cond_2
    return p2
.end method

.method public final P()F
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const-string v0, "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"

    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->j:Landroidx/compose/runtime/b5;

    .line 20
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method public final R(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final T(Landroidx/compose/animation/core/g0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->e:Landroidx/compose/animation/core/g0;

    .line 3
    return-void
.end method

.method public final X(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Z(Landroidx/compose/animation/core/n;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->d:Landroidx/compose/animation/core/n;

    .line 3
    return-void
.end method

.method public final a0(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final b0(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages."
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->I()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information."

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 14
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->B()Lkotlin/jvm/functions/Function1;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->K()Lkotlin/jvm/functions/Function0;

    .line 33
    move-result-object v4

    .line 34
    invoke-static {v0, v1, p1, v3, v4}, Landroidx/compose/foundation/gestures/k;->s(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 37
    move-result-object v6

    .line 38
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 40
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Boolean;

    .line 46
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v9, 0x0

    .line 54
    const/16 v11, 0xc

    .line 56
    const/4 v12, 0x0

    .line 57
    move-object v5, p0

    .line 58
    move v7, p1

    .line 59
    move-object v10, p2

    .line 60
    invoke-static/range {v5 .. v12}, Landroidx/compose/foundation/gestures/k;->M(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_1
    move v3, p1

    .line 66
    move-object v6, p2

    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    const/16 v7, 0xc

    .line 71
    const/4 v8, 0x0

    .line 72
    move-object v1, p0

    .line 73
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/gestures/k;->M(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    return-object p1
.end method

.method public final c0(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/animation/core/n;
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 14
    move-result v2

    .line 15
    invoke-interface {v1, v2}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 23
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Boolean;

    .line 29
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    invoke-static {p0, v1, p1, p2}, Landroidx/compose/foundation/gestures/k;->I(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 41
    if-ne p1, p2, :cond_0

    .line 43
    return-object p1

    .line 44
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object p1

    .line 47
    :cond_1
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/foundation/gestures/k;->I(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 53
    if-ne p1, p2, :cond_2

    .line 55
    return-object p1

    .line 56
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object p1
.end method

.method public final f0(Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->Q(Landroidx/compose/foundation/gestures/p2;)V

    .line 14
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/y;->e0(Ljava/lang/Object;)Z

    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/y;->U(Ljava/lang/Object;)V

    .line 23
    :cond_0
    return-void
.end method

.method public final l(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/a;",
            "-",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;-",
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->f:Landroidx/compose/foundation/a5;

    .line 3
    new-instance v1, Landroidx/compose/foundation/gestures/y$b;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p2, v2}, Landroidx/compose/foundation/gestures/y$b;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-virtual {v0, p1, v1, p3}, Landroidx/compose/foundation/a5;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

.method public final m(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p2    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/gestures/a;",
            "-",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;-TT;-",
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
    instance-of v0, p4, Landroidx/compose/foundation/gestures/y$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/y$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/y$c;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/y$c;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/y$c;

    .line 22
    invoke-direct {v0, p0, p4}, Landroidx/compose/foundation/gestures/y$c;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p4, v0, Landroidx/compose/foundation/gestures/y$c;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/y$c;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    :try_start_0
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 57
    move-result-object p4

    .line 58
    invoke-interface {p4, p1}, Landroidx/compose/foundation/gestures/p2;->d(Ljava/lang/Object;)Z

    .line 61
    move-result p4

    .line 62
    if-eqz p4, :cond_4

    .line 64
    :try_start_1
    iget-object p4, p0, Landroidx/compose/foundation/gestures/y;->f:Landroidx/compose/foundation/a5;

    .line 66
    new-instance v2, Landroidx/compose/foundation/gestures/y$d;

    .line 68
    invoke-direct {v2, p0, p1, p3, v4}, Landroidx/compose/foundation/gestures/y$d;-><init>(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V

    .line 71
    iput v3, v0, Landroidx/compose/foundation/gestures/y$c;->c:I

    .line 73
    invoke-virtual {p4, p2, v2, v0}, Landroidx/compose/foundation/a5;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    if-ne p1, v1, :cond_3

    .line 79
    return-object v1

    .line 80
    :cond_3
    :goto_1
    invoke-direct {p0, v4}, Landroidx/compose/foundation/gestures/y;->U(Ljava/lang/Object;)V

    .line 83
    goto :goto_3

    .line 84
    :goto_2
    invoke-direct {p0, v4}, Landroidx/compose/foundation/gestures/y;->U(Ljava/lang/Object;)V

    .line 87
    throw p1

    .line 88
    :cond_4
    iget-object p2, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 90
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    move-result p2

    .line 100
    if-eqz p2, :cond_5

    .line 102
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->Y(Ljava/lang/Object;)V

    .line 105
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/y;->S(Ljava/lang/Object;)V

    .line 108
    :cond_5
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    return-object p1
.end method

.method public final s(F)F
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/y;->M(F)F

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 8
    move-result v0

    .line 9
    sub-float v0, p1, v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y;->o:Landroidx/compose/foundation/gestures/y$e;

    .line 13
    const/4 v2, 0x2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-static {v1, p1, v4, v2, v3}, Landroidx/compose/foundation/gestures/a;->b(Landroidx/compose/foundation/gestures/a;FFILjava/lang/Object;)V

    .line 19
    return v0
.end method

.method public final t()Landroidx/compose/foundation/gestures/p2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/gestures/p2;

    .line 9
    return-object v0
.end method

.method public final u()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final v()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final w()Landroidx/compose/animation/core/g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->e:Landroidx/compose/animation/core/g0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "decayAnimationSpec"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y;->l:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
