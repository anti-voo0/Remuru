.class public Landroidx/paging/h;
.super Ljava/lang/Object;
.source "AsyncPagedListDiffer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/h$a;,
        Landroidx/paging/h$b;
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
    value = "SMAP\nAsyncPagedListDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,585:1\n1869#2,2:586\n*S KotlinDebug\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n*L\n502#1:586,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "AsyncPagedListDiffer is deprecated and has been replaced by AsyncPagingDataDiffer"
    replaceWith = .subannotation Lkotlin/ReplaceWith;
        expression = "AsyncPagingDataDiffer<T>"
        imports = {
            "androidx.paging.AsyncPagingDataDiffer"
        }
    .end subannotation
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010!\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0017\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002=6B#\u0008\u0017\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B\u001f\u0008\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000b\u00a2\u0006\u0004\u0008\u0007\u0010\rJ9\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJM\u0010&\u001a\u00020\u00132\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000\u00a2\u0006\u0004\u0008&\u0010\'J\u001d\u0010*\u001a\u00020\u00132\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00028\u00000(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J7\u0010.\u001a\u00020\u00132(\u0010-\u001a$\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00130,\u00a2\u0006\u0004\u0008.\u0010/J\u001d\u00100\u001a\u00020\u00132\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00028\u00000(H\u0016\u00a2\u0006\u0004\u00080\u0010+J7\u00101\u001a\u00020\u00132(\u0010-\u001a$\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00130,\u00a2\u0006\u0004\u00081\u0010/J)\u00104\u001a\u00020\u00132\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,H\u0016\u00a2\u0006\u0004\u00084\u0010/J)\u00105\u001a\u00020\u00132\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,H\u0016\u00a2\u0006\u0004\u00085\u0010/R\"\u0010<\u001a\u00020\t8\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R&\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000b8\u0000X\u0080\u0004\u00a2\u0006\u0012\n\u0004\u0008=\u0010>\u0012\u0004\u0008A\u0010B\u001a\u0004\u0008?\u0010@R\"\u0010J\u001a\u00020C8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR,\u0010P\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000(0K8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u00084\u0010L\u0012\u0004\u0008O\u0010B\u001a\u0004\u0008M\u0010NR$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008*\u0010Q\u0012\u0004\u0008R\u0010BR$\u0010T\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008.\u0010Q\u0012\u0004\u0008S\u0010BR(\u0010[\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0004\u0008?\u0010U\u0012\u0004\u0008Z\u0010B\u001a\u0004\u0008V\u0010W\"\u0004\u0008X\u0010YR\u001a\u0010_\u001a\u00020\\8\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008A\u0010]\u0012\u0004\u0008^\u0010BRD\u0010g\u001a2\u0012\u0013\u0012\u001102\u00a2\u0006\u000c\u0008a\u0012\u0008\u0008b\u0012\u0004\u0008\u0008(c\u0012\u0013\u0012\u001103\u00a2\u0006\u000c\u0008a\u0012\u0008\u0008b\u0012\u0004\u0008\u0008(d\u0012\u0004\u0012\u00020\u00130`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR2\u0010m\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,0h8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010lR\u001a\u0010q\u001a\u00020n8\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010o\u0012\u0004\u0008p\u0010BR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8VX\u0096\u0004\u00a2\u0006\u000c\u0012\u0004\u0008i\u0010B\u001a\u0004\u0008e\u0010rR\u0014\u0010t\u001a\u00020\u00168VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010W\u00a8\u0006u"
    }
    d2 = {
        "Landroidx/paging/h;",
        "",
        "T",
        "Landroidx/recyclerview/widget/RecyclerView$h;",
        "adapter",
        "Landroidx/recyclerview/widget/k$f;",
        "diffCallback",
        "<init>",
        "(Landroidx/recyclerview/widget/RecyclerView$h;Landroidx/recyclerview/widget/k$f;)V",
        "Landroidx/recyclerview/widget/v;",
        "listUpdateCallback",
        "Landroidx/recyclerview/widget/c;",
        "config",
        "(Landroidx/recyclerview/widget/v;Landroidx/recyclerview/widget/c;)V",
        "Landroidx/paging/r2;",
        "previousList",
        "currentList",
        "Ljava/lang/Runnable;",
        "commitCallback",
        "",
        "y",
        "(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V",
        "",
        "index",
        "k",
        "(I)Ljava/lang/Object;",
        "pagedList",
        "G",
        "(Landroidx/paging/r2;)V",
        "H",
        "(Landroidx/paging/r2;Ljava/lang/Runnable;)V",
        "newList",
        "diffSnapshot",
        "Landroidx/paging/z3;",
        "diffResult",
        "Landroidx/paging/g4;",
        "recordingCallback",
        "lastAccessIndex",
        "x",
        "(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;ILjava/lang/Runnable;)V",
        "Landroidx/paging/h$b;",
        "listener",
        "e",
        "(Landroidx/paging/h$b;)V",
        "Lkotlin/Function2;",
        "callback",
        "f",
        "(Lkotlin/jvm/functions/Function2;)V",
        "A",
        "B",
        "Landroidx/paging/r1;",
        "Landroidx/paging/o1;",
        "d",
        "z",
        "a",
        "Landroidx/recyclerview/widget/v;",
        "w",
        "()Landroidx/recyclerview/widget/v;",
        "F",
        "(Landroidx/recyclerview/widget/v;)V",
        "updateCallback",
        "b",
        "Landroidx/recyclerview/widget/c;",
        "g",
        "()Landroidx/recyclerview/widget/c;",
        "h",
        "()V",
        "Ljava/util/concurrent/Executor;",
        "c",
        "Ljava/util/concurrent/Executor;",
        "q",
        "()Ljava/util/concurrent/Executor;",
        "D",
        "(Ljava/util/concurrent/Executor;)V",
        "mainThreadExecutor",
        "Ljava/util/concurrent/CopyOnWriteArrayList;",
        "Ljava/util/concurrent/CopyOnWriteArrayList;",
        "m",
        "()Ljava/util/concurrent/CopyOnWriteArrayList;",
        "n",
        "listeners",
        "Landroidx/paging/r2;",
        "t",
        "v",
        "snapshot",
        "I",
        "r",
        "()I",
        "E",
        "(I)V",
        "s",
        "maxScheduledGeneration",
        "Landroidx/paging/r2$f;",
        "Landroidx/paging/r2$f;",
        "p",
        "loadStateManager",
        "Lkotlin/reflect/KFunction2;",
        "Lkotlin/ParameterName;",
        "name",
        "type",
        "state",
        "i",
        "Lkotlin/reflect/KFunction;",
        "loadStateListener",
        "",
        "j",
        "Ljava/util/List;",
        "o",
        "()Ljava/util/List;",
        "loadStateListeners",
        "Landroidx/paging/r2$c;",
        "Landroidx/paging/r2$c;",
        "u",
        "pagedListCallback",
        "()Landroidx/paging/r2;",
        "l",
        "itemCount",
        "paging-runtime"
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
        "SMAP\nAsyncPagedListDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,585:1\n1869#2,2:586\n*S KotlinDebug\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n*L\n502#1:586,2\n*E\n"
    }
