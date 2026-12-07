.class public final Landroidx/media3/container/b;
.super Ljava/lang/Object;
.source "MdtaMetadataEntry.java"

# interfaces
.implements Landroidx/media3/common/g1$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:B = 0x0t

.field public static final k:B = 0x1t

.field public static final l:I = 0x0

.field public static final m:I = 0x0

.field public static final n:I = 0x1

.field public static final o:I = 0x17

.field public static final p:I = 0x43

.field public static final q:I = 0x4b

.field public static final r:I = 0x4e


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:[B

.field public final c:I

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "com.android.capture.fps"

    sput-object v0, Landroidx/media3/container/b;->e:Ljava/lang/String;

    const-string v0, "auxiliary.tracks.offset"

    sput-object v0, Landroidx/media3/container/b;->f:Ljava/lang/String;

    const-string v0, "auxiliary.tracks.length"

    sput-object v0, Landroidx/media3/container/b;->g:Ljava/lang/String;

    const-string v0, "auxiliary.tracks.map"

    sput-object v0, Landroidx/media3/container/b;->h:Ljava/lang/String;

    const-string v0, "auxiliary.tracks.interleaved"

    sput-object v0, Landroidx/media3/container/b;->i:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[BI)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, p3}, Landroidx/media3/container/b;-><init>(Ljava/lang/String;[BII)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[BII)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1, p2, p4}, Landroidx/media3/container/b;->f(Ljava/lang/String;[BI)V

    .line 4
    iput-object p1, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Landroidx/media3/container/b;->b:[B

    .line 6
    iput p3, p0, Landroidx/media3/container/b;->c:I

    .line 7
    iput p4, p0, Landroidx/media3/container/b;->d:I

    return-void
.end method

.method private static e(Ljava/util/List;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "track types = "

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x2c

    .line 9
    invoke-static {v1}, Lcom/google/common/base/a0;->o(C)Lcom/google/common/base/a0;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0, p0}, Lcom/google/common/base/a0;->f(Ljava/lang/StringBuilder;Ljava/lang/Iterable;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static f(Ljava/lang/String;[BI)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, -0x1

    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 11
    move-result v4

    .line 12
    sparse-switch v4, :sswitch_data_0

    .line 15
    goto :goto_0

    .line 16
    :sswitch_0
    const-string v4, "auxiliary.tracks.map"

    .line 18
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v3, v0

    .line 26
    goto :goto_0

    .line 27
    :sswitch_1
    const-string v4, "auxiliary.tracks.offset"

    .line 29
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x3

    .line 37
    goto :goto_0

    .line 38
    :sswitch_2
    const-string v4, "auxiliary.tracks.length"

    .line 40
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 v3, 0x2

    .line 48
    goto :goto_0

    .line 49
    :sswitch_3
    const-string v4, "auxiliary.tracks.interleaved"

    .line 51
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_3

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    move v3, v2

    .line 59
    goto :goto_0

    .line 60
    :sswitch_4
    const-string v4, "com.android.capture.fps"

    .line 62
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_4

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    move v3, v1

    .line 70
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 73
    return-void

    .line 74
    :pswitch_0
    if-nez p2, :cond_5

    .line 76
    move v1, v2

    .line 77
    :cond_5
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 80
    return-void

    .line 81
    :pswitch_1
    const/16 p0, 0x4e

    .line 83
    if-ne p2, p0, :cond_6

    .line 85
    array-length p0, p1

    .line 86
    const/16 p1, 0x8

    .line 88
    if-ne p0, p1, :cond_6

    .line 90
    move v1, v2

    .line 91
    :cond_6
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 94
    return-void

    .line 95
    :pswitch_2
    const/16 p0, 0x4b

    .line 97
    if-ne p2, p0, :cond_8

    .line 99
    array-length p0, p1

    .line 100
    if-ne p0, v2, :cond_8

    .line 102
    aget-byte p0, p1, v1

    .line 104
    if-eqz p0, :cond_7

    .line 106
    if-ne p0, v2, :cond_8

    .line 108
    :cond_7
    move v1, v2

    .line 109
    :cond_8
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 112
    return-void

    .line 113
    :pswitch_3
    const/16 p0, 0x17

    .line 115
    if-ne p2, p0, :cond_9

    .line 117
    array-length p0, p1

    .line 118
    if-ne p0, v0, :cond_9

    .line 120
    move v1, v2

    .line 121
    :cond_9
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 124
    return-void

    .line 12
    :sswitch_data_0
    .sparse-switch
        -0x7438daab -> :sswitch_4
        -0x100eb5d5 -> :sswitch_3
        0x3c4d37e4 -> :sswitch_2
        0x41766191 -> :sswitch_1
        0x7755f91e -> :sswitch_0
    .end sparse-switch

    .line 70
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public d()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 3
    const-string v1, "auxiliary.tracks.map"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const-string v1, "Metadata is not an auxiliary tracks map"

    .line 11
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 14
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 16
    const/4 v1, 0x1

    .line 17
    aget-byte v0, v0, v1

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v0, :cond_0

    .line 27
    iget-object v3, p0, Landroidx/media3/container/b;->b:[B

    .line 29
    add-int/lit8 v4, v2, 0x2

    .line 31
    aget-byte v3, v3, v4

    .line 33
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/container/b;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/container/b;

    .line 19
    iget-object v2, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 21
    iget-object v3, p1, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 29
    iget-object v2, p0, Landroidx/media3/container/b;->b:[B

    .line 31
    iget-object v3, p1, Landroidx/media3/container/b;->b:[B

    .line 33
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 39
    iget v2, p0, Landroidx/media3/container/b;->c:I

    .line 41
    iget v3, p1, Landroidx/media3/container/b;->c:I

    .line 43
    if-ne v2, v3, :cond_2

    .line 45
    iget v2, p0, Landroidx/media3/container/b;->d:I

    .line 47
    iget p1, p1, Landroidx/media3/container/b;->d:I

    .line 49
    if-ne v2, p1, :cond_2

    .line 51
    return v0

    .line 52
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 3
    const/16 v1, 0x20f

    .line 5
    const/16 v2, 0x1f

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/media3/container/b;->b:[B

    .line 13
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([B)I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/2addr v1, v2

    .line 19
    iget v0, p0, Landroidx/media3/container/b;->c:I

    .line 21
    add-int/2addr v1, v0

    .line 22
    mul-int/2addr v1, v2

    .line 23
    iget v0, p0, Landroidx/media3/container/b;->d:I

    .line 25
    add-int/2addr v1, v0

    .line 26
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/container/b;->d:I

    .line 3
    if-eqz v0, :cond_5

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 8
    const/16 v1, 0x17

    .line 10
    if-eq v0, v1, :cond_3

    .line 12
    const/16 v1, 0x43

    .line 14
    if-eq v0, v1, :cond_2

    .line 16
    const/16 v1, 0x4b

    .line 18
    if-eq v0, v1, :cond_1

    .line 20
    const/16 v1, 0x4e

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 27
    iget-object v1, p0, Landroidx/media3/container/b;->b:[B

    .line 29
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 32
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 35
    move-result-wide v0

    .line 36
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 43
    const/4 v1, 0x0

    .line 44
    aget-byte v0, v0, v1

    .line 46
    invoke-static {v0}, Ljava/lang/Byte;->toUnsignedInt(B)I

    .line 49
    move-result v0

    .line 50
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 57
    invoke-static {v0}, Lcom/google/common/primitives/l;->k([B)I

    .line 60
    move-result v0

    .line 61
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 68
    invoke-static {v0}, Lcom/google/common/primitives/l;->k([B)I

    .line 71
    move-result v0

    .line 72
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 75
    move-result v0

    .line 76
    invoke-static {v0}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 83
    invoke-static {v0}, Landroidx/media3/common/util/r1;->W([B)Ljava/lang/String;

    .line 86
    move-result-object v0

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    iget-object v0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 90
    const-string v1, "auxiliary.tracks.map"

    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_6

    .line 98
    invoke-virtual {p0}, Landroidx/media3/container/b;->d()Ljava/util/List;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Landroidx/media3/container/b;->e(Ljava/util/List;)Ljava/lang/String;

    .line 105
    move-result-object v0

    .line 106
    goto :goto_1

    .line 107
    :cond_6
    :goto_0
    iget-object v0, p0, Landroidx/media3/container/b;->b:[B

    .line 109
    invoke-static {v0}, Landroidx/media3/common/util/r1;->L2([B)Ljava/lang/String;

    .line 112
    move-result-object v0

    .line 113
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 115
    const-string v2, "mdta: key="

    .line 117
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    iget-object v2, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 122
    const-string v3, ", value="

    .line 124
    invoke-static {v1, v2, v3, v0}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    move-result-object v0

    .line 128
    return-object v0
.end method
