.class final Lcom/google/android/libraries/places/internal/zzcbe;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbpr;
.implements Lcom/google/android/libraries/places/internal/zzcaj;
.implements Lcom/google/android/libraries/places/internal/zzcbq;


# static fields
.field static final zza:Z

.field public static final synthetic zzd:I

.field private static final zze:Ljava/util/Map;

.field private static final zzf:Ljava/util/logging/Logger;


# instance fields
.field private zzA:I

.field private zzB:Lcom/google/android/libraries/places/internal/zzcbc;

.field private zzC:Lcom/google/android/libraries/places/internal/zzbik;

.field private zzD:Lcom/google/android/libraries/places/internal/zzbng;

.field private zzE:Z

.field private zzF:Lcom/google/android/libraries/places/internal/zzbsu;

.field private zzG:Z

.field private zzH:Z

.field private final zzI:Ljavax/net/SocketFactory;

.field private zzJ:Ljavax/net/ssl/SSLSocketFactory;

.field private zzK:Ljavax/net/ssl/HostnameVerifier;

.field private zzL:Ljava/net/Socket;

.field private zzM:I

.field private final zzN:Ljava/util/Deque;

.field private final zzO:Lcom/google/android/libraries/places/internal/zzcbw;

.field private zzP:Lcom/google/android/libraries/places/internal/zzbtv;

.field private final zzQ:Ljava/lang/Runnable;

.field private final zzR:I

.field private final zzS:Lcom/google/android/libraries/places/internal/zzcaa;

.field private final zzT:Ljava/util/Map;

.field private final zzU:Lcom/google/android/libraries/places/internal/zzbsv;

.field final zzb:Lcom/google/android/libraries/places/internal/zzbke;
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation
.end field

.field zzc:I
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field private zzg:Ljava/net/Socket;

.field private zzh:Ljavax/net/ssl/SSLSession;

.field private final zzi:Ljava/net/InetSocketAddress;

.field private final zzj:Ljava/lang/String;

.field private final zzk:Ljava/lang/String;

.field private final zzl:Ljava/util/Random;

.field private final zzm:Lcom/google/common/base/s0;

.field private final zzn:I

.field private final zzo:Lcom/google/android/libraries/places/internal/zzcda;

.field private zzp:Lcom/google/android/libraries/places/internal/zzbvt;

.field private zzq:Lcom/google/android/libraries/places/internal/zzcak;

.field private zzr:Lcom/google/android/libraries/places/internal/zzcbs;

.field private final zzs:Ljava/lang/Object;

.field private final zzt:Lcom/google/android/libraries/places/internal/zzbkq;

.field private zzu:I

.field private final zzv:Ljava/util/Map;

.field private final zzw:Ljava/util/concurrent/Executor;

.field private final zzx:Lcom/google/android/libraries/places/internal/zzbzh;

.field private final zzy:Ljava/util/concurrent/ScheduledExecutorService;

