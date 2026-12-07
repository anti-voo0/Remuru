.class public final enum Lcom/google/android/libraries/places/internal/zzbso;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final enum zza:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzb:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzc:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzd:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zze:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzf:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzg:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzh:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzi:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzj:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzk:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzl:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzm:Lcom/google/android/libraries/places/internal/zzbso;

.field public static final enum zzn:Lcom/google/android/libraries/places/internal/zzbso;

.field private static final zzo:[Lcom/google/android/libraries/places/internal/zzbso;

.field private static final synthetic zzr:[Lcom/google/android/libraries/places/internal/zzbso;


# instance fields
.field private final zzp:I

.field private final zzq:Lcom/google/android/libraries/places/internal/zzbng;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbso;

    .line 3
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 5
    const-string v2, "NO_ERROR"

    .line 7
    const/4 v14, 0x0

    .line 8
    invoke-direct {v0, v2, v14, v14, v1}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 11
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbso;->zza:Lcom/google/android/libraries/places/internal/zzbso;

    .line 13
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbso;

    .line 15
    sget-object v3, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 17
    const-string v4, "PROTOCOL_ERROR"

    .line 19
    const/4 v15, 0x1

    .line 20
    invoke-direct {v2, v4, v15, v15, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 23
    sput-object v2, Lcom/google/android/libraries/places/internal/zzbso;->zzb:Lcom/google/android/libraries/places/internal/zzbso;

    .line 25
    move-object v4, v2

    .line 26
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbso;

    .line 28
    const-string v5, "INTERNAL_ERROR"

    .line 30
    const/4 v6, 0x2

    .line 31
    invoke-direct {v2, v5, v6, v6, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 34
    sput-object v2, Lcom/google/android/libraries/places/internal/zzbso;->zzc:Lcom/google/android/libraries/places/internal/zzbso;

    .line 36
    new-instance v5, Lcom/google/android/libraries/places/internal/zzbso;

    .line 38
    const-string v6, "FLOW_CONTROL_ERROR"

    .line 40
    const/4 v7, 0x3

    .line 41
    invoke-direct {v5, v6, v7, v7, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 44
    sput-object v5, Lcom/google/android/libraries/places/internal/zzbso;->zzd:Lcom/google/android/libraries/places/internal/zzbso;

    .line 46
    move-object v6, v4

    .line 47
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbso;

    .line 49
    const-string v7, "SETTINGS_TIMEOUT"

    .line 51
    const/4 v8, 0x4

    .line 52
    invoke-direct {v4, v7, v8, v8, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 55
    sput-object v4, Lcom/google/android/libraries/places/internal/zzbso;->zze:Lcom/google/android/libraries/places/internal/zzbso;

    .line 57
    move-object v7, v5

    .line 58
    new-instance v5, Lcom/google/android/libraries/places/internal/zzbso;

    .line 60
    const-string v8, "STREAM_CLOSED"

    .line 62
    const/4 v9, 0x5

    .line 63
    invoke-direct {v5, v8, v9, v9, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 66
    sput-object v5, Lcom/google/android/libraries/places/internal/zzbso;->zzf:Lcom/google/android/libraries/places/internal/zzbso;

    .line 68
    move-object v8, v6

    .line 69
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbso;

    .line 71
    const-string v9, "FRAME_SIZE_ERROR"

    .line 73
    const/4 v10, 0x6

    .line 74
    invoke-direct {v6, v9, v10, v10, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 77
    sput-object v6, Lcom/google/android/libraries/places/internal/zzbso;->zzg:Lcom/google/android/libraries/places/internal/zzbso;

    .line 79
    move-object v9, v7

    .line 80
    new-instance v7, Lcom/google/android/libraries/places/internal/zzbso;

    .line 82
    const-string v10, "REFUSED_STREAM"

    .line 84
    const/4 v11, 0x7

    .line 85
    invoke-direct {v7, v10, v11, v11, v1}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 88
    sput-object v7, Lcom/google/android/libraries/places/internal/zzbso;->zzh:Lcom/google/android/libraries/places/internal/zzbso;

    .line 90
    move-object v1, v8

    .line 91
    new-instance v8, Lcom/google/android/libraries/places/internal/zzbso;

    .line 93
    const/16 v10, 0x8

    .line 95
    sget-object v11, Lcom/google/android/libraries/places/internal/zzbng;->zzb:Lcom/google/android/libraries/places/internal/zzbng;

    .line 97
    const-string v12, "CANCEL"

    .line 99
    invoke-direct {v8, v12, v10, v10, v11}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 102
    sput-object v8, Lcom/google/android/libraries/places/internal/zzbso;->zzi:Lcom/google/android/libraries/places/internal/zzbso;

    .line 104
    move-object v10, v9

    .line 105
    new-instance v9, Lcom/google/android/libraries/places/internal/zzbso;

    .line 107
    const-string v11, "COMPRESSION_ERROR"

    .line 109
    const/16 v12, 0x9

    .line 111
    invoke-direct {v9, v11, v12, v12, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 114
    sput-object v9, Lcom/google/android/libraries/places/internal/zzbso;->zzj:Lcom/google/android/libraries/places/internal/zzbso;

    .line 116
    move-object v11, v10

    .line 117
    new-instance v10, Lcom/google/android/libraries/places/internal/zzbso;

    .line 119
    const-string v12, "CONNECT_ERROR"

    .line 121
    const/16 v13, 0xa

    .line 123
    invoke-direct {v10, v12, v13, v13, v3}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 126
    sput-object v10, Lcom/google/android/libraries/places/internal/zzbso;->zzk:Lcom/google/android/libraries/places/internal/zzbso;

    .line 128
    move-object v3, v11

    .line 129
    new-instance v11, Lcom/google/android/libraries/places/internal/zzbso;

    .line 131
    sget-object v12, Lcom/google/android/libraries/places/internal/zzbng;->zzf:Lcom/google/android/libraries/places/internal/zzbng;

    .line 133
    const-string v13, "Bandwidth exhausted"

    .line 135
    invoke-virtual {v12, v13}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 138
    move-result-object v12

    .line 139
    const-string v13, "ENHANCE_YOUR_CALM"

    .line 141
    const/16 v14, 0xb

    .line 143
    invoke-direct {v11, v13, v14, v14, v12}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 146
    sput-object v11, Lcom/google/android/libraries/places/internal/zzbso;->zzl:Lcom/google/android/libraries/places/internal/zzbso;

    .line 148
    new-instance v12, Lcom/google/android/libraries/places/internal/zzbso;

    .line 150
    sget-object v13, Lcom/google/android/libraries/places/internal/zzbng;->zze:Lcom/google/android/libraries/places/internal/zzbng;

    .line 152
    const-string v14, "Permission denied as protocol is not secure enough to call"

    .line 154
    invoke-virtual {v13, v14}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 157
    move-result-object v13

    .line 158
    const-string v14, "INADEQUATE_SECURITY"

    .line 160
    move/from16 v16, v15

    .line 162
    const/16 v15, 0xc

    .line 164
    invoke-direct {v12, v14, v15, v15, v13}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 167
    sput-object v12, Lcom/google/android/libraries/places/internal/zzbso;->zzm:Lcom/google/android/libraries/places/internal/zzbso;

    .line 169
    new-instance v13, Lcom/google/android/libraries/places/internal/zzbso;

    .line 171
    const/16 v14, 0xd

    .line 173
    sget-object v15, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 175
    move-object/from16 v17, v0

    .line 177
    const-string v0, "HTTP_1_1_REQUIRED"

    .line 179
    invoke-direct {v13, v0, v14, v14, v15}, Lcom/google/android/libraries/places/internal/zzbso;-><init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V

    .line 182
    sput-object v13, Lcom/google/android/libraries/places/internal/zzbso;->zzn:Lcom/google/android/libraries/places/internal/zzbso;

    .line 184
    move-object/from16 v0, v17

    .line 186
    filled-new-array/range {v0 .. v13}, [Lcom/google/android/libraries/places/internal/zzbso;

    .line 189
    move-result-object v0

    .line 190
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbso;->zzr:[Lcom/google/android/libraries/places/internal/zzbso;

    .line 192
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbso;->values()[Lcom/google/android/libraries/places/internal/zzbso;

    .line 195
    move-result-object v0

    .line 196
    array-length v1, v0

    .line 197
    add-int/lit8 v2, v1, -0x1

    .line 199
    aget-object v2, v0, v2

    .line 201
    iget v2, v2, Lcom/google/android/libraries/places/internal/zzbso;->zzp:I

    .line 203
    int-to-long v2, v2

    .line 204
    long-to-int v2, v2

    .line 205
    add-int/lit8 v2, v2, 0x1

    .line 207
    new-array v2, v2, [Lcom/google/android/libraries/places/internal/zzbso;

    .line 209
    const/4 v14, 0x0

    .line 210
    :goto_0
    if-ge v14, v1, :cond_0

    .line 212
    aget-object v3, v0, v14

    .line 214
    iget v4, v3, Lcom/google/android/libraries/places/internal/zzbso;->zzp:I

    .line 216
    int-to-long v4, v4

    .line 217
    long-to-int v4, v4

    .line 218
    aput-object v3, v2, v4

    .line 220
    add-int/lit8 v14, v14, 0x1

    .line 222
    goto :goto_0

    .line 223
    :cond_0
    sput-object v2, Lcom/google/android/libraries/places/internal/zzbso;->zzo:[Lcom/google/android/libraries/places/internal/zzbso;

    .line 225
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILcom/google/android/libraries/places/internal/zzbng;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzbso;->zzp:I

    .line 6
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    const-string p2, "HTTP/2 error code: "

    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p4}, Lcom/google/android/libraries/places/internal/zzbng;->zzh()Ljava/lang/String;

    .line 23
    move-result-object p2

    .line 24
    if-eqz p2, :cond_0

    .line 26
    invoke-virtual {p4}, Lcom/google/android/libraries/places/internal/zzbng;->zzh()Ljava/lang/String;

    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 33
    move-result p3

    .line 34
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    add-int/lit8 p3, p3, 0x2

    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 43
    move-result v0

    .line 44
    add-int/2addr v0, p3

    .line 45
    new-instance p3, Ljava/lang/StringBuilder;

    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 49
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 52
    const-string v0, " ("

    .line 54
    const-string v1, ")"

    .line 56
    invoke-static {p3, p1, v0, p2, v1}, Landroidx/fragment/app/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    :cond_0
    invoke-virtual {p4, p1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbso;->zzq:Lcom/google/android/libraries/places/internal/zzbng;

    .line 66
    return-void
.end method

.method public static values()[Lcom/google/android/libraries/places/internal/zzbso;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbso;->zzr:[Lcom/google/android/libraries/places/internal/zzbso;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/internal/zzbso;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/internal/zzbso;

    .line 9
    return-object v0
.end method

.method public static zza(J)Lcom/google/android/libraries/places/internal/zzbng;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbso;->zzo:[Lcom/google/android/libraries/places/internal/zzbso;

    .line 3
    array-length v1, v0

    .line 4
    int-to-long v1, v1

    .line 5
    cmp-long v1, p0, v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-gez v1, :cond_1

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    cmp-long v1, p0, v3

    .line 14
    if-gez v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    long-to-int v1, p0

    .line 18
    aget-object v2, v0, v1

    .line 20
    :cond_1
    :goto_0
    if-nez v2, :cond_2

    .line 22
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbso;->zzc:Lcom/google/android/libraries/places/internal/zzbso;

    .line 24
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbso;->zzq:Lcom/google/android/libraries/places/internal/zzbng;

    .line 26
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzg()Lcom/google/android/libraries/places/internal/zzbnd;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbnd;->zza()I

    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zza(I)Lcom/google/android/libraries/places/internal/zzbng;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 45
    move-result v1

    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    add-int/lit8 v1, v1, 0x20

    .line 50
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 53
    const-string v1, "Unrecognized HTTP/2 error code: "

    .line 55
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v2, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_2
    iget-object p0, v2, Lcom/google/android/libraries/places/internal/zzbso;->zzq:Lcom/google/android/libraries/places/internal/zzbng;

    .line 72
    return-object p0
.end method
