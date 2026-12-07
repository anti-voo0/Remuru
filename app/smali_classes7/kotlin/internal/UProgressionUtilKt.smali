.class public final Lkotlin/internal/UProgressionUtilKt;
.super Ljava/lang/Object;
.source "UProgressionUtil.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\u001a\'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0001\u0010\u0004\u001a\'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0006\u001a\'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u0004\u001a\'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0006\u00a8\u0006\r"
    }
    d2 = {
        "Lkotlin/UInt;",
        "a",
        "b",
        "c",
        "(III)I",
        "Lkotlin/ULong;",
        "(JJJ)J",
        "start",
        "end",
        "",
        "step",
        "d",
        "",
        "kotlin-stdlib"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final a(III)I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p2}, Ljava/lang/Integer;->remainderUnsigned(II)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Integer;->remainderUnsigned(II)I

    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Ljava/lang/Integer;->compareUnsigned(II)I

    .line 12
    move-result v0

    .line 13
    sub-int/2addr p0, p1

    .line 14
    invoke-static {p0}, Lkotlin/UInt;->h(I)I

    .line 17
    if-ltz v0, :cond_0

    .line 19
    return p0

    .line 20
    :cond_0
    add-int/2addr p0, p2

    .line 21
    return p0
.end method

.method private static final b(JJJ)J
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1, p4, p5}, Ljava/lang/Long;->remainderUnsigned(JJ)J

    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p2, p3, p4, p5}, Ljava/lang/Long;->remainderUnsigned(JJ)J

    .line 8
    move-result-wide p2

    .line 9
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 12
    move-result v0

    .line 13
    sub-long/2addr p0, p2

    .line 14
    invoke-static {p0, p1}, Lkotlin/ULong;->h(J)J

    .line 17
    if-ltz v0, :cond_0

    .line 19
    return-wide p0

    .line 20
    :cond_0
    add-long/2addr p0, p4

    .line 21
    return-wide p0
.end method

.method public static final c(JJJ)J
    .locals 4
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lkotlin/SinceKotlin;
        version = "1.3"
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p4, v0

    .line 5
    if-lez v0, :cond_1

    .line 7
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 13
    move-wide p0, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p4, p5}, Lkotlin/ULong;->h(J)J

    .line 18
    move-wide v2, p2

    .line 19
    move-wide p2, p0

    .line 20
    move-wide p0, v2

    .line 21
    invoke-static/range {p0 .. p5}, Lkotlin/internal/UProgressionUtilKt;->b(JJJ)J

    .line 24
    move-result-wide p2

    .line 25
    sub-long p2, p0, p2

    .line 27
    return-wide p2

    .line 28
    :cond_1
    move-wide v2, p2

    .line 29
    move-wide p2, p0

    .line 30
    move-wide p0, v2

    .line 31
    if-gez v0, :cond_3

    .line 33
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 36
    move-result v0

    .line 37
    if-gtz v0, :cond_2

    .line 39
    :goto_0
    return-wide p0

    .line 40
    :cond_2
    neg-long p4, p4

    .line 41
    invoke-static {p4, p5}, Lkotlin/ULong;->h(J)J

    .line 44
    move-wide v2, p2

    .line 45
    move-wide p2, p0

    .line 46
    move-wide p0, v2

    .line 47
    invoke-static/range {p0 .. p5}, Lkotlin/internal/UProgressionUtilKt;->b(JJJ)J

    .line 50
    move-result-wide p0

    .line 51
    add-long/2addr p2, p0

    .line 52
    return-wide p2

    .line 53
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    const-string p1, "Step is zero."

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p0
.end method

.method public static final d(III)I
    .locals 1
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lkotlin/SinceKotlin;
        version = "1.3"
    .end annotation

    .prologue
    .line 1
    if-lez p2, :cond_1

    .line 3
    invoke-static {p0, p1}, Ljava/lang/Integer;->compareUnsigned(II)I

    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p2}, Lkotlin/UInt;->h(I)I

    .line 13
    invoke-static {p1, p0, p2}, Lkotlin/internal/UProgressionUtilKt;->a(III)I

    .line 16
    move-result p0

    .line 17
    sub-int/2addr p1, p0

    .line 18
    return p1

    .line 19
    :cond_1
    if-gez p2, :cond_3

    .line 21
    invoke-static {p0, p1}, Ljava/lang/Integer;->compareUnsigned(II)I

    .line 24
    move-result v0

    .line 25
    if-gtz v0, :cond_2

    .line 27
    :goto_0
    return p1

    .line 28
    :cond_2
    neg-int p2, p2

    .line 29
    invoke-static {p2}, Lkotlin/UInt;->h(I)I

    .line 32
    invoke-static {p0, p1, p2}, Lkotlin/internal/UProgressionUtilKt;->a(III)I

    .line 35
    move-result p0

    .line 36
    add-int/2addr p1, p0

    .line 37
    return p1

    .line 38
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 40
    const-string p1, "Step is zero."

    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw p0
.end method
