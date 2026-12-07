.class public Lcom/qiniu/android/utils/t;
.super Ljava/lang/Object;
.source "SingleFlight.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/utils/t$d;,
        Lcom/qiniu/android/utils/t$e;,
        Lcom/qiniu/android/utils/t$c;,
        Lcom/qiniu/android/utils/t$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/utils/t$d<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/qiniu/android/utils/t;->a:Ljava/util/Map;

    .line 11
    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/utils/t;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/utils/t;->a:Ljava/util/Map;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;Lcom/qiniu/android/utils/t$b;Lcom/qiniu/android/utils/t$c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/utils/t$b<",
            "TT;>;",
            "Lcom/qiniu/android/utils/t$c<",
            "TT;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto/16 :goto_5

    .line 5
    :cond_0
    monitor-enter p0

    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_1

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/qiniu/android/utils/t;->a:Ljava/util/Map;

    .line 11
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/qiniu/android/utils/t$d;

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto/16 :goto_8

    .line 21
    :cond_1
    move-object v1, v0

    .line 22
    :goto_0
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-nez v1, :cond_3

    .line 26
    new-instance v1, Lcom/qiniu/android/utils/t$d;

    .line 28
    invoke-direct {v1, v0}, Lcom/qiniu/android/utils/t$d;-><init>(Lcom/qiniu/android/utils/u;)V

    .line 31
    if-eqz p1, :cond_2

    .line 33
    iget-object v4, p0, Lcom/qiniu/android/utils/t;->a:Ljava/util/Map;

    .line 35
    invoke-interface {v4, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    :cond_2
    move v4, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    move v4, v2

    .line 41
    :goto_1
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    :try_start_1
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->b(Lcom/qiniu/android/utils/t$d;)Z

    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_4

    .line 48
    new-instance v6, Lcom/qiniu/android/utils/t$e;

    .line 50
    invoke-direct {v6, v0}, Lcom/qiniu/android/utils/t$e;-><init>(Lcom/qiniu/android/utils/u;)V

    .line 53
    invoke-static {v6, p3}, Lcom/qiniu/android/utils/t$e;->b(Lcom/qiniu/android/utils/t$e;Lcom/qiniu/android/utils/t$c;)V

    .line 56
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->c(Lcom/qiniu/android/utils/t$d;)Ljava/util/List;

    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    goto :goto_2

    .line 64
    :catchall_1
    move-exception p1

    .line 65
    goto/16 :goto_7

    .line 67
    :cond_4
    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 68
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    if-eqz v5, :cond_6

    .line 71
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->a(Lcom/qiniu/android/utils/t$d;)Ljava/lang/Exception;

    .line 74
    move-result-object p1

    .line 75
    if-nez p1, :cond_5

    .line 77
    if-eqz p3, :cond_c

    .line 79
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->d(Lcom/qiniu/android/utils/t$d;)Ljava/lang/Object;

    .line 82
    move-result-object p1

    .line 83
    invoke-interface {p3, p1}, Lcom/qiniu/android/utils/t$c;->h(Ljava/lang/Object;)V

    .line 86
    return-void

    .line 87
    :cond_5
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->a(Lcom/qiniu/android/utils/t$d;)Ljava/lang/Exception;

    .line 90
    move-result-object p1

    .line 91
    throw p1

    .line 92
    :cond_6
    if-nez v4, :cond_7

    .line 94
    goto :goto_5

    .line 95
    :cond_7
    :try_start_3
    new-instance p3, Lcom/qiniu/android/utils/t$a;

    .line 97
    invoke-direct {p3, p0, v1, p1}, Lcom/qiniu/android/utils/t$a;-><init>(Lcom/qiniu/android/utils/t;Lcom/qiniu/android/utils/t$d;Ljava/lang/String;)V

    .line 100
    invoke-interface {p2, p3}, Lcom/qiniu/android/utils/t$b;->a(Lcom/qiniu/android/utils/t$c;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 103
    return-void

    .line 104
    :catch_0
    move-exception p2

    .line 105
    monitor-enter v1

    .line 106
    :try_start_4
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->b(Lcom/qiniu/android/utils/t$d;)Z

    .line 109
    move-result p3

    .line 110
    if-eqz p3, :cond_8

    .line 112
    monitor-exit v1

    .line 113
    goto :goto_5

    .line 114
    :catchall_2
    move-exception p1

    .line 115
    goto :goto_6

    .line 116
    :cond_8
    invoke-static {v1, v3}, Lcom/qiniu/android/utils/t$d;->f(Lcom/qiniu/android/utils/t$d;Z)V

    .line 119
    invoke-static {v1, p2}, Lcom/qiniu/android/utils/t$d;->e(Lcom/qiniu/android/utils/t$d;Ljava/lang/Exception;)V

    .line 122
    new-instance p2, Ljava/util/ArrayList;

    .line 124
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->c(Lcom/qiniu/android/utils/t$d;)Ljava/util/List;

    .line 127
    move-result-object p3

    .line 128
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 131
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 132
    if-eqz p1, :cond_9

    .line 134
    monitor-enter p0

    .line 135
    :try_start_5
    iget-object p3, p0, Lcom/qiniu/android/utils/t;->a:Ljava/util/Map;

    .line 137
    invoke-interface {p3, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    monitor-exit p0

    .line 141
    goto :goto_3

    .line 142
    :catchall_3
    move-exception p1

    .line 143
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 144
    throw p1

    .line 145
    :cond_9
    :goto_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 148
    move-result p1

    .line 149
    :cond_a
    :goto_4
    if-ge v2, p1, :cond_c

    .line 151
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 154
    move-result-object p3

    .line 155
    add-int/lit8 v2, v2, 0x1

    .line 157
    check-cast p3, Lcom/qiniu/android/utils/t$e;

    .line 159
    if-eqz p3, :cond_a

    .line 161
    invoke-static {p3}, Lcom/qiniu/android/utils/t$e;->a(Lcom/qiniu/android/utils/t$e;)Lcom/qiniu/android/utils/t$c;

    .line 164
    move-result-object p3

    .line 165
    if-nez p3, :cond_b

    .line 167
    goto :goto_4

    .line 168
    :cond_b
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->a(Lcom/qiniu/android/utils/t$d;)Ljava/lang/Exception;

    .line 171
    move-result-object p1

    .line 172
    throw p1

    .line 173
    :cond_c
    :goto_5
    return-void

    .line 174
    :goto_6
    :try_start_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 175
    throw p1

    .line 176
    :goto_7
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 177
    :try_start_8
    throw p1

    .line 178
    :goto_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 179
    throw p1
.end method
