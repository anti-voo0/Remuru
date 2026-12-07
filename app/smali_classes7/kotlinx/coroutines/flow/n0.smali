.class public Lkotlinx/coroutines/flow/n0;
.super Lkotlinx/coroutines/flow/internal/a;
.source "SharedFlow.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/h0;
.implements Lkotlinx/coroutines/flow/c;
.implements Lkotlinx/coroutines/flow/internal/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/flow/n0$a;,
        Lkotlinx/coroutines/flow/n0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/flow/internal/a<",
        "Lkotlinx/coroutines/flow/p0;",
        ">;",
        "Lkotlinx/coroutines/flow/h0<",
        "TT;>;",
        "Lkotlinx/coroutines/flow/c<",
        "TT;>;",
        "Lkotlinx/coroutines/flow/internal/p<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,746:1\n27#2:747\n27#2:750\n27#2:769\n27#2:773\n27#2:782\n27#2:793\n27#2:804\n16#3:748\n16#3:751\n16#3:770\n16#3:774\n16#3:783\n16#3:794\n16#3:805\n326#4:749\n1#5:752\n91#6,2:753\n93#6,2:756\n95#6:759\n91#6,2:775\n93#6,2:778\n95#6:781\n91#6,2:797\n93#6,2:800\n95#6:803\n13346#7:755\n13347#7:758\n13346#7:777\n13347#7:780\n13346#7:799\n13347#7:802\n351#8,9:760\n360#8,2:771\n351#8,9:784\n360#8,2:795\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n366#1:747\n406#1:750\n500#1:769\n521#1:773\n641#1:782\n676#1:793\n704#1:804\n366#1:748\n406#1:751\n500#1:770\n521#1:774\n641#1:783\n676#1:794\n704#1:805\n388#1:749\n468#1:753,2\n468#1:756,2\n468#1:759\n544#1:775,2\n544#1:778,2\n544#1:781\n691#1:797,2\n691#1:800,2\n691#1:803\n468#1:755\n468#1:758\n544#1:777\n544#1:780\n691#1:799\n691#1:802\n498#1:760,9\n498#1:771,2\n675#1:784,9\n675#1:795,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001f\n\u0002\u0010 \n\u0002\u0008\u0004\u0008\u0010\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u0008\u0012\u0004\u0012\u00028\u00000\u00052\u0008\u0012\u0004\u0012\u00028\u00000\u0006:\u0001uB\u001f\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ9\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001e2\u0010\u0010\u001f\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0018\u0010$\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008(\u0010)J/\u0010.\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u00080\u0010\u0015J\u0019\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u00101\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u00084\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\u001a2\u0006\u00106\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0018\u00109\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0003H\u0082@\u00a2\u0006\u0004\u00089\u0010:J3\u0010=\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001e2\u0014\u0010<\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001eH\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u001e\u0010B\u001a\u00020A2\u000c\u0010@\u001a\u0008\u0012\u0004\u0012\u00028\u00000?H\u0096@\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008D\u0010\u0011J\u0018\u0010E\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0004\u0008E\u0010%J\u000f\u0010F\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008F\u0010GJ%\u0010I\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001e2\u0006\u0010H\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008I\u0010JJ\u000f\u0010K\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008K\u0010LJ\u001f\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010M\u001a\u00020\u0007H\u0014\u00a2\u0006\u0004\u0008N\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008P\u0010\u0015J-\u0010U\u001a\u0008\u0012\u0004\u0012\u00028\u00000T2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008U\u0010VR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010WR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR \u0010]\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010$R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010$R\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010WR\u0016\u0010e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010WR\u0014\u0010g\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010GR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010iR\u0014\u0010k\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0001\u0010iR\u0014\u0010m\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010GR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010GR\u001a\u0010s\u001a\u00028\u00008DX\u0084\u0004\u00a2\u0006\u000c\u0012\u0004\u0008r\u0010\u0015\u001a\u0004\u0008p\u0010qR\u001a\u0010w\u001a\u0008\u0012\u0004\u0012\u00028\u00000t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010v\u00a8\u0006x"
    }
    d2 = {
        "Lkotlinx/coroutines/flow/n0;",
        "T",
        "Lkotlinx/coroutines/flow/internal/a;",
        "Lkotlinx/coroutines/flow/p0;",
        "Lkotlinx/coroutines/flow/h0;",
        "Lkotlinx/coroutines/flow/c;",
        "Lkotlinx/coroutines/flow/internal/p;",
        "",
        "replay",
        "bufferCapacity",
        "Lkotlinx/coroutines/channels/j;",
        "onBufferOverflow",
        "<init>",
        "(IILkotlinx/coroutines/channels/j;)V",
        "value",
        "",
        "V",
        "(Ljava/lang/Object;)Z",
        "W",
        "",
        "H",
        "()V",
        "",
        "newHead",
        "E",
        "(J)V",
        "",
        "item",
        "K",
        "(Ljava/lang/Object;)V",
        "",
        "curBuffer",
        "curSize",
        "newSize",
        "U",
        "([Ljava/lang/Object;II)[Ljava/lang/Object;",
        "J",
        "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/n0$a;",
        "emitter",
        "B",
        "(Lkotlinx/coroutines/flow/n0$a;)V",
        "newReplayIndex",
        "newMinCollectorIndex",
        "newBufferEndIndex",
        "newQueueEndIndex",
        "Z",
        "(JJJJ)V",
        "C",
        "slot",
        "Y",
        "(Lkotlinx/coroutines/flow/p0;)Ljava/lang/Object;",
        "X",
        "(Lkotlinx/coroutines/flow/p0;)J",
        "index",
        "Q",
        "(J)Ljava/lang/Object;",
        "A",
        "(Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation;",
        "resumesIn",
        "L",
        "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;",
        "Lkotlinx/coroutines/flow/j;",
        "collector",
        "",
        "collect",
        "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "e",
        "emit",
        "b0",
        "()J",
        "oldIndex",
        "a0",
        "(J)[Lkotlin/coroutines/Continuation;",
        "F",
        "()Lkotlinx/coroutines/flow/p0;",
        "size",
        "G",
        "(I)[Lkotlinx/coroutines/flow/p0;",
        "d",
        "Lkotlin/coroutines/CoroutineContext;",
        "context",
        "capacity",
        "Lkotlinx/coroutines/flow/i;",
        "b",
        "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;",
        "I",
        "f",
        "g",
        "Lkotlinx/coroutines/channels/j;",
        "h",
        "[Ljava/lang/Object;",
        "buffer",
        "i",
        "replayIndex",
        "j",
        "minCollectorIndex",
        "k",
        "bufferSize",
        "l",
        "queueSize",
        "N",
        "head",
        "S",
        "()I",
        "replaySize",
        "totalSize",
        "M",
        "bufferEndIndex",
        "R",
        "queueEndIndex",
        "O",
        "()Ljava/lang/Object;",
        "P",
        "lastReplayedLocked",
        "",
        "a",
        "()Ljava/util/List;",
        "replayCache",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,746:1\n27#2:747\n27#2:750\n27#2:769\n27#2:773\n27#2:782\n27#2:793\n27#2:804\n16#3:748\n16#3:751\n16#3:770\n16#3:774\n16#3:783\n16#3:794\n16#3:805\n326#4:749\n1#5:752\n91#6,2:753\n93#6,2:756\n95#6:759\n91#6,2:775\n93#6,2:778\n95#6:781\n91#6,2:797\n93#6,2:800\n95#6:803\n13346#7:755\n13347#7:758\n13346#7:777\n13347#7:780\n13346#7:799\n13347#7:802\n351#8,9:760\n360#8,2:771\n351#8,9:784\n360#8,2:795\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n366#1:747\n406#1:750\n500#1:769\n521#1:773\n641#1:782\n676#1:793\n704#1:804\n366#1:748\n406#1:751\n500#1:770\n521#1:774\n641#1:783\n676#1:794\n704#1:805\n388#1:749\n468#1:753,2\n468#1:756,2\n468#1:759\n544#1:775,2\n544#1:778,2\n544#1:781\n691#1:797,2\n691#1:800,2\n691#1:803\n468#1:755\n468#1:758\n544#1:777\n544#1:780\n691#1:799\n691#1:802\n498#1:760,9\n498#1:771,2\n675#1:784,9\n675#1:795,2\n*E\n"
    }
