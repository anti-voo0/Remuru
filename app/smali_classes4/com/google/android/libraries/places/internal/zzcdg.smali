.class final Lcom/google/android/libraries/places/internal/zzcdg;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbme;


# static fields
.field private static final zza:Ljava/lang/ThreadLocal;


# instance fields
.field private final zzb:Lcom/google/android/libraries/places/internal/zzbfb;

.field private final zzc:Lcom/google/android/libraries/places/internal/zzbet;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 3
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcdg;->zza:Ljava/lang/ThreadLocal;

    .line 8
    return-void
.end method

.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbet;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string p2, "defaultInstance cannot be null"

    .line 6
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-object p2, p1

    .line 10
    check-cast p2, Lcom/google/android/libraries/places/internal/zzbet;

    .line 12
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzc:Lcom/google/android/libraries/places/internal/zzbet;

    .line 14
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzbet;->zzbp()Lcom/google/android/libraries/places/internal/zzbfb;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzb:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 20
    return-void
.end method


# virtual methods
.method public final bridge synthetic zza(Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbet;

    .line 3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzb:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 5
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcdf;

    .line 7
    invoke-direct {v1, p1, v0}, Lcom/google/android/libraries/places/internal/zzcdf;-><init>(Lcom/google/android/libraries/places/internal/zzbet;Lcom/google/android/libraries/places/internal/zzbfb;)V

    .line 10
    return-object v1
.end method

.method public final bridge synthetic zzb(Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzcdf;

    .line 3
    const-string v1, " != "

    .line 5
    const-string v2, "size inaccurate: "

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/google/android/libraries/places/internal/zzcdf;

    .line 12
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcdf;->zzc()Lcom/google/android/libraries/places/internal/zzbfb;

    .line 15
    move-result-object v3

    .line 16
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzb:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 18
    if-ne v3, v4, :cond_0

    .line 20
    :try_start_0
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcdf;->zzb()Lcom/google/android/libraries/places/internal/zzbet;

    .line 23
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-object p1

    .line 25
    :catch_0
    :cond_0
    :try_start_1
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzbkw;

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    if-eqz v0, :cond_7

    .line 31
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 34
    move-result v0

    .line 35
    if-lez v0, :cond_6

    .line 37
    const/high16 v5, 0x400000

    .line 39
    if-gt v0, v5, :cond_6

    .line 41
    sget-object v5, Lcom/google/android/libraries/places/internal/zzcdg;->zza:Ljava/lang/ThreadLocal;

    .line 43
    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Ljava/lang/ref/Reference;

    .line 49
    if-eqz v6, :cond_1

    .line 51
    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 54
    move-result-object v6

    .line 55
    check-cast v6, [B

    .line 57
    if-eqz v6, :cond_1

    .line 59
    array-length v7, v6

    .line 60
    if-ge v7, v0, :cond_2

    .line 62
    goto :goto_0

    .line 63
    :catch_1
    move-exception p1

    .line 64
    goto/16 :goto_5

    .line 66
    :cond_1
    :goto_0
    new-array v6, v0, [B

    .line 68
    new-instance v7, Ljava/lang/ref/WeakReference;

    .line 70
    invoke-direct {v7, v6}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 73
    invoke-virtual {v5, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 76
    :cond_2
    move v5, v0

    .line 77
    :goto_1
    if-lez v5, :cond_4

    .line 79
    sub-int v7, v0, v5

    .line 81
    invoke-virtual {p1, v6, v7, v5}, Ljava/io/InputStream;->read([BII)I

    .line 84
    move-result v7

    .line 85
    const/4 v8, -0x1

    .line 86
    if-ne v7, v8, :cond_3

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    sub-int/2addr v5, v7

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    :goto_2
    if-nez v5, :cond_5

    .line 93
    invoke-static {v6, v3, v0}, Lcom/google/android/libraries/places/internal/zzbck;->zzG([BII)Lcom/google/android/libraries/places/internal/zzbck;

    .line 96
    move-result-object v0

    .line 97
    goto :goto_3

    .line 98
    :cond_5
    sub-int p1, v0, v5

    .line 100
    new-instance v3, Ljava/lang/RuntimeException;

    .line 102
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 109
    move-result v4

    .line 110
    add-int/lit8 v4, v4, 0x15

    .line 112
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 119
    move-result v5

    .line 120
    add-int/2addr v4, v5

    .line 121
    new-instance v5, Ljava/lang/StringBuilder;

    .line 123
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 126
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    move-result-object p1

    .line 142
    invoke-direct {v3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 145
    throw v3

    .line 146
    :cond_6
    if-nez v0, :cond_7

    .line 148
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzc:Lcom/google/android/libraries/places/internal/zzbet;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 150
    goto :goto_4

    .line 151
    :cond_7
    move-object v0, v4

    .line 152
    :goto_3
    if-nez v0, :cond_8

    .line 154
    const/16 v0, 0x1000

    .line 156
    invoke-static {p1, v0}, Lcom/google/android/libraries/places/internal/zzbck;->zzF(Ljava/io/InputStream;I)Lcom/google/android/libraries/places/internal/zzbck;

    .line 159
    move-result-object v0

    .line 160
    :cond_8
    const p1, 0x7fffffff

    .line 163
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbck;->zzL(I)I

    .line 166
    :try_start_2
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzb:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 168
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcdh;->zza:Lcom/google/android/libraries/places/internal/zzbcx;

    .line 170
    invoke-interface {p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzbfb;->zza(Lcom/google/android/libraries/places/internal/zzbck;Lcom/google/android/libraries/places/internal/zzbcx;)Ljava/lang/Object;

    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbet;
    :try_end_2
    .catch Lcom/google/android/libraries/places/internal/zzbdz; {:try_start_2 .. :try_end_2} :catch_3

    .line 176
    :try_start_3
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/internal/zzbck;->zzb(I)V
    :try_end_3
    .catch Lcom/google/android/libraries/places/internal/zzbdz; {:try_start_3 .. :try_end_3} :catch_2

    .line 179
    :goto_4
    return-object p1

    .line 180
    :catch_2
    move-exception p1

    .line 181
    :try_start_4
    throw p1
    :try_end_4
    .catch Lcom/google/android/libraries/places/internal/zzbdz; {:try_start_4 .. :try_end_4} :catch_3

    .line 182
    :catch_3
    move-exception p1

    .line 183
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 185
    const-string v1, "Invalid protobuf byte sequence"

    .line 187
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 194
    move-result-object p1

    .line 195
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 197
    invoke-direct {v0, p1, v4}, Lcom/google/android/libraries/places/internal/zzbnj;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 200
    throw v0

    .line 201
    :goto_5
    new-instance v0, Ljava/lang/RuntimeException;

    .line 203
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 206
    throw v0
.end method

.method public final zzc()Ljava/lang/Class;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcdg;->zzc:Lcom/google/android/libraries/places/internal/zzbet;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
