.class final Landroidx/media3/exoplayer/audio/p;
.super Ljava/lang/Object;
.source "AudioDescriptorUtil.java"


# static fields
.field static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "AudioDescriptorUtil"

    sput-object v0, Landroidx/media3/exoplayer/audio/p;->a:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Ljava/lang/Integer;Ljava/lang/Integer;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 16
    move-result p0

    .line 17
    sub-int/2addr p1, p0

    .line 18
    return p1
.end method

.method public static b(Ljava/util/List;)Lcom/google/common/collect/k6;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/AudioDescriptor;",
            ">;)",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_4

    .line 7
    if-nez p0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object p0

    .line 19
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_3

    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/k;->a(Ljava/lang/Object;)Landroid/media/AudioDescriptor;

    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/l;->a(Landroid/media/AudioDescriptor;)I

    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/m;->a(Landroid/media/AudioDescriptor;)[B

    .line 43
    move-result-object v1

    .line 44
    array-length v2, v1

    .line 45
    const/4 v3, 0x3

    .line 46
    if-eq v2, v3, :cond_2

    .line 48
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    const-string v3, "Invalid SADB length: "

    .line 52
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    array-length v1, v1

    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    const-string v2, "AudioDescriptorUtil"

    .line 65
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/p;->d([B)I

    .line 72
    move-result v1

    .line 73
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    new-instance p0, Landroidx/media3/exoplayer/audio/n;

    .line 83
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 86
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->sort(Ljava/util/Comparator;)V

    .line 89
    invoke-static {v0}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_4
    :goto_1
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static c(Ljava/util/List;)Lcom/google/common/collect/k6;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/AudioDescriptor;",
            ">;)",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-lt v0, v1, :cond_4

    .line 7
    if-nez p0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/TreeSet;

    .line 12
    new-instance v1, Landroidx/media3/exoplayer/audio/o;

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-static {v1}, Ljava/util/Comparator;->comparing(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Comparator;->reversed()Ljava/util/Comparator;

    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 28
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object p0

    .line 32
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/k;->a(Ljava/lang/Object;)Landroid/media/AudioDescriptor;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/l;->a(Landroid/media/AudioDescriptor;)I

    .line 49
    move-result v2

    .line 50
    const/4 v3, 0x1

    .line 51
    if-ne v2, v3, :cond_1

    .line 53
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/m;->a(Landroid/media/AudioDescriptor;)[B

    .line 56
    move-result-object v1

    .line 57
    array-length v2, v1

    .line 58
    const/4 v4, 0x3

    .line 59
    if-eq v2, v4, :cond_2

    .line 61
    new-instance v2, Ljava/lang/StringBuilder;

    .line 63
    const-string v3, "Invalid SAD length: "

    .line 65
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    array-length v1, v1

    .line 69
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    const-string v2, "AudioDescriptorUtil"

    .line 78
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v2, 0x0

    .line 83
    aget-byte v1, v1, v2

    .line 85
    and-int/lit8 v2, v1, 0x7

    .line 87
    add-int/2addr v2, v3

    .line 88
    shr-int/2addr v1, v4

    .line 89
    and-int/lit8 v1, v1, 0xf

    .line 91
    if-ne v1, v3, :cond_1

    .line 93
    invoke-static {v2}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 96
    move-result v1

    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 104
    goto :goto_0

    .line 105
    :cond_3
    invoke-static {v0}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_4
    :goto_1
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 113
    move-result-object p0

    .line 114
    return-object p0
.end method

.method static d([B)I
    .locals 3
    .annotation build Landroidx/annotation/m1;
        otherwise = 0x2
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_12

    .line 8
    array-length v0, p0

    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    goto/16 :goto_0

    .line 14
    :cond_0
    aget-byte v0, p0, v2

    .line 16
    and-int/lit8 v1, v0, 0x1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    const/16 v2, 0xc

    .line 22
    :cond_1
    and-int/lit8 v1, v0, 0x2

    .line 24
    if-eqz v1, :cond_2

    .line 26
    or-int/lit8 v2, v2, 0x20

    .line 28
    :cond_2
    and-int/lit8 v1, v0, 0x4

    .line 30
    if-eqz v1, :cond_3

    .line 32
    or-int/lit8 v2, v2, 0x10

    .line 34
    :cond_3
    and-int/lit8 v1, v0, 0x8

    .line 36
    if-eqz v1, :cond_4

    .line 38
    or-int/lit16 v2, v2, 0xc0

    .line 40
    :cond_4
    and-int/lit8 v1, v0, 0x10

    .line 42
    if-eqz v1, :cond_5

    .line 44
    or-int/lit16 v2, v2, 0x400

    .line 46
    :cond_5
    and-int/lit8 v1, v0, 0x20

    .line 48
    if-eqz v1, :cond_6

    .line 50
    or-int/lit16 v2, v2, 0x300

    .line 52
    :cond_6
    and-int/lit16 v0, v0, 0x80

    .line 54
    if-eqz v0, :cond_7

    .line 56
    const/high16 v0, 0xc000000

    .line 58
    or-int/2addr v2, v0

    .line 59
    :cond_7
    const/4 v0, 0x1

    .line 60
    aget-byte v0, p0, v0

    .line 62
    and-int/lit8 v1, v0, 0x1

    .line 64
    if-eqz v1, :cond_8

    .line 66
    const v1, 0x14000

    .line 69
    or-int/2addr v2, v1

    .line 70
    :cond_8
    and-int/lit8 v1, v0, 0x2

    .line 72
    if-eqz v1, :cond_9

    .line 74
    or-int/lit16 v2, v2, 0x2000

    .line 76
    :cond_9
    and-int/lit8 v1, v0, 0x4

    .line 78
    if-eqz v1, :cond_a

    .line 80
    const v1, 0x8000

    .line 83
    or-int/2addr v2, v1

    .line 84
    :cond_a
    and-int/lit8 v1, v0, 0x8

    .line 86
    if-eqz v1, :cond_b

    .line 88
    or-int/lit16 v2, v2, 0x1800

    .line 90
    :cond_b
    and-int/lit8 v1, v0, 0x10

    .line 92
    if-eqz v1, :cond_c

    .line 94
    const/high16 v1, 0x2000000

    .line 96
    or-int/2addr v2, v1

    .line 97
    :cond_c
    and-int/lit8 v1, v0, 0x20

    .line 99
    if-eqz v1, :cond_d

    .line 101
    const/high16 v1, 0x40000

    .line 103
    or-int/2addr v2, v1

    .line 104
    :cond_d
    and-int/lit8 v1, v0, 0x40

    .line 106
    if-eqz v1, :cond_e

    .line 108
    or-int/lit16 v2, v2, 0x1800

    .line 110
    :cond_e
    and-int/lit16 v0, v0, 0x80

    .line 112
    if-eqz v0, :cond_f

    .line 114
    const/high16 v0, 0x300000

    .line 116
    or-int/2addr v2, v0

    .line 117
    :cond_f
    const/4 v0, 0x2

    .line 118
    aget-byte p0, p0, v0

    .line 120
    and-int/lit8 v0, p0, 0x1

    .line 122
    if-eqz v0, :cond_10

    .line 124
    const/high16 v0, 0xa0000

    .line 126
    or-int/2addr v2, v0

    .line 127
    :cond_10
    and-int/lit8 v0, p0, 0x2

    .line 129
    if-eqz v0, :cond_11

    .line 131
    const/high16 v0, 0x800000

    .line 133
    or-int/2addr v2, v0

    .line 134
    :cond_11
    and-int/lit8 p0, p0, 0x4

    .line 136
    if-eqz p0, :cond_12

    .line 138
    const/high16 p0, 0x1400000

    .line 140
    or-int/2addr p0, v2

    .line 141
    return p0

    .line 142
    :cond_12
    :goto_0
    return v2
.end method
