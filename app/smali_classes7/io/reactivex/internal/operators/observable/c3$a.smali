.class final Lio/reactivex/internal/operators/observable/c3$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableSequenceEqual.java"

# interfaces
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/c3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final j:J = -0x55bcb3aaa8a061f8L


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final b:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field final c:Lio/reactivex/internal/disposables/a;

.field final d:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final e:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final f:[Lio/reactivex/internal/operators/observable/c3$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/observable/c3$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile g:Z

.field h:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field i:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lio/reactivex/i0;ILio/reactivex/g0;Lio/reactivex/g0;Lqb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;I",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/d<",
            "-TT;-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/c3$a;->d:Lio/reactivex/g0;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/observable/c3$a;->e:Lio/reactivex/g0;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/c3$a;->b:Lqb/d;

    .line 12
    const/4 p1, 0x2

    .line 13
    new-array p3, p1, [Lio/reactivex/internal/operators/observable/c3$b;

    .line 15
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/c3$a;->f:[Lio/reactivex/internal/operators/observable/c3$b;

    .line 17
    new-instance p4, Lio/reactivex/internal/operators/observable/c3$b;

    .line 19
    const/4 p5, 0x0

    .line 20
    invoke-direct {p4, p0, p5, p2}, Lio/reactivex/internal/operators/observable/c3$b;-><init>(Lio/reactivex/internal/operators/observable/c3$a;II)V

    .line 23
    aput-object p4, p3, p5

    .line 25
    new-instance p4, Lio/reactivex/internal/operators/observable/c3$b;

    .line 27
    const/4 p5, 0x1

    .line 28
    invoke-direct {p4, p0, p5, p2}, Lio/reactivex/internal/operators/observable/c3$b;-><init>(Lio/reactivex/internal/operators/observable/c3$a;II)V

    .line 31
    aput-object p4, p3, p5

    .line 33
    new-instance p2, Lio/reactivex/internal/disposables/a;

    .line 35
    invoke-direct {p2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    .line 38
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/c3$a;->c:Lio/reactivex/internal/disposables/a;

    .line 40
    return-void
.end method


# virtual methods
.method a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/queue/c<",
            "TT;>;",
            "Lio/reactivex/internal/queue/c<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->g:Z

    .line 4
    invoke-virtual {p1}, Lio/reactivex/internal/queue/c;->clear()V

    .line 7
    invoke-virtual {p2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 10
    return-void
.end method

.method b()V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_3

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->f:[Lio/reactivex/internal/operators/observable/c3$b;

    .line 11
    const/4 v1, 0x0

    .line 12
    aget-object v2, v0, v1

    .line 14
    iget-object v3, v2, Lio/reactivex/internal/operators/observable/c3$b;->b:Lio/reactivex/internal/queue/c;

    .line 16
    const/4 v4, 0x1

    .line 17
    aget-object v0, v0, v4

    .line 19
    iget-object v5, v0, Lio/reactivex/internal/operators/observable/c3$b;->b:Lio/reactivex/internal/queue/c;

    .line 21
    move v6, v4

    .line 22
    :cond_1
    iget-boolean v7, p0, Lio/reactivex/internal/operators/observable/c3$a;->g:Z

    .line 24
    if-eqz v7, :cond_2

    .line 26
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 29
    invoke-virtual {v5}, Lio/reactivex/internal/queue/c;->clear()V

    .line 32
    return-void

    .line 33
    :cond_2
    iget-boolean v7, v2, Lio/reactivex/internal/operators/observable/c3$b;->d:Z

    .line 35
    if-eqz v7, :cond_3

    .line 37
    iget-object v8, v2, Lio/reactivex/internal/operators/observable/c3$b;->e:Ljava/lang/Throwable;

    .line 39
    if-eqz v8, :cond_3

    .line 41
    invoke-virtual {p0, v3, v5}, Lio/reactivex/internal/operators/observable/c3$a;->a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V

    .line 44
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 46
    invoke-interface {v0, v8}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 49
    return-void

    .line 50
    :cond_3
    iget-boolean v8, v0, Lio/reactivex/internal/operators/observable/c3$b;->d:Z

    .line 52
    if-eqz v8, :cond_4

    .line 54
    iget-object v9, v0, Lio/reactivex/internal/operators/observable/c3$b;->e:Ljava/lang/Throwable;

    .line 56
    if-eqz v9, :cond_4

    .line 58
    invoke-virtual {p0, v3, v5}, Lio/reactivex/internal/operators/observable/c3$a;->a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V

    .line 61
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 63
    invoke-interface {v0, v9}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 66
    return-void

    .line 67
    :cond_4
    iget-object v9, p0, Lio/reactivex/internal/operators/observable/c3$a;->h:Ljava/lang/Object;

    .line 69
    if-nez v9, :cond_5

    .line 71
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 74
    move-result-object v9

    .line 75
    iput-object v9, p0, Lio/reactivex/internal/operators/observable/c3$a;->h:Ljava/lang/Object;

    .line 77
    :cond_5
    iget-object v9, p0, Lio/reactivex/internal/operators/observable/c3$a;->h:Ljava/lang/Object;

    .line 79
    if-nez v9, :cond_6

    .line 81
    move v9, v4

    .line 82
    goto :goto_0

    .line 83
    :cond_6
    move v9, v1

    .line 84
    :goto_0
    iget-object v10, p0, Lio/reactivex/internal/operators/observable/c3$a;->i:Ljava/lang/Object;

    .line 86
    if-nez v10, :cond_7

    .line 88
    invoke-virtual {v5}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 91
    move-result-object v10

    .line 92
    iput-object v10, p0, Lio/reactivex/internal/operators/observable/c3$a;->i:Ljava/lang/Object;

    .line 94
    :cond_7
    iget-object v10, p0, Lio/reactivex/internal/operators/observable/c3$a;->i:Ljava/lang/Object;

    .line 96
    if-nez v10, :cond_8

    .line 98
    move v11, v4

    .line 99
    goto :goto_1

    .line 100
    :cond_8
    move v11, v1

    .line 101
    :goto_1
    if-eqz v7, :cond_9

    .line 103
    if-eqz v8, :cond_9

    .line 105
    if-eqz v9, :cond_9

    .line 107
    if-eqz v11, :cond_9

    .line 109
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 111
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 113
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 116
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 118
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 121
    return-void

    .line 122
    :cond_9
    if-eqz v7, :cond_a

    .line 124
    if-eqz v8, :cond_a

    .line 126
    if-eq v9, v11, :cond_a

    .line 128
    invoke-virtual {p0, v3, v5}, Lio/reactivex/internal/operators/observable/c3$a;->a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V

    .line 131
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 133
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 135
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 138
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 140
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 143
    return-void

    .line 144
    :cond_a
    if-nez v9, :cond_c

    .line 146
    if-nez v11, :cond_c

    .line 148
    :try_start_0
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/c3$a;->b:Lqb/d;

    .line 150
    iget-object v8, p0, Lio/reactivex/internal/operators/observable/c3$a;->h:Ljava/lang/Object;

    .line 152
    invoke-interface {v7, v8, v10}, Lqb/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    if-nez v7, :cond_b

    .line 158
    invoke-virtual {p0, v3, v5}, Lio/reactivex/internal/operators/observable/c3$a;->a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V

    .line 161
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 163
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 165
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 168
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 170
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 173
    return-void

    .line 174
    :cond_b
    const/4 v7, 0x0

    .line 175
    iput-object v7, p0, Lio/reactivex/internal/operators/observable/c3$a;->h:Ljava/lang/Object;

    .line 177
    iput-object v7, p0, Lio/reactivex/internal/operators/observable/c3$a;->i:Ljava/lang/Object;

    .line 179
    goto :goto_2

    .line 180
    :catchall_0
    move-exception v0

    .line 181
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 184
    invoke-virtual {p0, v3, v5}, Lio/reactivex/internal/operators/observable/c3$a;->a(Lio/reactivex/internal/queue/c;Lio/reactivex/internal/queue/c;)V

    .line 187
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/c3$a;->a:Lio/reactivex/i0;

    .line 189
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 192
    return-void

    .line 193
    :cond_c
    :goto_2
    if-nez v9, :cond_d

    .line 195
    if-eqz v11, :cond_1

    .line 197
    :cond_d
    neg-int v6, v6

    .line 198
    invoke-virtual {p0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 201
    move-result v6

    .line 202
    if-nez v6, :cond_1

    .line 204
    :goto_3
    return-void
.end method

.method c(Lio/reactivex/disposables/c;I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->c:Lio/reactivex/internal/disposables/a;

    .line 3
    invoke-virtual {v0, p2, p1}, Lio/reactivex/internal/disposables/a;->b(ILio/reactivex/disposables/c;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->f:[Lio/reactivex/internal/operators/observable/c3$b;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/c3$a;->d:Lio/reactivex/g0;

    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v2, v0, v2

    .line 8
    invoke-interface {v1, v2}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/c3$a;->e:Lio/reactivex/g0;

    .line 13
    const/4 v2, 0x1

    .line 14
    aget-object v0, v0, v2

    .line 16
    invoke-interface {v1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 19
    return-void
.end method

.method public dispose()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->g:Z

    .line 8
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/c3$a;->c:Lio/reactivex/internal/disposables/a;

    .line 10
    invoke-virtual {v1}, Lio/reactivex/internal/disposables/a;->dispose()V

    .line 13
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 19
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/c3$a;->f:[Lio/reactivex/internal/operators/observable/c3$b;

    .line 21
    const/4 v2, 0x0

    .line 22
    aget-object v2, v1, v2

    .line 24
    iget-object v2, v2, Lio/reactivex/internal/operators/observable/c3$b;->b:Lio/reactivex/internal/queue/c;

    .line 26
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 29
    aget-object v0, v1, v0

    .line 31
    iget-object v0, v0, Lio/reactivex/internal/operators/observable/c3$b;->b:Lio/reactivex/internal/queue/c;

    .line 33
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 36
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/c3$a;->g:Z

    .line 3
    return v0
.end method
