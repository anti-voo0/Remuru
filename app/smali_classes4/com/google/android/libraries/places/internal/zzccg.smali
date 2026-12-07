.class public Lcom/google/android/libraries/places/internal/zzccg;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final zza:Ljava/util/logging/Logger;

.field private static final zzb:[Ljava/lang/String;

.field private static final zzc:Lcom/google/android/libraries/places/internal/zzccg;


# instance fields
.field private final zzd:Ljava/security/Provider;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzccg;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccg;->zza:Ljava/util/logging/Logger;

    .line 13
    const-string v0, "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider"

    .line 15
    const-string v1, "com.google.android.libraries.stitch.sslguard.SslGuardProvider"

    .line 17
    const-string v2, "com.google.android.gms.org.conscrypt.OpenSSLProvider"

    .line 19
    const-string v3, "org.conscrypt.OpenSSLProvider"

    .line 21
    const-string v4, "com.android.org.conscrypt.OpenSSLProvider"

    .line 23
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccg;->zzb:[Ljava/lang/String;

    .line 29
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzccg;->zzh()Lcom/google/android/libraries/places/internal/zzccg;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccg;->zzc:Lcom/google/android/libraries/places/internal/zzccg;

    .line 35
    return-void
.end method

.method public constructor <init>(Ljava/security/Provider;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzccg;->zzd:Ljava/security/Provider;

    .line 6
    return-void
.end method

.method public static zze()Lcom/google/android/libraries/places/internal/zzccg;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzccg;->zzc:Lcom/google/android/libraries/places/internal/zzccg;

    .line 3
    return-object v0
.end method

.method public static zzg(Ljava/util/List;)[B
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzceu;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzceu;-><init>()V

    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/google/android/libraries/places/internal/zzcch;

    .line 19
    sget-object v4, Lcom/google/android/libraries/places/internal/zzcch;->zza:Lcom/google/android/libraries/places/internal/zzcch;

    .line 21
    if-eq v3, v4, :cond_0

    .line 23
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzcch;->toString()Ljava/lang/String;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v0, v4}, Lcom/google/android/libraries/places/internal/zzceu;->zzA(I)Lcom/google/android/libraries/places/internal/zzceu;

    .line 34
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzcch;->toString()Ljava/lang/String;

    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/internal/zzceu;->zzv(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzceu;

    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzceu;->zzb()J

    .line 47
    move-result-wide v1

    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzceu;->zzr(J)[B

    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method private static zzh()Lcom/google/android/libraries/places/internal/zzccg;
    .locals 27

    .prologue
    .line 1
    const-string v0, "org.eclipse.jetty.alpn.ALPN"

    .line 3
    const-string v1, "getApplicationProtocol"

    .line 5
    const-class v3, Lcom/google/android/libraries/places/internal/zzccg;

    .line 7
    const-class v4, Ljava/net/Socket;

    .line 9
    const-class v5, Ljavax/net/ssl/SSLSocket;

    .line 11
    invoke-static {}, Ljava/security/Security;->getProviders()[Ljava/security/Provider;

    .line 14
    move-result-object v6

    .line 15
    array-length v7, v6

    .line 16
    const-string v8, "$ServerProvider"

    .line 18
    const-string v9, "$ClientProvider"

    .line 20
    const-string v10, "$Provider"

    .line 22
    const/4 v12, 0x0

    .line 23
    :goto_0
    if-ge v12, v7, :cond_2

    .line 25
    aget-object v14, v6, v12

    .line 27
    sget-object v15, Lcom/google/android/libraries/places/internal/zzccg;->zzb:[Ljava/lang/String;

    .line 29
    const/16 v16, 0x1

    .line 31
    array-length v2, v15

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_1
    const/4 v11, 0x5

    .line 34
    if-ge v2, v11, :cond_1

    .line 36
    aget-object v11, v15, v2

    .line 38
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move-result-object v18

    .line 42
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 45
    move-result-object v13

    .line 46
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v13

    .line 50
    if-eqz v13, :cond_0

    .line 52
    sget-object v18, Lcom/google/android/libraries/places/internal/zzccg;->zza:Ljava/util/logging/Logger;

    .line 54
    sget-object v19, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 56
    const-string v21, "getAndroidSecurityProvider"

    .line 58
    const-string v22, "Found registered provider {0}"

    .line 60
    const-string v20, "io.grpc.okhttp.internal.Platform"

    .line 62
    move-object/from16 v23, v11

    .line 64
    invoke-virtual/range {v18 .. v23}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    move-object/from16 v25, v14

    .line 69
    goto :goto_2

    .line 70
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    add-int/lit8 v12, v12, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    const/16 v16, 0x1

    .line 78
    const/16 v25, 0x0

    .line 80
    :goto_2
    if-eqz v25, :cond_5

    .line 82
    new-instance v1, Lcom/google/android/libraries/places/internal/zzccb;

    .line 84
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 86
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 89
    move-result-object v0

    .line 90
    const-string v2, "setUseSessionTickets"

    .line 92
    const/4 v5, 0x0

    .line 93
    invoke-direct {v1, v5, v2, v0}, Lcom/google/android/libraries/places/internal/zzccb;-><init>(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 96
    new-instance v2, Lcom/google/android/libraries/places/internal/zzccb;

    .line 98
    const-class v0, Ljava/lang/String;

    .line 100
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 103
    move-result-object v0

    .line 104
    const-string v6, "setHostname"

    .line 106
    invoke-direct {v2, v5, v6, v0}, Lcom/google/android/libraries/places/internal/zzccb;-><init>(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 109
    new-instance v6, Lcom/google/android/libraries/places/internal/zzccb;

    .line 111
    const/4 v0, 0x0

    .line 112
    new-array v0, v0, [Ljava/lang/Class;

    .line 114
    const-string v7, "getAlpnSelectedProtocol"

    .line 116
    const-class v8, [B

    .line 118
    invoke-direct {v6, v8, v7, v0}, Lcom/google/android/libraries/places/internal/zzccb;-><init>(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 121
    new-instance v7, Lcom/google/android/libraries/places/internal/zzccb;

    .line 123
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 126
    move-result-object v0

    .line 127
    const-string v8, "setAlpnProtocols"

    .line 129
    invoke-direct {v7, v5, v8, v0}, Lcom/google/android/libraries/places/internal/zzccb;-><init>(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 132
    :try_start_0
    const-string v0, "android.net.TrafficStats"

    .line 134
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 137
    move-result-object v0

    .line 138
    const-string v5, "tagSocket"

    .line 140
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 143
    move-result-object v8

    .line 144
    invoke-virtual {v0, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 147
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    :try_start_1
    const-string v8, "untagSocket"

    .line 150
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v0, v8, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 157
    move-result-object v13
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 158
    move-object/from16 v21, v5

    .line 160
    move-object/from16 v22, v13

    .line 162
    goto :goto_3

    .line 163
    :catch_0
    const/4 v5, 0x0

    .line 164
    :catch_1
    move-object/from16 v21, v5

    .line 166
    const/16 v22, 0x0

    .line 168
    :goto_3
    invoke-virtual/range {v25 .. v25}, Ljava/security/Provider;->getName()Ljava/lang/String;

    .line 171
    move-result-object v0

    .line 172
    const-string v4, "GmsCore_OpenSSL"

    .line 174
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_3

    .line 180
    invoke-virtual/range {v25 .. v25}, Ljava/security/Provider;->getName()Ljava/lang/String;

    .line 183
    move-result-object v0

    .line 184
    const-string v4, "Conscrypt"

    .line 186
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    move-result v0

    .line 190
    if-nez v0, :cond_3

    .line 192
    invoke-virtual/range {v25 .. v25}, Ljava/security/Provider;->getName()Ljava/lang/String;

    .line 195
    move-result-object v0

    .line 196
    const-string v4, "Ssl_Guard"

    .line 198
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_4

    .line 204
    :cond_3
    :goto_4
    move/from16 v26, v16

    .line 206
    goto :goto_6

    .line 207
    :cond_4
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 210
    move-result-object v0

    .line 211
    const-string v4, "android.net.Network"

    .line 213
    invoke-virtual {v0, v4}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 216
    goto :goto_4

    .line 217
    :catch_2
    move-exception v0

    .line 218
    move-object v13, v0

    .line 219
    sget-object v8, Lcom/google/android/libraries/places/internal/zzccg;->zza:Ljava/util/logging/Logger;

    .line 221
    sget-object v9, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 223
    const-string v11, "isAtLeastAndroid5"

    .line 225
    const-string v12, "Can\'t find class"

    .line 227
    const-string v10, "io.grpc.okhttp.internal.Platform"

    .line 229
    invoke-virtual/range {v8 .. v13}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 232
    :try_start_3
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 235
    move-result-object v0

    .line 236
    const-string v3, "android.app.ActivityOptions"

    .line 238
    invoke-virtual {v0, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_3

    .line 241
    const/4 v0, 0x2

    .line 242
    :goto_5
    move/from16 v26, v0

    .line 244
    goto :goto_6

    .line 245
    :catch_3
    move-exception v0

    .line 246
    move-object v13, v0

    .line 247
    sget-object v8, Lcom/google/android/libraries/places/internal/zzccg;->zza:Ljava/util/logging/Logger;

    .line 249
    sget-object v9, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 251
    const-string v11, "isAtLeastAndroid41"

    .line 253
    const-string v12, "Can\'t find class"

    .line 255
    const-string v10, "io.grpc.okhttp.internal.Platform"

    .line 257
    invoke-virtual/range {v8 .. v13}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 260
    const/4 v0, 0x3

    .line 261
    goto :goto_5

    .line 262
    :goto_6
    new-instance v18, Lcom/google/android/libraries/places/internal/zzccc;

    .line 264
    move-object/from16 v19, v1

    .line 266
    move-object/from16 v20, v2

    .line 268
    move-object/from16 v23, v6

    .line 270
    move-object/from16 v24, v7

    .line 272
    invoke-direct/range {v18 .. v26}, Lcom/google/android/libraries/places/internal/zzccc;-><init>(Lcom/google/android/libraries/places/internal/zzccb;Lcom/google/android/libraries/places/internal/zzccb;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lcom/google/android/libraries/places/internal/zzccb;Lcom/google/android/libraries/places/internal/zzccb;Ljava/security/Provider;I)V

    .line 275
    return-object v18

    .line 276
    :cond_5
    :try_start_4
    invoke-static {}, Ljavax/net/ssl/SSLContext;->getDefault()Ljavax/net/ssl/SSLContext;

    .line 279
    move-result-object v2

    .line 280
    invoke-virtual {v2}, Ljavax/net/ssl/SSLContext;->getProvider()Ljava/security/Provider;

    .line 283
    move-result-object v2
    :try_end_4
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_4 .. :try_end_4} :catch_7

    .line 284
    :try_start_5
    const-string v3, "TLS"

    .line 286
    invoke-static {v3, v2}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljavax/net/ssl/SSLContext;

    .line 289
    move-result-object v3

    .line 290
    const/4 v4, 0x0

    .line 291
    invoke-virtual {v3, v4, v4, v4}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 294
    invoke-virtual {v3}, Ljavax/net/ssl/SSLContext;->createSSLEngine()Ljavax/net/ssl/SSLEngine;

    .line 297
    move-result-object v3

    .line 298
    const-class v6, Ljavax/net/ssl/SSLEngine;

    .line 300
    invoke-virtual {v6, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 303
    move-result-object v6

    .line 304
    invoke-virtual {v6, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    const-class v3, Ljavax/net/ssl/SSLParameters;

    .line 309
    const-string v4, "setApplicationProtocols"

    .line 311
    const-class v6, [Ljava/lang/String;

    .line 313
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 316
    move-result-object v6

    .line 317
    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 320
    move-result-object v3

    .line 321
    const/4 v4, 0x0

    .line 322
    invoke-virtual {v5, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 325
    move-result-object v1

    .line 326
    new-instance v6, Lcom/google/android/libraries/places/internal/zzccd;

    .line 328
    invoke-direct {v6, v2, v3, v1, v4}, Lcom/google/android/libraries/places/internal/zzccd;-><init>(Ljava/security/Provider;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;[B)V
    :try_end_5
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/security/KeyManagementException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/NoSuchMethodException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_5 .. :try_end_5} :catch_4

    .line 331
    return-object v6

    .line 332
    :catch_4
    :try_start_6
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 335
    move-result-object v1

    .line 336
    new-instance v3, Ljava/lang/StringBuilder;

    .line 338
    const/16 v4, 0x24

    .line 340
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 343
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    move-result-object v3

    .line 353
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 356
    move-result-object v3

    .line 357
    new-instance v4, Ljava/lang/StringBuilder;

    .line 359
    const/16 v6, 0x2a

    .line 361
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 364
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    move-result-object v4

    .line 374
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 377
    move-result-object v15

    .line 378
    new-instance v4, Ljava/lang/StringBuilder;

    .line 380
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 383
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    move-result-object v0

    .line 393
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 396
    move-result-object v16

    .line 397
    const-string v0, "put"

    .line 399
    filled-new-array {v5, v3}, [Ljava/lang/Class;

    .line 402
    move-result-object v3

    .line 403
    invoke-virtual {v1, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 406
    move-result-object v12

    .line 407
    const-string v0, "get"

    .line 409
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 412
    move-result-object v3

    .line 413
    invoke-virtual {v1, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 416
    move-result-object v13

    .line 417
    const-string v0, "remove"

    .line 419
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 422
    move-result-object v3

    .line 423
    invoke-virtual {v1, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 426
    move-result-object v14

    .line 427
    new-instance v11, Lcom/google/android/libraries/places/internal/zzcce;
    :try_end_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Ljava/lang/NoSuchMethodException; {:try_start_6 .. :try_end_6} :catch_6

    .line 429
    move-object/from16 v17, v2

    .line 431
    :try_start_7
    invoke-direct/range {v11 .. v17}, Lcom/google/android/libraries/places/internal/zzcce;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Class;Ljava/security/Provider;)V
    :try_end_7
    .catch Ljava/lang/ClassNotFoundException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Ljava/lang/NoSuchMethodException; {:try_start_7 .. :try_end_7} :catch_5

    .line 434
    return-object v11

    .line 435
    :catch_5
    move-object/from16 v0, v17

    .line 437
    goto :goto_7

    .line 438
    :catch_6
    move-object v0, v2

    .line 439
    :goto_7
    new-instance v1, Lcom/google/android/libraries/places/internal/zzccg;

    .line 441
    invoke-direct {v1, v0}, Lcom/google/android/libraries/places/internal/zzccg;-><init>(Ljava/security/Provider;)V

    .line 444
    return-object v1

    .line 445
    :catch_7
    move-exception v0

    .line 446
    new-instance v1, Ljava/lang/RuntimeException;

    .line 448
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 451
    throw v1
.end method


# virtual methods
.method public zza(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public zzb(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public zzc()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    return v0
.end method

.method public zzd(Ljavax/net/ssl/SSLSocket;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final zzf()Ljava/security/Provider;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzccg;->zzd:Ljava/security/Provider;

    .line 3
    return-object v0
.end method
