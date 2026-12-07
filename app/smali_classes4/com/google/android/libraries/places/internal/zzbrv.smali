.class public final Lcom/google/android/libraries/places/internal/zzbrv;
.super Lcom/google/android/libraries/places/internal/zzbmq;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field static final zza:Z
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field static final zzb:Z
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field protected static final zzc:Z
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field private static final zzg:Ljava/util/logging/Logger;

.field private static final zzh:Ljava/util/Set;

.field private static final zzi:Ljava/lang/String;

.field private static final zzj:Ljava/lang/String;

.field private static final zzk:Ljava/lang/String;

.field private static final zzl:Lcom/google/android/libraries/places/internal/zzbru;

.field private static zzm:Ljava/lang/String;


# instance fields
.field private zzA:Lcom/google/android/libraries/places/internal/zzbmm;

.field final zzd:Lcom/google/android/libraries/places/internal/zzbmy;
    .annotation build Lcom/google/common/annotations/e;
    .end annotation
.end field

.field protected volatile zze:Lcom/google/android/libraries/places/internal/zzbrl;

.field protected zzf:Z

.field private final zzn:Ljava/util/Random;

.field private final zzo:Ljava/util/concurrent/atomic/AtomicReference;

.field private final zzp:Ljava/lang/String;

.field private final zzq:Ljava/lang/String;

.field private final zzr:I

.field private final zzs:Lcom/google/android/libraries/places/internal/zzbwf;

.field private final zzt:J

.field private final zzu:Lcom/google/android/libraries/places/internal/zzbno;

.field private final zzv:Lcom/google/android/libraries/places/internal/zzbmp;

.field private final zzw:Lcom/google/common/base/q0;

.field private zzx:Z

.field private zzy:Ljava/util/concurrent/Executor;

