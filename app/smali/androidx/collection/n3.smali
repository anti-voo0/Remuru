.class public final Landroidx/collection/n3;
.super Ljava/lang/Object;
.source "SieveCache.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSieveCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1148:1\n1147#1:1149\n1147#1:1150\n*S KotlinDebug\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1097#1:1149\n1099#1:1150\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0016\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u00081\u001a0\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0080\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a0\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0018\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a \u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u000f\u001a\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a \u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u000f\u001a \u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u000f\u001a\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u0012\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u00028\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u001c\u0012\u0004\u0008\u001d\u0010\u001e\"\u001a\u0010!\u001a\u00020\u00008\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u001a\u0012\u0004\u0008 \u0010\u001e\"\u0014\u0010\"\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u001a\"\u0014\u0010#\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001a\"\u0014\u0010$\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001a\"\u0014\u0010%\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001a\"\u0014\u0010&\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\"\u0014\u0010(\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u001a\"\u001a\u0010,\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008)\u0010+\"\u0014\u0010.\u001a\u00020\u00028\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008-\u0010\u001c\"\u0014\u00100\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008/\u0010\u001a\"\u001f\u00105\u001a\u00020\u0002*\u00020\u00008\u00c0\u0002X\u0081\u0004\u00a2\u0006\u000c\u0012\u0004\u00083\u00104\u001a\u0004\u00081\u00102\"\u001f\u00106\u001a\u00020\u0002*\u00020\u00008\u00c0\u0002X\u0081\u0004\u00a2\u0006\u000c\u0012\u0004\u0008/\u00104\u001a\u0004\u0008-\u00102\"\u0019\u00108\u001a\u00020\u0002*\u00020\u00008\u00c0\u0002X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u00102\"\u0019\u0010\u0013\u001a\u00020\u0002*\u00020\u00008\u00c0\u0002X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u00102\"\u0019\u0010\u0014\u001a\u00020\u0002*\u00020\u00008\u00c0\u0002X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u00102\u00a8\u0006:"
    }
    d2 = {
        "",
        "node",
        "",
        "previous",
        "next",
        "",
        "mapping",
        "e",
        "(JII[J)J",
        "",
        "d",
        "(JII[I)J",
        "c",
        "(I)J",
        "t",
        "(JI)J",
        "s",
        "a",
        "(J)J",
        "src",
        "dst",
        "f",
        "(II)J",
        "g",
        "b",
        "h",
        "J",
        "MaxSize",
        "I",
        "m",
        "()V",
        "NodeInvalidLink",
        "n",
        "NodeLinkMask",
        "NodeLinksMask",
        "NodeVisitedBit",
        "NodeMetaMask",
        "NodeMetaAndNextMask",
        "NodeMetaAndPreviousMask",
        "i",
        "EmptyNode",
        "j",
        "[J",
        "()[J",
        "EmptyNodes",
        "k",
        "InvalidMappingLink",
        "l",
        "InvalidMapping",
        "o",
        "(J)I",
        "p",
        "(J)V",
        "previousNode",
        "nextNode",
        "r",
        "visited",
        "q",
        "collection"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSieveCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1148:1\n1147#1:1149\n1147#1:1150\n*S KotlinDebug\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1097#1:1149\n1099#1:1150\n*E\n"
    }
.end annotation


# static fields
.field private static final a:J = 0x7ffffffeL

.field public static final b:I = 0x7fffffff

.field public static final c:J = 0x7fffffffL

.field public static final d:J = 0x3fffffffffffffffL

.field public static final e:J = 0x4000000000000000L

.field public static final f:J = -0x4000000000000000L

.field public static final g:J = -0x3fffffff80000001L

.field public static final h:J = -0x80000000L

.field public static final i:J = 0x3fffffffffffffffL

