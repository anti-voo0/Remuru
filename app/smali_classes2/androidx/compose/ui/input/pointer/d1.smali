.class public final Landroidx/compose/ui/input/pointer/d1;
.super Landroidx/compose/ui/g0$d;
.source "SuspendingPointerInputFilter.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/c1;
.implements Landroidx/compose/ui/input/pointer/n0;
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/input/pointer/d1$b;,
        Landroidx/compose/ui/input/pointer/d1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n682#1:958\n683#1,4:961\n687#1:973\n690#1,3:982\n1107#2:919\n1085#2,2:920\n1107#2:923\n1085#2,2:924\n26#3:922\n32#3:940\n32#3:959\n32#3:1016\n57#4:926\n61#4:931\n60#5:927\n85#5:930\n70#5:932\n90#5:935\n53#5,3:937\n23#6:928\n23#6:933\n54#7:929\n59#7:934\n33#8:936\n144#9:941\n424#9,8:942\n448#9,8:950\n144#9:960\n424#9,8:965\n448#9,8:974\n643#9,2:1017\n88#10:985\n35#10,5:986\n89#10:991\n88#10:992\n35#10,5:993\n89#10:998\n440#10,2:999\n35#10,3:1001\n39#10:1005\n442#10:1006\n1#11:1004\n351#12,9:1007\n360#12,2:1019\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n699#1:958\n699#1:961,4\n699#1:973\n699#1:982,3\n550#1:919\n550#1:920,2\n560#1:923\n560#1:924,2\n552#1:922\n682#1:940\n699#1:959\n773#1:1016\n580#1:926\n581#1:931\n580#1:927\n580#1:930\n581#1:932\n581#1:935\n582#1:937,3\n580#1:928\n581#1:933\n580#1:929\n581#1:934\n582#1:936\n682#1:941\n686#1:942,8\n687#1:950,8\n699#1:960\n699#1:965,8\n699#1:974,8\n774#1:1017,2\n729#1:985\n729#1:986,5\n729#1:991\n739#1:992\n739#1:993,5\n739#1:998\n743#1:999,2\n743#1:1001,3\n743#1:1005\n743#1:1006\n743#1:1004\n771#1:1007,9\n771#1:1019,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0012\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001kB=\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rBZ\u0008\u0017\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0008\u0012\'\u0010\u0012\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0004\u0008\u000c\u0010\u0013J4\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u001a\u0010\u0018\u001a\u0016\u0012\u000c\u0012\n\u0012\u0002\u0008\u00030\u0017R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u0016H\u0082\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008!\u0010 J\u000f\u0010\"\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\"\u0010 J\u000f\u0010#\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008#\u0010 J?\u0010$\u001a\u00020\u00102\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008$\u0010\rJ\'\u0010\'\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008)\u0010 J?\u0010,\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010*2\'\u0010\u0018\u001a#\u0008\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u00a2\u0006\u0002\u0008\u0011H\u0096@\u00a2\u0006\u0004\u0008,\u0010-R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010/R\"\u0010\t\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R9\u00105\u001a%\u0008\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000e\u00a2\u0006\u0002\u0008\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0016\u0010?\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\"\u0010C\u001a\u0010\u0012\u000c\u0012\n\u0012\u0002\u0008\u00030\u0017R\u00020\u00000@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0018\u0010F\u001a\u00060\u0005j\u0002`D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010/R\"\u0010H\u001a\u0010\u0012\u000c\u0012\n\u0012\u0002\u0008\u00030\u0017R\u00020\u00000@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010BR\u0018\u0010J\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010>R\u0016\u0010M\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\"\u0010U\u001a\u00020N8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TRl\u0010\\\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u00a2\u0006\u0002\u0008\u00112\'\u0010V\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u00a2\u0006\u0002\u0008\u00118V@VX\u0097\u000e\u00a2\u0006\u0012\u0012\u0004\u0008[\u0010 \u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR$\u0010\u000b\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008]\u0010^\"\u0004\u0008_\u0010`R\u0014\u0010d\u001a\u00020a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010cR\u0014\u0010f\u001a\u00020a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010cR\u0014\u0010j\u001a\u00020g8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010iR\u0014\u0010m\u001a\u00020%8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u0014\u0010p\u001a\u00020n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010l\u00a8\u0006q"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/d1;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/input/pointer/c1;",
        "Landroidx/compose/ui/input/pointer/n0;",
        "Landroidx/compose/ui/unit/e;",
        "",
        "key1",
        "key2",
        "",
        "keys",
        "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;",
        "pointerInputEventHandler",
        "<init>",
        "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "pointerInputEvent",
        "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/input/pointer/d1$b;",
        "block",
        "mc",
        "(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "lc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V",
        "Qb",
        "()V",
        "r0",
        "ab",
        "L8",
        "nc",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "R",
        "Landroidx/compose/ui/input/pointer/c;",
        "T6",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "p",
        "Ljava/lang/Object;",
        "q",
        "r",
        "[Ljava/lang/Object;",
        "s",
        "Lkotlin/jvm/functions/Function2;",
        "_deprecatedPointerInputHandler",
        "t",
        "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;",
        "_pointerInputEventHandler",
        "Lkotlinx/coroutines/m2;",
        "u",
        "Lkotlinx/coroutines/m2;",
        "pointerInputJob",
        "v",
        "Landroidx/compose/ui/input/pointer/s;",
        "currentEvent",
        "Landroidx/compose/runtime/collection/d;",
        "w",
        "Landroidx/compose/runtime/collection/d;",
        "pointerHandlers",
        "Landroidx/compose/ui/platform/SynchronizedObject;",
        "x",
        "pointerHandlersLock",
        "y",
        "dispatchingPointerHandlers",
        "z",
        "lastPointerEvent",
        "A",
        "J",
        "boundsSize",
        "",
        "B",
        "Z",
        "xa",
        "()Z",
        "D8",
        "(Z)V",
        "interceptOutOfBoundsChildEvents",
        "value",
        "Ya",
        "()Lkotlin/jvm/functions/Function2;",
        "c5",
        "(Lkotlin/jvm/functions/Function2;)V",
        "L3",
        "pointerInputHandler",
        "q1",
        "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;",
        "J7",
        "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V",
        "",
        "a",
        "()F",
        "density",
        "s0",
        "fontScale",
        "Landroidx/compose/ui/platform/l5;",
        "c",
        "()Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "b",
        "()J",
        "size",
        "Lo0/n;",
        "n0",
        "extendedTouchPadding",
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
        "SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n682#1:958\n683#1,4:961\n687#1:973\n690#1,3:982\n1107#2:919\n1085#2,2:920\n1107#2:923\n1085#2,2:924\n26#3:922\n32#3:940\n32#3:959\n32#3:1016\n57#4:926\n61#4:931\n60#5:927\n85#5:930\n70#5:932\n90#5:935\n53#5,3:937\n23#6:928\n23#6:933\n54#7:929\n59#7:934\n33#8:936\n144#9:941\n424#9,8:942\n448#9,8:950\n144#9:960\n424#9,8:965\n448#9,8:974\n643#9,2:1017\n88#10:985\n35#10,5:986\n89#10:991\n88#10:992\n35#10,5:993\n89#10:998\n440#10,2:999\n35#10,3:1001\n39#10:1005\n442#10:1006\n1#11:1004\n351#12,9:1007\n360#12,2:1019\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n699#1:958\n699#1:961,4\n699#1:973\n699#1:982,3\n550#1:919\n550#1:920,2\n560#1:923\n560#1:924,2\n552#1:922\n682#1:940\n699#1:959\n773#1:1016\n580#1:926\n581#1:931\n580#1:927\n580#1:930\n581#1:932\n581#1:935\n582#1:937,3\n580#1:928\n581#1:933\n580#1:929\n581#1:934\n582#1:936\n682#1:941\n686#1:942,8\n687#1:950,8\n699#1:960\n699#1:965,8\n699#1:974,8\n774#1:1017,2\n729#1:985\n729#1:986,5\n729#1:991\n739#1:992\n739#1:993,5\n739#1:998\n743#1:999,2\n743#1:1001,3\n743#1:1005\n743#1:1006\n743#1:1004\n771#1:1007,9\n771#1:1019,2\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I


