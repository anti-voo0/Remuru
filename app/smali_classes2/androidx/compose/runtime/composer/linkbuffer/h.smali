.class public final Landroidx/compose/runtime/composer/linkbuffer/h;
.super Ljava/lang/Object;
.source "GroupHandle.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGroupHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,131:1\n70#1:132\n70#1:133\n*S KotlinDebug\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n129#1:132\n130#1:133\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u001a,\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0003\u001a\u00060\u0000j\u0002`\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a7\u0010\n\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0008\u001a\u00060\u0000j\u0002`\u00012\n\u0010\t\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0003\u001a\u00060\u0000j\u0002`\u0001H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\"\u0018\u0010\u000e\u001a\u00060\u0004j\u0002`\u00058\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\"\u001c\u0010\u0010\u001a\u00020\u0000*\u00060\u0004j\u0002`\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u000f\"\u001c\u0010\u0003\u001a\u00020\u0000*\u00060\u0004j\u0002`\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000f*\u000c\u0008\u0000\u0010\u0012\"\u00020\u00042\u00020\u0004\u00a8\u0006\u0013"
    }
    d2 = {
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "groupContext",
        "group",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "c",
        "(II)J",
        "parent",
        "predecessor",
        "d",
        "(III)J",
        "a",
        "J",
        "NULL_GROUP_HANDLE",
        "(J)I",
        "context",
        "b",
        "GroupHandle",
        "runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nGroupHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,131:1\n70#1:132\n70#1:133\n*S KotlinDebug\n*F\n+ 1 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n129#1:132\n130#1:133\n*E\n"
    }
.end annotation


# static fields
.field public static final a:J = -0x1L


# direct methods
.method public static final a(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    ushr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    return p0
.end method

.method public static final b(J)I
    .locals 0

    .prologue
    .line 1
    long-to-int p0, p0

    .line 2
    return p0
.end method

.method public static final c(II)J
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 4
    shl-long/2addr v0, p0

    .line 5
    invoke-static {p1}, Lkotlin/UInt;->h(I)I

    .line 8
    int-to-long p0, p1

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr p0, v2

    .line 15
    or-long/2addr p0, v0

    .line 16
    return-wide p0
.end method

.method public static final d(III)J
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    const/16 v2, 0x20

    .line 8
    if-ltz p2, :cond_0

    .line 10
    int-to-long p0, p1

    .line 11
    shl-long/2addr p0, v2

    .line 12
    invoke-static {p2}, Lkotlin/UInt;->h(I)I

    .line 15
    :goto_0
    int-to-long v2, p2

    .line 16
    and-long/2addr v0, v2

    .line 17
    or-long/2addr p0, v0

    .line 18
    return-wide p0

    .line 19
    :cond_0
    int-to-long p0, p0

    .line 20
    shl-long/2addr p0, v2

    .line 21
    const/4 p2, -0x1

    .line 22
    invoke-static {p2}, Lkotlin/UInt;->h(I)I

    .line 25
    goto :goto_0
.end method