.field private static final j:[J
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final k:I = 0x7fffffff

.field public static final l:J = 0x7fffffff7fffffffL


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 4
    sput-object v0, Landroidx/collection/n3;->j:[J

    .line 6
    return-void
.end method

.method public static final a(J)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 6
    and-long/2addr p0, v0

    .line 7
    return-wide p0
.end method

.method public static final b(JI)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x100000000L

    .line 6
    and-long/2addr p0, v0

    .line 7
    int-to-long v0, p2

    .line 8
    or-long/2addr p0, v0

    .line 9
    return-wide p0
.end method

.method public static final c(I)J
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/32 v2, 0x7fffffff

    .line 5
    and-long/2addr v0, v2

    .line 6
    const-wide v2, 0x3fffffff80000000L    # 1.9999995231628418

    .line 11
    or-long/2addr v0, v2

    .line 12
    return-wide v0
.end method

.method public static final d(JII[I)J
    .locals 3
    .param p4    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "mapping"

    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/high16 v0, -0x4000000000000000L    # -2.0

    .line 8
    and-long/2addr p0, v0

    .line 9
    const v0, 0x7fffffff

    .line 12
    if-ne p2, v0, :cond_0

    .line 14
    move p2, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    aget p2, p4, p2

    .line 18
    :goto_0
    int-to-long v1, p2

    .line 19
    or-long/2addr p0, v1

    .line 20
    const/16 p2, 0x1f

    .line 22
    shl-long/2addr p0, p2

    .line 23
    if-ne p3, v0, :cond_1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    aget v0, p4, p3

    .line 28
    :goto_1
    int-to-long p2, v0

    .line 29
    or-long/2addr p0, p2

    .line 30
    return-wide p0
.end method

.method public static final e(JII[J)J
    .locals 5
    .param p4    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "mapping"

    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/high16 v0, -0x4000000000000000L    # -2.0

    .line 8
    and-long/2addr p0, v0

    .line 9
    const-wide v0, 0xffffffffL

    .line 14
    const v2, 0x7fffffff

    .line 17
    if-ne p2, v2, :cond_0

    .line 19
    move p2, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    aget-wide v3, p4, p2

    .line 23
    and-long/2addr v3, v0

    .line 24
    long-to-int p2, v3

    .line 25
    :goto_0
    int-to-long v3, p2

    .line 26
    or-long/2addr p0, v3

    .line 27
    const/16 p2, 0x1f

    .line 29
    shl-long/2addr p0, p2

    .line 30
    if-ne p3, v2, :cond_1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    aget-wide p2, p4, p3

    .line 35
    and-long/2addr p2, v0

    .line 36
    long-to-int v2, p2

    .line 37
    :goto_1
    int-to-long p2, v2

    .line 38
    or-long/2addr p0, p2

    .line 39
    return-wide p0
.end method

.method public static final f(II)J
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 4
    shl-long/2addr v0, p0

    .line 5
    int-to-long p0, p1

    .line 6
    or-long/2addr p0, v0

    .line 7
    return-wide p0
.end method

.method public static final g(JI)J
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr p0, v2

    .line 11
    or-long/2addr p0, v0

    .line 12
    return-wide p0
.end method

.method public static final h(J)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    and-long/2addr p0, v0

    .line 7
    const-wide v0, -0x100000000L

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method public static final i(J)I
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    and-long/2addr p0, v0

    .line 7
    long-to-int p0, p0

    .line 8
    return p0
.end method

.method public static final j()[J
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/collection/n3;->j:[J

    .line 3
    return-object v0
.end method

.method public static final k(J)I
    .locals 2

    .prologue
    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 4
    and-long/2addr p0, v0

    .line 5
    long-to-int p0, p0

    .line 6
    return p0
.end method

.method public static synthetic l(J)V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic m()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic n()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final o(J)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x1f

    .line 3
    shr-long/2addr p0, v0

    .line 4
    const-wide/32 v0, 0x7fffffff

    .line 7
    and-long/2addr p0, v0

    .line 8
    long-to-int p0, p0

    .line 9
    return p0
.end method

.method public static synthetic p(J)V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final q(J)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long/2addr p0, v0

    .line 4
    const-wide v0, 0xffffffffL

    .line 9
    and-long/2addr p0, v0

    .line 10
    long-to-int p0, p0

    .line 11
    return p0
.end method

.method public static final r(J)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x3e

    .line 3
    shr-long/2addr p0, v0

    .line 4
    const-wide/16 v0, 0x1

    .line 6
    and-long/2addr p0, v0

    .line 7
    long-to-int p0, p0

    .line 8
    return p0
.end method

.method public static final s(JI)J
    .locals 4

    .prologue
    .line 1
    const-wide/32 v0, -0x80000000

    .line 4
    and-long/2addr p0, v0

    .line 5
    int-to-long v0, p2

    .line 6
    const-wide/32 v2, 0x7fffffff

    .line 9
    and-long/2addr v0, v2

    .line 10
    or-long/2addr p0, v0

    .line 11
    return-wide p0
.end method

.method public static final t(JI)J
    .locals 4

    .prologue
    .line 1
    const-wide v0, -0x3fffffff80000001L    # -2.000000953674316

    .line 6
    and-long/2addr p0, v0

    .line 7
    int-to-long v0, p2

    .line 8
    const-wide/32 v2, 0x7fffffff

    .line 11
    and-long/2addr v0, v2

    .line 12
    const/16 p2, 0x1f

    .line 14
    shl-long/2addr v0, p2

    .line 15
    or-long/2addr p0, v0

    .line 16
    return-wide p0
.end method
