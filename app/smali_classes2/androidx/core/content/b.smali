.class public final Landroidx/core/content/b;
.super Ljava/lang/Object;
.source "ContentResolverCompat.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual/range {p0 .. p6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    move-object p0, v0

    .line 8
    instance-of p1, p0, Landroid/os/OperationCanceledException;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    new-instance p0, Landroidx/core/os/OperationCanceledException;

    .line 14
    invoke-direct {p0}, Landroidx/core/os/OperationCanceledException;-><init>()V

    .line 17
    throw p0

    .line 18
    :cond_0
    throw p0
.end method

.method public static b(Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroidx/core/os/f;)Landroid/database/Cursor;
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    if-eqz p6, :cond_0

    .line 3
    invoke-virtual {p6}, Landroidx/core/os/f;->b()Ljava/lang/Object;

    .line 6
    move-result-object p6

    .line 7
    check-cast p6, Landroid/os/CancellationSignal;

    .line 9
    :goto_0
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, p3

    .line 13
    move-object v4, p4

    .line 14
    move-object v5, p5

    .line 15
    move-object v6, p6

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 p6, 0x0

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-static/range {v0 .. v6}, Landroidx/core/content/b;->a(Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
