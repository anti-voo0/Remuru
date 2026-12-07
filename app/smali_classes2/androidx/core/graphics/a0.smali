.class public Landroidx/core/graphics/a0;
.super Ljava/lang/Object;
.source "TypefaceCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/graphics/a0$a;
    }
.end annotation


# static fields
.field public static final a:Z = false
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field public static final b:Z = true
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field private static final c:Landroidx/core/graphics/g0;

.field private static final d:Landroidx/collection/k1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/k1<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "TypefaceCompat static init"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    const/16 v1, 0x1d

    .line 10
    if-lt v0, v1, :cond_0

    .line 12
    new-instance v0, Landroidx/core/graphics/f0;

    .line 14
    invoke-direct {v0}, Landroidx/core/graphics/g0;-><init>()V

    .line 17
    sput-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v1, 0x1c

    .line 22
    if-lt v0, v1, :cond_1

    .line 24
    new-instance v0, Landroidx/core/graphics/e0;

    .line 26
    invoke-direct {v0}, Landroidx/core/graphics/d0;-><init>()V

    .line 29
    sput-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance v0, Landroidx/core/graphics/d0;

    .line 34
    invoke-direct {v0}, Landroidx/core/graphics/d0;-><init>()V

    .line 37
    sput-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 39
    :goto_0
    new-instance v0, Landroidx/collection/k1;

    .line 41
    const/16 v1, 0x10

    .line 43
    invoke-direct {v0, v1}, Landroidx/collection/k1;-><init>(I)V

    .line 46
    sput-object v0, Landroidx/core/graphics/a0;->d:Landroidx/collection/k1;

    .line 48
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 51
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

.method public static a()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/a0;->d:Landroidx/collection/k1;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/k1;->evictAll()V

    .line 6
    return-void
.end method

