.class final Landroidx/media3/extractor/mp3/a;
.super Landroidx/media3/extractor/j;
.source "ConstantBitrateSeeker.java"

# interfaces
.implements Landroidx/media3/extractor/mp3/i;


# instance fields
.field private final i:J

.field private final j:I

.field private final k:I

.field private final l:Z

.field private final m:J


# direct methods
.method public constructor <init>(JJIIZ)V
    .locals 9

    .prologue
    const/4 v8, 0x1

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move v5, p5

    move v6, p6

    move/from16 v7, p7

    .line 2
    invoke-direct/range {v0 .. v8}, Landroidx/media3/extractor/mp3/a;-><init>(JJIIZZ)V

    return-void
.end method

.method private constructor <init>(JJIIZZ)V
    .locals 0

    .prologue
    .line 3
    invoke-direct/range {p0 .. p8}, Landroidx/media3/extractor/j;-><init>(JJIIZZ)V

    move p8, p7

    move p7, p6

    move p6, p5

    move-wide p4, p3

    move-wide p2, p1

    move-object p1, p0

    .line 4
    iput-wide p4, p1, Landroidx/media3/extractor/mp3/a;->i:J

    .line 5
    iput p6, p1, Landroidx/media3/extractor/mp3/a;->j:I

    .line 6
    iput p7, p1, Landroidx/media3/extractor/mp3/a;->k:I

    .line 7
    iput-boolean p8, p1, Landroidx/media3/extractor/mp3/a;->l:Z

    const-wide/16 p4, -0x1

    cmp-long p6, p2, p4

    if-eqz p6, :cond_0

    goto :goto_0

    :cond_0
    move-wide p2, p4

    .line 8
    :goto_0
    iput-wide p2, p1, Landroidx/media3/extractor/mp3/a;->m:J

    return-void
.end method

.method public constructor <init>(JJLandroidx/media3/extractor/o0$a;Z)V
    .locals 9

    .prologue
    .line 1
    iget v5, p5, Landroidx/media3/extractor/o0$a;->f:I

    iget v6, p5, Landroidx/media3/extractor/o0$a;->c:I

    const/4 v8, 0x1

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move v7, p6

    invoke-direct/range {v0 .. v8}, Landroidx/media3/extractor/mp3/a;-><init>(JJIIZZ)V

    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/j;->l(J)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/a;->i:J

    .line 3
    return-wide v0
.end method

.method public h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/a;->m:J

    .line 3
    return-wide v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/a;->j:I

    .line 3
    return v0
.end method

.method public n(J)Landroidx/media3/extractor/mp3/a;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp3/a;

    .line 3
    iget-wide v3, p0, Landroidx/media3/extractor/mp3/a;->i:J

    .line 5
    iget v5, p0, Landroidx/media3/extractor/mp3/a;->j:I

    .line 7
    iget v6, p0, Landroidx/media3/extractor/mp3/a;->k:I

    .line 9
    iget-boolean v7, p0, Landroidx/media3/extractor/mp3/a;->l:Z

    .line 11
    const/4 v8, 0x0

    .line 12
    move-wide v1, p1

    .line 13
    invoke-direct/range {v0 .. v8}, Landroidx/media3/extractor/mp3/a;-><init>(JJIIZZ)V

    .line 16
    return-object v0
.end method
