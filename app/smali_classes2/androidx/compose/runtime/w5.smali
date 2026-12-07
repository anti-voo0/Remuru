.class public final Landroidx/compose/runtime/w5;
.super Ljava/lang/Object;
.source "PausableComposition.kt"

# interfaces
.implements Landroidx/compose/runtime/v5;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/w5$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,592:1\n351#1:594\n352#1:597\n354#1:599\n351#1:600\n352#1:603\n354#1:605\n351#1:606\n352#1:609\n354#1:611\n351#1:612\n352#1:615\n354#1:617\n351#1:618\n352#1:621\n354#1:623\n351#1:624\n352#1:627\n354#1:629\n1#2:593\n49#3,2:595\n52#3:598\n49#3,2:601\n52#3:604\n49#3,2:607\n52#3:610\n49#3,2:613\n52#3:616\n49#3,2:619\n52#3:622\n49#3,2:625\n52#3:628\n49#3,4:635\n45#4,3:630\n49#4:634\n33#5:633\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n*L\n245#1:594\n245#1:597\n245#1:599\n252#1:600\n252#1:603\n252#1:605\n263#1:606\n263#1:609\n263#1:611\n263#1:612\n263#1:615\n263#1:617\n297#1:618\n297#1:621\n297#1:623\n330#1:624\n330#1:627\n330#1:629\n245#1:595,2\n245#1:598\n252#1:601,2\n252#1:604\n263#1:607,2\n263#1:610\n263#1:613,2\n263#1:616\n297#1:619,2\n297#1:622\n330#1:625,2\n330#1:628\n351#1:635,4\n334#1:630,3\n334#1:634\n335#1:633\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u0001B`\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\u0010\u0012\u001a\u0006\u0012\u0002\u0008\u00030\u0011\u0012\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J \u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0082\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008$\u0010\u0019J\u000f\u0010%\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008%\u0010\u0019J\u000f\u0010&\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008&\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\'\u001a\u0004\u0008(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010.\u001a\u0004\u0008/\u00100R\"\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\r8\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u001b\u0010\u0012\u001a\u0006\u0012\u0002\u0008\u00030\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00109\u001a\u0004\u00085\u0010:R\u001b\u0010\u0015\u001a\u00060\u0013j\u0002`\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010;\u001a\u0004\u0008<\u0010=R&\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u001b0>j\u0008\u0012\u0004\u0012\u00020\u001b`?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010@R\u0016\u0010D\u001a\u00020B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010CR\u001c\u0010H\u001a\u0008\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010GR\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\"\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130O8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010P\u001a\u0004\u0008J\u0010QR\u0014\u0010T\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u00108R\u0014\u0010U\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008*\u00108R\u0014\u0010V\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u00108R\u0014\u0010W\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008W\u00108\u00a8\u0006X"
    }
    d2 = {
        "Landroidx/compose/runtime/w5;",
        "Landroidx/compose/runtime/v5;",
        "Landroidx/compose/runtime/p0;",
        "composition",
        "Landroidx/compose/runtime/m0;",
        "context",
        "Landroidx/compose/runtime/e3;",
        "composer",
        "",
        "Landroidx/compose/runtime/f7;",
        "abandonSet",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "",
        "reusable",
        "Landroidx/compose/runtime/h;",
        "applier",
        "",
        "Landroidx/compose/runtime/platform/SynchronizedObject;",
        "lock",
        "<init>",
        "(Landroidx/compose/runtime/p0;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/e3;Ljava/util/Set;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/h;Ljava/lang/Object;)V",
        "o",
        "()V",
        "a",
        "Landroidx/compose/runtime/x5;",
        "from",
        "to",
        "q",
        "(Landroidx/compose/runtime/x5;Landroidx/compose/runtime/x5;)V",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "c",
        "(Landroidx/compose/runtime/p7;)Z",
        "apply",
        "cancel",
        "p",
        "Landroidx/compose/runtime/p0;",
        "g",
        "()Landroidx/compose/runtime/p0;",
        "b",
        "Landroidx/compose/runtime/m0;",
        "i",
        "()Landroidx/compose/runtime/m0;",
        "Landroidx/compose/runtime/e3;",
        "f",
        "()Landroidx/compose/runtime/e3;",
        "d",
        "Lkotlin/jvm/functions/Function2;",
        "h",
        "()Lkotlin/jvm/functions/Function2;",
        "e",
        "Z",
        "m",
        "()Z",
        "Landroidx/compose/runtime/h;",
        "()Landroidx/compose/runtime/h;",
        "Ljava/lang/Object;",
        "j",
        "()Ljava/lang/Object;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "Landroidx/compose/runtime/internal/AtomicReference;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "state",
        "",
        "J",
        "owningThread",
        "Landroidx/collection/j3;",
        "Landroidx/compose/runtime/m6;",
        "Landroidx/collection/j3;",
        "invalidScopes",
        "Landroidx/compose/runtime/internal/v0;",
        "k",
        "Landroidx/compose/runtime/internal/v0;",
        "l",
        "()Landroidx/compose/runtime/internal/v0;",
        "rememberManager",
        "Landroidx/compose/runtime/d7;",
        "Landroidx/compose/runtime/d7;",
        "()Landroidx/compose/runtime/d7;",
        "pausableApplier",
        "n",
        "isRecomposing",
        "isComplete",
        "isApplied",
        "isCancelled",
        "runtime"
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
        "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,592:1\n351#1:594\n352#1:597\n354#1:599\n351#1:600\n352#1:603\n354#1:605\n351#1:606\n352#1:609\n354#1:611\n351#1:612\n352#1:615\n354#1:617\n351#1:618\n352#1:621\n354#1:623\n351#1:624\n352#1:627\n354#1:629\n1#2:593\n49#3,2:595\n52#3:598\n49#3,2:601\n52#3:604\n49#3,2:607\n52#3:610\n49#3,2:613\n52#3:616\n49#3,2:619\n52#3:622\n49#3,2:625\n52#3:628\n49#3,4:635\n45#4,3:630\n49#4:634\n33#5:633\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n*L\n245#1:594\n245#1:597\n245#1:599\n252#1:600\n252#1:603\n252#1:605\n263#1:606\n263#1:609\n263#1:611\n263#1:612\n263#1:615\n263#1:617\n297#1:618\n297#1:621\n297#1:623\n330#1:624\n330#1:627\n330#1:629\n245#1:595,2\n245#1:598\n252#1:601,2\n252#1:604\n263#1:607,2\n263#1:610\n263#1:613,2\n263#1:616\n297#1:619,2\n297#1:622\n330#1:625,2\n330#1:628\n351#1:635,4\n334#1:630,3\n334#1:634\n335#1:633\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Z

.field private final f:Landroidx/compose/runtime/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/h<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Landroidx/compose/runtime/x5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:J

.field private j:Landroidx/collection/j3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/m6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/internal/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/d7;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d7<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/p0;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/e3;Ljava/util/Set;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/h;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/p0;",
            "Landroidx/compose/runtime/m0;",
            "Landroidx/compose/runtime/e3;",
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/f7;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/w5;->b:Landroidx/compose/runtime/m0;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/w5;->c:Landroidx/compose/runtime/e3;

    .line 10
    iput-object p5, p0, Landroidx/compose/runtime/w5;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-boolean p6, p0, Landroidx/compose/runtime/w5;->e:Z

    .line 14
    iput-object p7, p0, Landroidx/compose/runtime/w5;->f:Landroidx/compose/runtime/h;

    .line 16
    iput-object p8, p0, Landroidx/compose/runtime/w5;->g:Ljava/lang/Object;

    .line 18
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    sget-object p2, Landroidx/compose/runtime/x5;->InitialPending:Landroidx/compose/runtime/x5;

    .line 22
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 25
    iput-object p1, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    invoke-static {}, Landroidx/compose/runtime/internal/c1;->a()J

    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, p0, Landroidx/compose/runtime/w5;->i:J

    .line 33
    invoke-static {}, Landroidx/collection/k3;->a()Landroidx/collection/j3;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;

    .line 39
    new-instance p1, Landroidx/compose/runtime/internal/v0;

    .line 41
    invoke-direct {p1}, Landroidx/compose/runtime/internal/v0;-><init>()V

    .line 44
    invoke-virtual {p3}, Landroidx/compose/runtime/e3;->I0()Landroidx/compose/runtime/tooling/n;

    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p4, p2}, Landroidx/compose/runtime/internal/v0;->r(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;)V

    .line 51
    iput-object p1, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 53
    new-instance p1, Landroidx/compose/runtime/d7;

    .line 55
    invoke-interface {p7}, Landroidx/compose/runtime/h;->a()Ljava/lang/Object;

    .line 58
    move-result-object p2

    .line 59
    invoke-direct {p1, p2}, Landroidx/compose/runtime/d7;-><init>(Ljava/lang/Object;)V

    .line 62
    iput-object p1, p0, Landroidx/compose/runtime/w5;->l:Landroidx/compose/runtime/d7;

    .line 64
    return-void
