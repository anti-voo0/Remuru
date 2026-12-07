.class public final Landroidx/media3/extractor/text/vobsub/a;
.super Ljava/lang/Object;
.source "VobsubParser.java"

# interfaces
.implements Landroidx/media3/extractor/text/q;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/vobsub/a$b;
    }
.end annotation


# static fields
.field public static final e:I = 0x2

.field private static final f:Ljava/lang/String;

.field public static final g:Landroidx/media3/extractor/text/d;


# instance fields
.field private final a:Landroidx/media3/common/util/s0;

.field private final b:Landroidx/media3/common/util/s0;

.field private final c:Landroidx/media3/extractor/text/vobsub/a$b;

.field private d:Ljava/util/zip/Inflater;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    const-string v0, "VobsubParser"

    sput-object v0, Landroidx/media3/extractor/text/vobsub/a;->f:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/extractor/text/d;

    .line 3
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 6
    move-result-object v1

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 20
    sput-object v0, Landroidx/media3/extractor/text/vobsub/a;->g:Landroidx/media3/extractor/text/d;

    .line 22
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 11
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 13
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->b:Landroidx/media3/common/util/s0;

    .line 18
    new-instance v0, Landroidx/media3/extractor/text/vobsub/a$b;

    .line 20
    invoke-direct {v0}, Landroidx/media3/extractor/text/vobsub/a$b;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 25
    new-instance v1, Ljava/lang/String;

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, [B

    .line 34
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 36
    invoke-direct {v1, p1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 39
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/text/vobsub/a$b;->m(Ljava/lang/String;)V

    .line 42
    return-void
.end method

.method private e()Landroidx/media3/extractor/text/d;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->d:Ljava/util/zip/Inflater;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/zip/Inflater;

    .line 7
    invoke-direct {v0}, Ljava/util/zip/Inflater;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->d:Ljava/util/zip/Inflater;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 14
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->b:Landroidx/media3/common/util/s0;

    .line 16
    iget-object v2, p0, Landroidx/media3/extractor/text/vobsub/a;->d:Ljava/util/zip/Inflater;

    .line 18
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->F1(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Ljava/util/zip/Inflater;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 26
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->b:Landroidx/media3/common/util/s0;

    .line 28
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->f()[B

    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Landroidx/media3/extractor/text/vobsub/a;->b:Landroidx/media3/common/util/s0;

    .line 34
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->j()I

    .line 37
    move-result v2

    .line 38
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 41
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 43
    invoke-virtual {v0}, Landroidx/media3/extractor/text/vobsub/a$b;->q()V

    .line 46
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 48
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x2

    .line 53
    if-lt v0, v1, :cond_6

    .line 55
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 57
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->c0()I

    .line 60
    move-result v1

    .line 61
    if-eq v1, v0, :cond_2

    .line 63
    goto :goto_4

    .line 64
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 66
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 68
    invoke-static {v0, v1}, Landroidx/media3/extractor/text/vobsub/a$b;->a(Landroidx/media3/extractor/text/vobsub/a$b;Landroidx/media3/common/util/s0;)V

    .line 71
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 73
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 75
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/text/vobsub/a$b;->d(Landroidx/media3/common/util/s0;)Landroidx/media3/common/text/a;

    .line 78
    move-result-object v0

    .line 79
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 81
    invoke-static {v1}, Landroidx/media3/extractor/text/vobsub/a$b;->b(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 84
    move-result-wide v1

    .line 85
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 90
    cmp-long v1, v1, v3

    .line 92
    if-eqz v1, :cond_3

    .line 94
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 96
    invoke-static {v1}, Landroidx/media3/extractor/text/vobsub/a$b;->c(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 99
    move-result-wide v1

    .line 100
    cmp-long v1, v1, v3

    .line 102
    if-eqz v1, :cond_4

    .line 104
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 106
    invoke-static {v1}, Landroidx/media3/extractor/text/vobsub/a$b;->b(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 109
    move-result-wide v1

    .line 110
    iget-object v3, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 112
    invoke-static {v3}, Landroidx/media3/extractor/text/vobsub/a$b;->c(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 115
    move-result-wide v3

    .line 116
    cmp-long v1, v1, v3

    .line 118
    if-lez v1, :cond_4

    .line 120
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 122
    invoke-static {v1}, Landroidx/media3/extractor/text/vobsub/a$b;->b(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 125
    move-result-wide v1

    .line 126
    iget-object v3, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 128
    invoke-static {v3}, Landroidx/media3/extractor/text/vobsub/a$b;->c(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 131
    move-result-wide v3

    .line 132
    sub-long v3, v1, v3

    .line 134
    :cond_3
    :goto_0
    move-wide v9, v3

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    iget-object v1, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 138
    invoke-static {v1}, Landroidx/media3/extractor/text/vobsub/a$b;->b(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 141
    move-result-wide v3

    .line 142
    goto :goto_0

    .line 143
    :goto_1
    new-instance v5, Landroidx/media3/extractor/text/d;

    .line 145
    if-eqz v0, :cond_5

    .line 147
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 150
    move-result-object v0

    .line 151
    :goto_2
    move-object v6, v0

    .line 152
    goto :goto_3

    .line 153
    :cond_5
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 156
    move-result-object v0

    .line 157
    goto :goto_2

    .line 158
    :goto_3
    iget-object v0, p0, Landroidx/media3/extractor/text/vobsub/a;->c:Landroidx/media3/extractor/text/vobsub/a$b;

    .line 160
    invoke-static {v0}, Landroidx/media3/extractor/text/vobsub/a$b;->c(Landroidx/media3/extractor/text/vobsub/a$b;)J

    .line 163
    move-result-wide v7

    .line 164
    invoke-direct/range {v5 .. v10}, Landroidx/media3/extractor/text/d;-><init>(Ljava/util/List;JJ)V

    .line 167
    return-object v5

    .line 168
    :cond_6
    :goto_4
    sget-object v0, Landroidx/media3/extractor/text/vobsub/a;->g:Landroidx/media3/extractor/text/d;

    .line 170
    return-object v0
.end method


# virtual methods
.method public a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Landroidx/media3/extractor/text/q$b;",
            "Landroidx/media3/common/util/r<",
            "Landroidx/media3/extractor/text/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p4, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 3
    add-int/2addr p3, p2

    .line 4
    invoke-virtual {p4, p1, p3}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 7
    iget-object p1, p0, Landroidx/media3/extractor/text/vobsub/a;->a:Landroidx/media3/common/util/s0;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 12
    invoke-direct {p0}, Landroidx/media3/extractor/text/vobsub/a;->e()Landroidx/media3/extractor/text/d;

    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p5, p1}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 19
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method
