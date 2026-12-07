.class public final Landroidx/media3/extractor/metadata/scte35/f;
.super Landroidx/media3/extractor/metadata/scte35/b;
.source "SpliceScheduleCommand.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/metadata/scte35/f$c;,
        Landroidx/media3/extractor/metadata/scte35/f$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/extractor/metadata/scte35/f$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/metadata/scte35/f$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/extractor/metadata/scte35/f;->a:Ljava/util/List;

    .line 10
    return-void
.end method

.method static d(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/scte35/f;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    invoke-static {p0}, Landroidx/media3/extractor/metadata/scte35/f$c;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/scte35/f$c;

    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p0, Landroidx/media3/extractor/metadata/scte35/f;

    .line 25
    invoke-direct {p0, v1}, Landroidx/media3/extractor/metadata/scte35/f;-><init>(Ljava/util/List;)V

    .line 28
    return-object p0
.end method
