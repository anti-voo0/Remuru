.class public final Landroidx/camera/core/z2$d$a;
.super Ljava/lang/Object;
.source "RetryPolicy.java"


# annotations
.annotation build Landroidx/camera/core/s0;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/z2$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Z

.field private b:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/camera/core/z2$d$a;->a:Z

    .line 7
    invoke-static {}, Landroidx/camera/core/z2$d;->a()J

    .line 10
    const-wide/16 v0, 0x1f4

    .line 12
    iput-wide v0, p0, Landroidx/camera/core/z2$d$a;->b:J

    .line 14
    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/z2$d;
    .locals 5
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/z2$d;

    .line 3
    iget-boolean v1, p0, Landroidx/camera/core/z2$d$a;->a:Z

    .line 5
    iget-wide v2, p0, Landroidx/camera/core/z2$d$a;->b:J

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/camera/core/z2$d;-><init>(ZJLandroidx/camera/core/z2$a;)V

    .line 11
    return-object v0
.end method

.method public b(J)Landroidx/camera/core/z2$d$a;
    .locals 0
    .param p1    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x64L
            to = 0x7d0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/camera/core/z2$d$a;->b:J

    .line 3
    return-object p0
.end method

.method public c(Z)Landroidx/camera/core/z2$d$a;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/camera/core/z2$d$a;->a:Z

    .line 3
    return-object p0
.end method
