.class public abstract Landroidx/media3/exoplayer/source/chunk/a;
.super Landroidx/media3/exoplayer/source/chunk/n;
.source "BaseMediaChunk.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final k:J

.field public final l:J

.field private m:Landroidx/media3/exoplayer/source/chunk/c;

.field private n:[I


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJJJ)V
    .locals 12
    .param p5    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    move/from16 v4, p4

    .line 7
    move-object/from16 v5, p5

    .line 9
    move-wide/from16 v6, p6

    .line 11
    move-wide/from16 v8, p8

    .line 13
    move-wide/from16 v10, p14

    .line 15
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/source/chunk/n;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJ)V

    .line 18
    move-wide/from16 p1, p10

    .line 20
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/a;->k:J

    .line 22
    move-wide/from16 p1, p12

    .line 24
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/a;->l:J

    .line 26
    return-void
.end method


# virtual methods
.method public final i(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/a;->n:[I

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    aget p1, v0, p1

    .line 8
    return p1
.end method

.method protected final j()Landroidx/media3/exoplayer/source/chunk/c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/a;->m:Landroidx/media3/exoplayer/source/chunk/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method public k(Landroidx/media3/exoplayer/source/chunk/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/a;->m:Landroidx/media3/exoplayer/source/chunk/c;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/chunk/c;->a()[I

    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/a;->n:[I

    .line 9
    return-void
.end method
