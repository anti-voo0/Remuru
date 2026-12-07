.class final Landroidx/media3/extractor/jpeg/c;
.super Ljava/lang/Object;
.source "MotionPhotoDescription.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/jpeg/c$a;
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/extractor/jpeg/c$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/jpeg/c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/jpeg/c;->a:J

    .line 6
    iput-object p3, p0, Landroidx/media3/extractor/jpeg/c;->b:Ljava/util/List;

    .line 8
    return-void
.end method


# virtual methods
.method public a(J)Landroidx/media3/extractor/metadata/c;
    .locals 21
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/extractor/jpeg/c;->b:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-ge v1, v2, :cond_0

    .line 13
    return-object v3

    .line 14
    :cond_0
    iget-object v1, v0, Landroidx/media3/extractor/jpeg/c;->b:Ljava/util/List;

    .line 16
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    sub-int/2addr v1, v2

    .line 22
    const-wide/16 v4, -0x1

    .line 24
    move-wide/from16 v6, p1

    .line 26
    move-wide v9, v4

    .line 27
    move-wide v11, v9

    .line 28
    move-wide v15, v11

    .line 29
    move-wide/from16 v17, v15

    .line 31
    :goto_0
    if-ltz v1, :cond_6

    .line 33
    iget-object v8, v0, Landroidx/media3/extractor/jpeg/c;->b:Ljava/util/List;

    .line 35
    invoke-interface {v8, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v8

    .line 39
    check-cast v8, Landroidx/media3/extractor/jpeg/c$a;

    .line 41
    iget-object v13, v8, Landroidx/media3/extractor/jpeg/c$a;->a:Ljava/lang/String;

    .line 43
    const-string v14, "video/mp4"

    .line 45
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v13

    .line 49
    if-nez v13, :cond_2

    .line 51
    iget-object v13, v8, Landroidx/media3/extractor/jpeg/c$a;->a:Ljava/lang/String;

    .line 53
    const-string v14, "video/quicktime"

    .line 55
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result v13

    .line 59
    if-eqz v13, :cond_1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const/4 v13, 0x0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_1
    move v13, v2

    .line 65
    :goto_2
    if-nez v1, :cond_3

    .line 67
    move-object v14, v3

    .line 68
    iget-wide v2, v8, Landroidx/media3/extractor/jpeg/c$a;->d:J

    .line 70
    sub-long/2addr v6, v2

    .line 71
    const-wide/16 v2, 0x0

    .line 73
    :goto_3
    move-wide/from16 v19, v6

    .line 75
    move-wide v6, v2

    .line 76
    move-wide/from16 v2, v19

    .line 78
    goto :goto_4

    .line 79
    :cond_3
    move-object v14, v3

    .line 80
    iget-wide v2, v8, Landroidx/media3/extractor/jpeg/c$a;->c:J

    .line 82
    sub-long v2, v6, v2

    .line 84
    goto :goto_3

    .line 85
    :goto_4
    if-eqz v13, :cond_4

    .line 87
    cmp-long v8, v6, v2

    .line 89
    if-eqz v8, :cond_4

    .line 91
    sub-long v17, v2, v6

    .line 93
    move-wide v15, v6

    .line 94
    :cond_4
    if-nez v1, :cond_5

    .line 96
    move-wide v11, v2

    .line 97
    move-wide v9, v6

    .line 98
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 100
    move-object v3, v14

    .line 101
    const/4 v2, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_6
    move-object v14, v3

    .line 104
    cmp-long v1, v15, v4

    .line 106
    if-eqz v1, :cond_8

    .line 108
    cmp-long v1, v17, v4

    .line 110
    if-eqz v1, :cond_8

    .line 112
    cmp-long v1, v9, v4

    .line 114
    if-eqz v1, :cond_8

    .line 116
    cmp-long v1, v11, v4

    .line 118
    if-nez v1, :cond_7

    .line 120
    goto :goto_5

    .line 121
    :cond_7
    new-instance v8, Landroidx/media3/extractor/metadata/c;

    .line 123
    iget-wide v13, v0, Landroidx/media3/extractor/jpeg/c;->a:J

    .line 125
    invoke-direct/range {v8 .. v18}, Landroidx/media3/extractor/metadata/mp4/a;-><init>(JJJJJ)V

    .line 128
    return-object v8

    .line 129
    :cond_8
    :goto_5
    return-object v14
.end method
