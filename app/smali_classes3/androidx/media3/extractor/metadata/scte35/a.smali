.class public final Landroidx/media3/extractor/metadata/scte35/a;
.super Landroidx/media3/extractor/metadata/scte35/b;
.source "PrivateCommand.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:J

.field public final b:J

.field public final c:[B


# direct methods
.method private constructor <init>(J[BJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p4, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:J

    .line 6
    iput-wide p1, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:J

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/metadata/scte35/a;->c:[B

    .line 10
    return-void
.end method

.method static d(Landroidx/media3/common/util/s0;IJ)Landroidx/media3/extractor/metadata/scte35/a;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 4
    move-result-wide v1

    .line 5
    add-int/lit8 p1, p1, -0x4

    .line 7
    new-array v3, p1, [B

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v3, v0, p1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 13
    new-instance v0, Landroidx/media3/extractor/metadata/scte35/a;

    .line 15
    move-wide v4, p2

    .line 16
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/metadata/scte35/a;-><init>(J[BJ)V

    .line 19
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SCTE-35 PrivateCommand { ptsAdjustment="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:J

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", identifier= "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-wide v1, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:J

    .line 20
    const-string v3, " }"

    .line 22
    invoke-static {v0, v1, v2, v3}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
