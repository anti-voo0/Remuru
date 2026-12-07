.class public final Landroidx/media3/extractor/metadata/scte35/d$b;
.super Ljava/lang/Object;
.source "SpliceInsertCommand.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/metadata/scte35/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:J

.field public final c:J


# direct methods
.method private constructor <init>(IJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/media3/extractor/metadata/scte35/d$b;->a:I

    .line 4
    iput-wide p2, p0, Landroidx/media3/extractor/metadata/scte35/d$b;->b:J

    .line 5
    iput-wide p4, p0, Landroidx/media3/extractor/metadata/scte35/d$b;->c:J

    return-void
.end method

.method synthetic constructor <init>(IJJLandroidx/media3/extractor/metadata/scte35/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/media3/extractor/metadata/scte35/d$b;-><init>(IJJ)V

    return-void
.end method
