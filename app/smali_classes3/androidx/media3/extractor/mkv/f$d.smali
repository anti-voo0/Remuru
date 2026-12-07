.class final Landroidx/media3/extractor/mkv/f$d;
.super Ljava/lang/Object;
.source "MatroskaExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/z0;
.implements Landroidx/media3/extractor/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mkv/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mkv/f$d$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mkv/f$d$a;",
            ">;>;"
        }
    .end annotation
.end field

.field private final c:J

.field private final d:I


# direct methods
.method public constructor <init>(Landroid/util/SparseArray;JIJJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mkv/f$d$a;",
            ">;>;JIJJ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/mkv/f$d;->b:Landroid/util/SparseArray;

    .line 6
    iput-wide p2, p0, Landroidx/media3/extractor/mkv/f$d;->c:J

    .line 8
    iput p4, p0, Landroidx/media3/extractor/mkv/f$d;->d:I

    .line 10
    invoke-static/range {p1 .. p8}, Landroidx/media3/extractor/mkv/f$d;->l(Landroid/util/SparseArray;JIJJ)Landroidx/media3/extractor/g;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/mkv/f$d;->a:Landroidx/media3/extractor/g;

    .line 16
    return-void
.end method

.method private static l(Landroid/util/SparseArray;JIJJ)Landroidx/media3/extractor/g;
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mkv/f$d$a;",
            ">;>;JIJJ)",
            "Landroidx/media3/extractor/g;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/List;

    .line 7
    if-eqz p0, :cond_5

    .line 9
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result p3

    .line 13
    if-eqz p3, :cond_0

    .line 15
    goto/16 :goto_3

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 20
    move-result p3

    .line 21
    new-array v0, p3, [I

    .line 23
    new-array v1, p3, [J

    .line 25
    new-array v2, p3, [J

    .line 27
    new-array v3, p3, [J

    .line 29
    const/4 v4, 0x0

    .line 30
    move v5, v4

    .line 31
    :goto_0
    if-ge v5, p3, :cond_1

    .line 33
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Landroidx/media3/extractor/mkv/f$d$a;

    .line 39
    invoke-static {v6}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 42
    move-result-wide v7

    .line 43
    aput-wide v7, v3, v5

    .line 45
    invoke-static {v6}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 48
    move-result-wide v6

    .line 49
    aput-wide v6, v1, v5

    .line 51
    add-int/lit8 v5, v5, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    add-int/lit8 p0, p3, -0x1

    .line 56
    if-ge v4, p0, :cond_2

    .line 58
    add-int/lit8 p0, v4, 0x1

    .line 60
    aget-wide v5, v1, p0

    .line 62
    aget-wide v7, v1, v4

    .line 64
    sub-long/2addr v5, v7

    .line 65
    long-to-int v5, v5

    .line 66
    aput v5, v0, v4

    .line 68
    aget-wide v5, v3, p0

    .line 70
    aget-wide v7, v3, v4

    .line 72
    sub-long/2addr v5, v7

    .line 73
    aput-wide v5, v2, v4

    .line 75
    move v4, p0

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move p3, p0

    .line 78
    :goto_2
    if-lez p3, :cond_3

    .line 80
    aget-wide v4, v3, p3

    .line 82
    cmp-long v4, v4, p1

    .line 84
    if-ltz v4, :cond_3

    .line 86
    add-int/lit8 p3, p3, -0x1

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    add-long v4, p4, p6

    .line 91
    aget-wide v6, v1, p3

    .line 93
    sub-long/2addr v4, v6

    .line 94
    long-to-int v4, v4

    .line 95
    aput v4, v0, p3

    .line 97
    aget-wide v4, v3, p3

    .line 99
    sub-long/2addr p1, v4

    .line 100
    aput-wide p1, v2, p3

    .line 102
    if-ge p3, p0, :cond_4

    .line 104
    const-string p0, "MatroskaExtractor"

    .line 106
    const-string p1, "Discarding trailing cue points with timestamps greater than total duration."

    .line 108
    invoke-static {p0, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    add-int/lit8 p3, p3, 0x1

    .line 113
    invoke-static {v0, p3}, Ljava/util/Arrays;->copyOf([II)[I

    .line 116
    move-result-object v0

    .line 117
    invoke-static {v1, p3}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 120
    move-result-object v1

    .line 121
    invoke-static {v2, p3}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 124
    move-result-object v2

    .line 125
    invoke-static {v3, p3}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 128
    move-result-object v3

    .line 129
    :cond_4
    new-instance p0, Landroidx/media3/extractor/g;

    .line 131
    invoke-direct {p0, v0, v1, v2, v3}, Landroidx/media3/extractor/g;-><init>([I[J[J[J)V

    .line 134
    return-object p0

    .line 135
    :cond_5
    :goto_3
    const/4 p0, 0x0

    .line 136
    return-object p0
.end method


# virtual methods
.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$d;->a:Landroidx/media3/extractor/g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/g;->b(J)Landroidx/media3/extractor/s0$a;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 12
    sget-object p2, Landroidx/media3/extractor/t0;->c:Landroidx/media3/extractor/t0;

    .line 14
    invoke-direct {p1, p2, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 17
    return-object p1
.end method

.method public c()Landroidx/media3/extractor/g;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$d;->a:Landroidx/media3/extractor/g;

    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mkv/f$d;->d:I

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/extractor/mkv/f$d;->e(I)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$d;->b:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/List;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public i(JI)Landroidx/media3/extractor/s0$a;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mkv/f$d;->b:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    :cond_0
    iget v1, p0, Landroidx/media3/extractor/mkv/f$d;->d:I

    .line 19
    if-eq p3, v1, :cond_1

    .line 21
    iget-object p3, p0, Landroidx/media3/extractor/mkv/f$d;->b:Landroid/util/SparseArray;

    .line 23
    invoke-virtual {p3, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object p3

    .line 27
    move-object v0, p3

    .line 28
    check-cast v0, Ljava/util/List;

    .line 30
    :cond_1
    if-eqz v0, :cond_5

    .line 32
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 35
    move-result p3

    .line 36
    if-eqz p3, :cond_2

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    new-instance v1, Landroidx/media3/extractor/mkv/f$d$a;

    .line 41
    const-wide/16 v6, -0x1

    .line 43
    const/4 v8, 0x0

    .line 44
    const-wide/16 v4, -0x1

    .line 46
    move-wide v2, p1

    .line 47
    invoke-direct/range {v1 .. v8}, Landroidx/media3/extractor/mkv/f$d$a;-><init>(JJJLandroidx/media3/extractor/mkv/f$a;)V

    .line 50
    const/4 p1, 0x1

    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-static {v0, v1, p1, p2}, Landroidx/media3/common/util/r1;->l(Ljava/util/List;Ljava/lang/Comparable;ZZ)I

    .line 55
    move-result p3

    .line 56
    const/4 v1, -0x1

    .line 57
    if-eq p3, v1, :cond_4

    .line 59
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Landroidx/media3/extractor/mkv/f$d$a;

    .line 65
    new-instance v1, Landroidx/media3/extractor/t0;

    .line 67
    invoke-static {p2}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 70
    move-result-wide v4

    .line 71
    invoke-static {p2}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 74
    move-result-wide v6

    .line 75
    invoke-direct {v1, v4, v5, v6, v7}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 78
    invoke-static {p2}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 81
    move-result-wide v4

    .line 82
    cmp-long p2, v4, v2

    .line 84
    if-gez p2, :cond_3

    .line 86
    add-int/2addr p3, p1

    .line 87
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 90
    move-result p1

    .line 91
    if-ge p3, p1, :cond_3

    .line 93
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Landroidx/media3/extractor/mkv/f$d$a;

    .line 99
    new-instance p2, Landroidx/media3/extractor/t0;

    .line 101
    invoke-static {p1}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 104
    move-result-wide v2

    .line 105
    invoke-static {p1}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 108
    move-result-wide v4

    .line 109
    invoke-direct {p2, v2, v3, v4, v5}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 112
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 114
    invoke-direct {p1, v1, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 117
    return-object p1

    .line 118
    :cond_3
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 120
    invoke-direct {p1, v1, v1}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 123
    return-object p1

    .line 124
    :cond_4
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Landroidx/media3/extractor/mkv/f$d$a;

    .line 130
    new-instance p2, Landroidx/media3/extractor/s0$a;

    .line 132
    new-instance p3, Landroidx/media3/extractor/t0;

    .line 134
    invoke-static {p1}, Landroidx/media3/extractor/mkv/f$d$a;->c(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 137
    move-result-wide v0

    .line 138
    invoke-static {p1}, Landroidx/media3/extractor/mkv/f$d$a;->a(Landroidx/media3/extractor/mkv/f$d$a;)J

    .line 141
    move-result-wide v2

    .line 142
    invoke-direct {p3, v0, v1, v2, v3}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 145
    invoke-direct {p2, p3, p3}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 148
    return-object p2

    .line 149
    :cond_5
    :goto_0
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 151
    sget-object p2, Landroidx/media3/extractor/t0;->c:Landroidx/media3/extractor/t0;

    .line 153
    invoke-direct {p1, p2, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 156
    return-object p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mkv/f$d;->c:J

    .line 3
    return-wide v0
.end method
