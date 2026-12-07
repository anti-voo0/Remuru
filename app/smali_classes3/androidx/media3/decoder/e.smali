.class public abstract Landroidx/media3/decoder/e;
.super Landroidx/media3/decoder/a;
.source "DecoderOutputBuffer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/decoder/e$a;
    }
.end annotation


# instance fields
.field public b:J

.field public c:I

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public f()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/decoder/a;->f()V

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    iput-wide v0, p0, Landroidx/media3/decoder/e;->b:J

    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Landroidx/media3/decoder/e;->c:I

    .line 11
    iput-boolean v0, p0, Landroidx/media3/decoder/e;->d:Z

    .line 13
    return-void
.end method

.method public abstract p()V
.end method
