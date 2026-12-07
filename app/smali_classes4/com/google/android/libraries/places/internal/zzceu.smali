.class public final Lcom/google/android/libraries/places/internal/zzceu;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Ljava/nio/channels/ByteChannel;
.implements Lcom/google/android/libraries/places/internal/zzcew;
.implements Lcom/google/android/libraries/places/internal/zzcev;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public zza:Lcom/google/android/libraries/places/internal/zzcff;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private zzb:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic clone()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzceu;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzceu;-><init>()V

    .line 6
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    cmp-long v1, v1, v3

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzcff;->zza()Lcom/google/android/libraries/places/internal/zzcff;

    .line 23
    move-result-object v2

    .line 24
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 26
    iput-object v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 28
    iput-object v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 30
    iget-object v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 32
    :goto_0
    if-eq v3, v1, :cond_1

    .line 34
    iget-object v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 36
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 42
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzcff;->zza()Lcom/google/android/libraries/places/internal/zzcff;

    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/internal/zzcff;->zzc(Lcom/google/android/libraries/places/internal/zzcff;)Lcom/google/android/libraries/places/internal/zzcff;

    .line 49
    iget-object v3, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 54
    iput-wide v1, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 56
    return-object v0
.end method

.method public final close()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 18
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    instance-of v3, v1, Lcom/google/android/libraries/places/internal/zzceu;

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 14
    return v4

    .line 15
    :cond_1
    iget-wide v5, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 17
    check-cast v1, Lcom/google/android/libraries/places/internal/zzceu;

    .line 19
    iget-wide v7, v1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 21
    cmp-long v3, v5, v7

    .line 23
    if-eqz v3, :cond_2

    .line 25
    return v4

    .line 26
    :cond_2
    const-wide/16 v7, 0x0

    .line 28
    cmp-long v3, v5, v7

    .line 30
    if-nez v3, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 35
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 40
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 43
    iget v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 45
    iget v6, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 47
    move-wide v9, v7

    .line 48
    :goto_0
    iget-wide v11, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 50
    cmp-long v11, v9, v11

    .line 52
    if-gez v11, :cond_8

    .line 54
    iget v11, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 56
    sub-int/2addr v11, v5

    .line 57
    iget v12, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 59
    sub-int/2addr v12, v6

    .line 60
    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    .line 63
    move-result v11

    .line 64
    int-to-long v11, v11

    .line 65
    move-wide v13, v7

    .line 66
    :goto_1
    cmp-long v15, v13, v11

    .line 68
    if-gez v15, :cond_5

    .line 70
    iget-object v15, v3, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 72
    add-int/lit8 v16, v5, 0x1

    .line 74
    aget-byte v5, v15, v5

    .line 76
    iget-object v15, v1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 78
    add-int/lit8 v17, v6, 0x1

    .line 80
    aget-byte v6, v15, v6

    .line 82
    if-eq v5, v6, :cond_4

    .line 84
    return v4

    .line 85
    :cond_4
    const-wide/16 v5, 0x1

    .line 87
    add-long/2addr v13, v5

    .line 88
    move/from16 v5, v16

    .line 90
    move/from16 v6, v17

    .line 92
    goto :goto_1

    .line 93
    :cond_5
    iget v13, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 95
    if-ne v5, v13, :cond_6

    .line 97
    iget-object v3, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 99
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 102
    iget v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 104
    :cond_6
    iget v13, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 106
    if-ne v6, v13, :cond_7

    .line 108
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 110
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 113
    iget v6, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 115
    :cond_7
    add-long/2addr v9, v11

    .line 116
    goto :goto_0

    .line 117
    :cond_8
    return v2
.end method

.method public final flush()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final hashCode()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x1

    .line 8
    :cond_1
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 10
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 12
    :goto_0
    if-ge v2, v3, :cond_2

    .line 14
    mul-int/lit8 v1, v1, 0x1f

    .line 16
    iget-object v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 18
    aget-byte v4, v4, v2

    .line 20
    add-int/2addr v1, v4

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 29
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 31
    if-ne v0, v2, :cond_1

    .line 33
    return v1
.end method

