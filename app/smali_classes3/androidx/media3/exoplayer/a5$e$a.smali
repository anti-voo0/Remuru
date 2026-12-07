.class final Landroidx/media3/exoplayer/a5$e$a;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/a5$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/a5$e$a$a;
    }
.end annotation


# static fields
.field private static final g:I = 0x64


# instance fields
.field private final a:Landroidx/media3/exoplayer/a5$e$a$a;

.field private b:Landroidx/media3/exoplayer/source/s0;

.field private c:Landroidx/media3/exoplayer/source/r0;

.field private d:Landroidx/media3/common/o4;

.field private e:Z

.field final synthetic f:Landroidx/media3/exoplayer/a5$e;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/a5$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroidx/media3/exoplayer/a5$e$a$a;

    .line 8
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/a5$e$a$a;-><init>(Landroidx/media3/exoplayer/a5$e$a;)V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 13
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/a5$e$a;)Landroidx/media3/common/o4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e$a;->d:Landroidx/media3/common/o4;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/a5$e$a;Landroidx/media3/common/o4;)Landroidx/media3/common/o4;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->d:Landroidx/media3/common/o4;

    .line 3
    return-object p1
.end method

.method static synthetic c(Landroidx/media3/exoplayer/a5$e$a;)Landroidx/media3/exoplayer/source/r0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/a5$e$a;Landroidx/media3/exoplayer/source/r0;)Landroidx/media3/exoplayer/source/r0;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 3
    return-object p1
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a5$e$a;->e:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    :try_start_0
    iget v0, p1, Landroid/os/Message;->what:I
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x2

    .line 11
    if-eq v0, v1, :cond_7

    .line 13
    if-eq v0, v3, :cond_5

    .line 15
    const/4 p1, 0x3

    .line 16
    if-eq v0, p1, :cond_4

    .line 18
    const/4 p1, 0x4

    .line 19
    if-eq v0, p1, :cond_1

    .line 21
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_1
    :try_start_1
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 25
    if-eqz p1, :cond_2

    .line 27
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->b:Landroidx/media3/exoplayer/source/s0;

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 34
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->b:Landroidx/media3/exoplayer/source/s0;

    .line 42
    if-eqz p1, :cond_3

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 46
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/s0;->s(Landroidx/media3/exoplayer/source/s0$c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    :cond_3
    :try_start_2
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 51
    invoke-static {p1}, Landroidx/media3/exoplayer/a5$e;->b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;

    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1, v2}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 58
    invoke-static {}, Landroidx/media3/exoplayer/a5$e;->d()Landroidx/media3/exoplayer/a5$f;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5$f;->c()V

    .line 65
    iput-boolean v1, p0, Landroidx/media3/exoplayer/a5$e$a;->e:Z

    .line 67
    return v1

    .line 68
    :catch_0
    move-exception p1

    .line 69
    goto/16 :goto_5

    .line 71
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 73
    invoke-static {v0}, Landroidx/media3/exoplayer/a5$e;->b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 80
    invoke-static {}, Landroidx/media3/exoplayer/a5$e;->d()Landroidx/media3/exoplayer/a5$f;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a5$f;->c()V

    .line 87
    iput-boolean v1, p0, Landroidx/media3/exoplayer/a5$e$a;->e:Z

    .line 89
    throw p1

    .line 90
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    new-instance v0, Landroidx/media3/exoplayer/w3$b;

    .line 97
    invoke-direct {v0}, Landroidx/media3/exoplayer/w3$b;-><init>()V

    .line 100
    const-wide/16 v2, 0x0

    .line 102
    invoke-virtual {v0, v2, v3}, Landroidx/media3/exoplayer/w3$b;->f(J)Landroidx/media3/exoplayer/w3$b;

    .line 105
    invoke-virtual {v0}, Landroidx/media3/exoplayer/w3$b;->d()Landroidx/media3/exoplayer/w3;

    .line 108
    move-result-object v0

    .line 109
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 112
    return v1

    .line 113
    :cond_5
    :try_start_3
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->c:Landroidx/media3/exoplayer/source/r0;

    .line 115
    if-nez p1, :cond_6

    .line 117
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->b:Landroidx/media3/exoplayer/source/s0;

    .line 119
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->v()V

    .line 125
    goto :goto_2

    .line 126
    :catch_1
    move-exception p1

    .line 127
    goto :goto_3

    .line 128
    :cond_6
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->u()V

    .line 131
    :goto_2
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 133
    invoke-static {p1}, Landroidx/media3/exoplayer/a5$e;->b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;

    .line 136
    move-result-object p1

    .line 137
    const/16 v0, 0x64

    .line 139
    invoke-interface {p1, v3, v0}, Landroidx/media3/common/util/x;->a(II)Z
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0

    .line 142
    goto :goto_4

    .line 143
    :goto_3
    :try_start_4
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 145
    invoke-static {v0}, Landroidx/media3/exoplayer/a5$e;->c(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/a5$e$b;

    .line 148
    move-result-object v0

    .line 149
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/a5$e$b;->onFailure(Ljava/lang/Exception;)V

    .line 152
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 154
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5$e;->g()V

    .line 157
    :goto_4
    return v1

    .line 158
    :cond_7
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 160
    check-cast p1, Landroidx/media3/common/z0;

    .line 162
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 164
    invoke-static {v0}, Landroidx/media3/exoplayer/a5$e;->a(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/source/s0$a;

    .line 167
    move-result-object v0

    .line 168
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 171
    move-result-object p1

    .line 172
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->b:Landroidx/media3/exoplayer/source/s0;

    .line 174
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 176
    sget-object v4, Landroidx/media3/exoplayer/analytics/j4;->c:Landroidx/media3/exoplayer/analytics/j4;

    .line 178
    invoke-interface {p1, v0, v2, v4}, Landroidx/media3/exoplayer/source/s0;->I(Landroidx/media3/exoplayer/source/s0$c;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 181
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 183
    invoke-static {p1}, Landroidx/media3/exoplayer/a5$e;->b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;

    .line 186
    move-result-object p1

    .line 187
    invoke-interface {p1, v3}, Landroidx/media3/common/util/x;->n(I)Z
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    .line 190
    return v1

    .line 191
    :goto_5
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 193
    invoke-static {v0}, Landroidx/media3/exoplayer/a5$e;->c(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/a5$e$b;

    .line 196
    move-result-object v0

    .line 197
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/a5$e$b;->onFailure(Ljava/lang/Exception;)V

    .line 200
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 202
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5$e;->g()V

    .line 205
    return v1
.end method