.field private final zzz:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/util/EnumMap;

    .line 3
    const-class v1, Lcom/google/android/libraries/places/internal/zzcck;

    .line 5
    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 8
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zza:Lcom/google/android/libraries/places/internal/zzcck;

    .line 10
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 12
    const-string v3, "No error: A GRPC status of OK should have been sent"

    .line 14
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzb:Lcom/google/android/libraries/places/internal/zzcck;

    .line 23
    const-string v3, "Protocol error"

    .line 25
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzg:Lcom/google/android/libraries/places/internal/zzcck;

    .line 34
    const-string v3, "Internal error"

    .line 36
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzh:Lcom/google/android/libraries/places/internal/zzcck;

    .line 45
    const-string v3, "Flow control error"

    .line 47
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzi:Lcom/google/android/libraries/places/internal/zzcck;

    .line 56
    const-string v3, "Stream closed"

    .line 58
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzj:Lcom/google/android/libraries/places/internal/zzcck;

    .line 67
    const-string v3, "Frame too large"

    .line 69
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzk:Lcom/google/android/libraries/places/internal/zzcck;

    .line 78
    sget-object v3, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 80
    const-string v4, "Refused stream"

    .line 82
    invoke-virtual {v3, v4}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzl:Lcom/google/android/libraries/places/internal/zzcck;

    .line 91
    sget-object v3, Lcom/google/android/libraries/places/internal/zzbng;->zzb:Lcom/google/android/libraries/places/internal/zzbng;

    .line 93
    const-string v4, "Cancelled"

    .line 95
    invoke-virtual {v3, v4}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzm:Lcom/google/android/libraries/places/internal/zzcck;

    .line 104
    const-string v3, "Compression error"

    .line 106
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v0, v1, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzn:Lcom/google/android/libraries/places/internal/zzcck;

    .line 115
    const-string v3, "Connect error"

    .line 117
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0, v1, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzo:Lcom/google/android/libraries/places/internal/zzcck;

    .line 126
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzf:Lcom/google/android/libraries/places/internal/zzbng;

    .line 128
    const-string v3, "Enhance your calm"

    .line 130
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v0, v1, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzp:Lcom/google/android/libraries/places/internal/zzcck;

    .line 139
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zze:Lcom/google/android/libraries/places/internal/zzbng;

    .line 141
    const-string v3, "Inadequate security"

    .line 143
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v0, v1, v2}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 153
    move-result-object v0

    .line 154
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcbe;->zze:Ljava/util/Map;

    .line 156
    const-class v0, Lcom/google/android/libraries/places/internal/zzcbe;

    .line 158
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 161
    move-result-object v0

    .line 162
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 165
    move-result-object v0

    .line 166
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcbe;->zzf:Ljava/util/logging/Logger;

    .line 168
    const-string v0, "GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK"

    .line 170
    const/4 v1, 0x0

    .line 171
    invoke-static {v0, v1}, Lcom/google/android/libraries/places/internal/zzbsq;->zzj(Ljava/lang/String;Z)Z

    .line 174
    move-result v0

    .line 175
    sput-boolean v0, Lcom/google/android/libraries/places/internal/zzcbe;->zza:Z

    .line 177
    :try_start_0
    const-string v0, "javax.net.ssl.X509ExtendedTrustManager"

    .line 179
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 182
    move-result-object v0

    .line 183
    const-string v1, "checkServerTrusted"

    .line 185
    const-class v2, [Ljava/security/cert/X509Certificate;

    .line 187
    const-class v3, Ljava/lang/String;

    .line 189
    const-class v4, Ljava/net/Socket;

    .line 191
    filled-new-array {v2, v3, v4}, [Ljava/lang/Class;

    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 198
    :catch_0
    return-void
.end method

.method public constructor <init>(Lcom/google/android/libraries/places/internal/zzcar;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbik;Lcom/google/android/libraries/places/internal/zzbke;Ljava/lang/Runnable;Lcom/google/android/libraries/places/internal/zzbiq;)V
    .locals 4
    .param p4    # Ljava/lang/String;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .param p6    # Lcom/google/android/libraries/places/internal/zzbke;
        .annotation runtime Ltb/h;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object p8, Lcom/google/android/libraries/places/internal/zzbsq;->zzo:Lcom/google/common/base/s0;

    .line 3
    new-instance v0, Lcom/google/android/libraries/places/internal/zzccw;

    .line 5
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzccw;-><init>()V

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance v1, Ljava/util/Random;

    .line 13
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 16
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzl:Ljava/util/Random;

    .line 18
    new-instance v1, Ljava/lang/Object;

    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 25
    new-instance v2, Ljava/util/HashMap;

    .line 27
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 30
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 32
    const/4 v2, 0x0

    .line 33
    iput v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzM:I

    .line 35
    new-instance v2, Ljava/util/LinkedList;

    .line 37
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 40
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 42
    new-instance v2, Lcom/google/android/libraries/places/internal/zzcbd;

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v2, v3}, Lcom/google/android/libraries/places/internal/zzcbd;-><init>([B)V

    .line 48
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzT:Ljava/util/Map;

    .line 50
    new-instance v2, Lcom/google/android/libraries/places/internal/zzcaw;

    .line 52
    invoke-direct {v2, p0}, Lcom/google/android/libraries/places/internal/zzcaw;-><init>(Lcom/google/android/libraries/places/internal/zzcbe;)V

    .line 55
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzU:Lcom/google/android/libraries/places/internal/zzbsv;

    .line 57
    const/16 v2, 0x7530

    .line 59
    iput v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzc:I

    .line 61
    const-string v2, "address"

    .line 63
    invoke-static {p2, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzi:Ljava/net/InetSocketAddress;

    .line 68
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzj:Ljava/lang/String;

    .line 70
    const/high16 p3, 0x400000

    .line 72
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzz:I

    .line 74
    const p3, 0xffff

    .line 77
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzn:I

    .line 79
    iget-object p3, p1, Lcom/google/android/libraries/places/internal/zzcar;->zza:Ljava/util/concurrent/Executor;

    .line 81
    const-string v2, "executor"

    .line 83
    invoke-static {p3, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    check-cast p3, Ljava/util/concurrent/Executor;

    .line 88
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzw:Ljava/util/concurrent/Executor;

    .line 90
    new-instance p3, Lcom/google/android/libraries/places/internal/zzbzh;

    .line 92
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzcar;->zza:Ljava/util/concurrent/Executor;

    .line 94
    invoke-direct {p3, v2}, Lcom/google/android/libraries/places/internal/zzbzh;-><init>(Ljava/util/concurrent/Executor;)V

    .line 97
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzx:Lcom/google/android/libraries/places/internal/zzbzh;

    .line 99
    iget-object p3, p1, Lcom/google/android/libraries/places/internal/zzcar;->zzb:Ljava/util/concurrent/ScheduledExecutorService;

    .line 101
    const-string v2, "scheduledExecutorService"

    .line 103
    invoke-static {p3, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    check-cast p3, Ljava/util/concurrent/ScheduledExecutorService;

    .line 108
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzy:Ljava/util/concurrent/ScheduledExecutorService;

    .line 110
    const/4 p3, 0x3

    .line 111
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 113
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    .line 116
    move-result-object p3

    .line 117
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzI:Ljavax/net/SocketFactory;

    .line 119
    iget-object p3, p1, Lcom/google/android/libraries/places/internal/zzcar;->zzd:Ljavax/net/ssl/SSLSocketFactory;

    .line 121
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzJ:Ljavax/net/ssl/SSLSocketFactory;

    .line 123
    sget-object p3, Lcom/google/android/libraries/places/internal/zzcca;->zza:Lcom/google/android/libraries/places/internal/zzcca;

    .line 125
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzK:Ljavax/net/ssl/HostnameVerifier;

    .line 127
    iget-object p3, p1, Lcom/google/android/libraries/places/internal/zzcar;->zze:Lcom/google/android/libraries/places/internal/zzcbw;

    .line 129
    const-string v2, "connectionSpec"

    .line 131
    invoke-static {p3, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzO:Lcom/google/android/libraries/places/internal/zzcbw;

    .line 136
    const-string p3, "stopwatchFactory"

    .line 138
    invoke-static {p8, p3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    check-cast p8, Lcom/google/common/base/s0;

    .line 143
    iput-object p8, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzm:Lcom/google/common/base/s0;

    .line 145
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzo:Lcom/google/android/libraries/places/internal/zzcda;

    .line 147
    new-instance p3, Ljava/lang/StringBuilder;

    .line 149
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    if-eqz p4, :cond_0

    .line 154
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    const/16 p4, 0x20

    .line 159
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 162
    :cond_0
    const-string p4, "grpc-java-okhttp/1.76.0-SNAPSHOT"

    .line 164
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    move-result-object p3

    .line 171
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzk:Ljava/lang/String;

    .line 173
    iput-object p6, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzb:Lcom/google/android/libraries/places/internal/zzbke;

    .line 175
    const-string p3, "tooManyPingsRunnable"

    .line 177
    invoke-static {p7, p3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    check-cast p7, Ljava/lang/Runnable;

    .line 182
    iput-object p7, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzQ:Ljava/lang/Runnable;

    .line 184
    const p3, 0x7fffffff

    .line 187
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzR:I

    .line 189
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzcar;->zzc:Lcom/google/android/libraries/places/internal/zzbzy;

    .line 191
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbzy;->zza()Lcom/google/android/libraries/places/internal/zzcaa;

    .line 194
    move-result-object p1

    .line 195
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzS:Lcom/google/android/libraries/places/internal/zzcaa;

    .line 197
    const-class p1, Lcom/google/android/libraries/places/internal/zzcbe;

    .line 199
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->toString()Ljava/lang/String;

    .line 202
    move-result-object p2

    .line 203
    invoke-static {p1, p2}, Lcom/google/android/libraries/places/internal/zzbkq;->zza(Ljava/lang/Class;Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbkq;

    .line 206
    move-result-object p1

    .line 207
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzt:Lcom/google/android/libraries/places/internal/zzbkq;

    .line 209
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbik;->zzb()Lcom/google/android/libraries/places/internal/zzbii;

    .line 212
    move-result-object p1

    .line 213
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbsi;->zzb:Lcom/google/android/libraries/places/internal/zzbij;

    .line 215
    invoke-virtual {p1, p2, p5}, Lcom/google/android/libraries/places/internal/zzbii;->zza(Lcom/google/android/libraries/places/internal/zzbij;Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbii;

    .line 218
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbii;->zzc()Lcom/google/android/libraries/places/internal/zzbik;

    .line 221
    move-result-object p1

    .line 222
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzC:Lcom/google/android/libraries/places/internal/zzbik;

    .line 224
    monitor-enter v1

    .line 225
    :try_start_0
    new-instance p1, Lcom/google/android/libraries/places/internal/zzcax;

    .line 227
    invoke-direct {p1, p0}, Lcom/google/android/libraries/places/internal/zzcax;-><init>(Lcom/google/android/libraries/places/internal/zzcbe;)V

    .line 230
    monitor-exit v1

    .line 231
    return-void

    .line 232
    :catchall_0
    move-exception p1

    .line 233
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 234
    throw p1
.end method

.method private final zzab(Lcom/google/android/libraries/places/internal/zzcav;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcau;->zzJ()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const-string v1, "StreamId already assigned"

    .line 17
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 20
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 28
    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzah(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 34
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 37
    move-result-object v0

    .line 38
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 40
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzcau;->zzF(I)V

    .line 43
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzz()Lcom/google/android/libraries/places/internal/zzbmd;

    .line 46
    move-result-object v0

    .line 47
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbmd;->zza:Lcom/google/android/libraries/places/internal/zzbmd;

    .line 49
    if-eq v0, v1, :cond_2

    .line 51
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzz()Lcom/google/android/libraries/places/internal/zzbmd;

    .line 54
    move-result-object v0

    .line 55
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbmd;->zzc:Lcom/google/android/libraries/places/internal/zzbmd;

    .line 57
    if-ne v0, v1, :cond_1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 62
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcak;->zze()V

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzA()Z

    .line 69
    :goto_2
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 71
    const v0, 0x7ffffffd

    .line 74
    if-lt p1, v0, :cond_3

    .line 76
    const p1, 0x7fffffff

    .line 79
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 81
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcck;->zza:Lcom/google/android/libraries/places/internal/zzcck;

    .line 83
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 85
    const-string v2, "Stream ids exhausted"

    .line 87
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 90
    move-result-object v1

    .line 91
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzae(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 94
    return-void

    .line 95
    :cond_3
    add-int/lit8 p1, p1, 0x2

    .line 97
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 99
    return-void
.end method

.method private final zzac()Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 4
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    move-result v2

    .line 8
    if-nez v2, :cond_0

    .line 10
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 12
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 15
    move-result v2

    .line 16
    iget v3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzM:I

    .line 18
    if-ge v2, v3, :cond_0

    .line 20
    invoke-interface {v1}, Ljava/util/Deque;->poll()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/libraries/places/internal/zzcav;

    .line 26
    invoke-direct {p0, v0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzab(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return v0
.end method

.method private static zzad(Lcom/google/android/libraries/places/internal/zzcfk;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzceu;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzceu;-><init>()V

    .line 6
    :cond_0
    const-wide/16 v1, 0x1

    .line 8
    invoke-interface {p0, v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcfk;->zza(Lcom/google/android/libraries/places/internal/zzceu;J)J

    .line 11
    move-result-wide v1

    .line 12
    const-wide/16 v3, -0x1

    .line 14
    cmp-long v1, v1, v3

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzb()J

    .line 21
    move-result-wide v1

    .line 22
    add-long/2addr v1, v3

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzk(J)B

    .line 26
    move-result v1

    .line 27
    const/16 v2, 0xa

    .line 29
    if-ne v1, v2, :cond_0

    .line 31
    const-wide v1, 0x7fffffffffffffffL

    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzq(J)Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    new-instance p0, Ljava/io/EOFException;

    .line 43
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzb()J

    .line 46
    move-result-wide v1

    .line 47
    invoke-virtual {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzn(J)Lcom/google/android/libraries/places/internal/zzcey;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcey;->zzg()Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    move-result-object v0

    .line 59
    const-string v1, "\\n not found: "

    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    invoke-direct {p0, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 68
    throw p0
.end method

.method private final zzae(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 6
    if-nez v1, :cond_0

    .line 8
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 10
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzp:Lcom/google/android/libraries/places/internal/zzbvt;

    .line 12
    invoke-interface {v1, p3}, Lcom/google/android/libraries/places/internal/zzbvt;->zzd(Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto/16 :goto_3

    .line 19
    :cond_0
    :goto_0
    const/4 v1, 0x1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz p2, :cond_1

    .line 23
    iget-boolean v3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzE:Z

    .line 25
    if-nez v3, :cond_1

    .line 27
    iput-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzE:Z

    .line 29
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 31
    new-array v4, v2, [B

    .line 33
    invoke-virtual {v3, v2, p2, v4}, Lcom/google/android/libraries/places/internal/zzcak;->zzj(ILcom/google/android/libraries/places/internal/zzcck;[B)V

    .line 36
    :cond_1
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 38
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 45
    move-result-object p2

    .line 46
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_3

    .line 52
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ljava/util/Map$Entry;

    .line 58
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Ljava/lang/Integer;

    .line 64
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 67
    move-result v4

    .line 68
    if-le v4, p1, :cond_2

    .line 70
    invoke-interface {p2}, Ljava/util/Iterator;->remove()V

    .line 73
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lcom/google/android/libraries/places/internal/zzcav;

    .line 79
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 82
    move-result-object v4

    .line 83
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbpd;->zzb:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 85
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbma;

    .line 87
    invoke-direct {v6}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 90
    invoke-virtual {v4, p3, v5, v2, v6}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 93
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lcom/google/android/libraries/places/internal/zzcav;

    .line 99
    invoke-direct {p0, v3}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 102
    goto :goto_1

    .line 103
    :cond_3
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 105
    invoke-interface {p1}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 108
    move-result-object p2

    .line 109
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 115
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Lcom/google/android/libraries/places/internal/zzcav;

    .line 121
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 124
    move-result-object v3

    .line 125
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbpd;->zzd:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 127
    new-instance v5, Lcom/google/android/libraries/places/internal/zzbma;

    .line 129
    invoke-direct {v5}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 132
    invoke-virtual {v3, p3, v4, v1, v5}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 135
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 138
    goto :goto_2

    .line 139
    :cond_4
    invoke-interface {p1}, Ljava/util/Collection;->clear()V

    .line 142
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzaf()V

    .line 145
    monitor-exit v0

    .line 146
    return-void

    .line 147
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    throw p1
.end method

.method private final zzaf()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_4

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzG:Z

    .line 24
    if-nez v0, :cond_4

    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzG:Z

    .line 29
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzP:Lcom/google/android/libraries/places/internal/zzbtv;

    .line 31
    if-eqz v1, :cond_1

    .line 33
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbtv;->zzd()V

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzF:Lcom/google/android/libraries/places/internal/zzbsu;

    .line 38
    if-eqz v1, :cond_2

    .line 40
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzai()Lcom/google/android/libraries/places/internal/zzbng;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/internal/zzbsu;->zzc(Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 47
    const/4 v1, 0x0

    .line 48
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzF:Lcom/google/android/libraries/places/internal/zzbsu;

    .line 50
    :cond_2
    iget-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzE:Z

    .line 52
    if-nez v1, :cond_3

    .line 54
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzE:Z

    .line 56
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 58
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zza:Lcom/google/android/libraries/places/internal/zzcck;

    .line 60
    const/4 v2, 0x0

    .line 61
    new-array v3, v2, [B

    .line 63
    invoke-virtual {v0, v2, v1, v3}, Lcom/google/android/libraries/places/internal/zzcak;->zzj(ILcom/google/android/libraries/places/internal/zzcck;[B)V

    .line 66
    :cond_3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 68
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcak;->close()V

    .line 71
    :cond_4
    :goto_0
    return-void
.end method

.method private final zzag(Lcom/google/android/libraries/places/internal/zzcav;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzH:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 16
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    iput-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzH:Z

    .line 24
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzP:Lcom/google/android/libraries/places/internal/zzbtv;

    .line 26
    if-eqz v0, :cond_0

    .line 28
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbtv;->zzc()V

    .line 31
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbnx;->zzi()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzU:Lcom/google/android/libraries/places/internal/zzbsv;

    .line 39
    invoke-virtual {v0, p1, v1}, Lcom/google/android/libraries/places/internal/zzbsv;->zza(Ljava/lang/Object;Z)V

    .line 42
    :cond_1
    return-void
.end method

.method private final zzah(Lcom/google/android/libraries/places/internal/zzcav;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzH:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iput-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzH:Z

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzP:Lcom/google/android/libraries/places/internal/zzbtv;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbtv;->zzb()V

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbnx;->zzi()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzU:Lcom/google/android/libraries/places/internal/zzbsv;

    .line 23
    invoke-virtual {v0, p1, v1}, Lcom/google/android/libraries/places/internal/zzbsv;->zza(Ljava/lang/Object;Z)V

    .line 26
    :cond_1
    return-void
.end method

.method private final zzai()Lcom/google/android/libraries/places/internal/zzbng;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 14
    const-string v2, "Connection closed"

    .line 16
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 19
    move-result-object v1

    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method static zzq(Lcom/google/android/libraries/places/internal/zzcck;)Lcom/google/android/libraries/places/internal/zzbng;
    .locals 3
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcbe;->zze:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbng;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 14
    iget p0, p0, Lcom/google/android/libraries/places/internal/zzcck;->zzs:I

    .line 16
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    move-result v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    add-int/lit8 v1, v1, 0x1a

    .line 28
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 31
    const-string v1, "Unknown http2 error code: "

    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method static synthetic zzv()Ljava/util/logging/Logger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcbe;->zzf:Ljava/util/logging/Logger;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzt:Lcom/google/android/libraries/places/internal/zzbkq;

    .line 7
    const-string v2, "logId"

    .line 9
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbkq;->zzc()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {v0, v2, v3, v4}, Lcom/google/common/base/b0$b;->e(Ljava/lang/String;J)Lcom/google/common/base/b0$b;

    .line 16
    const-string v1, "address"

    .line 18
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzi:Ljava/net/InetSocketAddress;

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 23
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method final synthetic zzA()Ljava/net/InetSocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzi:Ljava/net/InetSocketAddress;

    .line 3
    return-object v0
.end method

.method final synthetic zzB()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzn:I

    .line 3
    return v0
.end method

.method final synthetic zzC()Lcom/google/android/libraries/places/internal/zzcda;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzo:Lcom/google/android/libraries/places/internal/zzcda;

    .line 3
    return-object v0
.end method

.method final synthetic zzD()Lcom/google/android/libraries/places/internal/zzbvt;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzp:Lcom/google/android/libraries/places/internal/zzbvt;

    .line 3
    return-object v0
.end method

.method final synthetic zzE()Lcom/google/android/libraries/places/internal/zzcak;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 3
    return-object v0
.end method

.method final synthetic zzF()Lcom/google/android/libraries/places/internal/zzcbs;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzr:Lcom/google/android/libraries/places/internal/zzcbs;

    .line 3
    return-object v0
.end method

.method final synthetic zzG()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method final synthetic zzH()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method final synthetic zzI()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzw:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method final synthetic zzJ()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzA:I

    .line 3
    return v0
.end method

.method final synthetic zzK(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzA:I

    .line 3
    return-void
.end method

.method final synthetic zzL()Lcom/google/android/libraries/places/internal/zzcbc;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzB:Lcom/google/android/libraries/places/internal/zzcbc;

    .line 3
    return-object v0
.end method

.method final synthetic zzM(Lcom/google/android/libraries/places/internal/zzcbc;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzB:Lcom/google/android/libraries/places/internal/zzcbc;

    .line 3
    return-void
.end method

.method final synthetic zzN()Lcom/google/android/libraries/places/internal/zzbik;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzC:Lcom/google/android/libraries/places/internal/zzbik;

    .line 3
    return-object v0
.end method

.method final synthetic zzO(Lcom/google/android/libraries/places/internal/zzbik;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzC:Lcom/google/android/libraries/places/internal/zzbik;

    .line 3
    return-void
.end method

.method final synthetic zzP()Lcom/google/android/libraries/places/internal/zzbng;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 3
    return-object v0
.end method

.method final synthetic zzQ()Lcom/google/android/libraries/places/internal/zzbsu;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzF:Lcom/google/android/libraries/places/internal/zzbsu;

    .line 3
    return-object v0
.end method

.method final synthetic zzR(Lcom/google/android/libraries/places/internal/zzbsu;)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzF:Lcom/google/android/libraries/places/internal/zzbsu;

    .line 4
    return-void
.end method

.method final synthetic zzS()Ljavax/net/SocketFactory;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzI:Ljavax/net/SocketFactory;

    .line 3
    return-object v0
.end method

.method final synthetic zzT()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzJ:Ljavax/net/ssl/SSLSocketFactory;

    .line 3
    return-object v0
.end method

.method final synthetic zzU()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzK:Ljavax/net/ssl/HostnameVerifier;

    .line 3
    return-object v0
.end method

.method final synthetic zzV(Ljava/net/Socket;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzL:Ljava/net/Socket;

    .line 3
    return-void
.end method

.method final synthetic zzW(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzM:I

    .line 3
    return-void
.end method

.method final synthetic zzX()Lcom/google/android/libraries/places/internal/zzcbw;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzO:Lcom/google/android/libraries/places/internal/zzcbw;

    .line 3
    return-object v0
.end method

.method final synthetic zzY()Lcom/google/android/libraries/places/internal/zzbtv;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzP:Lcom/google/android/libraries/places/internal/zzbtv;

    .line 3
    return-object v0
.end method

.method final synthetic zzZ()Ljava/lang/Runnable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzQ:Ljava/lang/Runnable;

    .line 3
    return-object v0
.end method

.method final synthetic zzaa()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzR:I

    .line 3
    return v0
.end method

.method public final zzao(Lcom/google/android/libraries/places/internal/zzbvt;)Ljava/lang/Runnable;
    .locals 7

    .prologue
    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbvt;

    .line 8
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzp:Lcom/google/android/libraries/places/internal/zzbvt;

    .line 10
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzx:Lcom/google/android/libraries/places/internal/zzbzh;

    .line 12
    const/16 v0, 0x2710

    .line 14
    invoke-static {p1, p0, v0}, Lcom/google/android/libraries/places/internal/zzcai;->zza(Lcom/google/android/libraries/places/internal/zzbzh;Lcom/google/android/libraries/places/internal/zzcaj;I)Lcom/google/android/libraries/places/internal/zzcai;

    .line 17
    move-result-object v5

    .line 18
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzcfa;->zzd(Lcom/google/android/libraries/places/internal/zzcfi;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzo:Lcom/google/android/libraries/places/internal/zzcda;

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-interface {v0, p1, v1}, Lcom/google/android/libraries/places/internal/zzcda;->zzb(Lcom/google/android/libraries/places/internal/zzcev;Z)Lcom/google/android/libraries/places/internal/zzccn;

    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcag;

    .line 31
    invoke-direct {v0, v5, p1}, Lcom/google/android/libraries/places/internal/zzcag;-><init>(Lcom/google/android/libraries/places/internal/zzcai;Lcom/google/android/libraries/places/internal/zzccn;)V

    .line 34
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 36
    monitor-enter p1

    .line 37
    :try_start_0
    new-instance v2, Lcom/google/android/libraries/places/internal/zzcak;

    .line 39
    invoke-direct {v2, p0, v0}, Lcom/google/android/libraries/places/internal/zzcak;-><init>(Lcom/google/android/libraries/places/internal/zzcaj;Lcom/google/android/libraries/places/internal/zzccn;)V

    .line 42
    iput-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 44
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcbs;

    .line 46
    invoke-direct {v0, p0, v2}, Lcom/google/android/libraries/places/internal/zzcbs;-><init>(Lcom/google/android/libraries/places/internal/zzcbq;Lcom/google/android/libraries/places/internal/zzccn;)V

    .line 49
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzr:Lcom/google/android/libraries/places/internal/zzcbs;

    .line 51
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 52
    new-instance v3, Ljava/util/concurrent/CountDownLatch;

    .line 54
    invoke-direct {v3, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 57
    new-instance v6, Ljava/util/concurrent/CountDownLatch;

    .line 59
    invoke-direct {v6, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 62
    new-instance v4, Ljava/util/concurrent/CyclicBarrier;

    .line 64
    const/4 p1, 0x2

    .line 65
    invoke-direct {v4, p1}, Ljava/util/concurrent/CyclicBarrier;-><init>(I)V

    .line 68
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzx:Lcom/google/android/libraries/places/internal/zzbzh;

    .line 70
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcaz;

    .line 72
    move-object v2, p0

    .line 73
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzcaz;-><init>(Lcom/google/android/libraries/places/internal/zzcbe;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/CyclicBarrier;Lcom/google/android/libraries/places/internal/zzcai;Ljava/util/concurrent/CountDownLatch;)V

    .line 76
    invoke-virtual {p1, v1}, Lcom/google/android/libraries/places/internal/zzbzh;->execute(Ljava/lang/Runnable;)V

    .line 79
    iget-object p1, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzw:Ljava/util/concurrent/Executor;

    .line 81
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcba;

    .line 83
    invoke-direct {v0, p0, v4, v6}, Lcom/google/android/libraries/places/internal/zzcba;-><init>(Lcom/google/android/libraries/places/internal/zzcbe;Ljava/util/concurrent/CyclicBarrier;Ljava/util/concurrent/CountDownLatch;)V

    .line 86
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 89
    :try_start_1
    iget-object p1, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 91
    monitor-enter p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    :try_start_2
    iget-object v0, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 94
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcak;->zzd()V

    .line 97
    new-instance v0, Lcom/google/android/libraries/places/internal/zzccz;

    .line 99
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzccz;-><init>()V

    .line 102
    iget v1, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzn:I

    .line 104
    const/4 v4, 0x7

    .line 105
    const/4 v5, 0x0

    .line 106
    invoke-virtual {v0, v4, v5, v1}, Lcom/google/android/libraries/places/internal/zzccz;->zza(III)Lcom/google/android/libraries/places/internal/zzccz;

    .line 109
    iget-object v1, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 111
    invoke-virtual {v1, v0}, Lcom/google/android/libraries/places/internal/zzcak;->zzi(Lcom/google/android/libraries/places/internal/zzccz;)V

    .line 114
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 115
    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 118
    iget-object p1, v2, Lcom/google/android/libraries/places/internal/zzcbe;->zzx:Lcom/google/android/libraries/places/internal/zzbzh;

    .line 120
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcbb;

    .line 122
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/internal/zzcbb;-><init>(Lcom/google/android/libraries/places/internal/zzcbe;)V

    .line 125
    invoke-virtual {p1, v0}, Lcom/google/android/libraries/places/internal/zzbzh;->execute(Ljava/lang/Runnable;)V

    .line 128
    const/4 p1, 0x0

    .line 129
    return-object p1

    .line 130
    :catchall_0
    move-exception v0

    .line 131
    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 132
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 133
    :catchall_1
    move-exception v0

    .line 134
    move-object p1, v0

    .line 135
    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 138
    throw p1

    .line 139
    :catchall_2
    move-exception v0

    .line 140
    move-object v2, p0

    .line 141
    :goto_0
    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 142
    throw v0

    .line 143
    :catchall_3
    move-exception v0

    .line 144
    goto :goto_0
.end method

.method public final bridge synthetic zzb(Lcom/google/android/libraries/places/internal/zzbmf;Lcom/google/android/libraries/places/internal/zzbma;Lcom/google/android/libraries/places/internal/zzbio;[Lcom/google/android/libraries/places/internal/zzbja;)Lcom/google/android/libraries/places/internal/zzbpc;
    .locals 15

    .prologue
    .line 1
    move-object/from16 v2, p2

    .line 3
    const-string v0, "method"

    .line 5
    move-object/from16 v1, p1

    .line 7
    invoke-static {v1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    const-string v0, "headers"

    .line 12
    invoke-static {v2, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzC:Lcom/google/android/libraries/places/internal/zzbik;

    .line 17
    move-object/from16 v3, p4

    .line 19
    invoke-static {v3, v0, v2}, Lcom/google/android/libraries/places/internal/zzbzr;->zza([Lcom/google/android/libraries/places/internal/zzbja;Lcom/google/android/libraries/places/internal/zzbik;Lcom/google/android/libraries/places/internal/zzbma;)Lcom/google/android/libraries/places/internal/zzbzr;

    .line 22
    move-result-object v11

    .line 23
    iget-object v6, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 25
    monitor-enter v6

    .line 26
    :try_start_0
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcav;

    .line 28
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 30
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzr:Lcom/google/android/libraries/places/internal/zzcbs;

    .line 32
    iget v7, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzz:I

    .line 34
    iget v8, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzn:I

    .line 36
    iget-object v9, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzj:Ljava/lang/String;

    .line 38
    iget-object v10, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzk:Ljava/lang/String;

    .line 40
    iget-object v12, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzS:Lcom/google/android/libraries/places/internal/zzcaa;

    .line 42
    const/4 v14, 0x0

    .line 43
    move-object v4, p0

    .line 44
    move-object/from16 v13, p3

    .line 46
    invoke-direct/range {v0 .. v14}, Lcom/google/android/libraries/places/internal/zzcav;-><init>(Lcom/google/android/libraries/places/internal/zzbmf;Lcom/google/android/libraries/places/internal/zzbma;Lcom/google/android/libraries/places/internal/zzcak;Lcom/google/android/libraries/places/internal/zzcbe;Lcom/google/android/libraries/places/internal/zzcbs;Ljava/lang/Object;IILjava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbzr;Lcom/google/android/libraries/places/internal/zzcaa;Lcom/google/android/libraries/places/internal/zzbio;Z)V

    .line 49
    monitor-exit v6

    .line 50
    return-object v0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw v0
.end method

.method public final zzc()Lcom/google/android/libraries/places/internal/zzbkq;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzt:Lcom/google/android/libraries/places/internal/zzbkq;

    .line 3
    return-object v0
.end method

.method public final zzd(Lcom/google/android/libraries/places/internal/zzbng;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 14
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzp:Lcom/google/android/libraries/places/internal/zzbvt;

    .line 16
    invoke-interface {v1, p1}, Lcom/google/android/libraries/places/internal/zzbvt;->zzd(Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 19
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzaf()V

    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p1
.end method

.method public final zze(Lcom/google/android/libraries/places/internal/zzbng;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzd(Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 9
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v1

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/util/Map$Entry;

    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 32
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/google/android/libraries/places/internal/zzcav;

    .line 38
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbma;

    .line 44
    invoke-direct {v4}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 47
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbpd;->zza:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 49
    const/4 v6, 0x0

    .line 50
    invoke-virtual {v3, p1, v5, v6, v4}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 53
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lcom/google/android/libraries/places/internal/zzcav;

    .line 59
    invoke-direct {p0, v2}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_2

    .line 65
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 67
    invoke-interface {v1}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 70
    move-result-object v2

    .line 71
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_1

    .line 77
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/google/android/libraries/places/internal/zzcav;

    .line 83
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 86
    move-result-object v4

    .line 87
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbpd;->zzd:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 89
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbma;

    .line 91
    invoke-direct {v6}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 94
    const/4 v7, 0x1

    .line 95
    invoke-virtual {v4, p1, v5, v7, v6}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 98
    invoke-direct {p0, v3}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 101
    goto :goto_1

    .line 102
    :cond_1
    invoke-interface {v1}, Ljava/util/Collection;->clear()V

    .line 105
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzaf()V

    .line 108
    monitor-exit v0

    .line 109
    return-void

    .line 110
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    throw p1
.end method

.method public final zzf()Lcom/google/android/libraries/places/internal/zzbik;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzC:Lcom/google/android/libraries/places/internal/zzbik;

    .line 3
    return-object v0
.end method

.method public final zzg(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "failureCause"

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x0

    .line 13
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcck;->zzg:Lcom/google/android/libraries/places/internal/zzcck;

    .line 15
    invoke-direct {p0, v0, v1, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzae(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 18
    return-void
.end method

.method final zzh()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzJ:Ljavax/net/ssl/SSLSocketFactory;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method final zzi(Lcom/google/android/libraries/places/internal/zzcav;Ljava/lang/String;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzD:Lcom/google/android/libraries/places/internal/zzbng;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 9
    move-result-object p1

    .line 10
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbpd;->zzd:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 12
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbma;

    .line 14
    invoke-direct {v2}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 17
    invoke-virtual {p1, v0, p2, v1, v2}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzL:Ljava/net/Socket;

    .line 23
    instance-of v0, v0, Ljavax/net/ssl/SSLSocket;

    .line 25
    if-eqz v0, :cond_6

    .line 27
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzj:Ljava/lang/String;

    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_6

    .line 35
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzT:Ljava/util/Map;

    .line 37
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 43
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Lcom/google/android/libraries/places/internal/zzbng;

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzK:Ljavax/net/ssl/HostnameVerifier;

    .line 52
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzL:Ljava/net/Socket;

    .line 54
    check-cast v3, Ljavax/net/ssl/SSLSocket;

    .line 56
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v2, p2, v3}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 66
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zza:Lcom/google/android/libraries/places/internal/zzbng;

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 71
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 74
    move-result-object v3

    .line 75
    const-string v4, "HostNameVerifier verification failed for authority \'%s\'"

    .line 77
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 84
    move-result-object v2

    .line 85
    :goto_0
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbng;->zzj()Z

    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_3

    .line 91
    sget-boolean v3, Lcom/google/android/libraries/places/internal/zzcbe;->zza:Z

    .line 93
    if-nez v3, :cond_3

    .line 95
    sget-object v3, Lcom/google/android/libraries/places/internal/zzcbe;->zzf:Ljava/util/logging/Logger;

    .line 97
    sget-object v4, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 99
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 102
    move-result-object v5

    .line 103
    const-string v6, "HostNameVerifier verification failed for authority \'%s\'. This will be an error in the future."

    .line 105
    invoke-static {v6, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    move-result-object v5

    .line 109
    const-string v6, "io.grpc.okhttp.OkHttpClientTransport"

    .line 111
    const-string v7, "verifyAuthority"

    .line 113
    invoke-virtual {v3, v4, v6, v7, v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    :cond_3
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbng;->zzj()Z

    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_4

    .line 122
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 124
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 127
    move-result-object v3

    .line 128
    const-string v4, "Could not verify authority \'%s\' for the rpc with no X509TrustManager available"

    .line 130
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 137
    move-result-object v2

    .line 138
    :cond_4
    invoke-interface {v0, p2, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    move-object p2, v2

    .line 142
    :goto_1
    invoke-virtual {p2}, Lcom/google/android/libraries/places/internal/zzbng;->zzj()Z

    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_6

    .line 148
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzcbe;->zza:Z

    .line 150
    if-nez v0, :cond_5

    .line 152
    goto :goto_2

    .line 153
    :cond_5
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 156
    move-result-object p1

    .line 157
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbpd;->zza:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 159
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbma;

    .line 161
    invoke-direct {v2}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 164
    invoke-virtual {p1, p2, v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 167
    return-void

    .line 168
    :cond_6
    :goto_2
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 170
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 173
    move-result p2

    .line 174
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzM:I

    .line 176
    if-lt p2, v0, :cond_7

    .line 178
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 180
    invoke-interface {p2, p1}, Ljava/util/Deque;->add(Ljava/lang/Object;)Z

    .line 183
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzah(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 186
    return-void

    .line 187
    :cond_7
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzab(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 190
    return-void
.end method

.method final zzj(Lcom/google/android/libraries/places/internal/zzcav;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzN:Ljava/util/Deque;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Deque;->remove(Ljava/lang/Object;)Z

    .line 6
    invoke-direct {p0, p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 9
    return-void
.end method

.method final zzk()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzj:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbsq;->zzb(Ljava/lang/String;)Ljava/net/URI;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-virtual {v1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method final zzl()I
    .locals 3
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzj:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbsq;->zzb(Ljava/lang/String;)Ljava/net/URI;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/net/URI;->getPort()I

    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 14
    invoke-virtual {v0}, Ljava/net/URI;->getPort()I

    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzi:Ljava/net/InetSocketAddress;

    .line 21
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public final zzm()[Lcom/google/android/libraries/places/internal/zzcbp;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 6
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 9
    move-result v2

    .line 10
    new-array v2, v2, [Lcom/google/android/libraries/places/internal/zzcbp;

    .line 12
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v1

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lcom/google/android/libraries/places/internal/zzcav;

    .line 33
    add-int/lit8 v5, v3, 0x1

    .line 35
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzcau;->zzK()Lcom/google/android/libraries/places/internal/zzcbp;

    .line 42
    move-result-object v4

    .line 43
    aput-object v4, v2, v3

    .line 45
    move v3, v5

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    monitor-exit v0

    .line 50
    return-object v2

    .line 51
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw v1
.end method

.method final zzn(ILcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbma;)V
    .locals 3
    .param p2    # Lcom/google/android/libraries/places/internal/zzbng;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .param p5    # Lcom/google/android/libraries/places/internal/zzcck;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .param p6    # Lcom/google/android/libraries/places/internal/zzbma;
        .annotation runtime Ltb/h;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v2

    .line 10
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/google/android/libraries/places/internal/zzcav;

    .line 16
    if-eqz v1, :cond_4

    .line 18
    if-eqz p5, :cond_0

    .line 20
    iget-object p5, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzq:Lcom/google/android/libraries/places/internal/zzcak;

    .line 22
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcck;->zzl:Lcom/google/android/libraries/places/internal/zzcck;

    .line 24
    invoke-virtual {p5, p1, v2}, Lcom/google/android/libraries/places/internal/zzcak;->zzb(ILcom/google/android/libraries/places/internal/zzcck;)V

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    if-eqz p2, :cond_2

    .line 32
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzcav;->zzy()Lcom/google/android/libraries/places/internal/zzcau;

    .line 35
    move-result-object p1

    .line 36
    if-nez p6, :cond_1

    .line 38
    new-instance p6, Lcom/google/android/libraries/places/internal/zzbma;

    .line 40
    invoke-direct {p6}, Lcom/google/android/libraries/places/internal/zzbma;-><init>()V

    .line 43
    :cond_1
    invoke-virtual {p1, p2, p3, p4, p6}, Lcom/google/android/libraries/places/internal/zzbnw;->zzg(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;ZLcom/google/android/libraries/places/internal/zzbma;)V

    .line 46
    :cond_2
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzac()Z

    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 52
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzaf()V

    .line 55
    :cond_3
    invoke-direct {p0, v1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzag(Lcom/google/android/libraries/places/internal/zzcav;)V

    .line 58
    :cond_4
    monitor-exit v0

    .line 59
    return-void

    .line 60
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1
.end method

.method final zzo(I)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzu:I

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ge p1, v1, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr p1, v1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    move v2, v1

    .line 14
    :cond_0
    monitor-exit v0

    .line 15
    return v2

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p1
.end method

.method final zzp(I)Lcom/google/android/libraries/places/internal/zzcav;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzs:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzv:Ljava/util/Map;

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/google/android/libraries/places/internal/zzcav;

    .line 16
    monitor-exit v0

    .line 17
    return-object p1

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p1
.end method

.method final synthetic zzr()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzcbe;->zzac()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method final synthetic zzs(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;)Ljava/net/Socket;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p3

    .line 5
    move-object/from16 v2, p4

    .line 7
    const-string v3, ":"

    .line 9
    const-string v4, "\r\n"

    .line 11
    const-string v5, "Unable to read body: "

    .line 13
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 16
    move-result-object v7

    .line 17
    if-eqz v7, :cond_0

    .line 19
    iget-object v7, v1, Lcom/google/android/libraries/places/internal/zzcbe;->zzI:Ljavax/net/SocketFactory;

    .line 21
    invoke-virtual/range {p2 .. p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 24
    move-result-object v8

    .line 25
    invoke-virtual/range {p2 .. p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 28
    move-result v9

    .line 29
    invoke-virtual {v7, v8, v9}, Ljavax/net/SocketFactory;->createSocket(Ljava/net/InetAddress;I)Ljava/net/Socket;

    .line 32
    move-result-object v7

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    goto/16 :goto_6

    .line 37
    :cond_0
    iget-object v7, v1, Lcom/google/android/libraries/places/internal/zzcbe;->zzI:Ljavax/net/SocketFactory;

    .line 39
    invoke-virtual/range {p2 .. p2}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 42
    move-result-object v8

    .line 43
    invoke-virtual/range {p2 .. p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 46
    move-result v9

    .line 47
    invoke-virtual {v7, v8, v9}, Ljavax/net/SocketFactory;->createSocket(Ljava/lang/String;I)Ljava/net/Socket;

    .line 50
    move-result-object v7
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    :goto_0
    const/4 v8, 0x1

    .line 52
    :try_start_1
    invoke-virtual {v7, v8}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    .line 55
    iget v9, v1, Lcom/google/android/libraries/places/internal/zzcbe;->zzc:I

    .line 57
    invoke-virtual {v7, v9}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 60
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzcfa;->zzb(Ljava/net/Socket;)Lcom/google/android/libraries/places/internal/zzcfk;

    .line 63
    move-result-object v9

    .line 64
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzcfa;->zza(Ljava/net/Socket;)Lcom/google/android/libraries/places/internal/zzcfi;

    .line 67
    move-result-object v10

    .line 68
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzcfa;->zzd(Lcom/google/android/libraries/places/internal/zzcfi;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 71
    move-result-object v10

    .line 72
    new-instance v11, Lcom/google/android/libraries/places/internal/zzcdb;

    .line 74
    invoke-direct {v11}, Lcom/google/android/libraries/places/internal/zzcdb;-><init>()V

    .line 77
    const-string v12, "https"

    .line 79
    invoke-virtual {v11, v12}, Lcom/google/android/libraries/places/internal/zzcdb;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcdb;

    .line 82
    invoke-virtual/range {p1 .. p1}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 85
    move-result-object v12

    .line 86
    invoke-virtual {v11, v12}, Lcom/google/android/libraries/places/internal/zzcdb;->zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcdb;

    .line 89
    invoke-virtual/range {p1 .. p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 92
    move-result v12

    .line 93
    invoke-virtual {v11, v12}, Lcom/google/android/libraries/places/internal/zzcdb;->zzc(I)Lcom/google/android/libraries/places/internal/zzcdb;

    .line 96
    invoke-virtual {v11}, Lcom/google/android/libraries/places/internal/zzcdb;->zze()Lcom/google/android/libraries/places/internal/zzcdc;

    .line 99
    move-result-object v11

    .line 100
    new-instance v12, Lcom/google/android/libraries/places/internal/zzcdd;

    .line 102
    invoke-direct {v12}, Lcom/google/android/libraries/places/internal/zzcdd;-><init>()V

    .line 105
    invoke-virtual {v12, v11}, Lcom/google/android/libraries/places/internal/zzcdd;->zza(Lcom/google/android/libraries/places/internal/zzcdc;)Lcom/google/android/libraries/places/internal/zzcdd;

    .line 108
    const-string v13, "Host"

    .line 110
    invoke-virtual {v11}, Lcom/google/android/libraries/places/internal/zzcdc;->zza()Ljava/lang/String;

    .line 113
    move-result-object v14

    .line 114
    invoke-virtual {v11}, Lcom/google/android/libraries/places/internal/zzcdc;->zzb()I

    .line 117
    move-result v11

    .line 118
    invoke-static {v14}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 121
    move-result-object v15

    .line 122
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 125
    move-result v15

    .line 126
    add-int/2addr v15, v8

    .line 127
    invoke-static {v11}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 130
    move-result-object v16

    .line 131
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 134
    move-result v16

    .line 135
    add-int v15, v15, v16

    .line 137
    new-instance v6, Ljava/lang/StringBuilder;

    .line 139
    invoke-direct {v6, v15}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 142
    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    move-result-object v6

    .line 155
    invoke-virtual {v12, v13, v6}, Lcom/google/android/libraries/places/internal/zzcdd;->zzb(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcdd;

    .line 158
    const-string v6, "User-Agent"

    .line 160
    iget-object v11, v1, Lcom/google/android/libraries/places/internal/zzcbe;->zzk:Ljava/lang/String;

    .line 162
    invoke-virtual {v12, v6, v11}, Lcom/google/android/libraries/places/internal/zzcdd;->zzb(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcdd;

    .line 165
    if-eqz v0, :cond_1

    .line 167
    if-eqz v2, :cond_1

    .line 169
    const-string v6, "Proxy-Authorization"

    .line 171
    const-string v11, "Basic "
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 173
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 176
    move-result v13

    .line 177
    add-int/2addr v13, v8

    .line 178
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 181
    move-result v14

    .line 182
    add-int/2addr v13, v14

    .line 183
    new-instance v14, Ljava/lang/StringBuilder;

    .line 185
    invoke-direct {v14, v13}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 188
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    move-result-object v0

    .line 201
    const-string v2, "ISO-8859-1"

    .line 203
    invoke-virtual {v0, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 206
    move-result-object v0

    .line 207
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 209
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcex;->zzb([B)Lcom/google/android/libraries/places/internal/zzcey;

    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcey;->zzf()Ljava/lang/String;

    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 220
    move-result v2

    .line 221
    add-int/lit8 v2, v2, 0x6

    .line 223
    new-instance v3, Ljava/lang/StringBuilder;

    .line 225
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 228
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    move-result-object v0
    :try_end_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 238
    :try_start_3
    invoke-virtual {v12, v6, v0}, Lcom/google/android/libraries/places/internal/zzcdd;->zzb(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcdd;

    .line 241
    goto :goto_1

    .line 242
    :catch_1
    move-exception v0

    .line 243
    goto/16 :goto_7

    .line 245
    :catch_2
    new-instance v0, Ljava/lang/AssertionError;

    .line 247
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 250
    throw v0

    .line 251
    :cond_1
    :goto_1
    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzcdd;->zzc()Lcom/google/android/libraries/places/internal/zzcde;

    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcde;->zza()Lcom/google/android/libraries/places/internal/zzcdc;

    .line 258
    move-result-object v2

    .line 259
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 261
    const-string v6, "CONNECT %s:%d HTTP/1.1"

    .line 263
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcdc;->zza()Ljava/lang/String;

    .line 266
    move-result-object v11

    .line 267
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcdc;->zzb()I

    .line 270
    move-result v2

    .line 271
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    move-result-object v2

    .line 275
    filled-new-array {v11, v2}, [Ljava/lang/Object;

    .line 278
    move-result-object v2

    .line 279
    invoke-static {v3, v6, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    move-result-object v2

    .line 283
    invoke-interface {v10, v2}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 286
    move-result-object v2

    .line 287
    invoke-interface {v2, v4}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 290
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcde;->zzb()Lcom/google/android/libraries/places/internal/zzcbz;

    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcbz;->zza()I

    .line 297
    move-result v2

    .line 298
    const/4 v3, 0x0

    .line 299
    move v6, v3

    .line 300
    :goto_2
    if-ge v6, v2, :cond_2

    .line 302
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcde;->zzb()Lcom/google/android/libraries/places/internal/zzcbz;

    .line 305
    move-result-object v11

    .line 306
    invoke-virtual {v11, v6}, Lcom/google/android/libraries/places/internal/zzcbz;->zzb(I)Ljava/lang/String;

    .line 309
    move-result-object v11

    .line 310
    invoke-interface {v10, v11}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 313
    move-result-object v11

    .line 314
    const-string v12, ": "

    .line 316
    invoke-interface {v11, v12}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 319
    move-result-object v11

    .line 320
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcde;->zzb()Lcom/google/android/libraries/places/internal/zzcbz;

    .line 323
    move-result-object v12

    .line 324
    invoke-virtual {v12, v6}, Lcom/google/android/libraries/places/internal/zzcbz;->zzc(I)Ljava/lang/String;

    .line 327
    move-result-object v12

    .line 328
    invoke-interface {v11, v12}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 331
    move-result-object v11

    .line 332
    invoke-interface {v11, v4}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 335
    add-int/lit8 v6, v6, 0x1

    .line 337
    goto :goto_2

    .line 338
    :cond_2
    invoke-interface {v10, v4}, Lcom/google/android/libraries/places/internal/zzcev;->zzH(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcev;

    .line 341
    invoke-interface {v10}, Lcom/google/android/libraries/places/internal/zzcev;->flush()V

    .line 344
    invoke-static {v9}, Lcom/google/android/libraries/places/internal/zzcbe;->zzad(Lcom/google/android/libraries/places/internal/zzcfk;)Ljava/lang/String;

    .line 347
    move-result-object v0

    .line 348
    const-string v2, "HTTP/1."

    .line 350
    const-string v4, "Unexpected status line: "

    .line 352
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 355
    move-result v2

    .line 356
    const/4 v6, 0x4

    .line 357
    const/16 v10, 0x20

    .line 359
    if-eqz v2, :cond_6

    .line 361
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 364
    move-result v2

    .line 365
    const/16 v11, 0x9

    .line 367
    if-lt v2, v11, :cond_5

    .line 369
    const/16 v2, 0x8

    .line 371
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 374
    move-result v2

    .line 375
    if-ne v2, v10, :cond_5

    .line 377
    const/4 v2, 0x7

    .line 378
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 381
    move-result v2

    .line 382
    add-int/lit8 v2, v2, -0x30

    .line 384
    if-nez v2, :cond_3

    .line 386
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcch;->zza:Lcom/google/android/libraries/places/internal/zzcch;

    .line 388
    goto :goto_3

    .line 389
    :cond_3
    if-ne v2, v8, :cond_4

    .line 391
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcch;->zza:Lcom/google/android/libraries/places/internal/zzcch;

    .line 393
    goto :goto_3

    .line 394
    :cond_4
    new-instance v2, Ljava/net/ProtocolException;

    .line 396
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 399
    move-result-object v0

    .line 400
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 403
    throw v2

    .line 404
    :cond_5
    new-instance v2, Ljava/net/ProtocolException;

    .line 406
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 409
    move-result-object v0

    .line 410
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 413
    throw v2

    .line 414
    :cond_6
    const-string v2, "ICY "

    .line 416
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 419
    move-result v2

    .line 420
    if-eqz v2, :cond_c

    .line 422
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcch;->zza:Lcom/google/android/libraries/places/internal/zzcch;

    .line 424
    move v11, v6

    .line 425
    :goto_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 428
    move-result v2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 429
    add-int/lit8 v8, v11, 0x3

    .line 431
    if-lt v2, v8, :cond_b

    .line 433
    :try_start_4
    invoke-virtual {v0, v11, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 436
    move-result-object v2

    .line 437
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 440
    move-result v2
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 441
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 444
    move-result v12
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 445
    const-string v13, ""

    .line 447
    if-le v12, v8, :cond_8

    .line 449
    :try_start_6
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 452
    move-result v8

    .line 453
    if-ne v8, v10, :cond_7

    .line 455
    add-int/2addr v11, v6

    .line 456
    invoke-virtual {v0, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 459
    move-result-object v0

    .line 460
    move-object v4, v0

    .line 461
    goto :goto_4

    .line 462
    :cond_7
    new-instance v2, Ljava/net/ProtocolException;

    .line 464
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 467
    move-result-object v0

    .line 468
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 471
    throw v2

    .line 472
    :cond_8
    move-object v4, v13

    .line 473
    :cond_9
    :goto_4
    invoke-static {v9}, Lcom/google/android/libraries/places/internal/zzcbe;->zzad(Lcom/google/android/libraries/places/internal/zzcfk;)Ljava/lang/String;

    .line 476
    move-result-object v0

    .line 477
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    move-result v0

    .line 481
    if-eqz v0, :cond_9

    .line 483
    const/16 v0, 0xc8

    .line 485
    if-lt v2, v0, :cond_a

    .line 487
    const/16 v0, 0x12c

    .line 489
    if-ge v2, v0, :cond_a

    .line 491
    invoke-virtual {v7, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 494
    return-object v7

    .line 495
    :cond_a
    new-instance v3, Lcom/google/android/libraries/places/internal/zzceu;

    .line 497
    invoke-direct {v3}, Lcom/google/android/libraries/places/internal/zzceu;-><init>()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 500
    :try_start_7
    invoke-virtual {v7}, Ljava/net/Socket;->shutdownOutput()V

    .line 503
    const-wide/16 v10, 0x400

    .line 505
    invoke-interface {v9, v3, v10, v11}, Lcom/google/android/libraries/places/internal/zzcfk;->zza(Lcom/google/android/libraries/places/internal/zzceu;J)J
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_3

    .line 508
    goto :goto_5

    .line 509
    :catch_3
    move-exception v0

    .line 510
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 513
    move-result-object v0

    .line 514
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 517
    move-result-object v6

    .line 518
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 521
    move-result v6

    .line 522
    add-int/lit8 v6, v6, 0x15

    .line 524
    new-instance v8, Ljava/lang/StringBuilder;

    .line 526
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 529
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 538
    move-result-object v0

    .line 539
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzv(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzceu;
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1

    .line 542
    :goto_5
    :try_start_9
    invoke-virtual {v7}, Ljava/net/Socket;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 545
    :catch_4
    :try_start_a
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 547
    const-string v5, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s"

    .line 549
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 552
    move-result-object v2

    .line 553
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzceu;->zzo()Ljava/lang/String;

    .line 556
    move-result-object v3

    .line 557
    filled-new-array {v2, v4, v3}, [Ljava/lang/Object;

    .line 560
    move-result-object v2

    .line 561
    invoke-static {v0, v5, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 564
    move-result-object v0

    .line 565
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 567
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 570
    move-result-object v0

    .line 571
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbnh;

    .line 573
    const/4 v3, 0x0

    .line 574
    invoke-direct {v2, v0, v3}, Lcom/google/android/libraries/places/internal/zzbnh;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 577
    throw v2

    .line 578
    :catch_5
    new-instance v2, Ljava/net/ProtocolException;

    .line 580
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 583
    move-result-object v0

    .line 584
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 587
    throw v2

    .line 588
    :cond_b
    new-instance v2, Ljava/net/ProtocolException;

    .line 590
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 593
    move-result-object v0

    .line 594
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 597
    throw v2

    .line 598
    :cond_c
    new-instance v2, Ljava/net/ProtocolException;

    .line 600
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 603
    move-result-object v0

    .line 604
    invoke-direct {v2, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 607
    throw v2
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1

    .line 608
    :goto_6
    const/4 v7, 0x0

    .line 609
    :goto_7
    if-eqz v7, :cond_d

    .line 611
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzbsq;->zzh(Ljava/io/Closeable;)V

    .line 614
    :cond_d
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 616
    const-string v3, "Failed trying to connect with proxy"

    .line 618
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 621
    move-result-object v2

    .line 622
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 625
    move-result-object v0

    .line 626
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbnh;

    .line 628
    const/4 v3, 0x0

    .line 629
    invoke-direct {v2, v0, v3}, Lcom/google/android/libraries/places/internal/zzbnh;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 632
    throw v2
.end method

.method final synthetic zzt(Lcom/google/android/libraries/places/internal/zzcck;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzcbe;->zzq(Lcom/google/android/libraries/places/internal/zzcck;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/google/android/libraries/places/internal/zzbng;->zzf(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzcbe;->zzae(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 13
    return-void
.end method

.method final synthetic zzu(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzcbe;->zzae(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 4
    return-void
.end method

.method final synthetic zzw()Ljava/net/Socket;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzg:Ljava/net/Socket;

    .line 3
    return-object v0
.end method

.method final synthetic zzx(Ljava/net/Socket;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzg:Ljava/net/Socket;

    .line 3
    return-void
.end method

.method final synthetic zzy()Ljavax/net/ssl/SSLSession;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzh:Ljavax/net/ssl/SSLSession;

    .line 3
    return-object v0
.end method

.method final synthetic zzz(Ljavax/net/ssl/SSLSession;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcbe;->zzh:Ljavax/net/ssl/SSLSession;

    .line 3
    return-void
.end method
