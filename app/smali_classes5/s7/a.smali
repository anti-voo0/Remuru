.class public final Ls7/a;
.super Ljava/lang/Object;
.source "AndroidClockFactory.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J[\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Ls7/a;",
        "",
        "<init>",
        "()V",
        "Ls7/c;",
        "a",
        "()Ls7/c;",
        "Landroid/content/Context;",
        "context",
        "Ls7/i;",
        "syncListener",
        "",
        "",
        "ntpHosts",
        "",
        "requestTimeoutMs",
        "minWaitTimeBetweenSyncMs",
        "cacheExpirationMs",
        "maxNtpResponseTimeMs",
        "Ls7/f;",
        "h",
        "(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;",
        "kronos-android_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Ls7/a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ls7/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Ls7/a;->a:Ls7/a;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static final a()Ls7/c;
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lt7/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final b(Landroid/content/Context;)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/16 v12, 0x7e

    .line 8
    const/4 v13, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const-wide/16 v4, 0x0

    .line 13
    const-wide/16 v6, 0x0

    .line 15
    const-wide/16 v8, 0x0

    .line 17
    const-wide/16 v10, 0x0

    .line 19
    move-object v1, p0

    .line 20
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final c(Landroid/content/Context;Ls7/i;)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/16 v12, 0x7c

    .line 8
    const/4 v13, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const-wide/16 v4, 0x0

    .line 12
    const-wide/16 v6, 0x0

    .line 14
    const-wide/16 v8, 0x0

    .line 16
    const-wide/16 v10, 0x0

    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p1

    .line 20
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final d(Landroid/content/Context;Ls7/i;Ljava/util/List;)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ls7/i;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ls7/f;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "ntpHosts"

    .line 8
    move-object/from16 v3, p2

    .line 10
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const/16 v12, 0x78

    .line 15
    const/4 v13, 0x0

    .line 16
    const-wide/16 v4, 0x0

    .line 18
    const-wide/16 v6, 0x0

    .line 20
    const-wide/16 v8, 0x0

    .line 22
    const-wide/16 v10, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move-object v2, p1

    .line 26
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static final e(Landroid/content/Context;Ls7/i;Ljava/util/List;J)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ls7/i;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;J)",
            "Ls7/f;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "ntpHosts"

    .line 8
    move-object/from16 v3, p2

    .line 10
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const/16 v12, 0x70

    .line 15
    const/4 v13, 0x0

    .line 16
    const-wide/16 v6, 0x0

    .line 18
    const-wide/16 v8, 0x0

    .line 20
    const-wide/16 v10, 0x0

    .line 22
    move-object v1, p0

    .line 23
    move-object v2, p1

    .line 24
    move-wide/from16 v4, p3

    .line 26
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static final f(Landroid/content/Context;Ls7/i;Ljava/util/List;JJ)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ls7/i;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JJ)",
            "Ls7/f;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "ntpHosts"

    .line 8
    move-object/from16 v3, p2

    .line 10
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const/16 v12, 0x60

    .line 15
    const/4 v13, 0x0

    .line 16
    const-wide/16 v8, 0x0

    .line 18
    const-wide/16 v10, 0x0

    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-wide/from16 v4, p3

    .line 24
    move-wide/from16 v6, p5

    .line 26
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static final g(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJ)Ls7/f;
    .locals 14
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ls7/i;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JJJ)",
            "Ls7/f;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "ntpHosts"

    .line 8
    move-object/from16 v3, p2

    .line 10
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const/16 v12, 0x40

    .line 15
    const/4 v13, 0x0

    .line 16
    const-wide/16 v10, 0x0

    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p1

    .line 20
    move-wide/from16 v4, p3

    .line 22
    move-wide/from16 v6, p5

    .line 24
    move-wide/from16 v8, p7

    .line 26
    invoke-static/range {v1 .. v13}, Ls7/a;->i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static final h(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;
    .locals 13
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ls7/i;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ls7/i;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JJJJ)",
            "Ls7/f;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "ntpHosts"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Lt7/a;

    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance v2, Lt7/d;

    .line 18
    const-string v0, "com.lyft.kronos.shared_preferences"

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {p0, v0, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 24
    move-result-object p0

    .line 25
    const-string v0, "getSharedPreferences(...)"

    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-direct {v2, p0}, Lt7/d;-><init>(Landroid/content/SharedPreferences;)V

    .line 33
    move-object v3, p1

    .line 34
    move-object v4, p2

    .line 35
    move-wide/from16 v5, p3

    .line 37
    move-wide/from16 v7, p5

    .line 39
    move-wide/from16 v9, p7

    .line 41
    move-wide/from16 v11, p9

    .line 43
    invoke-static/range {v1 .. v12}, Ls7/d;->g(Ls7/c;Ls7/j;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public static synthetic i(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJILjava/lang/Object;)Ls7/f;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p12, p11, 0x2

    .line 3
    if-eqz p12, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p12, p11, 0x4

    .line 8
    if-eqz p12, :cond_1

    .line 10
    sget-object p2, Ls7/e;->a:Ls7/e;

    .line 12
    invoke-virtual {p2}, Ls7/e;->d()Ljava/util/List;

    .line 15
    move-result-object p2

    .line 16
    :cond_1
    and-int/lit8 p12, p11, 0x8

    .line 18
    if-eqz p12, :cond_2

    .line 20
    sget-object p3, Ls7/e;->a:Ls7/e;

    .line 22
    invoke-virtual {p3}, Ls7/e;->e()J

    .line 25
    move-result-wide p3

    .line 26
    :cond_2
    and-int/lit8 p12, p11, 0x10

    .line 28
    if-eqz p12, :cond_3

    .line 30
    sget-object p5, Ls7/e;->a:Ls7/e;

    .line 32
    invoke-virtual {p5}, Ls7/e;->c()J

    .line 35
    move-result-wide p5

    .line 36
    :cond_3
    and-int/lit8 p12, p11, 0x20

    .line 38
    if-eqz p12, :cond_4

    .line 40
    sget-object p7, Ls7/e;->a:Ls7/e;

    .line 42
    invoke-virtual {p7}, Ls7/e;->a()J

    .line 45
    move-result-wide p7

    .line 46
    :cond_4
    and-int/lit8 p11, p11, 0x40

    .line 48
    if-eqz p11, :cond_5

    .line 50
    sget-object p9, Ls7/e;->a:Ls7/e;

    .line 52
    invoke-virtual {p9}, Ls7/e;->b()J

    .line 55
    move-result-wide p9

    .line 56
    :cond_5
    move-wide p11, p9

    .line 57
    move-wide p9, p7

    .line 58
    move-wide p7, p5

    .line 59
    move-wide p5, p3

    .line 60
    move-object p3, p1

    .line 61
    move-object p4, p2

    .line 62
    move-object p2, p0

    .line 63
    invoke-static/range {p2 .. p12}, Ls7/a;->h(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;

    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method