.end annotation


# instance fields
.field private final e:I

.field private final f:I

.field private final g:Lkotlinx/coroutines/channels/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:[Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:J

.field private j:J

.field private k:I

.field private l:I


# direct methods
.method public constructor <init>(IILkotlinx/coroutines/channels/j;)V
    .locals 0
    .param p3    # Lkotlinx/coroutines/channels/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/internal/a;-><init>()V

    .line 4
    iput p1, p0, Lkotlinx/coroutines/flow/n0;->e:I

    .line 6
    iput p2, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 8
    iput-object p3, p0, Lkotlinx/coroutines/flow/n0;->g:Lkotlinx/coroutines/channels/j;

    .line 10
    return-void
.end method

.method private final A(Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/p0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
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
    monitor-enter p0

    .line 15
    :try_start_0
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->X(Lkotlinx/coroutines/flow/p0;)J

    .line 18
    move-result-wide v1

    .line 19
    const-wide/16 v3, 0x0

    .line 21
    cmp-long p2, v1, v3

    .line 23
    if-gez p2, :cond_0

    .line 25
    iput-object v0, p1, Lkotlinx/coroutines/flow/p0;->b:Lkotlin/coroutines/Continuation;

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    sget-object p1, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 32
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    invoke-interface {v0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 37
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    monitor-exit p0

    .line 40
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 43
    move-result-object p2

    .line 44
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 46
    if-ne p2, v0, :cond_1

    .line 48
    return-object p2

    .line 49
    :cond_1
    return-object p1

    .line 50
    :goto_1
    monitor-exit p0

    .line 51
    throw p1
.end method

.method private final B(Lkotlinx/coroutines/flow/n0$a;)V
    .locals 4

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p1, Lkotlinx/coroutines/flow/n0$a;->b:J

    .line 4
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 7
    move-result-wide v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-gez v0, :cond_0

    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    iget-object v0, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    iget-wide v1, p1, Lkotlinx/coroutines/flow/n0$a;->b:J

    .line 21
    invoke-static {v0, v1, v2}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    if-eq v1, p1, :cond_1

    .line 27
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :cond_1
    :try_start_2
    iget-wide v1, p1, Lkotlinx/coroutines/flow/n0$a;->b:J

    .line 31
    sget-object p1, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 33
    invoke-static {v0, v1, v2, p1}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->C()V

    .line 39
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    monitor-exit p0

    .line 45
    throw p1
.end method

.method private final C()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-gt v0, v1, :cond_0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    :goto_0
    iget v1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 18
    if-lez v1, :cond_1

    .line 20
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 23
    move-result-wide v1

    .line 24
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->T()I

    .line 27
    move-result v3

    .line 28
    int-to-long v3, v3

    .line 29
    add-long/2addr v1, v3

    .line 30
    const-wide/16 v3, 0x1

    .line 32
    sub-long/2addr v1, v3

    .line 33
    invoke-static {v0, v1, v2}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 39
    if-ne v1, v2, :cond_1

    .line 41
    iget v1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 43
    add-int/lit8 v1, v1, -0x1

    .line 45
    iput v1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 47
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 50
    move-result-wide v1

    .line 51
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->T()I

    .line 54
    move-result v3

    .line 55
    int-to-long v3, v3

    .line 56
    add-long/2addr v1, v3

    .line 57
    const/4 v3, 0x0

    .line 58
    invoke-static {v0, v1, v2, v3}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    :goto_1
    return-void
.end method

.method static D(Lkotlinx/coroutines/flow/n0;Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/n0<",
            "TT;>;",
            "Lkotlinx/coroutines/flow/j<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lkotlinx/coroutines/flow/n0$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lkotlinx/coroutines/flow/n0$c;

    .line 8
    iget v1, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lkotlinx/coroutines/flow/n0$c;

    .line 22
    invoke-direct {v0, p0, p2}, Lkotlinx/coroutines/flow/n0$c;-><init>(Lkotlinx/coroutines/flow/n0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Lkotlinx/coroutines/flow/n0$c;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v5, :cond_3

    .line 38
    if-eq v2, v4, :cond_2

    .line 40
    if-ne v2, v3, :cond_1

    .line 42
    iget-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->d:Ljava/lang/Object;

    .line 44
    check-cast p0, Lkotlinx/coroutines/m2;

    .line 46
    iget-object p1, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 48
    check-cast p1, Lkotlinx/coroutines/flow/p0;

    .line 50
    iget-object v2, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 52
    check-cast v2, Lkotlinx/coroutines/flow/j;

    .line 54
    iget-object v5, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 56
    check-cast v5, Lkotlinx/coroutines/flow/n0;

    .line 58
    :goto_1
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    goto :goto_2

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    goto/16 :goto_6

    .line 65
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 67
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    throw p0

    .line 73
    :cond_2
    iget-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->d:Ljava/lang/Object;

    .line 75
    check-cast p0, Lkotlinx/coroutines/m2;

    .line 77
    iget-object p1, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 79
    check-cast p1, Lkotlinx/coroutines/flow/p0;

    .line 81
    iget-object v2, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 83
    check-cast v2, Lkotlinx/coroutines/flow/j;

    .line 85
    iget-object v5, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 87
    check-cast v5, Lkotlinx/coroutines/flow/n0;

    .line 89
    goto :goto_1

    .line 90
    :goto_2
    move-object p2, v2

    .line 91
    move-object v2, p0

    .line 92
    move-object p0, v5

    .line 93
    goto :goto_4

    .line 94
    :cond_3
    iget-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 96
    move-object p1, p0

    .line 97
    check-cast p1, Lkotlinx/coroutines/flow/p0;

    .line 99
    iget-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 101
    check-cast p0, Lkotlinx/coroutines/flow/j;

    .line 103
    iget-object v2, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 105
    check-cast v2, Lkotlinx/coroutines/flow/n0;

    .line 107
    :try_start_1
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    move-object p2, p0

    .line 111
    move-object p0, v2

    .line 112
    goto :goto_3

    .line 113
    :catchall_1
    move-exception p0

    .line 114
    move-object v5, v2

    .line 115
    goto/16 :goto_6

    .line 117
    :cond_4
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 120
    invoke-virtual {p0}, Lkotlinx/coroutines/flow/internal/a;->g()Lkotlinx/coroutines/flow/internal/c;

    .line 123
    move-result-object p2

    .line 124
    check-cast p2, Lkotlinx/coroutines/flow/p0;

    .line 126
    :try_start_2
    instance-of v2, p1, Lkotlinx/coroutines/flow/b1;

    .line 128
    if-eqz v2, :cond_5

    .line 130
    move-object v2, p1

    .line 131
    check-cast v2, Lkotlinx/coroutines/flow/b1;

    .line 133
    iput-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 135
    iput-object p1, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 137
    iput-object p2, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 139
    iput v5, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 141
    invoke-virtual {v2, v0}, Lkotlinx/coroutines/flow/b1;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 145
    if-ne v2, v1, :cond_5

    .line 147
    goto :goto_5

    .line 148
    :catchall_2
    move-exception p1

    .line 149
    move-object v5, p0

    .line 150
    move-object p0, p1

    .line 151
    move-object p1, p2

    .line 152
    goto :goto_6

    .line 153
    :cond_5
    move-object v7, p2

    .line 154
    move-object p2, p1

    .line 155
    move-object p1, v7

    .line 156
    :goto_3
    :try_start_3
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 159
    move-result-object v2

    .line 160
    sget-object v5, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 162
    invoke-interface {v2, v5}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lkotlinx/coroutines/m2;

    .line 168
    :cond_6
    :goto_4
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->Y(Lkotlinx/coroutines/flow/p0;)Ljava/lang/Object;

    .line 171
    move-result-object v5

    .line 172
    sget-object v6, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 174
    if-ne v5, v6, :cond_7

    .line 176
    iput-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 178
    iput-object p2, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 180
    iput-object p1, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 182
    iput-object v2, v0, Lkotlinx/coroutines/flow/n0$c;->d:Ljava/lang/Object;

    .line 184
    iput v4, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 186
    invoke-direct {p0, p1, v0}, Lkotlinx/coroutines/flow/n0;->A(Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 189
    move-result-object v5

    .line 190
    if-ne v5, v1, :cond_6

    .line 192
    goto :goto_5

    .line 193
    :catchall_3
    move-exception p2

    .line 194
    move-object v5, p0

    .line 195
    move-object p0, p2

    .line 196
    goto :goto_6

    .line 197
    :cond_7
    if-eqz v2, :cond_8

    .line 199
    invoke-static {v2}, Lkotlinx/coroutines/o2;->z(Lkotlinx/coroutines/m2;)V

    .line 202
    :cond_8
    iput-object p0, v0, Lkotlinx/coroutines/flow/n0$c;->a:Ljava/lang/Object;

    .line 204
    iput-object p2, v0, Lkotlinx/coroutines/flow/n0$c;->b:Ljava/lang/Object;

    .line 206
    iput-object p1, v0, Lkotlinx/coroutines/flow/n0$c;->c:Ljava/lang/Object;

    .line 208
    iput-object v2, v0, Lkotlinx/coroutines/flow/n0$c;->d:Ljava/lang/Object;

    .line 210
    iput v3, v0, Lkotlinx/coroutines/flow/n0$c;->g:I

    .line 212
    invoke-interface {p2, v5, v0}, Lkotlinx/coroutines/flow/j;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 215
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 216
    if-ne v5, v1, :cond_6

    .line 218
    :goto_5
    return-object v1

    .line 219
    :goto_6
    invoke-virtual {v5, p1}, Lkotlinx/coroutines/flow/internal/a;->l(Lkotlinx/coroutines/flow/internal/c;)V

    .line 222
    throw p0
.end method

.method private final E(J)V
    .locals 8

    .prologue
    .line 1
    invoke-static {p0}, Lkotlinx/coroutines/flow/internal/a;->c(Lkotlinx/coroutines/flow/internal/a;)I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-static {p0}, Lkotlinx/coroutines/flow/internal/a;->f(Lkotlinx/coroutines/flow/internal/a;)[Lkotlinx/coroutines/flow/internal/c;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    aget-object v3, v0, v2

    .line 19
    if-eqz v3, :cond_0

    .line 21
    check-cast v3, Lkotlinx/coroutines/flow/p0;

    .line 23
    iget-wide v4, v3, Lkotlinx/coroutines/flow/p0;->a:J

    .line 25
    const-wide/16 v6, 0x0

    .line 27
    cmp-long v6, v4, v6

    .line 29
    if-ltz v6, :cond_0

    .line 31
    cmp-long v4, v4, p1

    .line 33
    if-gez v4, :cond_0

    .line 35
    iput-wide p1, v3, Lkotlinx/coroutines/flow/p0;->a:J

    .line 37
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iput-wide p1, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 42
    return-void
.end method

.method private final H()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 9
    move-result-wide v1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, v1, v2, v3}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 14
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 18
    iput v0, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 20
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 23
    move-result-wide v0

    .line 24
    const-wide/16 v2, 0x1

    .line 26
    add-long/2addr v0, v2

    .line 27
    iget-wide v2, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 29
    cmp-long v2, v2, v0

    .line 31
    if-gez v2, :cond_0

    .line 33
    iput-wide v0, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 35
    :cond_0
    iget-wide v2, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 37
    cmp-long v2, v2, v0

    .line 39
    if-gez v2, :cond_1

    .line 41
    invoke-direct {p0, v0, v1}, Lkotlinx/coroutines/flow/n0;->E(J)V

    .line 44
    :cond_1
    return-void
.end method

.method static I(Lkotlinx/coroutines/flow/n0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/n0<",
            "TT;>;TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/flow/n0;->e(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/flow/n0;->J(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 16
    if-ne p0, p1, :cond_1

    .line 18
    return-object p0

    .line 19
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method private final J(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v5, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p2}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p2

    .line 7
    const/4 v6, 0x1

    .line 8
    invoke-direct {v5, p2, v6}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v5}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    sget-object p2, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 16
    monitor-enter p0

    .line 17
    :try_start_0
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->V(Ljava/lang/Object;)Z

    .line 20
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 21
    if-eqz v0, :cond_0

    .line 23
    :try_start_1
    sget-object p1, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 25
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    invoke-interface {v5, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 30
    invoke-direct {p0, p2}, Lkotlinx/coroutines/flow/n0;->L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;

    .line 33
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    const/4 p2, 0x0

    .line 35
    move-object v1, p0

    .line 36
    goto :goto_1

    .line 37
    :goto_0
    move-object v1, p0

    .line 38
    goto :goto_4

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    :try_start_2
    new-instance v0, Lkotlinx/coroutines/flow/n0$a;

    .line 44
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 47
    move-result-wide v1

    .line 48
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->T()I

    .line 51
    move-result v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 52
    int-to-long v3, v3

    .line 53
    add-long v2, v1, v3

    .line 55
    move-object v1, p0

    .line 56
    move-object v4, p1

    .line 57
    :try_start_3
    invoke-direct/range {v0 .. v5}, Lkotlinx/coroutines/flow/n0$a;-><init>(Lkotlinx/coroutines/flow/n0;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 60
    invoke-direct {p0, v0}, Lkotlinx/coroutines/flow/n0;->K(Ljava/lang/Object;)V

    .line 63
    iget p1, v1, Lkotlinx/coroutines/flow/n0;->l:I

    .line 65
    add-int/2addr p1, v6

    .line 66
    iput p1, v1, Lkotlinx/coroutines/flow/n0;->l:I

    .line 68
    iget p1, v1, Lkotlinx/coroutines/flow/n0;->f:I

    .line 70
    if-nez p1, :cond_1

    .line 72
    invoke-direct {p0, p2}, Lkotlinx/coroutines/flow/n0;->L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;

    .line 75
    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 76
    :cond_1
    move-object p1, p2

    .line 77
    move-object p2, v0

    .line 78
    :goto_1
    monitor-exit p0

    .line 79
    if-eqz p2, :cond_2

    .line 81
    invoke-static {v5, p2}, Lkotlinx/coroutines/r;->a(Lkotlinx/coroutines/n;Lkotlinx/coroutines/m1;)V

    .line 84
    :cond_2
    array-length p2, p1

    .line 85
    const/4 v0, 0x0

    .line 86
    :goto_2
    if-ge v0, p2, :cond_4

    .line 88
    aget-object v2, p1, v0

    .line 90
    if-eqz v2, :cond_3

    .line 92
    sget-object v3, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 94
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    invoke-interface {v2, v3}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 99
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    invoke-virtual {v5}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 105
    move-result-object p1

    .line 106
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 108
    if-ne p1, p2, :cond_5

    .line 110
    return-object p1

    .line 111
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    return-object p1

    .line 114
    :catchall_1
    move-exception v0

    .line 115
    :goto_3
    move-object p1, v0

    .line 116
    goto :goto_4

    .line 117
    :catchall_2
    move-exception v0

    .line 118
    move-object v1, p0

    .line 119
    goto :goto_3

    .line 120
    :goto_4
    monitor-exit p0

    .line 121
    throw p1
.end method

.method private final K(Ljava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->T()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 7
    const/4 v2, 0x2

    .line 8
    if-nez v1, :cond_0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {p0, v1, v3, v2}, Lkotlinx/coroutines/flow/n0;->U([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    array-length v3, v1

    .line 18
    if-lt v0, v3, :cond_1

    .line 20
    array-length v3, v1

    .line 21
    mul-int/2addr v3, v2

    .line 22
    invoke-direct {p0, v1, v0, v3}, Lkotlinx/coroutines/flow/n0;->U([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    :cond_1
    :goto_0
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 29
    move-result-wide v2

    .line 30
    int-to-long v4, v0

    .line 31
    add-long/2addr v2, v4

    .line 32
    invoke-static {v1, v2, v3, p1}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 35
    return-void
.end method

.method private final L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;)[",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    invoke-static {p0}, Lkotlinx/coroutines/flow/internal/a;->c(Lkotlinx/coroutines/flow/internal/a;)I

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_3

    .line 8
    invoke-static {p0}, Lkotlinx/coroutines/flow/internal/a;->f(Lkotlinx/coroutines/flow/internal/a;)[Lkotlinx/coroutines/flow/internal/c;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_3

    .line 14
    array-length v2, v1

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v2, :cond_3

    .line 18
    aget-object v4, v1, v3

    .line 20
    if-eqz v4, :cond_2

    .line 22
    check-cast v4, Lkotlinx/coroutines/flow/p0;

    .line 24
    iget-object v5, v4, Lkotlinx/coroutines/flow/p0;->b:Lkotlin/coroutines/Continuation;

    .line 26
    if-nez v5, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-direct {p0, v4}, Lkotlinx/coroutines/flow/n0;->X(Lkotlinx/coroutines/flow/p0;)J

    .line 32
    move-result-wide v6

    .line 33
    const-wide/16 v8, 0x0

    .line 35
    cmp-long v6, v6, v8

    .line 37
    if-ltz v6, :cond_2

    .line 39
    array-length v6, p1

    .line 40
    if-lt v0, v6, :cond_1

    .line 42
    array-length v6, p1

    .line 43
    const/4 v7, 0x2

    .line 44
    mul-int/2addr v6, v7

    .line 45
    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    .line 48
    move-result v6

    .line 49
    invoke-static {p1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    const-string v6, "copyOf(...)"

    .line 55
    invoke-static {p1, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    :cond_1
    move-object v6, p1

    .line 59
    check-cast v6, [Lkotlin/coroutines/Continuation;

    .line 61
    add-int/lit8 v7, v0, 0x1

    .line 63
    aput-object v5, v6, v0

    .line 65
    const/4 v0, 0x0

    .line 66
    iput-object v0, v4, Lkotlinx/coroutines/flow/p0;->b:Lkotlin/coroutines/Continuation;

    .line 68
    move v0, v7

    .line 69
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    check-cast p1, [Lkotlin/coroutines/Continuation;

    .line 74
    return-object p1
.end method

.method private final M()J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 7
    int-to-long v2, v2

    .line 8
    add-long/2addr v0, v2

    .line 9
    return-wide v0
.end method

.method private final N()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 3
    iget-wide v2, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 5
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method protected static synthetic P()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final Q(J)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-static {v0, p1, p2}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    instance-of p2, p1, Lkotlinx/coroutines/flow/n0$a;

    .line 12
    if-eqz p2, :cond_0

    .line 14
    check-cast p1, Lkotlinx/coroutines/flow/n0$a;

    .line 16
    iget-object p1, p1, Lkotlinx/coroutines/flow/n0$a;->c:Ljava/lang/Object;

    .line 18
    :cond_0
    return-object p1
.end method

.method private final R()J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 7
    int-to-long v2, v2

    .line 8
    add-long/2addr v0, v2

    .line 9
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 11
    int-to-long v2, v2

    .line 12
    add-long/2addr v0, v2

    .line 13
    return-wide v0
.end method

.method private final S()I
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 7
    int-to-long v2, v2

    .line 8
    add-long/2addr v0, v2

    .line 9
    iget-wide v2, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 11
    sub-long/2addr v0, v2

    .line 12
    long-to-int v0, v0

    .line 13
    return v0
.end method

.method private final T()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 3
    iget v1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method private final U([Ljava/lang/Object;II)[Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    if-lez p3, :cond_2

    .line 3
    new-array p3, p3, [Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 7
    if-nez p1, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 13
    move-result-wide v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, p2, :cond_1

    .line 17
    int-to-long v3, v2

    .line 18
    add-long/2addr v3, v0

    .line 19
    invoke-static {p1, v3, v4}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 22
    move-result-object v5

    .line 23
    invoke-static {p3, v3, v4, v5}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-object p3

    .line 30
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    const-string p2, "Buffer size overflow"

    .line 34
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p1
.end method

.method private final V(Ljava/lang/Object;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/flow/internal/a;->m()I

    .line 4
    move-result v1

    .line 5
    const/4 v9, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 8
    invoke-direct/range {p0 .. p1}, Lkotlinx/coroutines/flow/n0;->W(Ljava/lang/Object;)Z

    .line 11
    return v9

    .line 12
    :cond_0
    iget v1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 14
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 16
    if-lt v1, v2, :cond_4

    .line 18
    iget-wide v1, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 20
    iget-wide v3, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 22
    cmp-long v1, v1, v3

    .line 24
    if-gtz v1, :cond_4

    .line 26
    iget-object v1, p0, Lkotlinx/coroutines/flow/n0;->g:Lkotlinx/coroutines/channels/j;

    .line 28
    sget-object v2, Lkotlinx/coroutines/flow/n0$b;->a:[I

    .line 30
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    move-result v1

    .line 34
    aget v1, v2, v1

    .line 36
    if-eq v1, v9, :cond_3

    .line 38
    const/4 v2, 0x2

    .line 39
    if-eq v1, v2, :cond_2

    .line 41
    const/4 v2, 0x3

    .line 42
    if-ne v1, v2, :cond_1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    .line 47
    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 50
    throw v1

    .line 51
    :cond_2
    return v9

    .line 52
    :cond_3
    const/4 v1, 0x0

    .line 53
    return v1

    .line 54
    :cond_4
    :goto_0
    invoke-direct/range {p0 .. p1}, Lkotlinx/coroutines/flow/n0;->K(Ljava/lang/Object;)V

    .line 57
    iget v1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 59
    add-int/2addr v1, v9

    .line 60
    iput v1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 62
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 64
    if-le v1, v2, :cond_5

    .line 66
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->H()V

    .line 69
    :cond_5
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->S()I

    .line 72
    move-result v1

    .line 73
    iget v2, p0, Lkotlinx/coroutines/flow/n0;->e:I

    .line 75
    if-le v1, v2, :cond_6

    .line 77
    iget-wide v1, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 79
    const-wide/16 v3, 0x1

    .line 81
    add-long/2addr v1, v3

    .line 82
    iget-wide v3, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 84
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->M()J

    .line 87
    move-result-wide v5

    .line 88
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->R()J

    .line 91
    move-result-wide v7

    .line 92
    move-object v0, p0

    .line 93
    invoke-direct/range {v0 .. v8}, Lkotlinx/coroutines/flow/n0;->Z(JJJJ)V

    .line 96
    :cond_6
    return v9
.end method

.method private final W(Ljava/lang/Object;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->e:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->K(Ljava/lang/Object;)V

    .line 10
    iget p1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 12
    add-int/2addr p1, v1

    .line 13
    iput p1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 15
    iget v0, p0, Lkotlinx/coroutines/flow/n0;->e:I

    .line 17
    if-le p1, v0, :cond_1

    .line 19
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->H()V

    .line 22
    :cond_1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 25
    move-result-wide v2

    .line 26
    iget p1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 28
    int-to-long v4, p1

    .line 29
    add-long/2addr v2, v4

    .line 30
    iput-wide v2, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 32
    return v1
.end method

.method private final X(Lkotlinx/coroutines/flow/p0;)J
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p1, Lkotlinx/coroutines/flow/p0;->a:J

    .line 3
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->M()J

    .line 6
    move-result-wide v2

    .line 7
    cmp-long p1, v0, v2

    .line 9
    if-gez p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget p1, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 14
    const-wide/16 v2, -0x1

    .line 16
    if-lez p1, :cond_1

    .line 18
    return-wide v2

    .line 19
    :cond_1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 22
    move-result-wide v4

    .line 23
    cmp-long p1, v0, v4

    .line 25
    if-lez p1, :cond_2

    .line 27
    return-wide v2

    .line 28
    :cond_2
    iget p1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 30
    if-nez p1, :cond_3

    .line 32
    return-wide v2

    .line 33
    :cond_3
    :goto_0
    return-wide v0
.end method

.method private final Y(Lkotlinx/coroutines/flow/p0;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->X(Lkotlinx/coroutines/flow/p0;)J

    .line 7
    move-result-wide v1

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    cmp-long v3, v1, v3

    .line 12
    if-gez v3, :cond_0

    .line 14
    sget-object p1, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget-wide v3, p1, Lkotlinx/coroutines/flow/p0;->a:J

    .line 21
    invoke-direct {p0, v1, v2}, Lkotlinx/coroutines/flow/n0;->Q(J)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    const-wide/16 v5, 0x1

    .line 27
    add-long/2addr v1, v5

    .line 28
    iput-wide v1, p1, Lkotlinx/coroutines/flow/p0;->a:J

    .line 30
    invoke-virtual {p0, v3, v4}, Lkotlinx/coroutines/flow/n0;->a0(J)[Lkotlin/coroutines/Continuation;

    .line 33
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    move-object v7, v0

    .line 35
    move-object v0, p1

    .line 36
    move-object p1, v7

    .line 37
    :goto_0
    monitor-exit p0

    .line 38
    array-length v1, v0

    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_1
    if-ge v2, v1, :cond_2

    .line 42
    aget-object v3, v0, v2

    .line 44
    if-eqz v3, :cond_1

    .line 46
    sget-object v4, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 48
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    invoke-interface {v3, v4}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 53
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    return-object p1

    .line 57
    :goto_2
    monitor-exit p0

    .line 58
    throw p1
.end method

.method private final Z(JJJJ)V
    .locals 6

    .prologue
    .line 1
    invoke-static {p3, p4, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 8
    move-result-wide v2

    .line 9
    :goto_0
    cmp-long v4, v2, v0

    .line 11
    if-gez v4, :cond_0

    .line 13
    iget-object v4, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 15
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-static {v4, v2, v3, v5}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 22
    const-wide/16 v4, 0x1

    .line 24
    add-long/2addr v2, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-wide p1, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 28
    iput-wide p3, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 30
    sub-long p1, p5, v0

    .line 32
    long-to-int p1, p1

    .line 33
    iput p1, p0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 35
    sub-long/2addr p7, p5

    .line 36
    long-to-int p1, p7

    .line 37
    iput p1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 39
    return-void
.end method

.method public static final synthetic o(Lkotlinx/coroutines/flow/n0;Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/flow/n0;->A(Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Lkotlinx/coroutines/flow/n0;Lkotlinx/coroutines/flow/n0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->B(Lkotlinx/coroutines/flow/n0$a;)V

    .line 4
    return-void
.end method

.method public static final synthetic q(Lkotlinx/coroutines/flow/n0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/flow/n0;->J(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic r(Lkotlinx/coroutines/flow/n0;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->K(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final synthetic s(Lkotlinx/coroutines/flow/n0;[Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic t(Lkotlinx/coroutines/flow/n0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 3
    return p0
.end method

.method public static final synthetic u(Lkotlinx/coroutines/flow/n0;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final synthetic v(Lkotlinx/coroutines/flow/n0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 3
    return p0
.end method

.method public static final synthetic w(Lkotlinx/coroutines/flow/n0;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->T()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic x(Lkotlinx/coroutines/flow/n0;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 3
    return-void
.end method

.method public static final synthetic y(Lkotlinx/coroutines/flow/n0;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->V(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic z(Lkotlinx/coroutines/flow/n0;Lkotlinx/coroutines/flow/p0;)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->X(Lkotlinx/coroutines/flow/p0;)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method


# virtual methods
.method protected F()Lkotlinx/coroutines/flow/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/flow/p0;

    .line 3
    invoke-direct {v0}, Lkotlinx/coroutines/flow/p0;-><init>()V

    .line 6
    return-object v0
.end method

.method protected G(I)[Lkotlinx/coroutines/flow/p0;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-array p1, p1, [Lkotlinx/coroutines/flow/p0;

    .line 3
    return-object p1
.end method

.method protected final O()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    iget-wide v1, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 8
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->S()I

    .line 11
    move-result v3

    .line 12
    int-to-long v3, v3

    .line 13
    add-long/2addr v1, v3

    .line 14
    const-wide/16 v3, 0x1

    .line 16
    sub-long/2addr v1, v3

    .line 17
    invoke-static {v0, v1, v2}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->S()I

    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 8
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :cond_0
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    iget-object v2, p0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 19
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_1

    .line 25
    iget-wide v4, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 27
    int-to-long v6, v3

    .line 28
    add-long/2addr v4, v6

    .line 29
    invoke-static {v2, v4, v5}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    monitor-exit p0

    .line 42
    return-object v1

    .line 43
    :goto_1
    monitor-exit p0

    .line 44
    throw v0
.end method

.method public final a0(J)[Lkotlin/coroutines/Continuation;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)[",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 5
    cmp-long v1, p1, v1

    .line 7
    if-lez v1, :cond_0

    .line 9
    sget-object v1, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 11
    return-object v1

    .line 12
    :cond_0
    invoke-direct {v0}, Lkotlinx/coroutines/flow/n0;->N()J

    .line 15
    move-result-wide v1

    .line 16
    iget v3, v0, Lkotlinx/coroutines/flow/n0;->k:I

    .line 18
    int-to-long v3, v3

    .line 19
    add-long/2addr v3, v1

    .line 20
    iget v5, v0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 22
    const-wide/16 v6, 0x1

    .line 24
    if-nez v5, :cond_1

    .line 26
    iget v5, v0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 28
    if-lez v5, :cond_1

    .line 30
    add-long/2addr v3, v6

    .line 31
    :cond_1
    invoke-static {v0}, Lkotlinx/coroutines/flow/internal/a;->c(Lkotlinx/coroutines/flow/internal/a;)I

    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_3

    .line 37
    invoke-static {v0}, Lkotlinx/coroutines/flow/internal/a;->f(Lkotlinx/coroutines/flow/internal/a;)[Lkotlinx/coroutines/flow/internal/c;

    .line 40
    move-result-object v5

    .line 41
    if-eqz v5, :cond_3

    .line 43
    array-length v8, v5

    .line 44
    const/4 v10, 0x0

    .line 45
    :goto_0
    if-ge v10, v8, :cond_3

    .line 47
    aget-object v11, v5, v10

    .line 49
    if-eqz v11, :cond_2

    .line 51
    check-cast v11, Lkotlinx/coroutines/flow/p0;

    .line 53
    iget-wide v11, v11, Lkotlinx/coroutines/flow/p0;->a:J

    .line 55
    const-wide/16 v13, 0x0

    .line 57
    cmp-long v13, v11, v13

    .line 59
    if-ltz v13, :cond_2

    .line 61
    cmp-long v13, v11, v3

    .line 63
    if-gez v13, :cond_2

    .line 65
    move-wide v3, v11

    .line 66
    :cond_2
    add-int/lit8 v10, v10, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-wide v10, v0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 71
    cmp-long v5, v3, v10

    .line 73
    if-gtz v5, :cond_4

    .line 75
    sget-object v1, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 77
    return-object v1

    .line 78
    :cond_4
    invoke-direct {v0}, Lkotlinx/coroutines/flow/n0;->M()J

    .line 81
    move-result-wide v10

    .line 82
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/internal/a;->m()I

    .line 85
    move-result v5

    .line 86
    if-lez v5, :cond_5

    .line 88
    sub-long v12, v10, v3

    .line 90
    long-to-int v5, v12

    .line 91
    iget v8, v0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 93
    iget v12, v0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 95
    sub-int/2addr v12, v5

    .line 96
    invoke-static {v8, v12}, Ljava/lang/Math;->min(II)I

    .line 99
    move-result v5

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iget v5, v0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 103
    :goto_1
    sget-object v8, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 105
    iget v12, v0, Lkotlinx/coroutines/flow/n0;->l:I

    .line 107
    int-to-long v12, v12

    .line 108
    add-long/2addr v12, v10

    .line 109
    if-lez v5, :cond_9

    .line 111
    new-array v8, v5, [Lkotlin/coroutines/Continuation;

    .line 113
    iget-object v14, v0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 115
    invoke-static {v14}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 118
    move-wide/from16 p1, v6

    .line 120
    move-wide v6, v10

    .line 121
    const/4 v15, 0x0

    .line 122
    :goto_2
    cmp-long v16, v10, v12

    .line 124
    if-gez v16, :cond_8

    .line 126
    invoke-static {v14, v10, v11}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 129
    move-result-object v9

    .line 130
    move-wide/from16 v17, v1

    .line 132
    sget-object v1, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 134
    if-eq v9, v1, :cond_7

    .line 136
    const-string v2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"

    .line 138
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    check-cast v9, Lkotlinx/coroutines/flow/n0$a;

    .line 143
    add-int/lit8 v2, v15, 0x1

    .line 145
    move-wide/from16 v19, v3

    .line 147
    iget-object v3, v9, Lkotlinx/coroutines/flow/n0$a;->d:Lkotlin/coroutines/Continuation;

    .line 149
    aput-object v3, v8, v15

    .line 151
    invoke-static {v14, v10, v11, v1}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 154
    iget-object v1, v9, Lkotlinx/coroutines/flow/n0$a;->c:Ljava/lang/Object;

    .line 156
    invoke-static {v14, v6, v7, v1}, Lkotlinx/coroutines/flow/o0;->d([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 159
    add-long v3, v6, p1

    .line 161
    if-ge v2, v5, :cond_6

    .line 163
    move v15, v2

    .line 164
    move-wide v6, v3

    .line 165
    goto :goto_4

    .line 166
    :cond_6
    move-wide v10, v3

    .line 167
    :goto_3
    move-object v9, v8

    .line 168
    goto :goto_5

    .line 169
    :cond_7
    move-wide/from16 v19, v3

    .line 171
    :goto_4
    add-long v10, v10, p1

    .line 173
    move-wide/from16 v1, v17

    .line 175
    move-wide/from16 v3, v19

    .line 177
    goto :goto_2

    .line 178
    :cond_8
    move-wide/from16 v17, v1

    .line 180
    move-wide/from16 v19, v3

    .line 182
    move-wide v10, v6

    .line 183
    goto :goto_3

    .line 184
    :cond_9
    move-wide/from16 v17, v1

    .line 186
    move-wide/from16 v19, v3

    .line 188
    move-wide/from16 p1, v6

    .line 190
    goto :goto_3

    .line 191
    :goto_5
    sub-long v1, v10, v17

    .line 193
    long-to-int v1, v1

    .line 194
    invoke-virtual {v0}, Lkotlinx/coroutines/flow/internal/a;->m()I

    .line 197
    move-result v2

    .line 198
    if-nez v2, :cond_a

    .line 200
    move-wide v3, v10

    .line 201
    goto :goto_6

    .line 202
    :cond_a
    move-wide/from16 v3, v19

    .line 204
    :goto_6
    iget-wide v5, v0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 206
    iget v2, v0, Lkotlinx/coroutines/flow/n0;->e:I

    .line 208
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 211
    move-result v1

    .line 212
    int-to-long v1, v1

    .line 213
    sub-long v1, v10, v1

    .line 215
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 218
    move-result-wide v1

    .line 219
    iget v5, v0, Lkotlinx/coroutines/flow/n0;->f:I

    .line 221
    if-nez v5, :cond_b

    .line 223
    cmp-long v5, v1, v12

    .line 225
    if-gez v5, :cond_b

    .line 227
    iget-object v5, v0, Lkotlinx/coroutines/flow/n0;->h:[Ljava/lang/Object;

    .line 229
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 232
    invoke-static {v5, v1, v2}, Lkotlinx/coroutines/flow/o0;->c([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 235
    move-result-object v5

    .line 236
    sget-object v6, Lkotlinx/coroutines/flow/o0;->a:Lkotlinx/coroutines/internal/x0;

    .line 238
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_b

    .line 244
    add-long v10, v10, p1

    .line 246
    add-long v1, v1, p1

    .line 248
    :cond_b
    move-wide v5, v10

    .line 249
    move-wide v7, v12

    .line 250
    invoke-direct/range {v0 .. v8}, Lkotlinx/coroutines/flow/n0;->Z(JJJJ)V

    .line 253
    invoke-direct {v0}, Lkotlinx/coroutines/flow/n0;->C()V

    .line 256
    array-length v1, v9

    .line 257
    if-nez v1, :cond_c

    .line 259
    const/4 v1, 0x1

    .line 260
    move/from16 v16, v1

    .line 262
    goto :goto_7

    .line 263
    :cond_c
    const/16 v16, 0x0

    .line 265
    :goto_7
    if-nez v16, :cond_d

    .line 267
    invoke-direct {v0, v9}, Lkotlinx/coroutines/flow/n0;->L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;

    .line 270
    move-result-object v1

    .line 271
    return-object v1

    .line 272
    :cond_d
    return-object v9
.end method

.method public b(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/channels/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/CoroutineContext;",
            "I",
            "Lkotlinx/coroutines/channels/j;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lkotlinx/coroutines/flow/o0;->e(Lkotlinx/coroutines/flow/m0;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final b0()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlinx/coroutines/flow/n0;->i:J

    .line 3
    iget-wide v2, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-gez v2, :cond_0

    .line 9
    iput-wide v0, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 11
    :cond_0
    return-wide v0
.end method

.method public collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lkotlinx/coroutines/flow/j;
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
            "Lkotlinx/coroutines/flow/j<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lkotlinx/coroutines/flow/n0;->D(Lkotlinx/coroutines/flow/n0;Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d()V
    .locals 10

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->M()J

    .line 5
    move-result-wide v2

    .line 6
    iget-wide v4, p0, Lkotlinx/coroutines/flow/n0;->j:J

    .line 8
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->M()J

    .line 11
    move-result-wide v6

    .line 12
    invoke-direct {p0}, Lkotlinx/coroutines/flow/n0;->R()J

    .line 15
    move-result-wide v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    move-object v1, p0

    .line 17
    :try_start_1
    invoke-direct/range {v1 .. v9}, Lkotlinx/coroutines/flow/n0;->Z(JJJJ)V

    .line 20
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :catchall_1
    move-exception v0

    .line 27
    move-object v1, p0

    .line 28
    :goto_0
    monitor-exit p0

    .line 29
    throw v0
.end method

.method public e(Ljava/lang/Object;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/flow/internal/b;->a:[Lkotlin/coroutines/Continuation;

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-direct {p0, p1}, Lkotlinx/coroutines/flow/n0;->V(Ljava/lang/Object;)Z

    .line 7
    move-result p1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-direct {p0, v0}, Lkotlinx/coroutines/flow/n0;->L([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;

    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    move p1, v1

    .line 20
    :goto_0
    monitor-exit p0

    .line 21
    array-length v2, v0

    .line 22
    :goto_1
    if-ge v1, v2, :cond_2

    .line 24
    aget-object v3, v0, v1

    .line 26
    if-eqz v3, :cond_1

    .line 28
    sget-object v4, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 30
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    invoke-interface {v3, v4}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 35
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    return p1

    .line 39
    :goto_2
    monitor-exit p0

    .line 40
    throw p1
.end method

.method public emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    invoke-static {p0, p1, p2}, Lkotlinx/coroutines/flow/n0;->I(Lkotlinx/coroutines/flow/n0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic i()Lkotlinx/coroutines/flow/internal/c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/flow/n0;->F()Lkotlinx/coroutines/flow/p0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic j(I)[Lkotlinx/coroutines/flow/internal/c;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/flow/n0;->G(I)[Lkotlinx/coroutines/flow/p0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
