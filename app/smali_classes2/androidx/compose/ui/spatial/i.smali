.class public final Landroidx/compose/ui/spatial/i;
.super Ljava/lang/Object;
.source "RectList.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 2 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,1268:1\n1170#1:1269\n1170#1:1270\n1170#1:1271\n1170#1:1272\n1063#1:1277\n1170#1:1278\n1064#1:1279\n1170#1:1280\n1065#1:1281\n1170#1:1282\n1066#1:1283\n1170#1:1284\n1067#1,4:1285\n703#2:1273\n703#2:1274\n703#2:1275\n703#2:1276\n*S KotlinDebug\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1063#1:1269\n1064#1:1270\n1065#1:1271\n1066#1:1272\n1044#1:1277\n1044#1:1278\n1044#1:1279\n1044#1:1280\n1044#1:1281\n1044#1:1282\n1044#1:1283\n1044#1:1284\n1044#1:1285,4\n1097#1:1273\n1098#1:1274\n1133#1:1275\n1134#1:1276\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008M\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001aH\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0012\u001a\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0012\u001a \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u0018\u001a(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u0016\u001a\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u0012\u001a\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u0012\u001a\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u001f\u0010\u0012\u001a\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008 \u0010\u0012\u001a\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008!\u0010\u0018\u001a(\u0010\"\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008\"\u0010\u001b\u001a\u0018\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0001\u0010\u0012\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008\u0002\u0010\u0012\u001a0\u0010(\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u0003H\u0080\u0008\u00a2\u0006\u0004\u0008(\u0010)\u001a\u0014\u0010*\u001a\u00020\u0003*\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008*\u0010+\u001aW\u00102\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u00082\u00103\u001a?\u00101\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u00081\u0010:\"\u0014\u0010<\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u00082\u0010;\"\u0014\u0010=\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u00081\u0010;\"\u0014\u0010?\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008>\u0010;\"\u0014\u0010A\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008@\u0010;\"\u0014\u0010C\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008B\u0010;\"\u0014\u0010D\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010;\"\u0014\u0010E\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010;\"\u0014\u0010F\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\"\u0010;\"\u0014\u0010G\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008!\u0010;\"\u0014\u0010H\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010;\"\u0014\u0010I\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010;\"\u0014\u0010J\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010;\"\u001a\u0010M\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010K\u001a\u0004\u0008>\u0010L\"\u001a\u0010N\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010K\u001a\u0004\u0008@\u0010L\"\u0014\u0010O\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008(\u0010K\"\u0014\u0010P\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008*\u0010K\"\u001a\u0010Q\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010K\u001a\u0004\u0008B\u0010L\"\u0014\u0010R\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010;\"\u0014\u0010S\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008 \u0010;\"\u0014\u0010T\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010;\"\u0014\u0010U\u001a\u00020\u00008\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010;\u00a8\u0006V"
    }
    d2 = {
        "",
        "x",
        "y",
        "",
        "n",
        "(II)J",
        "itemId",
        "parentId",
        "lastChildOffset",
        "",
        "updated",
        "focusable",
        "gesturable",
        "hasCallbacks",
        "m",
        "(IIIZZZZ)J",
        "meta",
        "w",
        "(J)I",
        "u",
        "t",
        "l",
        "(JI)J",
        "g",
        "(J)J",
        "j",
        "f",
        "(JZZ)J",
        "k",
        "q",
        "r",
        "v",
        "s",
        "i",
        "h",
        "xy",
        "srcLT",
        "srcRB",
        "destLT",
        "destRB",
        "o",
        "(JJJJ)Z",
        "p",
        "(Z)J",
        "axis",
        "queryL",
        "queryT",
        "queryR",
        "queryB",
        "b",
        "a",
        "(IIIIIIIII)I",
        "distanceMin",
        "distanceMax",
        "queryCrossAxisMax",
        "queryCrossAxisMin",
        "crossAxisMax",
        "crossAxisMin",
        "(IIIIII)I",
        "I",
        "LongsPerItem",
        "InitialSize",
        "c",
        "Lower25Bits",
        "d",
        "Lower10Bits",
        "e",
        "MaxSupportedId",
        "MaxSupportedLastChildOffset",
        "BitOffsetForParentId",
        "BitOffsetForLastChildOffset",
        "BitOffsetForUpdated",
        "BitOffsetForFocusable",
        "BitOffsetForGesturable",
        "BitOffsetForHasCallbacks",
        "J",
        "()J",
        "EverythingButLastChildOffset",
        "EverythingButParentId",
        "PackedIntsLowestBit",
        "PackedIntsHighestBit",
        "TombStone",
        "AxisNorth",
        "AxisSouth",
        "AxisWest",
        "AxisEast",
        "ui"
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
        "SMAP\nRectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 2 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,1268:1\n1170#1:1269\n1170#1:1270\n1170#1:1271\n1170#1:1272\n1063#1:1277\n1170#1:1278\n1064#1:1279\n1170#1:1280\n1065#1:1281\n1170#1:1282\n1066#1:1283\n1170#1:1284\n1067#1,4:1285\n703#2:1273\n703#2:1274\n703#2:1275\n703#2:1276\n*S KotlinDebug\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1063#1:1269\n1064#1:1270\n1065#1:1271\n1066#1:1272\n1044#1:1277\n1044#1:1278\n1044#1:1279\n1044#1:1280\n1044#1:1281\n1044#1:1282\n1044#1:1283\n1044#1:1284\n1044#1:1285,4\n1097#1:1273\n1098#1:1274\n1133#1:1275\n1134#1:1276\n*E\n"
    }
