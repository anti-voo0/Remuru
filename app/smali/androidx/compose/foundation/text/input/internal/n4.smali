.class public final Landroidx/compose/foundation/text/input/internal/n4;
.super Ljava/lang/Object;
.source "OffsetMappingCalculator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOffsetMappingCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OpArray\n*L\n1#1,419:1\n97#2,4:420\n395#3,21:424\n*S KotlinDebug\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n*L\n266#1:420,4\n302#1:424,21\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ7\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0018\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/n4;",
        "",
        "<init>",
        "()V",
        "",
        "offset",
        "",
        "fromSource",
        "Landroidx/compose/ui/text/t4;",
        "a",
        "(IZ)J",
        "opOffset",
        "untransformedLen",
        "transformedLen",
        "d",
        "(IIIIZ)J",
        "sourceStart",
        "sourceEnd",
        "newLength",
        "",
        "e",
        "(III)V",
        "c",
        "(I)J",
        "b",
        "Landroidx/compose/foundation/text/input/internal/p4;",
        "[I",
        "ops",
        "I",
        "opsSize",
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
        "SMAP\nOffsetMappingCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OpArray\n*L\n1#1,419:1\n97#2,4:420\n395#3,21:424\n*S KotlinDebug\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n*L\n266#1:420,4\n302#1:424,21\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private a:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I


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

    .line 4
    const/16 v0, 0x1e

    .line 6
    new-array v0, v0, [I

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 10
    return-void
.end method

.method private final a(IZ)J
    .locals 15

    .prologue
    .line 1
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 3
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/n4;->b:I

    .line 5
    if-ltz v7, :cond_2

    .line 7
    const/16 v8, 0x20

    .line 9
    const-wide v9, 0xffffffffL

    .line 14
    if-nez p2, :cond_0

    .line 16
    add-int/lit8 v7, v7, -0x1

    .line 18
    move/from16 v1, p1

    .line 20
    move v11, v7

    .line 21
    move v7, v1

    .line 22
    :goto_0
    const/4 v2, -0x1

    .line 23
    if-ge v2, v11, :cond_3

    .line 25
    mul-int/lit8 v2, v11, 0x3

    .line 27
    move v3, v2

    .line 28
    aget v2, v6, v3

    .line 30
    add-int/lit8 v4, v3, 0x1

    .line 32
    aget v4, v6, v4

    .line 34
    add-int/lit8 v3, v3, 0x2

    .line 36
    aget v3, v6, v3

    .line 38
    move v0, v4

    .line 39
    move v4, v3

    .line 40
    move v3, v0

    .line 41
    move-object v0, p0

    .line 42
    move/from16 v5, p2

    .line 44
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/n4;->d(IIIIZ)J

    .line 47
    move-result-wide v12

    .line 48
    move v1, v7

    .line 49
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/n4;->d(IIIIZ)J

    .line 52
    move-result-wide v1

    .line 53
    invoke-static {v12, v13}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 56
    move-result v0

    .line 57
    shr-long v3, v1, v8

    .line 59
    long-to-int v3, v3

    .line 60
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 63
    move-result v0

    .line 64
    and-long v3, v12, v9

    .line 66
    long-to-int v3, v3

    .line 67
    and-long/2addr v1, v9

    .line 68
    long-to-int v1, v1

    .line 69
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 72
    move-result v7

    .line 73
    add-int/lit8 v11, v11, -0x1

    .line 75
    move v1, v0

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    const/4 v0, 0x0

    .line 78
    move/from16 v1, p1

    .line 80
    move v11, v1

    .line 81
    move v12, v0

    .line 82
    :goto_1
    if-ge v12, v7, :cond_1

    .line 84
    mul-int/lit8 v0, v12, 0x3

    .line 86
    aget v2, v6, v0

    .line 88
    add-int/lit8 v3, v0, 0x1

    .line 90
    aget v3, v6, v3

    .line 92
    add-int/lit8 v0, v0, 0x2

    .line 94
    aget v4, v6, v0

    .line 96
    move-object v0, p0

    .line 97
    move/from16 v5, p2

    .line 99
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/n4;->d(IIIIZ)J

    .line 102
    move-result-wide v13

    .line 103
    move v1, v11

    .line 104
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/n4;->d(IIIIZ)J

    .line 107
    move-result-wide v1

    .line 108
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 111
    move-result v0

    .line 112
    shr-long v3, v1, v8

    .line 114
    long-to-int v3, v3

    .line 115
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 118
    move-result v0

    .line 119
    and-long v3, v13, v9

    .line 121
    long-to-int v3, v3

    .line 122
    and-long/2addr v1, v9

    .line 123
    long-to-int v1, v1

    .line 124
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 127
    move-result v11

    .line 128
    add-int/lit8 v12, v12, 0x1

    .line 130
    move v1, v0

    .line 131
    goto :goto_1

    .line 132
    :cond_1
    move v7, v11

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    move/from16 v1, p1

    .line 136
    move v7, v1

    .line 137
    :cond_3
    :goto_2
    invoke-static {v1, v7}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 140
    move-result-wide v0

    .line 141
    return-wide v0
.end method

.method private final d(IIIIZ)J
    .locals 1

    .prologue
    .line 1
    if-eqz p5, :cond_0

    .line 3
    move v0, p3

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    move v0, p4

    .line 6
    :goto_0
    if-eqz p5, :cond_1

    .line 8
    move p3, p4

    .line 9
    :cond_1
    if-ge p1, p2, :cond_2

    .line 11
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 14
    move-result-wide p1

    .line 15
    return-wide p1

    .line 16
    :cond_2
    if-ne p1, p2, :cond_4

    .line 18
    if-nez v0, :cond_3

    .line 20
    add-int/2addr p3, p2

    .line 21
    invoke-static {p2, p3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 24
    move-result-wide p1

    .line 25
    return-wide p1

    .line 26
    :cond_3
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 29
    move-result-wide p1

    .line 30
    return-wide p1

    .line 31
    :cond_4
    add-int p4, p2, v0

    .line 33
    if-ge p1, p4, :cond_6

    .line 35
    if-nez p3, :cond_5

    .line 37
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 40
    move-result-wide p1

    .line 41
    return-wide p1

    .line 42
    :cond_5
    add-int/2addr p3, p2

    .line 43
    invoke-static {p2, p3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 46
    move-result-wide p1

    .line 47
    return-wide p1

    .line 48
    :cond_6
    sub-int/2addr p1, v0

    .line 49
    add-int/2addr p1, p3

    .line 50
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 53
    move-result-wide p1

    .line 54
    return-wide p1
.end method


# virtual methods
.method public final b(I)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/n4;->a(IZ)J

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public final c(I)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/n4;->a(IZ)J

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public final e(III)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ltz p3, :cond_0

    .line 4
    move v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-nez v1, :cond_1

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    const-string v2, "Expected newLen to be \u2265 0, was "

    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 26
    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 29
    move-result p1

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 33
    move-result p2

    .line 34
    sub-int/2addr p2, p1

    .line 35
    const/4 v1, 0x2

    .line 36
    if-ge p2, v1, :cond_2

    .line 38
    if-ne p2, p3, :cond_2

    .line 40
    return-void

    .line 41
    :cond_2
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/n4;->b:I

    .line 43
    add-int/2addr v2, v0

    .line 44
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 46
    array-length v3, v0

    .line 47
    div-int/lit8 v3, v3, 0x3

    .line 49
    if-le v2, v3, :cond_3

    .line 51
    mul-int/lit8 v3, v2, 0x2

    .line 53
    array-length v0, v0

    .line 54
    div-int/lit8 v0, v0, 0x3

    .line 56
    mul-int/2addr v0, v1

    .line 57
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v0

    .line 61
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 63
    invoke-static {v1, v0}, Landroidx/compose/foundation/text/input/internal/p4;->d([II)[I

    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 69
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n4;->a:[I

    .line 71
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/n4;->b:I

    .line 73
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/p4;->k([IIIII)V

    .line 76
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/n4;->b:I

    .line 78
    return-void
.end method