.method public static b(Landroid/content/Context;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string p1, "Context cannot be null"

    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p0
.end method

.method public static c(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;
    .locals 3
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x3e8L
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const/16 v0, 0x3e8

    .line 5
    const-string v1, "weight"

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p2, v2, v0, v1}, Landroidx/core/util/t;->g(IIILjava/lang/String;)I

    .line 11
    if-nez p1, :cond_0

    .line 13
    sget-object p1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 15
    :cond_0
    sget-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 17
    invoke-virtual {v0, p0, p1, p2, p3}, Landroidx/core/graphics/g0;->h(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 24
    const-string p1, "Context cannot be null"

    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p0
.end method

.method public static d(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/h$c;I)Landroid/graphics/Typeface;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "TypefaceCompat.createFromFontInfo"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    sget-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 8
    invoke-virtual {v0, p0, p1, p2, p3}, Landroidx/core/graphics/g0;->d(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/h$c;I)Landroid/graphics/Typeface;

    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 15
    return-object p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 20
    throw p0
.end method

.method public static e(Landroid/content/Context;Landroid/os/CancellationSignal;Ljava/util/List;I)Landroid/graphics/Typeface;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/CancellationSignal;",
            "Ljava/util/List<",
            "[",
            "Landroidx/core/provider/h$c;",
            ">;I)",
            "Landroid/graphics/Typeface;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "TypefaceCompat.createFromFontInfoWithFallback"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    sget-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 8
    invoke-virtual {v0, p0, p1, p2, p3}, Landroidx/core/graphics/g0;->e(Landroid/content/Context;Landroid/os/CancellationSignal;Ljava/util/List;I)Landroid/graphics/Typeface;

    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 15
    return-object p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 20
    throw p0
.end method

.method public static f(Landroid/content/Context;Landroidx/core/content/res/f$b;Landroid/content/res/Resources;IILandroidx/core/content/res/i$f;Landroid/os/Handler;Z)Landroid/graphics/Typeface;
    .locals 10
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    move v6, p4

    .line 8
    move-object v7, p5

    .line 9
    move-object/from16 v8, p6

    .line 11
    move/from16 v9, p7

    .line 13
    invoke-static/range {v0 .. v9}, Landroidx/core/graphics/a0;->g(Landroid/content/Context;Landroidx/core/content/res/f$b;Landroid/content/res/Resources;ILjava/lang/String;IILandroidx/core/content/res/i$f;Landroid/os/Handler;Z)Landroid/graphics/Typeface;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static g(Landroid/content/Context;Landroidx/core/content/res/f$b;Landroid/content/res/Resources;ILjava/lang/String;IILandroidx/core/content/res/i$f;Landroid/os/Handler;Z)Landroid/graphics/Typeface;
    .locals 12
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    move-object/from16 v1, p8

    .line 5
    instance-of v2, p1, Landroidx/core/content/res/f$f;

    .line 7
    if-eqz v2, :cond_6

    .line 9
    check-cast p1, Landroidx/core/content/res/f$f;

    .line 11
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->d()Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    invoke-static {v2}, Landroidx/core/graphics/a0;->n(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_1

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {v0, v2, v1}, Landroidx/core/content/res/i$f;->d(Landroid/graphics/Typeface;Landroid/os/Handler;)V

    .line 26
    :cond_0
    return-object v2

    .line 27
    :cond_1
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x1

    .line 29
    if-eqz p9, :cond_3

    .line 31
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->b()I

    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_2

    .line 37
    :goto_0
    move v8, v3

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v8, v2

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    if-nez v0, :cond_2

    .line 43
    goto :goto_0

    .line 44
    :goto_1
    if-eqz p9, :cond_4

    .line 46
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->e()I

    .line 49
    move-result v2

    .line 50
    :goto_2
    move v9, v2

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/4 v2, -0x1

    .line 53
    goto :goto_2

    .line 54
    :goto_3
    invoke-static {v1}, Landroidx/core/content/res/i$f;->e(Landroid/os/Handler;)Landroid/os/Handler;

    .line 57
    move-result-object v10

    .line 58
    new-instance v11, Landroidx/core/graphics/a0$a;

    .line 60
    invoke-direct {v11, v0}, Landroidx/core/graphics/a0$a;-><init>(Landroidx/core/content/res/i$f;)V

    .line 63
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->a()Landroidx/core/provider/f;

    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_5

    .line 69
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->c()Landroidx/core/provider/f;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->a()Landroidx/core/provider/f;

    .line 76
    move-result-object p1

    .line 77
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/c;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;

    .line 80
    move-result-object p1

    .line 81
    :goto_4
    move-object v5, p0

    .line 82
    move-object v6, p1

    .line 83
    move/from16 v7, p6

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    invoke-virtual {p1}, Landroidx/core/content/res/f$f;->c()Landroidx/core/provider/f;

    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Landroidx/camera/core/a1;->a(Ljava/lang/Object;)Ljava/util/List;

    .line 93
    move-result-object p1

    .line 94
    goto :goto_4

    .line 95
    :goto_5
    invoke-static/range {v5 .. v11}, Landroidx/core/provider/h;->g(Landroid/content/Context;Ljava/util/List;IZILandroid/os/Handler;Landroidx/core/provider/h$d;)Landroid/graphics/Typeface;

    .line 98
    move-result-object p0

    .line 99
    move/from16 v7, p6

    .line 101
    goto :goto_6

    .line 102
    :cond_6
    sget-object v2, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 104
    check-cast p1, Landroidx/core/content/res/f$d;

    .line 106
    move/from16 v7, p6

    .line 108
    invoke-virtual {v2, p0, p1, p2, v7}, Landroidx/core/graphics/g0;->b(Landroid/content/Context;Landroidx/core/content/res/f$d;Landroid/content/res/Resources;I)Landroid/graphics/Typeface;

    .line 111
    move-result-object p0

    .line 112
    if-eqz v0, :cond_8

    .line 114
    if-eqz p0, :cond_7

    .line 116
    invoke-virtual {v0, p0, v1}, Landroidx/core/content/res/i$f;->d(Landroid/graphics/Typeface;Landroid/os/Handler;)V

    .line 119
    goto :goto_6

    .line 120
    :cond_7
    const/4 p1, -0x3

    .line 121
    invoke-virtual {v0, p1, v1}, Landroidx/core/content/res/i$f;->c(ILandroid/os/Handler;)V

    .line 124
    :cond_8
    :goto_6
    if-eqz p0, :cond_9

    .line 126
    sget-object p1, Landroidx/core/graphics/a0;->d:Landroidx/collection/k1;

    .line 128
    invoke-static/range {p2 .. p6}, Landroidx/core/graphics/a0;->j(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p1, p2, p0}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    :cond_9
    return-object p0
.end method

.method public static h(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface;
    .locals 6
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move v5, p4

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/core/graphics/a0;->i(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static i(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface;
    .locals 6
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Landroidx/core/graphics/g0;->g(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface;

    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    invoke-static {v2, v3, v4, p4, v5}, Landroidx/core/graphics/a0;->j(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    sget-object p2, Landroidx/core/graphics/a0;->d:Landroidx/collection/k1;

    .line 20
    invoke-virtual {p2, p1, p0}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    :cond_0
    return-object p0
.end method

.method private static j(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const/16 p0, 0x2d

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static k(Landroid/content/res/Resources;II)Landroid/graphics/Typeface;
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, p1, v0, v1, p2}, Landroidx/core/graphics/a0;->l(Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static l(Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/a0;->d:Landroidx/collection/k1;

    .line 3
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/core/graphics/a0;->j(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/graphics/Typeface;

    .line 13
    return-object p0
.end method

.method private static m(Landroid/content/Context;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/a0;->c:Landroidx/core/graphics/g0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/graphics/g0;->n(Landroid/graphics/Typeface;)Landroidx/core/content/res/f$d;

    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, p0, p1, v1, p2}, Landroidx/core/graphics/g0;->b(Landroid/content/Context;Landroidx/core/content/res/f$d;Landroid/content/res/Resources;I)Landroid/graphics/Typeface;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static n(Ljava/lang/String;)Landroid/graphics/Typeface;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    invoke-static {p0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 18
    invoke-static {v2, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 21
    move-result-object v1

    .line 22
    if-eqz p0, :cond_1

    .line 24
    invoke-virtual {p0, v1}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 30
    return-object p0

    .line 31
    :cond_1
    :goto_0
    return-object v0
.end method
