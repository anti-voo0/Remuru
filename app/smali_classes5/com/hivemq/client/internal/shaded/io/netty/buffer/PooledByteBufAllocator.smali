.class public Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;
.source "PooledByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetricProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final CACHE_NOT_USED:I = 0x0

.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

.field private static final DEFAULT_CACHE_TRIM_INTERVAL:I

.field private static final DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

.field private static final DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT:I

.field static final DEFAULT_MAX_CACHED_BUFFER_CAPACITY:I

.field static final DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK:I

.field private static final DEFAULT_MAX_ORDER:I

.field private static final DEFAULT_NORMAL_CACHE_SIZE:I

.field private static final DEFAULT_NUM_DIRECT_ARENA:I

.field private static final DEFAULT_NUM_HEAP_ARENA:I

.field private static final DEFAULT_PAGE_SIZE:I

.field private static final DEFAULT_SMALL_CACHE_SIZE:I

.field private static final DEFAULT_USE_CACHE_FOR_ALL_THREADS:Z

.field private static final MAX_CHUNK_SIZE:I = 0x40000000

.field private static final MIN_PAGE_SIZE:I = 0x1000

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final chunkSize:I

.field private final directArenaMetrics:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation
.end field

.field private final directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private final heapArenaMetrics:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation
.end field

.field private final heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
            "[B>;"
        }
    .end annotation
.end field

.field private final metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;

.field private final normalCacheSize:I

.field private final smallCacheSize:I

.field private final threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