.end annotation


# static fields
.field public static final a:I = 0x3

.field public static final b:I = 0x40

.field private static final c:I = 0x1ffffff

.field public static final d:I = 0x3ff

.field private static final e:I = 0x1ffffff

.field public static final f:I = 0x3ff

.field public static final g:I = 0x19

.field public static final h:I = 0x32

.field public static final i:I = 0x3c

.field public static final j:I = 0x3d

.field public static final k:I = 0x3e

.field public static final l:I = 0x3f

.field private static final m:J

.field private static final n:J

.field private static final o:J = 0x100000001L

.field private static final p:J = -0x7fffffff80000000L

.field private static final q:J

.field public static final r:I = 0x0

.field public static final s:I = 0x1

.field public static final t:I = 0x2

.field public static final u:I = 0x3


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    const/16 v0, 0x3ff

    .line 3
    int-to-long v1, v0

    .line 4
    invoke-static {v1, v2}, Lkotlin/ULong;->h(J)J

    .line 7
    const/16 v3, 0x32

    .line 9
    shl-long/2addr v1, v3

    .line 10
    const-wide/16 v4, -0x1

    .line 12
    xor-long/2addr v1, v4

    .line 13
    sput-wide v1, Landroidx/compose/ui/spatial/i;->m:J

    .line 15
    const v1, 0x1ffffff

    .line 18
    int-to-long v6, v1

    .line 19
    const/16 v2, 0x19

    .line 21
    shl-long/2addr v6, v2

    .line 22
    xor-long/2addr v4, v6

    .line 23
    sput-wide v4, Landroidx/compose/ui/spatial/i;->n:J

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    .line 29
    move-result v0

    .line 30
    int-to-long v4, v0

    .line 31
    shl-long v3, v4, v3

    .line 33
    int-to-long v0, v1

    .line 34
    shl-long v5, v0, v2

    .line 36
    or-long v2, v3, v5

    .line 38
    or-long/2addr v0, v2

    .line 39
    sput-wide v0, Landroidx/compose/ui/spatial/i;->q:J

    .line 41
    return-void
.end method

