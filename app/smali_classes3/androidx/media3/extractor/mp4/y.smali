.class public final Landroidx/media3/extractor/mp4/y;
.super Ljava/lang/Object;
.source "Track.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp4/y$a;
    }
.end annotation


# static fields
.field public static final m:I = 0x0

.field public static final n:I = 0x1


# instance fields
.field public final a:I

.field public final b:I

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:Landroidx/media3/common/m0;

.field public final h:I

.field public final i:[J
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final j:[J
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final k:I

.field private final l:[Landroidx/media3/extractor/mp4/z;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIJJJJLandroidx/media3/common/m0;I[Landroidx/media3/extractor/mp4/z;I[J[J)V
    .locals 0
    .param p13    # [Landroidx/media3/extractor/mp4/z;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p15    # [J
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p16    # [J
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/mp4/y;->a:I

    .line 6
    iput p2, p0, Landroidx/media3/extractor/mp4/y;->b:I

    .line 8
    iput-wide p3, p0, Landroidx/media3/extractor/mp4/y;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/media3/extractor/mp4/y;->d:J

    .line 12
    iput-wide p7, p0, Landroidx/media3/extractor/mp4/y;->e:J

    .line 14
    iput-wide p9, p0, Landroidx/media3/extractor/mp4/y;->f:J

    .line 16
    iput-object p11, p0, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 18
    iput p12, p0, Landroidx/media3/extractor/mp4/y;->h:I

    .line 20
    iput-object p13, p0, Landroidx/media3/extractor/mp4/y;->l:[Landroidx/media3/extractor/mp4/z;

    .line 22
    iput p14, p0, Landroidx/media3/extractor/mp4/y;->k:I

    .line 24
    iput-object p15, p0, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 26
    move-object/from16 p1, p16

    .line 28
    iput-object p1, p0, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 30
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/m0;)Landroidx/media3/extractor/mp4/y;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/extractor/mp4/y;

    .line 5
    iget v2, v0, Landroidx/media3/extractor/mp4/y;->a:I

    .line 7
    iget v3, v0, Landroidx/media3/extractor/mp4/y;->b:I

    .line 9
    iget-wide v4, v0, Landroidx/media3/extractor/mp4/y;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/extractor/mp4/y;->d:J

    .line 13
    iget-wide v8, v0, Landroidx/media3/extractor/mp4/y;->e:J

    .line 15
    iget-wide v10, v0, Landroidx/media3/extractor/mp4/y;->f:J

    .line 17
    iget v13, v0, Landroidx/media3/extractor/mp4/y;->h:I

    .line 19
    iget-object v14, v0, Landroidx/media3/extractor/mp4/y;->l:[Landroidx/media3/extractor/mp4/z;

    .line 21
    iget v15, v0, Landroidx/media3/extractor/mp4/y;->k:I

    .line 23
    iget-object v12, v0, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 25
    move-object/from16 v16, v1

    .line 27
    iget-object v1, v0, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 29
    move-object/from16 v17, v1

    .line 31
    move-object/from16 v1, v16

    .line 33
    move-object/from16 v16, v12

    .line 35
    move-object/from16 v12, p1

    .line 37
    invoke-direct/range {v1 .. v17}, Landroidx/media3/extractor/mp4/y;-><init>(IIJJJJLandroidx/media3/common/m0;I[Landroidx/media3/extractor/mp4/z;I[J[J)V

    .line 40
    move-object/from16 v16, v1

    .line 42
    return-object v16
.end method

.method public b()Landroidx/media3/extractor/mp4/y;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/extractor/mp4/y;

    .line 5
    iget v2, v0, Landroidx/media3/extractor/mp4/y;->a:I

    .line 7
    iget v3, v0, Landroidx/media3/extractor/mp4/y;->b:I

    .line 9
    iget-wide v4, v0, Landroidx/media3/extractor/mp4/y;->c:J

    .line 11
    iget-wide v6, v0, Landroidx/media3/extractor/mp4/y;->d:J

    .line 13
    iget-wide v8, v0, Landroidx/media3/extractor/mp4/y;->e:J

    .line 15
    iget-wide v10, v0, Landroidx/media3/extractor/mp4/y;->f:J

    .line 17
    iget-object v12, v0, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 19
    iget v13, v0, Landroidx/media3/extractor/mp4/y;->h:I

    .line 21
    iget-object v14, v0, Landroidx/media3/extractor/mp4/y;->l:[Landroidx/media3/extractor/mp4/z;

    .line 23
    iget v15, v0, Landroidx/media3/extractor/mp4/y;->k:I

    .line 25
    const/16 v16, 0x0

    .line 27
    const/16 v17, 0x0

    .line 29
    invoke-direct/range {v1 .. v17}, Landroidx/media3/extractor/mp4/y;-><init>(IIJJJJLandroidx/media3/common/m0;I[Landroidx/media3/extractor/mp4/z;I[J[J)V

    .line 32
    return-object v1
.end method

.method public c(I)Landroidx/media3/extractor/mp4/z;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/y;->l:[Landroidx/media3/extractor/mp4/z;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    aget-object p1, v0, p1

    .line 9
    return-object p1
.end method