.field private final trimTask:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.allocator.directMemoryCacheAlignment"

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 15
    move-result v0

    .line 16
    const-string v2, "com.hivemq.client.internal.shaded.io.netty.allocator.pageSize"

    .line 18
    const/16 v3, 0x2000

    .line 20
    invoke-static {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 23
    move-result v2

    .line 24
    const/4 v4, 0x0

    .line 25
    :try_start_0
    invoke-static {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->validateAndCalculatePageShifts(II)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    move v5, v2

    .line 29
    move-object v2, v4

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    move-object v2, v0

    .line 33
    move v0, v1

    .line 34
    move v5, v3

    .line 35
    :goto_0
    sput v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_PAGE_SIZE:I

    .line 37
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT:I

    .line 39
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.allocator.maxOrder"

    .line 41
    const/16 v6, 0x9

    .line 43
    invoke-static {v0, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 46
    move-result v0

    .line 47
    :try_start_1
    invoke-static {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->validateAndCalculateChunkSize(II)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    move v6, v0

    .line 51
    goto :goto_1

    .line 52
    :catchall_1
    move-exception v0

    .line 53
    move-object v4, v0

    .line 54
    :goto_1
    sput v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_MAX_ORDER:I

    .line 56
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;->availableProcessors()I

    .line 63
    move-result v5

    .line 64
    mul-int/lit8 v5, v5, 0x2

    .line 66
    sget v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_PAGE_SIZE:I

    .line 68
    shl-int v8, v7, v6

    .line 70
    int-to-long v9, v5

    .line 71
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 74
    move-result-wide v11

    .line 75
    int-to-long v13, v8

    .line 76
    div-long/2addr v11, v13

    .line 77
    const-wide/16 v15, 0x2

    .line 79
    div-long/2addr v11, v15

    .line 80
    const-wide/16 v17, 0x3

    .line 82
    div-long v11, v11, v17

    .line 84
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->min(JJ)J

    .line 87
    move-result-wide v11

    .line 88
    long-to-int v0, v11

    .line 89
    const-string v5, "com.hivemq.client.internal.shaded.io.netty.allocator.numHeapArenas"

    .line 91
    invoke-static {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 94
    move-result v0

    .line 95
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 98
    move-result v0

    .line 99
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_HEAP_ARENA:I

    .line 101
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->maxDirectMemory()J

    .line 104
    move-result-wide v11

    .line 105
    div-long/2addr v11, v13

    .line 106
    div-long/2addr v11, v15

    .line 107
    div-long v11, v11, v17

    .line 109
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->min(JJ)J

    .line 112
    move-result-wide v8

    .line 113
    long-to-int v5, v8

    .line 114
    const-string v8, "com.hivemq.client.internal.shaded.io.netty.allocator.numDirectArenas"

    .line 116
    invoke-static {v8, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 119
    move-result v5

    .line 120
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 123
    move-result v5

    .line 124
    sput v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_DIRECT_ARENA:I

    .line 126
    const-string v8, "com.hivemq.client.internal.shaded.io.netty.allocator.smallCacheSize"

    .line 128
    const/16 v9, 0x100

    .line 130
    invoke-static {v8, v9}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 133
    move-result v8

    .line 134
    sput v8, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_SMALL_CACHE_SIZE:I

    .line 136
    const-string v9, "com.hivemq.client.internal.shaded.io.netty.allocator.normalCacheSize"

    .line 138
    const/16 v10, 0x40

    .line 140
    invoke-static {v9, v10}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 143
    move-result v9

    .line 144
    sput v9, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NORMAL_CACHE_SIZE:I

    .line 146
    const-string v10, "com.hivemq.client.internal.shaded.io.netty.allocator.maxCachedBufferCapacity"

    .line 148
    const v11, 0x8000

    .line 151
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 154
    move-result v10

    .line 155
    sput v10, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_MAX_CACHED_BUFFER_CAPACITY:I

    .line 157
    const-string v11, "com.hivemq.client.internal.shaded.io.netty.allocator.cacheTrimInterval"

    .line 159
    invoke-static {v11, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 162
    move-result v3

    .line 163
    sput v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL:I

    .line 165
    const-string v11, "com.hivemq.client.internal.shaded.io.netty.allocation.cacheTrimIntervalMillis"

    .line 167
    invoke-static {v11}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->contains(Ljava/lang/String;)Z

    .line 170
    move-result v12

    .line 171
    const-wide/16 v13, 0x0

    .line 173
    const-string v15, "com.hivemq.client.internal.shaded.io.netty.allocator.cacheTrimIntervalMillis"

    .line 175
    if-eqz v12, :cond_1

    .line 177
    sget-object v12, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 179
    const-string v1, "-Dio.netty.allocation.cacheTrimIntervalMillis is deprecated, use -Dio.netty.allocator.cacheTrimIntervalMillis"

    .line 181
    invoke-interface {v12, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 184
    invoke-static {v15}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->contains(Ljava/lang/String;)Z

    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_0

    .line 190
    invoke-static {v15, v13, v14}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getLong(Ljava/lang/String;J)J

    .line 193
    move-result-wide v11

    .line 194
    sput-wide v11, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

    .line 196
    goto :goto_2

    .line 197
    :cond_0
    invoke-static {v11, v13, v14}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getLong(Ljava/lang/String;J)J

    .line 200
    move-result-wide v11

    .line 201
    sput-wide v11, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

    .line 203
    goto :goto_2

    .line 204
    :cond_1
    invoke-static {v15, v13, v14}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getLong(Ljava/lang/String;J)J

    .line 207
    move-result-wide v11

    .line 208
    sput-wide v11, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

    .line 210
    :goto_2
    const-string v1, "com.hivemq.client.internal.shaded.io.netty.allocator.useCacheForAllThreads"

    .line 212
    const/4 v11, 0x0

    .line 213
    invoke-static {v1, v11}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 216
    move-result v1

    .line 217
    sput-boolean v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_USE_CACHE_FOR_ALL_THREADS:Z

    .line 219
    const-string v11, "com.hivemq.client.internal.shaded.io.netty.allocator.maxCachedByteBuffersPerChunk"

    .line 221
    const/16 v12, 0x3ff

    .line 223
    invoke-static {v11, v12}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 226
    move-result v11

    .line 227
    sput v11, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK:I

    .line 229
    sget-object v12, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 231
    invoke-interface {v12}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 234
    move-result v13

    .line 235
    if-eqz v13, :cond_4

    .line 237
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 240
    move-result-object v0

    .line 241
    const-string v13, "-Dio.netty.allocator.numHeapArenas: {}"

    .line 243
    invoke-interface {v12, v13, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 246
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 249
    move-result-object v0

    .line 250
    const-string v5, "-Dio.netty.allocator.numDirectArenas: {}"

    .line 252
    invoke-interface {v12, v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 255
    const-string v0, "-Dio.netty.allocator.pageSize: {}"

    .line 257
    if-nez v2, :cond_2

    .line 259
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 262
    move-result-object v2

    .line 263
    invoke-interface {v12, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 266
    goto :goto_3

    .line 267
    :cond_2
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 270
    move-result-object v5

    .line 271
    invoke-interface {v12, v0, v5, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 274
    :goto_3
    const-string v0, "-Dio.netty.allocator.maxOrder: {}"

    .line 276
    if-nez v4, :cond_3

    .line 278
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    move-result-object v2

    .line 282
    invoke-interface {v12, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 285
    goto :goto_4

    .line 286
    :cond_3
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    move-result-object v2

    .line 290
    invoke-interface {v12, v0, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 293
    :goto_4
    shl-int v0, v7, v6

    .line 295
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    move-result-object v0

    .line 299
    const-string v2, "-Dio.netty.allocator.chunkSize: {}"

    .line 301
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 304
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 307
    move-result-object v0

    .line 308
    const-string v2, "-Dio.netty.allocator.smallCacheSize: {}"

    .line 310
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 313
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 316
    move-result-object v0

    .line 317
    const-string v2, "-Dio.netty.allocator.normalCacheSize: {}"

    .line 319
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 322
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 325
    move-result-object v0

    .line 326
    const-string v2, "-Dio.netty.allocator.maxCachedBufferCapacity: {}"

    .line 328
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 331
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 334
    move-result-object v0

    .line 335
    const-string v2, "-Dio.netty.allocator.cacheTrimInterval: {}"

    .line 337
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 340
    sget-wide v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

    .line 342
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 345
    move-result-object v0

    .line 346
    const-string v2, "-Dio.netty.allocator.cacheTrimIntervalMillis: {}"

    .line 348
    invoke-interface {v12, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 351
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 354
    move-result-object v0

    .line 355
    const-string v1, "-Dio.netty.allocator.useCacheForAllThreads: {}"

    .line 357
    invoke-interface {v12, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 360
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 363
    move-result-object v0

    .line 364
    const-string v1, "-Dio.netty.allocator.maxCachedByteBuffersPerChunk: {}"

    .line 366
    invoke-interface {v12, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 369
    :cond_4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 371
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBufferPreferred()Z

    .line 374
    move-result v1

    .line 375
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(Z)V

    .line 378
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 380
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 6

    .prologue
    const/4 v1, 0x0

    move-object v0, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIII)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 6

    .prologue
    .line 2
    sget v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_HEAP_ARENA:I

    sget v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_DIRECT_ARENA:I

    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_PAGE_SIZE:I

    sget v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_MAX_ORDER:I

    move-object v0, p0

    move v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIII)V

    return-void
.end method

.method public constructor <init>(ZIIII)V
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    sget v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_SMALL_CACHE_SIZE:I

    sget v8, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NORMAL_CACHE_SIZE:I

    const/4 v6, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIIIIII)V

    return-void
.end method

.method public constructor <init>(ZIIIIIII)V
    .locals 10
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    sget-boolean v8, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_USE_CACHE_FOR_ALL_THREADS:Z

    sget v9, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT:I

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move/from16 v6, p7

    move/from16 v7, p8

    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIIIIIZI)V

    return-void
.end method

.method public constructor <init>(ZIIIIIIIZ)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    move p6, p5

    move p5, p4

    move p4, p3

    move p3, p2

    move p2, p1

    move-object p1, p0

    .line 6
    invoke-direct/range {p1 .. p9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIIIIIZ)V

    return-void
.end method

.method public constructor <init>(ZIIIIIIIZI)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    move p6, p5

    move p5, p4

    move p4, p3

    move p3, p2

    move p2, p1

    move-object p1, p0

    .line 8
    invoke-direct/range {p1 .. p10}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIIIIIZI)V

    return-void
.end method

.method public constructor <init>(ZIIIIIIZ)V
    .locals 10

    .prologue
    .line 7
    sget v9, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT:I

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;-><init>(ZIIIIIIZI)V

    return-void
.end method

.method public constructor <init>(ZIIIIIIZI)V
    .locals 1

    .prologue
    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;-><init>(Z)V

    .line 10
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$1;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->trimTask:Ljava/lang/Runnable;

    .line 11
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    invoke-direct {p1, p0, p8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;Z)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 12
    iput p6, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->smallCacheSize:I

    .line 13
    iput p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->normalCacheSize:I

    if-eqz p9, :cond_1

    .line 14
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasAlignDirectByteBuffer()Z

    move-result p1

    if-eqz p1, :cond_0

    int-to-long p6, p4

    .line 15
    invoke-static {p6, p7, p9}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->align(JI)J

    move-result-wide p6

    long-to-int p4, p6

    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Buffer alignment is not supported. Either Unsafe or ByteBuffer.alignSlice() must be available."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_1
    :goto_0
    invoke-static {p4, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->validateAndCalculateChunkSize(II)I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->chunkSize:I

    .line 18
    const-string p1, "nHeapArena"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 19
    const-string p1, "nDirectArena"

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 20
    const-string p1, "directMemoryCacheAlignment"

    invoke-static {p9, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    if-lez p9, :cond_3

    .line 21
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->isDirectMemoryCacheAlignmentSupported()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    .line 22
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "directMemoryCacheAlignment is not supported"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    neg-int p1, p9

    and-int/2addr p1, p9

    if-ne p1, p9, :cond_8

    .line 23
    invoke-static {p4, p9}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->validateAndCalculatePageShifts(II)I

    move-result p6

    const/4 p1, 0x0

    const/4 p5, 0x0

    if-lez p2, :cond_5

    .line 24
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->newArenaArray(I)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    move-result-object p2

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 25
    new-instance p7, Ljava/util/ArrayList;

    array-length p2, p2

    invoke-direct {p7, p2}, Ljava/util/ArrayList;-><init>(I)V

    move p2, p5

    .line 26
    :goto_2
    iget-object p8, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    array-length p8, p8

    if-ge p2, p8, :cond_4

    .line 27
    new-instance p8, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;

    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->chunkSize:I

    invoke-direct {p8, p0, p4, p6, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$HeapArena;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;III)V

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    aput-object p8, v0, p2

    .line 29
    invoke-virtual {p7, p8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    .line 30
    :cond_4
    invoke-static {p7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenaMetrics:Ljava/util/List;

    goto :goto_3

    .line 31
    :cond_5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 32
    sget-object p2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenaMetrics:Ljava/util/List;

    :goto_3
    if-lez p3, :cond_7

    .line 33
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->newArenaArray(I)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 34
    new-instance p2, Ljava/util/ArrayList;

    array-length p1, p1

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    move p1, p5

    .line 35
    :goto_4
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    array-length p3, p3

    if-ge p1, p3, :cond_6

    .line 36
    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;

    iget p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->chunkSize:I

    move p5, p4

    move p8, p9

    move-object p4, p0

    invoke-direct/range {p3 .. p8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$DirectArena;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;IIII)V

    .line 37
    iget-object p7, p4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    aput-object p3, p7, p1

    .line 38
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    move p4, p5

    goto :goto_4

    :cond_6
    move-object p4, p0

    .line 39
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenaMetrics:Ljava/util/List;

    goto :goto_5

    :cond_7
    move-object p4, p0

    .line 40
    iput-object p1, p4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 41
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenaMetrics:Ljava/util/List;

    .line 42
    :goto_5
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)V

    iput-object p1, p4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;

    return-void

    :cond_8
    move-object p4, p0

    move p8, p9

    .line 43
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "directMemoryCacheAlignment: "

    const-string p3, " (expected: power of two)"

    .line 44
    invoke-static {p2, p8, p3}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    return-object p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->smallCacheSize:I

    .line 3
    return p0
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->normalCacheSize:I

    .line 3
    return p0
.end method

.method static synthetic access$400()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL:I

    .line 3
    return v0
.end method

.method static synthetic access$500()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_CACHE_TRIM_INTERVAL_MILLIS:J

    .line 3
    return-wide v0
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->trimTask:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method public static defaultMaxOrder()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_MAX_ORDER:I

    .line 3
    return v0
.end method

.method public static defaultNormalCacheSize()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NORMAL_CACHE_SIZE:I

    .line 3
    return v0
.end method

.method public static defaultNumDirectArena()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_DIRECT_ARENA:I

    .line 3
    return v0
.end method

.method public static defaultNumHeapArena()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_NUM_HEAP_ARENA:I

    .line 3
    return v0
.end method

.method public static defaultPageSize()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_PAGE_SIZE:I

    .line 3
    return v0
.end method

.method public static defaultPreferDirect()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBufferPreferred()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static defaultSmallCacheSize()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_SMALL_CACHE_SIZE:I

    .line 3
    return v0
.end method

.method public static defaultTinyCacheSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public static defaultUseCacheForAllThreads()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->DEFAULT_USE_CACHE_FOR_ALL_THREADS:Z

    .line 3
    return v0
.end method

.method public static isDirectMemoryCacheAlignmentSupported()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static newArenaArray(I)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)[",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-array p0, p0, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    return-object p0
.end method

.method private static pinnedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
            "*>;)J"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-wide/16 v0, -0x1

    .line 5
    return-wide v0

    .line 6
    :cond_0
    array-length v0, p0

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-wide v4, v1

    .line 11
    :goto_0
    if-ge v3, v0, :cond_2

    .line 13
    aget-object v6, p0, v3

    .line 15
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numPinnedBytes()J

    .line 18
    move-result-wide v6

    .line 19
    add-long/2addr v4, v6

    .line 20
    cmp-long v6, v4, v1

    .line 22
    if-gez v6, :cond_1

    .line 24
    const-wide v0, 0x7fffffffffffffffL

    .line 29
    return-wide v0

    .line 30
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-wide v4
.end method

.method private static usedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena<",
            "*>;)J"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-wide/16 v0, -0x1

    .line 5
    return-wide v0

    .line 6
    :cond_0
    array-length v0, p0

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-wide v4, v1

    .line 11
    :goto_0
    if-ge v3, v0, :cond_2

    .line 13
    aget-object v6, p0, v3

    .line 15
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numActiveBytes()J

    .line 18
    move-result-wide v6

    .line 19
    add-long/2addr v4, v6

    .line 20
    cmp-long v6, v4, v1

    .line 22
    if-gez v6, :cond_1

    .line 24
    const-wide v0, 0x7fffffffffffffffL

    .line 29
    return-wide v0

    .line 30
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-wide v4
.end method

.method private static validateAndCalculateChunkSize(II)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0xe

    .line 3
    if-gt p1, v0, :cond_2

    .line 5
    move v1, p0

    .line 6
    move v0, p1

    .line 7
    :goto_0
    if-lez v0, :cond_1

    .line 9
    const/high16 v2, 0x20000000

    .line 11
    if-gt v1, v2, :cond_0

    .line 13
    shl-int/lit8 v1, v1, 0x1

    .line 15
    add-int/lit8 v0, v0, -0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    move-result-object p1

    .line 28
    const/high16 v1, 0x40000000    # 2.0f

    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object v1

    .line 34
    filled-new-array {p0, p1, v1}, [Ljava/lang/Object;

    .line 37
    move-result-object p0

    .line 38
    const-string p1, "pageSize (%d) << maxOrder (%d) must not exceed %d"

    .line 40
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    throw v0

    .line 48
    :cond_1
    return v1

    .line 49
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    const-string v0, "maxOrder: "

    .line 53
    const-string v1, " (expected: 0-14)"

    .line 55
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p0
.end method

.method private static validateAndCalculatePageShifts(II)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x1000

    .line 3
    const-string v1, "pageSize: "

    .line 5
    if-lt p0, v0, :cond_2

    .line 7
    add-int/lit8 v0, p0, -0x1

    .line 9
    and-int/2addr v0, p0

    .line 10
    if-nez v0, :cond_1

    .line 12
    if-lt p0, p1, :cond_0

    .line 14
    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    .line 17
    move-result p0

    .line 18
    rsub-int/lit8 p0, p0, 0x1f

    .line 20
    return p0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    const-string v2, "Alignment cannot be greater than page size. Alignment: "

    .line 27
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    const-string p1, ", page size: "

    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    const/16 p0, 0x2e

    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw v0

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string v0, " (expected: power of 2)"

    .line 58
    invoke-static {v1, p0, v0}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object p0

    .line 62
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1

    .line 66
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 68
    const-string v0, " (expected: 4096)"

    .line 70
    invoke-static {v1, p0, v0}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw p1
.end method


# virtual methods
.method public final chunkSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->chunkSize:I

    .line 3
    return v0
.end method

.method public directArenas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenaMetrics:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public dumpStats()Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    array-length v0, v0

    .line 9
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    const/16 v3, 0x200

    .line 13
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    const-string v3, " heap arena(s):"

    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    if-lez v0, :cond_1

    .line 31
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 33
    array-length v3, v0

    .line 34
    move v4, v1

    .line 35
    :goto_1
    if-ge v4, v3, :cond_1

    .line 37
    aget-object v5, v0, v4

    .line 39
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 47
    if-nez v0, :cond_2

    .line 49
    move v0, v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    array-length v0, v0

    .line 52
    :goto_2
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    const-string v3, " direct arena(s):"

    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    if-lez v0, :cond_3

    .line 67
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 69
    array-length v3, v0

    .line 70
    :goto_3
    if-ge v1, v3, :cond_3

    .line 72
    aget-object v4, v0, v1

    .line 74
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    add-int/lit8 v1, v1, 0x1

    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    move-result-object v0

    .line 84
    return-object v0
.end method

.method public freeThreadLocalCache()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->remove()V

    .line 6
    return-void
.end method

.method public hasThreadLocalCache()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->isSet()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public heapArenas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArenaMetric;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenaMetrics:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public isDirectBufferPooled()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    if-eqz v0, :cond_0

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

.method public bridge synthetic metric()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocatorMetric;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->metric()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;

    move-result-object v0

    return-object v0
.end method

.method public metric()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->metric:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocatorMetric;

    return-object v0
.end method

.method protected newDirectBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 9
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->directArena:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;

    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnsafeByteBufUtil;->newUnsafeDirectByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;

    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDirectByteBuf;

    .line 31
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V

    .line 34
    move-object p1, v0

    .line 35
    :goto_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method protected newHeapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 9
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->heapArena:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1, v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;

    .line 16
    move-result-object p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;

    .line 26
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V

    .line 29
    :goto_0
    move-object p1, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;

    .line 33
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledHeapByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBufAllocator;->toLeakAwareBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public normalCacheSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->normalCacheSize:I

    .line 3
    return v0
.end method

.method public numDirectArenas()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenaMetrics:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numHeapArenas()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenaMetrics:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public numThreadLocalCaches()I
    .locals 5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 8
    :goto_0
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_1

    .line 11
    return v1

    .line 12
    :cond_1
    array-length v2, v0

    .line 13
    move v3, v1

    .line 14
    :goto_1
    if-ge v1, v2, :cond_2

    .line 16
    aget-object v4, v0, v1

    .line 18
    iget-object v4, v4, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;->numThreadCaches:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 23
    move-result v4

    .line 24
    add-int/2addr v3, v4

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    return v3
.end method

.method public final pinnedDirectMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->pinnedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final pinnedHeapMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->pinnedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public smallCacheSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->smallCacheSize:I

    .line 3
    return v0
.end method

.method final threadCache()Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 9
    return-object v0
.end method

.method public tinyCacheSize()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public trimCurrentThreadCache()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->threadCache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->getIfExists()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->trim()V

    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method final usedDirectMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->directArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->usedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method final usedHeapMemory()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->heapArenas:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->usedMemory([Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
