.class public final Lokio/u0$a;
.super Ljava/lang/Object;
.source "Pipe.kt"

# interfaces
.implements Lokio/a1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokio/u0;-><init>(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Pipe.kt\nokio/Pipe\n+ 4 Timeout.kt\nokio/Timeout\n*L\n1#1,262:1\n1#2:263\n222#3:264\n223#3:291\n222#3:292\n223#3:319\n222#3:320\n223#3:347\n302#4,26:265\n302#4,26:293\n302#4,26:321\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n*L\n87#1:264\n87#1:291\n106#1:292\n106#1:319\n124#1:320\n124#1:347\n87#1:265,26\n106#1:293,26\n124#1:321,26\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "okio/u0$a",
        "Lokio/a1;",
        "Lokio/l;",
        "source",
        "",
        "byteCount",
        "",
        "m3",
        "(Lokio/l;J)V",
        "flush",
        "()V",
        "close",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "a",
        "Lokio/f1;",
        "timeout",
        "okio"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Pipe.kt\nokio/Pipe\n+ 4 Timeout.kt\nokio/Timeout\n*L\n1#1,262:1\n1#2:263\n222#3:264\n223#3:291\n222#3:292\n223#3:319\n222#3:320\n223#3:347\n302#4,26:265\n302#4,26:293\n302#4,26:321\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe$sink$1\n*L\n87#1:264\n87#1:291\n106#1:292\n106#1:319\n124#1:320\n124#1:347\n87#1:265,26\n106#1:293,26\n124#1:321,26\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokio/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic b:Lokio/u0;


# direct methods
.method constructor <init>(Lokio/u0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Lokio/f1;

    .line 8
    invoke-direct {p1}, Lokio/f1;-><init>()V

    .line 11
    iput-object p1, p0, Lokio/u0$a;->a:Lokio/f1;

    .line 13
    return-void
.end method


# virtual methods
.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/u0$a;->a:Lokio/f1;

    .line 3
    return-object v0
.end method

.method public close()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 3
    invoke-virtual {v0}, Lokio/u0;->j()Ljava/util/concurrent/locks/ReentrantLock;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 9
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 12
    :try_start_0
    invoke-virtual {v1}, Lokio/u0;->l()Z

    .line 15
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_1
    invoke-virtual {v1}, Lokio/u0;->i()Lokio/a1;

    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v1}, Lokio/u0;->m()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_3

    .line 35
    invoke-virtual {v1}, Lokio/u0;->f()Lokio/l;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 42
    move-result-wide v2

    .line 43
    const-wide/16 v4, 0x0

    .line 45
    cmp-long v2, v2, v4

    .line 47
    if-gtz v2, :cond_2

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    new-instance v1, Ljava/io/IOException;

    .line 52
    const-string v2, "source is closed"

    .line 54
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 57
    throw v1

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    goto/16 :goto_2

    .line 61
    :cond_3
    :goto_0
    const/4 v2, 0x1

    .line 62
    invoke-virtual {v1, v2}, Lokio/u0;->p(Z)V

    .line 65
    invoke-virtual {v1}, Lokio/u0;->h()Ljava/util/concurrent/locks/Condition;

    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v1}, Ljava/util/concurrent/locks/Condition;->signalAll()V

    .line 72
    const/4 v2, 0x0

    .line 73
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 78
    if-eqz v2, :cond_9

    .line 80
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 82
    invoke-interface {v2}, Lokio/a1;->I()Lokio/f1;

    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0}, Lokio/u0;->r()Lokio/a1;

    .line 89
    move-result-object v0

    .line 90
    invoke-interface {v0}, Lokio/a1;->I()Lokio/f1;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 97
    move-result-wide v3

    .line 98
    sget-object v5, Lokio/f1;->e:Lokio/f1$b;

    .line 100
    invoke-virtual {v0}, Lokio/f1;->l()J

    .line 103
    move-result-wide v6

    .line 104
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 107
    move-result-wide v8

    .line 108
    invoke-virtual {v5, v6, v7, v8, v9}, Lokio/f1$b;->a(JJ)J

    .line 111
    move-result-wide v5

    .line 112
    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 114
    invoke-virtual {v1, v5, v6, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 117
    invoke-virtual {v1}, Lokio/f1;->h()Z

    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_6

    .line 123
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 126
    move-result-wide v5

    .line 127
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_4

    .line 133
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 136
    move-result-wide v8

    .line 137
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 140
    move-result-wide v10

    .line 141
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 144
    move-result-wide v8

    .line 145
    invoke-virtual {v1, v8, v9}, Lokio/f1;->g(J)Lokio/f1;

    .line 148
    :cond_4
    :try_start_2
    invoke-interface {v2}, Lokio/a1;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 151
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 154
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_9

    .line 160
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 163
    return-void

    .line 164
    :catchall_1
    move-exception v2

    .line 165
    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 167
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 170
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_5

    .line 176
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 179
    :cond_5
    throw v2

    .line 180
    :cond_6
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_7

    .line 186
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 189
    move-result-wide v5

    .line 190
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 193
    :cond_7
    :try_start_3
    invoke-interface {v2}, Lokio/a1;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 196
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 199
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_9

    .line 205
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 208
    return-void

    .line 209
    :catchall_2
    move-exception v2

    .line 210
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 212
    invoke-virtual {v1, v3, v4, v5}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 215
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_8

    .line 221
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 224
    :cond_8
    throw v2

    .line 225
    :cond_9
    return-void

    .line 226
    :goto_2
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 229
    throw v1
.end method

.method public flush()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 3
    invoke-virtual {v0}, Lokio/u0;->j()Ljava/util/concurrent/locks/ReentrantLock;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 9
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 12
    :try_start_0
    invoke-virtual {v1}, Lokio/u0;->l()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_a

    .line 18
    invoke-virtual {v1}, Lokio/u0;->g()Z

    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_9

    .line 24
    invoke-virtual {v1}, Lokio/u0;->i()Lokio/a1;

    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {v1}, Lokio/u0;->m()Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 37
    invoke-virtual {v1}, Lokio/u0;->f()Lokio/l;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 44
    move-result-wide v1

    .line 45
    const-wide/16 v3, 0x0

    .line 47
    cmp-long v1, v1, v3

    .line 49
    if-gtz v1, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance v1, Ljava/io/IOException;

    .line 54
    const-string v2, "source is closed"

    .line 56
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 59
    throw v1

    .line 60
    :catchall_0
    move-exception v1

    .line 61
    goto/16 :goto_2

    .line 63
    :cond_2
    :goto_0
    const/4 v2, 0x0

    .line 64
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 69
    if-eqz v2, :cond_8

    .line 71
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 73
    invoke-interface {v2}, Lokio/a1;->I()Lokio/f1;

    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0}, Lokio/u0;->r()Lokio/a1;

    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Lokio/a1;->I()Lokio/f1;

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 88
    move-result-wide v3

    .line 89
    sget-object v5, Lokio/f1;->e:Lokio/f1$b;

    .line 91
    invoke-virtual {v0}, Lokio/f1;->l()J

    .line 94
    move-result-wide v6

    .line 95
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 98
    move-result-wide v8

    .line 99
    invoke-virtual {v5, v6, v7, v8, v9}, Lokio/f1$b;->a(JJ)J

    .line 102
    move-result-wide v5

    .line 103
    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 105
    invoke-virtual {v1, v5, v6, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 108
    invoke-virtual {v1}, Lokio/f1;->h()Z

    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_5

    .line 114
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 117
    move-result-wide v5

    .line 118
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_3

    .line 124
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 127
    move-result-wide v8

    .line 128
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 131
    move-result-wide v10

    .line 132
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 135
    move-result-wide v8

    .line 136
    invoke-virtual {v1, v8, v9}, Lokio/f1;->g(J)Lokio/f1;

    .line 139
    :cond_3
    :try_start_1
    invoke-interface {v2}, Lokio/a1;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 142
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 145
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_8

    .line 151
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 154
    return-void

    .line 155
    :catchall_1
    move-exception v2

    .line 156
    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 158
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 161
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_4

    .line 167
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 170
    :cond_4
    throw v2

    .line 171
    :cond_5
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 177
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 180
    move-result-wide v5

    .line 181
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 184
    :cond_6
    :try_start_2
    invoke-interface {v2}, Lokio/a1;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 187
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 190
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_8

    .line 196
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 199
    return-void

    .line 200
    :catchall_2
    move-exception v2

    .line 201
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 203
    invoke-virtual {v1, v3, v4, v5}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 206
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_7

    .line 212
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 215
    :cond_7
    throw v2

    .line 216
    :cond_8
    return-void

    .line 217
    :cond_9
    :try_start_3
    new-instance v1, Ljava/io/IOException;

    .line 219
    const-string v2, "canceled"

    .line 221
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 224
    throw v1

    .line 225
    :cond_a
    const-string v1, "closed"

    .line 227
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 229
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 232
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 233
    :goto_2
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 236
    throw v1
.end method

.method public m3(Lokio/l;J)V
    .locals 12
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 8
    invoke-virtual {v0}, Lokio/u0;->j()Ljava/util/concurrent/locks/ReentrantLock;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 17
    :try_start_0
    invoke-virtual {v1}, Lokio/u0;->l()Z

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_c

    .line 23
    invoke-virtual {v1}, Lokio/u0;->g()Z

    .line 26
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    const-string v3, "canceled"

    .line 29
    if-nez v2, :cond_b

    .line 31
    :goto_0
    const-wide/16 v4, 0x0

    .line 33
    cmp-long v2, p2, v4

    .line 35
    if-lez v2, :cond_4

    .line 37
    :try_start_1
    invoke-virtual {v1}, Lokio/u0;->i()Lokio/a1;

    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v1}, Lokio/u0;->m()Z

    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_3

    .line 50
    invoke-virtual {v1}, Lokio/u0;->k()J

    .line 53
    move-result-wide v6

    .line 54
    invoke-virtual {v1}, Lokio/u0;->f()Lokio/l;

    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 61
    move-result-wide v8

    .line 62
    sub-long/2addr v6, v8

    .line 63
    cmp-long v2, v6, v4

    .line 65
    if-nez v2, :cond_2

    .line 67
    iget-object v2, p0, Lokio/u0$a;->a:Lokio/f1;

    .line 69
    invoke-virtual {v1}, Lokio/u0;->h()Ljava/util/concurrent/locks/Condition;

    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v2, v4}, Lokio/f1;->a(Ljava/util/concurrent/locks/Condition;)V

    .line 76
    invoke-virtual {v1}, Lokio/u0;->g()Z

    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 85
    invoke-direct {p1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p1

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    goto/16 :goto_2

    .line 92
    :cond_2
    invoke-static {v6, v7, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 95
    move-result-wide v4

    .line 96
    invoke-virtual {v1}, Lokio/u0;->f()Lokio/l;

    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2, p1, v4, v5}, Lokio/l;->m3(Lokio/l;J)V

    .line 103
    sub-long/2addr p2, v4

    .line 104
    invoke-virtual {v1}, Lokio/u0;->h()Ljava/util/concurrent/locks/Condition;

    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v2}, Ljava/util/concurrent/locks/Condition;->signalAll()V

    .line 111
    goto :goto_0

    .line 112
    :cond_3
    new-instance p1, Ljava/io/IOException;

    .line 114
    const-string p2, "source is closed"

    .line 116
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 119
    throw p1

    .line 120
    :cond_4
    const/4 v2, 0x0

    .line 121
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 126
    if-eqz v2, :cond_a

    .line 128
    iget-object v0, p0, Lokio/u0$a;->b:Lokio/u0;

    .line 130
    invoke-interface {v2}, Lokio/a1;->I()Lokio/f1;

    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0}, Lokio/u0;->r()Lokio/a1;

    .line 137
    move-result-object v0

    .line 138
    invoke-interface {v0}, Lokio/a1;->I()Lokio/f1;

    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 145
    move-result-wide v3

    .line 146
    sget-object v5, Lokio/f1;->e:Lokio/f1$b;

    .line 148
    invoke-virtual {v0}, Lokio/f1;->l()J

    .line 151
    move-result-wide v6

    .line 152
    invoke-virtual {v1}, Lokio/f1;->l()J

    .line 155
    move-result-wide v8

    .line 156
    invoke-virtual {v5, v6, v7, v8, v9}, Lokio/f1$b;->a(JJ)J

    .line 159
    move-result-wide v5

    .line 160
    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 162
    invoke-virtual {v1, v5, v6, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 165
    invoke-virtual {v1}, Lokio/f1;->h()Z

    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_7

    .line 171
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 174
    move-result-wide v5

    .line 175
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 178
    move-result v8

    .line 179
    if-eqz v8, :cond_5

    .line 181
    invoke-virtual {v1}, Lokio/f1;->f()J

    .line 184
    move-result-wide v8

    .line 185
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 188
    move-result-wide v10

    .line 189
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 192
    move-result-wide v8

    .line 193
    invoke-virtual {v1, v8, v9}, Lokio/f1;->g(J)Lokio/f1;

    .line 196
    :cond_5
    :try_start_2
    invoke-interface {v2, p1, p2, p3}, Lokio/a1;->m3(Lokio/l;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 199
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 202
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_a

    .line 208
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 211
    return-void

    .line 212
    :catchall_1
    move-exception p1

    .line 213
    sget-object p2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 215
    invoke-virtual {v1, v3, v4, p2}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 218
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 221
    move-result p2

    .line 222
    if-eqz p2, :cond_6

    .line 224
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 227
    :cond_6
    throw p1

    .line 228
    :cond_7
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 231
    move-result v5

    .line 232
    if-eqz v5, :cond_8

    .line 234
    invoke-virtual {v0}, Lokio/f1;->f()J

    .line 237
    move-result-wide v5

    .line 238
    invoke-virtual {v1, v5, v6}, Lokio/f1;->g(J)Lokio/f1;

    .line 241
    :cond_8
    :try_start_3
    invoke-interface {v2, p1, p2, p3}, Lokio/a1;->m3(Lokio/l;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 244
    invoke-virtual {v1, v3, v4, v7}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 247
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 250
    move-result p1

    .line 251
    if-eqz p1, :cond_a

    .line 253
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 256
    return-void

    .line 257
    :catchall_2
    move-exception p1

    .line 258
    sget-object p2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 260
    invoke-virtual {v1, v3, v4, p2}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 263
    invoke-virtual {v0}, Lokio/f1;->h()Z

    .line 266
    move-result p2

    .line 267
    if-eqz p2, :cond_9

    .line 269
    invoke-virtual {v1}, Lokio/f1;->c()Lokio/f1;

    .line 272
    :cond_9
    throw p1

    .line 273
    :cond_a
    return-void

    .line 274
    :cond_b
    :try_start_4
    new-instance p1, Ljava/io/IOException;

    .line 276
    invoke-direct {p1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 279
    throw p1

    .line 280
    :cond_c
    const-string p1, "closed"

    .line 282
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 284
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 287
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 288
    :goto_2
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 291
    throw p1
.end method
