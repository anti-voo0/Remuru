.class abstract Lcom/google/android/libraries/places/internal/zzqt;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzrr;


# instance fields
.field private final zza:Ljava/util/UUID;

.field private final zzb:Ljava/lang/String;

.field private final zzc:Ljava/lang/String;

.field private zzd:Ljava/lang/Thread;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/UUID;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzrp;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzc:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcom/google/android/libraries/places/internal/zzqt;->zza:Ljava/util/UUID;

    .line 11
    iput-object p6, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzb:Ljava/lang/String;

    .line 13
    iget-object p1, p7, Lcom/google/android/libraries/places/internal/zzrp;->zzc:Lcom/google/android/libraries/places/internal/zzsa;

    .line 15
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzd:Ljava/lang/Thread;

    .line 21
    return-void
.end method

.method public static zzf(Ljava/util/UUID;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 4
    move-result-wide v0

    .line 5
    const/4 p0, 0x1

    .line 6
    ushr-long/2addr v0, p0

    .line 7
    const/16 p0, 0x24

    .line 9
    invoke-static {v0, v1, p0}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    const-string v0, "tk-trace-id: "

    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final close()V
    .locals 6

    .prologue
    .line 1
    sget v0, Lcom/google/android/libraries/places/internal/zzrd;->zzb:I

    .line 3
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzrd;->zzd()Lcom/google/android/libraries/places/internal/zzrp;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzrp;->zzb:Lcom/google/android/libraries/places/internal/zzrr;

    .line 9
    if-eqz v1, :cond_1

    .line 11
    if-ne p0, v1, :cond_0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1}, Lcom/google/android/libraries/places/internal/zzrd;->zzc(Lcom/google/android/libraries/places/internal/zzrp;Lcom/google/android/libraries/places/internal/zzrr;)Lcom/google/android/libraries/places/internal/zzrr;

    .line 17
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzd:Ljava/lang/Thread;

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-interface {p0}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v1}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/google/android/libraries/places/internal/zzrb;

    .line 30
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 37
    move-result v3

    .line 38
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 45
    move-result v4

    .line 46
    add-int/lit8 v3, v3, 0x4f

    .line 48
    add-int/2addr v3, v4

    .line 49
    new-instance v4, Ljava/lang/StringBuilder;

    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 53
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 56
    const-string v3, "Tried to end span "

    .line 58
    const-string v5, ", but that span is not the current span. The current span is "

    .line 60
    invoke-static {v4, v3, v0, v5, v1}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    const-string v0, "."

    .line 65
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    invoke-direct {v2, v0}, Lcom/google/android/libraries/places/internal/zzrb;-><init>(Ljava/lang/String;)V

    .line 75
    throw v2

    .line 76
    :cond_1
    invoke-interface {p0}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    new-instance v1, Lcom/google/android/libraries/places/internal/zzra;

    .line 82
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 89
    move-result v2

    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    .line 92
    add-int/lit8 v2, v2, 0x65

    .line 94
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 97
    const-string v2, "Tried to end ["

    .line 99
    const-string v4, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."

    .line 101
    invoke-static {v3, v2, v0, v4}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    move-result-object v0

    .line 105
    invoke-direct {v1, v0}, Lcom/google/android/libraries/places/internal/zzra;-><init>(Ljava/lang/String;)V

    .line 108
    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 12

    .prologue
    .line 1
    sget v0, Lcom/google/android/libraries/places/internal/zzrd;->zzb:I

    .line 3
    const/4 v0, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, v0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {v1}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 17
    move-result v1

    .line 18
    add-int/2addr v3, v1

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 21
    move-object v1, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v1, 0xfa

    .line 25
    if-le v2, v1, :cond_a

    .line 27
    add-int/lit8 v1, v2, -0x1

    .line 29
    new-array v5, v2, [Ljava/lang/String;

    .line 31
    move-object v6, p0

    .line 32
    :goto_1
    if-ltz v1, :cond_1

    .line 34
    invoke-interface {v6}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 37
    move-result-object v7

    .line 38
    aput-object v7, v5, v1

    .line 40
    invoke-interface {v6}, Lcom/google/android/libraries/places/internal/zzrr;->zzb()Lcom/google/android/libraries/places/internal/zzrr;

    .line 43
    add-int/lit8 v1, v1, -0x1

    .line 45
    move-object v6, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance v1, Lcom/google/common/collect/m6$b;

    .line 49
    invoke-direct {v1}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 52
    invoke-static {v5}, Lcom/google/common/collect/y6;->F([Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {v6}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 59
    move-result-object v6

    .line 60
    move v7, v0

    .line 61
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_2

    .line 67
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v8

    .line 71
    add-int/lit8 v9, v7, 0x1

    .line 73
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v7

    .line 77
    invoke-virtual {v1, v8, v7}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 80
    move v7, v9

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {v1}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 89
    move-result v6

    .line 90
    shr-int/lit8 v7, v2, 0x2

    .line 92
    if-le v6, v7, :cond_3

    .line 94
    :goto_3
    move-object v1, v4

    .line 95
    goto :goto_5

    .line 96
    :cond_3
    add-int/lit8 v6, v2, 0x1

    .line 98
    new-array v6, v6, [I

    .line 100
    move v8, v0

    .line 101
    :goto_4
    if-ge v8, v2, :cond_4

    .line 103
    aget-object v9, v5, v8

    .line 105
    invoke-virtual {v1, v9}, Lcom/google/common/collect/m6;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    move-result-object v9

    .line 109
    check-cast v9, Ljava/lang/Integer;

    .line 111
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 114
    move-result v9

    .line 115
    aput v9, v6, v8

    .line 117
    add-int/lit8 v8, v8, 0x1

    .line 119
    goto :goto_4

    .line 120
    :cond_4
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 123
    move-result v1

    .line 124
    aput v1, v6, v2

    .line 126
    invoke-static {v6}, Lcom/google/android/libraries/places/internal/zzro;->zza([I)Lcom/google/android/libraries/places/internal/zzro;

    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzro;->zzd()Lcom/google/android/libraries/places/internal/zzrn;

    .line 133
    move-result-object v1

    .line 134
    iget v6, v1, Lcom/google/android/libraries/places/internal/zzrn;->zzc:I

    .line 136
    iget v8, v1, Lcom/google/android/libraries/places/internal/zzrn;->zzb:I

    .line 138
    iget v9, v1, Lcom/google/android/libraries/places/internal/zzrn;->zza:I

    .line 140
    sub-int/2addr v8, v9

    .line 141
    mul-int/2addr v8, v6

    .line 142
    if-ge v8, v7, :cond_5

    .line 144
    goto :goto_3

    .line 145
    :cond_5
    :goto_5
    const-string v6, ""

    .line 147
    if-nez v1, :cond_6

    .line 149
    goto :goto_7

    .line 150
    :cond_6
    iget v7, v1, Lcom/google/android/libraries/places/internal/zzrn;->zza:I

    .line 152
    const-string v8, " -> "

    .line 154
    if-lez v7, :cond_7

    .line 156
    invoke-static {v5, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 159
    move-result-object v9

    .line 160
    invoke-static {v8, v9}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    move-result-object v9

    .line 164
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 167
    move-result-object v9

    .line 168
    invoke-virtual {v9, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    move-result-object v9

    .line 172
    goto :goto_6

    .line 173
    :cond_7
    move-object v9, v6

    .line 174
    :goto_6
    iget v10, v1, Lcom/google/android/libraries/places/internal/zzrn;->zzb:I

    .line 176
    iget v1, v1, Lcom/google/android/libraries/places/internal/zzrn;->zzc:I

    .line 178
    invoke-static {v10, v7, v1, v7}, Landroidx/compose/foundation/text/u4;->a(IIII)I

    .line 181
    move-result v11

    .line 182
    if-ge v11, v2, :cond_8

    .line 184
    invoke-static {v5, v11, v2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 187
    move-result-object v2

    .line 188
    invoke-static {v8, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    move-result-object v2

    .line 192
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v8, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    move-result-object v6

    .line 200
    :cond_8
    invoke-static {v5, v7, v10}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 203
    move-result-object v2

    .line 204
    invoke-static {v8, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    move-result-object v2

    .line 208
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    move-result-object v1

    .line 212
    filled-new-array {v9, v2, v1, v6}, [Ljava/lang/Object;

    .line 215
    move-result-object v1

    .line 216
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 218
    const-string v5, "%s{%s}x%d%s"

    .line 220
    invoke-static {v2, v5, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    move-result-object v6

    .line 224
    :goto_7
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 227
    move-result v1

    .line 228
    if-eqz v1, :cond_9

    .line 230
    goto :goto_8

    .line 231
    :cond_9
    return-object v6

    .line 232
    :cond_a
    :goto_8
    new-array v1, v3, [C

    .line 234
    move-object v2, p0

    .line 235
    :goto_9
    if-eqz v2, :cond_b

    .line 237
    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 244
    move-result v5

    .line 245
    sub-int/2addr v3, v5

    .line 246
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 249
    move-result v5

    .line 250
    invoke-virtual {v2, v0, v5, v1, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 253
    move-object v2, v4

    .line 254
    goto :goto_9

    .line 255
    :cond_b
    new-instance v0, Ljava/lang/String;

    .line 257
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 260
    return-object v0
.end method

.method public final zza()Ljava/lang/Thread;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzd:Ljava/lang/Thread;

    .line 3
    return-object v0
.end method

.method public final zzb()Lcom/google/android/libraries/places/internal/zzrr;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final zzc()Ljava/util/UUID;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzqt;->zza:Ljava/util/UUID;

    .line 3
    return-object v0
.end method

.method public final zzd()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzb:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final zze()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzqt;->zzc:Ljava/lang/String;

    .line 3
    return-object v0
.end method