.field private zzz:Z


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzbrv;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 10
    move-result-object v2

    .line 11
    sput-object v2, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 13
    new-instance v1, Ljava/util/HashSet;

    .line 15
    const-string v3, "clientHostname"

    .line 17
    const-string v4, "serviceConfig"

    .line 19
    const-string v5, "clientLanguage"

    .line 21
    const-string v6, "percentage"

    .line 23
    filled-new-array {v5, v6, v3, v4}, [Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v1, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 34
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 37
    move-result-object v1

    .line 38
    sput-object v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzh:Ljava/util/Set;

    .line 40
    const-string v1, "io.grpc.internal.DnsNameResolverProvider.enable_jndi"

    .line 42
    const-string v3, "true"

    .line 44
    invoke-static {v1, v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    sput-object v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzi:Ljava/lang/String;

    .line 50
    const-string v3, "io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost"

    .line 52
    const-string v4, "false"

    .line 54
    invoke-static {v3, v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v3

    .line 58
    sput-object v3, Lcom/google/android/libraries/places/internal/zzbrv;->zzj:Ljava/lang/String;

    .line 60
    const-string v5, "io.grpc.internal.DnsNameResolverProvider.enable_service_config"

    .line 62
    invoke-static {v5, v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object v4

    .line 66
    sput-object v4, Lcom/google/android/libraries/places/internal/zzbrv;->zzk:Ljava/lang/String;

    .line 68
    invoke-static {v1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 71
    move-result v1

    .line 72
    sput-boolean v1, Lcom/google/android/libraries/places/internal/zzbrv;->zza:Z

    .line 74
    invoke-static {v3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 77
    move-result v1

    .line 78
    sput-boolean v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzb:Z

    .line 80
    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 83
    move-result v1

    .line 84
    sput-boolean v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzc:Z

    .line 86
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 89
    move-result-object v0

    .line 90
    const/4 v1, 0x0

    .line 91
    :try_start_0
    const-string v3, "io.grpc.internal.JndiResourceResolverFactory"

    .line 93
    const/4 v4, 0x1

    .line 94
    invoke-static {v3, v4, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 97
    move-result-object v0

    .line 98
    const-class v3, Lcom/google/android/libraries/places/internal/zzbru;

    .line 100
    invoke-virtual {v0, v3}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 103
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_2

    .line 104
    :try_start_1
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 107
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 108
    :try_start_2
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbru;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 114
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbru;->zzb()Ljava/lang/Throwable;

    .line 117
    move-result-object v3

    .line 118
    if-eqz v3, :cond_0

    .line 120
    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 122
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbru;->zzb()Ljava/lang/Throwable;

    .line 125
    move-result-object v7

    .line 126
    const-string v5, "getResourceResolverFactory"

    .line 128
    const-string v6, "JndiResourceResolverFactory not available, skipping."

    .line 130
    const-string v4, "io.grpc.internal.DnsNameResolver"

    .line 132
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 135
    goto :goto_2

    .line 136
    :cond_0
    move-object v1, v0

    .line 137
    goto :goto_2

    .line 138
    :catch_0
    move-exception v0

    .line 139
    move-object v7, v0

    .line 140
    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 142
    const-string v6, "Can\'t construct JndiResourceResolverFactory, skipping."

    .line 144
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 146
    const-string v4, "io.grpc.internal.DnsNameResolver"

    .line 148
    const-string v5, "getResourceResolverFactory"

    .line 150
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 153
    goto :goto_2

    .line 154
    :catch_1
    move-exception v0

    .line 155
    move-object v13, v0

    .line 156
    sget-object v9, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 158
    const-string v12, "Can\'t find JndiResourceResolverFactory ctor, skipping."

    .line 160
    sget-object v8, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 162
    const-string v10, "io.grpc.internal.DnsNameResolver"

    .line 164
    const-string v11, "getResourceResolverFactory"

    .line 166
    invoke-virtual/range {v8 .. v13}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 169
    goto :goto_2

    .line 170
    :catch_2
    move-exception v0

    .line 171
    move-object v7, v0

    .line 172
    goto :goto_0

    .line 173
    :catch_3
    move-exception v0

    .line 174
    move-object v7, v0

    .line 175
    goto :goto_1

    .line 176
    :goto_0
    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 178
    const-string v6, "Unable to cast JndiResourceResolverFactory, skipping."

    .line 180
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 182
    const-string v4, "io.grpc.internal.DnsNameResolver"

    .line 184
    const-string v5, "getResourceResolverFactory"

    .line 186
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 189
    goto :goto_2

    .line 190
    :goto_1
    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 192
    const-string v6, "Unable to find JndiResourceResolverFactory, skipping."

    .line 194
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 196
    const-string v4, "io.grpc.internal.DnsNameResolver"

    .line 198
    const-string v5, "getResourceResolverFactory"

    .line 200
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 203
    :goto_2
    sput-object v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzl:Lcom/google/android/libraries/places/internal/zzbru;

    .line 205
    return-void
.end method

.method protected constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzbmj;Lcom/google/android/libraries/places/internal/zzbzo;Lcom/google/common/base/q0;Z)V
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation runtime Ltb/h;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbmq;-><init>()V

    .line 4
    new-instance p1, Ljava/util/Random;

    .line 6
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzn:Ljava/util/Random;

    .line 11
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbrn;->zza:Lcom/google/android/libraries/places/internal/zzbrn;

    .line 13
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zze:Lcom/google/android/libraries/places/internal/zzbrl;

    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 20
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzo:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    const-string p1, "args"

    .line 24
    invoke-static {p3, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    const-string p1, "name"

    .line 29
    invoke-static {p2, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    const-string p1, "//"

    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_0

    .line 48
    const/4 v0, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    :goto_0
    const-string v1, "Invalid DNS name: %s"

    .line 53
    invoke-static {v0, v1, p2}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 56
    invoke-virtual {p1}, Ljava/net/URI;->getAuthority()Ljava/lang/String;

    .line 59
    move-result-object p2

    .line 60
    const-string v0, "nameUri (%s) doesn\'t have an authority"

    .line 62
    invoke-static {p2, v0, p1}, Lcom/google/common/base/j0;->V(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzp:Ljava/lang/String;

    .line 67
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 70
    move-result-object p2

    .line 71
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 73
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 76
    move-result p2

    .line 77
    const/4 v0, -0x1

    .line 78
    if-ne p2, v0, :cond_1

    .line 80
    invoke-virtual {p3}, Lcom/google/android/libraries/places/internal/zzbmj;->zza()I

    .line 83
    move-result p1

    .line 84
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzr:I

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 90
    move-result p1

    .line 91
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzr:I

    .line 93
    :goto_1
    invoke-virtual {p3}, Lcom/google/android/libraries/places/internal/zzbmj;->zzb()Lcom/google/android/libraries/places/internal/zzbmy;

    .line 96
    move-result-object p1

    .line 97
    const-string p2, "proxyDetector"

    .line 99
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbmy;

    .line 104
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzd:Lcom/google/android/libraries/places/internal/zzbmy;

    .line 106
    invoke-virtual {p3}, Lcom/google/android/libraries/places/internal/zzbmj;->zzf()Ljava/util/concurrent/Executor;

    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_2

    .line 112
    new-instance p2, Lcom/google/android/libraries/places/internal/zzbsb;

    .line 114
    invoke-direct {p2, p1}, Lcom/google/android/libraries/places/internal/zzbsb;-><init>(Ljava/lang/Object;)V

    .line 117
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzs:Lcom/google/android/libraries/places/internal/zzbwf;

    .line 119
    goto :goto_2

    .line 120
    :cond_2
    invoke-static {p4}, Lcom/google/android/libraries/places/internal/zzbzq;->zzc(Lcom/google/android/libraries/places/internal/zzbzo;)Lcom/google/android/libraries/places/internal/zzbzq;

    .line 123
    move-result-object p1

    .line 124
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzs:Lcom/google/android/libraries/places/internal/zzbwf;

    .line 126
    :goto_2
    const-wide/16 p1, 0x0

    .line 128
    if-eqz p6, :cond_3

    .line 130
    goto :goto_4

    .line 131
    :cond_3
    const-string p4, "networkaddress.cache.ttl"

    .line 133
    invoke-static {p4}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    move-result-object p6

    .line 137
    const-wide/16 v0, 0x1e

    .line 139
    if-eqz p6, :cond_4

    .line 141
    :try_start_0
    invoke-static {p6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 144
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 145
    goto :goto_3

    .line 146
    :catch_0
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 148
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 150
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    move-result-object v4

    .line 154
    filled-new-array {p4, p6, v4}, [Ljava/lang/Object;

    .line 157
    move-result-object v7

    .line 158
    const-string v5, "getNetworkAddressCacheTtlNanos"

    .line 160
    const-string v6, "Property({0}) valid is not valid number format({1}), fall back to default({2})"

    .line 162
    const-string v4, "io.grpc.internal.DnsNameResolver"

    .line 164
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 167
    :cond_4
    :goto_3
    cmp-long p1, v0, p1

    .line 169
    if-lez p1, :cond_5

    .line 171
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 173
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 176
    move-result-wide p1

    .line 177
    goto :goto_4

    .line 178
    :cond_5
    move-wide p1, v0

    .line 179
    :goto_4
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzt:J

    .line 181
    const-string p1, "stopwatch"

    .line 183
    invoke-static {p5, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    iput-object p5, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzw:Lcom/google/common/base/q0;

    .line 188
    invoke-virtual {p3}, Lcom/google/android/libraries/places/internal/zzbmj;->zzc()Lcom/google/android/libraries/places/internal/zzbno;

    .line 191
    move-result-object p1

    .line 192
    const-string p2, "syncContext"

    .line 194
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzu:Lcom/google/android/libraries/places/internal/zzbno;

    .line 199
    invoke-virtual {p3}, Lcom/google/android/libraries/places/internal/zzbmj;->zze()Lcom/google/android/libraries/places/internal/zzbmp;

    .line 202
    move-result-object p1

    .line 203
    const-string p2, "serviceConfigParser"

    .line 205
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzv:Lcom/google/android/libraries/places/internal/zzbmp;

    .line 210
    return-void
.end method

.method static synthetic zzg()Ljava/util/logging/Logger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 3
    return-object v0
.end method

.method private final zzm()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzz:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzx:Z

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzf:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzt:J

    .line 15
    const-wide/16 v2, 0x0

    .line 17
    cmp-long v2, v0, v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    if-lez v2, :cond_1

    .line 23
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzw:Lcom/google/common/base/q0;

    .line 25
    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 27
    invoke-virtual {v2, v3}, Lcom/google/common/base/q0;->g(Ljava/util/concurrent/TimeUnit;)J

    .line 30
    move-result-wide v2

    .line 31
    cmp-long v0, v2, v0

    .line 33
    if-lez v0, :cond_1

    .line 35
    :cond_0
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzz:Z

    .line 38
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzy:Ljava/util/concurrent/Executor;

    .line 40
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbrs;

    .line 42
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzA:Lcom/google/android/libraries/places/internal/zzbmm;

    .line 44
    invoke-direct {v1, p0, v2}, Lcom/google/android/libraries/places/internal/zzbrs;-><init>(Lcom/google/android/libraries/places/internal/zzbrv;Lcom/google/android/libraries/places/internal/zzbmm;)V

    .line 47
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 50
    :cond_1
    return-void
.end method

.method private static zzn()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbrv;->zzm:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    :try_start_0
    invoke-static {}, Ljava/net/InetAddress;->getLocalHost()Ljava/net/InetAddress;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostName()Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbrv;->zzm:Ljava/lang/String;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    new-instance v1, Ljava/lang/RuntimeException;

    .line 19
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 22
    throw v1

    .line 23
    :cond_0
    :goto_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbrv;->zzm:Ljava/lang/String;

    .line 25
    return-object v0
.end method


# virtual methods
.method public final zza()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzp:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final zzb(Lcom/google/android/libraries/places/internal/zzbmm;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzA:Lcom/google/android/libraries/places/internal/zzbmm;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    const-string v1, "already started"

    .line 10
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzs:Lcom/google/android/libraries/places/internal/zzbwf;

    .line 15
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbwf;->zza()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 21
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzy:Ljava/util/concurrent/Executor;

    .line 23
    const-string v0, "listener"

    .line 25
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzA:Lcom/google/android/libraries/places/internal/zzbmm;

    .line 30
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbrv;->zzm()V

    .line 33
    return-void
.end method

.method public final zzc()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzx:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzx:Z

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzy:Ljava/util/concurrent/Executor;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzs:Lcom/google/android/libraries/places/internal/zzbwf;

    .line 15
    invoke-interface {v1, v0}, Lcom/google/android/libraries/places/internal/zzbwf;->zzb(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzy:Ljava/util/concurrent/Executor;

    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public final zzd()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzA:Lcom/google/android/libraries/places/internal/zzbmm;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    const-string v1, "not started"

    .line 10
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 13
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbrv;->zzm()V

    .line 16
    return-void
.end method

.method protected final zze(Z)Lcom/google/android/libraries/places/internal/zzbrm;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v2, "serviceConfig"

    .line 5
    new-instance v3, Lcom/google/android/libraries/places/internal/zzbrm;

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v3, v4}, Lcom/google/android/libraries/places/internal/zzbrm;-><init>([B)V

    .line 11
    :try_start_0
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 13
    invoke-static {v0}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    new-instance v5, Ljava/util/ArrayList;

    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    move-result v6

    .line 31
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_0

    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    move-result-object v6

    .line 48
    check-cast v6, Ljava/net/InetAddress;

    .line 50
    new-instance v7, Lcom/google/android/libraries/places/internal/zzbjw;

    .line 52
    new-instance v8, Ljava/net/InetSocketAddress;

    .line 54
    iget v9, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzr:I

    .line 56
    invoke-direct {v8, v6, v9}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 59
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbik;->zza:Lcom/google/android/libraries/places/internal/zzbik;

    .line 61
    invoke-static {v8}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 64
    move-result-object v8

    .line 65
    invoke-direct {v7, v8, v6}, Lcom/google/android/libraries/places/internal/zzbjw;-><init>(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzbik;)V

    .line 68
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception v0

    .line 73
    goto/16 :goto_16

    .line 75
    :cond_0
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/internal/zzbrm;->zzd(Ljava/util/List;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzbrv;->zzc:Z

    .line 84
    if-eqz v0, :cond_1d

    .line 86
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 88
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 90
    sget-boolean v6, Lcom/google/android/libraries/places/internal/zzbrv;->zza:Z

    .line 92
    sget-boolean v7, Lcom/google/android/libraries/places/internal/zzbrv;->zzb:Z

    .line 94
    const/4 v8, 0x1

    .line 95
    const/4 v9, 0x0

    .line 96
    if-nez v6, :cond_1

    .line 98
    :goto_1
    move-object v0, v4

    .line 99
    goto :goto_4

    .line 100
    :cond_1
    const-string v6, "localhost"

    .line 102
    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 105
    move-result v6

    .line 106
    if-eqz v6, :cond_2

    .line 108
    if-nez v7, :cond_7

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const-string v6, ":"

    .line 113
    invoke-virtual {v0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_3

    .line 119
    goto :goto_1

    .line 120
    :cond_3
    move v7, v8

    .line 121
    move v6, v9

    .line 122
    :goto_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 125
    move-result v10

    .line 126
    if-ge v6, v10, :cond_6

    .line 128
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 131
    move-result v10

    .line 132
    const/16 v11, 0x2e

    .line 134
    if-eq v10, v11, :cond_5

    .line 136
    const/16 v11, 0x30

    .line 138
    if-lt v10, v11, :cond_4

    .line 140
    const/16 v11, 0x39

    .line 142
    if-gt v10, v11, :cond_4

    .line 144
    move v10, v8

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    move v10, v9

    .line 147
    :goto_3
    and-int/2addr v7, v10

    .line 148
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 150
    goto :goto_2

    .line 151
    :cond_6
    if-eqz v7, :cond_7

    .line 153
    goto :goto_1

    .line 154
    :cond_7
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzo:Ljava/util/concurrent/atomic/AtomicReference;

    .line 156
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbrt;

    .line 162
    if-nez v0, :cond_8

    .line 164
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbrv;->zzl:Lcom/google/android/libraries/places/internal/zzbru;

    .line 166
    if-eqz v6, :cond_8

    .line 168
    invoke-interface {v6}, Lcom/google/android/libraries/places/internal/zzbru;->zza()Lcom/google/android/libraries/places/internal/zzbrt;

    .line 171
    move-result-object v0

    .line 172
    :cond_8
    :goto_4
    if-eqz v0, :cond_9

    .line 174
    :try_start_2
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbrt;->zza()Ljava/util/List;

    .line 177
    move-result-object v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 178
    goto :goto_5

    .line 179
    :catch_1
    move-exception v0

    .line 180
    move-object v15, v0

    .line 181
    sget-object v10, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 183
    sget-object v11, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 185
    const-string v13, "resolveServiceConfig"

    .line 187
    const-string v14, "ServiceConfig resolution failure"

    .line 189
    const-string v12, "io.grpc.internal.DnsNameResolver"

    .line 191
    invoke-virtual/range {v10 .. v15}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 194
    :cond_9
    :goto_5
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_1c

    .line 200
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzn:Ljava/util/Random;

    .line 202
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbrv;->zzn()Ljava/lang/String;

    .line 205
    move-result-object v6

    .line 206
    :try_start_3
    const-string v7, "wrong type "

    .line 208
    new-instance v10, Ljava/util/ArrayList;

    .line 210
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 213
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 216
    move-result-object v5

    .line 217
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    move-result v11

    .line 221
    if-eqz v11, :cond_c

    .line 223
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    move-result-object v11

    .line 227
    check-cast v11, Ljava/lang/String;

    .line 229
    const-string v12, "grpc_config="

    .line 231
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 234
    move-result v12

    .line 235
    if-nez v12, :cond_a

    .line 237
    sget-object v13, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 239
    sget-object v14, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 241
    const-string v15, "io.grpc.internal.DnsNameResolver"

    .line 243
    const-string v16, "parseTxtResults"

    .line 245
    const-string v17, "Ignoring non service config {0}"

    .line 247
    filled-new-array {v11}, [Ljava/lang/Object;

    .line 250
    move-result-object v18

    .line 251
    invoke-virtual/range {v13 .. v18}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 254
    goto :goto_6

    .line 255
    :catch_2
    move-exception v0

    .line 256
    goto/16 :goto_f

    .line 258
    :catch_3
    move-exception v0

    .line 259
    goto/16 :goto_f

    .line 261
    :cond_a
    const/16 v12, 0xc

    .line 263
    invoke-virtual {v11, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 266
    move-result-object v11

    .line 267
    invoke-static {v11}, Lcom/google/android/libraries/places/internal/zzbtt;->zza(Ljava/lang/String;)Ljava/lang/Object;

    .line 270
    move-result-object v11

    .line 271
    instance-of v12, v11, Ljava/util/List;

    .line 273
    if-eqz v12, :cond_b

    .line 275
    check-cast v11, Ljava/util/List;

    .line 277
    invoke-static {v11}, Lcom/google/android/libraries/places/internal/zzbtu;->zzj(Ljava/util/List;)Ljava/util/List;

    .line 280
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 283
    goto :goto_6

    .line 284
    :cond_b
    new-instance v0, Ljava/lang/ClassCastException;

    .line 286
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v7, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 293
    move-result-object v2

    .line 294
    invoke-direct {v0, v2}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    .line 297
    throw v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_2

    .line 298
    :cond_c
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 301
    move-result v5

    .line 302
    move-object v7, v4

    .line 303
    move v11, v9

    .line 304
    :goto_7
    if-ge v11, v5, :cond_18

    .line 306
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 309
    move-result-object v7

    .line 310
    add-int/lit8 v11, v11, 0x1

    .line 312
    check-cast v7, Ljava/util/Map;

    .line 314
    :try_start_4
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 317
    move-result-object v12

    .line 318
    invoke-interface {v12}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 321
    move-result-object v12

    .line 322
    :goto_8
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 325
    move-result v13

    .line 326
    if-eqz v13, :cond_d

    .line 328
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 331
    move-result-object v13

    .line 332
    check-cast v13, Ljava/util/Map$Entry;

    .line 334
    sget-object v14, Lcom/google/android/libraries/places/internal/zzbrv;->zzh:Ljava/util/Set;

    .line 336
    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 339
    move-result-object v15

    .line 340
    invoke-interface {v14, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 343
    move-result v14

    .line 344
    const-string v15, "Bad key: %s"

    .line 346
    invoke-static {v14, v15, v13}, Lcom/google/common/base/y0;->q(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 349
    goto :goto_8

    .line 350
    :catch_4
    move-exception v0

    .line 351
    goto/16 :goto_d

    .line 353
    :cond_d
    const-string v12, "clientLanguage"

    .line 355
    invoke-static {v7, v12}, Lcom/google/android/libraries/places/internal/zzbtu;->zzc(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;

    .line 358
    move-result-object v12

    .line 359
    if-eqz v12, :cond_10

    .line 361
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 364
    move-result v13

    .line 365
    if-nez v13, :cond_10

    .line 367
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 370
    move-result-object v12

    .line 371
    :cond_e
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 374
    move-result v13

    .line 375
    if-eqz v13, :cond_f

    .line 377
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 380
    move-result-object v13

    .line 381
    check-cast v13, Ljava/lang/String;

    .line 383
    const-string v14, "java"

    .line 385
    invoke-virtual {v14, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 388
    move-result v13

    .line 389
    if-eqz v13, :cond_e

    .line 391
    goto :goto_a

    .line 392
    :cond_f
    :goto_9
    move-object v7, v4

    .line 393
    goto :goto_c

    .line 394
    :cond_10
    :goto_a
    const-string v12, "percentage"

    .line 396
    invoke-static {v7, v12}, Lcom/google/android/libraries/places/internal/zzbtu;->zze(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    .line 399
    move-result-object v12

    .line 400
    if-eqz v12, :cond_13

    .line 402
    invoke-virtual {v12}, Ljava/lang/Double;->intValue()I

    .line 405
    move-result v13

    .line 406
    const/16 v14, 0x64

    .line 408
    if-ltz v13, :cond_11

    .line 410
    if-gt v13, v14, :cond_11

    .line 412
    move v15, v8

    .line 413
    goto :goto_b

    .line 414
    :cond_11
    move v15, v9

    .line 415
    :goto_b
    const-string v4, "Bad percentage: %s"

    .line 417
    invoke-static {v15, v4, v12}, Lcom/google/common/base/y0;->q(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 420
    invoke-virtual {v0, v14}, Ljava/util/Random;->nextInt(I)I

    .line 423
    move-result v4

    .line 424
    if-lt v4, v13, :cond_13

    .line 426
    :cond_12
    const/4 v7, 0x0

    .line 427
    goto :goto_c

    .line 428
    :cond_13
    const-string v4, "clientHostname"

    .line 430
    invoke-static {v7, v4}, Lcom/google/android/libraries/places/internal/zzbtu;->zzc(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;

    .line 433
    move-result-object v4

    .line 434
    if-eqz v4, :cond_15

    .line 436
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 439
    move-result v12

    .line 440
    if-nez v12, :cond_15

    .line 442
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 445
    move-result-object v4

    .line 446
    :cond_14
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 449
    move-result v12

    .line 450
    if-eqz v12, :cond_12

    .line 452
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 455
    move-result-object v12

    .line 456
    check-cast v12, Ljava/lang/String;

    .line 458
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 461
    move-result v12

    .line 462
    if-eqz v12, :cond_14

    .line 464
    :cond_15
    invoke-static {v7, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 467
    move-result-object v4

    .line 468
    if-eqz v4, :cond_17

    .line 470
    goto :goto_9

    .line 471
    :goto_c
    if-eqz v7, :cond_16

    .line 473
    goto :goto_e

    .line 474
    :cond_16
    const/4 v4, 0x0

    .line 475
    goto/16 :goto_7

    .line 477
    :cond_17
    new-instance v0, Lcom/google/common/base/VerifyException;

    .line 479
    const-string v4, "key \'%s\' missing in \'%s\'"

    .line 481
    filled-new-array {v7, v2}, [Ljava/lang/Object;

    .line 484
    move-result-object v2

    .line 485
    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 488
    move-result-object v2

    .line 489
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 492
    throw v0
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_4

    .line 493
    :goto_d
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 495
    const-string v4, "failed to pick service config choice"

    .line 497
    invoke-virtual {v2, v4}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 500
    move-result-object v2

    .line 501
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 504
    move-result-object v0

    .line 505
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 508
    move-result-object v0

    .line 509
    goto :goto_10

    .line 510
    :cond_18
    :goto_e
    if-nez v7, :cond_19

    .line 512
    const/4 v0, 0x0

    .line 513
    goto :goto_10

    .line 514
    :cond_19
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzbmk;->zza(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 517
    move-result-object v0

    .line 518
    goto :goto_10

    .line 519
    :goto_f
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 521
    const-string v4, "failed to parse TXT records"

    .line 523
    invoke-virtual {v2, v4}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 526
    move-result-object v2

    .line 527
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 530
    move-result-object v0

    .line 531
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 534
    move-result-object v0

    .line 535
    :goto_10
    if-eqz v0, :cond_1b

    .line 537
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzd()Lcom/google/android/libraries/places/internal/zzbng;

    .line 540
    move-result-object v2

    .line 541
    if-eqz v2, :cond_1a

    .line 543
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzd()Lcom/google/android/libraries/places/internal/zzbng;

    .line 546
    move-result-object v0

    .line 547
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 550
    move-result-object v4

    .line 551
    goto :goto_12

    .line 552
    :cond_1a
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzc()Ljava/lang/Object;

    .line 555
    move-result-object v0

    .line 556
    check-cast v0, Ljava/util/Map;

    .line 558
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzv:Lcom/google/android/libraries/places/internal/zzbmp;

    .line 560
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbmp;->zza(Ljava/util/Map;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 563
    move-result-object v4

    .line 564
    goto :goto_12

    .line 565
    :cond_1b
    :goto_11
    const/4 v4, 0x0

    .line 566
    goto :goto_12

    .line 567
    :cond_1c
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 569
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 571
    sget-object v5, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 573
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 576
    move-result-object v9

    .line 577
    const-string v7, "resolveServiceConfig"

    .line 579
    const-string v8, "No TXT records found for {0}"

    .line 581
    const-string v6, "io.grpc.internal.DnsNameResolver"

    .line 583
    invoke-virtual/range {v4 .. v9}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 586
    goto :goto_11

    .line 587
    :goto_12
    invoke-virtual {v3, v4}, Lcom/google/android/libraries/places/internal/zzbrm;->zzf(Lcom/google/android/libraries/places/internal/zzbmk;)V

    .line 590
    :cond_1d
    return-object v3

    .line 591
    :catchall_0
    move-exception v0

    .line 592
    goto :goto_13

    .line 593
    :catch_5
    move-exception v0

    .line 594
    move-object v4, v0

    .line 595
    goto :goto_14

    .line 596
    :goto_13
    const/4 v9, 0x0

    .line 597
    goto :goto_15

    .line 598
    :goto_14
    :try_start_5
    invoke-static {v4}, Lcom/google/common/base/v0;->w(Ljava/lang/Throwable;)V

    .line 601
    new-instance v0, Ljava/lang/RuntimeException;

    .line 603
    invoke-direct {v0, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 606
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 607
    :catchall_1
    move-exception v0

    .line 608
    move-object v9, v4

    .line 609
    :goto_15
    if-eqz v9, :cond_1e

    .line 611
    :try_start_6
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbrv;->zzg:Ljava/util/logging/Logger;

    .line 613
    sget-object v5, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 615
    const-string v6, "io.grpc.internal.DnsNameResolver"

    .line 617
    const-string v7, "resolveAddresses"

    .line 619
    const-string v8, "Address resolution failure"

    .line 621
    invoke-virtual/range {v4 .. v9}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 624
    :cond_1e
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 625
    :goto_16
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 627
    sget-object v4, Lcom/google/android/libraries/places/internal/zzbng;->zzi:Lcom/google/android/libraries/places/internal/zzbng;

    .line 629
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 632
    move-result-object v2

    .line 633
    const-string v5, "Unable to resolve host "

    .line 635
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 638
    move-result-object v2

    .line 639
    invoke-virtual {v4, v2}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 642
    move-result-object v2

    .line 643
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 646
    move-result-object v0

    .line 647
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/internal/zzbrm;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)V

    .line 650
    return-object v3
.end method

.method final synthetic zzf()Lcom/google/android/libraries/places/internal/zzbjw;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 3
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzr:I

    .line 5
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzd:Lcom/google/android/libraries/places/internal/zzbmy;

    .line 7
    invoke-static {v0, v1}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v2, v0}, Lcom/google/android/libraries/places/internal/zzbmy;->zza(Ljava/net/SocketAddress;)Lcom/google/android/libraries/places/internal/zzbmx;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbjw;

    .line 19
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbik;->zza:Lcom/google/android/libraries/places/internal/zzbik;

    .line 21
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzbjw;-><init>(Ljava/util/List;Lcom/google/android/libraries/places/internal/zzbik;)V

    .line 28
    return-object v1

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return-object v0
.end method

.method final synthetic zzh()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzq:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method final synthetic zzi()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzt:J

    .line 3
    return-wide v0
.end method

.method final synthetic zzj()Lcom/google/android/libraries/places/internal/zzbno;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzu:Lcom/google/android/libraries/places/internal/zzbno;

    .line 3
    return-object v0
.end method

.method final synthetic zzk()Lcom/google/common/base/q0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzw:Lcom/google/common/base/q0;

    .line 3
    return-object v0
.end method

.method final synthetic zzl(Z)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbrv;->zzz:Z

    .line 4
    return-void
.end method