.method public static final a(IIIIIIIII)I
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_3

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/4 p1, 0x3

    .line 10
    if-eq p0, p1, :cond_0

    .line 12
    const p0, 0x7fffffff

    .line 15
    return p0

    .line 16
    :cond_0
    move p1, p4

    .line 17
    move p4, p2

    .line 18
    move p2, p3

    .line 19
    move p3, p1

    .line 20
    move p1, p5

    .line 21
    move p5, p8

    .line 22
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/i;->b(IIIIII)I

    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_1
    move p3, p4

    .line 28
    move p5, p8

    .line 29
    move p4, p2

    .line 30
    move p2, p7

    .line 31
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/i;->b(IIIIII)I

    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_2
    move p2, p4

    .line 37
    move p4, p1

    .line 38
    move p1, p6

    .line 39
    move p6, p5

    .line 40
    move p5, p7

    .line 41
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/i;->b(IIIIII)I

    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_3
    move p4, p1

    .line 47
    move p1, p2

    .line 48
    move p6, p5

    .line 49
    move p5, p7

    .line 50
    move p2, p8

    .line 51
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/i;->b(IIIIII)I

    .line 54
    move-result p0

    .line 55
    return p0
.end method

.method public static final b(IIIIII)I
    .locals 0

    .prologue
    .line 1
    sub-int/2addr p0, p1

    .line 2
    sub-int p1, p2, p3

    .line 4
    invoke-static {p3, p5}, Ljava/lang/Math;->max(II)I

    .line 7
    move-result p3

    .line 8
    add-int/2addr p3, p1

    .line 9
    invoke-static {p2, p4}, Ljava/lang/Math;->min(II)I

    .line 12
    move-result p1

    .line 13
    sub-int/2addr p3, p1

    .line 14
    add-int/lit8 p0, p0, 0x1

    .line 16
    add-int/lit8 p3, p3, 0x1

    .line 18
    mul-int/2addr p3, p0

    .line 19
    return p3
.end method

.method public static final c()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/spatial/i;->m:J

    .line 3
    return-wide v0
.end method

.method public static final d()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/spatial/i;->n:J

    .line 3
    return-wide v0
.end method

.method public static final e()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/spatial/i;->q:J

    .line 3
    return-wide v0
.end method

.method public static final f(JZZ)J
    .locals 4

    .prologue
    .line 1
    const-wide v0, -0x6000000000000001L

    .line 6
    and-long/2addr p0, v0

    .line 7
    int-to-long v0, p2

    .line 8
    const-wide/high16 v2, 0x2000000000000000L

    .line 10
    mul-long/2addr v0, v2

    .line 11
    or-long/2addr p0, v0

    .line 12
    int-to-long p2, p3

    .line 13
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 15
    mul-long/2addr p2, v0

    .line 16
    or-long/2addr p0, p2

    .line 17
    return-wide p0
.end method

.method public static final g(J)J
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x1000000000000000L

    .line 3
    or-long/2addr p0, v0

    .line 4
    return-wide p0
.end method

.method public static final h(JZZ)J
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0x6fffffffffffffffL    # 3.1050361846014175E231

    .line 6
    and-long/2addr p0, v0

    .line 7
    int-to-long v0, p2

    .line 8
    const-wide/high16 v2, 0x1000000000000000L

    .line 10
    mul-long/2addr v0, v2

    .line 11
    or-long/2addr p0, v0

    .line 12
    int-to-long p2, p3

    .line 13
    const-wide/high16 v0, -0x8000000000000000L

    .line 15
    mul-long/2addr p2, v0

    .line 16
    or-long/2addr p0, p2

    .line 17
    return-wide p0
.end method

.method public static final i(J)J
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x3f

    .line 3
    shr-long v0, p0, v0

    .line 5
    const-wide/16 v2, 0x1

    .line 7
    and-long/2addr v0, v2

    .line 8
    const/16 v2, 0x3c

    .line 10
    shl-long/2addr v0, v2

    .line 11
    or-long/2addr p0, v0

    .line 12
    return-wide p0
.end method

.method public static final j(J)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x1000000000000001L    # -3.1050361846014175E231

    .line 6
    and-long/2addr p0, v0

    .line 7
    return-wide p0
.end method

