.class public Lde/mindpipe/android/logging/log4j/LogCatAppender;
.super Lorg/apache/log4j/AppenderSkeleton;
.source "LogCatAppender.java"


# instance fields
.field protected tagLayout:Lorg/apache/log4j/Layout;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 5
    new-instance v0, Lorg/apache/log4j/PatternLayout;

    const-string v1, "%m%n"

    invoke-direct {v0, v1}, Lorg/apache/log4j/PatternLayout;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;-><init>(Lorg/apache/log4j/Layout;)V

    return-void
.end method

.method public constructor <init>(Lorg/apache/log4j/Layout;)V
    .locals 2

    .prologue
    .line 4
    new-instance v0, Lorg/apache/log4j/PatternLayout;

    const-string v1, "%c"

    invoke-direct {v0, v1}, Lorg/apache/log4j/PatternLayout;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;-><init>(Lorg/apache/log4j/Layout;Lorg/apache/log4j/Layout;)V

    return-void
.end method

.method public constructor <init>(Lorg/apache/log4j/Layout;Lorg/apache/log4j/Layout;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/apache/log4j/AppenderSkeleton;-><init>()V

    .line 2
    iput-object p2, p0, Lde/mindpipe/android/logging/log4j/LogCatAppender;->tagLayout:Lorg/apache/log4j/Layout;

    .line 3
    invoke-virtual {p0, p1}, Lorg/apache/log4j/AppenderSkeleton;->setLayout(Lorg/apache/log4j/Layout;)V

    return-void
.end method


# virtual methods
.method protected append(Lorg/apache/log4j/spi/LoggingEvent;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getLevel()Lorg/apache/log4j/Level;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/apache/log4j/Priority;->toInt()I

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1388

    .line 11
    if-eq v0, v1, :cond_a

    .line 13
    const/16 v1, 0x2710

    .line 15
    if-eq v0, v1, :cond_8

    .line 17
    const/16 v1, 0x4e20

    .line 19
    if-eq v0, v1, :cond_6

    .line 21
    const/16 v1, 0x7530

    .line 23
    if-eq v0, v1, :cond_4

    .line 25
    const v1, 0x9c40

    .line 28
    if-eq v0, v1, :cond_2

    .line 30
    const v1, 0xc350

    .line 33
    if-eq v0, v1, :cond_0

    .line 35
    return-void

    .line 36
    :cond_0
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 65
    move-result-object p1

    .line 66
    invoke-static {v0, v1, p1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    return-void

    .line 70
    :cond_1
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 85
    move-result-object p1

    .line 86
    invoke-static {v0, p1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    return-void

    .line 90
    :cond_2
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 93
    move-result-object v0

    .line 94
    if-eqz v0, :cond_3

    .line 96
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 103
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 110
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 117
    return-void

    .line 118
    :cond_3
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 125
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 132
    return-void

    .line 133
    :cond_4
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_5

    .line 139
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 146
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 153
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 160
    return-void

    .line 161
    :cond_5
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 168
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 175
    return-void

    .line 176
    :cond_6
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_7

    .line 182
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 189
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 196
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 203
    return-void

    .line 204
    :cond_7
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 211
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 218
    return-void

    .line 219
    :cond_8
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 222
    move-result-object v0

    .line 223
    if-eqz v0, :cond_9

    .line 225
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 232
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 239
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 246
    return-void

    .line 247
    :cond_9
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 254
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 261
    return-void

    .line 262
    :cond_a
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 265
    move-result-object v0

    .line 266
    if-eqz v0, :cond_b

    .line 268
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 275
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 282
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getThrowableInformation()Lorg/apache/log4j/spi/ThrowableInformation;

    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {p1}, Lorg/apache/log4j/spi/ThrowableInformation;->getThrowable()Ljava/lang/Throwable;

    .line 289
    return-void

    .line 290
    :cond_b
    invoke-virtual {p0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;->getTagLayout()Lorg/apache/log4j/Layout;

    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 297
    invoke-virtual {p0}, Lorg/apache/log4j/AppenderSkeleton;->getLayout()Lorg/apache/log4j/Layout;

    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Layout;->format(Lorg/apache/log4j/spi/LoggingEvent;)Ljava/lang/String;

    .line 304
    return-void
.end method

.method public close()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public getTagLayout()Lorg/apache/log4j/Layout;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lde/mindpipe/android/logging/log4j/LogCatAppender;->tagLayout:Lorg/apache/log4j/Layout;

    .line 3
    return-object v0
.end method

.method public requiresLayout()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public setTagLayout(Lorg/apache/log4j/Layout;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lde/mindpipe/android/logging/log4j/LogCatAppender;->tagLayout:Lorg/apache/log4j/Layout;

    .line 3
    return-void
.end method