.method public final isOpen()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final read(Ljava/nio/ByteBuffer;)I
    .locals 6
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 p1, -0x1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 15
    move-result v1

    .line 16
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 18
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 20
    sub-int/2addr v2, v3

    .line 21
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 24
    move-result v1

    .line 25
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 27
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 29
    invoke-virtual {p1, v2, v3, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 32
    iget p1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 34
    add-int/2addr p1, v1

    .line 35
    iput p1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 37
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 39
    int-to-long v4, v1

    .line 40
    sub-long/2addr v2, v4

    .line 41
    iput-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 43
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 45
    if-ne p1, v2, :cond_1

    .line 47
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 53
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 56
    :cond_1
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzF()Lcom/google/android/libraries/places/internal/zzcey;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcey;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final write(Ljava/nio/ByteBuffer;)I
    .locals 6
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 9
    move-result v0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    if-lez v1, :cond_0

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {p0, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 17
    move-result-object v2

    .line 18
    iget v3, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 20
    rsub-int v3, v3, 0x2000

    .line 22
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 25
    move-result v3

    .line 26
    iget-object v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 28
    iget v5, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 30
    invoke-virtual {p1, v4, v5, v3}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 33
    sub-int/2addr v1, v3

    .line 34
    iget v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 36
    add-int/2addr v4, v3

    .line 37
    iput v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 42
    int-to-long v3, v0

    .line 43
    add-long/2addr v1, v3

    .line 44
    iput-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 46
    return v0
.end method

.method public final zzA(I)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 5
    move-result-object v0

    .line 6
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 8
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 10
    add-int/lit8 v3, v2, 0x1

    .line 12
    iput v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 14
    int-to-byte p1, p1

    .line 15
    aput-byte p1, v1, v2

    .line 17
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 19
    const-wide/16 v2, 0x1

    .line 21
    add-long/2addr v0, v2

    .line 22
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 24
    return-object p0
.end method

.method public final zzB(I)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 8
    iget v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 12
    ushr-int/lit8 v5, p1, 0x8

    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 16
    int-to-byte v5, v5

    .line 17
    aput-byte v5, v2, v3

    .line 19
    and-int/lit16 p1, p1, 0xff

    .line 21
    int-to-byte p1, p1

    .line 22
    aput-byte p1, v2, v4

    .line 24
    add-int/2addr v3, v0

    .line 25
    iput v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 27
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 29
    const-wide/16 v2, 0x2

    .line 31
    add-long/2addr v0, v2

    .line 32
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 34
    return-object p0
.end method

.method public final zzC(I)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 8
    iget v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 12
    shr-int/lit8 v5, p1, 0x18

    .line 14
    int-to-byte v5, v5

    .line 15
    aput-byte v5, v2, v3

    .line 17
    ushr-int/lit8 v5, p1, 0x10

    .line 19
    and-int/lit16 v5, v5, 0xff

    .line 21
    int-to-byte v5, v5

    .line 22
    aput-byte v5, v2, v4

    .line 24
    ushr-int/lit8 v4, p1, 0x8

    .line 26
    and-int/lit16 v4, v4, 0xff

    .line 28
    add-int/lit8 v5, v3, 0x2

    .line 30
    int-to-byte v4, v4

    .line 31
    aput-byte v4, v2, v5

    .line 33
    and-int/lit16 p1, p1, 0xff

    .line 35
    add-int/lit8 v4, v3, 0x3

    .line 37
    int-to-byte p1, p1

    .line 38
    aput-byte p1, v2, v4

    .line 40
    add-int/2addr v3, v0

    .line 41
    iput v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 43
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 45
    const-wide/16 v2, 0x4

    .line 47
    add-long/2addr v0, v2

    .line 48
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 50
    return-object p0
.end method

.method public final zzD(J)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/16 p1, 0x30

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    ushr-long v1, p1, v0

    .line 16
    or-long/2addr v1, p1

    .line 17
    const/4 v3, 0x2

    .line 18
    ushr-long v4, v1, v3

    .line 20
    or-long/2addr v1, v4

    .line 21
    const/4 v4, 0x4

    .line 22
    ushr-long v5, v1, v4

    .line 24
    or-long/2addr v1, v5

    .line 25
    const/16 v5, 0x8

    .line 27
    ushr-long v6, v1, v5

    .line 29
    or-long/2addr v1, v6

    .line 30
    ushr-long v6, v1, v0

    .line 32
    const-wide v8, 0x5555555555555555L    # 1.1945305291614955E103

    .line 37
    and-long/2addr v6, v8

    .line 38
    sub-long/2addr v1, v6

    .line 39
    ushr-long v6, v1, v3

    .line 41
    const-wide v8, 0x3333333333333333L    # 4.667261458395856E-62

    .line 46
    and-long/2addr v6, v8

    .line 47
    and-long v0, v1, v8

    .line 49
    add-long/2addr v6, v0

    .line 50
    ushr-long v0, v6, v4

    .line 52
    add-long/2addr v0, v6

    .line 53
    const-wide v6, 0xf0f0f0f0f0f0f0fL    # 3.815736827118017E-236

    .line 58
    and-long/2addr v0, v6

    .line 59
    ushr-long v5, v0, v5

    .line 61
    add-long/2addr v0, v5

    .line 62
    const/16 v2, 0x10

    .line 64
    ushr-long v5, v0, v2

    .line 66
    add-long/2addr v0, v5

    .line 67
    const/16 v2, 0x20

    .line 69
    ushr-long v5, v0, v2

    .line 71
    const-wide/16 v7, 0x3f

    .line 73
    and-long/2addr v0, v7

    .line 74
    and-long/2addr v5, v7

    .line 75
    add-long/2addr v0, v5

    .line 76
    const-wide/16 v5, 0x3

    .line 78
    add-long/2addr v0, v5

    .line 79
    shr-long/2addr v0, v3

    .line 80
    long-to-int v0, v0

    .line 81
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 84
    move-result-object v1

    .line 85
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 87
    iget v3, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 89
    add-int v5, v3, v0

    .line 91
    :goto_0
    add-int/lit8 v5, v5, -0x1

    .line 93
    if-lt v5, v3, :cond_1

    .line 95
    const-wide/16 v6, 0xf

    .line 97
    and-long/2addr v6, p1

    .line 98
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcfo;->zza()[B

    .line 101
    move-result-object v8

    .line 102
    long-to-int v6, v6

    .line 103
    aget-byte v6, v8, v6

    .line 105
    aput-byte v6, v2, v5

    .line 107
    ushr-long/2addr p1, v4

    .line 108
    goto :goto_0

    .line 109
    :cond_1
    iget p1, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 111
    add-int/2addr p1, v0

    .line 112
    iput p1, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 114
    iget-wide p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 116
    int-to-long v0, v0

    .line 117
    add-long/2addr p1, v0

    .line 118
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 120
    return-object p0
.end method

.method public final zzE(I)Lcom/google/android/libraries/places/internal/zzcff;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-lez p1, :cond_3

    .line 3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcfg;->zza()Lcom/google/android/libraries/places/internal/zzcff;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 13
    iput-object p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 15
    iput-object p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 20
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 25
    add-int/2addr v1, p1

    .line 26
    const/16 p1, 0x2000

    .line 28
    if-gt v1, p1, :cond_2

    .line 30
    iget-boolean p1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zze:Z

    .line 32
    if-nez p1, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-object v0

    .line 36
    :cond_2
    :goto_0
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcfg;->zza()Lcom/google/android/libraries/places/internal/zzcff;

    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzcff;->zzc(Lcom/google/android/libraries/places/internal/zzcff;)Lcom/google/android/libraries/places/internal/zzcff;

    .line 43
    return-object p1

    .line 44
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string v0, "unexpected capacity"

    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1
.end method

.method public final zzF()Lcom/google/android/libraries/places/internal/zzcey;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/32 v2, 0x7fffffff

    .line 6
    cmp-long v2, v0, v2

    .line 8
    if-gtz v2, :cond_0

    .line 10
    long-to-int v0, v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzG(I)Lcom/google/android/libraries/places/internal/zzcey;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 23
    move-result v2

    .line 24
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    add-int/lit8 v2, v2, 0x16

    .line 28
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 31
    const-string v2, "size > Int.MAX_VALUE: "

    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 45
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    throw v1
.end method

.method public final zzG(I)Lcom/google/android/libraries/places/internal/zzcey;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    int-to-long v4, p1

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 14
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 16
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v2, p1, :cond_2

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    iget v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 26
    iget v5, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 28
    if-eq v4, v5, :cond_1

    .line 30
    sub-int/2addr v4, v5

    .line 31
    add-int/2addr v2, v4

    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 34
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 39
    const-string v0, "s.limit == s.pos"

    .line 41
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 44
    throw p1

    .line 45
    :cond_2
    new-array v0, v3, [[B

    .line 47
    add-int v2, v3, v3

    .line 49
    new-array v2, v2, [I

    .line 51
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 53
    move-object v5, v4

    .line 54
    move v4, v1

    .line 55
    :goto_1
    if-ge v1, p1, :cond_3

    .line 57
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    iget-object v6, v5, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 62
    aput-object v6, v0, v4

    .line 64
    iget v6, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 66
    iget v7, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 68
    sub-int/2addr v6, v7

    .line 69
    add-int/2addr v1, v6

    .line 70
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 73
    move-result v6

    .line 74
    aput v6, v2, v4

    .line 76
    add-int v6, v4, v3

    .line 78
    iget v7, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 80
    aput v7, v2, v6

    .line 82
    const/4 v6, 0x1

    .line 83
    iput-boolean v6, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzd:Z

    .line 85
    add-int/2addr v4, v6

    .line 86
    iget-object v5, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    new-instance p1, Lcom/google/android/libraries/places/internal/zzcfh;

    .line 91
    invoke-direct {p1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcfh;-><init>([[B[I)V

    .line 94
    return-object p1
.end method

.method public final bridge synthetic zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzv(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzceu;

    .line 4
    return-object p0
.end method

.method public final bridge synthetic zzI([B)Lcom/google/android/libraries/places/internal/zzcev;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzy([B)Lcom/google/android/libraries/places/internal/zzceu;

    .line 4
    return-object p0
.end method

.method public final bridge synthetic zzJ(I)Lcom/google/android/libraries/places/internal/zzcev;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 4
    return-object p0
.end method

.method public final bridge synthetic zzK(I)Lcom/google/android/libraries/places/internal/zzcev;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzB(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 4
    return-object p0
.end method

.method public final bridge synthetic zzL(I)Lcom/google/android/libraries/places/internal/zzcev;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzC(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 4
    return-object p0
.end method

.method public final zza(Lcom/google/android/libraries/places/internal/zzceu;J)J
    .locals 4
    .param p1    # Lcom/google/android/libraries/places/internal/zzceu;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v2, p2, v0

    .line 10
    if-ltz v2, :cond_2

    .line 12
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 14
    cmp-long v0, v2, v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    cmp-long v0, p2, v2

    .line 20
    if-lez v0, :cond_0

    .line 22
    move-wide p2, v2

    .line 23
    :cond_0
    invoke-virtual {p1, p0, p2, p3}, Lcom/google/android/libraries/places/internal/zzceu;->zzc(Lcom/google/android/libraries/places/internal/zzceu;J)V

    .line 26
    return-wide p2

    .line 27
    :cond_1
    const-wide/16 p1, -0x1

    .line 29
    return-wide p1

    .line 30
    :cond_2
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 37
    move-result p1

    .line 38
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    add-int/lit8 p1, p1, 0xf

    .line 42
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 45
    const-string p1, "byteCount < 0: "

    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 59
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p2
.end method

.method public final zzb()J
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "size"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    return-wide v0
.end method

.method public final zzc(Lcom/google/android/libraries/places/internal/zzceu;J)V
    .locals 7
    .param p1    # Lcom/google/android/libraries/places/internal/zzceu;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-eq p1, p0, :cond_a

    .line 8
    iget-wide v1, p1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    move-wide v5, p2

    .line 13
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 16
    :goto_0
    const-wide/16 v0, 0x0

    .line 18
    cmp-long v0, p2, v0

    .line 20
    if-lez v0, :cond_9

    .line 22
    iget-object v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    iget v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 29
    iget-object v1, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 31
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    iget v1, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 36
    sub-int/2addr v0, v1

    .line 37
    int-to-long v0, v0

    .line 38
    cmp-long v0, p2, v0

    .line 40
    const/4 v1, 0x0

    .line 41
    if-gez v0, :cond_4

    .line 43
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 45
    if-eqz v0, :cond_0

    .line 47
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    :goto_1
    long-to-int v2, p2

    .line 52
    if-eqz v0, :cond_3

    .line 54
    iget-boolean v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zze:Z

    .line 56
    if-eqz v3, :cond_3

    .line 58
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 60
    int-to-long v3, v3

    .line 61
    add-long/2addr v3, p2

    .line 62
    iget-boolean v5, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzd:Z

    .line 64
    if-eqz v5, :cond_1

    .line 66
    move v5, v1

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    iget v5, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 70
    :goto_2
    int-to-long v5, v5

    .line 71
    sub-long/2addr v3, v5

    .line 72
    const-wide/16 v5, 0x2000

    .line 74
    cmp-long v3, v3, v5

    .line 76
    if-lez v3, :cond_2

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    iget-object v1, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 81
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 84
    invoke-virtual {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcff;->zze(Lcom/google/android/libraries/places/internal/zzcff;I)V

    .line 87
    iget-wide v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 89
    sub-long/2addr v0, p2

    .line 90
    iput-wide v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 92
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 94
    add-long/2addr v0, p2

    .line 95
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 97
    return-void

    .line 98
    :cond_3
    :goto_3
    iget-object v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 100
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v0, v2}, Lcom/google/android/libraries/places/internal/zzcff;->zzd(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 109
    :cond_4
    iget-object v0, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 111
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 114
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 116
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 118
    sub-int/2addr v2, v3

    .line 119
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 122
    move-result-object v3

    .line 123
    iput-object v3, p1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 125
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 127
    if-nez v3, :cond_5

    .line 129
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 131
    iput-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 133
    iput-object v0, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 135
    goto :goto_5

    .line 136
    :cond_5
    iget-object v3, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 138
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 141
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzc(Lcom/google/android/libraries/places/internal/zzcff;)Lcom/google/android/libraries/places/internal/zzcff;

    .line 144
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 146
    if-eq v3, v0, :cond_8

    .line 148
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 151
    iget-boolean v3, v3, Lcom/google/android/libraries/places/internal/zzcff;->zze:Z

    .line 153
    if-eqz v3, :cond_7

    .line 155
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 157
    iget v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 159
    sub-int/2addr v3, v4

    .line 160
    iget-object v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 162
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 165
    iget v4, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 167
    rsub-int v4, v4, 0x2000

    .line 169
    iget-object v5, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 171
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 174
    iget-boolean v5, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzd:Z

    .line 176
    if-eqz v5, :cond_6

    .line 178
    goto :goto_4

    .line 179
    :cond_6
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 181
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 184
    iget v1, v1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 186
    :goto_4
    add-int/2addr v4, v1

    .line 187
    if-gt v3, v4, :cond_7

    .line 189
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 191
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 194
    invoke-virtual {v0, v1, v3}, Lcom/google/android/libraries/places/internal/zzcff;->zze(Lcom/google/android/libraries/places/internal/zzcff;I)V

    .line 197
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 200
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 203
    :cond_7
    :goto_5
    int-to-long v0, v2

    .line 204
    iget-wide v2, p1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 206
    sub-long/2addr v2, v0

    .line 207
    iput-wide v2, p1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 209
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 211
    add-long/2addr v2, v0

    .line 212
    iput-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 214
    sub-long/2addr p2, v0

    .line 215
    goto/16 :goto_0

    .line 217
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 219
    const-string p2, "cannot compact"

    .line 221
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 224
    throw p1

    .line 225
    :cond_9
    return-void

    .line 226
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 228
    const-string p2, "source == this"

    .line 230
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    throw p1
.end method

.method public final zzd(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    return-void
.end method

.method public final zze()Lcom/google/android/libraries/places/internal/zzceu;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final zzf()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final zzg(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    cmp-long p1, v0, p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 10
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 13
    throw p1
.end method

.method public final zzh(Ljava/io/OutputStream;J)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 7
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    move-wide v5, p2

    .line 11
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 14
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 16
    move-object v0, p2

    .line 17
    move-wide p2, v5

    .line 18
    :cond_0
    :goto_0
    const-wide/16 v1, 0x0

    .line 20
    cmp-long v1, p2, v1

    .line 22
    if-lez v1, :cond_1

    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 29
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 31
    sub-int/2addr v1, v2

    .line 32
    int-to-long v1, v1

    .line 33
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 36
    move-result-wide v1

    .line 37
    long-to-int v1, v1

    .line 38
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 40
    iget v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 42
    invoke-virtual {p1, v2, v3, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 45
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 47
    add-int/2addr v2, v1

    .line 48
    iput v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 50
    iget-wide v3, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 52
    int-to-long v5, v1

    .line 53
    sub-long/2addr v3, v5

    .line 54
    iput-wide v3, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 56
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 58
    sub-long/2addr p2, v5

    .line 59
    if-ne v2, v1, :cond_0

    .line 61
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 67
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 70
    move-object v0, v1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    return-object p0
.end method

.method public final zzi()J
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-nez v4, :cond_0

    .line 9
    return-wide v2

    .line 10
    :cond_0
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 17
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    iget v3, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 22
    const/16 v4, 0x2000

    .line 24
    if-ge v3, v4, :cond_1

    .line 26
    iget-boolean v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zze:Z

    .line 28
    if-eqz v4, :cond_1

    .line 30
    iget v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 32
    sub-int/2addr v3, v2

    .line 33
    int-to-long v2, v3

    .line 34
    sub-long/2addr v0, v2

    .line 35
    :cond_1
    return-wide v0
.end method

.method public final zzj()B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 16
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 18
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 20
    add-int/lit8 v4, v1, 0x1

    .line 22
    aget-byte v1, v3, v1

    .line 24
    iget-wide v5, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 26
    const-wide/16 v7, -0x1

    .line 28
    add-long/2addr v5, v7

    .line 29
    iput-wide v5, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 31
    if-ne v4, v2, :cond_0

    .line 33
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 36
    move-result-object v2

    .line 37
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 39
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 42
    return v1

    .line 43
    :cond_0
    iput v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 45
    return v1

    .line 46
    :cond_1
    new-instance v0, Ljava/io/EOFException;

    .line 48
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 51
    throw v0
.end method

.method public final zzk(J)B
    .locals 7
    .annotation build Lkotlin/jvm/JvmName;
        name = "getByte"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v4, 0x1

    .line 5
    move-wide v2, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 9
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 11
    if-eqz p1, :cond_3

    .line 13
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 15
    sub-long v4, v0, v2

    .line 17
    cmp-long p2, v4, v2

    .line 19
    if-gez p2, :cond_1

    .line 21
    :goto_0
    cmp-long p2, v0, v2

    .line 23
    if-lez p2, :cond_0

    .line 25
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 27
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    iget p2, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 32
    iget v4, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 34
    sub-int/2addr p2, v4

    .line 35
    int-to-long v4, p2

    .line 36
    sub-long/2addr v0, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p2, p1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 40
    iget p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 42
    int-to-long v4, p1

    .line 43
    add-long/2addr v4, v2

    .line 44
    sub-long/2addr v4, v0

    .line 45
    long-to-int p1, v4

    .line 46
    aget-byte p1, p2, p1

    .line 48
    return p1

    .line 49
    :cond_1
    const-wide/16 v0, 0x0

    .line 51
    :goto_1
    iget p2, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 53
    iget v4, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 55
    sub-int/2addr p2, v4

    .line 56
    int-to-long v5, p2

    .line 57
    add-long/2addr v5, v0

    .line 58
    cmp-long p2, v5, v2

    .line 60
    if-gtz p2, :cond_2

    .line 62
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 64
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 67
    move-wide v0, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 71
    int-to-long v4, v4

    .line 72
    add-long/2addr v4, v2

    .line 73
    sub-long/2addr v4, v0

    .line 74
    long-to-int p2, v4

    .line 75
    aget-byte p1, p1, p2

    .line 77
    return p1

    .line 78
    :cond_3
    const/4 p1, 0x0

    .line 79
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 82
    throw p1
.end method

.method public final zzl()S
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v2, 0x2

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 16
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 18
    sub-int v3, v2, v1

    .line 20
    const/4 v4, 0x2

    .line 21
    if-ge v3, v4, :cond_0

    .line 23
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 26
    move-result v0

    .line 27
    and-int/lit16 v0, v0, 0xff

    .line 29
    shl-int/lit8 v0, v0, 0x8

    .line 31
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 34
    move-result v1

    .line 35
    and-int/lit16 v1, v1, 0xff

    .line 37
    or-int/2addr v0, v1

    .line 38
    :goto_0
    int-to-short v0, v0

    .line 39
    return v0

    .line 40
    :cond_0
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 42
    add-int/lit8 v5, v1, 0x1

    .line 44
    aget-byte v6, v3, v1

    .line 46
    and-int/lit16 v6, v6, 0xff

    .line 48
    shl-int/lit8 v6, v6, 0x8

    .line 50
    aget-byte v3, v3, v5

    .line 52
    and-int/lit16 v3, v3, 0xff

    .line 54
    iget-wide v7, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 56
    const-wide/16 v9, -0x2

    .line 58
    add-long/2addr v7, v9

    .line 59
    iput-wide v7, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 61
    add-int/2addr v1, v4

    .line 62
    if-ne v1, v2, :cond_1

    .line 64
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 67
    move-result-object v1

    .line 68
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 70
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    iput v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 76
    :goto_1
    or-int v0, v6, v3

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    new-instance v0, Ljava/io/EOFException;

    .line 81
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 84
    throw v0
.end method

.method public final zzm()I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    const-wide/16 v2, 0x4

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 16
    iget v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 18
    sub-int v5, v4, v1

    .line 20
    int-to-long v5, v5

    .line 21
    cmp-long v2, v5, v2

    .line 23
    if-gez v2, :cond_0

    .line 25
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 28
    move-result v0

    .line 29
    and-int/lit16 v0, v0, 0xff

    .line 31
    shl-int/lit8 v0, v0, 0x18

    .line 33
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 36
    move-result v1

    .line 37
    and-int/lit16 v1, v1, 0xff

    .line 39
    shl-int/lit8 v1, v1, 0x10

    .line 41
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 44
    move-result v2

    .line 45
    and-int/lit16 v2, v2, 0xff

    .line 47
    shl-int/lit8 v2, v2, 0x8

    .line 49
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzceu;->zzj()B

    .line 52
    move-result v3

    .line 53
    and-int/lit16 v3, v3, 0xff

    .line 55
    or-int/2addr v0, v1

    .line 56
    or-int/2addr v0, v2

    .line 57
    or-int/2addr v0, v3

    .line 58
    return v0

    .line 59
    :cond_0
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 61
    add-int/lit8 v3, v1, 0x1

    .line 63
    aget-byte v5, v2, v1

    .line 65
    and-int/lit16 v5, v5, 0xff

    .line 67
    shl-int/lit8 v5, v5, 0x18

    .line 69
    aget-byte v3, v2, v3

    .line 71
    and-int/lit16 v3, v3, 0xff

    .line 73
    shl-int/lit8 v3, v3, 0x10

    .line 75
    add-int/lit8 v6, v1, 0x2

    .line 77
    aget-byte v6, v2, v6

    .line 79
    and-int/lit16 v6, v6, 0xff

    .line 81
    shl-int/lit8 v6, v6, 0x8

    .line 83
    add-int/lit8 v7, v1, 0x3

    .line 85
    aget-byte v2, v2, v7

    .line 87
    and-int/lit16 v2, v2, 0xff

    .line 89
    iget-wide v7, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 91
    const-wide/16 v9, -0x4

    .line 93
    add-long/2addr v7, v9

    .line 94
    iput-wide v7, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 96
    or-int/2addr v3, v5

    .line 97
    or-int/2addr v3, v6

    .line 98
    or-int/2addr v2, v3

    .line 99
    add-int/lit8 v1, v1, 0x4

    .line 101
    if-ne v1, v4, :cond_1

    .line 103
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 106
    move-result-object v1

    .line 107
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 109
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 112
    return v2

    .line 113
    :cond_1
    iput v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 115
    return v2

    .line 116
    :cond_2
    new-instance v0, Ljava/io/EOFException;

    .line 118
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 121
    throw v0
.end method

.method public final zzn(J)Lcom/google/android/libraries/places/internal/zzcey;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_2

    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gtz v0, :cond_2

    .line 14
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 16
    cmp-long v0, v0, p1

    .line 18
    if-ltz v0, :cond_1

    .line 20
    const-wide/16 v0, 0x1000

    .line 22
    cmp-long v0, p1, v0

    .line 24
    if-ltz v0, :cond_0

    .line 26
    long-to-int v0, p1

    .line 27
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzG(I)Lcom/google/android/libraries/places/internal/zzcey;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzceu;->zzt(J)V

    .line 34
    return-object v0

    .line 35
    :cond_0
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcey;

    .line 37
    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzceu;->zzr(J)[B

    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v0, p1}, Lcom/google/android/libraries/places/internal/zzcey;-><init>([B)V

    .line 44
    return-object v0

    .line 45
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 47
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 58
    move-result v0

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    add-int/lit8 v0, v0, 0xb

    .line 63
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 66
    const-string v0, "byteCount: "

    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object p1

    .line 78
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 80
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    throw p2
.end method

.method public final zzo()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 3
    sget-object v2, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 5
    invoke-virtual {p0, v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzp(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final zzp(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 7
    .param p3    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "charset"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p1, v0

    .line 10
    if-ltz v0, :cond_4

    .line 12
    const-wide/32 v1, 0x7fffffff

    .line 15
    cmp-long v1, p1, v1

    .line 17
    if-gtz v1, :cond_4

    .line 19
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 21
    cmp-long v1, v1, p1

    .line 23
    if-ltz v1, :cond_3

    .line 25
    if-nez v0, :cond_0

    .line 27
    const-string p1, ""

    .line 29
    return-object p1

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 37
    int-to-long v2, v1

    .line 38
    iget v4, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 40
    int-to-long v5, v4

    .line 41
    add-long/2addr v2, p1

    .line 42
    cmp-long v2, v2, v5

    .line 44
    if-lez v2, :cond_1

    .line 46
    new-instance v0, Ljava/lang/String;

    .line 48
    invoke-virtual {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzceu;->zzr(J)[B

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1, p3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 55
    return-object v0

    .line 56
    :cond_1
    new-instance v2, Ljava/lang/String;

    .line 58
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 60
    long-to-int v5, p1

    .line 61
    invoke-direct {v2, v3, v1, v5, p3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 64
    add-int/2addr v1, v5

    .line 65
    iput v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 67
    iget-wide v5, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 69
    sub-long/2addr v5, p1

    .line 70
    iput-wide v5, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 72
    if-ne v1, v4, :cond_2

    .line 74
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 80
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 83
    :cond_2
    return-object v2

    .line 84
    :cond_3
    new-instance p1, Ljava/io/EOFException;

    .line 86
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 89
    throw p1

    .line 90
    :cond_4
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 93
    move-result-object p3

    .line 94
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 97
    move-result p3

    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 100
    add-int/lit8 p3, p3, 0xb

    .line 102
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 105
    const-string p3, "byteCount: "

    .line 107
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object p1

    .line 117
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 119
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    throw p2
.end method

.method public final zzq(J)Ljava/lang/String;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 5
    const-wide v3, 0x7fffffffffffffffL

    .line 10
    cmp-long v5, v1, v3

    .line 12
    if-gez v5, :cond_0

    .line 14
    move-wide v5, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-wide v5, v3

    .line 17
    :goto_0
    const-wide/16 v7, 0x0

    .line 19
    cmp-long v9, v5, v7

    .line 21
    if-nez v9, :cond_1

    .line 23
    :goto_1
    move-wide/from16 p1, v7

    .line 25
    const-wide/16 v5, -0x1

    .line 27
    const-wide/16 v16, -0x1

    .line 29
    goto/16 :goto_9

    .line 31
    :cond_1
    iget-object v9, v0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 33
    if-nez v9, :cond_2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    cmp-long v12, v1, v7

    .line 38
    const/16 v13, 0xa

    .line 40
    if-gez v12, :cond_8

    .line 42
    :goto_2
    cmp-long v12, v1, v7

    .line 44
    if-lez v12, :cond_3

    .line 46
    iget-object v9, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 48
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 51
    iget v12, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 53
    iget v14, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 55
    sub-int/2addr v12, v14

    .line 56
    int-to-long v14, v12

    .line 57
    sub-long/2addr v1, v14

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    move-wide v14, v7

    .line 60
    :goto_3
    cmp-long v12, v1, v5

    .line 62
    if-gez v12, :cond_6

    .line 64
    iget-object v12, v9, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 66
    move-wide/from16 p1, v7

    .line 68
    iget v7, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 70
    int-to-long v7, v7

    .line 71
    const-wide/16 v16, -0x1

    .line 73
    iget v10, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 75
    int-to-long v10, v10

    .line 76
    add-long/2addr v10, v5

    .line 77
    sub-long/2addr v10, v1

    .line 78
    invoke-static {v7, v8, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 81
    move-result-wide v7

    .line 82
    long-to-int v7, v7

    .line 83
    iget v8, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 85
    int-to-long v10, v8

    .line 86
    add-long/2addr v10, v14

    .line 87
    sub-long/2addr v10, v1

    .line 88
    long-to-int v8, v10

    .line 89
    :goto_4
    if-ge v8, v7, :cond_5

    .line 91
    aget-byte v10, v12, v8

    .line 93
    if-ne v10, v13, :cond_4

    .line 95
    iget v5, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 97
    sub-int/2addr v8, v5

    .line 98
    int-to-long v5, v8

    .line 99
    :goto_5
    add-long/2addr v5, v1

    .line 100
    goto/16 :goto_9

    .line 102
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 104
    goto :goto_4

    .line 105
    :cond_5
    iget v7, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 107
    iget v8, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 109
    sub-int/2addr v7, v8

    .line 110
    int-to-long v7, v7

    .line 111
    add-long v14, v1, v7

    .line 113
    iget-object v9, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 115
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 118
    move-wide/from16 v7, p1

    .line 120
    move-wide v1, v14

    .line 121
    goto :goto_3

    .line 122
    :cond_6
    move-wide/from16 p1, v7

    .line 124
    const-wide/16 v16, -0x1

    .line 126
    :cond_7
    move-wide/from16 v5, v16

    .line 128
    goto :goto_9

    .line 129
    :cond_8
    move-wide/from16 p1, v7

    .line 131
    const-wide/16 v16, -0x1

    .line 133
    move-wide/from16 v1, p1

    .line 135
    :goto_6
    iget v7, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 137
    iget v8, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 139
    sub-int/2addr v7, v8

    .line 140
    int-to-long v7, v7

    .line 141
    add-long/2addr v7, v1

    .line 142
    cmp-long v10, v7, p1

    .line 144
    if-gtz v10, :cond_9

    .line 146
    iget-object v9, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 148
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 151
    move-wide v1, v7

    .line 152
    goto :goto_6

    .line 153
    :cond_9
    move-wide/from16 v7, p1

    .line 155
    :goto_7
    cmp-long v10, v1, v5

    .line 157
    if-gez v10, :cond_7

    .line 159
    iget-object v10, v9, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 161
    iget v11, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 163
    int-to-long v11, v11

    .line 164
    iget v14, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 166
    int-to-long v14, v14

    .line 167
    add-long/2addr v14, v5

    .line 168
    sub-long/2addr v14, v1

    .line 169
    invoke-static {v11, v12, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 172
    move-result-wide v11

    .line 173
    long-to-int v11, v11

    .line 174
    iget v12, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 176
    int-to-long v14, v12

    .line 177
    add-long/2addr v14, v7

    .line 178
    sub-long/2addr v14, v1

    .line 179
    long-to-int v7, v14

    .line 180
    :goto_8
    if-ge v7, v11, :cond_b

    .line 182
    aget-byte v8, v10, v7

    .line 184
    if-ne v8, v13, :cond_a

    .line 186
    iget v5, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 188
    sub-int/2addr v7, v5

    .line 189
    int-to-long v5, v7

    .line 190
    goto :goto_5

    .line 191
    :cond_a
    add-int/lit8 v7, v7, 0x1

    .line 193
    goto :goto_8

    .line 194
    :cond_b
    iget v7, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 196
    iget v8, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 198
    sub-int/2addr v7, v8

    .line 199
    int-to-long v7, v7

    .line 200
    add-long/2addr v7, v1

    .line 201
    iget-object v9, v9, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 203
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 206
    move-wide v1, v7

    .line 207
    goto :goto_7

    .line 208
    :goto_9
    cmp-long v1, v5, v16

    .line 210
    if-eqz v1, :cond_d

    .line 212
    sget v1, Lcom/google/android/libraries/places/internal/zzcfo;->zza:I

    .line 214
    cmp-long v1, v5, p1

    .line 216
    if-lez v1, :cond_c

    .line 218
    add-long v10, v5, v16

    .line 220
    invoke-virtual {v0, v10, v11}, Lcom/google/android/libraries/places/internal/zzceu;->zzk(J)B

    .line 223
    move-result v1

    .line 224
    const/16 v2, 0xd

    .line 226
    if-ne v1, v2, :cond_c

    .line 228
    sget-object v1, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 230
    invoke-virtual {v0, v10, v11, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzp(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 233
    move-result-object v1

    .line 234
    const-wide/16 v2, 0x2

    .line 236
    invoke-virtual {v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzceu;->zzt(J)V

    .line 239
    return-object v1

    .line 240
    :cond_c
    sget-object v1, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 242
    invoke-virtual {v0, v5, v6, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzp(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 245
    move-result-object v1

    .line 246
    const-wide/16 v2, 0x1

    .line 248
    invoke-virtual {v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzceu;->zzt(J)V

    .line 251
    return-object v1

    .line 252
    :cond_d
    new-instance v1, Lcom/google/android/libraries/places/internal/zzceu;

    .line 254
    invoke-direct {v1}, Lcom/google/android/libraries/places/internal/zzceu;-><init>()V

    .line 257
    const-wide/16 v5, 0x20

    .line 259
    iget-wide v7, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 261
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 264
    move-result-wide v13

    .line 265
    iget-wide v9, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 267
    const-wide/16 v11, 0x0

    .line 269
    invoke-static/range {v9 .. v14}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 272
    cmp-long v2, v13, p1

    .line 274
    if-eqz v2, :cond_10

    .line 276
    iget-wide v5, v1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 278
    add-long/2addr v5, v13

    .line 279
    iput-wide v5, v1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 281
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 283
    move-wide/from16 v5, p1

    .line 285
    :goto_a
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 288
    iget v7, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 290
    iget v8, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 292
    sub-int/2addr v7, v8

    .line 293
    int-to-long v7, v7

    .line 294
    cmp-long v9, v5, v7

    .line 296
    if-ltz v9, :cond_e

    .line 298
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 300
    sub-long/2addr v5, v7

    .line 301
    goto :goto_a

    .line 302
    :cond_e
    :goto_b
    cmp-long v7, v13, p1

    .line 304
    if-lez v7, :cond_10

    .line 306
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 309
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcff;->zza()Lcom/google/android/libraries/places/internal/zzcff;

    .line 312
    move-result-object v7

    .line 313
    iget v8, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 315
    long-to-int v5, v5

    .line 316
    add-int/2addr v8, v5

    .line 317
    iput v8, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 319
    iget v5, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 321
    long-to-int v6, v13

    .line 322
    add-int/2addr v8, v6

    .line 323
    invoke-static {v8, v5}, Ljava/lang/Math;->min(II)I

    .line 326
    move-result v5

    .line 327
    iput v5, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 329
    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 331
    if-nez v5, :cond_f

    .line 333
    iput-object v7, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 335
    iput-object v7, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 337
    iput-object v7, v1, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 339
    goto :goto_c

    .line 340
    :cond_f
    iget-object v5, v5, Lcom/google/android/libraries/places/internal/zzcff;->zzg:Lcom/google/android/libraries/places/internal/zzcff;

    .line 342
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 345
    invoke-virtual {v5, v7}, Lcom/google/android/libraries/places/internal/zzcff;->zzc(Lcom/google/android/libraries/places/internal/zzcff;)Lcom/google/android/libraries/places/internal/zzcff;

    .line 348
    :goto_c
    iget v5, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 350
    iget v6, v7, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 352
    sub-int/2addr v5, v6

    .line 353
    int-to-long v5, v5

    .line 354
    sub-long/2addr v13, v5

    .line 355
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzf:Lcom/google/android/libraries/places/internal/zzcff;

    .line 357
    move-wide/from16 v5, p1

    .line 359
    goto :goto_b

    .line 360
    :cond_10
    new-instance v2, Ljava/io/EOFException;

    .line 362
    iget-wide v5, v0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 364
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 367
    move-result-wide v3

    .line 368
    iget-wide v5, v1, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 370
    invoke-virtual {v1, v5, v6}, Lcom/google/android/libraries/places/internal/zzceu;->zzn(J)Lcom/google/android/libraries/places/internal/zzcey;

    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzcey;->zzg()Ljava/lang/String;

    .line 377
    move-result-object v1

    .line 378
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 381
    move-result-object v5

    .line 382
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 385
    move-result v5

    .line 386
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 389
    move-result-object v6

    .line 390
    add-int/lit8 v5, v5, 0x1d

    .line 392
    const/4 v7, 0x1

    .line 393
    invoke-static {v6, v5, v7}, Landroidx/media3/ui/a;->a(Ljava/lang/String;II)I

    .line 396
    move-result v5

    .line 397
    new-instance v6, Ljava/lang/StringBuilder;

    .line 399
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 402
    const-string v5, "\\n not found: limit="

    .line 404
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 410
    const-string v3, " content="

    .line 412
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    const-string v3, "\u2026"

    .line 417
    invoke-static {v6, v1, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 420
    move-result-object v1

    .line 421
    invoke-direct {v2, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 424
    throw v2
.end method

.method public final zzr(J)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_3

    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gtz v0, :cond_3

    .line 14
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 16
    cmp-long v0, v0, p1

    .line 18
    if-ltz v0, :cond_2

    .line 20
    long-to-int p1, p1

    .line 21
    new-array p2, p1, [B

    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-ge v0, p1, :cond_1

    .line 26
    sub-int v1, p1, v0

    .line 28
    invoke-virtual {p0, p2, v0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzs([BII)I

    .line 31
    move-result v1

    .line 32
    const/4 v2, -0x1

    .line 33
    if-eq v1, v2, :cond_0

    .line 35
    add-int/2addr v0, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 39
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 42
    throw p1

    .line 43
    :cond_1
    return-object p2

    .line 44
    :cond_2
    new-instance p1, Ljava/io/EOFException;

    .line 46
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 49
    throw p1

    .line 50
    :cond_3
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 57
    move-result v0

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    add-int/lit8 v0, v0, 0xb

    .line 62
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 65
    const-string v0, "byteCount: "

    .line 67
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 79
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    throw p2
.end method

.method public final zzs([BII)I
    .locals 7
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v0, p1

    .line 7
    int-to-long v1, v0

    .line 8
    int-to-long v3, p2

    .line 9
    int-to-long v5, p3

    .line 10
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 p1, -0x1

    .line 18
    return p1

    .line 19
    :cond_0
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 21
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 23
    sub-int/2addr v1, v2

    .line 24
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 27
    move-result p3

    .line 28
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 30
    add-int v2, v1, p3

    .line 32
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 34
    invoke-static {v3, p1, p2, v1, v2}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 37
    iget p1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 39
    add-int/2addr p1, p3

    .line 40
    iput p1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 42
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 44
    int-to-long v3, p3

    .line 45
    sub-long/2addr v1, v3

    .line 46
    iput-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 48
    iget p2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 50
    if-eq p1, p2, :cond_1

    .line 52
    return p3

    .line 53
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 59
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 62
    return p3
.end method

.method public final zzt(J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-lez v0, :cond_2

    .line 7
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 13
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 15
    sub-int/2addr v1, v2

    .line 16
    int-to-long v1, v1

    .line 17
    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 20
    move-result-wide v1

    .line 21
    long-to-int v1, v1

    .line 22
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 24
    int-to-long v4, v1

    .line 25
    sub-long/2addr v2, v4

    .line 26
    iput-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 28
    sub-long/2addr p1, v4

    .line 29
    iget v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 31
    add-int/2addr v2, v1

    .line 32
    iput v2, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzb:I

    .line 34
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 36
    if-ne v2, v1, :cond_0

    .line 38
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcff;->zzb()Lcom/google/android/libraries/places/internal/zzcff;

    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zza:Lcom/google/android/libraries/places/internal/zzcff;

    .line 44
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfg;->zzb(Lcom/google/android/libraries/places/internal/zzcff;)V

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 50
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 53
    throw p1

    .line 54
    :cond_2
    return-void
.end method

.method public final zzu(Lcom/google/android/libraries/places/internal/zzcey;)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 2
    .param p1    # Lcom/google/android/libraries/places/internal/zzcey;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "byteString"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcey;->zzj()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/android/libraries/places/internal/zzcey;->zzm(Lcom/google/android/libraries/places/internal/zzceu;II)V

    .line 14
    return-object p0
.end method

.method public final zzv(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "string"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzw(Ljava/lang/String;II)Lcom/google/android/libraries/places/internal/zzceu;

    .line 14
    return-object p0
.end method

.method public final zzw(Ljava/lang/String;II)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 10
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string p2, "string"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-ltz p3, :cond_9

    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    move-result p2

    .line 12
    if-gt p3, p2, :cond_8

    .line 14
    const/4 p2, 0x0

    .line 15
    move v0, p2

    .line 16
    :goto_0
    if-ge v0, p3, :cond_7

    .line 18
    add-int/lit8 v1, v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 23
    move-result v2

    .line 24
    const/16 v3, 0x80

    .line 26
    if-ge v2, v3, :cond_1

    .line 28
    int-to-byte v2, v2

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-virtual {p0, v4}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 33
    move-result-object v4

    .line 34
    iget-object v5, v4, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 36
    iget v6, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 38
    sub-int/2addr v6, v0

    .line 39
    rsub-int v7, v6, 0x2000

    .line 41
    invoke-static {p3, v7}, Ljava/lang/Math;->min(II)I

    .line 44
    move-result v7

    .line 45
    add-int/2addr v0, v6

    .line 46
    aput-byte v2, v5, v0

    .line 48
    move v0, v1

    .line 49
    :goto_1
    if-ge v0, v7, :cond_0

    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 54
    move-result v1

    .line 55
    if-ge v1, v3, :cond_0

    .line 57
    add-int/lit8 v2, v0, 0x1

    .line 59
    add-int/2addr v0, v6

    .line 60
    int-to-byte v1, v1

    .line 61
    aput-byte v1, v5, v0

    .line 63
    move v0, v2

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    add-int/2addr v6, v0

    .line 66
    iget v1, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 68
    sub-int/2addr v6, v1

    .line 69
    add-int/2addr v1, v6

    .line 70
    iput v1, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 72
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 74
    int-to-long v3, v6

    .line 75
    add-long/2addr v1, v3

    .line 76
    iput-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    const/16 v4, 0x800

    .line 81
    if-ge v2, v4, :cond_2

    .line 83
    const/4 v0, 0x2

    .line 84
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 87
    move-result-object v4

    .line 88
    iget-object v5, v4, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 90
    iget v6, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 92
    shr-int/lit8 v7, v2, 0x6

    .line 94
    or-int/lit16 v7, v7, 0xc0

    .line 96
    int-to-byte v7, v7

    .line 97
    aput-byte v7, v5, v6

    .line 99
    add-int/lit8 v7, v6, 0x1

    .line 101
    and-int/lit8 v2, v2, 0x3f

    .line 103
    or-int/2addr v2, v3

    .line 104
    int-to-byte v2, v2

    .line 105
    aput-byte v2, v5, v7

    .line 107
    add-int/2addr v6, v0

    .line 108
    iput v6, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 110
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 112
    const-wide/16 v4, 0x2

    .line 114
    add-long/2addr v2, v4

    .line 115
    iput-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 117
    goto/16 :goto_4

    .line 119
    :cond_2
    const v4, 0xd800

    .line 122
    const/16 v5, 0x3f

    .line 124
    if-lt v2, v4, :cond_6

    .line 126
    const v4, 0xdfff

    .line 129
    if-le v2, v4, :cond_3

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    if-ge v1, p3, :cond_4

    .line 134
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 137
    move-result v4

    .line 138
    goto :goto_2

    .line 139
    :cond_4
    move v4, p2

    .line 140
    :goto_2
    const v6, 0xdbff

    .line 143
    if-gt v2, v6, :cond_5

    .line 145
    const v6, 0xdc00

    .line 148
    if-lt v4, v6, :cond_5

    .line 150
    const v6, 0xe000

    .line 153
    if-ge v4, v6, :cond_5

    .line 155
    and-int/lit16 v1, v2, 0x3ff

    .line 157
    shl-int/lit8 v1, v1, 0xa

    .line 159
    and-int/lit16 v2, v4, 0x3ff

    .line 161
    const/4 v4, 0x4

    .line 162
    invoke-virtual {p0, v4}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 165
    move-result-object v6

    .line 166
    iget-object v7, v6, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 168
    iget v8, v6, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 170
    or-int/2addr v1, v2

    .line 171
    const/high16 v2, 0x10000

    .line 173
    add-int/2addr v1, v2

    .line 174
    shr-int/lit8 v2, v1, 0x12

    .line 176
    or-int/lit16 v2, v2, 0xf0

    .line 178
    int-to-byte v2, v2

    .line 179
    aput-byte v2, v7, v8

    .line 181
    add-int/lit8 v2, v8, 0x1

    .line 183
    shr-int/lit8 v9, v1, 0xc

    .line 185
    and-int/2addr v9, v5

    .line 186
    or-int/2addr v9, v3

    .line 187
    int-to-byte v9, v9

    .line 188
    aput-byte v9, v7, v2

    .line 190
    add-int/lit8 v2, v8, 0x2

    .line 192
    shr-int/lit8 v9, v1, 0x6

    .line 194
    and-int/2addr v9, v5

    .line 195
    or-int/2addr v9, v3

    .line 196
    int-to-byte v9, v9

    .line 197
    aput-byte v9, v7, v2

    .line 199
    add-int/lit8 v2, v8, 0x3

    .line 201
    and-int/2addr v1, v5

    .line 202
    or-int/2addr v1, v3

    .line 203
    int-to-byte v1, v1

    .line 204
    aput-byte v1, v7, v2

    .line 206
    add-int/2addr v8, v4

    .line 207
    iput v8, v6, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 209
    iget-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 211
    const-wide/16 v3, 0x4

    .line 213
    add-long/2addr v1, v3

    .line 214
    iput-wide v1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 216
    add-int/lit8 v0, v0, 0x2

    .line 218
    goto/16 :goto_0

    .line 220
    :cond_5
    invoke-virtual {p0, v5}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 223
    goto :goto_4

    .line 224
    :cond_6
    :goto_3
    const/4 v0, 0x3

    .line 225
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 228
    move-result-object v4

    .line 229
    iget-object v6, v4, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 231
    iget v7, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 233
    shr-int/lit8 v8, v2, 0xc

    .line 235
    or-int/lit16 v8, v8, 0xe0

    .line 237
    int-to-byte v8, v8

    .line 238
    aput-byte v8, v6, v7

    .line 240
    add-int/lit8 v8, v7, 0x1

    .line 242
    shr-int/lit8 v9, v2, 0x6

    .line 244
    and-int/2addr v5, v9

    .line 245
    or-int/2addr v5, v3

    .line 246
    int-to-byte v5, v5

    .line 247
    aput-byte v5, v6, v8

    .line 249
    add-int/lit8 v5, v7, 0x2

    .line 251
    and-int/lit8 v2, v2, 0x3f

    .line 253
    or-int/2addr v2, v3

    .line 254
    int-to-byte v2, v2

    .line 255
    aput-byte v2, v6, v5

    .line 257
    add-int/2addr v7, v0

    .line 258
    iput v7, v4, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 260
    iget-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 262
    const-wide/16 v4, 0x3

    .line 264
    add-long/2addr v2, v4

    .line 265
    iput-wide v2, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 267
    :goto_4
    move v0, v1

    .line 268
    goto/16 :goto_0

    .line 270
    :cond_7
    return-object p0

    .line 271
    :cond_8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 274
    move-result p1

    .line 275
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 278
    move-result-object p2

    .line 279
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 282
    move-result p2

    .line 283
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 286
    move-result-object v0

    .line 287
    add-int/lit8 p2, p2, 0x1d

    .line 289
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 292
    move-result v0

    .line 293
    new-instance v1, Ljava/lang/StringBuilder;

    .line 295
    add-int/2addr p2, v0

    .line 296
    invoke-direct {v1, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 299
    const-string p2, "endIndex > string.length: "

    .line 301
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 307
    const-string p2, " > "

    .line 309
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 315
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    move-result-object p1

    .line 319
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 321
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 324
    throw p2

    .line 325
    :cond_9
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 328
    move-result-object p1

    .line 329
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 332
    move-result p1

    .line 333
    new-instance p2, Ljava/lang/StringBuilder;

    .line 335
    add-int/lit8 p1, p1, 0x1b

    .line 337
    invoke-direct {p2, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 340
    const-string p1, "endIndex < beginIndex: "

    .line 342
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 348
    const-string p1, " < 0"

    .line 350
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    move-result-object p1

    .line 357
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 359
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 362
    throw p2
.end method

.method public final zzx(I)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/16 v1, 0x800

    .line 11
    const/16 v2, 0x3f

    .line 13
    if-ge p1, v1, :cond_1

    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-virtual {p0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 19
    move-result-object v3

    .line 20
    iget-object v4, v3, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 22
    iget v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 24
    shr-int/lit8 v6, p1, 0x6

    .line 26
    or-int/lit16 v6, v6, 0xc0

    .line 28
    int-to-byte v6, v6

    .line 29
    aput-byte v6, v4, v5

    .line 31
    add-int/lit8 v6, v5, 0x1

    .line 33
    and-int/2addr p1, v2

    .line 34
    or-int/2addr p1, v0

    .line 35
    int-to-byte p1, p1

    .line 36
    aput-byte p1, v4, v6

    .line 38
    add-int/2addr v5, v1

    .line 39
    iput v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 41
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 43
    const-wide/16 v2, 0x2

    .line 45
    add-long/2addr v0, v2

    .line 46
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 48
    return-object p0

    .line 49
    :cond_1
    const v1, 0xd800

    .line 52
    if-lt p1, v1, :cond_2

    .line 54
    const v1, 0xe000

    .line 57
    if-ge p1, v1, :cond_2

    .line 59
    invoke-virtual {p0, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 62
    return-object p0

    .line 63
    :cond_2
    const/high16 v1, 0x10000

    .line 65
    if-ge p1, v1, :cond_3

    .line 67
    const/4 v1, 0x3

    .line 68
    invoke-virtual {p0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 71
    move-result-object v3

    .line 72
    iget-object v4, v3, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 74
    iget v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 76
    shr-int/lit8 v6, p1, 0xc

    .line 78
    or-int/lit16 v6, v6, 0xe0

    .line 80
    int-to-byte v6, v6

    .line 81
    aput-byte v6, v4, v5

    .line 83
    add-int/lit8 v6, v5, 0x1

    .line 85
    shr-int/lit8 v7, p1, 0x6

    .line 87
    and-int/2addr v7, v2

    .line 88
    or-int/2addr v7, v0

    .line 89
    int-to-byte v7, v7

    .line 90
    aput-byte v7, v4, v6

    .line 92
    add-int/lit8 v6, v5, 0x2

    .line 94
    and-int/2addr p1, v2

    .line 95
    or-int/2addr p1, v0

    .line 96
    int-to-byte p1, p1

    .line 97
    aput-byte p1, v4, v6

    .line 99
    add-int/2addr v5, v1

    .line 100
    iput v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 102
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 104
    const-wide/16 v2, 0x3

    .line 106
    add-long/2addr v0, v2

    .line 107
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 109
    return-object p0

    .line 110
    :cond_3
    const v1, 0x10ffff

    .line 113
    if-gt p1, v1, :cond_4

    .line 115
    const/4 v1, 0x4

    .line 116
    invoke-virtual {p0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 119
    move-result-object v3

    .line 120
    iget-object v4, v3, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 122
    iget v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 124
    shr-int/lit8 v6, p1, 0x12

    .line 126
    or-int/lit16 v6, v6, 0xf0

    .line 128
    int-to-byte v6, v6

    .line 129
    aput-byte v6, v4, v5

    .line 131
    add-int/lit8 v6, v5, 0x1

    .line 133
    shr-int/lit8 v7, p1, 0xc

    .line 135
    and-int/2addr v7, v2

    .line 136
    or-int/2addr v7, v0

    .line 137
    int-to-byte v7, v7

    .line 138
    aput-byte v7, v4, v6

    .line 140
    add-int/lit8 v6, v5, 0x2

    .line 142
    shr-int/lit8 v7, p1, 0x6

    .line 144
    and-int/2addr v7, v2

    .line 145
    or-int/2addr v7, v0

    .line 146
    int-to-byte v7, v7

    .line 147
    aput-byte v7, v4, v6

    .line 149
    add-int/lit8 v6, v5, 0x3

    .line 151
    and-int/2addr p1, v2

    .line 152
    or-int/2addr p1, v0

    .line 153
    int-to-byte p1, p1

    .line 154
    aput-byte p1, v4, v6

    .line 156
    add-int/2addr v5, v1

    .line 157
    iput v5, v3, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 159
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 161
    const-wide/16 v2, 0x4

    .line 163
    add-long/2addr v0, v2

    .line 164
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 166
    return-object p0

    .line 167
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 169
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzceq;->zzc(I)Ljava/lang/String;

    .line 172
    move-result-object p1

    .line 173
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    move-result-object p1

    .line 177
    const-string v1, "Unexpected code point: 0x"

    .line 179
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    move-result-object p1

    .line 183
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 186
    throw v0
.end method

.method public final zzy([B)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 2
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    array-length v1, p1

    .line 8
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzceu;->zzz([BII)Lcom/google/android/libraries/places/internal/zzceu;

    .line 11
    return-object p0
.end method

.method public final zzz([BII)Lcom/google/android/libraries/places/internal/zzceu;
    .locals 8
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v0, p1

    .line 7
    int-to-long v1, v0

    .line 8
    int-to-long v3, p2

    .line 9
    int-to-long v5, p3

    .line 10
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzceq;->zza(JJJ)V

    .line 13
    move v0, p2

    .line 14
    :goto_0
    add-int v1, p2, p3

    .line 16
    if-ge v0, v1, :cond_0

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p0, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzE(I)Lcom/google/android/libraries/places/internal/zzcff;

    .line 22
    move-result-object v2

    .line 23
    iget v3, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 25
    rsub-int v3, v3, 0x2000

    .line 27
    sub-int/2addr v1, v0

    .line 28
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 31
    move-result v1

    .line 32
    iget-object v3, v2, Lcom/google/android/libraries/places/internal/zzcff;->zza:[B

    .line 34
    iget v4, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 36
    add-int v7, v0, v1

    .line 38
    invoke-static {p1, v3, v4, v0, v7}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 41
    iget v0, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 43
    add-int/2addr v0, v1

    .line 44
    iput v0, v2, Lcom/google/android/libraries/places/internal/zzcff;->zzc:I

    .line 46
    move v0, v7

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-wide p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 50
    add-long/2addr p1, v5

    .line 51
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzceu;->zzb:J

    .line 53
    return-object p0
.end method
