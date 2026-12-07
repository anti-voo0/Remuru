.class final Landroidx/media3/extractor/mp4/b$a;
.super Ljava/lang/Object;
.source "BoxParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:J

.field private final b:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/b$a;->a:J

    .line 6
    iput-wide p3, p0, Landroidx/media3/extractor/mp4/b$a;->b:J

    .line 8
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/mp4/b$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/b$a;->b:J

    .line 3
    return-wide v0
.end method

.method static synthetic b(Landroidx/media3/extractor/mp4/b$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/b$a;->a:J

    .line 3
    return-wide v0
.end method