.method public static final k(JI)J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/spatial/i;->m:J

    .line 3
    and-long/2addr p0, v0

    .line 4
    const/16 v0, 0x3ff

    .line 6
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 9
    move-result p2

    .line 10
    int-to-long v0, p2

    .line 11
    const/16 p2, 0x32

    .line 13
    shl-long/2addr v0, p2

    .line 14
    or-long/2addr p0, v0

    .line 15
    return-wide p0
.end method

.method public static final l(JI)J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/spatial/i;->n:J

    .line 3
    and-long/2addr p0, v0

    .line 4
    const v0, 0x1ffffff

    .line 7
    and-int/2addr p2, v0

    .line 8
    int-to-long v0, p2

    .line 9
    const/16 p2, 0x19

    .line 11
    shl-long/2addr v0, p2

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method public static final m(IIIZZZZ)J
    .locals 3

    .prologue
    .line 1
    int-to-long v0, p6

    .line 2
    const/16 p6, 0x3f

    .line 4
    shl-long/2addr v0, p6

    .line 5
    int-to-long p5, p5

    .line 6
    const/16 v2, 0x3e

    .line 8
    shl-long/2addr p5, v2

    .line 9
    or-long/2addr p5, v0

    .line 10
    int-to-long v0, p4

    .line 11
    const/16 p4, 0x3d

    .line 13
    shl-long/2addr v0, p4

    .line 14
    or-long p4, p5, v0

    .line 16
    int-to-long v0, p3

    .line 17
    const/16 p3, 0x3c

    .line 19
    shl-long/2addr v0, p3

    .line 20
    or-long p3, p4, v0

    .line 22
    const/16 p5, 0x3ff

    .line 24
    invoke-static {p2, p5}, Ljava/lang/Math;->min(II)I

    .line 27
    move-result p2

    .line 28
    int-to-long p5, p2

    .line 29
    const/16 p2, 0x32

    .line 31
    shl-long/2addr p5, p2

    .line 32
    or-long p2, p3, p5

    .line 34
    const p4, 0x1ffffff

    .line 37
    and-int/2addr p1, p4

    .line 38
    int-to-long p5, p1

    .line 39
    const/16 p1, 0x19

    .line 41
    shl-long/2addr p5, p1

    .line 42
    or-long p1, p2, p5

    .line 44
    and-int/2addr p0, p4

    .line 45
    int-to-long p3, p0

    .line 46
    or-long p0, p1, p3

    .line 48
    return-wide p0
.end method

.method public static final n(II)J
    .locals 4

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
    const-wide v2, 0xffffffffL

    .line 11
    and-long/2addr p0, v2

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method public static final o(JJJJ)Z
    .locals 0

    .prologue
    .line 1
    sub-long/2addr p6, p0

    .line 2
    const-wide p0, 0x100000001L

    .line 7
    sub-long/2addr p6, p0

    .line 8
    sub-long/2addr p2, p4

    .line 9
    sub-long/2addr p2, p0

    .line 10
    or-long p0, p6, p2

    .line 12
    const-wide p2, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 17
    and-long/2addr p0, p2

    .line 18
    const-wide/16 p2, 0x0

    .line 20
    cmp-long p0, p0, p2

    .line 22
    if-nez p0, :cond_0

    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public static final p(Z)J
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    return-wide v0
.end method

.method public static final q(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x3d

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method public static final r(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x3e

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method public static final s(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x3f

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method public static final t(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit16 p0, p0, 0x3ff

    .line 7
    return p0
.end method

.method public static final u(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x19

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    const p1, 0x1ffffff

    .line 8
    and-int/2addr p0, p1

    .line 9
    return p0
.end method

.method public static final v(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x3c

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method public static final w(J)I
    .locals 0

    .prologue
    .line 1
    long-to-int p0, p0

    .line 2
    const p1, 0x1ffffff

    .line 5
    and-int/2addr p0, p1

    .line 6
    return p0
.end method

.method public static final x(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    return p0
.end method

.method public static final y(J)I
    .locals 0

    .prologue
    .line 1
    long-to-int p0, p0

    .line 2
    return p0
.end method