.end method

.method private final a()V
    .locals 6

    .prologue
    .line 1
    const-string v0, "PausedComposition:applyChanges"

    .line 3
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/compose/runtime/w5;->g:Ljava/lang/Object;

    .line 13
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    const/4 v2, 0x0

    .line 15
    :try_start_1
    iget-object v3, p0, Landroidx/compose/runtime/w5;->l:Landroidx/compose/runtime/d7;

    .line 17
    iget-object v4, p0, Landroidx/compose/runtime/w5;->f:Landroidx/compose/runtime/h;

    .line 19
    const-string v5, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"

    .line 21
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    iget-object v5, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 26
    invoke-virtual {v3, v4, v5}, Landroidx/compose/runtime/d7;->q(Landroidx/compose/runtime/h;Landroidx/compose/runtime/internal/v0;)V

    .line 29
    iget-object v3, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 31
    invoke-virtual {v3}, Landroidx/compose/runtime/internal/v0;->m()V

    .line 34
    iget-object v3, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/runtime/internal/v0;->n()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 39
    :try_start_2
    iget-object v3, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 41
    invoke-virtual {v3}, Landroidx/compose/runtime/internal/v0;->j()V

    .line 44
    iget-object v3, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 46
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/p0;->Z(Landroidx/collection/j3;)V

    .line 49
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    goto :goto_1

    .line 61
    :catchall_1
    move-exception v1

    .line 62
    goto :goto_0

    .line 63
    :catchall_2
    move-exception v1

    .line 64
    :try_start_4
    iget-object v3, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 66
    invoke-virtual {v3}, Landroidx/compose/runtime/internal/v0;->j()V

    .line 69
    iget-object v3, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 71
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/p0;->Z(Landroidx/collection/j3;)V

    .line 74
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 75
    :goto_0
    :try_start_5
    monitor-exit v0

    .line 76
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 77
    :goto_1
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 79
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 85
    throw v0
