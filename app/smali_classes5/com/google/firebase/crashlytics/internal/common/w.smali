.class public Lcom/google/firebase/crashlytics/internal/common/w;
.super Ljava/lang/Object;
.source "CrashlyticsReportDataCapture.java"


# static fields
.field private static final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field static final h:Ljava/lang/String;

.field static final i:I = 0x3

.field static final j:I = 0x4

.field static final k:I = 0x3

.field static final l:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/google/firebase/crashlytics/internal/common/f0;

.field private final c:Lcom/google/firebase/crashlytics/internal/common/b;

.field private final d:Lh6/d;

.field private final e:Lcom/google/firebase/crashlytics/internal/settings/j;

.field private final f:Lcom/google/firebase/crashlytics/internal/j;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "0"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/w;->l:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/w;->g:Ljava/util/Map;

    .line 8
    const/4 v1, 0x5

    .line 9
    const-string v2, "armeabi"

    .line 11
    const/4 v3, 0x6

    .line 12
    const-string v4, "armeabi-v7a"

    .line 14
    invoke-static {v1, v0, v2, v3, v4}, Landroidx/media3/common/util/n;->a(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 17
    const/16 v1, 0x9

    .line 19
    const-string v2, "arm64-v8a"

    .line 21
    const/4 v3, 0x0

    .line 22
    const-string v4, "x86"

    .line 24
    invoke-static {v1, v0, v2, v3, v4}, Landroidx/media3/common/util/n;->a(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v1

    .line 32
    const-string v2, "x86_64"

    .line 34
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 39
    const-string v1, "19.0.3"

    .line 41
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 44
    move-result-object v1

    .line 45
    const-string v2, "Crashlytics Android SDK/%s"

    .line 47
    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/w;->h:Ljava/lang/String;

    .line 53
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/f0;Lcom/google/firebase/crashlytics/internal/common/b;Lh6/d;Lcom/google/firebase/crashlytics/internal/settings/j;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/google/firebase/crashlytics/internal/j;->a:Lcom/google/firebase/crashlytics/internal/j;

    .line 6
    iput-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->f:Lcom/google/firebase/crashlytics/internal/j;

    .line 8
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 12
    iput-object p3, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 14
    iput-object p4, p0, Lcom/google/firebase/crashlytics/internal/common/w;->d:Lh6/d;

    .line 16
    iput-object p5, p0, Lcom/google/firebase/crashlytics/internal/common/w;->e:Lcom/google/firebase/crashlytics/internal/settings/j;

    .line 18
    return-void
.end method

.method private A(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->f:Lcom/google/firebase/crashlytics/internal/j;

    .line 3
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->e()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->d()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->c()I

    .line 14
    move-result p1

    .line 15
    invoke-virtual {v0, v1, v2, p1}, Lcom/google/firebase/crashlytics/internal/j;->c(Ljava/lang/String;II)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private a(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$a;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->e:Lcom/google/firebase/crashlytics/internal/settings/j;

    .line 3
    invoke-interface {v0}, Lcom/google/firebase/crashlytics/internal/settings/j;->a()Lcom/google/firebase/crashlytics/internal/settings/d;

    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/google/firebase/crashlytics/internal/settings/d;->b:Lcom/google/firebase/crashlytics/internal/settings/d$a;

    .line 9
    iget-boolean v0, v0, Lcom/google/firebase/crashlytics/internal/settings/d$a;->c:Z

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 15
    iget-object v0, v0, Lcom/google/firebase/crashlytics/internal/common/b;->c:Ljava/util/List;

    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_1

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 30
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->c:Ljava/util/List;

    .line 32
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    move-result-object v1

    .line 36
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 42
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lcom/google/firebase/crashlytics/internal/common/g;

    .line 48
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/g;->c()Ljava/lang/String;

    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v3, v4}, Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;->d(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;

    .line 59
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/g;->a()Ljava/lang/String;

    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3, v4}, Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;

    .line 66
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/g;->b()Ljava/lang/String;

    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v3, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;

    .line 73
    invoke-virtual {v3}, Lcom/google/firebase/crashlytics/internal/model/g0$a$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$a$a;

    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 84
    move-result-object v0

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    const/4 v0, 0x0

    .line 87
    :goto_1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->c()I

    .line 94
    move-result v2

    .line 95
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->c(I)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 98
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->e()Ljava/lang/String;

    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 105
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->g()I

    .line 108
    move-result v2

    .line 109
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->g(I)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 112
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->i()J

    .line 115
    move-result-wide v2

    .line 116
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->i(J)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 119
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->d()I

    .line 122
    move-result v2

    .line 123
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->d(I)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 126
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->f()J

    .line 129
    move-result-wide v2

    .line 130
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->f(J)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 133
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->h()J

    .line 136
    move-result-wide v2

    .line 137
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->h(J)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 140
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->j()Ljava/lang/String;

    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->j(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 147
    invoke-virtual {v1, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->b(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$a$b;

    .line 150
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/model/g0$a$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$a;

    .line 153
    move-result-object p1

    .line 154
    return-object p1
.end method

.method private b()Lcom/google/firebase/crashlytics/internal/model/g0$c;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0;->b()Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "19.0.3"

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->l(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 10
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 12
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->a:Ljava/lang/String;

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->h(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 17
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 19
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/f0;->a()Lcom/google/firebase/crashlytics/internal/common/g0$a;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/g0$a;->c()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->i(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 30
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 32
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/f0;->a()Lcom/google/firebase/crashlytics/internal/common/g0$a;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/g0$a;->e()Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->g(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 43
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 45
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/f0;->a()Lcom/google/firebase/crashlytics/internal/common/g0$a;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/g0$a;->d()Ljava/lang/String;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->f(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 56
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 58
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->f:Ljava/lang/String;

    .line 60
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->d(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 63
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 65
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->g:Ljava/lang/String;

    .line 67
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 70
    const/4 v1, 0x4

    .line 71
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->k(I)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 74
    return-object v0
.end method

.method private static f(J)J
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p0, v0

    .line 5
    if-lez v2, :cond_0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    return-wide v0
.end method

.method private static g()I
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x7

    .line 8
    if-eqz v1, :cond_0

    .line 10
    return v2

    .line 11
    :cond_0
    sget-object v1, Lcom/google/firebase/crashlytics/internal/common/w;->g:Ljava/util/Map;

    .line 13
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 15
    invoke-virtual {v0, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/Integer;

    .line 25
    if-nez v0, :cond_1

    .line 27
    return v2

    .line 28
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v0

    .line 32
    return v0
.end method

.method private h()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;

    .line 4
    move-result-object v0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;->b(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;->d(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;

    .line 13
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 15
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->e:Ljava/lang/String;

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;

    .line 20
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 22
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->b:Ljava/lang/String;

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;

    .line 27
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a;

    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method private i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->h()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private j(ILcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->c()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x64

    .line 7
    if-eq v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v1, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->c(Ljava/lang/Boolean;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 23
    invoke-direct {p0, p2}, Lcom/google/firebase/crashlytics/internal/common/w;->A(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->d(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 30
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->h(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 33
    invoke-direct {p0, p2}, Lcom/google/firebase/crashlytics/internal/common/w;->o(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->f(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 40
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;

    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method private k(ILh6/e;Ljava/lang/Thread;IIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->f:Lcom/google/firebase/crashlytics/internal/j;

    .line 3
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/j;->g(Landroid/content/Context;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;->b()I

    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_1

    .line 15
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;->b()I

    .line 18
    move-result v1

    .line 19
    const/16 v2, 0x64

    .line 21
    if-eq v1, v2, :cond_0

    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    move-result-object v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :goto_1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->c(Ljava/lang/Boolean;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 39
    invoke-virtual {v2, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->d(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 42
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->f:Lcom/google/firebase/crashlytics/internal/j;

    .line 44
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 46
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/j;->f(Landroid/content/Context;)Ljava/util/List;

    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v2, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->b(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 53
    invoke-virtual {v2, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->h(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 56
    move-object p1, p0

    .line 57
    invoke-direct/range {p1 .. p6}, Lcom/google/firebase/crashlytics/internal/common/w;->p(Lh6/e;Ljava/lang/Thread;IIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;

    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {v2, p2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->f(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;

    .line 64
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;

    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method private l(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 3
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/f;->a(Landroid/content/Context;)Lcom/google/firebase/crashlytics/internal/common/f;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/f;->b()Ljava/lang/Float;

    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1}, Ljava/lang/Float;->doubleValue()D

    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/f;->c()I

    .line 26
    move-result v0

    .line 27
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 29
    invoke-static {v2}, Lcom/google/firebase/crashlytics/internal/common/k;->o(Landroid/content/Context;)Z

    .line 32
    move-result v2

    .line 33
    iget-object v3, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 35
    invoke-static {v3}, Lcom/google/firebase/crashlytics/internal/common/k;->b(Landroid/content/Context;)J

    .line 38
    move-result-wide v3

    .line 39
    iget-object v5, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 41
    invoke-static {v5}, Lcom/google/firebase/crashlytics/internal/common/k;->a(Landroid/content/Context;)J

    .line 44
    move-result-wide v5

    .line 45
    sub-long/2addr v3, v5

    .line 46
    invoke-static {v3, v4}, Lcom/google/firebase/crashlytics/internal/common/w;->f(J)J

    .line 49
    move-result-wide v3

    .line 50
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 57
    move-result-object v5

    .line 58
    invoke-static {v5}, Lcom/google/firebase/crashlytics/internal/common/k;->c(Ljava/lang/String;)J

    .line 61
    move-result-wide v5

    .line 62
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v7, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->b(Ljava/lang/Double;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 69
    invoke-virtual {v7, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->c(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 72
    invoke-virtual {v7, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->f(Z)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 75
    invoke-virtual {v7, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->e(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 78
    invoke-virtual {v7, v3, v4}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->g(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 81
    invoke-virtual {v7, v5, v6}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->d(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;

    .line 84
    invoke-virtual {v7}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;

    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method private m(Lh6/e;II)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/firebase/crashlytics/internal/common/w;->n(Lh6/e;III)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private n(Lh6/e;III)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Lh6/e;->b:Ljava/lang/String;

    .line 3
    iget-object v1, p1, Lh6/e;->a:Ljava/lang/String;

    .line 5
    iget-object v2, p1, Lh6/e;->c:[Ljava/lang/StackTraceElement;

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-array v2, v3, [Ljava/lang/StackTraceElement;

    .line 13
    :goto_0
    iget-object p1, p1, Lh6/e;->d:Lh6/e;

    .line 15
    if-lt p4, p3, :cond_1

    .line 17
    move-object v4, p1

    .line 18
    :goto_1
    if-eqz v4, :cond_1

    .line 20
    iget-object v4, v4, Lh6/e;->d:Lh6/e;

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->f(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 32
    invoke-virtual {v4, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 35
    invoke-direct {p0, v2, p2}, Lcom/google/firebase/crashlytics/internal/common/w;->r([Ljava/lang/StackTraceElement;I)Ljava/util/List;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v4, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->c(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 42
    invoke-virtual {v4, v3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->d(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 45
    if-eqz p1, :cond_2

    .line 47
    if-nez v3, :cond_2

    .line 49
    add-int/lit8 p4, p4, 0x1

    .line 51
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/firebase/crashlytics/internal/common/w;->n(Lh6/e;III)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;

    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v4, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->b(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;

    .line 58
    :cond_2
    invoke-virtual {v4}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;

    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method private o(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->b(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 8
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->w()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->e(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 15
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->i()Ljava/util/List;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->c(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 22
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method private p(Lh6/e;Ljava/lang/Thread;IIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3, p5}, Lcom/google/firebase/crashlytics/internal/common/w;->z(Lh6/e;Ljava/lang/Thread;IZ)Ljava/util/List;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {v0, p2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->f(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-direct {p0, p1, p3, p4, p2}, Lcom/google/firebase/crashlytics/internal/common/w;->n(Lh6/e;III)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->d(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 20
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->w()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->e(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 27
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->i()Ljava/util/List;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->c(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;

    .line 34
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method private q(Ljava/lang/StackTraceElement;Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 12
    move-result v0

    .line 13
    int-to-long v3, v0

    .line 14
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 17
    move-result-wide v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide v3, v1

    .line 20
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string v5, "."

    .line 34
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    .line 55
    move-result v6

    .line 56
    if-nez v6, :cond_1

    .line 58
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 61
    move-result v6

    .line 62
    if-lez v6, :cond_1

    .line 64
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 67
    move-result p1

    .line 68
    int-to-long v1, p1

    .line 69
    :cond_1
    invoke-virtual {p2, v3, v4}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->e(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->f(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 76
    invoke-virtual {p1, v5}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 79
    invoke-virtual {p1, v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->d(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 82
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b;

    .line 85
    move-result-object p1

    .line 86
    return-object p1
.end method

.method private r([Ljava/lang/StackTraceElement;I)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/StackTraceElement;",
            "I)",
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    aget-object v3, p1, v2

    .line 12
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v4, p2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;->c(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;

    .line 19
    invoke-direct {p0, v3, v4}, Lcom/google/firebase/crashlytics/internal/common/w;->q(Ljava/lang/StackTraceElement;Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$b;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method private s()Lcom/google/firebase/crashlytics/internal/model/g0$f$a;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 7
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/f0;->f()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 14
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 16
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->f:Ljava/lang/String;

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->h(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 21
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 23
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->g:Ljava/lang/String;

    .line 25
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->d(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 28
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->b:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 30
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/f0;->a()Lcom/google/firebase/crashlytics/internal/common/g0$a;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/g0$a;->c()Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->f(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 41
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 43
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->h:Lcom/google/firebase/crashlytics/internal/f;

    .line 45
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/f;->d()Ljava/lang/String;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 52
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->c:Lcom/google/firebase/crashlytics/internal/common/b;

    .line 54
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/common/b;->h:Lcom/google/firebase/crashlytics/internal/f;

    .line 56
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/f;->e()Ljava/lang/String;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;

    .line 63
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$a$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 66
    move-result-object v0

    .line 67
    return-object v0
.end method

.method private t(Ljava/lang/String;J)Lcom/google/firebase/crashlytics/internal/model/g0$f;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->m(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->j(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 11
    sget-object p1, Lcom/google/firebase/crashlytics/internal/common/w;->h:Ljava/lang/String;

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->h(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 16
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->s()Lcom/google/firebase/crashlytics/internal/model/g0$f$a;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->b(Lcom/google/firebase/crashlytics/internal/model/g0$f$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 23
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->v()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->l(Lcom/google/firebase/crashlytics/internal/model/g0$f$e;)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 30
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->u()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->e(Lcom/google/firebase/crashlytics/internal/model/g0$f$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 37
    const/4 p1, 0x3

    .line 38
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->i(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$b;

    .line 41
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f;

    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method private u()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroid/os/StatFs;

    .line 3
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/common/w;->g()I

    .line 17
    move-result v1

    .line 18
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Ljava/lang/Runtime;->availableProcessors()I

    .line 25
    move-result v2

    .line 26
    iget-object v3, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 28
    invoke-static {v3}, Lcom/google/firebase/crashlytics/internal/common/k;->b(Landroid/content/Context;)J

    .line 31
    move-result-wide v3

    .line 32
    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockCount()I

    .line 35
    move-result v5

    .line 36
    int-to-long v5, v5

    .line 37
    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockSize()I

    .line 40
    move-result v0

    .line 41
    int-to-long v7, v0

    .line 42
    mul-long/2addr v5, v7

    .line 43
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/common/k;->x()Z

    .line 46
    move-result v0

    .line 47
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/common/k;->l()I

    .line 50
    move-result v7

    .line 51
    sget-object v8, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 53
    sget-object v9, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 55
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 58
    move-result-object v10

    .line 59
    invoke-virtual {v10, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->b(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 62
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 64
    invoke-virtual {v10, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->f(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 67
    invoke-virtual {v10, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->c(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 70
    invoke-virtual {v10, v3, v4}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->h(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 73
    invoke-virtual {v10, v5, v6}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->d(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 76
    invoke-virtual {v10, v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->i(Z)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 79
    invoke-virtual {v10, v7}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->j(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 82
    invoke-virtual {v10, v8}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 85
    invoke-virtual {v10, v9}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->g(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;

    .line 88
    invoke-virtual {v10}, Lcom/google/firebase/crashlytics/internal/model/g0$f$c$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$c;

    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method

.method private v()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;->d(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;

    .line 9
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 11
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;->e(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;

    .line 14
    sget-object v1, Landroid/os/Build$VERSION;->CODENAME:Ljava/lang/String;

    .line 16
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;

    .line 19
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/common/k;->z()Z

    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;->c(Z)Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;

    .line 26
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$e$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$e;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method private w()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "0"

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;->d(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;

    .line 10
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;

    .line 13
    const-wide/16 v1, 0x0

    .line 15
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;->b(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;

    .line 18
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$d;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method private x(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/firebase/crashlytics/internal/common/w;->y(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private y(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;->d(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;

    .line 12
    invoke-virtual {v0, p3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;->c(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;

    .line 15
    invoke-direct {p0, p2, p3}, Lcom/google/firebase/crashlytics/internal/common/w;->r([Ljava/lang/StackTraceElement;I)Ljava/util/List;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;->b(Ljava/util/List;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;

    .line 22
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method private z(Lh6/e;Ljava/lang/Thread;IZ)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh6/e;",
            "Ljava/lang/Thread;",
            "IZ)",
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object p1, p1, Lh6/e;->c:[Ljava/lang/StackTraceElement;

    .line 8
    invoke-direct {p0, p2, p1, p3}, Lcom/google/firebase/crashlytics/internal/common/w;->y(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    if-eqz p4, :cond_1

    .line 17
    invoke-static {}, Ljava/lang/Thread;->getAllStackTraces()Ljava/util/Map;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object p1

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result p3

    .line 33
    if-eqz p3, :cond_1

    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object p3

    .line 39
    check-cast p3, Ljava/util/Map$Entry;

    .line 41
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    move-result-object p4

    .line 45
    check-cast p4, Ljava/lang/Thread;

    .line 47
    invoke-virtual {p4, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_0

    .line 53
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->d:Lh6/d;

    .line 55
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 58
    move-result-object p3

    .line 59
    check-cast p3, [Ljava/lang/StackTraceElement;

    .line 61
    invoke-interface {v1, p3}, Lh6/d;->a([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 64
    move-result-object p3

    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-direct {p0, p4, p3, v1}, Lcom/google/firebase/crashlytics/internal/common/w;->y(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a$b$e;

    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 77
    move-result-object p1

    .line 78
    return-object p1
.end method


# virtual methods
.method public c(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 13
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 16
    move-result-object v1

    .line 17
    const-string v2, "anr"

    .line 19
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->g(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 22
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/model/g0$a;->i()J

    .line 25
    move-result-wide v2

    .line 26
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->f(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 29
    invoke-direct {p0, p1}, Lcom/google/firebase/crashlytics/internal/common/w;->a(Lcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$a;

    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, v0, p1}, Lcom/google/firebase/crashlytics/internal/common/w;->j(ILcom/google/firebase/crashlytics/internal/model/g0$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->b(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 40
    invoke-direct {p0, v0}, Lcom/google/firebase/crashlytics/internal/common/w;->l(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->c(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 47
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d;

    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public d(Ljava/lang/Throwable;Ljava/lang/Thread;Ljava/lang/String;JIIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/w;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 13
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/w;->d:Lh6/d;

    .line 15
    invoke-static {p1, v1}, Lh6/e;->a(Ljava/lang/Throwable;Lh6/d;)Lh6/e;

    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, p3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->g(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 26
    invoke-virtual {v1, p4, p5}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->f(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 29
    move-object p3, p1

    .line 30
    move-object p4, p2

    .line 31
    move p5, p6

    .line 32
    move p6, p7

    .line 33
    move p7, p8

    .line 34
    move p2, v0

    .line 35
    move-object p1, p0

    .line 36
    invoke-direct/range {p1 .. p7}, Lcom/google/firebase/crashlytics/internal/common/w;->k(ILh6/e;Ljava/lang/Thread;IIZ)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;

    .line 39
    move-result-object p3

    .line 40
    invoke-virtual {v1, p3}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->b(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$a;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 43
    invoke-direct {p0, p2}, Lcom/google/firebase/crashlytics/internal/common/w;->l(I)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;

    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {v1, p2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->c(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$c;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;

    .line 50
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d;

    .line 53
    move-result-object p2

    .line 54
    return-object p2
.end method

.method public e(Ljava/lang/String;J)Lcom/google/firebase/crashlytics/internal/model/g0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/internal/common/w;->b()Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/firebase/crashlytics/internal/common/w;->t(Ljava/lang/String;J)Lcom/google/firebase/crashlytics/internal/model/g0$f;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->m(Lcom/google/firebase/crashlytics/internal/model/g0$f;)Lcom/google/firebase/crashlytics/internal/model/g0$c;

    .line 12
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$c;->a()Lcom/google/firebase/crashlytics/internal/model/g0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
