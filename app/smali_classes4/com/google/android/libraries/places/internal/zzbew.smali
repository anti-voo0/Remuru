.class final Lcom/google/android/libraries/places/internal/zzbew;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbfh;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/libraries/places/internal/zzbfh<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final zza:[I

.field private static final zzb:Lsun/misc/Unsafe;


# instance fields
.field private final zzc:[I

.field private final zzd:[Ljava/lang/Object;

.field private final zze:I

.field private final zzf:I

.field private final zzg:Lcom/google/android/libraries/places/internal/zzbet;

.field private final zzh:Z

.field private final zzi:Z

.field private final zzj:[I

.field private final zzk:I

.field private final zzl:I

.field private final zzm:Lcom/google/android/libraries/places/internal/zzbfu;

.field private final zzn:Lcom/google/android/libraries/places/internal/zzbcy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 4
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbew;->zza:[I

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbgb;->zzq()Lsun/misc/Unsafe;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 12
    return-void
.end method

.method private constructor <init>([I[Ljava/lang/Object;IILcom/google/android/libraries/places/internal/zzbet;Z[IIILcom/google/android/libraries/places/internal/zzbez;Lcom/google/android/libraries/places/internal/zzbeg;Lcom/google/android/libraries/places/internal/zzbfu;Lcom/google/android/libraries/places/internal/zzbcy;Lcom/google/android/libraries/places/internal/zzbeo;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 6
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzd:[Ljava/lang/Object;

    .line 8
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzbew;->zze:I

    .line 10
    iput p4, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzf:I

    .line 12
    instance-of p1, p5, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 14
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzi:Z

    .line 16
    const/4 p1, 0x0

    .line 17
    if-eqz p13, :cond_0

    .line 19
    instance-of p2, p5, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 21
    if-eqz p2, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 26
    iput-object p7, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 28
    iput p8, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    .line 30
    iput p9, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    .line 32
    iput-object p12, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzm:Lcom/google/android/libraries/places/internal/zzbfu;

    .line 34
    iput-object p13, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    .line 36
    iput-object p5, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzg:Lcom/google/android/libraries/places/internal/zzbet;

    .line 38
    return-void
.end method

.method private static zzA(I)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x20000000

    .line 3
    and-int/2addr p0, v0

    .line 4
    if-eqz p0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private static zzB(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 7
    if-eqz v0, :cond_1

    .line 9
    check-cast p0, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 11
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbn()Z

    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private static zzC(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    const-string v1, "Mutating immutable message: "

    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method private static zzD(Ljava/lang/Object;J)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Double;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static zzE(Ljava/lang/Object;J)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Float;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static zzF(Ljava/lang/Object;J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static zzG(Ljava/lang/Object;J)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static zzH(Ljava/lang/Object;J)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private final zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p2, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private final zzJ(Ljava/lang/Object;IIII)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    if-ne p3, v0, :cond_0

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    and-int p1, p4, p5

    .line 13
    if-eqz p1, :cond_1

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method private final zzK(Ljava/lang/Object;I)Z
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzy(I)I

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int v2, v0, v1

    .line 10
    int-to-long v2, v2

    .line 11
    const-wide/32 v4, 0xfffff

    .line 14
    cmp-long v4, v2, v4

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x1

    .line 18
    if-nez v4, :cond_14

    .line 20
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 23
    move-result p2

    .line 24
    and-int v0, p2, v1

    .line 26
    invoke-static {p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 29
    move-result p2

    .line 30
    int-to-long v0, v0

    .line 31
    const-wide/16 v2, 0x0

    .line 33
    packed-switch p2, :pswitch_data_0

    .line 36
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    throw p1

    .line 42
    :pswitch_0
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 48
    return v6

    .line 49
    :cond_0
    return v5

    .line 50
    :pswitch_1
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 53
    move-result-wide p1

    .line 54
    cmp-long p1, p1, v2

    .line 56
    if-eqz p1, :cond_1

    .line 58
    return v6

    .line 59
    :cond_1
    return v5

    .line 60
    :pswitch_2
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 66
    return v6

    .line 67
    :cond_2
    return v5

    .line 68
    :pswitch_3
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 71
    move-result-wide p1

    .line 72
    cmp-long p1, p1, v2

    .line 74
    if-eqz p1, :cond_3

    .line 76
    return v6

    .line 77
    :cond_3
    return v5

    .line 78
    :pswitch_4
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_4

    .line 84
    return v6

    .line 85
    :cond_4
    return v5

    .line 86
    :pswitch_5
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_5

    .line 92
    return v6

    .line 93
    :cond_5
    return v5

    .line 94
    :pswitch_6
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 100
    return v6

    .line 101
    :cond_6
    return v5

    .line 102
    :pswitch_7
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbch;->zzb:Lcom/google/android/libraries/places/internal/zzbch;

    .line 104
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p2, p1}, Lcom/google/android/libraries/places/internal/zzbch;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_7

    .line 114
    return v6

    .line 115
    :cond_7
    return v5

    .line 116
    :pswitch_8
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_8

    .line 122
    return v6

    .line 123
    :cond_8
    return v5

    .line 124
    :pswitch_9
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 127
    move-result-object p1

    .line 128
    instance-of p2, p1, Ljava/lang/String;

    .line 130
    if-eqz p2, :cond_a

    .line 132
    check-cast p1, Ljava/lang/String;

    .line 134
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_9

    .line 140
    return v6

    .line 141
    :cond_9
    return v5

    .line 142
    :cond_a
    instance-of p2, p1, Lcom/google/android/libraries/places/internal/zzbch;

    .line 144
    if-eqz p2, :cond_c

    .line 146
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbch;->zzb:Lcom/google/android/libraries/places/internal/zzbch;

    .line 148
    invoke-virtual {p2, p1}, Lcom/google/android/libraries/places/internal/zzbch;->equals(Ljava/lang/Object;)Z

    .line 151
    move-result p1

    .line 152
    if-nez p1, :cond_b

    .line 154
    return v6

    .line 155
    :cond_b
    return v5

    .line 156
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 158
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 161
    throw p1

    .line 162
    :pswitch_a
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 165
    move-result p1

    .line 166
    return p1

    .line 167
    :pswitch_b
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_d

    .line 173
    return v6

    .line 174
    :cond_d
    return v5

    .line 175
    :pswitch_c
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 178
    move-result-wide p1

    .line 179
    cmp-long p1, p1, v2

    .line 181
    if-eqz p1, :cond_e

    .line 183
    return v6

    .line 184
    :cond_e
    return v5

    .line 185
    :pswitch_d
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_f

    .line 191
    return v6

    .line 192
    :cond_f
    return v5

    .line 193
    :pswitch_e
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 196
    move-result-wide p1

    .line 197
    cmp-long p1, p1, v2

    .line 199
    if-eqz p1, :cond_10

    .line 201
    return v6

    .line 202
    :cond_10
    return v5

    .line 203
    :pswitch_f
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 206
    move-result-wide p1

    .line 207
    cmp-long p1, p1, v2

    .line 209
    if-eqz p1, :cond_11

    .line 211
    return v6

    .line 212
    :cond_11
    return v5

    .line 213
    :pswitch_10
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 216
    move-result p1

    .line 217
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 220
    move-result p1

    .line 221
    if-eqz p1, :cond_12

    .line 223
    return v6

    .line 224
    :cond_12
    return v5

    .line 225
    :pswitch_11
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 228
    move-result-wide p1

    .line 229
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 232
    move-result-wide p1

    .line 233
    cmp-long p1, p1, v2

    .line 235
    if-eqz p1, :cond_13

    .line 237
    return v6

    .line 238
    :cond_13
    return v5

    .line 239
    :cond_14
    ushr-int/lit8 p2, v0, 0x14

    .line 241
    shl-int p2, v6, p2

    .line 243
    invoke-static {p1, v2, v3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 246
    move-result p1

    .line 247
    and-int/2addr p1, p2

    .line 248
    if-eqz p1, :cond_15

    .line 250
    return v6

    .line 251
    :cond_15
    return v5

    .line 33
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final zzL(Ljava/lang/Object;I)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzy(I)I

    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr v0, p2

    .line 9
    int-to-long v0, v0

    .line 10
    const-wide/32 v2, 0xfffff

    .line 13
    cmp-long v2, v0, v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    return-void

    .line 18
    :cond_0
    ushr-int/lit8 p2, p2, 0x14

    .line 20
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    shl-int p2, v3, p2

    .line 27
    or-int/2addr p2, v2

    .line 28
    invoke-static {p1, v0, v1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 31
    return-void
.end method

.method private final zzM(Ljava/lang/Object;II)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzy(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 13
    move-result p1

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private final zzN(Ljava/lang/Object;II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzy(I)I

    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 13
    return-void
.end method

.method private static final zzO(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbgh;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 7
    invoke-interface {p2, p0, p1}, Lcom/google/android/libraries/places/internal/zzbgh;->zzm(ILjava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbch;

    .line 13
    invoke-interface {p2, p0, p1}, Lcom/google/android/libraries/places/internal/zzbgh;->zzn(ILcom/google/android/libraries/places/internal/zzbch;)V

    .line 16
    return-void
.end method

.method static zzj(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbeq;Lcom/google/android/libraries/places/internal/zzbez;Lcom/google/android/libraries/places/internal/zzbeg;Lcom/google/android/libraries/places/internal/zzbfu;Lcom/google/android/libraries/places/internal/zzbcy;Lcom/google/android/libraries/places/internal/zzbeo;)Lcom/google/android/libraries/places/internal/zzbew;
    .locals 31

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    instance-of v1, v0, Lcom/google/android/libraries/places/internal/zzbff;

    .line 5
    if-eqz v1, :cond_37

    .line 7
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbff;

    .line 9
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbff;->zzd()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 21
    move-result v4

    .line 22
    const v5, 0xd800

    .line 25
    if-lt v4, v5, :cond_0

    .line 27
    const/4 v4, 0x1

    .line 28
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 30
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 33
    move-result v4

    .line 34
    if-lt v4, v5, :cond_1

    .line 36
    move v4, v7

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v7, 0x1

    .line 39
    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 41
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 44
    move-result v7

    .line 45
    if-lt v7, v5, :cond_3

    .line 47
    and-int/lit16 v7, v7, 0x1fff

    .line 49
    const/16 v9, 0xd

    .line 51
    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 53
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 56
    move-result v4

    .line 57
    if-lt v4, v5, :cond_2

    .line 59
    and-int/lit16 v4, v4, 0x1fff

    .line 61
    shl-int/2addr v4, v9

    .line 62
    or-int/2addr v7, v4

    .line 63
    add-int/lit8 v9, v9, 0xd

    .line 65
    move v4, v10

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    shl-int/2addr v4, v9

    .line 68
    or-int/2addr v7, v4

    .line 69
    move v4, v10

    .line 70
    :cond_3
    if-nez v7, :cond_4

    .line 72
    sget-object v7, Lcom/google/android/libraries/places/internal/zzbew;->zza:[I

    .line 74
    move v9, v3

    .line 75
    move v10, v9

    .line 76
    move v11, v10

    .line 77
    move v12, v11

    .line 78
    move v13, v12

    .line 79
    move/from16 v17, v13

    .line 81
    move-object/from16 v16, v7

    .line 83
    move/from16 v7, v17

    .line 85
    goto/16 :goto_a

    .line 87
    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 89
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 92
    move-result v4

    .line 93
    if-lt v4, v5, :cond_6

    .line 95
    and-int/lit16 v4, v4, 0x1fff

    .line 97
    const/16 v9, 0xd

    .line 99
    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 101
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 104
    move-result v7

    .line 105
    if-lt v7, v5, :cond_5

    .line 107
    and-int/lit16 v7, v7, 0x1fff

    .line 109
    shl-int/2addr v7, v9

    .line 110
    or-int/2addr v4, v7

    .line 111
    add-int/lit8 v9, v9, 0xd

    .line 113
    move v7, v10

    .line 114
    goto :goto_2

    .line 115
    :cond_5
    shl-int/2addr v7, v9

    .line 116
    or-int/2addr v4, v7

    .line 117
    move v7, v10

    .line 118
    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 120
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 123
    move-result v7

    .line 124
    if-lt v7, v5, :cond_8

    .line 126
    and-int/lit16 v7, v7, 0x1fff

    .line 128
    const/16 v10, 0xd

    .line 130
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 132
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 135
    move-result v9

    .line 136
    if-lt v9, v5, :cond_7

    .line 138
    and-int/lit16 v9, v9, 0x1fff

    .line 140
    shl-int/2addr v9, v10

    .line 141
    or-int/2addr v7, v9

    .line 142
    add-int/lit8 v10, v10, 0xd

    .line 144
    move v9, v11

    .line 145
    goto :goto_3

    .line 146
    :cond_7
    shl-int/2addr v9, v10

    .line 147
    or-int/2addr v7, v9

    .line 148
    move v9, v11

    .line 149
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 151
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 154
    move-result v9

    .line 155
    if-lt v9, v5, :cond_a

    .line 157
    and-int/lit16 v9, v9, 0x1fff

    .line 159
    const/16 v11, 0xd

    .line 161
    :goto_4
    add-int/lit8 v12, v10, 0x1

    .line 163
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 166
    move-result v10

    .line 167
    if-lt v10, v5, :cond_9

    .line 169
    and-int/lit16 v10, v10, 0x1fff

    .line 171
    shl-int/2addr v10, v11

    .line 172
    or-int/2addr v9, v10

    .line 173
    add-int/lit8 v11, v11, 0xd

    .line 175
    move v10, v12

    .line 176
    goto :goto_4

    .line 177
    :cond_9
    shl-int/2addr v10, v11

    .line 178
    or-int/2addr v9, v10

    .line 179
    move v10, v12

    .line 180
    :cond_a
    add-int/lit8 v11, v10, 0x1

    .line 182
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 185
    move-result v10

    .line 186
    if-lt v10, v5, :cond_c

    .line 188
    and-int/lit16 v10, v10, 0x1fff

    .line 190
    const/16 v12, 0xd

    .line 192
    :goto_5
    add-int/lit8 v13, v11, 0x1

    .line 194
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 197
    move-result v11

    .line 198
    if-lt v11, v5, :cond_b

    .line 200
    and-int/lit16 v11, v11, 0x1fff

    .line 202
    shl-int/2addr v11, v12

    .line 203
    or-int/2addr v10, v11

    .line 204
    add-int/lit8 v12, v12, 0xd

    .line 206
    move v11, v13

    .line 207
    goto :goto_5

    .line 208
    :cond_b
    shl-int/2addr v11, v12

    .line 209
    or-int/2addr v10, v11

    .line 210
    move v11, v13

    .line 211
    :cond_c
    add-int/lit8 v12, v11, 0x1

    .line 213
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 216
    move-result v11

    .line 217
    if-lt v11, v5, :cond_e

    .line 219
    and-int/lit16 v11, v11, 0x1fff

    .line 221
    const/16 v13, 0xd

    .line 223
    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 225
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 228
    move-result v12

    .line 229
    if-lt v12, v5, :cond_d

    .line 231
    and-int/lit16 v12, v12, 0x1fff

    .line 233
    shl-int/2addr v12, v13

    .line 234
    or-int/2addr v11, v12

    .line 235
    add-int/lit8 v13, v13, 0xd

    .line 237
    move v12, v14

    .line 238
    goto :goto_6

    .line 239
    :cond_d
    shl-int/2addr v12, v13

    .line 240
    or-int/2addr v11, v12

    .line 241
    move v12, v14

    .line 242
    :cond_e
    add-int/lit8 v13, v12, 0x1

    .line 244
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 247
    move-result v12

    .line 248
    if-lt v12, v5, :cond_10

    .line 250
    and-int/lit16 v12, v12, 0x1fff

    .line 252
    const/16 v14, 0xd

    .line 254
    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 256
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 259
    move-result v13

    .line 260
    if-lt v13, v5, :cond_f

    .line 262
    and-int/lit16 v13, v13, 0x1fff

    .line 264
    shl-int/2addr v13, v14

    .line 265
    or-int/2addr v12, v13

    .line 266
    add-int/lit8 v14, v14, 0xd

    .line 268
    move v13, v15

    .line 269
    goto :goto_7

    .line 270
    :cond_f
    shl-int/2addr v13, v14

    .line 271
    or-int/2addr v12, v13

    .line 272
    move v13, v15

    .line 273
    :cond_10
    add-int/lit8 v14, v13, 0x1

    .line 275
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 278
    move-result v13

    .line 279
    if-lt v13, v5, :cond_12

    .line 281
    and-int/lit16 v13, v13, 0x1fff

    .line 283
    const/16 v15, 0xd

    .line 285
    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 287
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 290
    move-result v14

    .line 291
    if-lt v14, v5, :cond_11

    .line 293
    and-int/lit16 v14, v14, 0x1fff

    .line 295
    shl-int/2addr v14, v15

    .line 296
    or-int/2addr v13, v14

    .line 297
    add-int/lit8 v15, v15, 0xd

    .line 299
    move/from16 v14, v16

    .line 301
    goto :goto_8

    .line 302
    :cond_11
    shl-int/2addr v14, v15

    .line 303
    or-int/2addr v13, v14

    .line 304
    move/from16 v14, v16

    .line 306
    :cond_12
    add-int/lit8 v15, v14, 0x1

    .line 308
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 311
    move-result v14

    .line 312
    if-lt v14, v5, :cond_14

    .line 314
    and-int/lit16 v14, v14, 0x1fff

    .line 316
    const/16 v16, 0xd

    .line 318
    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 320
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    .line 323
    move-result v15

    .line 324
    if-lt v15, v5, :cond_13

    .line 326
    and-int/lit16 v15, v15, 0x1fff

    .line 328
    shl-int v15, v15, v16

    .line 330
    or-int/2addr v14, v15

    .line 331
    add-int/lit8 v16, v16, 0xd

    .line 333
    move/from16 v15, v17

    .line 335
    goto :goto_9

    .line 336
    :cond_13
    shl-int v15, v15, v16

    .line 338
    or-int/2addr v14, v15

    .line 339
    move/from16 v15, v17

    .line 341
    :cond_14
    add-int v16, v14, v12

    .line 343
    add-int v13, v16, v13

    .line 345
    add-int v16, v4, v4

    .line 347
    add-int v16, v16, v7

    .line 349
    new-array v7, v13, [I

    .line 351
    move v13, v12

    .line 352
    move v12, v9

    .line 353
    move v9, v13

    .line 354
    move v13, v10

    .line 355
    move/from16 v17, v14

    .line 357
    move/from16 v10, v16

    .line 359
    move-object/from16 v16, v7

    .line 361
    move v7, v4

    .line 362
    move v4, v15

    .line 363
    :goto_a
    sget-object v14, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 365
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbff;->zze()[Ljava/lang/Object;

    .line 368
    move-result-object v15

    .line 369
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbff;->zzb()Lcom/google/android/libraries/places/internal/zzbet;

    .line 372
    move-result-object v18

    .line 373
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    move-result-object v3

    .line 377
    add-int v18, v17, v9

    .line 379
    add-int v9, v11, v11

    .line 381
    mul-int/lit8 v11, v11, 0x3

    .line 383
    new-array v11, v11, [I

    .line 385
    new-array v9, v9, [Ljava/lang/Object;

    .line 387
    move/from16 v21, v17

    .line 389
    move/from16 v22, v18

    .line 391
    const/16 v19, 0x0

    .line 393
    const/16 v20, 0x0

    .line 395
    :goto_b
    if-ge v4, v2, :cond_36

    .line 397
    add-int/lit8 v23, v4, 0x1

    .line 399
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 402
    move-result v4

    .line 403
    if-lt v4, v5, :cond_16

    .line 405
    and-int/lit16 v4, v4, 0x1fff

    .line 407
    move/from16 v8, v23

    .line 409
    const/16 v23, 0xd

    .line 411
    :goto_c
    add-int/lit8 v24, v8, 0x1

    .line 413
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 416
    move-result v8

    .line 417
    if-lt v8, v5, :cond_15

    .line 419
    and-int/lit16 v8, v8, 0x1fff

    .line 421
    shl-int v8, v8, v23

    .line 423
    or-int/2addr v4, v8

    .line 424
    add-int/lit8 v23, v23, 0xd

    .line 426
    move/from16 v8, v24

    .line 428
    goto :goto_c

    .line 429
    :cond_15
    shl-int v8, v8, v23

    .line 431
    or-int/2addr v4, v8

    .line 432
    move/from16 v8, v24

    .line 434
    goto :goto_d

    .line 435
    :cond_16
    move/from16 v8, v23

    .line 437
    :goto_d
    add-int/lit8 v23, v8, 0x1

    .line 439
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 442
    move-result v8

    .line 443
    if-lt v8, v5, :cond_18

    .line 445
    and-int/lit16 v8, v8, 0x1fff

    .line 447
    move/from16 v6, v23

    .line 449
    const/16 v23, 0xd

    .line 451
    :goto_e
    add-int/lit8 v25, v6, 0x1

    .line 453
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 456
    move-result v6

    .line 457
    if-lt v6, v5, :cond_17

    .line 459
    and-int/lit16 v6, v6, 0x1fff

    .line 461
    shl-int v6, v6, v23

    .line 463
    or-int/2addr v8, v6

    .line 464
    add-int/lit8 v23, v23, 0xd

    .line 466
    move/from16 v6, v25

    .line 468
    goto :goto_e

    .line 469
    :cond_17
    shl-int v6, v6, v23

    .line 471
    or-int/2addr v8, v6

    .line 472
    move/from16 v6, v25

    .line 474
    goto :goto_f

    .line 475
    :cond_18
    move/from16 v6, v23

    .line 477
    :goto_f
    and-int/lit16 v5, v8, 0x400

    .line 479
    if-eqz v5, :cond_19

    .line 481
    add-int/lit8 v5, v19, 0x1

    .line 483
    aput v20, v16, v19

    .line 485
    move/from16 v19, v5

    .line 487
    :cond_19
    and-int/lit16 v5, v8, 0xff

    .line 489
    move-object/from16 v25, v0

    .line 491
    and-int/lit16 v0, v8, 0x800

    .line 493
    move/from16 v26, v0

    .line 495
    const/16 v0, 0x33

    .line 497
    if-lt v5, v0, :cond_23

    .line 499
    add-int/lit8 v0, v6, 0x1

    .line 501
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 504
    move-result v6

    .line 505
    move/from16 v27, v0

    .line 507
    const v0, 0xd800

    .line 510
    if-lt v6, v0, :cond_1b

    .line 512
    and-int/lit16 v6, v6, 0x1fff

    .line 514
    move/from16 v29, v27

    .line 516
    move/from16 v27, v6

    .line 518
    move/from16 v6, v29

    .line 520
    const/16 v29, 0xd

    .line 522
    :goto_10
    add-int/lit8 v30, v6, 0x1

    .line 524
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 527
    move-result v6

    .line 528
    if-lt v6, v0, :cond_1a

    .line 530
    and-int/lit16 v0, v6, 0x1fff

    .line 532
    shl-int v0, v0, v29

    .line 534
    or-int v27, v27, v0

    .line 536
    add-int/lit8 v29, v29, 0xd

    .line 538
    move/from16 v6, v30

    .line 540
    const v0, 0xd800

    .line 543
    goto :goto_10

    .line 544
    :cond_1a
    shl-int v0, v6, v29

    .line 546
    or-int v6, v27, v0

    .line 548
    move/from16 v0, v30

    .line 550
    goto :goto_11

    .line 551
    :cond_1b
    move/from16 v0, v27

    .line 553
    :goto_11
    move/from16 v27, v0

    .line 555
    add-int/lit8 v0, v5, -0x33

    .line 557
    move/from16 v29, v2

    .line 559
    const/16 v2, 0x9

    .line 561
    if-eq v0, v2, :cond_1c

    .line 563
    const/16 v2, 0x11

    .line 565
    if-ne v0, v2, :cond_1d

    .line 567
    :cond_1c
    const/4 v2, 0x1

    .line 568
    goto :goto_14

    .line 569
    :cond_1d
    const/16 v2, 0xc

    .line 571
    if-ne v0, v2, :cond_20

    .line 573
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/libraries/places/internal/zzbff;->zzc()I

    .line 576
    move-result v0

    .line 577
    const/4 v2, 0x1

    .line 578
    if-eq v0, v2, :cond_1f

    .line 580
    if-eqz v26, :cond_1e

    .line 582
    goto :goto_12

    .line 583
    :cond_1e
    const/4 v0, 0x0

    .line 584
    goto :goto_15

    .line 585
    :cond_1f
    :goto_12
    add-int/lit8 v0, v10, 0x1

    .line 587
    div-int/lit8 v24, v20, 0x3

    .line 589
    add-int v24, v24, v24

    .line 591
    add-int/lit8 v24, v24, 0x1

    .line 593
    aget-object v10, v15, v10

    .line 595
    aput-object v10, v9, v24

    .line 597
    :goto_13
    move v10, v0

    .line 598
    :cond_20
    move/from16 v0, v26

    .line 600
    goto :goto_15

    .line 601
    :goto_14
    add-int/lit8 v0, v10, 0x1

    .line 603
    div-int/lit8 v24, v20, 0x3

    .line 605
    add-int v24, v24, v24

    .line 607
    add-int/lit8 v28, v24, 0x1

    .line 609
    aget-object v2, v15, v10

    .line 611
    aput-object v2, v9, v28

    .line 613
    goto :goto_13

    .line 614
    :goto_15
    add-int/2addr v6, v6

    .line 615
    aget-object v2, v15, v6

    .line 617
    move/from16 v26, v0

    .line 619
    instance-of v0, v2, Ljava/lang/reflect/Field;

    .line 621
    if-eqz v0, :cond_21

    .line 623
    check-cast v2, Ljava/lang/reflect/Field;

    .line 625
    :goto_16
    move/from16 v28, v6

    .line 627
    move v0, v7

    .line 628
    goto :goto_17

    .line 629
    :cond_21
    check-cast v2, Ljava/lang/String;

    .line 631
    invoke-static {v3, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzk(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 634
    move-result-object v2

    .line 635
    aput-object v2, v15, v6

    .line 637
    goto :goto_16

    .line 638
    :goto_17
    invoke-virtual {v14, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 641
    move-result-wide v6

    .line 642
    long-to-int v2, v6

    .line 643
    add-int/lit8 v6, v28, 0x1

    .line 645
    aget-object v7, v15, v6

    .line 647
    move/from16 v30, v0

    .line 649
    instance-of v0, v7, Ljava/lang/reflect/Field;

    .line 651
    if-eqz v0, :cond_22

    .line 653
    check-cast v7, Ljava/lang/reflect/Field;

    .line 655
    goto :goto_18

    .line 656
    :cond_22
    check-cast v7, Ljava/lang/String;

    .line 658
    invoke-static {v3, v7}, Lcom/google/android/libraries/places/internal/zzbew;->zzk(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 661
    move-result-object v7

    .line 662
    aput-object v7, v15, v6

    .line 664
    :goto_18
    invoke-virtual {v14, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 667
    move-result-wide v6

    .line 668
    long-to-int v0, v6

    .line 669
    move/from16 v28, v0

    .line 671
    move-object v7, v1

    .line 672
    move/from16 v0, v26

    .line 674
    move/from16 v6, v27

    .line 676
    const/4 v1, 0x0

    .line 677
    const v23, 0xd800

    .line 680
    goto/16 :goto_25

    .line 682
    :cond_23
    move/from16 v29, v2

    .line 684
    move/from16 v30, v7

    .line 686
    add-int/lit8 v0, v10, 0x1

    .line 688
    aget-object v2, v15, v10

    .line 690
    check-cast v2, Ljava/lang/String;

    .line 692
    invoke-static {v3, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzk(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 695
    move-result-object v2

    .line 696
    const/16 v7, 0x9

    .line 698
    if-eq v5, v7, :cond_24

    .line 700
    const/16 v7, 0x11

    .line 702
    if-ne v5, v7, :cond_25

    .line 704
    :cond_24
    move/from16 v28, v0

    .line 706
    const/4 v0, 0x1

    .line 707
    goto/16 :goto_1d

    .line 709
    :cond_25
    const/16 v7, 0x1b

    .line 711
    if-eq v5, v7, :cond_2d

    .line 713
    const/16 v7, 0x31

    .line 715
    if-ne v5, v7, :cond_26

    .line 717
    add-int/lit8 v10, v10, 0x2

    .line 719
    move/from16 v28, v0

    .line 721
    const/4 v0, 0x1

    .line 722
    goto/16 :goto_1c

    .line 724
    :cond_26
    const/16 v7, 0xc

    .line 726
    if-eq v5, v7, :cond_2a

    .line 728
    const/16 v7, 0x1e

    .line 730
    if-eq v5, v7, :cond_2a

    .line 732
    const/16 v7, 0x2c

    .line 734
    if-ne v5, v7, :cond_27

    .line 736
    goto :goto_1a

    .line 737
    :cond_27
    const/16 v7, 0x32

    .line 739
    if-ne v5, v7, :cond_29

    .line 741
    add-int/lit8 v7, v10, 0x2

    .line 743
    add-int/lit8 v28, v21, 0x1

    .line 745
    aput v20, v16, v21

    .line 747
    div-int/lit8 v21, v20, 0x3

    .line 749
    aget-object v0, v15, v0

    .line 751
    add-int v21, v21, v21

    .line 753
    aput-object v0, v9, v21

    .line 755
    if-eqz v26, :cond_28

    .line 757
    add-int/lit8 v21, v21, 0x1

    .line 759
    add-int/lit8 v0, v10, 0x3

    .line 761
    aget-object v7, v15, v7

    .line 763
    aput-object v7, v9, v21

    .line 765
    move v10, v0

    .line 766
    move-object v7, v1

    .line 767
    move/from16 v21, v28

    .line 769
    goto :goto_1f

    .line 770
    :cond_28
    move v10, v7

    .line 771
    move/from16 v21, v28

    .line 773
    const/16 v26, 0x0

    .line 775
    :goto_19
    move-object v7, v1

    .line 776
    goto :goto_1f

    .line 777
    :cond_29
    move/from16 v28, v0

    .line 779
    const/4 v0, 0x1

    .line 780
    goto :goto_1e

    .line 781
    :cond_2a
    :goto_1a
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/libraries/places/internal/zzbff;->zzc()I

    .line 784
    move-result v7

    .line 785
    move/from16 v28, v0

    .line 787
    const/4 v0, 0x1

    .line 788
    if-eq v7, v0, :cond_2c

    .line 790
    if-eqz v26, :cond_2b

    .line 792
    goto :goto_1b

    .line 793
    :cond_2b
    move-object v7, v1

    .line 794
    move/from16 v10, v28

    .line 796
    const/16 v26, 0x0

    .line 798
    goto :goto_1f

    .line 799
    :cond_2c
    :goto_1b
    add-int/lit8 v10, v10, 0x2

    .line 801
    div-int/lit8 v7, v20, 0x3

    .line 803
    add-int/2addr v7, v7

    .line 804
    add-int/2addr v7, v0

    .line 805
    aget-object v24, v15, v28

    .line 807
    aput-object v24, v9, v7

    .line 809
    goto :goto_19

    .line 810
    :cond_2d
    move/from16 v28, v0

    .line 812
    const/4 v0, 0x1

    .line 813
    add-int/lit8 v10, v10, 0x2

    .line 815
    :goto_1c
    div-int/lit8 v7, v20, 0x3

    .line 817
    add-int/2addr v7, v7

    .line 818
    add-int/2addr v7, v0

    .line 819
    aget-object v24, v15, v28

    .line 821
    aput-object v24, v9, v7

    .line 823
    goto :goto_19

    .line 824
    :goto_1d
    div-int/lit8 v7, v20, 0x3

    .line 826
    add-int/2addr v7, v7

    .line 827
    add-int/2addr v7, v0

    .line 828
    invoke-virtual {v2}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 831
    move-result-object v10

    .line 832
    aput-object v10, v9, v7

    .line 834
    :goto_1e
    move-object v7, v1

    .line 835
    move/from16 v10, v28

    .line 837
    :goto_1f
    invoke-virtual {v14, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 840
    move-result-wide v0

    .line 841
    long-to-int v2, v0

    .line 842
    and-int/lit16 v0, v8, 0x1000

    .line 844
    const v1, 0xfffff

    .line 847
    if-eqz v0, :cond_31

    .line 849
    const/16 v0, 0x11

    .line 851
    if-gt v5, v0, :cond_31

    .line 853
    add-int/lit8 v0, v6, 0x1

    .line 855
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 858
    move-result v1

    .line 859
    const v6, 0xd800

    .line 862
    if-lt v1, v6, :cond_2f

    .line 864
    and-int/lit16 v1, v1, 0x1fff

    .line 866
    const/16 v23, 0xd

    .line 868
    :goto_20
    add-int/lit8 v28, v0, 0x1

    .line 870
    invoke-virtual {v7, v0}, Ljava/lang/String;->charAt(I)C

    .line 873
    move-result v0

    .line 874
    if-lt v0, v6, :cond_2e

    .line 876
    and-int/lit16 v0, v0, 0x1fff

    .line 878
    shl-int v0, v0, v23

    .line 880
    or-int/2addr v1, v0

    .line 881
    add-int/lit8 v23, v23, 0xd

    .line 883
    move/from16 v0, v28

    .line 885
    goto :goto_20

    .line 886
    :cond_2e
    shl-int v0, v0, v23

    .line 888
    or-int/2addr v1, v0

    .line 889
    goto :goto_21

    .line 890
    :cond_2f
    move/from16 v28, v0

    .line 892
    :goto_21
    add-int v0, v30, v30

    .line 894
    div-int/lit8 v23, v1, 0x20

    .line 896
    add-int v23, v23, v0

    .line 898
    aget-object v0, v15, v23

    .line 900
    instance-of v6, v0, Ljava/lang/reflect/Field;

    .line 902
    if-eqz v6, :cond_30

    .line 904
    check-cast v0, Ljava/lang/reflect/Field;

    .line 906
    :goto_22
    move v6, v1

    .line 907
    goto :goto_23

    .line 908
    :cond_30
    check-cast v0, Ljava/lang/String;

    .line 910
    invoke-static {v3, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzk(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 913
    move-result-object v0

    .line 914
    aput-object v0, v15, v23

    .line 916
    goto :goto_22

    .line 917
    :goto_23
    invoke-virtual {v14, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 920
    move-result-wide v0

    .line 921
    long-to-int v0, v0

    .line 922
    rem-int/lit8 v1, v6, 0x20

    .line 924
    move/from16 v6, v28

    .line 926
    const v23, 0xd800

    .line 929
    move/from16 v28, v0

    .line 931
    goto :goto_24

    .line 932
    :cond_31
    const v23, 0xd800

    .line 935
    move/from16 v28, v1

    .line 937
    const/4 v1, 0x0

    .line 938
    :goto_24
    const/16 v0, 0x12

    .line 940
    if-lt v5, v0, :cond_32

    .line 942
    const/16 v0, 0x31

    .line 944
    if-gt v5, v0, :cond_32

    .line 946
    add-int/lit8 v0, v22, 0x1

    .line 948
    aput v2, v16, v22

    .line 950
    move/from16 v22, v0

    .line 952
    :cond_32
    move/from16 v0, v26

    .line 954
    :goto_25
    add-int/lit8 v26, v20, 0x1

    .line 956
    aput v4, v11, v20

    .line 958
    add-int/lit8 v4, v20, 0x2

    .line 960
    move/from16 v27, v0

    .line 962
    and-int/lit16 v0, v8, 0x200

    .line 964
    if-eqz v0, :cond_33

    .line 966
    const/high16 v0, 0x20000000

    .line 968
    goto :goto_26

    .line 969
    :cond_33
    const/4 v0, 0x0

    .line 970
    :goto_26
    and-int/lit16 v8, v8, 0x100

    .line 972
    if-eqz v8, :cond_34

    .line 974
    const/high16 v8, 0x10000000

    .line 976
    goto :goto_27

    .line 977
    :cond_34
    const/4 v8, 0x0

    .line 978
    :goto_27
    if-eqz v27, :cond_35

    .line 980
    const/high16 v27, -0x80000000

    .line 982
    goto :goto_28

    .line 983
    :cond_35
    const/16 v27, 0x0

    .line 985
    :goto_28
    shl-int/lit8 v5, v5, 0x14

    .line 987
    or-int/2addr v0, v8

    .line 988
    or-int v0, v0, v27

    .line 990
    or-int/2addr v0, v5

    .line 991
    or-int/2addr v0, v2

    .line 992
    aput v0, v11, v26

    .line 994
    add-int/lit8 v20, v20, 0x3

    .line 996
    shl-int/lit8 v0, v1, 0x14

    .line 998
    or-int v0, v0, v28

    .line 1000
    aput v0, v11, v4

    .line 1002
    move v4, v6

    .line 1003
    move-object v1, v7

    .line 1004
    move/from16 v5, v23

    .line 1006
    move-object/from16 v0, v25

    .line 1008
    move/from16 v2, v29

    .line 1010
    move/from16 v7, v30

    .line 1012
    goto/16 :goto_b

    .line 1014
    :cond_36
    move-object/from16 v25, v0

    .line 1016
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbew;

    .line 1018
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/libraries/places/internal/zzbff;->zzb()Lcom/google/android/libraries/places/internal/zzbet;

    .line 1021
    move-result-object v14

    .line 1022
    const/4 v15, 0x0

    .line 1023
    move-object/from16 v19, p2

    .line 1025
    move-object/from16 v20, p3

    .line 1027
    move-object/from16 v21, p4

    .line 1029
    move-object/from16 v22, p5

    .line 1031
    move-object/from16 v23, p6

    .line 1033
    move-object v10, v11

    .line 1034
    move-object v11, v9

    .line 1035
    move-object v9, v0

    .line 1036
    invoke-direct/range {v9 .. v23}, Lcom/google/android/libraries/places/internal/zzbew;-><init>([I[Ljava/lang/Object;IILcom/google/android/libraries/places/internal/zzbet;Z[IIILcom/google/android/libraries/places/internal/zzbez;Lcom/google/android/libraries/places/internal/zzbeg;Lcom/google/android/libraries/places/internal/zzbfu;Lcom/google/android/libraries/places/internal/zzbcy;Lcom/google/android/libraries/places/internal/zzbeo;)V

    .line 1039
    return-object v9

    .line 1040
    :cond_37
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbfp;

    .line 1042
    const/4 v0, 0x0

    .line 1043
    throw v0
.end method

.method private static zzk(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 6

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 15
    aget-object v4, v1, v3

    .line 17
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 27
    return-object v4

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 33
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 48
    move-result v3

    .line 49
    add-int/lit8 v3, v3, 0xb

    .line 51
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 54
    move-result v4

    .line 55
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    move-result-object v5

    .line 59
    add-int/2addr v3, v4

    .line 60
    add-int/lit8 v3, v3, 0x1d

    .line 62
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 65
    move-result v4

    .line 66
    new-instance v5, Ljava/lang/StringBuilder;

    .line 68
    add-int/2addr v3, v4

    .line 69
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 72
    const-string v3, "Field "

    .line 74
    const-string v4, " for "

    .line 76
    invoke-static {v5, v3, p1, v4, p0}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    const-string p0, " not found. Known fields are "

    .line 81
    invoke-static {v5, p0, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    move-result-object p0

    .line 85
    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    throw v2
.end method

.method private final zzl(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 15
    and-int/2addr v0, v1

    .line 16
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1, p2, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_4

    .line 25
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 28
    move-result-object p2

    .line 29
    invoke-direct {p0, p1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 35
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 41
    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p2, v4, v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 55
    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 69
    invoke-interface {p2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p2, v4, p3}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 79
    move-object p3, v4

    .line 80
    :cond_3
    invoke-interface {p2, p3, v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    return-void

    .line 84
    :cond_4
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 86
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 88
    aget p1, p1, p3

    .line 90
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    move-result-object p2

    .line 94
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 97
    move-result-object p3

    .line 98
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 101
    move-result p3

    .line 102
    add-int/lit8 p3, p3, 0x26

    .line 104
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 107
    move-result v1

    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    .line 110
    add-int/2addr p3, v1

    .line 111
    invoke-direct {v2, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 114
    const-string p3, "Source subfield "

    .line 116
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    const-string p1, " is present but null: "

    .line 124
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    move-result-object p1

    .line 134
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    throw v0
.end method

.method private final zzm(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 3
    aget v1, v0, p3

    .line 5
    invoke-direct {p0, p2, v1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 19
    and-int/2addr v2, v3

    .line 20
    sget-object v3, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 22
    int-to-long v4, v2

    .line 23
    invoke-virtual {v3, p2, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_4

    .line 29
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 39
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    invoke-virtual {v3, p1, v4, v5, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p2, v0, v2}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 59
    :goto_0
    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 66
    move-result-object p3

    .line 67
    invoke-static {p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 73
    invoke-interface {p2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p2, v0, p3}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 83
    move-object p3, v0

    .line 84
    :cond_3
    invoke-interface {p2, p3, v2}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 90
    aget p3, v0, p3

    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    move-result-object p2

    .line 96
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 103
    move-result v0

    .line 104
    add-int/lit8 v0, v0, 0x26

    .line 106
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 109
    move-result v1

    .line 110
    new-instance v2, Ljava/lang/StringBuilder;

    .line 112
    add-int/2addr v0, v1

    .line 113
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 116
    const-string v0, "Source subfield "

    .line 118
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    const-string p3, " is present but null: "

    .line 126
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    move-result-object p2

    .line 136
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p1
.end method

.method private final zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzd:[Ljava/lang/Object;

    .line 3
    div-int/lit8 p1, p1, 0x3

    .line 5
    add-int/2addr p1, p1

    .line 6
    aget-object v1, v0, p1

    .line 8
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbfh;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    add-int/lit8 v1, p1, 0x1

    .line 15
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbfd;->zza()Lcom/google/android/libraries/places/internal/zzbfd;

    .line 18
    move-result-object v2

    .line 19
    aget-object v1, v0, v1

    .line 21
    check-cast v1, Ljava/lang/Class;

    .line 23
    invoke-virtual {v2, v1}, Lcom/google/android/libraries/places/internal/zzbfd;->zzb(Ljava/lang/Class;)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 26
    move-result-object v1

    .line 27
    aput-object v1, v0, p1

    .line 29
    return-object v1
.end method

.method private final zzo(I)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzd:[Ljava/lang/Object;

    .line 5
    add-int/2addr p1, p1

    .line 6
    aget-object p1, v0, p1

    .line 8
    return-object p1
.end method

.method private final zzp(I)Lcom/google/android/libraries/places/internal/zzbds;
    .locals 1

    .prologue
    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzd:[Ljava/lang/Object;

    .line 6
    add-int/lit8 p1, p1, 0x1

    .line 8
    aget-object p1, v0, p1

    .line 10
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbds;

    .line 12
    return-object p1
.end method

.method private final zzq(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 12
    and-int/2addr v1, v2

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 19
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    int-to-long v1, v1

    .line 25
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    :cond_2
    return-object p2
.end method

.method private final zzr(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 3
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 15
    invoke-direct {p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 18
    return-void
.end method

.method private final zzs(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 11
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 18
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 21
    move-result p3

    .line 22
    const v1, 0xfffff

    .line 25
    and-int/2addr p3, v1

    .line 26
    int-to-long v1, p3

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    :cond_2
    return-object p2
.end method

.method private final zzt(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 3
    invoke-direct {p0, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 15
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    .line 18
    return-void
.end method

.method private final zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p4, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 3
    aget p4, p4, p2

    .line 5
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 8
    move-result p4

    .line 9
    const p5, 0xfffff

    .line 12
    and-int/2addr p4, p5

    .line 13
    int-to-long p4, p4

    .line 14
    invoke-static {p1, p4, p5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzp(I)Lcom/google/android/libraries/places/internal/zzbds;

    .line 24
    move-result-object p4

    .line 25
    if-nez p4, :cond_1

    .line 27
    :goto_0
    return-object p3

    .line 28
    :cond_1
    check-cast p1, Lcom/google/android/libraries/places/internal/zzben;

    .line 30
    invoke-direct {p0, p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzo(I)Ljava/lang/Object;

    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbem;

    .line 36
    const/4 p1, 0x0

    .line 37
    throw p1
.end method

.method private static zzv(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfh;)Z
    .locals 2

    .prologue
    .line 1
    const v0, 0xfffff

    .line 4
    and-int/2addr p1, v0

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-static {p0, v0, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Lcom/google/android/libraries/places/internal/zzbfh;->zzi(Ljava/lang/Object;)Z

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private final zzw(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfg;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/google/android/libraries/places/internal/zzbew;->zzA(I)Z

    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 8
    and-int/2addr p2, v1

    .line 9
    int-to-long v1, p2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-interface {p3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzn()Ljava/lang/String;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-boolean p2, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzi:Z

    .line 22
    if-eqz p2, :cond_1

    .line 24
    invoke-interface {p3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzm()Ljava/lang/String;

    .line 27
    move-result-object p2

    .line 28
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 31
    return-void

    .line 32
    :cond_1
    invoke-interface {p3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzs()Lcom/google/android/libraries/places/internal/zzbch;

    .line 35
    move-result-object p2

    .line 36
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 39
    return-void
.end method

.method private final zzx(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private final zzy(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method private static zzz(I)I
    .locals 0

    .prologue
    .line 1
    ushr-int/lit8 p0, p0, 0x14

    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 5
    return p0
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzg:Lcom/google/android/libraries/places/internal/zzbet;

    .line 3
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 5
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbq()Lcom/google/android/libraries/places/internal/zzbdm;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final zzb(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_2

    .line 8
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 11
    move-result v2

    .line 12
    const v3, 0xfffff

    .line 15
    and-int v4, v2, v3

    .line 17
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 20
    move-result v2

    .line 21
    int-to-long v4, v4

    .line 22
    packed-switch v2, :pswitch_data_0

    .line 25
    goto/16 :goto_2

    .line 27
    :pswitch_0
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzy(I)I

    .line 30
    move-result v2

    .line 31
    and-int/2addr v2, v3

    .line 32
    int-to-long v2, v2

    .line 33
    invoke-static {p1, v2, v3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 36
    move-result v6

    .line 37
    invoke-static {p2, v2, v3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 40
    move-result v2

    .line 41
    if-ne v6, v2, :cond_1

    .line 43
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 46
    move-result-object v2

    .line 47
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 50
    move-result-object v3

    .line 51
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_0

    .line 57
    goto/16 :goto_3

    .line 59
    :pswitch_1
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    move-result-object v2

    .line 63
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 75
    move-result-object v2

    .line 76
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 79
    move-result-object v3

    .line 80
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    move-result v2

    .line 84
    :goto_1
    if-nez v2, :cond_0

    .line 86
    goto/16 :goto_3

    .line 88
    :pswitch_3
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_1

    .line 94
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 97
    move-result-object v2

    .line 98
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 101
    move-result-object v3

    .line 102
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_1

    .line 108
    goto/16 :goto_2

    .line 110
    :pswitch_4
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_1

    .line 116
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 119
    move-result-wide v2

    .line 120
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 123
    move-result-wide v4

    .line 124
    cmp-long v2, v2, v4

    .line 126
    if-nez v2, :cond_1

    .line 128
    goto/16 :goto_2

    .line 130
    :pswitch_5
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_1

    .line 136
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 139
    move-result v2

    .line 140
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 143
    move-result v3

    .line 144
    if-ne v2, v3, :cond_1

    .line 146
    goto/16 :goto_2

    .line 148
    :pswitch_6
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_1

    .line 154
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 157
    move-result-wide v2

    .line 158
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 161
    move-result-wide v4

    .line 162
    cmp-long v2, v2, v4

    .line 164
    if-nez v2, :cond_1

    .line 166
    goto/16 :goto_2

    .line 168
    :pswitch_7
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_1

    .line 174
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 177
    move-result v2

    .line 178
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 181
    move-result v3

    .line 182
    if-ne v2, v3, :cond_1

    .line 184
    goto/16 :goto_2

    .line 186
    :pswitch_8
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_1

    .line 192
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 195
    move-result v2

    .line 196
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 199
    move-result v3

    .line 200
    if-ne v2, v3, :cond_1

    .line 202
    goto/16 :goto_2

    .line 204
    :pswitch_9
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_1

    .line 210
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 213
    move-result v2

    .line 214
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 217
    move-result v3

    .line 218
    if-ne v2, v3, :cond_1

    .line 220
    goto/16 :goto_2

    .line 222
    :pswitch_a
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_1

    .line 228
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 231
    move-result-object v2

    .line 232
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 235
    move-result-object v3

    .line 236
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_1

    .line 242
    goto/16 :goto_2

    .line 244
    :pswitch_b
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_1

    .line 250
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 253
    move-result-object v2

    .line 254
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 257
    move-result-object v3

    .line 258
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_1

    .line 264
    goto/16 :goto_2

    .line 266
    :pswitch_c
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_1

    .line 272
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 275
    move-result-object v2

    .line 276
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 279
    move-result-object v3

    .line 280
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzC(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_1

    .line 286
    goto/16 :goto_2

    .line 288
    :pswitch_d
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_1

    .line 294
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 297
    move-result v2

    .line 298
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 301
    move-result v3

    .line 302
    if-ne v2, v3, :cond_1

    .line 304
    goto/16 :goto_2

    .line 306
    :pswitch_e
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_1

    .line 312
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 315
    move-result v2

    .line 316
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 319
    move-result v3

    .line 320
    if-ne v2, v3, :cond_1

    .line 322
    goto/16 :goto_2

    .line 324
    :pswitch_f
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 327
    move-result v2

    .line 328
    if-eqz v2, :cond_1

    .line 330
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 333
    move-result-wide v2

    .line 334
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 337
    move-result-wide v4

    .line 338
    cmp-long v2, v2, v4

    .line 340
    if-nez v2, :cond_1

    .line 342
    goto :goto_2

    .line 343
    :pswitch_10
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 346
    move-result v2

    .line 347
    if-eqz v2, :cond_1

    .line 349
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 352
    move-result v2

    .line 353
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 356
    move-result v3

    .line 357
    if-ne v2, v3, :cond_1

    .line 359
    goto :goto_2

    .line 360
    :pswitch_11
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 363
    move-result v2

    .line 364
    if-eqz v2, :cond_1

    .line 366
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 369
    move-result-wide v2

    .line 370
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 373
    move-result-wide v4

    .line 374
    cmp-long v2, v2, v4

    .line 376
    if-nez v2, :cond_1

    .line 378
    goto :goto_2

    .line 379
    :pswitch_12
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 382
    move-result v2

    .line 383
    if-eqz v2, :cond_1

    .line 385
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 388
    move-result-wide v2

    .line 389
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 392
    move-result-wide v4

    .line 393
    cmp-long v2, v2, v4

    .line 395
    if-nez v2, :cond_1

    .line 397
    goto :goto_2

    .line 398
    :pswitch_13
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 401
    move-result v2

    .line 402
    if-eqz v2, :cond_1

    .line 404
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 407
    move-result v2

    .line 408
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 411
    move-result v2

    .line 412
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 415
    move-result v3

    .line 416
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 419
    move-result v3

    .line 420
    if-ne v2, v3, :cond_1

    .line 422
    goto :goto_2

    .line 423
    :pswitch_14
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzI(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 426
    move-result v2

    .line 427
    if-eqz v2, :cond_1

    .line 429
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 432
    move-result-wide v2

    .line 433
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 436
    move-result-wide v2

    .line 437
    invoke-static {p2, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 440
    move-result-wide v4

    .line 441
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 444
    move-result-wide v4

    .line 445
    cmp-long v2, v2, v4

    .line 447
    if-nez v2, :cond_1

    .line 449
    :cond_0
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 451
    goto/16 :goto_0

    .line 453
    :cond_1
    :goto_3
    return v0

    .line 454
    :cond_2
    move-object v1, p1

    .line 455
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 457
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbdm;->zzc:Lcom/google/android/libraries/places/internal/zzbfv;

    .line 459
    move-object v2, p2

    .line 460
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 462
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdm;->zzc:Lcom/google/android/libraries/places/internal/zzbfv;

    .line 464
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/internal/zzbfv;->equals(Ljava/lang/Object;)Z

    .line 467
    move-result v1

    .line 468
    if-nez v1, :cond_3

    .line 470
    return v0

    .line 471
    :cond_3
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 473
    if-eqz v0, :cond_4

    .line 475
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 477
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 479
    check-cast p2, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 481
    iget-object p2, p2, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 483
    invoke-virtual {p1, p2}, Lcom/google/android/libraries/places/internal/zzbdc;->equals(Ljava/lang/Object;)Z

    .line 486
    move-result p1

    .line 487
    return p1

    .line 488
    :cond_4
    const/4 p1, 0x1

    .line 489
    return p1

    .line 22
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final zzc(Ljava/lang/Object;)I
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 5
    array-length v3, v2

    .line 6
    if-ge v0, v3, :cond_2

    .line 8
    invoke-direct {p0, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 11
    move-result v3

    .line 12
    const v4, 0xfffff

    .line 15
    and-int/2addr v4, v3

    .line 16
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 19
    move-result v3

    .line 20
    aget v2, v2, v0

    .line 22
    int-to-long v4, v4

    .line 23
    const/16 v6, 0x25

    .line 25
    const/16 v7, 0x20

    .line 27
    packed-switch v3, :pswitch_data_0

    .line 30
    goto/16 :goto_5

    .line 32
    :pswitch_0
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 38
    mul-int/lit8 v1, v1, 0x35

    .line 40
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 47
    move-result v2

    .line 48
    :goto_1
    add-int/2addr v2, v1

    .line 49
    move v1, v2

    .line 50
    goto/16 :goto_5

    .line 52
    :pswitch_1
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 58
    mul-int/lit8 v1, v1, 0x35

    .line 60
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 63
    move-result-wide v2

    .line 64
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 66
    :goto_2
    ushr-long v4, v2, v7

    .line 68
    xor-long/2addr v2, v4

    .line 69
    long-to-int v2, v2

    .line 70
    :goto_3
    add-int/2addr v1, v2

    .line 71
    goto/16 :goto_5

    .line 73
    :pswitch_2
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_1

    .line 79
    mul-int/lit8 v1, v1, 0x35

    .line 81
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 84
    move-result v2

    .line 85
    goto :goto_3

    .line 86
    :pswitch_3
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_1

    .line 92
    mul-int/lit8 v1, v1, 0x35

    .line 94
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 97
    move-result-wide v2

    .line 98
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 100
    goto :goto_2

    .line 101
    :pswitch_4
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_1

    .line 107
    mul-int/lit8 v1, v1, 0x35

    .line 109
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 112
    move-result v2

    .line 113
    goto :goto_3

    .line 114
    :pswitch_5
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_1

    .line 120
    mul-int/lit8 v1, v1, 0x35

    .line 122
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 125
    move-result v2

    .line 126
    goto :goto_3

    .line 127
    :pswitch_6
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 130
    move-result v2

    .line 131
    if-eqz v2, :cond_1

    .line 133
    mul-int/lit8 v1, v1, 0x35

    .line 135
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 138
    move-result v2

    .line 139
    goto :goto_3

    .line 140
    :pswitch_7
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_1

    .line 146
    mul-int/lit8 v1, v1, 0x35

    .line 148
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 155
    move-result v2

    .line 156
    goto :goto_1

    .line 157
    :pswitch_8
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_1

    .line 163
    mul-int/lit8 v1, v1, 0x35

    .line 165
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 172
    move-result v2

    .line 173
    goto :goto_1

    .line 174
    :pswitch_9
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 177
    move-result v2

    .line 178
    if-eqz v2, :cond_1

    .line 180
    mul-int/lit8 v1, v1, 0x35

    .line 182
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Ljava/lang/String;

    .line 188
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 191
    move-result v2

    .line 192
    goto/16 :goto_1

    .line 194
    :pswitch_a
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_1

    .line 200
    mul-int/lit8 v1, v1, 0x35

    .line 202
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzH(Ljava/lang/Object;J)Z

    .line 205
    move-result v2

    .line 206
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbdx;->zzb(Z)I

    .line 209
    move-result v2

    .line 210
    goto/16 :goto_1

    .line 212
    :pswitch_b
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 215
    move-result v2

    .line 216
    if-eqz v2, :cond_1

    .line 218
    mul-int/lit8 v1, v1, 0x35

    .line 220
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 223
    move-result v2

    .line 224
    goto/16 :goto_3

    .line 226
    :pswitch_c
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 229
    move-result v2

    .line 230
    if-eqz v2, :cond_1

    .line 232
    mul-int/lit8 v1, v1, 0x35

    .line 234
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 237
    move-result-wide v2

    .line 238
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 240
    goto/16 :goto_2

    .line 242
    :pswitch_d
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 245
    move-result v2

    .line 246
    if-eqz v2, :cond_1

    .line 248
    mul-int/lit8 v1, v1, 0x35

    .line 250
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 253
    move-result v2

    .line 254
    goto/16 :goto_3

    .line 256
    :pswitch_e
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_1

    .line 262
    mul-int/lit8 v1, v1, 0x35

    .line 264
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 267
    move-result-wide v2

    .line 268
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 270
    goto/16 :goto_2

    .line 272
    :pswitch_f
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 275
    move-result v2

    .line 276
    if-eqz v2, :cond_1

    .line 278
    mul-int/lit8 v1, v1, 0x35

    .line 280
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 283
    move-result-wide v2

    .line 284
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 286
    goto/16 :goto_2

    .line 288
    :pswitch_10
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_1

    .line 294
    mul-int/lit8 v1, v1, 0x35

    .line 296
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzE(Ljava/lang/Object;J)F

    .line 299
    move-result v2

    .line 300
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 303
    move-result v2

    .line 304
    goto/16 :goto_1

    .line 306
    :pswitch_11
    invoke-direct {p0, p1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_1

    .line 312
    mul-int/lit8 v1, v1, 0x35

    .line 314
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzD(Ljava/lang/Object;J)D

    .line 317
    move-result-wide v2

    .line 318
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 321
    move-result-wide v2

    .line 322
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 324
    goto/16 :goto_2

    .line 326
    :pswitch_12
    mul-int/lit8 v1, v1, 0x35

    .line 328
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 331
    move-result-object v2

    .line 332
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 335
    move-result v2

    .line 336
    goto/16 :goto_1

    .line 338
    :pswitch_13
    mul-int/lit8 v1, v1, 0x35

    .line 340
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 347
    move-result v2

    .line 348
    goto/16 :goto_1

    .line 350
    :pswitch_14
    mul-int/lit8 v1, v1, 0x35

    .line 352
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 355
    move-result-object v2

    .line 356
    if-eqz v2, :cond_0

    .line 358
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 361
    move-result v6

    .line 362
    :cond_0
    :goto_4
    add-int/2addr v1, v6

    .line 363
    goto/16 :goto_5

    .line 365
    :pswitch_15
    mul-int/lit8 v1, v1, 0x35

    .line 367
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 370
    move-result-wide v2

    .line 371
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 373
    goto/16 :goto_2

    .line 375
    :pswitch_16
    mul-int/lit8 v1, v1, 0x35

    .line 377
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 380
    move-result v2

    .line 381
    goto/16 :goto_3

    .line 383
    :pswitch_17
    mul-int/lit8 v1, v1, 0x35

    .line 385
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 388
    move-result-wide v2

    .line 389
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 391
    goto/16 :goto_2

    .line 393
    :pswitch_18
    mul-int/lit8 v1, v1, 0x35

    .line 395
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 398
    move-result v2

    .line 399
    goto/16 :goto_3

    .line 401
    :pswitch_19
    mul-int/lit8 v1, v1, 0x35

    .line 403
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 406
    move-result v2

    .line 407
    goto/16 :goto_3

    .line 409
    :pswitch_1a
    mul-int/lit8 v1, v1, 0x35

    .line 411
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 414
    move-result v2

    .line 415
    goto/16 :goto_3

    .line 417
    :pswitch_1b
    mul-int/lit8 v1, v1, 0x35

    .line 419
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 422
    move-result-object v2

    .line 423
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 426
    move-result v2

    .line 427
    goto/16 :goto_1

    .line 429
    :pswitch_1c
    mul-int/lit8 v1, v1, 0x35

    .line 431
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 434
    move-result-object v2

    .line 435
    if-eqz v2, :cond_0

    .line 437
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 440
    move-result v6

    .line 441
    goto :goto_4

    .line 442
    :pswitch_1d
    mul-int/lit8 v1, v1, 0x35

    .line 444
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 447
    move-result-object v2

    .line 448
    check-cast v2, Ljava/lang/String;

    .line 450
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 453
    move-result v2

    .line 454
    goto/16 :goto_1

    .line 456
    :pswitch_1e
    mul-int/lit8 v1, v1, 0x35

    .line 458
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 461
    move-result v2

    .line 462
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbdx;->zzb(Z)I

    .line 465
    move-result v2

    .line 466
    goto/16 :goto_1

    .line 468
    :pswitch_1f
    mul-int/lit8 v1, v1, 0x35

    .line 470
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 473
    move-result v2

    .line 474
    goto/16 :goto_3

    .line 476
    :pswitch_20
    mul-int/lit8 v1, v1, 0x35

    .line 478
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 481
    move-result-wide v2

    .line 482
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 484
    goto/16 :goto_2

    .line 486
    :pswitch_21
    mul-int/lit8 v1, v1, 0x35

    .line 488
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 491
    move-result v2

    .line 492
    goto/16 :goto_3

    .line 494
    :pswitch_22
    mul-int/lit8 v1, v1, 0x35

    .line 496
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 499
    move-result-wide v2

    .line 500
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 502
    goto/16 :goto_2

    .line 504
    :pswitch_23
    mul-int/lit8 v1, v1, 0x35

    .line 506
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 509
    move-result-wide v2

    .line 510
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 512
    goto/16 :goto_2

    .line 514
    :pswitch_24
    mul-int/lit8 v1, v1, 0x35

    .line 516
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 519
    move-result v2

    .line 520
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 523
    move-result v2

    .line 524
    goto/16 :goto_1

    .line 526
    :pswitch_25
    mul-int/lit8 v1, v1, 0x35

    .line 528
    invoke-static {p1, v4, v5}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 531
    move-result-wide v2

    .line 532
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 535
    move-result-wide v2

    .line 536
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 538
    goto/16 :goto_2

    .line 540
    :cond_1
    :goto_5
    add-int/lit8 v0, v0, 0x3

    .line 542
    goto/16 :goto_0

    .line 544
    :cond_2
    mul-int/lit8 v1, v1, 0x35

    .line 546
    move-object v0, p1

    .line 547
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 549
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbdm;->zzc:Lcom/google/android/libraries/places/internal/zzbfv;

    .line 551
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbfv;->hashCode()I

    .line 554
    move-result v0

    .line 555
    add-int/2addr v0, v1

    .line 556
    iget-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 558
    if-eqz v1, :cond_3

    .line 560
    mul-int/lit8 v0, v0, 0x35

    .line 562
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 564
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 566
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzbdc;->zza:Lcom/google/android/libraries/places/internal/zzbfo;

    .line 568
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbfo;->hashCode()I

    .line 571
    move-result p1

    .line 572
    add-int/2addr v0, p1

    .line 573
    :cond_3
    return v0

    .line 27
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzd(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbew;->zzC(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_4

    .line 13
    invoke-direct {p0, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 16
    move-result v2

    .line 17
    const v3, 0xfffff

    .line 20
    and-int/2addr v3, v2

    .line 21
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 24
    move-result v2

    .line 25
    aget v1, v1, v0

    .line 27
    int-to-long v3, v3

    .line 28
    packed-switch v2, :pswitch_data_0

    .line 31
    goto/16 :goto_2

    .line 33
    :pswitch_0
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzm(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 36
    goto/16 :goto_2

    .line 38
    :pswitch_1
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_3

    .line 44
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 47
    move-result-object v2

    .line 48
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 51
    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    .line 54
    goto/16 :goto_2

    .line 56
    :pswitch_2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzm(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 59
    goto/16 :goto_2

    .line 61
    :pswitch_3
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_3

    .line 67
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 74
    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    .line 77
    goto/16 :goto_2

    .line 79
    :pswitch_4
    sget v1, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 81
    invoke-static {p1, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 84
    move-result-object v1

    .line 85
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 88
    move-result-object v2

    .line 89
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbeo;->zza(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v1

    .line 93
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 96
    goto/16 :goto_2

    .line 98
    :pswitch_5
    invoke-static {p1, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbdw;

    .line 104
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbdw;

    .line 110
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 113
    move-result v5

    .line 114
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 117
    move-result v6

    .line 118
    if-lez v5, :cond_1

    .line 120
    if-lez v6, :cond_1

    .line 122
    invoke-interface {v1}, Lcom/google/android/libraries/places/internal/zzbdw;->zza()Z

    .line 125
    move-result v7

    .line 126
    if-nez v7, :cond_0

    .line 128
    add-int/2addr v6, v5

    .line 129
    invoke-interface {v1, v6}, Lcom/google/android/libraries/places/internal/zzbdw;->zzg(I)Lcom/google/android/libraries/places/internal/zzbdw;

    .line 132
    move-result-object v1

    .line 133
    :cond_0
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 136
    :cond_1
    if-gtz v5, :cond_2

    .line 138
    goto :goto_1

    .line 139
    :cond_2
    move-object v2, v1

    .line 140
    :goto_1
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 143
    goto/16 :goto_2

    .line 145
    :pswitch_6
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzl(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 148
    goto/16 :goto_2

    .line 150
    :pswitch_7
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_3

    .line 156
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 159
    move-result-wide v1

    .line 160
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 163
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 166
    goto/16 :goto_2

    .line 168
    :pswitch_8
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_3

    .line 174
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 177
    move-result v1

    .line 178
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 181
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 184
    goto/16 :goto_2

    .line 186
    :pswitch_9
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_3

    .line 192
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 195
    move-result-wide v1

    .line 196
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 199
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 202
    goto/16 :goto_2

    .line 204
    :pswitch_a
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_3

    .line 210
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 213
    move-result v1

    .line 214
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 217
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 220
    goto/16 :goto_2

    .line 222
    :pswitch_b
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_3

    .line 228
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 231
    move-result v1

    .line 232
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 235
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 238
    goto/16 :goto_2

    .line 240
    :pswitch_c
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_3

    .line 246
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 249
    move-result v1

    .line 250
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 253
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 256
    goto/16 :goto_2

    .line 258
    :pswitch_d
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_3

    .line 264
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 267
    move-result-object v1

    .line 268
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 271
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 274
    goto/16 :goto_2

    .line 276
    :pswitch_e
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzl(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 279
    goto/16 :goto_2

    .line 281
    :pswitch_f
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_3

    .line 287
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 290
    move-result-object v1

    .line 291
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 294
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 297
    goto/16 :goto_2

    .line 299
    :pswitch_10
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 302
    move-result v1

    .line 303
    if-eqz v1, :cond_3

    .line 305
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 308
    move-result v1

    .line 309
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzi(Ljava/lang/Object;JZ)V

    .line 312
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 315
    goto/16 :goto_2

    .line 317
    :pswitch_11
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 320
    move-result v1

    .line 321
    if-eqz v1, :cond_3

    .line 323
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 326
    move-result v1

    .line 327
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 330
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 333
    goto :goto_2

    .line 334
    :pswitch_12
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 337
    move-result v1

    .line 338
    if-eqz v1, :cond_3

    .line 340
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 343
    move-result-wide v1

    .line 344
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 347
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 350
    goto :goto_2

    .line 351
    :pswitch_13
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 354
    move-result v1

    .line 355
    if-eqz v1, :cond_3

    .line 357
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzd(Ljava/lang/Object;J)I

    .line 360
    move-result v1

    .line 361
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 364
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 367
    goto :goto_2

    .line 368
    :pswitch_14
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_3

    .line 374
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 377
    move-result-wide v1

    .line 378
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 381
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 384
    goto :goto_2

    .line 385
    :pswitch_15
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 388
    move-result v1

    .line 389
    if-eqz v1, :cond_3

    .line 391
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzf(Ljava/lang/Object;J)J

    .line 394
    move-result-wide v1

    .line 395
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 398
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 401
    goto :goto_2

    .line 402
    :pswitch_16
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 405
    move-result v1

    .line 406
    if-eqz v1, :cond_3

    .line 408
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 411
    move-result v1

    .line 412
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbgb;->zzk(Ljava/lang/Object;JF)V

    .line 415
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 418
    goto :goto_2

    .line 419
    :pswitch_17
    invoke-direct {p0, p2, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_3

    .line 425
    invoke-static {p2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 428
    move-result-wide v1

    .line 429
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzm(Ljava/lang/Object;JD)V

    .line 432
    invoke-direct {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    .line 435
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 437
    goto/16 :goto_0

    .line 439
    :cond_4
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzm:Lcom/google/android/libraries/places/internal/zzbfu;

    .line 441
    invoke-static {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbfj;->zzE(Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 444
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 446
    if-eqz v0, :cond_5

    .line 448
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    .line 450
    invoke-static {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbfj;->zzD(Lcom/google/android/libraries/places/internal/zzbcy;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 453
    :cond_5
    return-void

    .line 28
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zze(Ljava/lang/Object;)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 7
    const/4 v7, 0x0

    .line 8
    const v8, 0xfffff

    .line 11
    move v2, v7

    .line 12
    move v4, v2

    .line 13
    move v9, v4

    .line 14
    move v3, v8

    .line 15
    :goto_0
    iget-object v5, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 17
    array-length v10, v5

    .line 18
    if-ge v2, v10, :cond_1c

    .line 20
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 23
    move-result v10

    .line 24
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 27
    move-result v11

    .line 28
    aget v12, v5, v2

    .line 30
    add-int/lit8 v13, v2, 0x2

    .line 32
    aget v5, v5, v13

    .line 34
    and-int v13, v5, v8

    .line 36
    const/16 v14, 0x11

    .line 38
    const/4 v15, 0x1

    .line 39
    if-gt v11, v14, :cond_2

    .line 41
    if-eq v13, v3, :cond_1

    .line 43
    if-ne v13, v8, :cond_0

    .line 45
    move v4, v7

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    int-to-long v3, v13

    .line 48
    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 51
    move-result v3

    .line 52
    move v4, v3

    .line 53
    :goto_1
    move v3, v13

    .line 54
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 56
    shl-int v5, v15, v5

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    move v5, v7

    .line 60
    :goto_2
    and-int/2addr v10, v8

    .line 61
    sget-object v13, Lcom/google/android/libraries/places/internal/zzbdd;->zzJ:Lcom/google/android/libraries/places/internal/zzbdd;

    .line 63
    invoke-virtual {v13}, Lcom/google/android/libraries/places/internal/zzbdd;->zza()I

    .line 66
    move-result v13

    .line 67
    if-lt v11, v13, :cond_3

    .line 69
    sget-object v13, Lcom/google/android/libraries/places/internal/zzbdd;->zzW:Lcom/google/android/libraries/places/internal/zzbdd;

    .line 71
    invoke-virtual {v13}, Lcom/google/android/libraries/places/internal/zzbdd;->zza()I

    .line 74
    :cond_3
    int-to-long v13, v10

    .line 75
    const/4 v8, 0x4

    .line 76
    const/16 v16, 0x3f

    .line 78
    const/16 v10, 0x8

    .line 80
    packed-switch v11, :pswitch_data_0

    .line 83
    goto/16 :goto_18

    .line 85
    :pswitch_0
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_1b

    .line 91
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbet;

    .line 97
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 100
    move-result-object v8

    .line 101
    invoke-static {v12, v5, v8}, Lcom/google/android/libraries/places/internal/zzbfj;->zzA(ILcom/google/android/libraries/places/internal/zzbet;Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 104
    move-result v5

    .line 105
    :goto_3
    add-int/2addr v9, v5

    .line 106
    goto/16 :goto_18

    .line 108
    :pswitch_1
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_1b

    .line 114
    shl-int/lit8 v5, v12, 0x3

    .line 116
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 119
    move-result-wide v10

    .line 120
    add-long v12, v10, v10

    .line 122
    shr-long v10, v10, v16

    .line 124
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 127
    move-result v5

    .line 128
    xor-long/2addr v10, v12

    .line 129
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 132
    move-result v8

    .line 133
    :goto_4
    add-int/2addr v8, v5

    .line 134
    add-int/2addr v9, v8

    .line 135
    goto/16 :goto_18

    .line 137
    :pswitch_2
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 140
    move-result v5

    .line 141
    if-eqz v5, :cond_1b

    .line 143
    shl-int/lit8 v5, v12, 0x3

    .line 145
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 148
    move-result v8

    .line 149
    add-int v10, v8, v8

    .line 151
    shr-int/lit8 v8, v8, 0x1f

    .line 153
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 156
    move-result v5

    .line 157
    xor-int/2addr v8, v10

    .line 158
    invoke-static {v8, v5, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 161
    move-result v9

    .line 162
    goto/16 :goto_18

    .line 164
    :pswitch_3
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_1b

    .line 170
    shl-int/lit8 v5, v12, 0x3

    .line 172
    invoke-static {v5, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 175
    move-result v9

    .line 176
    goto/16 :goto_18

    .line 178
    :pswitch_4
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_1b

    .line 184
    shl-int/lit8 v5, v12, 0x3

    .line 186
    invoke-static {v5, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 189
    move-result v9

    .line 190
    goto/16 :goto_18

    .line 192
    :pswitch_5
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_1b

    .line 198
    shl-int/lit8 v5, v12, 0x3

    .line 200
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 203
    move-result v8

    .line 204
    int-to-long v10, v8

    .line 205
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 208
    move-result v5

    .line 209
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 212
    move-result v8

    .line 213
    goto :goto_4

    .line 214
    :pswitch_6
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 217
    move-result v5

    .line 218
    if-eqz v5, :cond_1b

    .line 220
    shl-int/lit8 v5, v12, 0x3

    .line 222
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 225
    move-result v8

    .line 226
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 229
    move-result v5

    .line 230
    invoke-static {v8, v5, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 233
    move-result v9

    .line 234
    goto/16 :goto_18

    .line 236
    :pswitch_7
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_1b

    .line 242
    shl-int/lit8 v5, v12, 0x3

    .line 244
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 247
    move-result-object v8

    .line 248
    check-cast v8, Lcom/google/android/libraries/places/internal/zzbch;

    .line 250
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 253
    move-result v5

    .line 254
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 257
    move-result v8

    .line 258
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 261
    move-result v10

    .line 262
    :goto_5
    add-int/2addr v10, v8

    .line 263
    add-int/2addr v10, v5

    .line 264
    add-int/2addr v9, v10

    .line 265
    goto/16 :goto_18

    .line 267
    :pswitch_8
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 270
    move-result v5

    .line 271
    if-eqz v5, :cond_1b

    .line 273
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 276
    move-result-object v5

    .line 277
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 280
    move-result-object v8

    .line 281
    invoke-static {v12, v5, v8}, Lcom/google/android/libraries/places/internal/zzbfj;->zzz(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 284
    move-result v5

    .line 285
    goto/16 :goto_3

    .line 287
    :pswitch_9
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 290
    move-result v5

    .line 291
    if-eqz v5, :cond_1b

    .line 293
    shl-int/lit8 v5, v12, 0x3

    .line 295
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 298
    move-result-object v8

    .line 299
    instance-of v10, v8, Lcom/google/android/libraries/places/internal/zzbch;

    .line 301
    if-eqz v10, :cond_4

    .line 303
    check-cast v8, Lcom/google/android/libraries/places/internal/zzbch;

    .line 305
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 308
    move-result v5

    .line 309
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 312
    move-result v8

    .line 313
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 316
    move-result v10

    .line 317
    goto :goto_5

    .line 318
    :cond_4
    check-cast v8, Ljava/lang/String;

    .line 320
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 323
    move-result v5

    .line 324
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzA(Ljava/lang/String;)I

    .line 327
    move-result v8

    .line 328
    goto/16 :goto_4

    .line 330
    :pswitch_a
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 333
    move-result v5

    .line 334
    if-eqz v5, :cond_1b

    .line 336
    shl-int/lit8 v5, v12, 0x3

    .line 338
    invoke-static {v5, v15, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 341
    move-result v9

    .line 342
    goto/16 :goto_18

    .line 344
    :pswitch_b
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 347
    move-result v5

    .line 348
    if-eqz v5, :cond_1b

    .line 350
    shl-int/lit8 v5, v12, 0x3

    .line 352
    invoke-static {v5, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 355
    move-result v9

    .line 356
    goto/16 :goto_18

    .line 358
    :pswitch_c
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_1b

    .line 364
    shl-int/lit8 v5, v12, 0x3

    .line 366
    invoke-static {v5, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 369
    move-result v9

    .line 370
    goto/16 :goto_18

    .line 372
    :pswitch_d
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 375
    move-result v5

    .line 376
    if-eqz v5, :cond_1b

    .line 378
    shl-int/lit8 v5, v12, 0x3

    .line 380
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 383
    move-result v8

    .line 384
    int-to-long v10, v8

    .line 385
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 388
    move-result v5

    .line 389
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 392
    move-result v8

    .line 393
    goto/16 :goto_4

    .line 395
    :pswitch_e
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 398
    move-result v5

    .line 399
    if-eqz v5, :cond_1b

    .line 401
    shl-int/lit8 v5, v12, 0x3

    .line 403
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 406
    move-result-wide v10

    .line 407
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 410
    move-result v5

    .line 411
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 414
    move-result v8

    .line 415
    goto/16 :goto_4

    .line 417
    :pswitch_f
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 420
    move-result v5

    .line 421
    if-eqz v5, :cond_1b

    .line 423
    shl-int/lit8 v5, v12, 0x3

    .line 425
    invoke-static {v1, v13, v14}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 428
    move-result-wide v10

    .line 429
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 432
    move-result v5

    .line 433
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 436
    move-result v8

    .line 437
    goto/16 :goto_4

    .line 439
    :pswitch_10
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 442
    move-result v5

    .line 443
    if-eqz v5, :cond_1b

    .line 445
    shl-int/lit8 v5, v12, 0x3

    .line 447
    invoke-static {v5, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 450
    move-result v9

    .line 451
    goto/16 :goto_18

    .line 453
    :pswitch_11
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 456
    move-result v5

    .line 457
    if-eqz v5, :cond_1b

    .line 459
    shl-int/lit8 v5, v12, 0x3

    .line 461
    invoke-static {v5, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 464
    move-result v9

    .line 465
    goto/16 :goto_18

    .line 467
    :pswitch_12
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 470
    move-result-object v5

    .line 471
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzo(I)Ljava/lang/Object;

    .line 474
    move-result-object v8

    .line 475
    check-cast v5, Lcom/google/android/libraries/places/internal/zzben;

    .line 477
    check-cast v8, Lcom/google/android/libraries/places/internal/zzbem;

    .line 479
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 482
    move-result v8

    .line 483
    if-nez v8, :cond_1b

    .line 485
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzben;->entrySet()Ljava/util/Set;

    .line 488
    move-result-object v5

    .line 489
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 492
    move-result-object v5

    .line 493
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    move-result v8

    .line 497
    if-nez v8, :cond_5

    .line 499
    goto/16 :goto_18

    .line 501
    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Ljava/util/Map$Entry;

    .line 507
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 510
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 513
    const/4 v1, 0x0

    .line 514
    throw v1

    .line 515
    :pswitch_13
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 518
    move-result-object v5

    .line 519
    check-cast v5, Ljava/util/List;

    .line 521
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 524
    move-result-object v8

    .line 525
    sget v10, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 527
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 530
    move-result v10

    .line 531
    if-nez v10, :cond_6

    .line 533
    move v13, v7

    .line 534
    goto :goto_7

    .line 535
    :cond_6
    move v11, v7

    .line 536
    move v13, v11

    .line 537
    :goto_6
    if-ge v11, v10, :cond_7

    .line 539
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 542
    move-result-object v14

    .line 543
    check-cast v14, Lcom/google/android/libraries/places/internal/zzbet;

    .line 545
    invoke-static {v12, v14, v8}, Lcom/google/android/libraries/places/internal/zzbfj;->zzA(ILcom/google/android/libraries/places/internal/zzbet;Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 548
    move-result v14

    .line 549
    add-int/2addr v13, v14

    .line 550
    add-int/lit8 v11, v11, 0x1

    .line 552
    goto :goto_6

    .line 553
    :cond_7
    :goto_7
    add-int/2addr v9, v13

    .line 554
    goto/16 :goto_18

    .line 556
    :pswitch_14
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 559
    move-result-object v5

    .line 560
    check-cast v5, Ljava/util/List;

    .line 562
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzq(Ljava/util/List;)I

    .line 565
    move-result v5

    .line 566
    if-lez v5, :cond_1b

    .line 568
    shl-int/lit8 v8, v12, 0x3

    .line 570
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 573
    move-result v8

    .line 574
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 577
    move-result v10

    .line 578
    goto/16 :goto_5

    .line 580
    :pswitch_15
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 583
    move-result-object v5

    .line 584
    check-cast v5, Ljava/util/List;

    .line 586
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzu(Ljava/util/List;)I

    .line 589
    move-result v5

    .line 590
    if-lez v5, :cond_1b

    .line 592
    shl-int/lit8 v8, v12, 0x3

    .line 594
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 597
    move-result v8

    .line 598
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 601
    move-result v10

    .line 602
    goto/16 :goto_5

    .line 604
    :pswitch_16
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 607
    move-result-object v5

    .line 608
    check-cast v5, Ljava/util/List;

    .line 610
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzx(Ljava/util/List;)I

    .line 613
    move-result v5

    .line 614
    if-lez v5, :cond_1b

    .line 616
    shl-int/lit8 v8, v12, 0x3

    .line 618
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 621
    move-result v8

    .line 622
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 625
    move-result v10

    .line 626
    goto/16 :goto_5

    .line 628
    :pswitch_17
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 631
    move-result-object v5

    .line 632
    check-cast v5, Ljava/util/List;

    .line 634
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzv(Ljava/util/List;)I

    .line 637
    move-result v5

    .line 638
    if-lez v5, :cond_1b

    .line 640
    shl-int/lit8 v8, v12, 0x3

    .line 642
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 645
    move-result v8

    .line 646
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 649
    move-result v10

    .line 650
    goto/16 :goto_5

    .line 652
    :pswitch_18
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 655
    move-result-object v5

    .line 656
    check-cast v5, Ljava/util/List;

    .line 658
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzr(Ljava/util/List;)I

    .line 661
    move-result v5

    .line 662
    if-lez v5, :cond_1b

    .line 664
    shl-int/lit8 v8, v12, 0x3

    .line 666
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 669
    move-result v8

    .line 670
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 673
    move-result v10

    .line 674
    goto/16 :goto_5

    .line 676
    :pswitch_19
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 679
    move-result-object v5

    .line 680
    check-cast v5, Ljava/util/List;

    .line 682
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzt(Ljava/util/List;)I

    .line 685
    move-result v5

    .line 686
    if-lez v5, :cond_1b

    .line 688
    shl-int/lit8 v8, v12, 0x3

    .line 690
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 693
    move-result v8

    .line 694
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 697
    move-result v10

    .line 698
    goto/16 :goto_5

    .line 700
    :pswitch_1a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 703
    move-result-object v5

    .line 704
    check-cast v5, Ljava/util/List;

    .line 706
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 708
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 711
    move-result v5

    .line 712
    if-lez v5, :cond_1b

    .line 714
    shl-int/lit8 v8, v12, 0x3

    .line 716
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 719
    move-result v8

    .line 720
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 723
    move-result v10

    .line 724
    goto/16 :goto_5

    .line 726
    :pswitch_1b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 729
    move-result-object v5

    .line 730
    check-cast v5, Ljava/util/List;

    .line 732
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzv(Ljava/util/List;)I

    .line 735
    move-result v5

    .line 736
    if-lez v5, :cond_1b

    .line 738
    shl-int/lit8 v8, v12, 0x3

    .line 740
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 743
    move-result v8

    .line 744
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 747
    move-result v10

    .line 748
    goto/16 :goto_5

    .line 750
    :pswitch_1c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 753
    move-result-object v5

    .line 754
    check-cast v5, Ljava/util/List;

    .line 756
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzx(Ljava/util/List;)I

    .line 759
    move-result v5

    .line 760
    if-lez v5, :cond_1b

    .line 762
    shl-int/lit8 v8, v12, 0x3

    .line 764
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 767
    move-result v8

    .line 768
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 771
    move-result v10

    .line 772
    goto/16 :goto_5

    .line 774
    :pswitch_1d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 777
    move-result-object v5

    .line 778
    check-cast v5, Ljava/util/List;

    .line 780
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzs(Ljava/util/List;)I

    .line 783
    move-result v5

    .line 784
    if-lez v5, :cond_1b

    .line 786
    shl-int/lit8 v8, v12, 0x3

    .line 788
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 791
    move-result v8

    .line 792
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 795
    move-result v10

    .line 796
    goto/16 :goto_5

    .line 798
    :pswitch_1e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 801
    move-result-object v5

    .line 802
    check-cast v5, Ljava/util/List;

    .line 804
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzp(Ljava/util/List;)I

    .line 807
    move-result v5

    .line 808
    if-lez v5, :cond_1b

    .line 810
    shl-int/lit8 v8, v12, 0x3

    .line 812
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 815
    move-result v8

    .line 816
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 819
    move-result v10

    .line 820
    goto/16 :goto_5

    .line 822
    :pswitch_1f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 825
    move-result-object v5

    .line 826
    check-cast v5, Ljava/util/List;

    .line 828
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzo(Ljava/util/List;)I

    .line 831
    move-result v5

    .line 832
    if-lez v5, :cond_1b

    .line 834
    shl-int/lit8 v8, v12, 0x3

    .line 836
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 839
    move-result v8

    .line 840
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 843
    move-result v10

    .line 844
    goto/16 :goto_5

    .line 846
    :pswitch_20
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 849
    move-result-object v5

    .line 850
    check-cast v5, Ljava/util/List;

    .line 852
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzv(Ljava/util/List;)I

    .line 855
    move-result v5

    .line 856
    if-lez v5, :cond_1b

    .line 858
    shl-int/lit8 v8, v12, 0x3

    .line 860
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 863
    move-result v8

    .line 864
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 867
    move-result v10

    .line 868
    goto/16 :goto_5

    .line 870
    :pswitch_21
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 873
    move-result-object v5

    .line 874
    check-cast v5, Ljava/util/List;

    .line 876
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzx(Ljava/util/List;)I

    .line 879
    move-result v5

    .line 880
    if-lez v5, :cond_1b

    .line 882
    shl-int/lit8 v8, v12, 0x3

    .line 884
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 887
    move-result v8

    .line 888
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 891
    move-result v10

    .line 892
    goto/16 :goto_5

    .line 894
    :pswitch_22
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 897
    move-result-object v5

    .line 898
    check-cast v5, Ljava/util/List;

    .line 900
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 902
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 905
    move-result v8

    .line 906
    if-nez v8, :cond_8

    .line 908
    :goto_8
    move v10, v7

    .line 909
    goto :goto_a

    .line 910
    :cond_8
    shl-int/lit8 v10, v12, 0x3

    .line 912
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzq(Ljava/util/List;)I

    .line 915
    move-result v5

    .line 916
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 919
    move-result v10

    .line 920
    :goto_9
    mul-int/2addr v10, v8

    .line 921
    add-int/2addr v10, v5

    .line 922
    :cond_9
    :goto_a
    add-int/2addr v9, v10

    .line 923
    goto/16 :goto_18

    .line 925
    :pswitch_23
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 928
    move-result-object v5

    .line 929
    check-cast v5, Ljava/util/List;

    .line 931
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 933
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 936
    move-result v8

    .line 937
    if-nez v8, :cond_a

    .line 939
    goto :goto_8

    .line 940
    :cond_a
    shl-int/lit8 v10, v12, 0x3

    .line 942
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzu(Ljava/util/List;)I

    .line 945
    move-result v5

    .line 946
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 949
    move-result v10

    .line 950
    goto :goto_9

    .line 951
    :pswitch_24
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 954
    move-result-object v5

    .line 955
    check-cast v5, Ljava/util/List;

    .line 957
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzy(ILjava/util/List;Z)I

    .line 960
    move-result v5

    .line 961
    goto/16 :goto_3

    .line 963
    :pswitch_25
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 966
    move-result-object v5

    .line 967
    check-cast v5, Ljava/util/List;

    .line 969
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzw(ILjava/util/List;Z)I

    .line 972
    move-result v5

    .line 973
    goto/16 :goto_3

    .line 975
    :pswitch_26
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 978
    move-result-object v5

    .line 979
    check-cast v5, Ljava/util/List;

    .line 981
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 983
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 986
    move-result v8

    .line 987
    if-nez v8, :cond_b

    .line 989
    goto :goto_8

    .line 990
    :cond_b
    shl-int/lit8 v10, v12, 0x3

    .line 992
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzr(Ljava/util/List;)I

    .line 995
    move-result v5

    .line 996
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 999
    move-result v10

    .line 1000
    goto :goto_9

    .line 1001
    :pswitch_27
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1004
    move-result-object v5

    .line 1005
    check-cast v5, Ljava/util/List;

    .line 1007
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1009
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1012
    move-result v8

    .line 1013
    if-nez v8, :cond_c

    .line 1015
    goto :goto_8

    .line 1016
    :cond_c
    shl-int/lit8 v10, v12, 0x3

    .line 1018
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzt(Ljava/util/List;)I

    .line 1021
    move-result v5

    .line 1022
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1025
    move-result v10

    .line 1026
    goto :goto_9

    .line 1027
    :pswitch_28
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1030
    move-result-object v5

    .line 1031
    check-cast v5, Ljava/util/List;

    .line 1033
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1035
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1038
    move-result v8

    .line 1039
    if-nez v8, :cond_d

    .line 1041
    goto/16 :goto_8

    .line 1043
    :cond_d
    shl-int/lit8 v10, v12, 0x3

    .line 1045
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1048
    move-result v10

    .line 1049
    mul-int/2addr v10, v8

    .line 1050
    move v8, v7

    .line 1051
    :goto_b
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1054
    move-result v11

    .line 1055
    if-ge v8, v11, :cond_9

    .line 1057
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1060
    move-result-object v11

    .line 1061
    check-cast v11, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1063
    invoke-virtual {v11}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 1066
    move-result v11

    .line 1067
    invoke-static {v11, v11, v10}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1070
    move-result v10

    .line 1071
    add-int/lit8 v8, v8, 0x1

    .line 1073
    goto :goto_b

    .line 1074
    :pswitch_29
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1077
    move-result-object v5

    .line 1078
    check-cast v5, Ljava/util/List;

    .line 1080
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 1083
    move-result-object v8

    .line 1084
    sget v10, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1086
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1089
    move-result v10

    .line 1090
    if-nez v10, :cond_e

    .line 1092
    move v11, v7

    .line 1093
    goto :goto_e

    .line 1094
    :cond_e
    shl-int/lit8 v11, v12, 0x3

    .line 1096
    invoke-static {v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1099
    move-result v11

    .line 1100
    mul-int/2addr v11, v10

    .line 1101
    move v12, v7

    .line 1102
    :goto_c
    if-ge v12, v10, :cond_10

    .line 1104
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1107
    move-result-object v13

    .line 1108
    instance-of v14, v13, Lcom/google/android/libraries/places/internal/zzbee;

    .line 1110
    if-eqz v14, :cond_f

    .line 1112
    check-cast v13, Lcom/google/android/libraries/places/internal/zzbee;

    .line 1114
    invoke-virtual {v13}, Lcom/google/android/libraries/places/internal/zzbee;->zzb()I

    .line 1117
    move-result v13

    .line 1118
    invoke-static {v13, v13, v11}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1121
    move-result v11

    .line 1122
    goto :goto_d

    .line 1123
    :cond_f
    check-cast v13, Lcom/google/android/libraries/places/internal/zzbbu;

    .line 1125
    invoke-virtual {v13, v8}, Lcom/google/android/libraries/places/internal/zzbbu;->zzbl(Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 1128
    move-result v13

    .line 1129
    invoke-static {v13, v13, v11}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1132
    move-result v11

    .line 1133
    :goto_d
    add-int/lit8 v12, v12, 0x1

    .line 1135
    goto :goto_c

    .line 1136
    :cond_10
    :goto_e
    add-int/2addr v9, v11

    .line 1137
    goto/16 :goto_18

    .line 1139
    :pswitch_2a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1142
    move-result-object v5

    .line 1143
    check-cast v5, Ljava/util/List;

    .line 1145
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1147
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1150
    move-result v8

    .line 1151
    if-nez v8, :cond_11

    .line 1153
    goto/16 :goto_8

    .line 1155
    :cond_11
    shl-int/lit8 v10, v12, 0x3

    .line 1157
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1160
    move-result v10

    .line 1161
    mul-int/2addr v10, v8

    .line 1162
    instance-of v11, v5, Lcom/google/android/libraries/places/internal/zzbef;

    .line 1164
    if-eqz v11, :cond_13

    .line 1166
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbef;

    .line 1168
    move v11, v7

    .line 1169
    :goto_f
    if-ge v11, v8, :cond_9

    .line 1171
    invoke-interface {v5}, Lcom/google/android/libraries/places/internal/zzbef;->zzc()Ljava/lang/Object;

    .line 1174
    move-result-object v12

    .line 1175
    instance-of v13, v12, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1177
    if-eqz v13, :cond_12

    .line 1179
    check-cast v12, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1181
    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 1184
    move-result v12

    .line 1185
    invoke-static {v12, v12, v10}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1188
    move-result v10

    .line 1189
    goto :goto_10

    .line 1190
    :cond_12
    check-cast v12, Ljava/lang/String;

    .line 1192
    invoke-static {v12}, Lcom/google/android/libraries/places/internal/zzbcq;->zzA(Ljava/lang/String;)I

    .line 1195
    move-result v12

    .line 1196
    add-int/2addr v12, v10

    .line 1197
    move v10, v12

    .line 1198
    :goto_10
    add-int/lit8 v11, v11, 0x1

    .line 1200
    goto :goto_f

    .line 1201
    :cond_13
    move v11, v7

    .line 1202
    :goto_11
    if-ge v11, v8, :cond_9

    .line 1204
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1207
    move-result-object v12

    .line 1208
    instance-of v13, v12, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1210
    if-eqz v13, :cond_14

    .line 1212
    check-cast v12, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1214
    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 1217
    move-result v12

    .line 1218
    invoke-static {v12, v12, v10}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1221
    move-result v10

    .line 1222
    goto :goto_12

    .line 1223
    :cond_14
    check-cast v12, Ljava/lang/String;

    .line 1225
    invoke-static {v12}, Lcom/google/android/libraries/places/internal/zzbcq;->zzA(Ljava/lang/String;)I

    .line 1228
    move-result v12

    .line 1229
    add-int/2addr v12, v10

    .line 1230
    move v10, v12

    .line 1231
    :goto_12
    add-int/lit8 v11, v11, 0x1

    .line 1233
    goto :goto_11

    .line 1234
    :pswitch_2b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1237
    move-result-object v5

    .line 1238
    check-cast v5, Ljava/util/List;

    .line 1240
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1242
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1245
    move-result v5

    .line 1246
    if-nez v5, :cond_15

    .line 1248
    :goto_13
    move v8, v7

    .line 1249
    goto :goto_14

    .line 1250
    :cond_15
    shl-int/lit8 v8, v12, 0x3

    .line 1252
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1255
    move-result v8

    .line 1256
    add-int/2addr v8, v15

    .line 1257
    mul-int/2addr v8, v5

    .line 1258
    :goto_14
    add-int/2addr v9, v8

    .line 1259
    goto/16 :goto_18

    .line 1261
    :pswitch_2c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1264
    move-result-object v5

    .line 1265
    check-cast v5, Ljava/util/List;

    .line 1267
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzw(ILjava/util/List;Z)I

    .line 1270
    move-result v5

    .line 1271
    goto/16 :goto_3

    .line 1273
    :pswitch_2d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1276
    move-result-object v5

    .line 1277
    check-cast v5, Ljava/util/List;

    .line 1279
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzy(ILjava/util/List;Z)I

    .line 1282
    move-result v5

    .line 1283
    goto/16 :goto_3

    .line 1285
    :pswitch_2e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1288
    move-result-object v5

    .line 1289
    check-cast v5, Ljava/util/List;

    .line 1291
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1293
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1296
    move-result v8

    .line 1297
    if-nez v8, :cond_16

    .line 1299
    goto/16 :goto_8

    .line 1301
    :cond_16
    shl-int/lit8 v10, v12, 0x3

    .line 1303
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzs(Ljava/util/List;)I

    .line 1306
    move-result v5

    .line 1307
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1310
    move-result v10

    .line 1311
    goto/16 :goto_9

    .line 1313
    :pswitch_2f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1316
    move-result-object v5

    .line 1317
    check-cast v5, Ljava/util/List;

    .line 1319
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1321
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1324
    move-result v8

    .line 1325
    if-nez v8, :cond_17

    .line 1327
    goto/16 :goto_8

    .line 1329
    :cond_17
    shl-int/lit8 v10, v12, 0x3

    .line 1331
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzp(Ljava/util/List;)I

    .line 1334
    move-result v5

    .line 1335
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1338
    move-result v10

    .line 1339
    goto/16 :goto_9

    .line 1341
    :pswitch_30
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1344
    move-result-object v5

    .line 1345
    check-cast v5, Ljava/util/List;

    .line 1347
    sget v8, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 1349
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1352
    move-result v8

    .line 1353
    if-nez v8, :cond_18

    .line 1355
    goto :goto_13

    .line 1356
    :cond_18
    shl-int/lit8 v8, v12, 0x3

    .line 1358
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzo(Ljava/util/List;)I

    .line 1361
    move-result v10

    .line 1362
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1365
    move-result v5

    .line 1366
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1369
    move-result v8

    .line 1370
    mul-int/2addr v8, v5

    .line 1371
    add-int/2addr v8, v10

    .line 1372
    goto :goto_14

    .line 1373
    :pswitch_31
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1376
    move-result-object v5

    .line 1377
    check-cast v5, Ljava/util/List;

    .line 1379
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzw(ILjava/util/List;Z)I

    .line 1382
    move-result v5

    .line 1383
    goto/16 :goto_3

    .line 1385
    :pswitch_32
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1388
    move-result-object v5

    .line 1389
    check-cast v5, Ljava/util/List;

    .line 1391
    invoke-static {v12, v5, v7}, Lcom/google/android/libraries/places/internal/zzbfj;->zzy(ILjava/util/List;Z)I

    .line 1394
    move-result v5

    .line 1395
    goto/16 :goto_3

    .line 1397
    :pswitch_33
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1400
    move-result v5

    .line 1401
    if-eqz v5, :cond_1b

    .line 1403
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1406
    move-result-object v5

    .line 1407
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbet;

    .line 1409
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 1412
    move-result-object v8

    .line 1413
    invoke-static {v12, v5, v8}, Lcom/google/android/libraries/places/internal/zzbfj;->zzA(ILcom/google/android/libraries/places/internal/zzbet;Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 1416
    move-result v5

    .line 1417
    goto/16 :goto_3

    .line 1419
    :pswitch_34
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1422
    move-result v5

    .line 1423
    if-eqz v5, :cond_19

    .line 1425
    shl-int/lit8 v0, v12, 0x3

    .line 1427
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1430
    move-result-wide v10

    .line 1431
    add-long v12, v10, v10

    .line 1433
    shr-long v10, v10, v16

    .line 1435
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1438
    move-result v0

    .line 1439
    xor-long/2addr v10, v12

    .line 1440
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 1443
    move-result v5

    .line 1444
    :goto_15
    add-int/2addr v5, v0

    .line 1445
    add-int/2addr v9, v5

    .line 1446
    :cond_19
    :goto_16
    move-object/from16 v0, p0

    .line 1448
    goto/16 :goto_18

    .line 1450
    :pswitch_35
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1453
    move-result v5

    .line 1454
    if-eqz v5, :cond_19

    .line 1456
    shl-int/lit8 v0, v12, 0x3

    .line 1458
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1461
    move-result v5

    .line 1462
    add-int v8, v5, v5

    .line 1464
    shr-int/lit8 v5, v5, 0x1f

    .line 1466
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1469
    move-result v0

    .line 1470
    xor-int/2addr v5, v8

    .line 1471
    invoke-static {v5, v0, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1474
    move-result v9

    .line 1475
    goto :goto_16

    .line 1476
    :pswitch_36
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1479
    move-result v5

    .line 1480
    if-eqz v5, :cond_19

    .line 1482
    shl-int/lit8 v0, v12, 0x3

    .line 1484
    invoke-static {v0, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1487
    move-result v9

    .line 1488
    goto :goto_16

    .line 1489
    :pswitch_37
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1492
    move-result v5

    .line 1493
    if-eqz v5, :cond_19

    .line 1495
    shl-int/lit8 v0, v12, 0x3

    .line 1497
    invoke-static {v0, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1500
    move-result v9

    .line 1501
    goto :goto_16

    .line 1502
    :pswitch_38
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1505
    move-result v5

    .line 1506
    if-eqz v5, :cond_19

    .line 1508
    shl-int/lit8 v0, v12, 0x3

    .line 1510
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1513
    move-result v5

    .line 1514
    int-to-long v10, v5

    .line 1515
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1518
    move-result v0

    .line 1519
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 1522
    move-result v5

    .line 1523
    goto :goto_15

    .line 1524
    :pswitch_39
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1527
    move-result v5

    .line 1528
    if-eqz v5, :cond_19

    .line 1530
    shl-int/lit8 v0, v12, 0x3

    .line 1532
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1535
    move-result v5

    .line 1536
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1539
    move-result v0

    .line 1540
    invoke-static {v5, v0, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1543
    move-result v9

    .line 1544
    goto :goto_16

    .line 1545
    :pswitch_3a
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1548
    move-result v5

    .line 1549
    if-eqz v5, :cond_19

    .line 1551
    shl-int/lit8 v0, v12, 0x3

    .line 1553
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1556
    move-result-object v5

    .line 1557
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1559
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1562
    move-result v0

    .line 1563
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 1566
    move-result v5

    .line 1567
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1570
    move-result v8

    .line 1571
    :goto_17
    add-int/2addr v8, v5

    .line 1572
    add-int/2addr v8, v0

    .line 1573
    add-int/2addr v9, v8

    .line 1574
    goto/16 :goto_16

    .line 1576
    :pswitch_3b
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1579
    move-result v5

    .line 1580
    if-eqz v5, :cond_1b

    .line 1582
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1585
    move-result-object v5

    .line 1586
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 1589
    move-result-object v8

    .line 1590
    invoke-static {v12, v5, v8}, Lcom/google/android/libraries/places/internal/zzbfj;->zzz(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)I

    .line 1593
    move-result v5

    .line 1594
    goto/16 :goto_3

    .line 1596
    :pswitch_3c
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1599
    move-result v5

    .line 1600
    if-eqz v5, :cond_19

    .line 1602
    shl-int/lit8 v0, v12, 0x3

    .line 1604
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1607
    move-result-object v5

    .line 1608
    instance-of v8, v5, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1610
    if-eqz v8, :cond_1a

    .line 1612
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1614
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1617
    move-result v0

    .line 1618
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbch;->zzc()I

    .line 1621
    move-result v5

    .line 1622
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1625
    move-result v8

    .line 1626
    goto :goto_17

    .line 1627
    :cond_1a
    check-cast v5, Ljava/lang/String;

    .line 1629
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1632
    move-result v0

    .line 1633
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbcq;->zzA(Ljava/lang/String;)I

    .line 1636
    move-result v5

    .line 1637
    goto/16 :goto_15

    .line 1639
    :pswitch_3d
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1642
    move-result v5

    .line 1643
    if-eqz v5, :cond_19

    .line 1645
    shl-int/lit8 v0, v12, 0x3

    .line 1647
    invoke-static {v0, v15, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1650
    move-result v9

    .line 1651
    goto/16 :goto_16

    .line 1653
    :pswitch_3e
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1656
    move-result v5

    .line 1657
    if-eqz v5, :cond_19

    .line 1659
    shl-int/lit8 v0, v12, 0x3

    .line 1661
    invoke-static {v0, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1664
    move-result v9

    .line 1665
    goto/16 :goto_16

    .line 1667
    :pswitch_3f
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1670
    move-result v5

    .line 1671
    if-eqz v5, :cond_19

    .line 1673
    shl-int/lit8 v0, v12, 0x3

    .line 1675
    invoke-static {v0, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1678
    move-result v9

    .line 1679
    goto/16 :goto_16

    .line 1681
    :pswitch_40
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1684
    move-result v5

    .line 1685
    if-eqz v5, :cond_19

    .line 1687
    shl-int/lit8 v0, v12, 0x3

    .line 1689
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1692
    move-result v5

    .line 1693
    int-to-long v10, v5

    .line 1694
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1697
    move-result v0

    .line 1698
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 1701
    move-result v5

    .line 1702
    goto/16 :goto_15

    .line 1704
    :pswitch_41
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1707
    move-result v5

    .line 1708
    if-eqz v5, :cond_19

    .line 1710
    shl-int/lit8 v0, v12, 0x3

    .line 1712
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1715
    move-result-wide v10

    .line 1716
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1719
    move-result v0

    .line 1720
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 1723
    move-result v5

    .line 1724
    goto/16 :goto_15

    .line 1726
    :pswitch_42
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1729
    move-result v5

    .line 1730
    if-eqz v5, :cond_19

    .line 1732
    shl-int/lit8 v0, v12, 0x3

    .line 1734
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1737
    move-result-wide v10

    .line 1738
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbcq;->zzy(I)I

    .line 1741
    move-result v0

    .line 1742
    invoke-static {v10, v11}, Lcom/google/android/libraries/places/internal/zzbcq;->zzz(J)I

    .line 1745
    move-result v5

    .line 1746
    goto/16 :goto_15

    .line 1748
    :pswitch_43
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1751
    move-result v5

    .line 1752
    if-eqz v5, :cond_19

    .line 1754
    shl-int/lit8 v0, v12, 0x3

    .line 1756
    invoke-static {v0, v8, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1759
    move-result v9

    .line 1760
    goto/16 :goto_16

    .line 1762
    :pswitch_44
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1765
    move-result v5

    .line 1766
    if-eqz v5, :cond_1b

    .line 1768
    shl-int/lit8 v1, v12, 0x3

    .line 1770
    invoke-static {v1, v10, v9}, Lcom/google/android/libraries/places/internal/a;->a(III)I

    .line 1773
    move-result v9

    .line 1774
    :cond_1b
    :goto_18
    add-int/lit8 v2, v2, 0x3

    .line 1776
    move-object/from16 v1, p1

    .line 1778
    const v8, 0xfffff

    .line 1781
    goto/16 :goto_0

    .line 1783
    :cond_1c
    move-object/from16 v1, p1

    .line 1785
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 1787
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbdm;->zzc:Lcom/google/android/libraries/places/internal/zzbfv;

    .line 1789
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbfv;->zzi()I

    .line 1792
    move-result v1

    .line 1793
    add-int/2addr v1, v9

    .line 1794
    iget-boolean v2, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 1796
    if-eqz v2, :cond_1f

    .line 1798
    move-object/from16 v2, p1

    .line 1800
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 1802
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 1804
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdc;->zza:Lcom/google/android/libraries/places/internal/zzbfo;

    .line 1806
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbfo;->zzc()I

    .line 1809
    move-result v3

    .line 1810
    move v4, v7

    .line 1811
    :goto_19
    if-ge v7, v3, :cond_1d

    .line 1813
    invoke-virtual {v2, v7}, Lcom/google/android/libraries/places/internal/zzbfo;->zzd(I)Ljava/util/Map$Entry;

    .line 1816
    move-result-object v5

    .line 1817
    move-object v6, v5

    .line 1818
    check-cast v6, Lcom/google/android/libraries/places/internal/zzbfl;

    .line 1820
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzbfl;->zza()Ljava/lang/Comparable;

    .line 1823
    move-result-object v6

    .line 1824
    check-cast v6, Lcom/google/android/libraries/places/internal/zzbdb;

    .line 1826
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1829
    move-result-object v5

    .line 1830
    invoke-static {v6, v5}, Lcom/google/android/libraries/places/internal/zzbdc;->zzj(Lcom/google/android/libraries/places/internal/zzbdb;Ljava/lang/Object;)I

    .line 1833
    move-result v5

    .line 1834
    add-int/2addr v4, v5

    .line 1835
    add-int/lit8 v7, v7, 0x1

    .line 1837
    goto :goto_19

    .line 1838
    :cond_1d
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbfo;->zze()Ljava/lang/Iterable;

    .line 1841
    move-result-object v2

    .line 1842
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1845
    move-result-object v2

    .line 1846
    :goto_1a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1849
    move-result v3

    .line 1850
    if-eqz v3, :cond_1e

    .line 1852
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1855
    move-result-object v3

    .line 1856
    check-cast v3, Ljava/util/Map$Entry;

    .line 1858
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1861
    move-result-object v5

    .line 1862
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbdb;

    .line 1864
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1867
    move-result-object v3

    .line 1868
    invoke-static {v5, v3}, Lcom/google/android/libraries/places/internal/zzbdc;->zzj(Lcom/google/android/libraries/places/internal/zzbdb;Ljava/lang/Object;)I

    .line 1871
    move-result v3

    .line 1872
    add-int/2addr v4, v3

    .line 1873
    goto :goto_1a

    .line 1874
    :cond_1e
    add-int/2addr v1, v4

    .line 1875
    :cond_1f
    return v1

    .line 80
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzf(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbgh;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v6, p2

    .line 7
    iget-boolean v2, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 9
    if-eqz v2, :cond_0

    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 14
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 16
    iget-object v3, v2, Lcom/google/android/libraries/places/internal/zzbdc;->zza:Lcom/google/android/libraries/places/internal/zzbfo;

    .line 18
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_0

    .line 24
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbdc;->zzd()Ljava/util/Iterator;

    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/util/Map$Entry;

    .line 34
    move-object v8, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    :goto_0
    iget-object v9, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 40
    sget-object v10, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 42
    const v11, 0xfffff

    .line 45
    move v4, v11

    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    :goto_1
    array-length v13, v9

    .line 49
    if-ge v2, v13, :cond_b

    .line 51
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 54
    move-result v13

    .line 55
    invoke-static {v13}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 58
    move-result v14

    .line 59
    aget v15, v9, v2

    .line 61
    const/16 v16, 0x0

    .line 63
    const/16 v7, 0x11

    .line 65
    if-gt v14, v7, :cond_3

    .line 67
    add-int/lit8 v7, v2, 0x2

    .line 69
    aget v7, v9, v7

    .line 71
    const/16 v17, 0x1

    .line 73
    and-int v12, v7, v11

    .line 75
    if-eq v12, v4, :cond_2

    .line 77
    if-ne v12, v11, :cond_1

    .line 79
    const/4 v5, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    int-to-long v4, v12

    .line 82
    invoke-virtual {v10, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 85
    move-result v4

    .line 86
    move v5, v4

    .line 87
    :goto_2
    move v4, v12

    .line 88
    :cond_2
    ushr-int/lit8 v7, v7, 0x14

    .line 90
    shl-int v7, v17, v7

    .line 92
    move/from16 v19, v7

    .line 94
    move-object v7, v3

    .line 95
    move v3, v4

    .line 96
    move v4, v5

    .line 97
    move/from16 v5, v19

    .line 99
    goto :goto_3

    .line 100
    :cond_3
    const/16 v17, 0x1

    .line 102
    move-object v7, v3

    .line 103
    move v3, v4

    .line 104
    move v4, v5

    .line 105
    const/4 v5, 0x0

    .line 106
    :goto_3
    if-eqz v7, :cond_5

    .line 108
    iget-object v12, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    .line 110
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 113
    move-result-object v18

    .line 114
    check-cast v18, Lcom/google/android/libraries/places/internal/zzbdk;

    .line 116
    move/from16 v18, v11

    .line 118
    const v11, 0x1f4aed94

    .line 121
    if-lt v15, v11, :cond_6

    .line 123
    invoke-virtual {v12, v6, v7}, Lcom/google/android/libraries/places/internal/zzbcy;->zzc(Lcom/google/android/libraries/places/internal/zzbgh;Ljava/util/Map$Entry;)V

    .line 126
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    move-result v7

    .line 130
    if-eqz v7, :cond_4

    .line 132
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    move-result-object v7

    .line 136
    check-cast v7, Ljava/util/Map$Entry;

    .line 138
    :goto_4
    move/from16 v11, v18

    .line 140
    goto :goto_3

    .line 141
    :cond_4
    move-object/from16 v7, v16

    .line 143
    goto :goto_4

    .line 144
    :cond_5
    move/from16 v18, v11

    .line 146
    :cond_6
    and-int v11, v13, v18

    .line 148
    int-to-long v11, v11

    .line 149
    packed-switch v14, :pswitch_data_0

    .line 152
    :cond_7
    :goto_5
    const/4 v13, 0x0

    .line 153
    goto/16 :goto_9

    .line 155
    :pswitch_0
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 158
    move-result v5

    .line 159
    if-eqz v5, :cond_7

    .line 161
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 164
    move-result-object v5

    .line 165
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 168
    move-result-object v11

    .line 169
    invoke-interface {v6, v15, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzs(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 172
    goto :goto_5

    .line 173
    :pswitch_1
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 176
    move-result v5

    .line 177
    if-eqz v5, :cond_7

    .line 179
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 182
    move-result-wide v11

    .line 183
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzq(IJ)V

    .line 186
    goto :goto_5

    .line 187
    :pswitch_2
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 190
    move-result v5

    .line 191
    if-eqz v5, :cond_7

    .line 193
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 196
    move-result v5

    .line 197
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzp(II)V

    .line 200
    goto :goto_5

    .line 201
    :pswitch_3
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 204
    move-result v5

    .line 205
    if-eqz v5, :cond_7

    .line 207
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 210
    move-result-wide v11

    .line 211
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzd(IJ)V

    .line 214
    goto :goto_5

    .line 215
    :pswitch_4
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 218
    move-result v5

    .line 219
    if-eqz v5, :cond_7

    .line 221
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 224
    move-result v5

    .line 225
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzb(II)V

    .line 228
    goto :goto_5

    .line 229
    :pswitch_5
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 232
    move-result v5

    .line 233
    if-eqz v5, :cond_7

    .line 235
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 238
    move-result v5

    .line 239
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzg(II)V

    .line 242
    goto :goto_5

    .line 243
    :pswitch_6
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_7

    .line 249
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 252
    move-result v5

    .line 253
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzo(II)V

    .line 256
    goto :goto_5

    .line 257
    :pswitch_7
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 260
    move-result v5

    .line 261
    if-eqz v5, :cond_7

    .line 263
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 266
    move-result-object v5

    .line 267
    check-cast v5, Lcom/google/android/libraries/places/internal/zzbch;

    .line 269
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzn(ILcom/google/android/libraries/places/internal/zzbch;)V

    .line 272
    goto :goto_5

    .line 273
    :pswitch_8
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_7

    .line 279
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 282
    move-result-object v5

    .line 283
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 286
    move-result-object v11

    .line 287
    invoke-interface {v6, v15, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzr(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 290
    goto/16 :goto_5

    .line 292
    :pswitch_9
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 295
    move-result v5

    .line 296
    if-eqz v5, :cond_7

    .line 298
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 301
    move-result-object v5

    .line 302
    invoke-static {v15, v5, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzO(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbgh;)V

    .line 305
    goto/16 :goto_5

    .line 307
    :pswitch_a
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_7

    .line 313
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzH(Ljava/lang/Object;J)Z

    .line 316
    move-result v5

    .line 317
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzl(IZ)V

    .line 320
    goto/16 :goto_5

    .line 322
    :pswitch_b
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 325
    move-result v5

    .line 326
    if-eqz v5, :cond_7

    .line 328
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 331
    move-result v5

    .line 332
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzk(II)V

    .line 335
    goto/16 :goto_5

    .line 337
    :pswitch_c
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_7

    .line 343
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 346
    move-result-wide v11

    .line 347
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzj(IJ)V

    .line 350
    goto/16 :goto_5

    .line 352
    :pswitch_d
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 355
    move-result v5

    .line 356
    if-eqz v5, :cond_7

    .line 358
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzF(Ljava/lang/Object;J)I

    .line 361
    move-result v5

    .line 362
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zzi(II)V

    .line 365
    goto/16 :goto_5

    .line 367
    :pswitch_e
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 370
    move-result v5

    .line 371
    if-eqz v5, :cond_7

    .line 373
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 376
    move-result-wide v11

    .line 377
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzh(IJ)V

    .line 380
    goto/16 :goto_5

    .line 382
    :pswitch_f
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 385
    move-result v5

    .line 386
    if-eqz v5, :cond_7

    .line 388
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzG(Ljava/lang/Object;J)J

    .line 391
    move-result-wide v11

    .line 392
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzc(IJ)V

    .line 395
    goto/16 :goto_5

    .line 397
    :pswitch_10
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 400
    move-result v5

    .line 401
    if-eqz v5, :cond_7

    .line 403
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzE(Ljava/lang/Object;J)F

    .line 406
    move-result v5

    .line 407
    invoke-interface {v6, v15, v5}, Lcom/google/android/libraries/places/internal/zzbgh;->zze(IF)V

    .line 410
    goto/16 :goto_5

    .line 412
    :pswitch_11
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 415
    move-result v5

    .line 416
    if-eqz v5, :cond_7

    .line 418
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbew;->zzD(Ljava/lang/Object;J)D

    .line 421
    move-result-wide v11

    .line 422
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzf(ID)V

    .line 425
    goto/16 :goto_5

    .line 427
    :pswitch_12
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 430
    move-result-object v5

    .line 431
    if-nez v5, :cond_8

    .line 433
    goto/16 :goto_5

    .line 435
    :cond_8
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzo(I)Ljava/lang/Object;

    .line 438
    move-result-object v1

    .line 439
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbem;

    .line 441
    throw v16

    .line 442
    :pswitch_13
    aget v5, v9, v2

    .line 444
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 447
    move-result-object v11

    .line 448
    check-cast v11, Ljava/util/List;

    .line 450
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 453
    move-result-object v12

    .line 454
    sget v13, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 456
    if-eqz v11, :cond_7

    .line 458
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 461
    move-result v13

    .line 462
    if-nez v13, :cond_7

    .line 464
    const/4 v13, 0x0

    .line 465
    :goto_6
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 468
    move-result v14

    .line 469
    if-ge v13, v14, :cond_7

    .line 471
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 474
    move-result-object v14

    .line 475
    move-object v15, v6

    .line 476
    check-cast v15, Lcom/google/android/libraries/places/internal/zzbcr;

    .line 478
    invoke-virtual {v15, v5, v14, v12}, Lcom/google/android/libraries/places/internal/zzbcr;->zzs(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 481
    add-int/lit8 v13, v13, 0x1

    .line 483
    goto :goto_6

    .line 484
    :pswitch_14
    aget v5, v9, v2

    .line 486
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 489
    move-result-object v11

    .line 490
    check-cast v11, Ljava/util/List;

    .line 492
    move/from16 v13, v17

    .line 494
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zze(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 497
    goto/16 :goto_5

    .line 499
    :pswitch_15
    move/from16 v13, v17

    .line 501
    aget v5, v9, v2

    .line 503
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 506
    move-result-object v11

    .line 507
    check-cast v11, Ljava/util/List;

    .line 509
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzj(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 512
    goto/16 :goto_5

    .line 514
    :pswitch_16
    move/from16 v13, v17

    .line 516
    aget v5, v9, v2

    .line 518
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 521
    move-result-object v11

    .line 522
    check-cast v11, Ljava/util/List;

    .line 524
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzg(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 527
    goto/16 :goto_5

    .line 529
    :pswitch_17
    move/from16 v13, v17

    .line 531
    aget v5, v9, v2

    .line 533
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 536
    move-result-object v11

    .line 537
    check-cast v11, Ljava/util/List;

    .line 539
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzl(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 542
    goto/16 :goto_5

    .line 544
    :pswitch_18
    move/from16 v13, v17

    .line 546
    aget v5, v9, v2

    .line 548
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 551
    move-result-object v11

    .line 552
    check-cast v11, Ljava/util/List;

    .line 554
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzm(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 557
    goto/16 :goto_5

    .line 559
    :pswitch_19
    move/from16 v13, v17

    .line 561
    aget v5, v9, v2

    .line 563
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 566
    move-result-object v11

    .line 567
    check-cast v11, Ljava/util/List;

    .line 569
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzi(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 572
    goto/16 :goto_5

    .line 574
    :pswitch_1a
    move/from16 v13, v17

    .line 576
    aget v5, v9, v2

    .line 578
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 581
    move-result-object v11

    .line 582
    check-cast v11, Ljava/util/List;

    .line 584
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzn(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 587
    goto/16 :goto_5

    .line 589
    :pswitch_1b
    move/from16 v13, v17

    .line 591
    aget v5, v9, v2

    .line 593
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 596
    move-result-object v11

    .line 597
    check-cast v11, Ljava/util/List;

    .line 599
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzk(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 602
    goto/16 :goto_5

    .line 604
    :pswitch_1c
    move/from16 v13, v17

    .line 606
    aget v5, v9, v2

    .line 608
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 611
    move-result-object v11

    .line 612
    check-cast v11, Ljava/util/List;

    .line 614
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzf(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 617
    goto/16 :goto_5

    .line 619
    :pswitch_1d
    move/from16 v13, v17

    .line 621
    aget v5, v9, v2

    .line 623
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 626
    move-result-object v11

    .line 627
    check-cast v11, Ljava/util/List;

    .line 629
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzh(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 632
    goto/16 :goto_5

    .line 634
    :pswitch_1e
    move/from16 v13, v17

    .line 636
    aget v5, v9, v2

    .line 638
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 641
    move-result-object v11

    .line 642
    check-cast v11, Ljava/util/List;

    .line 644
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzd(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 647
    goto/16 :goto_5

    .line 649
    :pswitch_1f
    move/from16 v13, v17

    .line 651
    aget v5, v9, v2

    .line 653
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 656
    move-result-object v11

    .line 657
    check-cast v11, Ljava/util/List;

    .line 659
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzc(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 662
    goto/16 :goto_5

    .line 664
    :pswitch_20
    move/from16 v13, v17

    .line 666
    aget v5, v9, v2

    .line 668
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 671
    move-result-object v11

    .line 672
    check-cast v11, Ljava/util/List;

    .line 674
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzb(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 677
    goto/16 :goto_5

    .line 679
    :pswitch_21
    move/from16 v13, v17

    .line 681
    aget v5, v9, v2

    .line 683
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 686
    move-result-object v11

    .line 687
    check-cast v11, Ljava/util/List;

    .line 689
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zza(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 692
    goto/16 :goto_5

    .line 694
    :pswitch_22
    aget v5, v9, v2

    .line 696
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 699
    move-result-object v11

    .line 700
    check-cast v11, Ljava/util/List;

    .line 702
    const/4 v13, 0x0

    .line 703
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zze(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 706
    goto/16 :goto_9

    .line 708
    :pswitch_23
    const/4 v13, 0x0

    .line 709
    aget v5, v9, v2

    .line 711
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 714
    move-result-object v11

    .line 715
    check-cast v11, Ljava/util/List;

    .line 717
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzj(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 720
    goto/16 :goto_9

    .line 722
    :pswitch_24
    const/4 v13, 0x0

    .line 723
    aget v5, v9, v2

    .line 725
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 728
    move-result-object v11

    .line 729
    check-cast v11, Ljava/util/List;

    .line 731
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzg(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 734
    goto/16 :goto_9

    .line 736
    :pswitch_25
    const/4 v13, 0x0

    .line 737
    aget v5, v9, v2

    .line 739
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 742
    move-result-object v11

    .line 743
    check-cast v11, Ljava/util/List;

    .line 745
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzl(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 748
    goto/16 :goto_9

    .line 750
    :pswitch_26
    const/4 v13, 0x0

    .line 751
    aget v5, v9, v2

    .line 753
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 756
    move-result-object v11

    .line 757
    check-cast v11, Ljava/util/List;

    .line 759
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzm(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 762
    goto/16 :goto_9

    .line 764
    :pswitch_27
    const/4 v13, 0x0

    .line 765
    aget v5, v9, v2

    .line 767
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 770
    move-result-object v11

    .line 771
    check-cast v11, Ljava/util/List;

    .line 773
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzi(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 776
    goto/16 :goto_9

    .line 778
    :pswitch_28
    aget v5, v9, v2

    .line 780
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 783
    move-result-object v11

    .line 784
    check-cast v11, Ljava/util/List;

    .line 786
    sget v12, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 788
    if-eqz v11, :cond_7

    .line 790
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 793
    move-result v12

    .line 794
    if-nez v12, :cond_7

    .line 796
    invoke-interface {v6, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzG(ILjava/util/List;)V

    .line 799
    goto/16 :goto_5

    .line 801
    :pswitch_29
    aget v5, v9, v2

    .line 803
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 806
    move-result-object v11

    .line 807
    check-cast v11, Ljava/util/List;

    .line 809
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 812
    move-result-object v12

    .line 813
    sget v13, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 815
    if-eqz v11, :cond_7

    .line 817
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 820
    move-result v13

    .line 821
    if-nez v13, :cond_7

    .line 823
    const/4 v13, 0x0

    .line 824
    :goto_7
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 827
    move-result v14

    .line 828
    if-ge v13, v14, :cond_7

    .line 830
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 833
    move-result-object v14

    .line 834
    move-object v15, v6

    .line 835
    check-cast v15, Lcom/google/android/libraries/places/internal/zzbcr;

    .line 837
    invoke-virtual {v15, v5, v14, v12}, Lcom/google/android/libraries/places/internal/zzbcr;->zzr(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 840
    add-int/lit8 v13, v13, 0x1

    .line 842
    goto :goto_7

    .line 843
    :pswitch_2a
    aget v5, v9, v2

    .line 845
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 848
    move-result-object v11

    .line 849
    check-cast v11, Ljava/util/List;

    .line 851
    sget v12, Lcom/google/android/libraries/places/internal/zzbfj;->zza:I

    .line 853
    if-eqz v11, :cond_7

    .line 855
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 858
    move-result v12

    .line 859
    if-nez v12, :cond_7

    .line 861
    invoke-interface {v6, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzF(ILjava/util/List;)V

    .line 864
    goto/16 :goto_5

    .line 866
    :pswitch_2b
    aget v5, v9, v2

    .line 868
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 871
    move-result-object v11

    .line 872
    check-cast v11, Ljava/util/List;

    .line 874
    const/4 v13, 0x0

    .line 875
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzn(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 878
    goto/16 :goto_9

    .line 880
    :pswitch_2c
    const/4 v13, 0x0

    .line 881
    aget v5, v9, v2

    .line 883
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 886
    move-result-object v11

    .line 887
    check-cast v11, Ljava/util/List;

    .line 889
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzk(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 892
    goto/16 :goto_9

    .line 894
    :pswitch_2d
    const/4 v13, 0x0

    .line 895
    aget v5, v9, v2

    .line 897
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 900
    move-result-object v11

    .line 901
    check-cast v11, Ljava/util/List;

    .line 903
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzf(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 906
    goto/16 :goto_9

    .line 908
    :pswitch_2e
    const/4 v13, 0x0

    .line 909
    aget v5, v9, v2

    .line 911
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 914
    move-result-object v11

    .line 915
    check-cast v11, Ljava/util/List;

    .line 917
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzh(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 920
    goto/16 :goto_9

    .line 922
    :pswitch_2f
    const/4 v13, 0x0

    .line 923
    aget v5, v9, v2

    .line 925
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 928
    move-result-object v11

    .line 929
    check-cast v11, Ljava/util/List;

    .line 931
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzd(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 934
    goto/16 :goto_9

    .line 936
    :pswitch_30
    const/4 v13, 0x0

    .line 937
    aget v5, v9, v2

    .line 939
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 942
    move-result-object v11

    .line 943
    check-cast v11, Ljava/util/List;

    .line 945
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzc(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 948
    goto/16 :goto_9

    .line 950
    :pswitch_31
    const/4 v13, 0x0

    .line 951
    aget v5, v9, v2

    .line 953
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 956
    move-result-object v11

    .line 957
    check-cast v11, Ljava/util/List;

    .line 959
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zzb(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 962
    goto/16 :goto_9

    .line 964
    :pswitch_32
    const/4 v13, 0x0

    .line 965
    aget v5, v9, v2

    .line 967
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 970
    move-result-object v11

    .line 971
    check-cast v11, Ljava/util/List;

    .line 973
    invoke-static {v5, v11, v6, v13}, Lcom/google/android/libraries/places/internal/zzbfj;->zza(ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbgh;Z)V

    .line 976
    goto/16 :goto_9

    .line 978
    :pswitch_33
    const/4 v13, 0x0

    .line 979
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 982
    move-result v5

    .line 983
    if-eqz v5, :cond_a

    .line 985
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 988
    move-result-object v5

    .line 989
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 992
    move-result-object v11

    .line 993
    invoke-interface {v6, v15, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzs(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 996
    goto/16 :goto_9

    .line 998
    :pswitch_34
    const/4 v13, 0x0

    .line 999
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1002
    move-result v5

    .line 1003
    if-eqz v5, :cond_9

    .line 1005
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1008
    move-result-wide v11

    .line 1009
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzq(IJ)V

    .line 1012
    :cond_9
    :goto_8
    move-object/from16 v0, p0

    .line 1014
    goto/16 :goto_9

    .line 1016
    :pswitch_35
    const/4 v13, 0x0

    .line 1017
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1020
    move-result v5

    .line 1021
    if-eqz v5, :cond_9

    .line 1023
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1026
    move-result v0

    .line 1027
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzp(II)V

    .line 1030
    goto :goto_8

    .line 1031
    :pswitch_36
    const/4 v13, 0x0

    .line 1032
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1035
    move-result v5

    .line 1036
    if-eqz v5, :cond_9

    .line 1038
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1041
    move-result-wide v11

    .line 1042
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzd(IJ)V

    .line 1045
    goto :goto_8

    .line 1046
    :pswitch_37
    const/4 v13, 0x0

    .line 1047
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1050
    move-result v5

    .line 1051
    if-eqz v5, :cond_9

    .line 1053
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1056
    move-result v0

    .line 1057
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzb(II)V

    .line 1060
    goto :goto_8

    .line 1061
    :pswitch_38
    const/4 v13, 0x0

    .line 1062
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1065
    move-result v5

    .line 1066
    if-eqz v5, :cond_9

    .line 1068
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1071
    move-result v0

    .line 1072
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzg(II)V

    .line 1075
    goto :goto_8

    .line 1076
    :pswitch_39
    const/4 v13, 0x0

    .line 1077
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1080
    move-result v5

    .line 1081
    if-eqz v5, :cond_9

    .line 1083
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1086
    move-result v0

    .line 1087
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzo(II)V

    .line 1090
    goto :goto_8

    .line 1091
    :pswitch_3a
    const/4 v13, 0x0

    .line 1092
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1095
    move-result v5

    .line 1096
    if-eqz v5, :cond_9

    .line 1098
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1101
    move-result-object v0

    .line 1102
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbch;

    .line 1104
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzn(ILcom/google/android/libraries/places/internal/zzbch;)V

    .line 1107
    goto :goto_8

    .line 1108
    :pswitch_3b
    const/4 v13, 0x0

    .line 1109
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1112
    move-result v5

    .line 1113
    if-eqz v5, :cond_a

    .line 1115
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1118
    move-result-object v5

    .line 1119
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 1122
    move-result-object v11

    .line 1123
    invoke-interface {v6, v15, v5, v11}, Lcom/google/android/libraries/places/internal/zzbgh;->zzr(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;)V

    .line 1126
    goto/16 :goto_9

    .line 1128
    :pswitch_3c
    const/4 v13, 0x0

    .line 1129
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1132
    move-result v5

    .line 1133
    if-eqz v5, :cond_9

    .line 1135
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1138
    move-result-object v0

    .line 1139
    invoke-static {v15, v0, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzO(ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbgh;)V

    .line 1142
    goto/16 :goto_8

    .line 1144
    :pswitch_3d
    const/4 v13, 0x0

    .line 1145
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1148
    move-result v5

    .line 1149
    if-eqz v5, :cond_9

    .line 1151
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzh(Ljava/lang/Object;J)Z

    .line 1154
    move-result v0

    .line 1155
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzl(IZ)V

    .line 1158
    goto/16 :goto_8

    .line 1160
    :pswitch_3e
    const/4 v13, 0x0

    .line 1161
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1164
    move-result v5

    .line 1165
    if-eqz v5, :cond_9

    .line 1167
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1170
    move-result v0

    .line 1171
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzk(II)V

    .line 1174
    goto/16 :goto_8

    .line 1176
    :pswitch_3f
    const/4 v13, 0x0

    .line 1177
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1180
    move-result v5

    .line 1181
    if-eqz v5, :cond_9

    .line 1183
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1186
    move-result-wide v11

    .line 1187
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzj(IJ)V

    .line 1190
    goto/16 :goto_8

    .line 1192
    :pswitch_40
    const/4 v13, 0x0

    .line 1193
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1196
    move-result v5

    .line 1197
    if-eqz v5, :cond_9

    .line 1199
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1202
    move-result v0

    .line 1203
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zzi(II)V

    .line 1206
    goto/16 :goto_8

    .line 1208
    :pswitch_41
    const/4 v13, 0x0

    .line 1209
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1212
    move-result v5

    .line 1213
    if-eqz v5, :cond_9

    .line 1215
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1218
    move-result-wide v11

    .line 1219
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzh(IJ)V

    .line 1222
    goto/16 :goto_8

    .line 1224
    :pswitch_42
    const/4 v13, 0x0

    .line 1225
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1228
    move-result v5

    .line 1229
    if-eqz v5, :cond_9

    .line 1231
    invoke-virtual {v10, v1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1234
    move-result-wide v11

    .line 1235
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzc(IJ)V

    .line 1238
    goto/16 :goto_8

    .line 1240
    :pswitch_43
    const/4 v13, 0x0

    .line 1241
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1244
    move-result v5

    .line 1245
    if-eqz v5, :cond_9

    .line 1247
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzj(Ljava/lang/Object;J)F

    .line 1250
    move-result v0

    .line 1251
    invoke-interface {v6, v15, v0}, Lcom/google/android/libraries/places/internal/zzbgh;->zze(IF)V

    .line 1254
    goto/16 :goto_8

    .line 1256
    :pswitch_44
    const/4 v13, 0x0

    .line 1257
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 1260
    move-result v5

    .line 1261
    if-eqz v5, :cond_a

    .line 1263
    invoke-static {v1, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzl(Ljava/lang/Object;J)D

    .line 1266
    move-result-wide v11

    .line 1267
    invoke-interface {v6, v15, v11, v12}, Lcom/google/android/libraries/places/internal/zzbgh;->zzf(ID)V

    .line 1270
    :cond_a
    :goto_9
    add-int/lit8 v2, v2, 0x3

    .line 1272
    move v5, v4

    .line 1273
    move/from16 v11, v18

    .line 1275
    move v4, v3

    .line 1276
    move-object v3, v7

    .line 1277
    goto/16 :goto_1

    .line 1279
    :cond_b
    const/16 v16, 0x0

    .line 1281
    :goto_a
    if-eqz v3, :cond_d

    .line 1283
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    .line 1285
    invoke-virtual {v2, v6, v3}, Lcom/google/android/libraries/places/internal/zzbcy;->zzc(Lcom/google/android/libraries/places/internal/zzbgh;Ljava/util/Map$Entry;)V

    .line 1288
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1291
    move-result v2

    .line 1292
    if-eqz v2, :cond_c

    .line 1294
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1297
    move-result-object v2

    .line 1298
    move-object v3, v2

    .line 1299
    check-cast v3, Ljava/util/Map$Entry;

    .line 1301
    goto :goto_a

    .line 1302
    :cond_c
    move-object/from16 v3, v16

    .line 1304
    goto :goto_a

    .line 1305
    :cond_d
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 1307
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbdm;->zzc:Lcom/google/android/libraries/places/internal/zzbfv;

    .line 1309
    invoke-virtual {v1, v6}, Lcom/google/android/libraries/places/internal/zzbfv;->zzg(Lcom/google/android/libraries/places/internal/zzbgh;)V

    .line 1312
    return-void

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzg(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfg;Lcom/google/android/libraries/places/internal/zzbcx;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v7, p3

    .line 1
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-static/range {p1 .. p1}, Lcom/google/android/libraries/places/internal/zzbew;->zzC(Ljava/lang/Object;)V

    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzm:Lcom/google/android/libraries/places/internal/zzbfu;

    iget-object v8, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    const/4 v9, 0x0

    move-object v4, v9

    move-object v10, v4

    .line 3
    :goto_0
    :try_start_0
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzb()I

    move-result v2

    iget v3, v1, Lcom/google/android/libraries/places/internal/zzbew;->zze:I

    const/4 v6, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-lt v2, v3, :cond_2

    iget v3, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzf:I

    if-gt v2, v3, :cond_2

    iget-object v3, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    array-length v13, v3

    div-int/lit8 v13, v13, 0x3

    add-int/2addr v13, v6

    move v14, v11

    :goto_1
    if-gt v14, v13, :cond_2

    add-int v15, v13, v14

    ushr-int/2addr v15, v12

    mul-int/lit8 v16, v15, 0x3

    .line 4
    aget v6, v3, v16
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v2, v6, :cond_0

    move/from16 v6, v16

    goto :goto_3

    :cond_0
    if-ge v2, v6, :cond_1

    add-int/lit8 v13, v15, -0x1

    :goto_2
    const/4 v6, -0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v14, v15, 0x1

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object/from16 v2, p1

    move-object v13, v1

    move-object v1, v4

    goto/16 :goto_1d

    :cond_2
    const/4 v6, -0x1

    :goto_3
    if-gez v6, :cond_12

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_4

    iget v0, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    :goto_4
    iget v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    if-ge v0, v2, :cond_3

    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 5
    aget v3, v2, v0

    move-object/from16 v6, p1

    move-object/from16 v2, p1

    .line 6
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v3, v2

    move-object v6, v5

    move-object v5, v4

    add-int/lit8 v0, v0, 0x1

    move-object v5, v6

    goto :goto_4

    :cond_3
    move-object v6, v5

    move-object v5, v4

    move-object/from16 v2, p1

    move-object v13, v1

    :goto_5
    move-object v5, v6

    goto/16 :goto_1c

    :cond_4
    move-object/from16 v3, p1

    move-object v6, v5

    move-object v5, v4

    .line 7
    :try_start_1
    iget-boolean v4, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    if-nez v4, :cond_5

    move-object v2, v9

    goto :goto_6

    .line 8
    :cond_5
    iget-object v4, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzg:Lcom/google/android/libraries/places/internal/zzbet;

    .line 9
    invoke-virtual {v7, v4, v2}, Lcom/google/android/libraries/places/internal/zzbcx;->zzb(Lcom/google/android/libraries/places/internal/zzbet;I)Lcom/google/android/libraries/places/internal/zzbdl;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :goto_6
    if-eqz v2, :cond_f

    if-nez v10, :cond_6

    .line 10
    :try_start_2
    invoke-virtual {v8, v3}, Lcom/google/android/libraries/places/internal/zzbcy;->zza(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbdc;

    move-result-object v4

    move-object v10, v4

    goto :goto_8

    :catchall_1
    move-exception v0

    move-object v13, v1

    move-object v2, v3

    :goto_7
    move-object v1, v5

    move-object v5, v6

    goto/16 :goto_1d

    .line 11
    :cond_6
    :goto_8
    iget-object v4, v2, Lcom/google/android/libraries/places/internal/zzbdl;->zzb:Lcom/google/android/libraries/places/internal/zzbdk;

    .line 12
    sget-object v11, Lcom/google/android/libraries/places/internal/zzbgf;->zzn:Lcom/google/android/libraries/places/internal/zzbgf;

    iget-object v12, v4, Lcom/google/android/libraries/places/internal/zzbdk;->zzb:Lcom/google/android/libraries/places/internal/zzbgf;

    if-eq v12, v11, :cond_e

    .line 13
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    packed-switch v11, :pswitch_data_0

    move-object v2, v9

    goto/16 :goto_9

    .line 14
    :pswitch_0
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzy()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto/16 :goto_9

    .line 15
    :pswitch_1
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzx()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto/16 :goto_9

    .line 16
    :pswitch_2
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzw()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto/16 :goto_9

    .line 17
    :pswitch_3
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzv()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto/16 :goto_9

    .line 18
    :pswitch_4
    const-string v0, "Shouldn\'t reach here."

    new-instance v2, Ljava/lang/IllegalStateException;

    .line 19
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 20
    :pswitch_5
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto/16 :goto_9

    .line 21
    :pswitch_6
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzs()Lcom/google/android/libraries/places/internal/zzbch;

    move-result-object v2

    goto/16 :goto_9

    .line 22
    :pswitch_7
    invoke-virtual {v10, v4}, Lcom/google/android/libraries/places/internal/zzbdc;->zze(Lcom/google/android/libraries/places/internal/zzbdb;)Ljava/lang/Object;

    move-result-object v11

    instance-of v13, v11, Lcom/google/android/libraries/places/internal/zzbdm;

    if-eqz v13, :cond_8

    .line 23
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbfd;->zza()Lcom/google/android/libraries/places/internal/zzbfd;

    move-result-object v2

    .line 24
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v12

    invoke-virtual {v2, v12}, Lcom/google/android/libraries/places/internal/zzbfd;->zzb(Ljava/lang/Class;)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v2

    .line 25
    move-object v12, v11

    check-cast v12, Lcom/google/android/libraries/places/internal/zzbdm;

    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbn()Z

    move-result v12

    if-nez v12, :cond_7

    .line 26
    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    move-result-object v12

    .line 27
    invoke-interface {v2, v12, v11}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {v10, v4, v12}, Lcom/google/android/libraries/places/internal/zzbdc;->zzf(Lcom/google/android/libraries/places/internal/zzbdb;Ljava/lang/Object;)V

    move-object v11, v12

    .line 29
    :cond_7
    invoke-interface {v0, v11, v2, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzq(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    goto/16 :goto_b

    :cond_8
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdl;->zza:Lcom/google/android/libraries/places/internal/zzbet;

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    .line 31
    invoke-interface {v0, v2, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzo(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbcx;)Ljava/lang/Object;

    move-result-object v2

    goto/16 :goto_9

    .line 32
    :pswitch_8
    invoke-virtual {v10, v4}, Lcom/google/android/libraries/places/internal/zzbdc;->zze(Lcom/google/android/libraries/places/internal/zzbdb;)Ljava/lang/Object;

    move-result-object v11

    instance-of v13, v11, Lcom/google/android/libraries/places/internal/zzbdm;

    if-eqz v13, :cond_a

    .line 33
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbfd;->zza()Lcom/google/android/libraries/places/internal/zzbfd;

    move-result-object v2

    .line 34
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v12

    invoke-virtual {v2, v12}, Lcom/google/android/libraries/places/internal/zzbfd;->zzb(Ljava/lang/Class;)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v2

    .line 35
    move-object v12, v11

    check-cast v12, Lcom/google/android/libraries/places/internal/zzbdm;

    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbn()Z

    move-result v12

    if-nez v12, :cond_9

    .line 36
    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzbfh;->zza()Ljava/lang/Object;

    move-result-object v12

    .line 37
    invoke-interface {v2, v12, v11}, Lcom/google/android/libraries/places/internal/zzbfh;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    invoke-virtual {v10, v4, v12}, Lcom/google/android/libraries/places/internal/zzbdc;->zzf(Lcom/google/android/libraries/places/internal/zzbdb;Ljava/lang/Object;)V

    move-object v11, v12

    .line 39
    :cond_9
    invoke-interface {v0, v11, v2, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzr(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    goto/16 :goto_b

    :cond_a
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbdl;->zza:Lcom/google/android/libraries/places/internal/zzbet;

    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    .line 41
    invoke-interface {v0, v2, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzp(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbcx;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_9

    .line 42
    :pswitch_9
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzm()Ljava/lang/String;

    move-result-object v2

    goto :goto_9

    .line 43
    :pswitch_a
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzl()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    goto :goto_9

    .line 44
    :pswitch_b
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzk()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_9

    .line 45
    :pswitch_c
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzj()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_9

    .line 46
    :pswitch_d
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzi()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_9

    .line 47
    :pswitch_e
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzg()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_9

    .line 48
    :pswitch_f
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzh()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_9

    .line 49
    :pswitch_10
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzf()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    goto :goto_9

    .line 50
    :pswitch_11
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zze()D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    .line 51
    :goto_9
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    const/16 v12, 0x9

    if-eq v11, v12, :cond_b

    const/16 v12, 0xa

    if-eq v11, v12, :cond_b

    goto :goto_a

    .line 52
    :cond_b
    invoke-virtual {v10, v4}, Lcom/google/android/libraries/places/internal/zzbdc;->zze(Lcom/google/android/libraries/places/internal/zzbdb;)Ljava/lang/Object;

    move-result-object v11

    if-eqz v11, :cond_c

    .line 53
    sget-object v12, Lcom/google/android/libraries/places/internal/zzbdx;->zzb:[B

    .line 54
    check-cast v11, Lcom/google/android/libraries/places/internal/zzbet;

    invoke-interface {v11}, Lcom/google/android/libraries/places/internal/zzbet;->zzbH()Lcom/google/android/libraries/places/internal/zzbes;

    move-result-object v11

    check-cast v2, Lcom/google/android/libraries/places/internal/zzbet;

    invoke-interface {v11, v2}, Lcom/google/android/libraries/places/internal/zzbes;->zzw(Lcom/google/android/libraries/places/internal/zzbet;)Lcom/google/android/libraries/places/internal/zzbes;

    move-result-object v2

    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzbes;->zzF()Lcom/google/android/libraries/places/internal/zzbet;

    move-result-object v2

    .line 55
    :cond_c
    :goto_a
    invoke-virtual {v10, v4, v2}, Lcom/google/android/libraries/places/internal/zzbdc;->zzf(Lcom/google/android/libraries/places/internal/zzbdb;Ljava/lang/Object;)V

    :goto_b
    move-object v4, v5

    :cond_d
    move-object v5, v6

    goto/16 :goto_0

    .line 56
    :cond_e
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzi()I

    .line 57
    throw v9

    :cond_f
    if-nez v5, :cond_10

    .line 58
    invoke-virtual {v6, v3}, Lcom/google/android/libraries/places/internal/zzbfu;->zzh(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_c

    :cond_10
    move-object v4, v5

    .line 59
    :goto_c
    :try_start_3
    invoke-virtual {v6, v4, v0, v11}, Lcom/google/android/libraries/places/internal/zzbfu;->zzk(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfg;I)Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v2, :cond_d

    iget v0, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    :goto_d
    iget v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    if-ge v0, v2, :cond_11

    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 60
    aget v2, v2, v0

    move-object v5, v6

    move-object/from16 v6, p1

    move-object/from16 v17, v3

    move v3, v2

    move-object/from16 v2, v17

    .line 61
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v3, v2

    move-object v13, v5

    add-int/lit8 v0, v0, 0x1

    move-object v6, v13

    goto :goto_d

    :cond_11
    move-object v13, v1

    move-object v2, v3

    goto/16 :goto_5

    :catchall_2
    move-exception v0

    move-object v13, v6

    move-object v2, v3

    move-object v5, v13

    move-object v13, v1

    goto/16 :goto_1e

    :catchall_3
    move-exception v0

    move-object v13, v6

    :goto_e
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    goto/16 :goto_1d

    :cond_12
    move-object/from16 v3, p1

    move-object v13, v5

    move-object v5, v4

    .line 62
    :try_start_4
    invoke-direct {v1, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    move-result v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    :try_start_5
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    move-result v14

    const v15, 0xfffff

    packed-switch v14, :pswitch_data_1

    if-nez v5, :cond_13

    .line 63
    invoke-virtual {v13, v3}, Lcom/google/android/libraries/places/internal/zzbfu;->zzh(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_5
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_f

    :catchall_4
    move-exception v0

    goto :goto_e

    :catch_0
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    goto/16 :goto_18

    :cond_13
    move-object v4, v5

    .line 64
    :goto_f
    :try_start_6
    invoke-virtual {v13, v4, v0, v11}, Lcom/google/android/libraries/places/internal/zzbfu;->zzk(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfg;I)Z

    move-result v2
    :try_end_6
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    if-nez v2, :cond_15

    iget v0, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    :goto_10
    iget v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    if-ge v0, v2, :cond_14

    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 65
    aget v2, v2, v0

    move-object/from16 v6, p1

    move-object v5, v3

    move v3, v2

    move-object v2, v5

    move-object v5, v13

    .line 66
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v13, v1

    move-object v1, v2

    move-object v3, v5

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v17, v3

    move-object v3, v1

    move-object v1, v13

    move-object/from16 v13, v17

    goto :goto_10

    :cond_14
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    move-object v2, v1

    move-object v5, v3

    goto/16 :goto_1c

    :cond_15
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    :goto_11
    move-object v5, v3

    :cond_16
    :goto_12
    move-object v1, v13

    goto/16 :goto_0

    :catchall_5
    move-exception v0

    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    move-object v2, v1

    move-object v5, v3

    goto/16 :goto_1e

    :catch_1
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    move-object v2, v1

    move-object v5, v3

    goto/16 :goto_19

    :pswitch_12
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    .line 67
    :try_start_7
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzs(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/libraries/places/internal/zzbet;

    .line 68
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v12

    .line 69
    invoke-interface {v0, v4, v12, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzr(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    .line 70
    invoke-direct {v13, v1, v2, v6, v4}, Lcom/google/android/libraries/places/internal/zzbew;->zzt(Ljava/lang/Object;IILjava/lang/Object;)V

    :goto_13
    move-object v2, v1

    move-object v1, v5

    move-object v5, v3

    goto/16 :goto_17

    :catchall_6
    move-exception v0

    move-object v2, v1

    move-object v1, v5

    move-object v5, v3

    goto/16 :goto_1d

    :catch_2
    move-object v2, v1

    move-object v1, v5

    move-object v5, v3

    goto/16 :goto_18

    :pswitch_13
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 71
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzy()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    int-to-long v14, v4

    .line 72
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 73
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto :goto_13

    :pswitch_14
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 74
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzx()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    .line 75
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 76
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto :goto_13

    :pswitch_15
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 77
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzw()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    int-to-long v14, v4

    .line 78
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 79
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto :goto_13

    :pswitch_16
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 80
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzv()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    .line 81
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 82
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto :goto_13

    :pswitch_17
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    .line 83
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzu()I

    move-result v12

    .line 84
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzp(I)Lcom/google/android/libraries/places/internal/zzbds;

    move-result-object v14

    if-eqz v14, :cond_18

    invoke-interface {v14, v12}, Lcom/google/android/libraries/places/internal/zzbds;->zza(I)Z

    move-result v14

    if-eqz v14, :cond_17

    goto :goto_14

    .line 85
    :cond_17
    invoke-static {v1, v2, v12, v5, v3}, Lcom/google/android/libraries/places/internal/zzbfj;->zzG(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;)Ljava/lang/Object;

    move-result-object v4

    goto/16 :goto_11

    :cond_18
    :goto_14
    and-int/2addr v4, v15

    .line 86
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_18
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 88
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzt()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    .line 89
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 90
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_19
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 91
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzs()Lcom/google/android/libraries/places/internal/zzbch;

    move-result-object v12

    int-to-long v14, v4

    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 92
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_1a
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    .line 93
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzs(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/libraries/places/internal/zzbet;

    .line 94
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v12

    .line 95
    invoke-interface {v0, v4, v12, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzq(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    .line 96
    invoke-direct {v13, v1, v2, v6, v4}, Lcom/google/android/libraries/places/internal/zzbew;->zzt(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_13

    :pswitch_1b
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    .line 97
    invoke-direct {v13, v1, v4, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzw(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfg;)V

    .line 98
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_1c
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 99
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzl()Z

    move-result v12

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    int-to-long v14, v4

    .line 100
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 101
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_1d
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 102
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzk()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    .line 103
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 104
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_1e
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 105
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzj()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    int-to-long v14, v4

    .line 106
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 107
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_1f
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 108
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzi()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    int-to-long v14, v4

    .line 109
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 110
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_20
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 111
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzg()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    int-to-long v14, v4

    .line 112
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 113
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_21
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 114
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzh()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    int-to-long v14, v4

    .line 115
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 116
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_22
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 117
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzf()F

    move-result v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    int-to-long v14, v4

    .line 118
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 119
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_23
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    .line 120
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zze()D

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    int-to-long v14, v4

    .line 121
    invoke-static {v1, v14, v15, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 122
    invoke-direct {v13, v1, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_13

    :pswitch_24
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    .line 123
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzo(I)Ljava/lang/Object;

    move-result-object v2

    .line 124
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    move-result v4

    and-int/2addr v4, v15

    int-to-long v14, v4

    .line 125
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_19

    .line 126
    move-object v6, v4

    check-cast v6, Lcom/google/android/libraries/places/internal/zzben;

    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzben;->zze()Z

    move-result v6

    if-nez v6, :cond_1a

    invoke-static {}, Lcom/google/android/libraries/places/internal/zzben;->zza()Lcom/google/android/libraries/places/internal/zzben;

    move-result-object v6

    .line 127
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzben;->zzc()Lcom/google/android/libraries/places/internal/zzben;

    move-result-object v6

    .line 128
    invoke-static {v6, v4}, Lcom/google/android/libraries/places/internal/zzbeo;->zza(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    invoke-static {v1, v14, v15, v6}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v4, v6

    goto :goto_15

    .line 130
    :cond_19
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzben;->zza()Lcom/google/android/libraries/places/internal/zzben;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzben;->zzc()Lcom/google/android/libraries/places/internal/zzben;

    move-result-object v4

    .line 131
    invoke-static {v1, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 132
    :cond_1a
    :goto_15
    check-cast v4, Lcom/google/android/libraries/places/internal/zzben;

    .line 133
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbem;

    .line 134
    throw v9

    :pswitch_25
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int v2, v4, v15

    .line 135
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v4

    int-to-long v14, v2

    .line 136
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 137
    invoke-interface {v0, v2, v4, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzJ(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    goto/16 :goto_13

    :pswitch_26
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int v2, v4, v15

    int-to-long v14, v2

    .line 138
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 139
    invoke-interface {v0, v2}, Lcom/google/android/libraries/places/internal/zzbfg;->zzQ(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_27
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int v2, v4, v15

    int-to-long v14, v2

    .line 140
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 141
    invoke-interface {v0, v2}, Lcom/google/android/libraries/places/internal/zzbfg;->zzP(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_28
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int v2, v4, v15

    int-to-long v14, v2

    .line 142
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 143
    invoke-interface {v0, v2}, Lcom/google/android/libraries/places/internal/zzbfg;->zzO(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_29
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int v2, v4, v15

    int-to-long v14, v2

    .line 144
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    .line 145
    invoke-interface {v0, v2}, Lcom/google/android/libraries/places/internal/zzbfg;->zzN(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_2a
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v17

    and-int/2addr v4, v15

    int-to-long v14, v4

    .line 146
    invoke-static {v1, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    .line 147
    invoke-interface {v0, v4}, Lcom/google/android/libraries/places/internal/zzbfg;->zzM(Ljava/util/List;)V
    :try_end_7
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    move-object v12, v3

    move-object v3, v4

    .line 148
    :try_start_8
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzp(I)Lcom/google/android/libraries/places/internal/zzbds;

    move-result-object v4
    :try_end_8
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    move-object v6, v12

    .line 149
    :try_start_9
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbfj;->zzF(Ljava/lang/Object;ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbds;Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;)Ljava/lang/Object;

    move-result-object v4
    :try_end_9
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    move-object v2, v1

    move-object v5, v6

    goto/16 :goto_12

    :catchall_7
    move-exception v0

    move-object v2, v1

    goto/16 :goto_7

    :catch_3
    move-object v2, v1

    move-object v1, v5

    move-object v5, v6

    goto/16 :goto_18

    :catchall_8
    move-exception v0

    move-object v2, v1

    move-object v1, v5

    move-object v5, v12

    goto/16 :goto_1d

    :catch_4
    move-object v2, v1

    move-object v1, v5

    move-object v5, v12

    goto/16 :goto_18

    :pswitch_2b
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 150
    :try_start_a
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 151
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzL(Ljava/util/List;)V

    goto/16 :goto_17

    :catchall_9
    move-exception v0

    goto/16 :goto_1d

    :pswitch_2c
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 152
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 153
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzG(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_2d
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 154
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 155
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzF(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_2e
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 156
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 157
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzE(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_2f
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 158
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 159
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzD(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_30
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 160
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 161
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzB(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_31
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 162
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 163
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzC(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_32
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 164
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 165
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzA(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_33
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 166
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 167
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzz(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_34
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 168
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 169
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzQ(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_35
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 170
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 171
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzP(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_36
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 172
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 173
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzO(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_37
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 174
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 175
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzN(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_38
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v5

    move-object/from16 v5, v17

    move-object/from16 v17, v3

    move v3, v2

    move-object/from16 v2, v17

    and-int/2addr v4, v15

    int-to-long v14, v4

    .line 176
    invoke-static {v2, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    .line 177
    invoke-interface {v0, v4}, Lcom/google/android/libraries/places/internal/zzbfg;->zzM(Ljava/util/List;)V
    :try_end_a
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    move v2, v3

    move-object v3, v4

    .line 178
    :try_start_b
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzp(I)Lcom/google/android/libraries/places/internal/zzbds;

    move-result-object v4
    :try_end_b
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    move-object v6, v5

    move-object v5, v1

    move-object/from16 v1, p1

    .line 179
    :try_start_c
    invoke-static/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbfj;->zzF(Ljava/lang/Object;ILjava/util/List;Lcom/google/android/libraries/places/internal/zzbds;Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;)Ljava/lang/Object;

    move-result-object v4
    :try_end_c
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_c .. :try_end_c} :catch_3
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    move-object v2, v1

    move-object v5, v6

    goto/16 :goto_12

    :catchall_a
    move-exception v0

    move-object/from16 v2, p1

    goto/16 :goto_1d

    :catch_5
    move-object/from16 v2, p1

    goto/16 :goto_18

    :pswitch_39
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 180
    :try_start_d
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 181
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzL(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_3a
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 182
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 183
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzK(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_3b
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    .line 184
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v3

    and-int/2addr v4, v15

    int-to-long v14, v4

    .line 185
    invoke-static {v2, v14, v15}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    .line 186
    invoke-interface {v0, v4, v3, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzI(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    goto/16 :goto_17

    :pswitch_3c
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    .line 187
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzbew;->zzA(I)Z

    move-result v3

    if-eqz v3, :cond_1b

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 188
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    move-object v4, v0

    check-cast v4, Lcom/google/android/libraries/places/internal/zzbcl;

    .line 189
    invoke-virtual {v4, v3, v12}, Lcom/google/android/libraries/places/internal/zzbcl;->zzH(Ljava/util/List;Z)V

    goto/16 :goto_17

    :cond_1b
    and-int v3, v4, v15

    int-to-long v3, v3

    .line 190
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    move-object v4, v0

    check-cast v4, Lcom/google/android/libraries/places/internal/zzbcl;

    .line 191
    invoke-virtual {v4, v3, v11}, Lcom/google/android/libraries/places/internal/zzbcl;->zzH(Ljava/util/List;Z)V

    goto/16 :goto_17

    :pswitch_3d
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 192
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 193
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzG(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_3e
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 194
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 195
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzF(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_3f
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 196
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 197
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzE(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_40
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 198
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 199
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzD(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_41
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 200
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 201
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzB(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_42
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 202
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 203
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzC(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_43
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 204
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 205
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzA(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_44
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    int-to-long v3, v3

    .line 206
    invoke-static {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzbeg;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    .line 207
    invoke-interface {v0, v3}, Lcom/google/android/libraries/places/internal/zzbfg;->zzz(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_45
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    .line 208
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzq(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/libraries/places/internal/zzbet;

    .line 209
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v4

    .line 210
    invoke-interface {v0, v3, v4, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzr(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    .line 211
    invoke-direct {v13, v2, v6, v3}, Lcom/google/android/libraries/places/internal/zzbew;->zzr(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_17

    :pswitch_46
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 212
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzy()J

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 213
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_47
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 214
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzx()I

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 215
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_48
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 216
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzw()J

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 217
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_49
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 218
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzv()I

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 219
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_4a
    move-object/from16 v17, v13

    move-object v13, v1

    move-object v1, v5

    move-object/from16 v5, v17

    move-object/from16 v17, v3

    move v3, v2

    move-object/from16 v2, v17

    .line 220
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzu()I

    move-result v12

    .line 221
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzp(I)Lcom/google/android/libraries/places/internal/zzbds;

    move-result-object v14

    if-eqz v14, :cond_1d

    invoke-interface {v14, v12}, Lcom/google/android/libraries/places/internal/zzbds;->zza(I)Z

    move-result v14

    if-eqz v14, :cond_1c

    goto :goto_16

    .line 222
    :cond_1c
    invoke-static {v2, v3, v12, v1, v5}, Lcom/google/android/libraries/places/internal/zzbfj;->zzG(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;)Ljava/lang/Object;

    move-result-object v4

    goto/16 :goto_12

    :cond_1d
    :goto_16
    and-int v3, v4, v15

    int-to-long v3, v3

    .line 223
    invoke-static {v2, v3, v4, v12}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 224
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_4b
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 225
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzt()I

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 226
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_4c
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 227
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzs()Lcom/google/android/libraries/places/internal/zzbch;

    move-result-object v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzo(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 228
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_4d
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    .line 229
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzq(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/libraries/places/internal/zzbet;

    .line 230
    invoke-direct {v13, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    move-result-object v4

    .line 231
    invoke-interface {v0, v3, v4, v7}, Lcom/google/android/libraries/places/internal/zzbfg;->zzq(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfh;Lcom/google/android/libraries/places/internal/zzbcx;)V

    .line 232
    invoke-direct {v13, v2, v6, v3}, Lcom/google/android/libraries/places/internal/zzbew;->zzr(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_17

    :pswitch_4e
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    .line 233
    invoke-direct {v13, v2, v4, v0}, Lcom/google/android/libraries/places/internal/zzbew;->zzw(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfg;)V

    .line 234
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_4f
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 235
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzl()Z

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzi(Ljava/lang/Object;JZ)V

    .line 236
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_50
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 237
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzk()I

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 238
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_51
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 239
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzj()J

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 240
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto/16 :goto_17

    :pswitch_52
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 241
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzi()I

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zze(Ljava/lang/Object;JI)V

    .line 242
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto :goto_17

    :pswitch_53
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 243
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzg()J

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 244
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto :goto_17

    :pswitch_54
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 245
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzh()J

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzg(Ljava/lang/Object;JJ)V

    .line 246
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto :goto_17

    :pswitch_55
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 247
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zzf()F

    move-result v4

    int-to-long v14, v3

    invoke-static {v2, v14, v15, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzk(Ljava/lang/Object;JF)V

    .line 248
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V

    goto :goto_17

    :pswitch_56
    move-object v2, v13

    move-object v13, v1

    move-object v1, v5

    move-object v5, v2

    move-object v2, v3

    and-int v3, v4, v15

    .line 249
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbfg;->zze()D

    move-result-wide v14

    int-to-long v3, v3

    invoke-static {v2, v3, v4, v14, v15}, Lcom/google/android/libraries/places/internal/zzbgb;->zzm(Ljava/lang/Object;JD)V

    .line 250
    invoke-direct {v13, v2, v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzL(Ljava/lang/Object;I)V
    :try_end_d
    .catch Lcom/google/android/libraries/places/internal/zzbdy; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    :goto_17
    move-object v4, v1

    goto/16 :goto_12

    :catch_6
    :goto_18
    move-object v4, v1

    :goto_19
    if-nez v4, :cond_1e

    .line 251
    :try_start_e
    invoke-virtual {v5, v2}, Lcom/google/android/libraries/places/internal/zzbfu;->zzh(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_1a

    :catchall_b
    move-exception v0

    goto :goto_1e

    .line 252
    :cond_1e
    :goto_1a
    invoke-virtual {v5, v4, v0, v11}, Lcom/google/android/libraries/places/internal/zzbfu;->zzk(Ljava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfg;I)Z

    move-result v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    if-nez v1, :cond_16

    iget v0, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    :goto_1b
    iget v1, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    if-ge v0, v1, :cond_1f

    iget-object v1, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 253
    aget v3, v1, v0

    move-object/from16 v6, p1

    move-object v1, v13

    .line 254
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1b

    :cond_1f
    :goto_1c
    if-eqz v4, :cond_20

    .line 255
    invoke-virtual {v5, v2, v4}, Lcom/google/android/libraries/places/internal/zzbfu;->zzi(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_20
    return-void

    :goto_1d
    move-object v4, v1

    .line 256
    :goto_1e
    iget v1, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    move v7, v1

    :goto_1f
    iget v1, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzl:I

    if-ge v7, v1, :cond_21

    iget-object v1, v13, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 257
    aget v3, v1, v7

    move-object/from16 v6, p1

    move-object v1, v13

    .line 258
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzbew;->zzu(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/libraries/places/internal/zzbfu;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v13, p0

    goto :goto_1f

    :cond_21
    if-eqz v4, :cond_22

    .line 259
    invoke-virtual {v5, v2, v4}, Lcom/google/android/libraries/places/internal/zzbfu;->zzi(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 260
    :cond_22
    throw v0

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 62
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method

.method public final zzh(Ljava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbew;->zzB(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbdm;

    .line 17
    const v2, 0x7fffffff

    .line 20
    invoke-virtual {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbu(I)V

    .line 23
    iput v1, v0, Lcom/google/android/libraries/places/internal/zzbbu;->zza:I

    .line 25
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbo()V

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 30
    :goto_0
    array-length v2, v0

    .line 31
    if-ge v1, v2, :cond_5

    .line 33
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 36
    move-result v2

    .line 37
    const v3, 0xfffff

    .line 40
    and-int/2addr v3, v2

    .line 41
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 44
    move-result v2

    .line 45
    int-to-long v3, v3

    .line 46
    const/16 v5, 0x9

    .line 48
    if-eq v2, v5, :cond_3

    .line 50
    const/16 v5, 0x3c

    .line 52
    if-eq v2, v5, :cond_2

    .line 54
    const/16 v5, 0x44

    .line 56
    if-eq v2, v5, :cond_2

    .line 58
    packed-switch v2, :pswitch_data_0

    .line 61
    goto :goto_1

    .line 62
    :pswitch_0
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 64
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_4

    .line 70
    move-object v6, v5

    .line 71
    check-cast v6, Lcom/google/android/libraries/places/internal/zzben;

    .line 73
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzben;->zzd()V

    .line 76
    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 79
    goto :goto_1

    .line 80
    :pswitch_1
    invoke-static {p1, v3, v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lcom/google/android/libraries/places/internal/zzbdw;

    .line 86
    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzbdw;->zzb()V

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    aget v2, v0, v1

    .line 92
    invoke-direct {p0, p1, v2, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_4

    .line 98
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 101
    move-result-object v2

    .line 102
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 104
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object v3

    .line 108
    invoke-interface {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfh;->zzh(Ljava/lang/Object;)V

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    :pswitch_2
    invoke-direct {p0, p1, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzK(Ljava/lang/Object;I)Z

    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_4

    .line 118
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 121
    move-result-object v2

    .line 122
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 124
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 127
    move-result-object v3

    .line 128
    invoke-interface {v2, v3}, Lcom/google/android/libraries/places/internal/zzbfh;->zzh(Ljava/lang/Object;)V

    .line 131
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 133
    goto :goto_0

    .line 134
    :cond_5
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzm:Lcom/google/android/libraries/places/internal/zzbfu;

    .line 136
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbfu;->zzj(Ljava/lang/Object;)V

    .line 139
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 141
    if-eqz v0, :cond_6

    .line 143
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzn:Lcom/google/android/libraries/places/internal/zzbcy;

    .line 145
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbcy;->zzb(Ljava/lang/Object;)V

    .line 148
    :cond_6
    :goto_2
    return-void

    .line 58
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzi(Ljava/lang/Object;)Z
    .locals 14

    .prologue
    .line 1
    const/4 v6, 0x0

    .line 2
    const v7, 0xfffff

    .line 5
    move v3, v6

    .line 6
    move v8, v3

    .line 7
    move v2, v7

    .line 8
    :goto_0
    iget v4, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzk:I

    .line 10
    const/4 v5, 0x1

    .line 11
    if-ge v8, v4, :cond_b

    .line 13
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzj:[I

    .line 15
    iget-object v9, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzc:[I

    .line 17
    aget v4, v4, v8

    .line 19
    aget v10, v9, v4

    .line 21
    invoke-direct {p0, v4}, Lcom/google/android/libraries/places/internal/zzbew;->zzx(I)I

    .line 24
    move-result v11

    .line 25
    add-int/lit8 v12, v4, 0x2

    .line 27
    aget v9, v9, v12

    .line 29
    and-int v12, v9, v7

    .line 31
    ushr-int/lit8 v9, v9, 0x14

    .line 33
    shl-int/2addr v5, v9

    .line 34
    if-eq v12, v2, :cond_1

    .line 36
    if-eq v12, v7, :cond_0

    .line 38
    int-to-long v2, v12

    .line 39
    sget-object v9, Lcom/google/android/libraries/places/internal/zzbew;->zzb:Lsun/misc/Unsafe;

    .line 41
    invoke-virtual {v9, p1, v2, v3}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 44
    move-result v3

    .line 45
    :cond_0
    move v2, v4

    .line 46
    move v4, v3

    .line 47
    move v3, v12

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v13, v3

    .line 50
    move v3, v2

    .line 51
    move v2, v4

    .line 52
    move v4, v13

    .line 53
    :goto_1
    const/high16 v9, 0x10000000

    .line 55
    and-int/2addr v9, v11

    .line 56
    if-eqz v9, :cond_3

    .line 58
    move-object v0, p0

    .line 59
    move-object v1, p1

    .line 60
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_2

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    return v6

    .line 68
    :cond_3
    :goto_2
    invoke-static {v11}, Lcom/google/android/libraries/places/internal/zzbew;->zzz(I)I

    .line 71
    move-result v9

    .line 72
    const/16 v12, 0x9

    .line 74
    if-eq v9, v12, :cond_9

    .line 76
    const/16 v12, 0x11

    .line 78
    if-eq v9, v12, :cond_9

    .line 80
    const/16 v5, 0x1b

    .line 82
    if-eq v9, v5, :cond_7

    .line 84
    const/16 v5, 0x3c

    .line 86
    if-eq v9, v5, :cond_6

    .line 88
    const/16 v5, 0x44

    .line 90
    if-eq v9, v5, :cond_6

    .line 92
    const/16 v5, 0x31

    .line 94
    if-eq v9, v5, :cond_7

    .line 96
    const/16 v5, 0x32

    .line 98
    if-eq v9, v5, :cond_4

    .line 100
    goto :goto_4

    .line 101
    :cond_4
    and-int v5, v11, v7

    .line 103
    int-to-long v9, v5

    .line 104
    invoke-static {p1, v9, v10}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 107
    move-result-object v5

    .line 108
    check-cast v5, Lcom/google/android/libraries/places/internal/zzben;

    .line 110
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_5

    .line 116
    goto :goto_4

    .line 117
    :cond_5
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzo(I)Ljava/lang/Object;

    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbem;

    .line 123
    const/4 v1, 0x0

    .line 124
    throw v1

    .line 125
    :cond_6
    invoke-direct {p0, p1, v10, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzM(Ljava/lang/Object;II)Z

    .line 128
    move-result v5

    .line 129
    if-eqz v5, :cond_a

    .line 131
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 134
    move-result-object v2

    .line 135
    invoke-static {p1, v11, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzv(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfh;)Z

    .line 138
    move-result v2

    .line 139
    if-nez v2, :cond_a

    .line 141
    return v6

    .line 142
    :cond_7
    and-int v5, v11, v7

    .line 144
    int-to-long v9, v5

    .line 145
    invoke-static {p1, v9, v10}, Lcom/google/android/libraries/places/internal/zzbgb;->zzn(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 148
    move-result-object v5

    .line 149
    check-cast v5, Ljava/util/List;

    .line 151
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 154
    move-result v9

    .line 155
    if-nez v9, :cond_a

    .line 157
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 160
    move-result-object v2

    .line 161
    move v9, v6

    .line 162
    :goto_3
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 165
    move-result v10

    .line 166
    if-ge v9, v10, :cond_a

    .line 168
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 171
    move-result-object v10

    .line 172
    invoke-interface {v2, v10}, Lcom/google/android/libraries/places/internal/zzbfh;->zzi(Ljava/lang/Object;)Z

    .line 175
    move-result v10

    .line 176
    if-nez v10, :cond_8

    .line 178
    return v6

    .line 179
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 181
    goto :goto_3

    .line 182
    :cond_9
    move-object v0, p0

    .line 183
    move-object v1, p1

    .line 184
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbew;->zzJ(Ljava/lang/Object;IIII)Z

    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_a

    .line 190
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzn(I)Lcom/google/android/libraries/places/internal/zzbfh;

    .line 193
    move-result-object v2

    .line 194
    invoke-static {p1, v11, v2}, Lcom/google/android/libraries/places/internal/zzbew;->zzv(Ljava/lang/Object;ILcom/google/android/libraries/places/internal/zzbfh;)Z

    .line 197
    move-result v2

    .line 198
    if-nez v2, :cond_a

    .line 200
    return v6

    .line 201
    :cond_a
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 203
    move v2, v3

    .line 204
    move v3, v4

    .line 205
    goto/16 :goto_0

    .line 207
    :cond_b
    iget-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbew;->zzh:Z

    .line 209
    if-eqz v2, :cond_c

    .line 211
    move-object v1, p1

    .line 212
    check-cast v1, Lcom/google/android/libraries/places/internal/zzbdj;

    .line 214
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbdj;->zzb:Lcom/google/android/libraries/places/internal/zzbdc;

    .line 216
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbdc;->zzg()Z

    .line 219
    move-result v1

    .line 220
    if-nez v1, :cond_c

    .line 222
    return v6

    .line 223
    :cond_c
    return v5
.end method
