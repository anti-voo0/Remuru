.class public final Landroidx/media3/exoplayer/source/f0$b;
.super Landroidx/media3/common/o4;
.source "MaskingMediaSource.java"


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final e:Landroidx/media3/common/z0;


# direct methods
.method public constructor <init>(Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/o4;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/f0$b;->e:Landroidx/media3/common/z0;

    .line 6
    return-void
.end method


# virtual methods
.method public i(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, -0x1

    .line 8
    return p1
.end method

.method public n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;
    .locals 11

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object v0

    .line 9
    move-object v2, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v2, p1

    .line 12
    :goto_0
    if-eqz p3, :cond_1

    .line 14
    sget-object p1, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 16
    :cond_1
    move-object v3, p1

    .line 17
    sget-object v9, Landroidx/media3/common/b;->l:Landroidx/media3/common/b;

    .line 19
    const/4 v10, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    const-wide/16 v7, 0x0

    .line 28
    move-object v1, p2

    .line 29
    invoke-virtual/range {v1 .. v10}, Landroidx/media3/common/o4$b;->x(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/b;Z)Landroidx/media3/common/o4$b;

    .line 32
    return-object v1
.end method

.method public p()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public v(I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Landroidx/media3/exoplayer/source/f0$a;->h:Ljava/lang/Object;

    .line 3
    return-object p1
.end method

.method public x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;
    .locals 21

    .prologue
    .line 1
    sget-object v1, Landroidx/media3/common/o4$d;->q:Ljava/lang/Object;

    .line 3
    move-object/from16 v0, p0

    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/source/f0$b;->e:Landroidx/media3/common/z0;

    .line 7
    const/16 v18, 0x0

    .line 9
    const-wide/16 v19, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v11, 0x1

    .line 29
    const/4 v12, 0x0

    .line 30
    const-wide/16 v13, 0x0

    .line 32
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    const/16 v17, 0x0

    .line 39
    move-object/from16 v0, p2

    .line 41
    invoke-virtual/range {v0 .. v20}, Landroidx/media3/common/o4$d;->k(Ljava/lang/Object;Landroidx/media3/common/z0;Ljava/lang/Object;JJJZZLandroidx/media3/common/z0$g;JJIIJ)Landroidx/media3/common/o4$d;

    .line 44
    const/4 v1, 0x1

    .line 45
    iput-boolean v1, v0, Landroidx/media3/common/o4$d;->k:Z

    .line 47
    return-object v0
.end method

.method public y()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
