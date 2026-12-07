.class public final Landroidx/compose/foundation/lazy/q;
.super Landroidx/compose/foundation/lazy/layout/i;
.source "LazyListCacheWindowStrategy.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/w0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n1#1,151:1\n65#1,4:152\n65#1,4:156\n*S KotlinDebug\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n41#1:152,4\n45#1:156,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J5\u0010\u000f\u001a\u00020\u000c*\u00020\u00072\u0006\u0010\t\u001a\u00020\u00082\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u000c*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u000c*\u00020\u00072\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u000c*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/q;",
        "Landroidx/compose/foundation/lazy/layout/i;",
        "Landroidx/compose/foundation/lazy/w0;",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "cacheWindow",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/b0;)V",
        "Landroidx/compose/foundation/lazy/v0;",
        "Landroidx/compose/foundation/lazy/i0;",
        "layoutInfo",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/lazy/layout/k;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "J",
        "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;Lkotlin/jvm/functions/Function1;)V",
        "",
        "delta",
        "e",
        "(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V",
        "g",
        "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "",
        "firstVisibleItemIndex",
        "a",
        "(Landroidx/compose/foundation/lazy/layout/z2;I)V",
        "Landroidx/compose/foundation/lazy/p;",
        "q",
        "Landroidx/compose/foundation/lazy/p;",
        "cacheWindowScope",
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
        "SMAP\nLazyListCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n1#1,151:1\n65#1,4:152\n65#1,4:156\n*S KotlinDebug\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n41#1:152,4\n45#1:156,4\n*E\n"
    }
.end annotation


# static fields
.field public static final r:I = 0x8


# instance fields
.field private final q:Landroidx/compose/foundation/lazy/p;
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

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/b0;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, p1, v2, v0, v1}, Landroidx/compose/foundation/lazy/layout/i;-><init>(Landroidx/compose/foundation/lazy/layout/b0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    new-instance p1, Landroidx/compose/foundation/lazy/p;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, Landroidx/compose/foundation/lazy/q;->q:Landroidx/compose/foundation/lazy/p;

    .line 14
    return-void
.end method

.method private final J(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/v0;",
            "Landroidx/compose/foundation/lazy/i0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q;->q:Landroidx/compose/foundation/lazy/p;

    .line 3
    iput-object p2, v0, Landroidx/compose/foundation/lazy/p;->a:Landroidx/compose/foundation/lazy/i0;

    .line 5
    iput-object p1, v0, Landroidx/compose/foundation/lazy/p;->b:Landroidx/compose/foundation/lazy/v0;

    .line 7
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/lazy/layout/z2;I)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/z2;->e()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/z2;->e()I

    .line 13
    move-result v0

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    :goto_1
    if-ge v1, v0, :cond_1

    .line 17
    add-int v2, p2, v1

    .line 19
    invoke-interface {p1, v2}, Landroidx/compose/foundation/lazy/layout/z2;->d(I)V

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    return-void
.end method

.method public e(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q;->q:Landroidx/compose/foundation/lazy/p;

    .line 3
    iput-object p3, v0, Landroidx/compose/foundation/lazy/p;->a:Landroidx/compose/foundation/lazy/i0;

    .line 5
    iput-object p1, v0, Landroidx/compose/foundation/lazy/p;->b:Landroidx/compose/foundation/lazy/v0;

    .line 7
    invoke-virtual {p0, v0, p2}, Landroidx/compose/foundation/lazy/layout/i;->A(Landroidx/compose/foundation/lazy/layout/k;F)V

    .line 10
    return-void
.end method

.method public g(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/q;->q:Landroidx/compose/foundation/lazy/p;

    .line 3
    iput-object p2, v0, Landroidx/compose/foundation/lazy/p;->a:Landroidx/compose/foundation/lazy/i0;

    .line 5
    iput-object p1, v0, Landroidx/compose/foundation/lazy/p;->b:Landroidx/compose/foundation/lazy/v0;

    .line 7
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/lazy/layout/i;->B(Landroidx/compose/foundation/lazy/layout/k;)V

    .line 10
    return-void
.end method
