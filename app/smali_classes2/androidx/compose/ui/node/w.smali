.class public final Landroidx/compose/ui/node/w;
.super Ljava/lang/Object;
.source "HitTestResult.kt"

# interfaces
.implements Ljava/util/List;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/w$a;,
        Landroidx/compose/ui/node/w$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/List<",
        "Landroidx/compose/ui/g0$d;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n100#1:408\n113#1,10:409\n113#1,10:419\n113#1,10:429\n113#1,10:439\n113#1,10:449\n100#1:459\n113#1,10:460\n100#1:470\n113#1,10:471\n1869#2,2:481\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n92#1:408\n92#1:409,10\n100#1:419,10\n131#1:429,10\n144#1:439,10\n156#1:449,10\n176#1:459\n176#1:460,10\n194#1:470\n194#1:471,10\n246#1:481,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u001e\n\u0002\u0008\t\n\u0002\u0010(\n\u0002\u0008\u0003\n\u0002\u0010*\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0002E\u0014B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0014\u0010\u0004J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J.\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001bH\u0086\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ6\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001bH\u0086\u0008\u00a2\u0006\u0004\u0008\u001f\u0010 J>\u0010\"\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001bH\u0086\u0008\u00a2\u0006\u0004\u0008\"\u0010#J+\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001b\u00a2\u0006\u0004\u0008$\u0010\u001eJ3\u0010%\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001b\u00a2\u0006\u0004\u0008%\u0010 J\u001e\u0010\'\u001a\u00020\n2\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001bH\u0086\u0008\u00a2\u0006\u0004\u0008\'\u0010(J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u001d\u0010.\u001a\u00020\u00112\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u00020,H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u0018\u00101\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0008H\u0096\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u00085\u0010\u0013J\u0016\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u000206H\u0096\u0002\u00a2\u0006\u0004\u00087\u00108J\u0017\u00109\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00089\u00104J\u0015\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u001d\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00020:2\u0006\u00100\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008;\u0010=J%\u0010@\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010>\u001a\u00020\u00082\u0006\u0010?\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\r\u0010B\u001a\u00020\n\u00a2\u0006\u0004\u0008B\u0010\u0004R\u001c\u0010G\u001a\u0008\u0012\u0004\u0012\u00020D0C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010IR\u0016\u0010L\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u00103R\u0014\u0010O\u001a\u00020\u00088VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010N\u00a8\u0006P"
    }
    d2 = {
        "Landroidx/compose/ui/node/w;",
        "",
        "Landroidx/compose/ui/g0$d;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/node/r;",
        "t",
        "()J",
        "",
        "depth",
        "",
        "U",
        "(I)V",
        "startDepth",
        "endDepth",
        "X",
        "(II)V",
        "",
        "z",
        "()Z",
        "b",
        "",
        "distanceFromEdge",
        "isInLayer",
        "J",
        "(FZ)Z",
        "node",
        "Lkotlin/Function0;",
        "childHitTest",
        "B",
        "(Landroidx/compose/ui/g0$d;ZLkotlin/jvm/functions/Function0;)V",
        "F",
        "(Landroidx/compose/ui/g0$d;FZLkotlin/jvm/functions/Function0;)V",
        "isInExpandedBounds",
        "G",
        "(Landroidx/compose/ui/g0$d;FZZLkotlin/jvm/functions/Function0;)V",
        "E",
        "c0",
        "block",
        "a0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "element",
        "s",
        "(Landroidx/compose/ui/g0$d;)Z",
        "",
        "elements",
        "containsAll",
        "(Ljava/util/Collection;)Z",
        "index",
        "w",
        "(I)Landroidx/compose/ui/g0$d;",
        "I",
        "(Landroidx/compose/ui/g0$d;)I",
        "isEmpty",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "M",
        "",
        "listIterator",
        "()Ljava/util/ListIterator;",
        "(I)Ljava/util/ListIterator;",
        "fromIndex",
        "toIndex",
        "subList",
        "(II)Ljava/util/List;",
        "clear",
        "Landroidx/collection/n2;",
        "",
        "a",
        "Landroidx/collection/n2;",
        "values",
        "Landroidx/collection/f2;",
        "Landroidx/collection/f2;",
        "distanceFromEdgeAndFlags",
        "c",
        "hitDepth",
        "x",
        "()I",
        "size",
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
        "SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n100#1:408\n113#1,10:409\n113#1,10:419\n113#1,10:429\n113#1,10:439\n113#1,10:449\n100#1:459\n113#1,10:460\n100#1:470\n113#1,10:471\n1869#2,2:481\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n92#1:408\n92#1:409,10\n100#1:419,10\n131#1:429,10\n144#1:439,10\n156#1:449,10\n176#1:459\n176#1:460,10\n194#1:470\n194#1:471,10\n246#1:481,2\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private a:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/collection/f2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/n2;

    .line 6
    const/16 v1, 0x10

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Landroidx/collection/z2;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 14
    new-instance v0, Landroidx/collection/f2;

    .line 16
    invoke-direct {v0, v1, v2}, Landroidx/collection/z0;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    iput-object v0, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 21
    const/4 v0, -0x1

    .line 22
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 24
    return-void
.end method

.method private final U(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/collection/f2;->s0(I)J

    .line 11
    return-void
.end method

.method private final X(II)V
    .locals 1

    .prologue
    .line 1
    if-lt p1, p2, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/collection/n2;->L0(II)V

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 11
    invoke-virtual {v0, p1, p2}, Landroidx/collection/f2;->t0(II)V

    .line 14
    return-void
.end method

.method public static final synthetic c(Landroidx/compose/ui/node/w;)Landroidx/collection/f2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/node/w;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    return p0
.end method

.method public static final synthetic i(Landroidx/compose/ui/node/w;)Landroidx/collection/n2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/compose/ui/node/w;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 4
    return-void
.end method

.method public static final synthetic l(Landroidx/compose/ui/node/w;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    return-void
.end method

.method private final t()J
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v2, v3, v3, v0, v1}, Landroidx/compose/ui/node/x;->b(FZZILjava/lang/Object;)J

    .line 9
    move-result-wide v0

    .line 10
    iget v2, p0, Landroidx/compose/ui/node/w;->c:I

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 17
    move-result v3

    .line 18
    if-gt v2, v3, :cond_2

    .line 20
    :goto_0
    iget-object v4, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 22
    invoke-virtual {v4, v2}, Landroidx/collection/z0;->w(I)J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5, v0, v1}, Landroidx/compose/ui/node/r;->b(JJ)I

    .line 29
    move-result v6

    .line 30
    if-gez v6, :cond_0

    .line 32
    move-wide v0, v4

    .line 33
    :cond_0
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->f(J)F

    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x0

    .line 38
    cmpg-float v4, v4, v5

    .line 40
    if-gez v4, :cond_1

    .line 42
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->j(J)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    if-eq v2, v3, :cond_2

    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    :goto_1
    return-wide v0
.end method


# virtual methods
.method public final B(Landroidx/compose/ui/g0$d;ZLkotlin/jvm/functions/Function0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0$d;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 7
    iget v2, v2, Landroidx/collection/z2;->b:I

    .line 9
    invoke-direct {p0, v1, v2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 12
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 20
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 25
    const/high16 v1, -0x40800000    # -1.0f

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static {v1, p2, v2}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {p1, v1, v2}, Landroidx/collection/f2;->b0(J)Z

    .line 35
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 38
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 40
    return-void
.end method

.method public final E(Landroidx/compose/ui/g0$d;ZLkotlin/jvm/functions/Function0;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0$d;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 13
    add-int/lit8 v1, v0, 0x1

    .line 15
    iget-object v4, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 17
    iget v4, v4, Landroidx/collection/z2;->b:I

    .line 19
    invoke-direct {p0, v1, v4}, Landroidx/compose/ui/node/w;->X(II)V

    .line 22
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 24
    add-int/2addr v1, v3

    .line 25
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 29
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 34
    invoke-static {v2, p2, v3}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {p1, v1, v2}, Landroidx/collection/f2;->b0(J)Z

    .line 41
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 44
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 46
    return-void

    .line 47
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 50
    move-result-wide v0

    .line 51
    iget v4, p0, Landroidx/compose/ui/node/w;->c:I

    .line 53
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->i(J)Z

    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_2

    .line 59
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 62
    move-result v0

    .line 63
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 65
    add-int/lit8 v1, v0, 0x1

    .line 67
    iget-object v5, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 69
    iget v5, v5, Landroidx/collection/z2;->b:I

    .line 71
    invoke-direct {p0, v1, v5}, Landroidx/compose/ui/node/w;->X(II)V

    .line 74
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 76
    add-int/2addr v1, v3

    .line 77
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 79
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 81
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 84
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 86
    invoke-static {v2, p2, v3}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 89
    move-result-wide v5

    .line 90
    invoke-virtual {p1, v5, v6}, Landroidx/collection/f2;->b0(J)Z

    .line 93
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 96
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 98
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 101
    move-result-wide p1

    .line 102
    invoke-static {p1, p2}, Landroidx/compose/ui/node/r;->f(J)F

    .line 105
    move-result p1

    .line 106
    cmpg-float p1, p1, v2

    .line 108
    if-gez p1, :cond_1

    .line 110
    add-int/lit8 p1, v4, 0x1

    .line 112
    iget p2, p0, Landroidx/compose/ui/node/w;->c:I

    .line 114
    add-int/2addr p2, v3

    .line 115
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 118
    :cond_1
    iput v4, p0, Landroidx/compose/ui/node/w;->c:I

    .line 120
    return-void

    .line 121
    :cond_2
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->f(J)F

    .line 124
    move-result v0

    .line 125
    cmpl-float v0, v0, v2

    .line 127
    if-lez v0, :cond_3

    .line 129
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 131
    add-int/lit8 v1, v0, 0x1

    .line 133
    iget-object v4, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 135
    iget v4, v4, Landroidx/collection/z2;->b:I

    .line 137
    invoke-direct {p0, v1, v4}, Landroidx/compose/ui/node/w;->X(II)V

    .line 140
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 142
    add-int/2addr v1, v3

    .line 143
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 145
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 147
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 150
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 152
    invoke-static {v2, p2, v3}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 155
    move-result-wide v1

    .line 156
    invoke-virtual {p1, v1, v2}, Landroidx/collection/f2;->b0(J)Z

    .line 159
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 162
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 164
    :cond_3
    return-void
.end method

.method public final F(Landroidx/compose/ui/g0$d;FZLkotlin/jvm/functions/Function0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0$d;",
            "FZ",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 7
    iget v2, v2, Landroidx/collection/z2;->b:I

    .line 9
    invoke-direct {p0, v1, v2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 12
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 20
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p2, p3, v1}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 29
    move-result-wide p2

    .line 30
    invoke-virtual {p1, p2, p3}, Landroidx/collection/f2;->b0(J)Z

    .line 33
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 36
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 38
    return-void
.end method

.method public final G(Landroidx/compose/ui/g0$d;FZZLkotlin/jvm/functions/Function0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0$d;",
            "FZZ",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 7
    iget v2, v2, Landroidx/collection/z2;->b:I

    .line 9
    invoke-direct {p0, v1, v2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 12
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 20
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 25
    invoke-static {p2, p3, p4}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 28
    move-result-wide p2

    .line 29
    invoke-virtual {p1, p2, p3}, Landroidx/collection/f2;->b0(J)Z

    .line 32
    invoke-interface {p5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 35
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 37
    return-void
.end method

.method public I(Landroidx/compose/ui/g0$d;)I
    .locals 3
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 10
    invoke-virtual {v2, v1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 20
    return v1

    .line 21
    :cond_0
    if-eq v1, v0, :cond_1

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, -0x1

    .line 27
    return p1
.end method

.method public final J(FZ)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    return v2

    .line 11
    :cond_0
    const/4 v0, 0x4

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p1, p2, v3, v0, v1}, Landroidx/compose/ui/node/x;->b(FZZILjava/lang/Object;)J

    .line 17
    move-result-wide p1

    .line 18
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 21
    move-result-wide v0

    .line 22
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/node/r;->b(JJ)I

    .line 25
    move-result p1

    .line 26
    if-lez p1, :cond_1

    .line 28
    return v2

    .line 29
    :cond_1
    return v3
.end method

.method public M(Landroidx/compose/ui/g0$d;)I
    .locals 2
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 4
    move-result v0

    .line 5
    :goto_0
    const/4 v1, -0x1

    .line 6
    if-ge v1, v0, :cond_1

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 10
    invoke-virtual {v1, v0}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    return v0

    .line 21
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v1
.end method

.method public O(I)Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public Q()Landroidx/compose/ui/g0$d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public S()Landroidx/compose/ui/g0$d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public Y(ILandroidx/compose/ui/g0$d;)Landroidx/compose/ui/g0$d;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string p2, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final a0(Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 8
    return-void
.end method

.method public bridge synthetic add(ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Operation is not supported for read-only collection"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic add(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public addAll(ILjava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+",
            "Landroidx/compose/ui/g0$d;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Operation is not supported for read-only collection"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Landroidx/compose/ui/g0$d;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic addFirst(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public bridge synthetic addLast(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    iget v0, v0, Landroidx/collection/z2;->b:I

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 9
    return-void
.end method

.method public final c0(Landroidx/compose/ui/g0$d;FZLkotlin/jvm/functions/Function0;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0$d;",
            "FZ",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 3
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_2

    .line 10
    iget v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 12
    add-int/lit8 v1, v0, 0x1

    .line 14
    iget-object v3, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 16
    iget v3, v3, Landroidx/collection/z2;->b:I

    .line 18
    invoke-direct {p0, v1, v3}, Landroidx/compose/ui/node/w;->X(II)V

    .line 21
    iget v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    iput v1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 29
    invoke-virtual {v1, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 34
    invoke-static {p2, p3, v2}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 37
    move-result-wide p2

    .line 38
    invoke-virtual {p1, p2, p3}, Landroidx/collection/f2;->b0(J)Z

    .line 41
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 44
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 48
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 51
    move-result p1

    .line 52
    if-eq v0, p1, :cond_1

    .line 54
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 57
    move-result-wide p1

    .line 58
    invoke-static {p1, p2}, Landroidx/compose/ui/node/r;->i(J)Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_0

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-void

    .line 66
    :cond_1
    :goto_0
    iget p1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 68
    add-int/lit8 p1, p1, 0x1

    .line 70
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/w;->U(I)V

    .line 73
    return-void

    .line 74
    :cond_2
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 77
    move-result-wide v0

    .line 78
    iget v3, p0, Landroidx/compose/ui/node/w;->c:I

    .line 80
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 83
    move-result v4

    .line 84
    iput v4, p0, Landroidx/compose/ui/node/w;->c:I

    .line 86
    add-int/lit8 v5, v4, 0x1

    .line 88
    iget-object v6, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 90
    iget v6, v6, Landroidx/collection/z2;->b:I

    .line 92
    invoke-direct {p0, v5, v6}, Landroidx/compose/ui/node/w;->X(II)V

    .line 95
    iget v5, p0, Landroidx/compose/ui/node/w;->c:I

    .line 97
    add-int/lit8 v5, v5, 0x1

    .line 99
    iput v5, p0, Landroidx/compose/ui/node/w;->c:I

    .line 101
    iget-object v5, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 103
    invoke-virtual {v5, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 106
    iget-object p1, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 108
    invoke-static {p2, p3, v2}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 111
    move-result-wide p2

    .line 112
    invoke-virtual {p1, p2, p3}, Landroidx/collection/f2;->b0(J)Z

    .line 115
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 118
    iput v4, p0, Landroidx/compose/ui/node/w;->c:I

    .line 120
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 123
    move-result-wide p1

    .line 124
    iget p3, p0, Landroidx/compose/ui/node/w;->c:I

    .line 126
    add-int/lit8 p3, p3, 0x1

    .line 128
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 131
    move-result p4

    .line 132
    if-ge p3, p4, :cond_4

    .line 134
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/node/r;->b(JJ)I

    .line 137
    move-result p3

    .line 138
    if-lez p3, :cond_4

    .line 140
    add-int/lit8 p3, v3, 0x1

    .line 142
    invoke-static {p1, p2}, Landroidx/compose/ui/node/r;->i(J)Z

    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_3

    .line 148
    iget p1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 150
    add-int/lit8 p1, p1, 0x2

    .line 152
    goto :goto_1

    .line 153
    :cond_3
    iget p1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 155
    add-int/lit8 p1, p1, 0x1

    .line 157
    :goto_1
    invoke-direct {p0, p3, p1}, Landroidx/compose/ui/node/w;->X(II)V

    .line 160
    goto :goto_2

    .line 161
    :cond_4
    iget p1, p0, Landroidx/compose/ui/node/w;->c:I

    .line 163
    add-int/lit8 p1, p1, 0x1

    .line 165
    iget-object p2, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 167
    iget p2, p2, Landroidx/collection/z2;->b:I

    .line 169
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/w;->X(II)V

    .line 172
    :goto_2
    iput v3, p0, Landroidx/compose/ui/node/w;->c:I

    .line 174
    return-void
.end method

.method public final clear()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/compose/ui/node/w;->c:I

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 6
    invoke-virtual {v0}, Landroidx/collection/n2;->l0()V

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/node/w;->b:Landroidx/collection/f2;

    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, v0, Landroidx/collection/z0;->b:I

    .line 14
    return-void
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/g0$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/ui/g0$d;

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/w;->s(Landroidx/compose/ui/g0$d;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public containsAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/compose/ui/g0$d;

    .line 19
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/w;->contains(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/w;->w(I)Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/g0$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/ui/g0$d;

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/w;->I(Landroidx/compose/ui/g0$d;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/compose/ui/g0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/w$a;

    .line 3
    const/4 v5, 0x7

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v1, p0

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/node/w$a;-><init>(Landroidx/compose/ui/node/w;IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-object v0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/g0$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/ui/g0$d;

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/w;->M(Landroidx/compose/ui/g0$d;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public listIterator()Ljava/util/ListIterator;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ListIterator<",
            "Landroidx/compose/ui/g0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/w$a;

    const/4 v5, 0x7

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/node/w$a;-><init>(Landroidx/compose/ui/node/w;IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Landroidx/compose/ui/g0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/compose/ui/node/w$a;

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move v2, p1

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/node/w$a;-><init>(Landroidx/compose/ui/node/w;IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public m(ILandroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string p2, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public n(Landroidx/compose/ui/g0$d;)Z
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public o(Landroidx/compose/ui/g0$d;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public q(Landroidx/compose/ui/g0$d;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public bridge synthetic removeFirst()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public bridge synthetic removeLast()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public replaceAll(Ljava/util/function/UnaryOperator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/UnaryOperator<",
            "Landroidx/compose/ui/g0$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public s(Landroidx/compose/ui/g0$d;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/w;->indexOf(Ljava/lang/Object;)I

    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public bridge synthetic set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string p2, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final size()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    iget v0, v0, Landroidx/collection/z2;->b:I

    .line 5
    return v0
.end method

.method public sort(Ljava/util/Comparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-",
            "Landroidx/compose/ui/g0$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public subList(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/g0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/w$b;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/ui/node/w$b;-><init>(Landroidx/compose/ui/node/w;II)V

    .line 6
    return-object v0
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/CollectionToArray;->a(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p0, p1}, Lkotlin/jvm/internal/CollectionToArray;->b(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public w(I)Landroidx/compose/ui/g0$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"

    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast p1, Landroidx/compose/ui/g0$d;

    .line 14
    return-object p1
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/w;->a:Landroidx/collection/n2;

    .line 3
    iget v0, v0, Landroidx/collection/z2;->b:I

    .line 5
    return v0
.end method

.method public final z()Z
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/w;->t()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->f(J)F

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    cmpg-float v2, v2, v3

    .line 12
    if-gez v2, :cond_0

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->j(J)Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 20
    invoke-static {v0, v1}, Landroidx/compose/ui/node/r;->i(J)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return v0
.end method
