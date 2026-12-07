.class public final Landroidx/compose/foundation/lazy/layout/t1;
.super Ljava/lang/Object;
.source "LazyLayoutPrefetchState.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/t1$a;,
        Landroidx/compose/foundation/lazy/layout/t1$b;,
        Landroidx/compose/foundation/lazy/layout/t1$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u00002\u00020\u0001:\u0003 ,\"B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B2\u0008\u0017\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001b\u0008\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u0002\u0010\u000bB&\u0008\u0017\u0012\u001b\u0008\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u0002\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J<\u0010\u001a\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u001b\u0008\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJD\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u001b\u0008\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\tH\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001eH\u0000\u00a2\u0006\u0004\u0008 \u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0004\u0008\"\u0010#\u0012\u0004\u0008(\u0010\u0003\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R/\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008 \u0010)\u0012\u0004\u0008*\u0010\u0003R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R*\u00107\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0004\u00080\u00101\u0012\u0004\u00086\u0010\u0003\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R\"\u0010=\u001a\u00020\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u00108\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\"\u0010?\u001a\u00020\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00082\u00108\u001a\u0004\u0008,\u0010:\"\u0004\u0008>\u0010<R\"\u0010A\u001a\u00020\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00108\u001a\u0004\u00080\u0010:\"\u0004\u0008@\u0010<\u00a8\u0006B"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "prefetchScheduler",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onNestedPrefetch",
        "(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "index",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "k",
        "(I)Landroidx/compose/foundation/lazy/layout/t1$b;",
        "",
        "isHighPriority",
        "l",
        "(IZ)Landroidx/compose/foundation/lazy/layout/t1$b;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/foundation/lazy/layout/t1$c;",
        "onItemPremeasured",
        "m",
        "(IJLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;",
        "o",
        "(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;",
        "",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "b",
        "()Ljava/util/List;",
        "a",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "h",
        "()Landroidx/compose/foundation/lazy/layout/h3;",
        "t",
        "(Landroidx/compose/foundation/lazy/layout/h3;)V",
        "i",
        "Lkotlin/jvm/functions/Function1;",
        "e",
        "Landroidx/compose/foundation/lazy/layout/e3;",
        "c",
        "Landroidx/compose/foundation/lazy/layout/e3;",
        "prefetchMetrics",
        "Landroidx/compose/foundation/lazy/layout/d3;",
        "d",
        "Landroidx/compose/foundation/lazy/layout/d3;",
        "f",
        "()Landroidx/compose/foundation/lazy/layout/d3;",
        "s",
        "(Landroidx/compose/foundation/lazy/layout/d3;)V",
        "g",
        "prefetchHandleProvider",
        "I",
        "j",
        "()I",
        "u",
        "(I)V",
        "realizedNestedPrefetchCount",
        "q",
        "idealNestedPrefetchCount",
        "r",
        "lastNumberOfNestedPrefetchItems",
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


# static fields
.field public static final h:I


# instance fields
.field private a:Landroidx/compose/foundation/lazy/layout/h3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/z2;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/lazy/layout/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/lazy/layout/d3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/compose/foundation/lazy/layout/e3;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/e3;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->c:Landroidx/compose/foundation/lazy/layout/e3;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->e:I

    .line 4
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->f:I

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/h3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/h3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/z2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Please use overload without Prefetch Scheduler."
    .end annotation

    .prologue
    .line 6
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/t1;-><init>()V

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->a:Landroidx/compose/foundation/lazy/layout/h3;

    .line 8
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/t1;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move-object p2, v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/z2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 9
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/t1;-><init>()V

    .line 10
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/foundation/lazy/layout/t1;)Landroidx/compose/foundation/lazy/layout/e3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/t1;->c:Landroidx/compose/foundation/lazy/layout/e3;

    .line 3
    return-object p0
.end method

.method private static synthetic e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic g()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic i()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static n(Landroidx/compose/foundation/lazy/layout/t1;IJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v5, p4

    .line 7
    const/4 v4, 0x1

    .line 8
    move-object v0, p0

    .line 9
    move v1, p1

    .line 10
    move-wide v2, p2

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/t1;->o(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/foundation/lazy/layout/t1;IJZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    move v4, p4

    .line 10
    move-object v5, p5

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/t1;->o(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final b()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/f3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v1, Landroidx/compose/foundation/lazy/layout/t1$a;

    .line 10
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/t1;->e:I

    .line 12
    invoke-direct {v1, p0, v2}, Landroidx/compose/foundation/lazy/layout/t1$a;-><init>(Landroidx/compose/foundation/lazy/layout/t1;I)V

    .line 15
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/t1$a;->f()Ljava/util/List;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    move-result v1

    .line 26
    iput v1, p0, Landroidx/compose/foundation/lazy/layout/t1;->g:I

    .line 28
    return-object v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->f:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->g:I

    .line 3
    return v0
.end method

.method public final f()Landroidx/compose/foundation/lazy/layout/d3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->d:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/foundation/lazy/layout/h3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->a:Landroidx/compose/foundation/lazy/layout/h3;

    .line 3
    return-object v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->e:I

    .line 3
    return v0
.end method

.method public final k(I)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/lazy/layout/t1;->l(IZ)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final l(IZ)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->d:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/t1;->c:Landroidx/compose/foundation/lazy/layout/e3;

    .line 7
    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/foundation/lazy/layout/d3;->j(IZLandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Landroidx/compose/foundation/lazy/layout/n;->a:Landroidx/compose/foundation/lazy/layout/n;

    .line 14
    return-object p1
.end method

.method public final m(IJLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/t1$c;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/lazy/layout/t1$b;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-object v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/t1;->o(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final o(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;
    .locals 7
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/t1$c;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/lazy/layout/t1$b;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1;->d:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v4, p0, Landroidx/compose/foundation/lazy/layout/t1;->c:Landroidx/compose/foundation/lazy/layout/e3;

    .line 7
    move v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    move v5, p4

    .line 10
    move-object v6, p5

    .line 11
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/lazy/layout/d3;->k(IJLandroidx/compose/foundation/lazy/layout/e3;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Landroidx/compose/foundation/lazy/layout/n;->a:Landroidx/compose/foundation/lazy/layout/n;

    .line 18
    return-object p1
.end method

.method public final q(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->f:I

    .line 3
    return-void
.end method

.method public final r(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->g:I

    .line 3
    return-void
.end method

.method public final s(Landroidx/compose/foundation/lazy/layout/d3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/d3;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->d:Landroidx/compose/foundation/lazy/layout/d3;

    .line 3
    return-void
.end method

.method public final t(Landroidx/compose/foundation/lazy/layout/h3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/h3;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->a:Landroidx/compose/foundation/lazy/layout/h3;

    .line 3
    return-void
.end method

.method public final u(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/t1;->e:I

    .line 3
    return-void
.end method