.end method

.method private final o()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 3
    sget-object v1, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    const-string v3, "Unexpected state change from: "

    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v0, " to: "

    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const/16 v0, 0x2e

    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 43
    :cond_0
    return-void
.end method

.method private final q(Landroidx/compose/runtime/x5;Landroidx/compose/runtime/x5;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    const-string v1, "Unexpected state change from: "

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    const-string p1, " to: "

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const/16 p1, 0x2e

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 39
    :cond_0
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "Unexpected state change from: "

    .line 3
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroidx/compose/runtime/x5;

    .line 11
    sget-object v2, Landroidx/compose/runtime/w5$a;->a:[I

    .line 13
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result v1

    .line 17
    aget v1, v2, v1

    .line 19
    packed-switch v1, :pswitch_data_0

    .line 22
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 24
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 27
    throw v0

    .line 28
    :catch_0
    move-exception v0

    .line 29
    goto :goto_0

    .line 30
    :pswitch_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 32
    const-string v1, "The paused composition is invalid because of a previous exception"

    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v0

    .line 38
    :pswitch_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 40
    const-string v1, "The paused composition has been cancelled"

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v0

    .line 46
    :pswitch_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 48
    const-string v1, "The paused composition has already been applied"

    .line 50
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw v0

    .line 54
    :pswitch_3
    invoke-direct {p0}, Landroidx/compose/runtime/w5;->a()V

    .line 57
    sget-object v1, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 59
    sget-object v2, Landroidx/compose/runtime/x5;->Applied:Landroidx/compose/runtime/x5;

    .line 61
    iget-object v3, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 63
    invoke-static {v3, v1, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_0

    .line 69
    new-instance v3, Ljava/lang/StringBuilder;

    .line 71
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    const-string v0, " to: "

    .line 79
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    const/16 v0, 0x2e

    .line 87
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 97
    :cond_0
    return-void

    .line 98
    :pswitch_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    const-string v1, "The paused composition has not completed yet"

    .line 102
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    :goto_0
    iget-object v1, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 108
    sget-object v2, Landroidx/compose/runtime/x5;->Invalid:Landroidx/compose/runtime/x5;

    .line 110
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 113
    throw v0

    .line 19
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/x5;

    .line 9
    sget-object v1, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 14
    move-result v0

    .line 15
    if-ltz v0, :cond_0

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

.method public c(Landroidx/compose/runtime/p7;)Z
    .locals 10
    .param p1    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/x5;

    .line 9
    sget-object v1, Landroidx/compose/runtime/w5$a;->a:[I

    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    const/16 v1, 0x2e

    .line 19
    const-string v2, " to: "

    .line 21
    const-string v3, "Unexpected state change from: "

    .line 23
    packed-switch v0, :pswitch_data_0

    .line 26
    :try_start_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 28
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 31
    throw p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto/16 :goto_1

    .line 35
    :pswitch_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    const-string v0, "The paused composition is invalid because of a previous exception"

    .line 39
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    throw p1

    .line 43
    :pswitch_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string v0, "The paused composition has been cancelled"

    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :pswitch_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    const-string v0, "The paused composition has been applied"

    .line 55
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p1

    .line 59
    :pswitch_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    const-string v0, "Pausable composition is complete and apply() should be applied"

    .line 63
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p1

    .line 67
    :pswitch_4
    const-string p1, "Recursive call to resume()"

    .line 69
    invoke-static {p1}, Landroidx/compose/runtime/j0;->e(Ljava/lang/String;)Ljava/lang/Void;

    .line 72
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 74
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 77
    throw p1

    .line 78
    :pswitch_5
    sget-object v0, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 80
    sget-object v4, Landroidx/compose/runtime/x5;->Recomposing:Landroidx/compose/runtime/x5;

    .line 82
    iget-object v5, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 84
    invoke-static {v5, v0, v4}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    move-result v5

    .line 88
    if-nez v5, :cond_0

    .line 90
    new-instance v5, Ljava/lang/StringBuilder;

    .line 92
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 107
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    move-result-object v5

    .line 111
    invoke-static {v5}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 114
    :cond_0
    iget-wide v5, p0, Landroidx/compose/runtime/w5;->i:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 116
    :try_start_2
    invoke-static {}, Landroidx/compose/runtime/internal/c1;->a()J

    .line 119
    move-result-wide v7

    .line 120
    iput-wide v7, p0, Landroidx/compose/runtime/w5;->i:J

    .line 122
    iget-object v7, p0, Landroidx/compose/runtime/w5;->b:Landroidx/compose/runtime/m0;

    .line 124
    iget-object v8, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 126
    iget-object v9, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;

    .line 128
    invoke-virtual {v7, v8, p1, v9}, Landroidx/compose/runtime/m0;->s(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;

    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    :try_start_3
    iput-wide v5, p0, Landroidx/compose/runtime/w5;->i:J

    .line 136
    iget-object p1, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 138
    invoke-static {p1, v4, v0}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    move-result p1

    .line 142
    if-nez p1, :cond_1

    .line 144
    new-instance p1, Ljava/lang/StringBuilder;

    .line 146
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    move-result-object p1

    .line 165
    invoke-static {p1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 168
    :cond_1
    iget-object p1, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;

    .line 170
    invoke-virtual {p1}, Landroidx/collection/j3;->r()Z

    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_6

    .line 176
    invoke-direct {p0}, Landroidx/compose/runtime/w5;->o()V

    .line 179
    goto :goto_0

    .line 180
    :catchall_0
    move-exception p1

    .line 181
    iput-wide v5, p0, Landroidx/compose/runtime/w5;->i:J

    .line 183
    sget-object v0, Landroidx/compose/runtime/x5;->Recomposing:Landroidx/compose/runtime/x5;

    .line 185
    sget-object v4, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 187
    iget-object v5, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 189
    invoke-static {v5, v0, v4}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 192
    move-result v5

    .line 193
    if-nez v5, :cond_2

    .line 195
    new-instance v5, Ljava/lang/StringBuilder;

    .line 197
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 200
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 203
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 209
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 212
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 219
    :cond_2
    throw p1

    .line 220
    :pswitch_6
    iget-boolean v0, p0, Landroidx/compose/runtime/w5;->e:Z

    .line 222
    if-eqz v0, :cond_3

    .line 224
    iget-object v0, p0, Landroidx/compose/runtime/w5;->c:Landroidx/compose/runtime/e3;

    .line 226
    invoke-virtual {v0}, Landroidx/compose/runtime/e3;->S0()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 229
    :cond_3
    :try_start_4
    iget-object v0, p0, Landroidx/compose/runtime/w5;->b:Landroidx/compose/runtime/m0;

    .line 231
    iget-object v4, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 233
    iget-object v5, p0, Landroidx/compose/runtime/w5;->d:Lkotlin/jvm/functions/Function2;

    .line 235
    invoke-virtual {v0, v4, p1, v5}, Landroidx/compose/runtime/m0;->b(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;

    .line 238
    move-result-object p1

    .line 239
    iput-object p1, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 241
    :try_start_5
    iget-boolean p1, p0, Landroidx/compose/runtime/w5;->e:Z

    .line 243
    if-eqz p1, :cond_4

    .line 245
    iget-object p1, p0, Landroidx/compose/runtime/w5;->c:Landroidx/compose/runtime/e3;

    .line 247
    invoke-virtual {p1}, Landroidx/compose/runtime/e3;->e()V

    .line 250
    :cond_4
    sget-object p1, Landroidx/compose/runtime/x5;->InitialPending:Landroidx/compose/runtime/x5;

    .line 252
    sget-object v0, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 254
    iget-object v4, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 256
    invoke-static {v4, p1, v0}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    move-result v4

    .line 260
    if-nez v4, :cond_5

    .line 262
    new-instance v4, Ljava/lang/StringBuilder;

    .line 264
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 270
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 276
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 279
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    move-result-object p1

    .line 283
    invoke-static {p1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 286
    :cond_5
    iget-object p1, p0, Landroidx/compose/runtime/w5;->j:Landroidx/collection/j3;

    .line 288
    invoke-virtual {p1}, Landroidx/collection/j3;->r()Z

    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_6

    .line 294
    invoke-direct {p0}, Landroidx/compose/runtime/w5;->o()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 297
    :cond_6
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/runtime/w5;->b()Z

    .line 300
    move-result p1

    .line 301
    return p1

    .line 302
    :catchall_1
    move-exception p1

    .line 303
    :try_start_6
    iget-boolean v0, p0, Landroidx/compose/runtime/w5;->e:Z

    .line 305
    if-eqz v0, :cond_7

    .line 307
    iget-object v0, p0, Landroidx/compose/runtime/w5;->c:Landroidx/compose/runtime/e3;

    .line 309
    invoke-virtual {v0}, Landroidx/compose/runtime/e3;->e()V

    .line 312
    :cond_7
    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 313
    :goto_1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 315
    sget-object v1, Landroidx/compose/runtime/x5;->Invalid:Landroidx/compose/runtime/x5;

    .line 317
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 320
    throw p1

    .line 23
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public cancel()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Landroidx/compose/runtime/x5;->Cancelled:Landroidx/compose/runtime/x5;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/internal/v0;->o()Landroidx/collection/j3;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 16
    invoke-virtual {v1}, Landroidx/compose/runtime/internal/v0;->j()V

    .line 19
    iget-object v1, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 21
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/p0;->Z(Landroidx/collection/j3;)V

    .line 24
    return-void
.end method

.method public d()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/runtime/x5;->Applied:Landroidx/compose/runtime/x5;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final e()Landroidx/compose/runtime/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/h<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->f:Landroidx/compose/runtime/h;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/compose/runtime/e3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->c:Landroidx/compose/runtime/e3;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/runtime/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->a:Landroidx/compose/runtime/p0;

    .line 3
    return-object v0
.end method

.method public final h()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/runtime/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->b:Landroidx/compose/runtime/m0;

    .line 3
    return-object v0
.end method

.method public isCancelled()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/runtime/x5;->Cancelled:Landroidx/compose/runtime/x5;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->g:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/runtime/d7;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d7<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->l:Landroidx/compose/runtime/d7;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/runtime/internal/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->k:Landroidx/compose/runtime/internal/v0;

    .line 3
    return-object v0
.end method

.method public final m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/w5;->e:Z

    .line 3
    return v0
.end method

.method public final n()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/runtime/x5;->Recomposing:Landroidx/compose/runtime/x5;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    iget-wide v0, p0, Landroidx/compose/runtime/w5;->i:J

    .line 13
    invoke-static {}, Landroidx/compose/runtime/internal/c1;->a()J

    .line 16
    move-result-wide v2

    .line 17
    cmp-long v0, v0, v2

    .line 19
    if-nez v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final p()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w5;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 5
    sget-object v2, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    return-void
.end method
