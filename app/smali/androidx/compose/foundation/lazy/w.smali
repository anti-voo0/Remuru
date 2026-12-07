.class public final Landroidx/compose/foundation/lazy/w;
.super Landroidx/compose/foundation/lazy/layout/d0;
.source "LazyListIntervalContent.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/b1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/foundation/lazy/layout/d0<",
        "Landroidx/compose/foundation/lazy/s;",
        ">;",
        "Landroidx/compose/foundation/lazy/b1;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n905#2:81\n1#3:82\n*S KotlinDebug\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n*L\n67#1:81\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0094\u0001\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000421\u0010\u0015\u001a-\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000c\u0012\u0008\u0008\r\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u00050\u0012\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017JA\u0010\u0018\u001a\u00020\u00052\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008\u0006H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019JG\u0010\u001a\u001a\u00020\u00052\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008\u0006H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR \u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0011\u0010(\u001a\u00020%8F\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/w;",
        "Landroidx/compose/foundation/lazy/layout/d0;",
        "Landroidx/compose/foundation/lazy/s;",
        "Landroidx/compose/foundation/lazy/b1;",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "count",
        "Lkotlin/ParameterName;",
        "name",
        "index",
        "",
        "key",
        "contentType",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/lazy/i;",
        "Landroidx/compose/runtime/q;",
        "itemContent",
        "n",
        "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "b",
        "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V",
        "a",
        "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V",
        "Landroidx/compose/foundation/lazy/layout/w2;",
        "Landroidx/compose/foundation/lazy/layout/w2;",
        "R",
        "()Landroidx/compose/foundation/lazy/layout/w2;",
        "intervals",
        "Landroidx/collection/y1;",
        "c",
        "Landroidx/collection/y1;",
        "_headerIndexes",
        "Landroidx/collection/m0;",
        "Q",
        "()Landroidx/collection/m0;",
        "headerIndexes",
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
        "SMAP\nLazyListIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n905#2:81\n1#3:82\n*S KotlinDebug\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n*L\n67#1:81\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final b:Landroidx/compose/foundation/lazy/layout/w2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/w2<",
            "Landroidx/compose/foundation/lazy/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/collection/y1;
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

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/b1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/d0;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/foundation/lazy/layout/w2;

    .line 6
    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/w2;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 11
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void
.end method

.method public static synthetic M(Lkotlin/jvm/functions/Function4;ILandroidx/compose/foundation/lazy/i;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/w;->V(Lkotlin/jvm/functions/Function4;ILandroidx/compose/foundation/lazy/i;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static N(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic O(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/lazy/i;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/w;->U(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/lazy/i;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static P(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final S(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final T(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final U(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/lazy/i;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 2
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x825
        key = -0x331bf287
        startOffset = 0x818
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p2, p4, 0x6

    .line 3
    if-nez p2, :cond_1

    .line 5
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    const/4 p2, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, 0x2

    .line 14
    :goto_0
    or-int/2addr p4, p2

    .line 15
    :cond_1
    and-int/lit16 p2, p4, 0x83

    .line 17
    const/16 v0, 0x82

    .line 19
    if-eq p2, v0, :cond_2

    .line 21
    const/4 p2, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 p2, 0x0

    .line 24
    :goto_1
    and-int/lit8 v0, p4, 0x1

    .line 26
    invoke-interface {p3, p2, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_4

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_3

    .line 38
    const/4 p2, -0x1

    .line 39
    const-string v0, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:56)"

    .line 41
    const v1, -0x331bf287

    .line 44
    invoke-static {v1, p4, p2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 47
    :cond_3
    and-int/lit8 p2, p4, 0xe

    .line 49
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    move-result-object p2

    .line 53
    invoke-interface {p0, p1, p3, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_5

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 69
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p0
.end method

.method private static final V(Lkotlin/jvm/functions/Function4;ILandroidx/compose/foundation/lazy/i;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x9c1
        key = -0x5eb1942e
        startOffset = 0x9a9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p4, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p4, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x1

    .line 26
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_4

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    const/4 v0, -0x1

    .line 39
    const-string v1, "androidx.compose.foundation.lazy.LazyListIntervalContent.stickyHeader.<anonymous> (LazyListIntervalContent.kt:70)"

    .line 41
    const v2, -0x5eb1942e

    .line 44
    invoke-static {v2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 47
    :cond_3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object p1

    .line 51
    and-int/lit8 p4, p4, 0xe

    .line 53
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    move-result-object p4

    .line 57
    invoke-interface {p0, p2, p1, p3, p4}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_5

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 73
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    return-object p0
.end method


# virtual methods
.method public I()Landroidx/compose/foundation/lazy/layout/p;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 3
    return-object v0
.end method

.method public final Q()Landroidx/collection/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->c:Landroidx/collection/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Landroidx/collection/n0;->c()Landroidx/collection/m0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public R()Landroidx/compose/foundation/lazy/layout/w2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/w2<",
            "Landroidx/compose/foundation/lazy/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 3
    return-object v0
.end method

.method public a(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/i;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->c:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    new-instance v0, Landroidx/collection/y1;

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v2, v1, v3}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object v0, p0, Landroidx/compose/foundation/lazy/w;->c:Landroidx/collection/y1;

    .line 15
    :cond_0
    iget-object v2, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 17
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/w2;->m()I

    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v2}, Landroidx/collection/y1;->b0(I)Z

    .line 24
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/w2;->m()I

    .line 29
    move-result v0

    .line 30
    new-instance v2, Landroidx/compose/foundation/lazy/v;

    .line 32
    invoke-direct {v2, p3, v0}, Landroidx/compose/foundation/lazy/v;-><init>(Lkotlin/jvm/functions/Function4;I)V

    .line 35
    new-instance p3, Landroidx/compose/runtime/internal/z;

    .line 37
    const v0, -0x5eb1942e

    .line 40
    invoke-direct {p3, v0, v1, v2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 43
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/w;->b(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 46
    return-void
.end method

.method public b(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/lazy/i;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/s;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    new-instance v2, Landroidx/compose/foundation/lazy/t;

    .line 9
    invoke-direct {v2, p1}, Landroidx/compose/foundation/lazy/t;-><init>(Ljava/lang/Object;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    new-instance p1, Landroidx/compose/foundation/lazy/t;

    .line 16
    invoke-direct {p1, p2}, Landroidx/compose/foundation/lazy/t;-><init>(Ljava/lang/Object;)V

    .line 19
    new-instance p2, Landroidx/compose/foundation/lazy/u;

    .line 21
    invoke-direct {p2, p3}, Landroidx/compose/foundation/lazy/u;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 24
    new-instance p3, Landroidx/compose/runtime/internal/z;

    .line 26
    const v3, -0x331bf287

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {p3, v3, v4, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 33
    invoke-direct {v1, v2, p1, p3}, Landroidx/compose/foundation/lazy/s;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 36
    invoke-virtual {v0, v4, v1}, Landroidx/compose/foundation/lazy/layout/w2;->c(ILjava/lang/Object;)V

    .line 39
    return-void
.end method

.method public n(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/i;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/w;->b:Landroidx/compose/foundation/lazy/layout/w2;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/s;

    .line 5
    invoke-direct {v1, p2, p3, p4}, Landroidx/compose/foundation/lazy/s;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 8
    invoke-virtual {v0, p1, v1}, Landroidx/compose/foundation/lazy/layout/w2;->c(ILjava/lang/Object;)V

    .line 11
    return-void
.end method
