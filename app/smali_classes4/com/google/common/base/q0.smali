.class public final Lcom/google/common/base/q0;
.super Ljava/lang/Object;
.source "Stopwatch.java"


# annotations
.annotation build Lcom/google/common/annotations/b;
    emulated = true
.end annotation

.annotation runtime Lcom/google/common/base/k;
.end annotation


# instance fields
.field private final a:Lcom/google/common/base/w0;

.field private b:Z

.field private c:J

.field private d:J


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lcom/google/common/base/w0;->b()Lcom/google/common/base/w0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/common/base/q0;->a:Lcom/google/common/base/w0;

    return-void
.end method

.method constructor <init>(Lcom/google/common/base/w0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ticker"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "ticker"

    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/common/base/q0;->a:Lcom/google/common/base/w0;

    return-void
.end method

.method private static a(Ljava/util/concurrent/TimeUnit;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "unit"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/base/q0$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    new-instance p0, Ljava/lang/AssertionError;

    .line 14
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 17
    throw p0

    .line 18
    :pswitch_0
    const-string p0, "d"

    .line 20
    return-object p0

    .line 21
    :pswitch_1
    const-string p0, "h"

    .line 23
    return-object p0

    .line 24
    :pswitch_2
    const-string p0, "min"

    .line 26
    return-object p0

    .line 27
    :pswitch_3
    const-string p0, "s"

    .line 29
    return-object p0

    .line 30
    :pswitch_4
    const-string p0, "ms"

    .line 32
    return-object p0

    .line 33
    :pswitch_5
    const-string p0, "\u03bcs"

    .line 35
    return-object p0

    .line 36
    :pswitch_6
    const-string p0, "ns"

    .line 38
    return-object p0

    .line 9
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static b(J)Ljava/util/concurrent/TimeUnit;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "nanos"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 3
    sget-object v1, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 5
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, 0x0

    .line 11
    cmp-long v2, v2, v4

    .line 13
    if-lez v2, :cond_0

    .line 15
    return-object v0

    .line 16
    :cond_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 18
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 21
    move-result-wide v2

    .line 22
    cmp-long v2, v2, v4

    .line 24
    if-lez v2, :cond_1

    .line 26
    return-object v0

    .line 27
    :cond_1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 29
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 32
    move-result-wide v2

    .line 33
    cmp-long v2, v2, v4

    .line 35
    if-lez v2, :cond_2

    .line 37
    return-object v0

    .line 38
    :cond_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 40
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 43
    move-result-wide v2

    .line 44
    cmp-long v2, v2, v4

    .line 46
    if-lez v2, :cond_3

    .line 48
    return-object v0

    .line 49
    :cond_3
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 51
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 54
    move-result-wide v2

    .line 55
    cmp-long v2, v2, v4

    .line 57
    if-lez v2, :cond_4

    .line 59
    return-object v0

    .line 60
    :cond_4
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 62
    invoke-virtual {v0, p0, p1, v1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 65
    move-result-wide p0

    .line 66
    cmp-long p0, p0, v4

    .line 68
    if-lez p0, :cond_5

    .line 70
    return-object v0

    .line 71
    :cond_5
    return-object v1
.end method

.method public static c()Lcom/google/common/base/q0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/q0;

    .line 3
    invoke-direct {v0}, Lcom/google/common/base/q0;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/common/base/q0;->k()Lcom/google/common/base/q0;

    .line 9
    return-object v0
.end method

.method public static d(Lcom/google/common/base/w0;)Lcom/google/common/base/q0;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ticker"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/q0;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/base/q0;-><init>(Lcom/google/common/base/w0;)V

    .line 6
    invoke-virtual {v0}, Lcom/google/common/base/q0;->k()Lcom/google/common/base/q0;

    .line 9
    return-object v0
.end method

.method public static e()Lcom/google/common/base/q0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/q0;

    .line 3
    invoke-direct {v0}, Lcom/google/common/base/q0;-><init>()V

    .line 6
    return-object v0
.end method

.method public static f(Lcom/google/common/base/w0;)Lcom/google/common/base/q0;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ticker"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/q0;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/base/q0;-><init>(Lcom/google/common/base/w0;)V

    .line 6
    return-object v0
.end method

.method private h()J
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/common/base/q0;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/common/base/q0;->a:Lcom/google/common/base/w0;

    .line 7
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, Lcom/google/common/base/q0;->d:J

    .line 13
    sub-long/2addr v0, v2

    .line 14
    iget-wide v2, p0, Lcom/google/common/base/q0;->c:J

    .line 16
    add-long/2addr v0, v2

    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-wide v0, p0, Lcom/google/common/base/q0;->c:J

    .line 20
    return-wide v0
.end method


# virtual methods
.method public g(Ljava/util/concurrent/TimeUnit;)J
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "desiredUnit"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/common/base/q0;->h()J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    invoke-virtual {p1, v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/common/base/q0;->b:Z

    .line 3
    return v0
.end method

.method public j()Lcom/google/common/base/q0;
    .locals 2
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lcom/google/common/base/q0;->c:J

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/google/common/base/q0;->b:Z

    .line 8
    return-object p0
.end method

.method public k()Lcom/google/common/base/q0;
    .locals 3
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/common/base/q0;->b:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "This stopwatch is already running."

    .line 7
    invoke-static {v0, v2}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 10
    iput-boolean v1, p0, Lcom/google/common/base/q0;->b:Z

    .line 12
    iget-object v0, p0, Lcom/google/common/base/q0;->a:Lcom/google/common/base/w0;

    .line 14
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lcom/google/common/base/q0;->d:J

    .line 20
    return-object p0
.end method

.method public l()Lcom/google/common/base/q0;
    .locals 6
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/base/q0;->a:Lcom/google/common/base/w0;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 6
    move-result-wide v0

    .line 7
    iget-boolean v2, p0, Lcom/google/common/base/q0;->b:Z

    .line 9
    const-string v3, "This stopwatch is already stopped."

    .line 11
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 14
    const/4 v2, 0x0

    .line 15
    iput-boolean v2, p0, Lcom/google/common/base/q0;->b:Z

    .line 17
    iget-wide v2, p0, Lcom/google/common/base/q0;->c:J

    .line 19
    iget-wide v4, p0, Lcom/google/common/base/q0;->d:J

    .line 21
    sub-long/2addr v0, v4

    .line 22
    add-long/2addr v0, v2

    .line 23
    iput-wide v0, p0, Lcom/google/common/base/q0;->c:J

    .line 25
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/common/base/q0;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/google/common/base/q0;->b(J)Ljava/util/concurrent/TimeUnit;

    .line 8
    move-result-object v2

    .line 9
    long-to-double v0, v0

    .line 10
    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 12
    const-wide/16 v4, 0x1

    .line 14
    invoke-virtual {v3, v4, v5, v2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 17
    move-result-wide v3

    .line 18
    long-to-double v3, v3

    .line 19
    div-double/2addr v0, v3

    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    invoke-static {v0, v1}, Lcom/google/common/base/i0;->c(D)Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string v0, " "

    .line 34
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-static {v2}, Lcom/google/common/base/q0;->a(Ljava/util/concurrent/TimeUnit;)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method
