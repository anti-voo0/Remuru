.class final Lcom/google/android/libraries/places/internal/zzbxh;
.super Lcom/google/android/libraries/places/internal/zzbny;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field zza:I

.field final zzb:I

.field final zzc:[B

.field zzd:I


# direct methods
.method constructor <init>([BII)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbny;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzd:I

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-ltz p2, :cond_0

    .line 11
    move v2, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v0

    .line 14
    :goto_0
    const-string v3, "offset must be >= 0"

    .line 16
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 19
    if-ltz p3, :cond_1

    .line 21
    move v2, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v2, v0

    .line 24
    :goto_1
    const-string v3, "length must be >= 0"

    .line 26
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 29
    add-int/2addr p3, p2

    .line 30
    array-length v2, p1

    .line 31
    if-gt p3, v2, :cond_2

    .line 33
    move v0, v1

    .line 34
    :cond_2
    const-string v1, "offset + length exceeds array boundary"

    .line 36
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 39
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 41
    iput p2, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 43
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzb:I

    .line 45
    return-void
.end method


# virtual methods
.method public final zza()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final zzb()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 3
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzd:I

    .line 5
    return-void
.end method

.method public final zzc()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzd:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/nio/InvalidMarkException;

    .line 11
    invoke-direct {v0}, Ljava/nio/InvalidMarkException;-><init>()V

    .line 14
    throw v0
.end method

.method public final zzf()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzb:I

    .line 3
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final zzg()I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 5
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 7
    add-int/lit8 v1, v0, 0x1

    .line 9
    iput v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 11
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 13
    aget-byte v0, v1, v0

    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 17
    return v0
.end method

.method public final zzh(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 4
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 6
    add-int/2addr v0, p1

    .line 7
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 9
    return-void
.end method

.method public final zzi([BII)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 3
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 10
    add-int/2addr p1, p3

    .line 11
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 13
    return-void
.end method

.method public final zzj(Ljava/nio/ByteBuffer;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "dest"

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 15
    iget v2, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 17
    invoke-virtual {p1, v1, v2, v0}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 20
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 22
    add-int/2addr p1, v0

    .line 23
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 25
    return-void
.end method

.method public final zzk(Ljava/io/OutputStream;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 6
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 8
    invoke-virtual {p1, v0, v1, p2}, Ljava/io/OutputStream;->write([BII)V

    .line 11
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 13
    add-int/2addr p1, p2

    .line 14
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 16
    return-void
.end method

.method public final bridge synthetic zzl(I)Lcom/google/android/libraries/places/internal/zzbxf;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 4
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 6
    add-int v1, v0, p1

    .line 8
    iput v1, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zza:I

    .line 10
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbxh;

    .line 12
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbxh;->zzc:[B

    .line 14
    invoke-direct {v1, v2, v0, p1}, Lcom/google/android/libraries/places/internal/zzbxh;-><init>([BII)V

    .line 17
    return-object v1
.end method