.end annotation


# instance fields
.field public a:Landroidx/recyclerview/widget/v;

.field private final b:Landroidx/recyclerview/widget/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/c<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/util/concurrent/Executor;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/paging/h$b<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/paging/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/paging/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:I

.field private final h:Landroidx/paging/r2$f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlin/reflect/KFunction;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KFunction<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/paging/r1;",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/paging/r2$c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$h;Landroidx/recyclerview/widget/k$f;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/k$f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$h<",
            "*>;",
            "Landroidx/recyclerview/widget/k$f<",
            "TT;>;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "AsyncPagingDataDiffer(\n                Dispatchers.Main,\n                Dispatchers.IO,\n                diffCallback,\n                listUpdateCallback\n            )"
            imports = {
                "androidx.paging.AsyncPagingDataDiffer",
                "kotlinx.coroutines.Dispatchers"
            }
        .end subannotation
    .end annotation

    .prologue
    const-string v0, "adapter"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "diffCallback"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Landroidx/arch/core/executor/c;->i()Ljava/util/concurrent/Executor;

    move-result-object v0

    const-string v1, "getMainThreadExecutor(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Landroidx/paging/h;->c:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    new-instance v0, Landroidx/paging/h$d;

    invoke-direct {v0, p0}, Landroidx/paging/h$d;-><init>(Landroidx/paging/h;)V

    iput-object v0, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 5
    new-instance v1, Landroidx/paging/h$c;

    invoke-direct {v1, v0}, Landroidx/paging/h$c;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 6
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/h;->j:Ljava/util/List;

    .line 7
    new-instance v0, Landroidx/paging/h$e;

    invoke-direct {v0, p0}, Landroidx/paging/h$e;-><init>(Landroidx/paging/h;)V

    iput-object v0, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 8
    new-instance v0, Landroidx/recyclerview/widget/b;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/b;-><init>(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 9
    iput-object v0, p0, Landroidx/paging/h;->a:Landroidx/recyclerview/widget/v;

    .line 10
    new-instance p1, Landroidx/recyclerview/widget/c$a;

    invoke-direct {p1, p2}, Landroidx/recyclerview/widget/c$a;-><init>(Landroidx/recyclerview/widget/k$f;)V

    invoke-virtual {p1}, Landroidx/recyclerview/widget/c$a;->a()Landroidx/recyclerview/widget/c;

    move-result-object p1

    iput-object p1, p0, Landroidx/paging/h;->b:Landroidx/recyclerview/widget/c;

    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/v;Landroidx/recyclerview/widget/c;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/v;",
            "Landroidx/recyclerview/widget/c<",
            "TT;>;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "AsyncPagingDataDiffer(\n                Dispatchers.Main,\n                Dispatchers.IO,\n                config.diffCallback,\n                listUpdateCallback\n            )"
            imports = {
                "androidx.paging.AsyncPagingDataDiffer",
                "kotlinx.coroutines.Dispatchers"
            }
        .end subannotation
    .end annotation

    .prologue
    const-string v0, "listUpdateCallback"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    invoke-static {}, Landroidx/arch/core/executor/c;->i()Ljava/util/concurrent/Executor;

    move-result-object v0

    const-string v1, "getMainThreadExecutor(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Landroidx/paging/h;->c:Ljava/util/concurrent/Executor;

    .line 13
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 14
    new-instance v0, Landroidx/paging/h$d;

    invoke-direct {v0, p0}, Landroidx/paging/h$d;-><init>(Landroidx/paging/h;)V

    iput-object v0, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 15
    new-instance v1, Landroidx/paging/h$c;

    invoke-direct {v1, v0}, Landroidx/paging/h$c;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 16
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/h;->j:Ljava/util/List;

    .line 17
    new-instance v0, Landroidx/paging/h$e;

    invoke-direct {v0, p0}, Landroidx/paging/h$e;-><init>(Landroidx/paging/h;)V

    iput-object v0, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 18
    iput-object p1, p0, Landroidx/paging/h;->a:Landroidx/recyclerview/widget/v;

    .line 19
    iput-object p2, p0, Landroidx/paging/h;->b:Landroidx/recyclerview/widget/c;

    return-void
.end method

.method private static final C(Lkotlin/jvm/functions/Function2;Landroidx/paging/h$b;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/h$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/paging/h$a;

    .line 7
    invoke-virtual {p1}, Landroidx/paging/h$a;->b()Lkotlin/jvm/functions/Function2;

    .line 10
    move-result-object p1

    .line 11
    if-ne p1, p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final I(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p2, Landroidx/paging/h;->b:Landroidx/recyclerview/widget/c;

    .line 11
    invoke-virtual {v3}, Landroidx/recyclerview/widget/c;->b()Landroidx/recyclerview/widget/k$f;

    .line 14
    move-result-object v3

    .line 15
    const-string v4, "getDiffCallback(...)"

    .line 17
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-static {v0, v2, v3}, Landroidx/paging/b4;->a(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/k$f;)Landroidx/paging/z3;

    .line 23
    move-result-object v5

    .line 24
    iget-object v9, p2, Landroidx/paging/h;->c:Ljava/util/concurrent/Executor;

    .line 26
    new-instance v0, Landroidx/paging/f;

    .line 28
    move-object v7, p0

    .line 29
    move-object v4, p1

    .line 30
    move-object v1, p2

    .line 31
    move v2, p3

    .line 32
    move-object v3, p4

    .line 33
    move-object v6, p5

    .line 34
    move-object/from16 v8, p6

    .line 36
    invoke-direct/range {v0 .. v8}, Landroidx/paging/f;-><init>(Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 39
    invoke-interface {v9, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 42
    return-void
.end method

.method private static final J(Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;Landroidx/paging/r2;Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/h;->g:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    invoke-virtual {p6}, Landroidx/paging/r2;->l0()I

    .line 8
    move-result p1

    .line 9
    move-object p6, p5

    .line 10
    move p5, p1

    .line 11
    move-object p1, p2

    .line 12
    move-object p2, p3

    .line 13
    move-object p3, p4

    .line 14
    move-object p4, p6

    .line 15
    move-object p6, p7

    .line 16
    invoke-virtual/range {p0 .. p6}, Landroidx/paging/h;->x(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;ILjava/lang/Runnable;)V

    .line 19
    :cond_0
    return-void
.end method

.method public static synthetic a(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/paging/h;->I(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Landroidx/paging/h$b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/h;->C(Lkotlin/jvm/functions/Function2;Landroidx/paging/h$b;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;Landroidx/paging/r2;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/paging/h;->J(Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method public static synthetic h()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic j()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic n()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic p()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic s()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic t()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic u()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic v()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final y(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/paging/h$b;

    .line 19
    invoke-interface {v1, p1, p2}, Landroidx/paging/h$b;->a(Landroidx/paging/r2;Landroidx/paging/r2;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-eqz p3, :cond_1

    .line 25
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 28
    :cond_1
    return-void
.end method


# virtual methods
.method public A(Landroidx/paging/h$b;)V
    .locals 1
    .param p1    # Landroidx/paging/h$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/h$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    return-void
.end method

.method public final B(Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r2<",
            "TT;>;-",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    new-instance v1, Landroidx/paging/e;

    .line 10
    invoke-direct {v1, p1}, Landroidx/paging/e;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 16
    return-void
.end method

.method public final D(Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/paging/h;->c:Ljava/util/concurrent/Executor;

    .line 8
    return-void
.end method

.method public final E(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/paging/h;->g:I

    .line 3
    return-void
.end method

.method public final F(Landroidx/recyclerview/widget/v;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/paging/h;->a:Landroidx/recyclerview/widget/v;

    .line 8
    return-void
.end method

.method public G(Landroidx/paging/r2;)V
    .locals 1
    .param p1    # Landroidx/paging/r2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r2<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/paging/h;->H(Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 5
    return-void
.end method

.method public H(Landroidx/paging/r2;Ljava/lang/Runnable;)V
    .locals 9
    .param p1    # Landroidx/paging/r2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/h;->g:I

    .line 3
    add-int/lit8 v5, v0, 0x1

    .line 5
    iput v5, p0, Landroidx/paging/h;->g:I

    .line 7
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    if-eqz p2, :cond_1

    .line 13
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    instance-of v3, p1, Landroidx/paging/v0;

    .line 23
    if-eqz v3, :cond_2

    .line 25
    iget-object p1, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 27
    invoke-virtual {v0, p1}, Landroidx/paging/r2;->s0(Landroidx/paging/r2$c;)V

    .line 30
    iget-object p1, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 32
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 34
    invoke-virtual {v0, p1}, Landroidx/paging/r2;->v0(Lkotlin/jvm/functions/Function2;)V

    .line 37
    iget-object p1, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 39
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 41
    sget-object v3, Landroidx/paging/o1$b;->b:Landroidx/paging/o1$b;

    .line 43
    invoke-virtual {p1, v0, v3}, Landroidx/paging/r2$f;->i(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 46
    iget-object p1, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 48
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 50
    new-instance v3, Landroidx/paging/o1$c;

    .line 52
    invoke-direct {v3, v1, v2}, Landroidx/paging/o1;-><init>(ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 55
    invoke-virtual {p1, v0, v3}, Landroidx/paging/r2$f;->i(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 58
    iget-object p1, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 60
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 62
    new-instance v3, Landroidx/paging/o1$c;

    .line 64
    invoke-direct {v3, v1, v2}, Landroidx/paging/o1;-><init>(ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 67
    invoke-virtual {p1, v0, v3}, Landroidx/paging/r2$f;->i(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 70
    if-eqz p2, :cond_1

    .line 72
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 75
    :cond_1
    return-void

    .line 76
    :cond_2
    invoke-virtual {p0}, Landroidx/paging/h;->i()Landroidx/paging/r2;

    .line 79
    move-result-object v3

    .line 80
    if-nez p1, :cond_5

    .line 82
    invoke-virtual {p0}, Landroidx/paging/h;->l()I

    .line 85
    move-result p1

    .line 86
    if-eqz v0, :cond_3

    .line 88
    iget-object v4, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 90
    invoke-virtual {v0, v4}, Landroidx/paging/r2;->s0(Landroidx/paging/r2$c;)V

    .line 93
    iget-object v4, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 95
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 97
    invoke-virtual {v0, v4}, Landroidx/paging/r2;->v0(Lkotlin/jvm/functions/Function2;)V

    .line 100
    iput-object v2, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 102
    goto :goto_0

    .line 103
    :cond_3
    iget-object v0, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 105
    if-eqz v0, :cond_4

    .line 107
    iput-object v2, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 109
    :cond_4
    :goto_0
    invoke-virtual {p0}, Landroidx/paging/h;->w()Landroidx/recyclerview/widget/v;

    .line 112
    move-result-object v0

    .line 113
    invoke-interface {v0, v1, p1}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 116
    invoke-direct {p0, v3, v2, p2}, Landroidx/paging/h;->y(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 119
    return-void

    .line 120
    :cond_5
    invoke-virtual {p0}, Landroidx/paging/h;->i()Landroidx/paging/r2;

    .line 123
    move-result-object v0

    .line 124
    if-nez v0, :cond_6

    .line 126
    iput-object p1, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 128
    iget-object v0, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 130
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 132
    invoke-virtual {p1, v0}, Landroidx/paging/r2;->z(Lkotlin/jvm/functions/Function2;)V

    .line 135
    iget-object v0, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 137
    invoke-virtual {p1, v0}, Landroidx/paging/r2;->t(Landroidx/paging/r2$c;)V

    .line 140
    invoke-virtual {p0}, Landroidx/paging/h;->w()Landroidx/recyclerview/widget/v;

    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p1}, Landroidx/paging/r2;->f0()I

    .line 147
    move-result v3

    .line 148
    invoke-interface {v0, v1, v3}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 151
    invoke-direct {p0, v2, p1, p2}, Landroidx/paging/h;->y(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 154
    return-void

    .line 155
    :cond_6
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 157
    if-eqz v0, :cond_7

    .line 159
    iget-object v1, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 161
    invoke-virtual {v0, v1}, Landroidx/paging/r2;->s0(Landroidx/paging/r2$c;)V

    .line 164
    iget-object v1, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 166
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 168
    invoke-virtual {v0, v1}, Landroidx/paging/r2;->v0(Lkotlin/jvm/functions/Function2;)V

    .line 171
    invoke-virtual {v0}, Landroidx/paging/r2;->B0()Ljava/util/List;

    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Landroidx/paging/r2;

    .line 177
    iput-object v0, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 179
    iput-object v2, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 181
    :cond_7
    iget-object v2, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 183
    if-eqz v2, :cond_8

    .line 185
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 187
    if-nez v0, :cond_8

    .line 189
    invoke-virtual {p1}, Landroidx/paging/r2;->B0()Ljava/util/List;

    .line 192
    move-result-object v0

    .line 193
    move-object v3, v0

    .line 194
    check-cast v3, Landroidx/paging/r2;

    .line 196
    new-instance v7, Landroidx/paging/g4;

    .line 198
    invoke-direct {v7}, Landroidx/paging/g4;-><init>()V

    .line 201
    invoke-virtual {p1, v7}, Landroidx/paging/r2;->t(Landroidx/paging/r2$c;)V

    .line 204
    iget-object v0, p0, Landroidx/paging/h;->b:Landroidx/recyclerview/widget/c;

    .line 206
    invoke-virtual {v0}, Landroidx/recyclerview/widget/c;->a()Ljava/util/concurrent/Executor;

    .line 209
    move-result-object v0

    .line 210
    new-instance v1, Landroidx/paging/g;

    .line 212
    move-object v4, p0

    .line 213
    move-object v6, p1

    .line 214
    move-object v8, p2

    .line 215
    invoke-direct/range {v1 .. v8}, Landroidx/paging/g;-><init>(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/h;ILandroidx/paging/r2;Landroidx/paging/g4;Ljava/lang/Runnable;)V

    .line 218
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 221
    return-void

    .line 222
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 224
    const-string p2, "must be in snapshot state to diff"

    .line 226
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    throw p1
.end method

.method public d(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0, p1}, Landroidx/paging/r2;->z(Lkotlin/jvm/functions/Function2;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/paging/h;->h:Landroidx/paging/r2$f;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/paging/r2$f;->a(Lkotlin/jvm/functions/Function2;)V

    .line 19
    :goto_0
    iget-object v0, p0, Landroidx/paging/h;->j:Ljava/util/List;

    .line 21
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    return-void
.end method

.method public e(Landroidx/paging/h$b;)V
    .locals 1
    .param p1    # Landroidx/paging/h$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/h$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    return-void
.end method

.method public final f(Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r2<",
            "TT;>;-",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    new-instance v1, Landroidx/paging/h$a;

    .line 10
    invoke-direct {v1, p1}, Landroidx/paging/h$a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    return-void
.end method

.method public final g()Landroidx/recyclerview/widget/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/recyclerview/widget/c<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->b:Landroidx/recyclerview/widget/c;

    .line 3
    return-object v0
.end method

.method public i()Landroidx/paging/r2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 7
    :cond_0
    return-object v0
.end method

.method public k(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 3
    iget-object v1, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/paging/r2;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    if-eqz v1, :cond_1

    .line 14
    invoke-virtual {v1, p1}, Landroidx/paging/r2;->m0(I)V

    .line 17
    invoke-virtual {v1, p1}, Landroidx/paging/r2;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 24
    const-string v0, "Item count is zero, getItem() call is invalid"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/h;->i()Landroidx/paging/r2;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/paging/r2;->f0()I

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final m()Ljava/util/concurrent/CopyOnWriteArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/paging/h$b<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    return-object v0
.end method

.method public final o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/paging/r1;",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->j:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final q()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->c:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/h;->g:I

    .line 3
    return v0
.end method

.method public final w()Landroidx/recyclerview/widget/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h;->a:Landroidx/recyclerview/widget/v;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "updateCallback"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final x(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;ILjava/lang/Runnable;)V
    .locals 4
    .param p1    # Landroidx/paging/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/paging/g4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Runnable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Landroidx/paging/r2<",
            "TT;>;",
            "Landroidx/paging/z3;",
            "Landroidx/paging/g4;",
            "I",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "newList"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "diffSnapshot"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "diffResult"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "recordingCallback"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    iget-object v0, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    iget-object v1, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 27
    if-nez v1, :cond_1

    .line 29
    iput-object p1, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 31
    iget-object v1, p0, Landroidx/paging/h;->i:Lkotlin/reflect/KFunction;

    .line 33
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 35
    invoke-virtual {p1, v1}, Landroidx/paging/r2;->z(Lkotlin/jvm/functions/Function2;)V

    .line 38
    const/4 v1, 0x0

    .line 39
    iput-object v1, p0, Landroidx/paging/h;->f:Landroidx/paging/r2;

    .line 41
    invoke-virtual {v0}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0}, Landroidx/paging/h;->w()Landroidx/recyclerview/widget/v;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p2}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 52
    move-result-object v3

    .line 53
    invoke-static {v1, v2, v3, p3}, Landroidx/paging/b4;->b(Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/z3;)V

    .line 56
    iget-object v1, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 58
    invoke-virtual {p4, v1}, Landroidx/paging/g4;->d(Landroidx/paging/r2$c;)V

    .line 61
    iget-object p4, p0, Landroidx/paging/h;->k:Landroidx/paging/r2$c;

    .line 63
    invoke-virtual {p1, p4}, Landroidx/paging/r2;->t(Landroidx/paging/r2$c;)V

    .line 66
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 69
    move-result p4

    .line 70
    if-nez p4, :cond_0

    .line 72
    invoke-virtual {v0}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 75
    move-result-object p4

    .line 76
    invoke-virtual {p2}, Landroidx/paging/r2;->Y()Landroidx/paging/a4;

    .line 79
    move-result-object p2

    .line 80
    invoke-static {p4, p3, p2, p5}, Landroidx/paging/b4;->c(Landroidx/paging/a4;Landroidx/paging/z3;Landroidx/paging/a4;I)I

    .line 83
    move-result p2

    .line 84
    invoke-virtual {p1}, Landroidx/paging/r2;->f0()I

    .line 87
    move-result p3

    .line 88
    add-int/lit8 p3, p3, -0x1

    .line 90
    const/4 p4, 0x0

    .line 91
    invoke-static {p2, p4, p3}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 94
    move-result p2

    .line 95
    invoke-virtual {p1, p2}, Landroidx/paging/r2;->m0(I)V

    .line 98
    :cond_0
    iget-object p1, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 100
    invoke-direct {p0, v0, p1, p6}, Landroidx/paging/h;->y(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V

    .line 103
    return-void

    .line 104
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 106
    const-string p2, "must be in snapshot state to apply diff"

    .line 108
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    throw p1
.end method

.method public z(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/h;->j:Ljava/util/List;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 11
    iget-object v0, p0, Landroidx/paging/h;->e:Landroidx/paging/r2;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0, p1}, Landroidx/paging/r2;->v0(Lkotlin/jvm/functions/Function2;)V

    .line 18
    :cond_0
    return-void
.end method