# instance fields
.field private A:J

.field private B:Z

.field private p:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:[Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/n0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Landroidx/compose/ui/input/pointer/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/input/pointer/d1$b<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/input/pointer/d1$b<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Landroidx/compose/ui/input/pointer/s;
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

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/input/pointer/PointerInputEventHandler;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->p:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/input/pointer/d1;->q:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Landroidx/compose/ui/input/pointer/d1;->r:[Ljava/lang/Object;

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/input/pointer/d1;->t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 6
    invoke-static {}, Landroidx/compose/ui/input/pointer/a1;->c()Landroidx/compose/ui/input/pointer/s;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->v:Landroidx/compose/ui/input/pointer/s;

    .line 7
    new-instance p1, Landroidx/compose/runtime/collection/d;

    const/16 p2, 0x10

    new-array p3, p2, [Landroidx/compose/ui/input/pointer/d1$b;

    const/4 p4, 0x0

    invoke-direct {p1, p3, p4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->w:Landroidx/compose/runtime/collection/d;

    .line 9
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->x:Ljava/lang/Object;

    .line 10
    new-instance p1, Landroidx/compose/runtime/collection/d;

    new-array p2, p2, [Landroidx/compose/ui/input/pointer/d1$b;

    invoke-direct {p1, p2, p4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 12
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    move-result-wide p1

    .line 14
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/d1;->A:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    move-object p3, v0

    .line 15
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/d1;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/n0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Exists to maintain compatibility with previous API shape"
    .end annotation

    .prologue
    .line 16
    sget-object v0, Landroidx/compose/ui/input/pointer/d1$a;->a:Landroidx/compose/ui/input/pointer/d1$a;

    .line 17
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/compose/ui/input/pointer/d1;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    .line 18
    iput-object p4, p0, Landroidx/compose/ui/input/pointer/d1;->s:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static synthetic L3()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Super property deprecated"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/ui/input/pointer/d1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/d1;->A:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic hc(Landroidx/compose/ui/input/pointer/d1;)Landroidx/compose/ui/input/pointer/s;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/input/pointer/d1;->v:Landroidx/compose/ui/input/pointer/s;

    .line 3
    return-object p0
.end method

.method public static final synthetic ic(Landroidx/compose/ui/input/pointer/d1;)Landroidx/compose/runtime/collection/d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/input/pointer/d1;->w:Landroidx/compose/runtime/collection/d;

    .line 3
    return-object p0
.end method

.method public static final synthetic jc(Landroidx/compose/ui/input/pointer/d1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/input/pointer/d1;->x:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public static final synthetic kc(Landroidx/compose/ui/input/pointer/d1;)Lkotlin/jvm/functions/Function2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/input/pointer/d1;->s:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object p0
.end method

.method private final lc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->x:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 6
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/d1;->w:Landroidx/compose/runtime/collection/d;

    .line 8
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 11
    move-result v3

    .line 12
    invoke-virtual {v1, v3, v2}, Landroidx/compose/runtime/collection/d;->b(ILandroidx/compose/runtime/collection/d;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    monitor-exit v0

    .line 16
    :try_start_1
    sget-object v0, Landroidx/compose/ui/input/pointer/d1$c;->a:[I

    .line 18
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 21
    move-result v1

    .line 22
    aget v0, v0, v1

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eq v0, v1, :cond_1

    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq v0, v2, :cond_1

    .line 30
    const/4 v2, 0x3

    .line 31
    if-ne v0, v2, :cond_0

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 38
    move-result v2

    .line 39
    sub-int/2addr v2, v1

    .line 40
    iget-object v0, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 42
    array-length v1, v0

    .line 43
    if-ge v2, v1, :cond_2

    .line 45
    :goto_0
    if-ltz v2, :cond_2

    .line 47
    aget-object v1, v0, v2

    .line 49
    check-cast v1, Landroidx/compose/ui/input/pointer/d1$b;

    .line 51
    invoke-virtual {v1, p1, p2}, Landroidx/compose/ui/input/pointer/d1$b;->W(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 54
    add-int/lit8 v2, v2, -0x1

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 61
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 64
    throw p1

    .line 65
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 67
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 69
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 72
    move-result v0

    .line 73
    const/4 v2, 0x0

    .line 74
    :goto_1
    if-ge v2, v0, :cond_2

    .line 76
    aget-object v3, v1, v2

    .line 78
    check-cast v3, Landroidx/compose/ui/input/pointer/d1$b;

    .line 80
    invoke-virtual {v3, p1, p2}, Landroidx/compose/ui/input/pointer/d1$b;->W(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 91
    return-void

    .line 92
    :goto_2
    iget-object p2, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 94
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 97
    throw p1

    .line 98
    :catchall_1
    move-exception p1

    .line 99
    monitor-exit v0

    .line 100
    throw p1
.end method

.method private final mc(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/u;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/input/pointer/d1$b<",
            "*>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->x:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 6
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/d1;->w:Landroidx/compose/runtime/collection/d;

    .line 8
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 11
    move-result v3

    .line 12
    invoke-virtual {v1, v3, v2}, Landroidx/compose/runtime/collection/d;->b(ILandroidx/compose/runtime/collection/d;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    monitor-exit v0

    .line 16
    :try_start_1
    sget-object v0, Landroidx/compose/ui/input/pointer/d1$c;->a:[I

    .line 18
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 21
    move-result p1

    .line 22
    aget p1, v0, p1

    .line 24
    const/4 v0, 0x1

    .line 25
    if-eq p1, v0, :cond_1

    .line 27
    const/4 v1, 0x2

    .line 28
    if-eq p1, v1, :cond_1

    .line 30
    const/4 v1, 0x3

    .line 31
    if-ne p1, v1, :cond_0

    .line 33
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 35
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 38
    move-result v1

    .line 39
    sub-int/2addr v1, v0

    .line 40
    iget-object p1, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 42
    array-length v0, p1

    .line 43
    if-ge v1, v0, :cond_2

    .line 45
    :goto_0
    if-ltz v1, :cond_2

    .line 47
    aget-object v0, p1, v1

    .line 49
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    add-int/lit8 v1, v1, -0x1

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_2

    .line 57
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 59
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 62
    throw p1

    .line 63
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 65
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 67
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 70
    move-result p1

    .line 71
    const/4 v1, 0x0

    .line 72
    :goto_1
    if-ge v1, p1, :cond_2

    .line 74
    aget-object v2, v0, v1

    .line 76
    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    add-int/lit8 v1, v1, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 84
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 87
    return-void

    .line 88
    :goto_2
    iget-object p2, p0, Landroidx/compose/ui/input/pointer/d1;->y:Landroidx/compose/runtime/collection/d;

    .line 90
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 93
    throw p1

    .line 94
    :catchall_1
    move-exception p1

    .line 95
    monitor-exit v0

    .line 96
    throw p1
.end method


# virtual methods
.method public D8(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/d1;->B:Z

    .line 3
    return-void
.end method

.method public J7(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/PointerInputEventHandler;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->s:Lkotlin/jvm/functions/Function2;

    .line 7
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 9
    return-void
.end method

.method public L8()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->u:Lkotlinx/coroutines/m2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/ui/input/pointer/PointerInputResetException;

    .line 7
    invoke-direct {v1}, Landroidx/compose/ui/input/pointer/PointerInputResetException;-><init>()V

    .line 10
    invoke-interface {v0, v1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->u:Lkotlinx/coroutines/m2;

    .line 16
    :cond_0
    return-void
.end method

.method public Qb()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 4
    return-void
.end method

.method public T6(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p2, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    new-instance p2, Landroidx/compose/ui/input/pointer/d1$b;

    .line 16
    invoke-direct {p2, p0, v0}, Landroidx/compose/ui/input/pointer/d1$b;-><init>(Landroidx/compose/ui/input/pointer/d1;Lkotlin/coroutines/Continuation;)V

    .line 19
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/d1;->x:Ljava/lang/Object;

    .line 21
    monitor-enter v1

    .line 22
    :try_start_0
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/d1;->w:Landroidx/compose/runtime/collection/d;

    .line 24
    invoke-virtual {v2, p2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 27
    invoke-static {p1, p2, p2}, Lkotlin/coroutines/ContinuationKt;->c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 30
    move-result-object p1

    .line 31
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 33
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    check-cast p1, Lkotlin/coroutines/SafeContinuation;

    .line 37
    invoke-virtual {p1, v2}, Lkotlin/coroutines/SafeContinuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    monitor-exit v1

    .line 41
    new-instance p1, Landroidx/compose/ui/input/pointer/d1$d;

    .line 43
    invoke-direct {p1, p2}, Landroidx/compose/ui/input/pointer/d1$d;-><init>(Landroidx/compose/ui/input/pointer/d1$b;)V

    .line 46
    invoke-interface {v0, p1}, Lkotlinx/coroutines/n;->Y(Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 55
    return-object p1

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    monitor-exit v1

    .line 58
    throw p1
.end method

.method public Ya()Lkotlin/jvm/functions/Function2;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->s:Lkotlin/jvm/functions/Function2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/input/pointer/d1$f;

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 12
    :cond_0
    return-object v0
.end method

.method public a()F
    .locals 1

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
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public ab()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 4
    return-void
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/d1;->A:J

    .line 3
    return-wide v0
.end method

.method public c()Landroidx/compose/ui/platform/l5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->c()Landroidx/compose/ui/platform/l5;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public c5(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/n0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->s:Lkotlin/jvm/functions/Function2;

    .line 6
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 6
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
    iput-wide p3, p0, Landroidx/compose/ui/input/pointer/d1;->A:J

    .line 3
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 5
    if-ne p2, p3, :cond_0

    .line 7
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->v:Landroidx/compose/ui/input/pointer/s;

    .line 9
    :cond_0
    iget-object p3, p0, Landroidx/compose/ui/input/pointer/d1;->u:Lkotlinx/coroutines/m2;

    .line 11
    const/4 p4, 0x0

    .line 12
    if-nez p3, :cond_1

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 17
    move-result-object v0

    .line 18
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 20
    new-instance v3, Landroidx/compose/ui/input/pointer/d1$e;

    .line 22
    invoke-direct {v3, p0, p4}, Landroidx/compose/ui/input/pointer/d1$e;-><init>(Landroidx/compose/ui/input/pointer/d1;Lkotlin/coroutines/Continuation;)V

    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 31
    move-result-object p3

    .line 32
    iput-object p3, p0, Landroidx/compose/ui/input/pointer/d1;->u:Lkotlinx/coroutines/m2;

    .line 34
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/input/pointer/d1;->lc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 40
    move-result-object p2

    .line 41
    move-object p3, p2

    .line 42
    check-cast p3, Ljava/util/Collection;

    .line 44
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 47
    move-result p3

    .line 48
    const/4 v0, 0x0

    .line 49
    move v1, v0

    .line 50
    :goto_0
    if-ge v1, p3, :cond_3

    .line 52
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Landroidx/compose/ui/input/pointer/f0;

    .line 58
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_2

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/4 v0, 0x1

    .line 69
    :goto_1
    if-nez v0, :cond_4

    .line 71
    goto :goto_2

    .line 72
    :cond_4
    move-object p1, p4

    .line 73
    :goto_2
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->z:Landroidx/compose/ui/input/pointer/s;

    .line 75
    return-void
.end method

.method public n0()J
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->c()Landroidx/compose/ui/platform/l5;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->l()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/d1;->A:J

    .line 15
    const/16 v4, 0x20

    .line 17
    shr-long v5, v0, v4

    .line 19
    long-to-int v5, v5

    .line 20
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v5

    .line 24
    shr-long v6, v2, v4

    .line 26
    long-to-int v6, v6

    .line 27
    int-to-float v6, v6

    .line 28
    sub-float/2addr v5, v6

    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-static {v6, v5}, Ljava/lang/Math;->max(FF)F

    .line 33
    move-result v5

    .line 34
    const/high16 v7, 0x40000000    # 2.0f

    .line 36
    div-float/2addr v5, v7

    .line 37
    const-wide v8, 0xffffffffL

    .line 42
    and-long/2addr v0, v8

    .line 43
    long-to-int v0, v0

    .line 44
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result v0

    .line 48
    and-long v1, v2, v8

    .line 50
    long-to-int v1, v1

    .line 51
    int-to-float v1, v1

    .line 52
    sub-float/2addr v0, v1

    .line 53
    invoke-static {v6, v0}, Ljava/lang/Math;->max(FF)F

    .line 56
    move-result v0

    .line 57
    div-float/2addr v0, v7

    .line 58
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 61
    move-result v1

    .line 62
    int-to-long v1, v1

    .line 63
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    move-result v0

    .line 67
    int-to-long v5, v0

    .line 68
    shl-long v0, v1, v4

    .line 70
    and-long v2, v5, v8

    .line 72
    or-long/2addr v0, v2

    .line 73
    return-wide v0
.end method

.method public final nc(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/input/pointer/PointerInputEventHandler;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->p:Ljava/lang/Object;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->p:Ljava/lang/Object;

    .line 11
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->q:Ljava/lang/Object;

    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    move v0, v1

    .line 20
    :cond_0
    iput-object p2, p0, Landroidx/compose/ui/input/pointer/d1;->q:Ljava/lang/Object;

    .line 22
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->r:[Ljava/lang/Object;

    .line 24
    if-eqz p1, :cond_1

    .line 26
    if-nez p3, :cond_1

    .line 28
    move v0, v1

    .line 29
    :cond_1
    if-nez p1, :cond_2

    .line 31
    if-eqz p3, :cond_2

    .line 33
    move v0, v1

    .line 34
    :cond_2
    if-eqz p1, :cond_3

    .line 36
    if-eqz p3, :cond_3

    .line 38
    invoke-static {p3, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_3

    .line 44
    move v0, v1

    .line 45
    :cond_3
    iput-object p3, p0, Landroidx/compose/ui/input/pointer/d1;->r:[Ljava/lang/Object;

    .line 47
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/d1;->t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    move-result-object p2

    .line 57
    if-eq p1, p2, :cond_4

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    move v1, v0

    .line 61
    :goto_0
    if-eqz v1, :cond_5

    .line 63
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 66
    :cond_5
    iput-object p4, p0, Landroidx/compose/ui/input/pointer/d1;->t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 68
    return-void
.end method

.method public q1()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d1;->t:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 3
    return-object v0
.end method

.method public r0()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/d1;->L8()V

    .line 4
    return-void
.end method

.method public s0()F
    .locals 1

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
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public s4()V
    .locals 29

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/d1;->z:Landroidx/compose/ui/input/pointer/s;

    .line 5
    if-nez v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 11
    move-result-object v2

    .line 12
    move-object v3, v2

    .line 13
    check-cast v3, Ljava/util/Collection;

    .line 15
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    move v5, v4

    .line 21
    :goto_0
    if-ge v5, v3, :cond_3

    .line 23
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v6

    .line 27
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 29
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_2

    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Ljava/util/ArrayList;

    .line 41
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 44
    move-result v3

    .line 45
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    move-object v3, v1

    .line 49
    check-cast v3, Ljava/util/Collection;

    .line 51
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 54
    move-result v3

    .line 55
    :goto_1
    if-ge v4, v3, :cond_1

    .line 57
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 63
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 66
    move-result-wide v7

    .line 67
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 70
    move-result-wide v11

    .line 71
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 74
    move-result-wide v9

    .line 75
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->A()F

    .line 78
    move-result v14

    .line 79
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 82
    move-result-wide v17

    .line 83
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 86
    move-result-wide v15

    .line 87
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 90
    move-result v19

    .line 91
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 94
    move-result v20

    .line 95
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 98
    move-result v21

    .line 99
    new-instance v6, Landroidx/compose/ui/input/pointer/f0;

    .line 101
    const/16 v27, 0x1c00

    .line 103
    const/16 v28, 0x0

    .line 105
    const/4 v13, 0x0

    .line 106
    const-wide/16 v22, 0x0

    .line 108
    const/16 v24, 0x0

    .line 110
    const-wide/16 v25, 0x0

    .line 112
    invoke-direct/range {v6 .. v28}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 115
    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 118
    add-int/lit8 v4, v4, 0x1

    .line 120
    goto :goto_1

    .line 121
    :cond_1
    new-instance v1, Landroidx/compose/ui/input/pointer/s;

    .line 123
    const/4 v3, 0x0

    .line 124
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/input/pointer/s;-><init>(Ljava/util/List;Landroidx/compose/ui/input/pointer/h;)V

    .line 127
    iput-object v1, v0, Landroidx/compose/ui/input/pointer/d1;->v:Landroidx/compose/ui/input/pointer/s;

    .line 129
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 131
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/input/pointer/d1;->lc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 134
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 136
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/input/pointer/d1;->lc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 139
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 141
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/input/pointer/d1;->lc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 144
    iput-object v3, v0, Landroidx/compose/ui/input/pointer/d1;->z:Landroidx/compose/ui/input/pointer/s;

    .line 146
    return-void

    .line 147
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 149
    goto/16 :goto_0

    .line 151
    :cond_3
    return-void
.end method

.method public xa()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/d1;->B:Z

    .line 3
    return v0
.end method
