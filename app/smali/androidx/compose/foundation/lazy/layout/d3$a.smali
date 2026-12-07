.class final Landroidx/compose/foundation/lazy/layout/d3$a;
.super Ljava/lang/Object;
.source "LazyLayoutPrefetchState.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/t1$b;
.implements Landroidx/compose/foundation/lazy/layout/f3;
.implements Landroidx/compose/foundation/lazy/layout/t1$c;


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/d3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/d3$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,973:1\n27#2,5:974\n27#2,5:979\n27#2,5:984\n27#2,5:989\n27#2,5:994\n27#2,5:999\n97#3,4:1004\n97#3,4:1009\n97#3,4:1013\n109#3,5:1017\n109#3,5:1022\n1#4:1008\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n*L\n604#1:974,5\n653#1:979,5\n659#1:984,5\n673#1:989,5\n686#1:994,5\n717#1:999,5\n789#1:1004,4\n804#1:1009,4\n808#1:1013,4\n811#1:1017,5\n821#1:1022,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B<\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fBF\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J-\u0010\'\u001a\u00020\u000b*\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J!\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0008\u0010$\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008+\u0010\u001dJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008,\u0010\u001bJ\u0019\u0010/\u001a\u000c\u0018\u00010-R\u00060\u0000R\u00020.H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00081\u0010\u001dJ\u000f\u00102\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00082\u0010\u001dJ\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u00085\u00106J\u0013\u00107\u001a\u00020\u0016*\u00020\u001fH\u0016\u00a2\u0006\u0004\u00087\u0010!J\u000f\u00109\u001a\u000208H\u0016\u00a2\u0006\u0004\u00089\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010?R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u0010@R\'\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\u0002\u0008\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010MR\u0016\u0010O\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010MR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010MR\u0018\u0010S\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010RR\u0016\u0010T\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010MR \u0010V\u001a\u000c\u0018\u00010-R\u00060\u0000R\u00020.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010UR\u0016\u0010W\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010MR\u0016\u0010\u0019\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010YR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010YR\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010MR\u0014\u0010`\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010_R\u0014\u0010a\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010>\u00a8\u0006b"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/d3$a;",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "Landroidx/compose/foundation/lazy/layout/t1$c;",
        "",
        "index",
        "Landroidx/compose/foundation/lazy/layout/e3;",
        "prefetchMetrics",
        "Landroidx/compose/foundation/lazy/layout/j3;",
        "priorityPrefetchScheduler",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onItemPremeasured",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/d3;ILandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "(Landroidx/compose/foundation/lazy/layout/d3;IJLandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "available",
        "average",
        "",
        "s",
        "(JJ)Z",
        "availableTimeNanos",
        "p",
        "(J)V",
        "t",
        "()V",
        "h",
        "Landroidx/compose/foundation/lazy/layout/g3;",
        "i",
        "(Landroidx/compose/foundation/lazy/layout/g3;)Z",
        "",
        "key",
        "contentType",
        "Landroidx/compose/foundation/lazy/layout/c;",
        "averages",
        "n",
        "(Landroidx/compose/foundation/lazy/layout/g3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/c;)V",
        "l",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        "k",
        "m",
        "Landroidx/compose/foundation/lazy/layout/d3$a$a;",
        "Landroidx/compose/foundation/lazy/layout/d3;",
        "q",
        "()Landroidx/compose/foundation/lazy/layout/d3$a$a;",
        "cancel",
        "c",
        "placeableIndex",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "(I)J",
        "d",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "I",
        "getIndex",
        "()I",
        "Landroidx/compose/foundation/lazy/layout/e3;",
        "Landroidx/compose/foundation/lazy/layout/j3;",
        "Lkotlin/jvm/functions/Function1;",
        "e",
        "Landroidx/compose/ui/unit/c;",
        "premeasureConstraints",
        "Landroidx/compose/ui/layout/m3$b;",
        "f",
        "Landroidx/compose/ui/layout/m3$b;",
        "precomposeHandle",
        "Landroidx/compose/ui/layout/m3$a;",
        "g",
        "Landroidx/compose/ui/layout/m3$a;",
        "pausedPrecomposition",
        "Z",
        "isMeasured",
        "isCanceled",
        "j",
        "isApplied",
        "Ljava/lang/Object;",
        "keyUsedForComposition",
        "hasResolvedNestedPrefetches",
        "Landroidx/compose/foundation/lazy/layout/d3$a$a;",
        "nestedPrefetchController",
        "isUrgent",
        "o",
        "J",
        "elapsedTimeNanos",
        "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;",
        "startTime",
        "r",
        "pauseRequested",
        "()Z",
        "isComposed",
        "placeablesCount",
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
        "SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,973:1\n27#2,5:974\n27#2,5:979\n27#2,5:984\n27#2,5:989\n27#2,5:994\n27#2,5:999\n97#3,4:1004\n97#3,4:1009\n97#3,4:1013\n109#3,5:1017\n109#3,5:1022\n1#4:1008\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n*L\n604#1:974,5\n653#1:979,5\n659#1:984,5\n673#1:989,5\n686#1:994,5\n717#1:999,5\n789#1:1004,4\n804#1:1009,4\n808#1:1013,4\n811#1:1017,5\n821#1:1022,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:Landroidx/compose/foundation/lazy/layout/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/lazy/layout/j3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/lazy/layout/t1$c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/unit/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/ui/layout/m3$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/ui/layout/m3$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Z

.field private i:Z

.field private j:Z

.field private k:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Z

.field private m:Landroidx/compose/foundation/lazy/layout/d3$a$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Z

.field private o:J

.field private p:J

.field private q:J

.field private r:Z

.field final synthetic s:Landroidx/compose/foundation/lazy/layout/d3;


# direct methods
.method private constructor <init>(Landroidx/compose/foundation/lazy/layout/d3;IJLandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Landroidx/compose/foundation/lazy/layout/e3;",
            "Landroidx/compose/foundation/lazy/layout/j3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/t1$c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p5

    move-object v4, p6

    move-object v5, p7

    .line 11
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/d3$a;-><init>(Landroidx/compose/foundation/lazy/layout/d3;ILandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V

    .line 12
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    move-result-object p1

    iput-object p1, v0, Landroidx/compose/foundation/lazy/layout/d3$a;->e:Landroidx/compose/ui/unit/c;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/d3;IJLandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/lazy/layout/d3$a;-><init>(Landroidx/compose/foundation/lazy/layout/d3;IJLandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/d3;ILandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p2    # I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/layout/e3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/lazy/layout/j3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/foundation/lazy/layout/e3;",
            "Landroidx/compose/foundation/lazy/layout/j3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/t1$c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->b:Landroidx/compose/foundation/lazy/layout/e3;

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->c:Landroidx/compose/foundation/lazy/layout/j3;

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->d:Lkotlin/jvm/functions/Function1;

    .line 8
    sget-object p1, Lkotlin/time/TimeSource$Monotonic;->b:Lkotlin/time/TimeSource$Monotonic;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    sget-object p1, Lkotlin/time/MonotonicTimeSource;->b:Lkotlin/time/MonotonicTimeSource;

    invoke-virtual {p1}, Lkotlin/time/MonotonicTimeSource;->e()J

    move-result-wide p1

    .line 10
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->q:J

    return-void
.end method

.method public static synthetic e(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/d3$a;->r(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/d3$a;->o(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/lazy/layout/d3$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 3
    return p0
.end method

.method private final h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/m3$a;->cancel()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v1}, Landroidx/compose/ui/layout/m3$b;->dispose()V

    .line 18
    :cond_1
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 20
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 22
    return-void
.end method

.method private final i(Landroidx/compose/foundation/lazy/layout/g3;)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    iget v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 7
    int-to-long v2, v2

    .line 8
    const-string v4, "compose:lazy:prefetch:execute:item"

    .line 10
    invoke-static {v4, v2, v3}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 13
    iget-object v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 15
    invoke-static {v2}, Landroidx/compose/foundation/lazy/layout/d3;->a(Landroidx/compose/foundation/lazy/layout/d3;)Landroidx/compose/foundation/lazy/layout/p0;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/p0;->d()Lkotlin/jvm/functions/Function0;

    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroidx/compose/foundation/lazy/layout/t0;

    .line 29
    iget-boolean v3, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 31
    const/4 v5, 0x0

    .line 32
    if-nez v3, :cond_e

    .line 34
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/layout/t0;->a()I

    .line 37
    move-result v3

    .line 38
    iget v6, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 40
    if-ltz v6, :cond_e

    .line 42
    if-ge v6, v3, :cond_e

    .line 44
    invoke-interface {v2, v6}, Landroidx/compose/foundation/lazy/layout/t0;->g0(I)Ljava/lang/Object;

    .line 47
    move-result-object v3

    .line 48
    iget-object v6, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->k:Ljava/lang/Object;

    .line 50
    if-eqz v6, :cond_0

    .line 52
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v6

    .line 56
    if-nez v6, :cond_0

    .line 58
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->h()V

    .line 61
    return v5

    .line 62
    :cond_0
    iget v6, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 64
    invoke-interface {v2, v6}, Landroidx/compose/foundation/lazy/layout/t0;->i0(I)Ljava/lang/Object;

    .line 67
    move-result-object v2

    .line 68
    iget-object v6, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->b:Landroidx/compose/foundation/lazy/layout/e3;

    .line 70
    invoke-virtual {v6, v2}, Landroidx/compose/foundation/lazy/layout/e3;->a(Ljava/lang/Object;)Landroidx/compose/foundation/lazy/layout/c;

    .line 73
    move-result-object v6

    .line 74
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->j()Z

    .line 77
    move-result v7

    .line 78
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/g3;->a()J

    .line 81
    move-result-wide v8

    .line 82
    invoke-direct {v1, v8, v9}, Landroidx/compose/foundation/lazy/layout/d3$a;->p(J)V

    .line 85
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->j()Z

    .line 88
    move-result v8

    .line 89
    const/4 v9, 0x1

    .line 90
    if-nez v8, :cond_3

    .line 92
    sget-boolean v8, Landroidx/compose/foundation/k2;->e:Z

    .line 94
    const-string v10, "compose:lazy:prefetch:compose"

    .line 96
    if-eqz v8, :cond_1

    .line 98
    iget-wide v11, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 100
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->i()J

    .line 103
    move-result-wide v13

    .line 104
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->h()J

    .line 107
    move-result-wide v15

    .line 108
    add-long/2addr v13, v15

    .line 109
    invoke-direct {v1, v11, v12, v13, v14}, Landroidx/compose/foundation/lazy/layout/d3$a;->s(JJ)Z

    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_2

    .line 115
    invoke-static {v10}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 118
    :try_start_0
    invoke-direct {v1, v0, v3, v2, v6}, Landroidx/compose/foundation/lazy/layout/d3$a;->n(Landroidx/compose/foundation/lazy/layout/g3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/c;)V

    .line 121
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 126
    goto :goto_0

    .line 127
    :catchall_0
    move-exception v0

    .line 128
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 131
    throw v0

    .line 132
    :cond_1
    iget-wide v11, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 134
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->e()J

    .line 137
    move-result-wide v13

    .line 138
    invoke-direct {v1, v11, v12, v13, v14}, Landroidx/compose/foundation/lazy/layout/d3$a;->s(JJ)Z

    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_2

    .line 144
    invoke-static {v10}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 147
    :try_start_1
    invoke-direct {v1, v3, v2}, Landroidx/compose/foundation/lazy/layout/d3$a;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 152
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 155
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 158
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 160
    invoke-virtual {v6, v2, v3}, Landroidx/compose/foundation/lazy/layout/c;->k(J)V

    .line 163
    goto :goto_0

    .line 164
    :catchall_1
    move-exception v0

    .line 165
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 168
    throw v0

    .line 169
    :cond_2
    :goto_0
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->j()Z

    .line 172
    move-result v2

    .line 173
    if-nez v2, :cond_3

    .line 175
    goto/16 :goto_5

    .line 177
    :cond_3
    iget-object v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 179
    if-eqz v2, :cond_4

    .line 181
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 183
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->d()J

    .line 186
    move-result-wide v10

    .line 187
    invoke-direct {v1, v2, v3, v10, v11}, Landroidx/compose/foundation/lazy/layout/d3$a;->s(JJ)Z

    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_b

    .line 193
    const-string v2, "compose:lazy:prefetch:apply"

    .line 195
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 198
    :try_start_2
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->k()V

    .line 201
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 203
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 206
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 209
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 211
    invoke-virtual {v6, v2, v3}, Landroidx/compose/foundation/lazy/layout/c;->j(J)V

    .line 214
    goto :goto_1

    .line 215
    :catchall_2
    move-exception v0

    .line 216
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 219
    throw v0

    .line 220
    :cond_4
    :goto_1
    iget-boolean v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->l:Z

    .line 222
    if-nez v2, :cond_5

    .line 224
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 226
    const-wide/16 v10, 0x0

    .line 228
    cmp-long v2, v2, v10

    .line 230
    if-lez v2, :cond_b

    .line 232
    const-string v2, "compose:lazy:prefetch:resolve-nested"

    .line 234
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 237
    :try_start_3
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->q()Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 240
    move-result-object v2

    .line 241
    iput-object v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 243
    iput-boolean v9, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->l:Z

    .line 245
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 247
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 250
    goto :goto_2

    .line 251
    :catchall_3
    move-exception v0

    .line 252
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 255
    throw v0

    .line 256
    :cond_5
    :goto_2
    iget-object v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 258
    if-eqz v2, :cond_6

    .line 260
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->g()I

    .line 263
    move-result v3

    .line 264
    iget-boolean v8, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->n:Z

    .line 266
    invoke-virtual {v2, v0, v3, v8}, Landroidx/compose/foundation/lazy/layout/d3$a$a;->c(Landroidx/compose/foundation/lazy/layout/g3;IZ)Z

    .line 269
    move-result v0

    .line 270
    goto :goto_3

    .line 271
    :cond_6
    move v0, v5

    .line 272
    :goto_3
    if-eqz v0, :cond_7

    .line 274
    goto :goto_5

    .line 275
    :cond_7
    iget-object v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 277
    if-eqz v0, :cond_8

    .line 279
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/d3$a$a;->d()Z

    .line 282
    move-result v0

    .line 283
    if-ne v0, v9, :cond_8

    .line 285
    move v0, v9

    .line 286
    goto :goto_4

    .line 287
    :cond_8
    move v0, v5

    .line 288
    :goto_4
    if-eqz v0, :cond_9

    .line 290
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 293
    iget v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 295
    int-to-long v2, v0

    .line 296
    invoke-static {v4, v2, v3}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 299
    iget-object v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 301
    if-eqz v0, :cond_9

    .line 303
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/lazy/layout/d3$a$a;->e(Z)V

    .line 306
    :cond_9
    iget-object v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->e:Landroidx/compose/ui/unit/c;

    .line 308
    iget-boolean v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->h:Z

    .line 310
    if-nez v2, :cond_c

    .line 312
    if-eqz v0, :cond_c

    .line 314
    iget-object v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 316
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/d3;->g()Z

    .line 319
    move-result v2

    .line 320
    if-eqz v2, :cond_a

    .line 322
    if-nez v7, :cond_a

    .line 324
    goto :goto_5

    .line 325
    :cond_a
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 327
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->f()J

    .line 330
    move-result-wide v7

    .line 331
    invoke-direct {v1, v2, v3, v7, v8}, Landroidx/compose/foundation/lazy/layout/d3$a;->s(JJ)Z

    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_b

    .line 337
    const-string v2, "compose:lazy:prefetch:measure"

    .line 339
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 342
    :try_start_4
    invoke-virtual {v0}, Landroidx/compose/ui/unit/c;->x()J

    .line 345
    move-result-wide v2

    .line 346
    invoke-direct {v1, v2, v3}, Landroidx/compose/foundation/lazy/layout/d3$a;->m(J)V

    .line 349
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 351
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 354
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 357
    iget-wide v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 359
    invoke-virtual {v6, v2, v3}, Landroidx/compose/foundation/lazy/layout/c;->l(J)V

    .line 362
    iget-object v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->d:Lkotlin/jvm/functions/Function1;

    .line 364
    if-eqz v0, :cond_c

    .line 366
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    goto :goto_6

    .line 370
    :catchall_4
    move-exception v0

    .line 371
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 374
    throw v0

    .line 375
    :cond_b
    :goto_5
    return v9

    .line 376
    :cond_c
    :goto_6
    iget-object v0, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->m:Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 378
    iget-boolean v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->h:Z

    .line 380
    if-eqz v2, :cond_d

    .line 382
    iget-boolean v2, v1, Landroidx/compose/foundation/lazy/layout/d3$a;->l:Z

    .line 384
    if-eqz v2, :cond_d

    .line 386
    if-eqz v0, :cond_d

    .line 388
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/d3$a$a;->a()I

    .line 391
    move-result v2

    .line 392
    invoke-virtual {v6, v2}, Landroidx/compose/foundation/lazy/layout/c;->m(I)V

    .line 395
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/d3$a$a;->b()I

    .line 398
    move-result v0

    .line 399
    if-ge v0, v2, :cond_d

    .line 401
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/c;->c()V

    .line 404
    :cond_d
    return v5

    .line 405
    :cond_e
    invoke-direct {v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->h()V

    .line 408
    return v5
.end method

.method private final j()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->j:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/layout/m3$a;->b()Z

    .line 13
    move-result v0

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_1
    :goto_0
    return v1
.end method

.method private final k()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/m3$a;->apply()Landroidx/compose/ui/layout/m3$b;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->j:Z

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 20
    const-string v1, "Nothing to apply!"

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0
.end method

.method private final l(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "Request was already composed!"

    .line 13
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 18
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/d3;->a(Landroidx/compose/foundation/lazy/layout/d3;)Landroidx/compose/foundation/lazy/layout/p0;

    .line 21
    move-result-object v0

    .line 22
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 24
    invoke-virtual {v0, v2, p1, p2}, Landroidx/compose/foundation/lazy/layout/p0;->b(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 27
    move-result-object p2

    .line 28
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->k:Ljava/lang/Object;

    .line 30
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 32
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/d3;->b(Landroidx/compose/foundation/lazy/layout/d3;)Landroidx/compose/ui/layout/m3;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/layout/m3;->j(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$b;

    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 42
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->j:Z

    .line 44
    return-void
.end method

.method private final m(J)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "Callers should check whether the request is still valid before calling performMeasure()"

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 10
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->h:Z

    .line 12
    if-eqz v0, :cond_1

    .line 14
    const-string v0, "Request was already measured!"

    .line 16
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->h:Z

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 24
    if-eqz v0, :cond_3

    .line 26
    invoke-interface {v0}, Landroidx/compose/ui/layout/m3$b;->a()I

    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    :goto_0
    if-ge v2, v1, :cond_2

    .line 33
    invoke-interface {v0, v2, p1, p2}, Landroidx/compose/ui/layout/m3$b;->d(IJ)V

    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-void

    .line 40
    :cond_3
    const-string p1, "performComposition() must be called before performMeasure()"

    .line 42
    invoke-static {p1}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 45
    move-result-object p1

    .line 46
    throw p1
.end method

.method private final n(Landroidx/compose/foundation/lazy/layout/g3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 3
    if-nez p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 7
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/d3;->a(Landroidx/compose/foundation/lazy/layout/d3;)Landroidx/compose/foundation/lazy/layout/p0;

    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 13
    invoke-virtual {v0, v1, p2, p3}, Landroidx/compose/foundation/lazy/layout/p0;->b(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 16
    move-result-object p3

    .line 17
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/d3;->b(Landroidx/compose/foundation/lazy/layout/d3;)Landroidx/compose/ui/layout/m3;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2, p3}, Landroidx/compose/ui/layout/m3;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$a;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->g:Landroidx/compose/ui/layout/m3$a;

    .line 27
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->k:Ljava/lang/Object;

    .line 29
    :cond_0
    const/4 p2, 0x0

    .line 30
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 32
    :goto_0
    invoke-interface {p1}, Landroidx/compose/ui/layout/m3$a;->b()Z

    .line 35
    move-result p2

    .line 36
    if-nez p2, :cond_1

    .line 38
    iget-boolean p2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 40
    if-nez p2, :cond_1

    .line 42
    new-instance p2, Landroidx/compose/foundation/lazy/layout/c3;

    .line 44
    invoke-direct {p2, p0, p4}, Landroidx/compose/foundation/lazy/layout/c3;-><init>(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)V

    .line 47
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/m3$a;->c(Landroidx/compose/runtime/p7;)Z

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 54
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 56
    if-eqz p1, :cond_2

    .line 58
    iget-wide p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 60
    invoke-virtual {p4, p1, p2}, Landroidx/compose/foundation/lazy/layout/c;->n(J)V

    .line 63
    return-void

    .line 64
    :cond_2
    iget-wide p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 66
    invoke-virtual {p4, p1, p2}, Landroidx/compose/foundation/lazy/layout/c;->o(J)V

    .line 69
    return-void
.end method

.method private static final o(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)Z
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/d3$a;->t()V

    .line 8
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 10
    invoke-virtual {p1, v0, v1}, Landroidx/compose/foundation/lazy/layout/c;->o(J)V

    .line 13
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 15
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/c;->i()J

    .line 18
    move-result-wide v2

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/c;->h()J

    .line 22
    move-result-wide v4

    .line 23
    add-long/2addr v4, v2

    .line 24
    invoke-direct {p0, v0, v1, v4, v5}, Landroidx/compose/foundation/lazy/layout/d3$a;->s(JJ)Z

    .line 27
    move-result p1

    .line 28
    xor-int/lit8 p1, p1, 0x1

    .line 30
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 32
    :cond_0
    iget-boolean p0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->r:Z

    .line 34
    return p0
.end method

.method private final p(J)V
    .locals 2

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 3
    sget-object v0, Lkotlin/time/TimeSource$Monotonic;->b:Lkotlin/time/TimeSource$Monotonic;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    sget-object v0, Lkotlin/time/MonotonicTimeSource;->b:Lkotlin/time/MonotonicTimeSource;

    .line 10
    invoke-virtual {v0}, Lkotlin/time/MonotonicTimeSource;->e()J

    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->q:J

    .line 16
    const-wide/16 v0, 0x0

    .line 18
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 20
    const-string v0, "compose:lazy:prefetch:available_time_nanos"

    .line 22
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 25
    return-void
.end method

.method private final q()Landroidx/compose/foundation/lazy/layout/d3$a$a;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 10
    new-instance v2, Landroidx/compose/foundation/lazy/layout/b3;

    .line 12
    invoke-direct {v2, v1}, Landroidx/compose/foundation/lazy/layout/b3;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 15
    const-string v3, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    .line 17
    invoke-interface {v0, v3, v2}, Landroidx/compose/ui/layout/m3$b;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 20
    iget-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 22
    check-cast v0, Ljava/util/List;

    .line 24
    if-eqz v0, :cond_0

    .line 26
    new-instance v1, Landroidx/compose/foundation/lazy/layout/d3$a$a;

    .line 28
    invoke-direct {v1, p0, v0}, Landroidx/compose/foundation/lazy/layout/d3$a$a;-><init>(Landroidx/compose/foundation/lazy/layout/d3$a;Ljava/util/List;)V

    .line 31
    return-object v1

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    return-object v0

    .line 34
    :cond_1
    const-string v0, "Should precompose before resolving nested prefetch states"

    .line 36
    invoke-static {v0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 39
    move-result-object v0

    .line 40
    throw v0
.end method

.method private static final r(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;
    .locals 1

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/foundation/lazy/layout/p3;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/p3;->gc()Landroidx/compose/foundation/lazy/layout/t1;

    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 14
    check-cast v0, Ljava/util/List;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    filled-new-array {p1}, [Landroidx/compose/foundation/lazy/layout/t1;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 29
    move-result-object v0

    .line 30
    :goto_0
    iput-object v0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 32
    sget-object p0, Landroidx/compose/ui/node/r2$a$a;->SkipSubtreeAndContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 34
    return-object p0
.end method

.method private final s(JJ)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide/16 p3, 0x0

    .line 7
    :cond_0
    cmp-long p1, p1, p3

    .line 9
    if-lez p1, :cond_1

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_1
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private final t()V
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/time/TimeSource$Monotonic;->b:Lkotlin/time/TimeSource$Monotonic;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v0, Lkotlin/time/MonotonicTimeSource;->b:Lkotlin/time/MonotonicTimeSource;

    .line 8
    invoke-virtual {v0}, Lkotlin/time/MonotonicTimeSource;->e()J

    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->q:J

    .line 14
    invoke-static {v0, v1, v2, v3}, Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;->n(JJ)J

    .line 17
    move-result-wide v2

    .line 18
    invoke-static {v2, v3}, Lkotlin/time/Duration;->w(J)J

    .line 21
    move-result-wide v2

    .line 22
    iput-wide v2, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->p:J

    .line 24
    iget-wide v4, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 26
    sub-long/2addr v4, v2

    .line 27
    iput-wide v4, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->o:J

    .line 29
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->q:J

    .line 31
    const-string v0, "compose:lazy:prefetch:available_time_nanos"

    .line 33
    invoke-static {v0, v4, v5}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 36
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/m3$b;->a()I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public b(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->f:Landroidx/compose/ui/layout/m3$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/compose/ui/layout/m3$b;->b(I)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->n:Z

    .line 4
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/d3$a;->h()V

    .line 11
    :cond_0
    return-void
.end method

.method public d(Landroidx/compose/foundation/lazy/layout/g3;)Z
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/g3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->s:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/d3;->c(Landroidx/compose/foundation/lazy/layout/d3;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->n:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    const-string v0, "compose:lazy:prefetch:execute:urgent"

    .line 17
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 20
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/d3$a;->i(Landroidx/compose/foundation/lazy/layout/g3;)Z

    .line 23
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 32
    throw p1

    .line 33
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/d3$a;->i(Landroidx/compose/foundation/lazy/layout/g3;)Z

    .line 36
    move-result p1

    .line 37
    :goto_0
    const-string v0, "compose:lazy:prefetch:execute:item"

    .line 39
    const-wide/16 v1, -0x1

    .line 41
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 44
    return p1
.end method

.method public getIndex()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "HandleAndRequestImpl { index = "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->a:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", constraints = "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->e:Landroidx/compose/ui/unit/c;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", isComposed = "

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/d3$a;->j()Z

    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 35
    const-string v1, ", isMeasured = "

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->h:Z

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ", isCanceled = "

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/d3$a;->i:Z

    .line 52
    const-string v2, " }"

    .line 54
    invoke-static {v0, v1, v2}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    return-object v0
.end method
