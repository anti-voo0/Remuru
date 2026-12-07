.class public final Landroidx/paging/e2;
.super Ljava/lang/Object;
.source "PageFetcherSnapshot.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/e2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 FlowExt.kt\nandroidx/paging/FlowExtKt\n+ 5 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n471#2:688\n471#2:701\n471#2:723\n471#2:745\n471#2:767\n471#2:789\n471#2:811\n471#2:823\n471#2:845\n471#2:887\n471#2:909\n471#2:921\n471#2:933\n471#2:945\n116#3,11:689\n116#3,11:702\n116#3,11:724\n116#3,8:746\n125#3,2:755\n116#3,11:768\n116#3,11:790\n116#3,11:812\n116#3,11:824\n116#3,11:846\n116#3,11:888\n116#3,11:910\n116#3,11:922\n116#3,11:934\n116#3,11:946\n86#4:700\n33#5,10:713\n33#5,10:735\n33#5,10:757\n33#5,10:779\n33#5,10:801\n33#5,10:835\n33#5,10:857\n33#5,10:867\n33#5,10:877\n33#5,10:899\n1#6:754\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n223#1:688\n302#1:701\n313#1:723\n334#1:745\n345#1:767\n361#1:789\n380#1:811\n417#1:823\n459#1:845\n484#1:887\n507#1:909\n543#1:921\n619#1:933\n656#1:945\n223#1:689,11\n302#1:702,11\n313#1:724,11\n334#1:746,8\n334#1:755,2\n345#1:768,11\n361#1:790,11\n380#1:812,11\n417#1:824,11\n459#1:846,11\n484#1:888,11\n507#1:910,11\n543#1:922,11\n619#1:934,11\n656#1:946,11\n266#1:700\n306#1:713,10\n332#1:735,10\n338#1:757,10\n360#1:779,10\n367#1:801,10\n432#1:835,10\n465#1:857,10\n469#1:867,10\n483#1:877,10\n495#1:899,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0085\u0001\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\u0016\u0008\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u0016\u0008\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0010\u0012\u000e\u0008\u0002\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\"\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\n*\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u00020\n*\u0008\u0012\u0004\u0012\u00020\u000c0\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0004\u0008\u001f\u0010 J\'\u0010#\u001a\u0008\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010!\u001a\u0004\u0018\u00018\u0000H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008%\u0010&J \u0010)\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'H\u0082@\u00a2\u0006\u0004\u0008)\u0010*J7\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010+\u001a\u0004\u0018\u00018\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010,H\u0002\u00a2\u0006\u0004\u0008/\u00100J(\u00102\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0004\u00082\u00103J0\u00106\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00105\u001a\u000204H\u0082@\u00a2\u0006\u0004\u00086\u00107J9\u0010:\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u000c2\u0006\u00109\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u0015\u0010>\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008>\u0010?J\r\u0010@\u001a\u00020\n\u00a2\u0006\u0004\u0008@\u0010=J\u001c\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0086@\u00a2\u0006\u0004\u0008A\u0010&J\u0018\u0010B\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0004\u0008B\u0010CJ&\u0010F\u001a\u0004\u0018\u00018\u00002\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010DH\u0080@\u00a2\u0006\u0004\u0008F\u0010GR\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010KR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010M\u001a\u0004\u0008N\u0010OR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u001a\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u00106R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010XR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0018\u0010e\u001a\u00060aj\u0002`b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR \u0010j\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010g0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR \u0010n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010k8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008p\u0010qR#\u0010v\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010g0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008s\u0010S\u001a\u0004\u0008t\u0010u\u00a8\u0006w"
    }
    d2 = {
        "Landroidx/paging/e2;",
        "",
        "Key",
        "Value",
        "initialKey",
        "Landroidx/paging/w3;",
        "pagingSource",
        "Landroidx/paging/c3;",
        "config",
        "Lkotlinx/coroutines/flow/i;",
        "",
        "retryFlow",
        "",
        "initialLoadSize",
        "Landroidx/paging/w4;",
        "remoteMediatorConnection",
        "Landroidx/paging/y3;",
        "cachedInitialState",
        "Lkotlin/Function0;",
        "jumpCallback",
        "<init>",
        "(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/paging/r1;",
        "loadType",
        "Landroidx/paging/k5;",
        "viewportHint",
        "H",
        "(Landroidx/paging/r1;Landroidx/paging/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlinx/coroutines/r0;",
        "K",
        "(Lkotlinx/coroutines/r0;)V",
        "s",
        "(Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "key",
        "Landroidx/paging/w3$a;",
        "C",
        "(Landroidx/paging/r1;Ljava/lang/Object;)Landroidx/paging/w3$a;",
        "u",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/o0;",
        "generationalHint",
        "v",
        "(Landroidx/paging/r1;Landroidx/paging/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadKey",
        "Landroidx/paging/w3$b;",
        "result",
        "",
        "D",
        "(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;",
        "Landroidx/paging/g2;",
        "J",
        "(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/o1$a;",
        "error",
        "I",
        "(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "generationId",
        "presentedItemsBeyondAnchor",
        "E",
        "(Landroidx/paging/g2;Landroidx/paging/r1;II)Ljava/lang/Object;",
        "F",
        "()V",
        "G",
        "(Landroidx/paging/k5;)V",
        "r",
        "t",
        "w",
        "(Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/w3$b$c;",
        "page",
        "y",
        "(Landroidx/paging/w3$b$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Ljava/lang/Object;",
        "x",
        "()Ljava/lang/Object;",
        "b",
        "Landroidx/paging/w3;",
        "A",
        "()Landroidx/paging/w3;",
        "c",
        "Landroidx/paging/c3;",
        "d",
        "Lkotlinx/coroutines/flow/i;",
        "e",
        "f",
        "Landroidx/paging/w4;",
        "B",
        "()Landroidx/paging/w4;",
        "g",
        "Landroidx/paging/y3;",
        "h",
        "Lkotlin/jvm/functions/Function0;",
        "Landroidx/paging/r0;",
        "i",
        "Landroidx/paging/r0;",
        "hintHandler",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Landroidx/paging/internal/AtomicBoolean;",
        "j",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "pageEventChCollected",
        "Lkotlinx/coroutines/channels/p;",
        "Landroidx/paging/b2;",
        "k",
        "Lkotlinx/coroutines/channels/p;",
        "pageEventCh",
        "Landroidx/paging/g2$a;",
        "l",
        "Landroidx/paging/g2$a;",
        "stateHolder",
        "Lkotlinx/coroutines/a0;",
        "m",
        "Lkotlinx/coroutines/a0;",
        "pageEventChannelFlowJob",
        "n",
        "z",
        "()Lkotlinx/coroutines/flow/i;",
        "pageEventFlow",
        "paging-common"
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
        "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 FlowExt.kt\nandroidx/paging/FlowExtKt\n+ 5 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n471#2:688\n471#2:701\n471#2:723\n471#2:745\n471#2:767\n471#2:789\n471#2:811\n471#2:823\n471#2:845\n471#2:887\n471#2:909\n471#2:921\n471#2:933\n471#2:945\n116#3,11:689\n116#3,11:702\n116#3,11:724\n116#3,8:746\n125#3,2:755\n116#3,11:768\n116#3,11:790\n116#3,11:812\n116#3,11:824\n116#3,11:846\n116#3,11:888\n116#3,11:910\n116#3,11:922\n116#3,11:934\n116#3,11:946\n86#4:700\n33#5,10:713\n33#5,10:735\n33#5,10:757\n33#5,10:779\n33#5,10:801\n33#5,10:835\n33#5,10:857\n33#5,10:867\n33#5,10:877\n33#5,10:899\n1#6:754\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n223#1:688\n302#1:701\n313#1:723\n334#1:745\n345#1:767\n361#1:789\n380#1:811\n417#1:823\n459#1:845\n484#1:887\n507#1:909\n543#1:921\n619#1:933\n656#1:945\n223#1:689,11\n302#1:702,11\n313#1:724,11\n334#1:746,8\n334#1:755,2\n345#1:768,11\n361#1:790,11\n380#1:812,11\n417#1:824,11\n459#1:846,11\n484#1:888,11\n507#1:910,11\n543#1:922,11\n619#1:934,11\n656#1:946,11\n266#1:700\n306#1:713,10\n332#1:735,10\n338#1:757,10\n360#1:779,10\n367#1:801,10\n432#1:835,10\n465#1:857,10\n469#1:867,10\n483#1:877,10\n495#1:899,10\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TKey;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Landroidx/paging/w3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w3<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/paging/c3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:I

.field private final f:Landroidx/paging/w4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w4<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/paging/y3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/y3<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/paging/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/paging/b2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/paging/g2$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/g2$a<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Lkotlinx/coroutines/a0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/b2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/c3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlinx/coroutines/flow/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/paging/w4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/paging/y3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKey;",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;",
            "Landroidx/paging/c3;",
            "Lkotlinx/coroutines/flow/i<",
            "Lkotlin/Unit;",
            ">;I",
            "Landroidx/paging/w4<",
            "TKey;TValue;>;",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    const-string v0, "pagingSource"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "retryFlow"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jumpCallback"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    .line 4
    iput-object p3, p0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 5
    iput-object p4, p0, Landroidx/paging/e2;->d:Lkotlinx/coroutines/flow/i;

    .line 6
    iput p5, p0, Landroidx/paging/e2;->e:I

    .line 7
    iput-object p6, p0, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    .line 8
    iput-object p7, p0, Landroidx/paging/e2;->g:Landroidx/paging/y3;

    .line 9
    iput-object p8, p0, Landroidx/paging/e2;->h:Lkotlin/jvm/functions/Function0;

    .line 10
    iget p1, p3, Landroidx/paging/c3;->f:I

    const/high16 p4, -0x80000000

    if-eq p1, p4, :cond_1

    invoke-virtual {p2}, Landroidx/paging/w3;->e()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_1
    :goto_0
    new-instance p1, Landroidx/paging/r0;

    invoke-direct {p1}, Landroidx/paging/r0;-><init>()V

    iput-object p1, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 12
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/paging/e2;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, -0x2

    const/4 p2, 0x6

    const/4 p4, 0x0

    .line 13
    invoke-static {p1, p4, p4, p2, p4}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    .line 14
    new-instance p1, Landroidx/paging/g2$a;

    invoke-direct {p1, p3}, Landroidx/paging/g2$a;-><init>(Landroidx/paging/c3;)V

    iput-object p1, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    const/4 p1, 0x1

    .line 15
    invoke-static {p4, p1, p4}, Lkotlinx/coroutines/o2;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/e2;->m:Lkotlinx/coroutines/a0;

    .line 16
    new-instance p2, Landroidx/paging/e2$k;

    invoke-direct {p2, p0, p4}, Landroidx/paging/e2$k;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    invoke-static {p1, p2}, Landroidx/paging/q;->a(Lkotlinx/coroutines/m2;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    move-result-object p1

    .line 17
    new-instance p2, Landroidx/paging/e2$l;

    invoke-direct {p2, p0, p4}, Landroidx/paging/e2$l;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 18
    new-instance p3, Lkotlinx/coroutines/flow/w$e;

    invoke-direct {p3, p2, p1}, Lkotlinx/coroutines/flow/w$e;-><init>(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/flow/i;)V

    .line 19
    iput-object p3, p0, Landroidx/paging/e2;->n:Lkotlinx/coroutines/flow/i;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 11

    .prologue
    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    .line 20
    iget v1, p3, Landroidx/paging/c3;->d:I

    move v7, v1

    goto :goto_0

    :cond_0
    move/from16 v7, p5

    :goto_0
    and-int/lit8 v1, v0, 0x20

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object v8, v2

    goto :goto_1

    :cond_1
    move-object/from16 v8, p6

    :goto_1
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_2

    move-object v9, v2

    goto :goto_2

    :cond_2
    move-object/from16 v9, p7

    :goto_2
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_3

    .line 21
    new-instance v0, Landroidx/paging/d2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object v10, v0

    :goto_3
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    goto :goto_4

    :cond_3
    move-object/from16 v10, p8

    goto :goto_3

    .line 22
    :goto_4
    invoke-direct/range {v2 .. v10}, Landroidx/paging/e2;-><init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method private final C(Landroidx/paging/r1;Ljava/lang/Object;)Landroidx/paging/w3$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            "TKey;)",
            "Landroidx/paging/w3$a<",
            "TKey;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/w3$a;->c:Landroidx/paging/w3$a$b;

    .line 3
    sget-object v1, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 5
    if-ne p1, v1, :cond_0

    .line 7
    iget v1, p0, Landroidx/paging/e2;->e:I

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 12
    iget v1, v1, Landroidx/paging/c3;->a:I

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 16
    iget-boolean v2, v2, Landroidx/paging/c3;->c:Z

    .line 18
    invoke-virtual {v0, p1, p2, v1, v2}, Landroidx/paging/w3$a$b;->a(Landroidx/paging/r1;Ljava/lang/Object;IZ)Landroidx/paging/w3$a;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private final D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            "TKey;",
            "Landroidx/paging/w3$b<",
            "TKey;TValue;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "End "

    .line 3
    if-nez p3, :cond_0

    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string p1, " with loadkey "

    .line 15
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string p1, ". Load CANCELLED."

    .line 23
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    const-string p1, " with loadKey "

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const-string p1, ". Returned "

    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method

.method private final E(Landroidx/paging/g2;Landroidx/paging/r1;II)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/g2<",
            "TKey;TValue;>;",
            "Landroidx/paging/r1;",
            "II)TKey;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/paging/g2;->j(Landroidx/paging/r1;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p3, v0, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3, p2}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 16
    move-result-object p3

    .line 17
    instance-of p3, p3, Landroidx/paging/o1$a;

    .line 19
    if-eqz p3, :cond_1

    .line 21
    return-object v1

    .line 22
    :cond_1
    iget-object p3, p0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 24
    iget p3, p3, Landroidx/paging/c3;->b:I

    .line 26
    if-lt p4, p3, :cond_2

    .line 28
    return-object v1

    .line 29
    :cond_2
    sget-object p3, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 31
    if-ne p2, p3, :cond_3

    .line 33
    invoke-virtual {p1}, Landroidx/paging/g2;->n()Ljava/util/List;

    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 43
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_3
    invoke-virtual {p1}, Landroidx/paging/g2;->n()Ljava/util/List;

    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 58
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method private final F()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/e2;->r()V

    .line 4
    iget-object v0, p0, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    .line 6
    invoke-virtual {v0}, Landroidx/paging/w3;->h()V

    .line 9
    return-void
.end method

.method private final H(Landroidx/paging/r1;Landroidx/paging/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            "Landroidx/paging/k5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/e2$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    invoke-direct {p0, p3}, Landroidx/paging/e2;->u(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    .line 24
    :cond_1
    if-eqz p2, :cond_2

    .line 26
    iget-object p3, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 28
    invoke-virtual {p3, p1, p2}, Landroidx/paging/r0;->c(Landroidx/paging/r1;Landroidx/paging/k5;)V

    .line 31
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p1

    .line 34
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    const-string p2, "Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint"

    .line 38
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p1
.end method

.method private final I(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/g2<",
            "TKey;TValue;>;",
            "Landroidx/paging/r1;",
            "Landroidx/paging/o1$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p2, p3}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 22
    iget-object p2, p0, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    .line 24
    new-instance p3, Landroidx/paging/b2$c;

    .line 26
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroidx/paging/z1;->j()Landroidx/paging/q1;

    .line 33
    move-result-object p1

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-direct {p3, p1, v0}, Landroidx/paging/b2$c;-><init>(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 38
    invoke-interface {p2, p3, p4}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 44
    if-ne p1, p2, :cond_0

    .line 46
    return-object p1

    .line 47
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    return-object p1

    .line 50
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    return-object p1
.end method

.method private final J(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/g2<",
            "TKey;TValue;>;",
            "Landroidx/paging/r1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/paging/o1$b;->b:Landroidx/paging/o1$b;

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p2, v1}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 24
    iget-object p2, p0, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    .line 26
    new-instance v0, Landroidx/paging/b2$c;

    .line 28
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroidx/paging/z1;->j()Landroidx/paging/q1;

    .line 35
    move-result-object p1

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v0, p1, v1}, Landroidx/paging/b2$c;-><init>(Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 40
    invoke-interface {p2, v0, p3}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 46
    if-ne p1, p2, :cond_0

    .line 48
    return-object p1

    .line 49
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p1

    .line 52
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object p1
.end method

.method private final K(Lkotlinx/coroutines/r0;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 5
    iget v1, v1, Landroidx/paging/c3;->f:I

    .line 7
    const/high16 v2, -0x80000000

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    new-instance v7, Landroidx/paging/e2$m;

    .line 14
    invoke-direct {v7, v0, v3}, Landroidx/paging/e2$m;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 17
    const/4 v8, 0x3

    .line 18
    const/4 v9, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object/from16 v4, p1

    .line 23
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 26
    :cond_0
    new-instance v13, Landroidx/paging/e2$n;

    .line 28
    invoke-direct {v13, v0, v3}, Landroidx/paging/e2$n;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 31
    const/4 v14, 0x3

    .line 32
    const/4 v15, 0x0

    .line 33
    const/4 v11, 0x0

    .line 34
    const/4 v12, 0x0

    .line 35
    move-object/from16 v10, p1

    .line 37
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 40
    new-instance v13, Landroidx/paging/e2$o;

    .line 42
    invoke-direct {v13, v0, v3}, Landroidx/paging/e2$o;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 45
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 48
    return-void
.end method

.method public static a()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private static final b()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static final synthetic c(Landroidx/paging/e2;Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/e2;->s(Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/e2;->u(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/paging/e2;Landroidx/paging/r1;Landroidx/paging/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/e2;->v(Landroidx/paging/r1;Landroidx/paging/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/paging/e2;)Landroidx/paging/y3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->g:Landroidx/paging/y3;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/paging/e2;)Landroidx/paging/c3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/paging/e2;)Landroidx/paging/r0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/paging/e2;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->h:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/paging/e2;)Lkotlinx/coroutines/channels/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic k(Landroidx/paging/e2;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    return-object p0
.end method

.method public static final synthetic l(Landroidx/paging/e2;)Lkotlinx/coroutines/flow/i;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->d:Lkotlinx/coroutines/flow/i;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/paging/e2;)Landroidx/paging/g2$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 3
    return-object p0
.end method

.method public static final synthetic n(Landroidx/paging/e2;Landroidx/paging/r1;Landroidx/paging/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/e2;->H(Landroidx/paging/r1;Landroidx/paging/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Landroidx/paging/e2;Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/paging/e2;->I(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Landroidx/paging/e2;Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/paging/e2;->J(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Landroidx/paging/e2;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/e2;->K(Lkotlinx/coroutines/r0;)V

    .line 4
    return-void
.end method

.method private final s(Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/paging/r1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/e2$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0, p2}, Landroidx/paging/e2$b;-><init>(Lkotlin/coroutines/Continuation;Landroidx/paging/e2;Landroidx/paging/r1;)V

    .line 7
    invoke-static {p1, v0}, Landroidx/paging/n0;->h(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;

    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Landroidx/paging/e2$c;

    .line 13
    invoke-direct {v0, p2, v1}, Landroidx/paging/e2$c;-><init>(Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)V

    .line 16
    invoke-static {p1, v0}, Landroidx/paging/n0;->f(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lkotlinx/coroutines/flow/k;->W(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;

    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Landroidx/paging/e2$d;

    .line 26
    invoke-direct {v0, p0, p2}, Landroidx/paging/e2$d;-><init>(Landroidx/paging/e2;Landroidx/paging/r1;)V

    .line 29
    invoke-interface {p1, v0, p3}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 35
    if-ne p1, p2, :cond_0

    .line 37
    return-object p1

    .line 38
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p1
.end method

.method private final u(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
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
    instance-of v0, p1, Landroidx/paging/e2$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/paging/e2$g;

    .line 8
    iget v1, v0, Landroidx/paging/e2$g;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/e2$g;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/e2$g;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/paging/e2$g;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/paging/e2$g;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/e2$g;->f:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const-string v5, "message"

    .line 35
    const/4 v6, 0x0

    .line 36
    packed-switch v2, :pswitch_data_0

    .line 39
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    throw p1

    .line 47
    :pswitch_0
    iget-object v0, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 49
    check-cast v0, Lkotlinx/coroutines/sync/a;

    .line 51
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    goto/16 :goto_e

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto/16 :goto_f

    .line 59
    :pswitch_1
    iget-object v2, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 61
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 63
    iget-object v3, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 65
    check-cast v3, Landroidx/paging/g2$a;

    .line 67
    iget-object v4, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 69
    check-cast v4, Landroidx/paging/w3$b;

    .line 71
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 74
    goto/16 :goto_c

    .line 76
    :pswitch_2
    iget-object v1, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 78
    check-cast v1, Lkotlinx/coroutines/sync/a;

    .line 80
    iget-object v2, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 82
    check-cast v2, Landroidx/paging/g2$a;

    .line 84
    iget-object v0, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 86
    check-cast v0, Landroidx/paging/w3$b;

    .line 88
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 91
    goto/16 :goto_a

    .line 93
    :pswitch_3
    iget-object v2, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 95
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 97
    iget-object v3, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 99
    check-cast v3, Landroidx/paging/w3$b;

    .line 101
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    goto/16 :goto_7

    .line 106
    :catchall_1
    move-exception p1

    .line 107
    goto/16 :goto_8

    .line 109
    :pswitch_4
    iget-object v2, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 111
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 113
    iget-object v3, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 115
    check-cast v3, Landroidx/paging/g2$a;

    .line 117
    iget-object v4, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 119
    check-cast v4, Landroidx/paging/w3$b;

    .line 121
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 124
    goto/16 :goto_6

    .line 126
    :pswitch_5
    iget-object v2, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 128
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 130
    iget-object v7, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 132
    check-cast v7, Landroidx/paging/g2$a;

    .line 134
    iget-object v8, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 136
    check-cast v8, Landroidx/paging/w3$b;

    .line 138
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 141
    goto/16 :goto_4

    .line 143
    :pswitch_6
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 146
    goto/16 :goto_3

    .line 148
    :pswitch_7
    iget-object v2, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 150
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 152
    :try_start_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 155
    goto :goto_2

    .line 156
    :catchall_2
    move-exception p1

    .line 157
    goto/16 :goto_11

    .line 159
    :pswitch_8
    iget-object v2, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 161
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 163
    iget-object v7, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 165
    check-cast v7, Landroidx/paging/g2$a;

    .line 167
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 170
    goto :goto_1

    .line 171
    :pswitch_9
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 174
    iget-object v7, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 176
    invoke-static {v7}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 179
    move-result-object p1

    .line 180
    iput-object v7, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 182
    iput-object p1, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 184
    const/4 v2, 0x1

    .line 185
    iput v2, v0, Landroidx/paging/e2$g;->f:I

    .line 187
    invoke-interface {p1, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    move-result-object v2

    .line 191
    if-ne v2, v1, :cond_1

    .line 193
    goto/16 :goto_d

    .line 195
    :cond_1
    move-object v2, p1

    .line 196
    :goto_1
    :try_start_3
    invoke-static {v7}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 199
    move-result-object p1

    .line 200
    sget-object v7, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 202
    iput-object v2, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 204
    iput-object v6, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 206
    iput v4, v0, Landroidx/paging/e2$g;->f:I

    .line 208
    invoke-direct {p0, p1, v7, v0}, Landroidx/paging/e2;->J(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    move-result-object p1

    .line 212
    if-ne p1, v1, :cond_2

    .line 214
    goto/16 :goto_d

    .line 216
    :cond_2
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 218
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 221
    sget-object p1, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 223
    iget-object v2, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 225
    invoke-direct {p0, p1, v2}, Landroidx/paging/e2;->C(Landroidx/paging/r1;Ljava/lang/Object;)Landroidx/paging/w3$a;

    .line 228
    move-result-object p1

    .line 229
    sget-object v2, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 231
    invoke-virtual {v2, v3}, Landroidx/paging/t3;->a(I)Z

    .line 234
    move-result v2

    .line 235
    if-eqz v2, :cond_3

    .line 237
    new-instance v2, Ljava/lang/StringBuilder;

    .line 239
    const-string v7, "Start REFRESH with loadKey "

    .line 241
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    iget-object v7, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 246
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 249
    const-string v7, " on "

    .line 251
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    iget-object v7, p0, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    .line 256
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 259
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    move-result-object v2

    .line 263
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    :cond_3
    iget-object v2, p0, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    .line 268
    iput-object v6, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 270
    iput v3, v0, Landroidx/paging/e2$g;->f:I

    .line 272
    invoke-virtual {v2, p1, v0}, Landroidx/paging/w3;->j(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 275
    move-result-object p1

    .line 276
    if-ne p1, v1, :cond_4

    .line 278
    goto/16 :goto_d

    .line 280
    :cond_4
    :goto_3
    check-cast p1, Landroidx/paging/w3$b;

    .line 282
    instance-of v2, p1, Landroidx/paging/w3$b$c;

    .line 284
    if-eqz v2, :cond_10

    .line 286
    iget-object v7, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 288
    invoke-static {v7}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 291
    move-result-object v2

    .line 292
    iput-object p1, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 294
    iput-object v7, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 296
    iput-object v2, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 298
    const/4 v8, 0x4

    .line 299
    iput v8, v0, Landroidx/paging/e2$g;->f:I

    .line 301
    invoke-interface {v2, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 304
    move-result-object v8

    .line 305
    if-ne v8, v1, :cond_5

    .line 307
    goto/16 :goto_d

    .line 309
    :cond_5
    move-object v8, p1

    .line 310
    :goto_4
    :try_start_4
    invoke-static {v7}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 313
    move-result-object p1

    .line 314
    sget-object v7, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 316
    move-object v9, v8

    .line 317
    check-cast v9, Landroidx/paging/w3$b$c;

    .line 319
    iget-object v10, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 321
    const/4 v11, 0x0

    .line 322
    invoke-virtual {p1, v11, v7, v9, v10}, Landroidx/paging/g2;->s(ILandroidx/paging/r1;Landroidx/paging/w3$b$c;Ljava/lang/Object;)Z

    .line 325
    move-result v9

    .line 326
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 329
    move-result-object v10

    .line 330
    sget-object v11, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 332
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 338
    move-result-object v11

    .line 339
    invoke-virtual {v10, v7, v11}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 342
    move-object v10, v8

    .line 343
    check-cast v10, Landroidx/paging/w3$b$c;

    .line 345
    invoke-virtual {v10}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    .line 348
    move-result-object v10

    .line 349
    if-nez v10, :cond_6

    .line 351
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 354
    move-result-object v10

    .line 355
    sget-object v11, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 357
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    .line 360
    move-result-object v12

    .line 361
    invoke-virtual {v10, v11, v12}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 364
    goto :goto_5

    .line 365
    :catchall_3
    move-exception p1

    .line 366
    goto/16 :goto_b

    .line 368
    :cond_6
    :goto_5
    move-object v10, v8

    .line 369
    check-cast v10, Landroidx/paging/w3$b$c;

    .line 371
    invoke-virtual {v10}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    .line 374
    move-result-object v10

    .line 375
    if-nez v10, :cond_7

    .line 377
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 380
    move-result-object p1

    .line 381
    sget-object v10, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 383
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    .line 386
    move-result-object v11

    .line 387
    invoke-virtual {p1, v10, v11}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 390
    :cond_7
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 393
    if-eqz v9, :cond_b

    .line 395
    sget-object p1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 397
    invoke-virtual {p1, v3}, Landroidx/paging/t3;->a(I)Z

    .line 400
    move-result p1

    .line 401
    if-eqz p1, :cond_8

    .line 403
    iget-object p1, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 405
    invoke-direct {p0, v7, p1, v8}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    .line 408
    move-result-object p1

    .line 409
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 412
    :cond_8
    iget-object v3, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 414
    invoke-static {v3}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 417
    move-result-object p1

    .line 418
    iput-object v8, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 420
    iput-object v3, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 422
    iput-object p1, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 424
    const/4 v2, 0x5

    .line 425
    iput v2, v0, Landroidx/paging/e2$g;->f:I

    .line 427
    invoke-interface {p1, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 430
    move-result-object v2

    .line 431
    if-ne v2, v1, :cond_9

    .line 433
    goto/16 :goto_d

    .line 435
    :cond_9
    move-object v2, p1

    .line 436
    move-object v4, v8

    .line 437
    :goto_6
    :try_start_5
    invoke-static {v3}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 440
    move-result-object p1

    .line 441
    iget-object v3, p0, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    .line 443
    move-object v5, v4

    .line 444
    check-cast v5, Landroidx/paging/w3$b$c;

    .line 446
    sget-object v7, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 448
    invoke-virtual {p1, v5, v7}, Landroidx/paging/g2;->v(Landroidx/paging/w3$b$c;Landroidx/paging/r1;)Landroidx/paging/b2;

    .line 451
    move-result-object p1

    .line 452
    iput-object v4, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 454
    iput-object v2, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 456
    iput-object v6, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 458
    const/4 v5, 0x6

    .line 459
    iput v5, v0, Landroidx/paging/e2$g;->f:I

    .line 461
    invoke-interface {v3, p1, v0}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 464
    move-result-object p1

    .line 465
    if-ne p1, v1, :cond_a

    .line 467
    goto/16 :goto_d

    .line 469
    :cond_a
    move-object v3, v4

    .line 470
    :goto_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 472
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 475
    goto :goto_9

    .line 476
    :goto_8
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 479
    throw p1

    .line 480
    :cond_b
    sget-object p1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 482
    invoke-virtual {p1, v4}, Landroidx/paging/t3;->a(I)Z

    .line 485
    move-result p1

    .line 486
    if-eqz p1, :cond_c

    .line 488
    iget-object p1, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 490
    invoke-direct {p0, v7, p1, v6}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    .line 493
    move-result-object p1

    .line 494
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 497
    :cond_c
    move-object v3, v8

    .line 498
    :goto_9
    iget-object p1, p0, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    .line 500
    if-eqz p1, :cond_16

    .line 502
    move-object p1, v3

    .line 503
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 505
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    .line 508
    move-result-object v2

    .line 509
    if-eqz v2, :cond_d

    .line 511
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    .line 514
    move-result-object p1

    .line 515
    if-nez p1, :cond_16

    .line 517
    :cond_d
    iget-object v2, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 519
    invoke-static {v2}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 522
    move-result-object p1

    .line 523
    iput-object v3, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 525
    iput-object v2, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 527
    iput-object p1, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 529
    const/4 v4, 0x7

    .line 530
    iput v4, v0, Landroidx/paging/e2$g;->f:I

    .line 532
    invoke-interface {p1, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 535
    move-result-object v0

    .line 536
    if-ne v0, v1, :cond_e

    .line 538
    goto/16 :goto_d

    .line 540
    :cond_e
    move-object v1, p1

    .line 541
    move-object v0, v3

    .line 542
    :goto_a
    :try_start_6
    invoke-static {v2}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 545
    move-result-object p1

    .line 546
    iget-object v2, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 548
    invoke-virtual {v2}, Landroidx/paging/r0;->e()Landroidx/paging/k5$a;

    .line 551
    move-result-object v2

    .line 552
    invoke-virtual {p1, v2}, Landroidx/paging/g2;->g(Landroidx/paging/k5$a;)Landroidx/paging/y3;

    .line 555
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 556
    invoke-interface {v1, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 559
    check-cast v0, Landroidx/paging/w3$b$c;

    .line 561
    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    .line 564
    move-result-object v1

    .line 565
    if-nez v1, :cond_f

    .line 567
    iget-object v1, p0, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    .line 569
    sget-object v2, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 571
    invoke-interface {v1, v2, p1}, Landroidx/paging/w4;->e(Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 574
    :cond_f
    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    .line 577
    move-result-object v0

    .line 578
    if-nez v0, :cond_16

    .line 580
    iget-object v0, p0, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    .line 582
    sget-object v1, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 584
    invoke-interface {v0, v1, p1}, Landroidx/paging/w4;->e(Landroidx/paging/r1;Landroidx/paging/y3;)V

    .line 587
    goto/16 :goto_10

    .line 589
    :catchall_4
    move-exception p1

    .line 590
    invoke-interface {v1, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 593
    throw p1

    .line 594
    :goto_b
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 597
    throw p1

    .line 598
    :cond_10
    instance-of v2, p1, Landroidx/paging/w3$b$a;

    .line 600
    if-eqz v2, :cond_14

    .line 602
    sget-object v2, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 604
    invoke-virtual {v2, v4}, Landroidx/paging/t3;->a(I)Z

    .line 607
    move-result v2

    .line 608
    if-eqz v2, :cond_11

    .line 610
    sget-object v2, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 612
    iget-object v3, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 614
    invoke-direct {p0, v2, v3, p1}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    .line 617
    move-result-object v2

    .line 618
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 621
    :cond_11
    iget-object v3, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 623
    invoke-static {v3}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 626
    move-result-object v2

    .line 627
    iput-object p1, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 629
    iput-object v3, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 631
    iput-object v2, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 633
    const/16 v4, 0x8

    .line 635
    iput v4, v0, Landroidx/paging/e2$g;->f:I

    .line 637
    invoke-interface {v2, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 640
    move-result-object v4

    .line 641
    if-ne v4, v1, :cond_12

    .line 643
    goto :goto_d

    .line 644
    :cond_12
    move-object v4, p1

    .line 645
    :goto_c
    :try_start_7
    invoke-static {v3}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 648
    move-result-object p1

    .line 649
    new-instance v3, Landroidx/paging/o1$a;

    .line 651
    check-cast v4, Landroidx/paging/w3$b$a;

    .line 653
    invoke-virtual {v4}, Landroidx/paging/w3$b$a;->i()Ljava/lang/Throwable;

    .line 656
    move-result-object v4

    .line 657
    invoke-direct {v3, v4}, Landroidx/paging/o1$a;-><init>(Ljava/lang/Throwable;)V

    .line 660
    sget-object v4, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 662
    iput-object v2, v0, Landroidx/paging/e2$g;->a:Ljava/lang/Object;

    .line 664
    iput-object v6, v0, Landroidx/paging/e2$g;->b:Ljava/lang/Object;

    .line 666
    iput-object v6, v0, Landroidx/paging/e2$g;->c:Ljava/lang/Object;

    .line 668
    const/16 v5, 0x9

    .line 670
    iput v5, v0, Landroidx/paging/e2$g;->f:I

    .line 672
    invoke-direct {p0, p1, v4, v3, v0}, Landroidx/paging/e2;->I(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 675
    move-result-object p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 676
    if-ne p1, v1, :cond_13

    .line 678
    :goto_d
    return-object v1

    .line 679
    :cond_13
    move-object v0, v2

    .line 680
    :goto_e
    :try_start_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 682
    invoke-interface {v0, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 685
    return-object p1

    .line 686
    :catchall_5
    move-exception p1

    .line 687
    move-object v0, v2

    .line 688
    :goto_f
    invoke-interface {v0, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 691
    throw p1

    .line 692
    :cond_14
    instance-of v0, p1, Landroidx/paging/w3$b$b;

    .line 694
    if-eqz v0, :cond_17

    .line 696
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 698
    invoke-virtual {v0, v4}, Landroidx/paging/t3;->a(I)Z

    .line 701
    move-result v0

    .line 702
    if-eqz v0, :cond_15

    .line 704
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 706
    iget-object v1, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 708
    invoke-direct {p0, v0, v1, p1}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    .line 711
    move-result-object p1

    .line 712
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 715
    :cond_15
    invoke-direct {p0}, Landroidx/paging/e2;->F()V

    .line 718
    :cond_16
    :goto_10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 720
    return-object p1

    .line 721
    :cond_17
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 723
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 726
    throw p1

    .line 727
    :goto_11
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 730
    throw p1

    .line 36
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final v(Landroidx/paging/r1;Landroidx/paging/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r1;",
            "Landroidx/paging/o0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    instance-of v3, v2, Landroidx/paging/e2$h;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Landroidx/paging/e2$h;

    iget v4, v3, Landroidx/paging/e2$h;->o:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Landroidx/paging/e2$h;->o:I

    goto :goto_0

    :cond_0
    new-instance v3, Landroidx/paging/e2$h;

    invoke-direct {v3, v1, v2}, Landroidx/paging/e2$h;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v2, v3, Landroidx/paging/e2$h;->m:Ljava/lang/Object;

    .line 1
    sget-object v4, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 2
    iget v5, v3, Landroidx/paging/e2$h;->o:I

    const-string v7, "Use doInitialLoad for LoadType == REFRESH"

    const-string v9, "message"

    packed-switch v5, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget v0, v3, Landroidx/paging/e2$h;->l:I

    iget v5, v3, Landroidx/paging/e2$h;->k:I

    iget-object v13, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v13, Lkotlinx/coroutines/sync/a;

    iget-object v14, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v14, Landroidx/paging/g2$a;

    iget-object v15, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v15, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v8, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v10, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/o0;

    iget-object v12, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object/from16 v17, v7

    goto/16 :goto_1b

    :pswitch_1
    iget-object v0, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lkotlinx/coroutines/sync/a;

    iget-object v0, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/paging/w3$b;

    iget-object v8, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/w3$a;

    iget-object v10, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v11, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v12, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v12, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v13, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v13, Landroidx/paging/o0;

    iget-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v14, Landroidx/paging/r1;

    :try_start_0
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v17, v12

    move-object v12, v11

    move-object v11, v13

    move-object/from16 v13, v17

    move-object/from16 v17, v7

    goto/16 :goto_18

    :catchall_0
    move-exception v0

    :goto_1
    const/4 v6, 0x0

    goto/16 :goto_1d

    :pswitch_2
    iget-object v0, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/paging/g2;

    iget-object v5, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    check-cast v5, Lkotlinx/coroutines/sync/a;

    iget-object v8, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/w3$b;

    iget-object v10, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v10, Landroidx/paging/w3$a;

    iget-object v11, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v12, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v12, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v13, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v13, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v14, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v14, Landroidx/paging/o0;

    iget-object v15, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v15, Landroidx/paging/r1;

    :try_start_1
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v17, v7

    goto/16 :goto_14

    :pswitch_3
    iget-object v0, v3, Landroidx/paging/e2$h;->j:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/a;

    iget-object v5, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/g2$a;

    iget-object v8, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/r1;

    iget-object v10, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v10, Landroidx/paging/w3$b;

    iget-object v11, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/w3$a;

    iget-object v12, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v12, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v13, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v13, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v14, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v14, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v15, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v15, Landroidx/paging/o0;

    iget-object v6, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v6, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object/from16 v17, v15

    move-object v15, v6

    move-object v6, v10

    move-object v10, v11

    move-object v11, v12

    move-object v12, v13

    move-object v13, v14

    move-object/from16 v14, v17

    move-object/from16 v17, v7

    move-object v7, v0

    goto/16 :goto_13

    :pswitch_4
    iget-object v0, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/paging/g2;

    iget-object v4, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/a;

    iget-object v5, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/o0;

    iget-object v3, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v3, Landroidx/paging/r1;

    :try_start_2
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_21

    :catchall_1
    move-exception v0

    :goto_2
    const/4 v6, 0x0

    goto/16 :goto_22

    :pswitch_5
    iget-object v0, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/a;

    iget-object v5, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/g2$a;

    iget-object v6, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v6, Landroidx/paging/w3$b;

    iget-object v7, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v7, Landroidx/paging/o0;

    iget-object v8, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v2, v0

    move-object v0, v3

    move-object v13, v7

    move-object v3, v8

    goto/16 :goto_1f

    :pswitch_6
    iget-object v0, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/a;

    iget-object v5, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/g2$a;

    iget-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v6, Landroidx/paging/w3$b;

    iget-object v8, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/w3$a;

    iget-object v10, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v11, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v12, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v12, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v13, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v13, Landroidx/paging/o0;

    iget-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v14, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    :cond_1
    move-object v2, v0

    goto/16 :goto_f

    :pswitch_7
    iget-object v0, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/paging/w3$a;

    iget-object v5, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/internal/Ref$BooleanRef;

    iget-object v6, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v8, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v8, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v10, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v10, Landroidx/paging/o0;

    iget-object v11, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v12, v8

    move-object v13, v10

    move-object v14, v11

    move-object v8, v0

    move-object v10, v5

    move-object v11, v6

    goto/16 :goto_d

    :pswitch_8
    iget-object v0, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v5, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iget-object v6, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v6, Lkotlinx/coroutines/sync/a;

    iget-object v8, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v10, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/o0;

    iget-object v12, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/r1;

    :try_start_3
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto/16 :goto_9

    :catchall_2
    move-exception v0

    :goto_3
    const/4 v10, 0x0

    goto/16 :goto_24

    :pswitch_9
    iget-object v0, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v5, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    check-cast v5, Lkotlinx/coroutines/sync/a;

    iget-object v6, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v6, Landroidx/paging/g2$a;

    iget-object v8, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object v10, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v10, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v11, Landroidx/paging/o0;

    iget-object v12, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v12, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    goto/16 :goto_8

    :pswitch_a
    iget-object v0, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/a;

    iget-object v5, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    check-cast v5, Landroidx/paging/g2$a;

    iget-object v6, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/internal/Ref$IntRef;

    iget-object v8, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    check-cast v8, Landroidx/paging/o0;

    iget-object v10, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    check-cast v10, Landroidx/paging/r1;

    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    move-object v2, v0

    move-object v0, v10

    goto :goto_4

    :pswitch_b
    invoke-static {v2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 3
    sget-object v2, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    if-eq v0, v2, :cond_2d

    .line 4
    new-instance v6, Lkotlin/jvm/internal/Ref$IntRef;

    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 5
    iget-object v5, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 6
    invoke-static {v5}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v2

    .line 7
    iput-object v0, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    move-object/from16 v8, p2

    iput-object v8, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v2, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    const/4 v10, 0x1

    iput v10, v3, Landroidx/paging/e2$h;->o:I

    const/4 v10, 0x0

    invoke-interface {v2, v10, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v4, :cond_2

    goto/16 :goto_20

    .line 8
    :cond_2
    :goto_4
    :try_start_4
    invoke-static {v5}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v5

    .line 9
    sget-object v10, Landroidx/paging/e2$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    aget v10, v10, v11

    const/4 v11, 0x1

    if-eq v10, v11, :cond_2c

    const/4 v12, 0x2

    if-eq v10, v12, :cond_5

    const/4 v12, 0x3

    if-ne v10, v12, :cond_4

    .line 10
    invoke-virtual {v5}, Landroidx/paging/g2;->l()I

    move-result v10

    invoke-virtual {v8}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v12

    invoke-virtual {v12}, Landroidx/paging/k5;->b()I

    move-result v12

    add-int/2addr v10, v12

    add-int/2addr v10, v11

    if-gez v10, :cond_3

    .line 11
    iget v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    iget-object v12, v1, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    iget v12, v12, Landroidx/paging/c3;->a:I

    neg-int v10, v10

    mul-int/2addr v12, v10

    add-int/2addr v12, v11

    iput v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    const/4 v10, 0x0

    goto :goto_5

    :catchall_3
    move-exception v0

    const/4 v6, 0x0

    goto/16 :goto_25

    .line 12
    :cond_3
    :goto_5
    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v11

    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v11

    if-gt v10, v11, :cond_7

    .line 13
    :goto_6
    iget v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroidx/paging/w3$b$c;

    invoke-virtual {v13}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v13

    add-int/2addr v12, v13

    iput v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    if-eq v10, v11, :cond_7

    add-int/lit8 v10, v10, 0x1

    goto :goto_6

    .line 14
    :cond_4
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    .line 15
    :cond_5
    invoke-virtual {v5}, Landroidx/paging/g2;->l()I

    move-result v10

    invoke-virtual {v8}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v11

    invoke-virtual {v11}, Landroidx/paging/k5;->a()I

    move-result v11

    add-int/2addr v10, v11

    const/16 v16, 0x1

    add-int/lit8 v10, v10, -0x1

    .line 16
    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v11

    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v11

    if-le v10, v11, :cond_6

    .line 17
    iget v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    iget-object v12, v1, Landroidx/paging/e2;->c:Landroidx/paging/c3;

    iget v12, v12, Landroidx/paging/c3;->a:I

    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v13

    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v13

    invoke-static {v10, v13, v12, v11}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    move-result v10

    iput v10, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 18
    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v10

    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v10

    :cond_6
    if-ltz v10, :cond_7

    const/4 v11, 0x0

    .line 19
    :goto_7
    iget v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    invoke-virtual {v5}, Landroidx/paging/g2;->n()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroidx/paging/w3$b$c;

    invoke-virtual {v13}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v13

    add-int/2addr v12, v13

    iput v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    if-eq v11, v10, :cond_7

    add-int/lit8 v11, v11, 0x1

    goto :goto_7

    .line 20
    :cond_7
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    const/4 v10, 0x0

    .line 21
    invoke-interface {v2, v10}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 22
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 23
    iget-object v5, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 24
    invoke-static {v5}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v10

    .line 25
    iput-object v0, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v2, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v2, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    const/4 v12, 0x2

    iput v12, v3, Landroidx/paging/e2$h;->o:I

    const/4 v11, 0x0

    invoke-interface {v10, v11, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v4, :cond_8

    goto/16 :goto_20

    :cond_8
    move-object v11, v6

    move-object v6, v5

    move-object v5, v10

    move-object v10, v11

    move-object v12, v0

    move-object v0, v2

    move-object v11, v8

    move-object v8, v0

    .line 26
    :goto_8
    :try_start_5
    invoke-static {v6}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v2

    .line 27
    invoke-virtual {v11}, Landroidx/paging/o0;->e()I

    move-result v6

    .line 28
    invoke-virtual {v11}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v13

    invoke-virtual {v13, v12}, Landroidx/paging/k5;->e(Landroidx/paging/r1;)I

    move-result v13

    iget v14, v10, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    add-int/2addr v13, v14

    .line 29
    invoke-direct {v1, v2, v12, v6, v13}, Landroidx/paging/e2;->E(Landroidx/paging/g2;Landroidx/paging/r1;II)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_a

    .line 30
    iput-object v12, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    const/4 v13, 0x3

    iput v13, v3, Landroidx/paging/e2$h;->o:I

    invoke-direct {v1, v2, v12, v3}, Landroidx/paging/e2;->J(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    if-ne v2, v4, :cond_9

    goto/16 :goto_20

    :cond_9
    move-object/from16 v18, v6

    move-object v6, v5

    move-object/from16 v5, v18

    :goto_9
    move-object v2, v5

    move-object v5, v6

    :goto_a
    const/4 v6, 0x0

    goto :goto_b

    :catchall_4
    move-exception v0

    move-object v6, v5

    goto/16 :goto_3

    :cond_a
    const/4 v2, 0x0

    goto :goto_a

    .line 31
    :goto_b
    invoke-interface {v5, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 32
    iput-object v2, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 33
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 34
    :goto_c
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    if-eqz v2, :cond_2b

    .line 35
    invoke-direct {v1, v12, v2}, Landroidx/paging/e2;->C(Landroidx/paging/r1;Ljava/lang/Object;)Landroidx/paging/w3$a;

    move-result-object v2

    .line 36
    sget-object v5, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    const/4 v13, 0x3

    .line 37
    invoke-virtual {v5, v13}, Landroidx/paging/t3;->a(I)Z

    move-result v5

    if-eqz v5, :cond_b

    .line 38
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Start "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, " with loadKey "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, " on "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v1, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 39
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    :cond_b
    iget-object v5, v1, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    iput-object v12, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v2, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    const/4 v6, 0x0

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    const/4 v6, 0x4

    iput v6, v3, Landroidx/paging/e2$h;->o:I

    invoke-virtual {v5, v2, v3}, Landroidx/paging/w3;->j(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_c

    goto/16 :goto_20

    :cond_c
    move-object v13, v11

    move-object v14, v12

    move-object v11, v8

    move-object v12, v10

    move-object v10, v0

    move-object v8, v2

    move-object v2, v5

    .line 41
    :goto_d
    move-object v6, v2

    check-cast v6, Landroidx/paging/w3$b;

    .line 42
    instance-of v0, v6, Landroidx/paging/w3$b$c;

    if-eqz v0, :cond_24

    .line 43
    sget-object v0, Landroidx/paging/e2$a;->a:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v0, v0, v2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_e

    const/4 v2, 0x3

    if-ne v0, v2, :cond_d

    .line 44
    move-object v0, v6

    check-cast v0, Landroidx/paging/w3$b$c;

    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    move-result-object v0

    goto :goto_e

    .line 45
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 46
    :cond_e
    move-object v0, v6

    check-cast v0, Landroidx/paging/w3$b$c;

    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    move-result-object v0

    .line 47
    :goto_e
    iget-object v2, v1, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    .line 48
    iget-object v5, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 49
    invoke-static {v5}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v0

    .line 50
    iput-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v12, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    const/4 v2, 0x5

    iput v2, v3, Landroidx/paging/e2$h;->o:I

    const/4 v2, 0x0

    invoke-interface {v0, v2, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v4, :cond_1

    goto/16 :goto_20

    .line 51
    :goto_f
    :try_start_6
    invoke-static {v5}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v0

    .line 52
    invoke-virtual {v13}, Landroidx/paging/o0;->e()I

    move-result v5

    move-object v15, v6

    check-cast v15, Landroidx/paging/w3$b$c;

    move-object/from16 v17, v7

    iget-object v7, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-virtual {v0, v5, v14, v15, v7}, Landroidx/paging/g2;->s(ILandroidx/paging/r1;Landroidx/paging/w3$b$c;Ljava/lang/Object;)Z

    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    const/4 v5, 0x0

    .line 53
    invoke-interface {v2, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    if-nez v0, :cond_f

    .line 54
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    const/4 v12, 0x2

    .line 55
    invoke-virtual {v0, v12}, Landroidx/paging/t3;->a(I)Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 56
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-direct {v1, v14, v0, v5}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    move-result-object v0

    .line 57
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto/16 :goto_23

    .line 58
    :cond_f
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    const/4 v2, 0x3

    .line 59
    invoke-virtual {v0, v2}, Landroidx/paging/t3;->a(I)Z

    move-result v0

    if-eqz v0, :cond_10

    .line 60
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-direct {v1, v14, v0, v6}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    move-result-object v0

    .line 61
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    :cond_10
    iget v0, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    move-object v5, v6

    check-cast v5, Landroidx/paging/w3$b$c;

    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    add-int/2addr v7, v0

    iput v7, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 63
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    if-ne v14, v0, :cond_12

    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_11

    goto :goto_11

    :cond_11
    :goto_10
    const/4 v5, 0x1

    goto :goto_12

    .line 64
    :cond_12
    :goto_11
    sget-object v7, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    if-ne v14, v7, :cond_13

    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_13

    goto :goto_10

    .line 65
    :goto_12
    iput-boolean v5, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 66
    :cond_13
    sget-object v5, Landroidx/paging/e2$a;->a:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v5, v5, v7

    const/4 v7, 0x2

    if-ne v5, v7, :cond_14

    .line 67
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 68
    :cond_14
    iget-object v5, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 69
    invoke-static {v5}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v7

    .line 70
    iput-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v12, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    iput-object v7, v3, Landroidx/paging/e2$h;->j:Ljava/lang/Object;

    const/16 v15, 0x8

    iput v15, v3, Landroidx/paging/e2$h;->o:I

    const/4 v15, 0x0

    invoke-interface {v7, v15, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_15

    goto/16 :goto_20

    :cond_15
    move-object v15, v14

    move-object v14, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v8

    move-object v8, v0

    .line 71
    :goto_13
    :try_start_7
    invoke-static {v5}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v0

    .line 72
    invoke-virtual {v14}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v2

    invoke-virtual {v0, v8, v2}, Landroidx/paging/g2;->i(Landroidx/paging/r1;Landroidx/paging/k5;)Landroidx/paging/b2$a;

    move-result-object v2

    if-eqz v2, :cond_17

    .line 73
    invoke-virtual {v0, v2}, Landroidx/paging/g2;->h(Landroidx/paging/b2$a;)V

    .line 74
    iget-object v5, v1, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    iput-object v15, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v14, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v12, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    iput-object v7, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v3, Landroidx/paging/e2$h;->j:Ljava/lang/Object;

    const/16 v8, 0x9

    iput v8, v3, Landroidx/paging/e2$h;->o:I

    invoke-interface {v5, v2, v3}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    if-ne v2, v4, :cond_16

    goto/16 :goto_20

    :cond_16
    move-object v8, v6

    move-object v5, v7

    .line 75
    :goto_14
    :try_start_8
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object v6, v8

    :goto_15
    move-object v8, v10

    goto :goto_16

    :catchall_5
    move-exception v0

    move-object v5, v7

    goto/16 :goto_1

    :cond_17
    move-object v5, v7

    goto :goto_15

    .line 76
    :goto_16
    invoke-virtual {v14}, Landroidx/paging/o0;->e()I

    move-result v2

    .line 77
    invoke-virtual {v14}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v7

    invoke-virtual {v7, v15}, Landroidx/paging/k5;->e(Landroidx/paging/r1;)I

    move-result v7

    iget v10, v13, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    add-int/2addr v7, v10

    .line 78
    invoke-direct {v1, v0, v15, v2, v7}, Landroidx/paging/e2;->E(Landroidx/paging/g2;Landroidx/paging/r1;II)Ljava/lang/Object;

    move-result-object v2

    .line 79
    iput-object v2, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    if-nez v2, :cond_19

    .line 80
    invoke-virtual {v0}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    move-result-object v2

    invoke-virtual {v2, v15}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    move-result-object v2

    instance-of v2, v2, Landroidx/paging/o1$a;

    if-nez v2, :cond_19

    .line 81
    invoke-virtual {v0}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    move-result-object v2

    .line 82
    iget-boolean v7, v11, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    if-eqz v7, :cond_18

    sget-object v7, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Landroidx/paging/o1$c;->b()Landroidx/paging/o1$c;

    move-result-object v7

    goto :goto_17

    .line 84
    :cond_18
    sget-object v7, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    move-result-object v7

    .line 86
    :goto_17
    invoke-virtual {v2, v15, v7}, Landroidx/paging/z1;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 87
    :cond_19
    move-object v2, v6

    check-cast v2, Landroidx/paging/w3$b$c;

    invoke-virtual {v0, v2, v15}, Landroidx/paging/g2;->v(Landroidx/paging/w3$b$c;Landroidx/paging/r1;)Landroidx/paging/b2;

    move-result-object v0

    .line 88
    iget-object v2, v1, Landroidx/paging/e2;->k:Lkotlinx/coroutines/channels/p;

    iput-object v15, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v14, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v12, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v8, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    const/4 v10, 0x0

    iput-object v10, v3, Landroidx/paging/e2$h;->i:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->j:Ljava/lang/Object;

    const/16 v7, 0xa

    iput v7, v3, Landroidx/paging/e2$h;->o:I

    invoke-interface {v2, v0, v3}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_1a

    goto/16 :goto_20

    :cond_1a
    move-object v0, v6

    move-object v10, v11

    move-object v11, v14

    move-object v14, v15

    .line 89
    :goto_18
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    const/4 v6, 0x0

    .line 90
    invoke-interface {v5, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 91
    instance-of v2, v8, Landroidx/paging/w3$a$c;

    if-eqz v2, :cond_1b

    move-object v2, v0

    check-cast v2, Landroidx/paging/w3$b$c;

    invoke-virtual {v2}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1b

    const/4 v5, 0x1

    goto :goto_19

    :cond_1b
    const/4 v5, 0x0

    .line 92
    :goto_19
    instance-of v2, v8, Landroidx/paging/w3$a$a;

    if-eqz v2, :cond_1c

    check-cast v0, Landroidx/paging/w3$b$c;

    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->t()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1c

    const/4 v0, 0x1

    goto :goto_1a

    :cond_1c
    const/4 v0, 0x0

    .line 93
    :goto_1a
    iget-object v2, v1, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    if-eqz v2, :cond_21

    if-nez v5, :cond_1d

    if-eqz v0, :cond_21

    .line 94
    :cond_1d
    iget-object v2, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 95
    invoke-static {v2}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v6

    .line 96
    iput-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v11, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v12, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v10, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    iput-object v2, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->g:Ljava/lang/Object;

    const/4 v15, 0x0

    iput-object v15, v3, Landroidx/paging/e2$h;->h:Ljava/lang/Object;

    iput v5, v3, Landroidx/paging/e2$h;->k:I

    iput v0, v3, Landroidx/paging/e2$h;->l:I

    const/16 v7, 0xb

    iput v7, v3, Landroidx/paging/e2$h;->o:I

    invoke-interface {v6, v15, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v4, :cond_1e

    goto/16 :goto_20

    :cond_1e
    move-object v15, v10

    move-object v8, v12

    move-object v10, v13

    move-object v12, v14

    move-object v14, v2

    move-object v13, v6

    .line 97
    :goto_1b
    :try_start_9
    invoke-static {v14}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v2

    .line 98
    iget-object v6, v1, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    invoke-virtual {v6}, Landroidx/paging/r0;->e()Landroidx/paging/k5$a;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/paging/g2;->g(Landroidx/paging/k5$a;)Landroidx/paging/y3;

    move-result-object v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    const/4 v6, 0x0

    .line 99
    invoke-interface {v13, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    if-eqz v5, :cond_1f

    .line 100
    iget-object v5, v1, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    sget-object v6, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    invoke-interface {v5, v6, v2}, Landroidx/paging/w4;->e(Landroidx/paging/r1;Landroidx/paging/y3;)V

    :cond_1f
    if-eqz v0, :cond_20

    .line 101
    iget-object v0, v1, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    sget-object v5, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    invoke-interface {v0, v5, v2}, Landroidx/paging/w4;->e(Landroidx/paging/r1;Landroidx/paging/y3;)V

    :cond_20
    move-object v0, v15

    :goto_1c
    move-object/from16 v7, v17

    goto/16 :goto_c

    :catchall_6
    move-exception v0

    const/4 v6, 0x0

    .line 102
    invoke-interface {v13, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    :cond_21
    move-object v0, v10

    move-object v8, v12

    move-object v10, v13

    move-object v12, v14

    goto :goto_1c

    .line 103
    :goto_1d
    invoke-interface {v5, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    :catchall_7
    move-exception v0

    const/4 v6, 0x0

    .line 104
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    .line 105
    :cond_22
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    if-ne v14, v0, :cond_23

    const-string v0, "prevKey"

    goto :goto_1e

    :cond_23
    const-string v0, "nextKey"

    .line 106
    :goto_1e
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "The same value, "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", was passed as the "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v5, 0x1

    const/4 v6, 0x0

    .line 107
    invoke-static {v0, v6, v5, v6}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 108
    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 109
    :cond_24
    instance-of v0, v6, Landroidx/paging/w3$b$a;

    if-eqz v0, :cond_28

    .line 110
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    const/4 v12, 0x2

    .line 111
    invoke-virtual {v0, v12}, Landroidx/paging/t3;->a(I)Z

    move-result v0

    if-eqz v0, :cond_25

    .line 112
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-direct {v1, v14, v0, v6}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    move-result-object v0

    .line 113
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    :cond_25
    iget-object v5, v1, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 115
    invoke-static {v5}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    move-result-object v0

    .line 116
    iput-object v14, v3, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v13, v3, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v6, v3, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v5, v3, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    iput-object v0, v3, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    const/4 v10, 0x0

    iput-object v10, v3, Landroidx/paging/e2$h;->f:Ljava/lang/Object;

    const/4 v2, 0x6

    iput v2, v3, Landroidx/paging/e2$h;->o:I

    invoke-interface {v0, v10, v3}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_26

    goto :goto_20

    :cond_26
    move-object v2, v0

    move-object v0, v3

    move-object v3, v14

    .line 117
    :goto_1f
    :try_start_a
    invoke-static {v5}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    move-result-object v5

    .line 118
    new-instance v7, Landroidx/paging/o1$a;

    check-cast v6, Landroidx/paging/w3$b$a;

    invoke-virtual {v6}, Landroidx/paging/w3$b$a;->i()Ljava/lang/Throwable;

    move-result-object v6

    invoke-direct {v7, v6}, Landroidx/paging/o1$a;-><init>(Ljava/lang/Throwable;)V

    .line 119
    iput-object v3, v0, Landroidx/paging/e2$h;->a:Ljava/lang/Object;

    iput-object v13, v0, Landroidx/paging/e2$h;->b:Ljava/lang/Object;

    iput-object v2, v0, Landroidx/paging/e2$h;->c:Ljava/lang/Object;

    iput-object v5, v0, Landroidx/paging/e2$h;->d:Ljava/lang/Object;

    const/4 v6, 0x0

    iput-object v6, v0, Landroidx/paging/e2$h;->e:Ljava/lang/Object;

    const/4 v6, 0x7

    iput v6, v0, Landroidx/paging/e2$h;->o:I

    invoke-direct {v1, v5, v3, v7, v0}, Landroidx/paging/e2;->I(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    if-ne v0, v4, :cond_27

    :goto_20
    return-object v4

    :cond_27
    move-object v4, v2

    move-object v0, v5

    move-object v5, v13

    .line 120
    :goto_21
    :try_start_b
    invoke-virtual {v0}, Landroidx/paging/g2;->k()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v5}, Landroidx/paging/o0;->f()Landroidx/paging/k5;

    move-result-object v2

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    const/4 v6, 0x0

    .line 122
    invoke-interface {v4, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    return-object v0

    :catchall_8
    move-exception v0

    move-object v4, v2

    goto/16 :goto_2

    :goto_22
    invoke-interface {v4, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    .line 123
    :cond_28
    instance-of v0, v6, Landroidx/paging/w3$b$b;

    if-eqz v0, :cond_2a

    .line 124
    sget-object v0, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    const/4 v12, 0x2

    .line 125
    invoke-virtual {v0, v12}, Landroidx/paging/t3;->a(I)Z

    move-result v0

    if-eqz v0, :cond_29

    .line 126
    iget-object v0, v11, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    invoke-direct {v1, v14, v0, v6}, Landroidx/paging/e2;->D(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;

    move-result-object v0

    .line 127
    invoke-static {v0, v9}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    :cond_29
    invoke-direct {v1}, Landroidx/paging/e2;->F()V

    .line 129
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0

    .line 130
    :cond_2a
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    .line 131
    :cond_2b
    :goto_23
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0

    .line 132
    :goto_24
    invoke-interface {v6, v10}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    :cond_2c
    move-object/from16 v17, v7

    .line 133
    :try_start_c
    new-instance v0, Ljava/lang/IllegalStateException;

    move-object/from16 v3, v17

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 134
    :goto_25
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    throw v0

    :cond_2d
    move-object v3, v7

    .line 135
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 2
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final A()Landroidx/paging/w3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e2;->b:Landroidx/paging/w3;

    .line 3
    return-object v0
.end method

.method public final B()Landroidx/paging/w4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/w4<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e2;->f:Landroidx/paging/w4;

    .line 3
    return-object v0
.end method

.method public final G(Landroidx/paging/k5;)V
    .locals 1
    .param p1    # Landroidx/paging/k5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "viewportHint"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/paging/r0;->g(Landroidx/paging/k5;)V

    .line 11
    return-void
.end method

.method public final r()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e2;->m:Lkotlinx/coroutines/a0;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 8
    return-void
.end method

.method public final t(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/e2$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/paging/e2$f;

    .line 8
    iget v1, v0, Landroidx/paging/e2$f;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/e2$f;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/e2$f;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/paging/e2$f;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/paging/e2$f;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/e2$f;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object v1, v0, Landroidx/paging/e2$f;->b:Ljava/lang/Object;

    .line 39
    check-cast v1, Lkotlinx/coroutines/sync/a;

    .line 41
    iget-object v0, v0, Landroidx/paging/e2$f;->a:Ljava/lang/Object;

    .line 43
    check-cast v0, Landroidx/paging/g2$a;

    .line 45
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    iget-object p1, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 62
    invoke-static {p1}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 65
    move-result-object v2

    .line 66
    iput-object p1, v0, Landroidx/paging/e2$f;->a:Ljava/lang/Object;

    .line 68
    iput-object v2, v0, Landroidx/paging/e2$f;->b:Ljava/lang/Object;

    .line 70
    iput v3, v0, Landroidx/paging/e2$f;->e:I

    .line 72
    invoke-interface {v2, v4, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    move-result-object v0

    .line 76
    if-ne v0, v1, :cond_3

    .line 78
    return-object v1

    .line 79
    :cond_3
    move-object v0, p1

    .line 80
    move-object v1, v2

    .line 81
    :goto_1
    :try_start_0
    invoke-static {v0}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 84
    move-result-object p1

    .line 85
    iget-object v0, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 87
    invoke-virtual {v0}, Landroidx/paging/r0;->e()Landroidx/paging/k5$a;

    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Landroidx/paging/g2;->g(Landroidx/paging/k5$a;)Landroidx/paging/y3;

    .line 94
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    invoke-interface {v1, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 98
    return-object p1

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    invoke-interface {v1, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 103
    throw p1
.end method

.method public final w(Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .param p1    # Landroidx/paging/r1;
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
            "Landroidx/paging/r1;",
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
    instance-of v0, p2, Landroidx/paging/e2$i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/e2$i;

    .line 8
    iget v1, v0, Landroidx/paging/e2$i;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/e2$i;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/e2$i;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/e2$i;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/e2$i;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/e2$i;->f:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/paging/e2$i;->c:Ljava/lang/Object;

    .line 39
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 41
    iget-object v1, v0, Landroidx/paging/e2$i;->b:Ljava/lang/Object;

    .line 43
    check-cast v1, Landroidx/paging/g2$a;

    .line 45
    iget-object v0, v0, Landroidx/paging/e2$i;->a:Ljava/lang/Object;

    .line 47
    check-cast v0, Landroidx/paging/r1;

    .line 49
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    move-object v2, p1

    .line 53
    move-object p1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p1

    .line 63
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 66
    sget-object p2, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 68
    if-eq p1, p2, :cond_5

    .line 70
    iget-object p2, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 72
    invoke-static {p2}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 75
    move-result-object v2

    .line 76
    iput-object p1, v0, Landroidx/paging/e2$i;->a:Ljava/lang/Object;

    .line 78
    iput-object p2, v0, Landroidx/paging/e2$i;->b:Ljava/lang/Object;

    .line 80
    iput-object v2, v0, Landroidx/paging/e2$i;->c:Ljava/lang/Object;

    .line 82
    iput v3, v0, Landroidx/paging/e2$i;->f:I

    .line 84
    invoke-interface {v2, v4, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    if-ne v0, v1, :cond_3

    .line 90
    return-object v1

    .line 91
    :cond_3
    move-object v1, p2

    .line 92
    :goto_1
    :try_start_0
    invoke-static {v1}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2}, Landroidx/paging/g2;->l()I

    .line 99
    move-result v0

    .line 100
    neg-int v6, v0

    .line 101
    invoke-virtual {p2}, Landroidx/paging/g2;->n()Ljava/util/List;

    .line 104
    move-result-object v0

    .line 105
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 108
    move-result v0

    .line 109
    invoke-virtual {p2}, Landroidx/paging/g2;->l()I

    .line 112
    move-result v1

    .line 113
    sub-int/2addr v0, v1

    .line 114
    add-int/lit8 v11, v0, -0x1

    .line 116
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 118
    if-ne p1, v0, :cond_4

    .line 120
    new-instance v5, Landroidx/paging/k5$a;

    .line 122
    invoke-virtual {p2}, Landroidx/paging/g2;->n()Ljava/util/List;

    .line 125
    move-result-object v0

    .line 126
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroidx/paging/w3$b$c;

    .line 132
    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 135
    move-result-object v0

    .line 136
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 139
    move-result v7

    .line 140
    invoke-virtual {p2}, Landroidx/paging/g2;->r()I

    .line 143
    move-result p2

    .line 144
    add-int/lit8 v8, p2, -0x1

    .line 146
    const/4 v9, 0x0

    .line 147
    move v0, v11

    .line 148
    move v10, v6

    .line 149
    move v6, v0

    .line 150
    invoke-direct/range {v5 .. v11}, Landroidx/paging/k5$a;-><init>(IIIIII)V

    .line 153
    goto :goto_2

    .line 154
    :catchall_0
    move-exception v0

    .line 155
    move-object p1, v0

    .line 156
    goto :goto_3

    .line 157
    :cond_4
    move v0, v11

    .line 158
    new-instance v5, Landroidx/paging/k5$a;

    .line 160
    invoke-virtual {p2}, Landroidx/paging/g2;->r()I

    .line 163
    move-result p2

    .line 164
    add-int/lit8 v9, p2, -0x1

    .line 166
    const/4 v7, 0x0

    .line 167
    const/4 v8, 0x0

    .line 168
    move v10, v6

    .line 169
    move v11, v0

    .line 170
    invoke-direct/range {v5 .. v11}, Landroidx/paging/k5$a;-><init>(IIIIII)V

    .line 173
    :goto_2
    iget-object p2, p0, Landroidx/paging/e2;->i:Landroidx/paging/r0;

    .line 175
    invoke-virtual {p2, p1, v5}, Landroidx/paging/r0;->c(Landroidx/paging/r1;Landroidx/paging/k5;)V

    .line 178
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 180
    invoke-interface {v2, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 183
    return-object p1

    .line 184
    :goto_3
    invoke-interface {v2, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 187
    throw p1

    .line 188
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 190
    const-string p2, "Called for REFRESH but this should only be called for either APPEND or PREPEND loads. This error indicates a bug in the Paging library. Please file a bug report in Buganizer."

    .line 192
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 195
    throw p1
.end method

.method public final x()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TKey;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e2;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final y(Landroidx/paging/w3$b$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/paging/w3$b$c;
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
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TKey;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/e2$j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/e2$j;

    .line 8
    iget v1, v0, Landroidx/paging/e2$j;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/e2$j;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/e2$j;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/e2$j;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/e2$j;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/e2$j;->f:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/paging/e2$j;->c:Ljava/lang/Object;

    .line 39
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 41
    iget-object v1, v0, Landroidx/paging/e2$j;->b:Ljava/lang/Object;

    .line 43
    check-cast v1, Landroidx/paging/g2$a;

    .line 45
    iget-object v0, v0, Landroidx/paging/e2$j;->a:Ljava/lang/Object;

    .line 47
    check-cast v0, Landroidx/paging/w3$b$c;

    .line 49
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    move-object v2, p1

    .line 53
    move-object p1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p1

    .line 63
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 66
    iget-object p2, p0, Landroidx/paging/e2;->l:Landroidx/paging/g2$a;

    .line 68
    invoke-static {p2}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 71
    move-result-object v2

    .line 72
    iput-object p1, v0, Landroidx/paging/e2$j;->a:Ljava/lang/Object;

    .line 74
    iput-object p2, v0, Landroidx/paging/e2$j;->b:Ljava/lang/Object;

    .line 76
    iput-object v2, v0, Landroidx/paging/e2$j;->c:Ljava/lang/Object;

    .line 78
    iput v3, v0, Landroidx/paging/e2$j;->f:I

    .line 80
    invoke-interface {v2, v4, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    move-result-object v0

    .line 84
    if-ne v0, v1, :cond_3

    .line 86
    return-object v1

    .line 87
    :cond_3
    move-object v1, p2

    .line 88
    :goto_1
    :try_start_0
    invoke-static {v1}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, p1}, Landroidx/paging/g2;->m(Landroidx/paging/w3$b$c;)Ljava/lang/Object;

    .line 95
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-interface {v2, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 99
    return-object p1

    .line 100
    :catchall_0
    move-exception p1

    .line 101
    invoke-interface {v2, v4}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 104
    throw p1
.end method

.method public final z()Lkotlinx/coroutines/flow/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/b2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e2;->n:Lkotlinx/coroutines/flow/i;

    .line 3
    return-object v0
.end method
