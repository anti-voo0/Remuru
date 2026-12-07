.class public final Landroidx/media3/common/g4$b;
.super Ljava/lang/Object;
.source "SimpleBasePlayer.java"

# interfaces
.implements Landroidx/media3/common/g4$g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/g4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:Landroidx/media3/common/g4$g;

.field private c:J


# direct methods
.method public constructor <init>(Landroidx/media3/common/g4$g;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/g4$b;->b:Landroidx/media3/common/g4$g;

    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v0, p0, Landroidx/media3/common/g4$b;->c:J

    .line 13
    return-void
.end method


# virtual methods
.method public e(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/g4$b;->c:J

    .line 3
    return-void
.end method

.method public get()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$b;->c:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    return-wide v0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4$b;->b:Landroidx/media3/common/g4$g;

    .line 15
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method
