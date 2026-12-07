.class public final Lcom/hivemq/client/internal/util/UnsignedDataTypes;
.super Ljava/lang/Object;
.source "UnsignedDataTypes.java"


# static fields
.field public static final UNSIGNED_INT_MAX_VALUE:J = 0xffffffffL

.field public static final UNSIGNED_SHORT_MAX_VALUE:I = 0xffff


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static isUnsignedInt(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const-wide v0, 0xffffffffL

    .line 12
    cmp-long p0, p0, v0

    .line 14
    if-gtz p0, :cond_0

    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public static isUnsignedShort(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const-wide/32 v0, 0xffff

    .line 10
    cmp-long p0, p0, v0

    .line 12
    if-gtz p0, :cond_0

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method
