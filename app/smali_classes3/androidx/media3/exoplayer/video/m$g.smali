.class final Landroidx/media3/exoplayer/video/m$g;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/common/a5$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "g"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/z4$b;


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/video/m$f;

    .line 6
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/video/m$f;-><init>(Z)V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m$g;->a:Landroidx/media3/common/z4$b;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Landroidx/media3/common/a0;Landroidx/media3/common/d0;Landroidx/media3/common/a5$b;Ljava/util/concurrent/Executor;JZ)Landroidx/media3/common/a5;
    .locals 10

    .prologue
    .line 1
    :try_start_0
    const-string v0, "androidx.media3.effect.SingleInputVideoGraph$Factory"

    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-class v1, Landroidx/media3/common/z4$b;

    .line 9
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$g;->a:Landroidx/media3/common/z4$b;

    .line 19
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Landroidx/media3/common/a5$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    move-object v2, p1

    .line 31
    move-object v3, p2

    .line 32
    move-object v4, p3

    .line 33
    move-object v5, p4

    .line 34
    move-object v6, p5

    .line 35
    move-wide/from16 v7, p6

    .line 37
    move/from16 v9, p8

    .line 39
    invoke-interface/range {v1 .. v9}, Landroidx/media3/common/a5$a;->a(Landroid/content/Context;Landroidx/media3/common/a0;Landroidx/media3/common/d0;Landroidx/media3/common/a5$b;Ljava/util/concurrent/Executor;JZ)Landroidx/media3/common/a5;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :catch_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 48
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 51
    throw p2
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
