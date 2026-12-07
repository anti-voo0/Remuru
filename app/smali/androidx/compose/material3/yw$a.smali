.class public final Landroidx/compose/material3/yw$a;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/yw;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1118:1\n32#2:1119\n32#2:1121\n80#3:1120\n80#3:1122\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n*L\n982#1:1119\n987#1:1121\n982#1:1120\n987#1:1122\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material3/yw$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/internal/l1;",
        "month",
        "Landroidx/compose/material3/internal/g1;",
        "startDate",
        "endDate",
        "Landroidx/compose/material3/yw;",
        "a",
        "(Landroidx/compose/material3/internal/l1;Landroidx/compose/material3/internal/g1;Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/yw;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1118:1\n32#2:1119\n32#2:1121\n80#3:1120\n80#3:1122\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/SelectedRangeInfo$Companion\n*L\n982#1:1119\n987#1:1121\n982#1:1120\n987#1:1122\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/material3/internal/l1;Landroidx/compose/material3/internal/g1;Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/yw;
    .locals 11
    .param p1    # Landroidx/compose/material3/internal/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/internal/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/material3/internal/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/material3/internal/g1;->k()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->j()J

    .line 8
    move-result-wide v2

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-gtz v0, :cond_5

    .line 13
    invoke-virtual {p3}, Landroidx/compose/material3/internal/g1;->k()J

    .line 16
    move-result-wide v0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->m()J

    .line 20
    move-result-wide v2

    .line 21
    cmp-long v0, v0, v2

    .line 23
    if-gez v0, :cond_0

    .line 25
    goto/16 :goto_4

    .line 27
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/material3/internal/g1;->k()J

    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->m()J

    .line 34
    move-result-wide v2

    .line 35
    cmp-long v0, v0, v2

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x1

    .line 39
    if-ltz v0, :cond_1

    .line 41
    move v8, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v8, v1

    .line 44
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/material3/internal/g1;->k()J

    .line 47
    move-result-wide v3

    .line 48
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->j()J

    .line 51
    move-result-wide v5

    .line 52
    cmp-long v0, v3, v5

    .line 54
    if-gtz v0, :cond_2

    .line 56
    move v9, v2

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move v9, v1

    .line 59
    :goto_1
    if-eqz v8, :cond_3

    .line 61
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->i()I

    .line 64
    move-result v0

    .line 65
    invoke-virtual {p2}, Landroidx/compose/material3/internal/g1;->i()I

    .line 68
    move-result p2

    .line 69
    add-int/2addr p2, v0

    .line 70
    sub-int/2addr p2, v2

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->i()I

    .line 75
    move-result p2

    .line 76
    :goto_2
    if-eqz v9, :cond_4

    .line 78
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->i()I

    .line 81
    move-result p1

    .line 82
    invoke-virtual {p3}, Landroidx/compose/material3/internal/g1;->i()I

    .line 85
    move-result p3

    .line 86
    add-int/2addr p3, p1

    .line 87
    sub-int/2addr p3, v2

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->i()I

    .line 92
    move-result p3

    .line 93
    invoke-virtual {p1}, Landroidx/compose/material3/internal/l1;->l()I

    .line 96
    move-result p1

    .line 97
    add-int/2addr p1, p3

    .line 98
    add-int/lit8 p3, p1, -0x1

    .line 100
    :goto_3
    rem-int/lit8 p1, p2, 0x7

    .line 102
    div-int/lit8 p2, p2, 0x7

    .line 104
    int-to-long v0, p1

    .line 105
    const/16 p1, 0x20

    .line 107
    shl-long/2addr v0, p1

    .line 108
    int-to-long v2, p2

    .line 109
    const-wide v4, 0xffffffffL

    .line 114
    and-long/2addr v2, v4

    .line 115
    or-long/2addr v0, v2

    .line 116
    rem-int/lit8 p2, p3, 0x7

    .line 118
    div-int/lit8 p3, p3, 0x7

    .line 120
    int-to-long v2, p2

    .line 121
    shl-long p1, v2, p1

    .line 123
    int-to-long v2, p3

    .line 124
    and-long/2addr v2, v4

    .line 125
    or-long v6, p1, v2

    .line 127
    new-instance v3, Landroidx/compose/material3/yw;

    .line 129
    const/4 v10, 0x0

    .line 130
    move-wide v4, v0

    .line 131
    invoke-direct/range {v3 .. v10}, Landroidx/compose/material3/yw;-><init>(JJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 134
    return-object v3

    .line 135
    :cond_5
    :goto_4
    const/4 p1, 0x0

    .line 136
    return-object p1
.end method
