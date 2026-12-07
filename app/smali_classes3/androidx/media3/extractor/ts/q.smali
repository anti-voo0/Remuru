.class public final Landroidx/media3/extractor/ts/q;
.super Ljava/lang/Object;
.source "H265Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/q$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/ts/g0;

.field private final b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Landroidx/media3/extractor/a1;

.field private e:Landroidx/media3/extractor/ts/q$a;

.field private f:Z

.field private final g:[Z

.field private final h:Landroidx/media3/extractor/ts/w;

.field private final i:Landroidx/media3/extractor/ts/w;

.field private final j:Landroidx/media3/extractor/ts/w;

.field private final k:Landroidx/media3/extractor/ts/w;

.field private final l:Landroidx/media3/extractor/ts/w;

.field private m:J

.field private n:J

.field private final o:Landroidx/media3/common/util/s0;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/g0;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/ts/q;->b:Ljava/lang/String;

    .line 8
    const/4 p1, 0x3

    .line 9
    new-array p1, p1, [Z

    .line 11
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->g:[Z

    .line 13
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 15
    const/16 p2, 0x20

    .line 17
    const/16 v0, 0x80

    .line 19
    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 22
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 24
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 26
    const/16 p2, 0x21

    .line 28
    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 31
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 33
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 35
    const/16 p2, 0x22

    .line 37
    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 40
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 42
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 44
    const/16 p2, 0x27

    .line 46
    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 49
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 51
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 53
    const/16 p2, 0x28

    .line 55
    invoke-direct {p1, p2, v0}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 58
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 60
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    iput-wide p1, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 67
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 69
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 72
    iput-object p1, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 74
    return-void
.end method

.method private f()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "output",
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->d:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method private g(JIIJ)V
    .locals 2
    .annotation runtime Lxc/m;
        value = {
            "output",
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 5
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/extractor/ts/q$a;->a(JIZ)V

    .line 8
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 10
    if-nez p1, :cond_1

    .line 12
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 14
    invoke-virtual {p1, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 17
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 19
    invoke-virtual {p1, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 22
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 24
    invoke-virtual {p1, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 27
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 29
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 37
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 43
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 45
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 51
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->c:Ljava/lang/String;

    .line 53
    iget-object p2, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 55
    iget-object p3, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 57
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 59
    iget-object v1, p0, Landroidx/media3/extractor/ts/q;->b:Ljava/lang/String;

    .line 61
    invoke-static {p1, p2, p3, v0, v1}, Landroidx/media3/extractor/ts/q;->i(Ljava/lang/String;Landroidx/media3/extractor/ts/w;Landroidx/media3/extractor/ts/w;Landroidx/media3/extractor/ts/w;Ljava/lang/String;)Landroidx/media3/common/m0;

    .line 64
    move-result-object p1

    .line 65
    iget-object p2, p0, Landroidx/media3/extractor/ts/q;->d:Landroidx/media3/extractor/a1;

    .line 67
    invoke-interface {p2, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 70
    iget p2, p1, Landroidx/media3/common/m0;->r:I

    .line 72
    const/4 p3, -0x1

    .line 73
    const/4 v0, 0x1

    .line 74
    if-eq p2, p3, :cond_0

    .line 76
    move p2, v0

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const/4 p2, 0x0

    .line 79
    :goto_0
    invoke-static {p2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 82
    iget-object p2, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 84
    iget p1, p1, Landroidx/media3/common/m0;->r:I

    .line 86
    invoke-virtual {p2, p1}, Landroidx/media3/extractor/ts/g0;->f(I)V

    .line 89
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 91
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 93
    invoke-virtual {p1, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 96
    move-result p1

    .line 97
    const/4 p2, 0x5

    .line 98
    if-eqz p1, :cond_2

    .line 100
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 102
    iget-object p3, p1, Landroidx/media3/extractor/ts/w;->d:[B

    .line 104
    iget p1, p1, Landroidx/media3/extractor/ts/w;->e:I

    .line 106
    invoke-static {p3, p1}, Landroidx/media3/container/h;->P([BI)I

    .line 109
    move-result p1

    .line 110
    iget-object p3, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 112
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 114
    iget-object v0, v0, Landroidx/media3/extractor/ts/w;->d:[B

    .line 116
    invoke-virtual {p3, v0, p1}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 119
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 121
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 124
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 126
    iget-object p3, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 128
    invoke-virtual {p1, p5, p6, p3}, Landroidx/media3/extractor/ts/g0;->c(JLandroidx/media3/common/util/s0;)V

    .line 131
    :cond_2
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 133
    invoke-virtual {p1, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_3

    .line 139
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 141
    iget-object p3, p1, Landroidx/media3/extractor/ts/w;->d:[B

    .line 143
    iget p1, p1, Landroidx/media3/extractor/ts/w;->e:I

    .line 145
    invoke-static {p3, p1}, Landroidx/media3/container/h;->P([BI)I

    .line 148
    move-result p1

    .line 149
    iget-object p3, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 151
    iget-object p4, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 153
    iget-object p4, p4, Landroidx/media3/extractor/ts/w;->d:[B

    .line 155
    invoke-virtual {p3, p4, p1}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 158
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 160
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 163
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 165
    iget-object p2, p0, Landroidx/media3/extractor/ts/q;->o:Landroidx/media3/common/util/s0;

    .line 167
    invoke-virtual {p1, p5, p6, p2}, Landroidx/media3/extractor/ts/g0;->c(JLandroidx/media3/common/util/s0;)V

    .line 170
    :cond_3
    return-void
.end method

.method private h([BII)V
    .locals 1
    .annotation runtime Lxc/m;
        value = {
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/q$a;->e([BII)V

    .line 6
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 17
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 20
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 22
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 27
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 30
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 32
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 35
    return-void
.end method

.method private static i(Ljava/lang/String;Landroidx/media3/extractor/ts/w;Landroidx/media3/extractor/ts/w;Landroidx/media3/extractor/ts/w;Ljava/lang/String;)Landroidx/media3/common/m0;
    .locals 8
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/extractor/ts/w;->e:I

    .line 3
    iget v1, p2, Landroidx/media3/extractor/ts/w;->e:I

    .line 5
    add-int/2addr v1, v0

    .line 6
    iget v2, p3, Landroidx/media3/extractor/ts/w;->e:I

    .line 8
    add-int/2addr v1, v2

    .line 9
    new-array v1, v1, [B

    .line 11
    iget-object v2, p1, Landroidx/media3/extractor/ts/w;->d:[B

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 17
    iget-object v0, p2, Landroidx/media3/extractor/ts/w;->d:[B

    .line 19
    iget v2, p1, Landroidx/media3/extractor/ts/w;->e:I

    .line 21
    iget v4, p2, Landroidx/media3/extractor/ts/w;->e:I

    .line 23
    invoke-static {v0, v3, v1, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    iget-object v0, p3, Landroidx/media3/extractor/ts/w;->d:[B

    .line 28
    iget p1, p1, Landroidx/media3/extractor/ts/w;->e:I

    .line 30
    iget v2, p2, Landroidx/media3/extractor/ts/w;->e:I

    .line 32
    add-int/2addr p1, v2

    .line 33
    iget p3, p3, Landroidx/media3/extractor/ts/w;->e:I

    .line 35
    invoke-static {v0, v3, v1, p1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    iget-object p1, p2, Landroidx/media3/extractor/ts/w;->d:[B

    .line 40
    iget p2, p2, Landroidx/media3/extractor/ts/w;->e:I

    .line 42
    const/4 p3, 0x3

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-static {p1, p3, p2, v0}, Landroidx/media3/container/h;->y([BIILandroidx/media3/container/h$k;)Landroidx/media3/container/h$h;

    .line 47
    move-result-object p1

    .line 48
    iget-object p2, p1, Landroidx/media3/container/h$h;->c:Landroidx/media3/container/h$c;

    .line 50
    if-eqz p2, :cond_0

    .line 52
    iget v2, p2, Landroidx/media3/container/h$c;->a:I

    .line 54
    iget-boolean v3, p2, Landroidx/media3/container/h$c;->b:Z

    .line 56
    iget v4, p2, Landroidx/media3/container/h$c;->c:I

    .line 58
    iget v5, p2, Landroidx/media3/container/h$c;->d:I

    .line 60
    iget-object v6, p2, Landroidx/media3/container/h$c;->e:[I

    .line 62
    iget v7, p2, Landroidx/media3/container/h$c;->f:I

    .line 64
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/m;->l(IZII[II)Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    :cond_0
    new-instance p2, Landroidx/media3/common/m0$b;

    .line 70
    invoke-direct {p2}, Landroidx/media3/common/m0$b;-><init>()V

    .line 73
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 76
    invoke-virtual {p2, p4}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 79
    const-string p0, "video/hevc"

    .line 81
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 84
    invoke-virtual {p2, v0}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 87
    iget p0, p1, Landroidx/media3/container/h$h;->h:I

    .line 89
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 92
    iget p0, p1, Landroidx/media3/container/h$h;->i:I

    .line 94
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 97
    iget p0, p1, Landroidx/media3/container/h$h;->j:I

    .line 99
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->c0(I)Landroidx/media3/common/m0$b;

    .line 102
    iget p0, p1, Landroidx/media3/container/h$h;->k:I

    .line 104
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->b0(I)Landroidx/media3/common/m0$b;

    .line 107
    new-instance p0, Landroidx/media3/common/a0$b;

    .line 109
    invoke-direct {p0}, Landroidx/media3/common/a0$b;-><init>()V

    .line 112
    iget p3, p1, Landroidx/media3/container/h$h;->n:I

    .line 114
    invoke-virtual {p0, p3}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 117
    iget p3, p1, Landroidx/media3/container/h$h;->o:I

    .line 119
    invoke-virtual {p0, p3}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 122
    iget p3, p1, Landroidx/media3/container/h$h;->p:I

    .line 124
    invoke-virtual {p0, p3}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 127
    iget p3, p1, Landroidx/media3/container/h$h;->e:I

    .line 129
    add-int/lit8 p3, p3, 0x8

    .line 131
    invoke-virtual {p0, p3}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    .line 134
    iget p3, p1, Landroidx/media3/container/h$h;->f:I

    .line 136
    add-int/lit8 p3, p3, 0x8

    .line 138
    invoke-virtual {p0, p3}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 141
    invoke-virtual {p0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 148
    iget p0, p1, Landroidx/media3/container/h$h;->l:F

    .line 150
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 153
    iget p0, p1, Landroidx/media3/container/h$h;->m:I

    .line 155
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->q0(I)Landroidx/media3/common/m0$b;

    .line 158
    iget p0, p1, Landroidx/media3/container/h$h;->b:I

    .line 160
    add-int/lit8 p0, p0, 0x1

    .line 162
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->r0(I)Landroidx/media3/common/m0$b;

    .line 165
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p2, p0}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 172
    invoke-virtual {p2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 175
    move-result-object p0

    .line 176
    return-object p0
.end method

.method private j(JIIJ)V
    .locals 8
    .annotation runtime Lxc/m;
        value = {
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 3
    iget-boolean v7, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 5
    move-wide v1, p1

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move-wide v5, p5

    .line 9
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/extractor/ts/q$a;->g(JIIJZ)V

    .line 12
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/q;->f:Z

    .line 14
    if-nez p1, :cond_0

    .line 16
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 18
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 21
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 23
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 26
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 28
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 31
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 33
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 36
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 38
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 41
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 15

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ts/q;->f()V

    .line 4
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->a()I

    .line 7
    move-result v1

    .line 8
    if-lez v1, :cond_5

    .line 10
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->g()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->j()I

    .line 17
    move-result v7

    .line 18
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 21
    move-result-object v8

    .line 22
    iget-wide v2, p0, Landroidx/media3/extractor/ts/q;->m:J

    .line 24
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->a()I

    .line 27
    move-result v4

    .line 28
    int-to-long v4, v4

    .line 29
    add-long/2addr v2, v4

    .line 30
    iput-wide v2, p0, Landroidx/media3/extractor/ts/q;->m:J

    .line 32
    iget-object v2, p0, Landroidx/media3/extractor/ts/q;->d:Landroidx/media3/extractor/a1;

    .line 34
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->a()I

    .line 37
    move-result v3

    .line 38
    move-object/from16 v9, p1

    .line 40
    invoke-interface {v2, v9, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 43
    :goto_0
    if-ge v1, v7, :cond_0

    .line 45
    iget-object v2, p0, Landroidx/media3/extractor/ts/q;->g:[Z

    .line 47
    invoke-static {v8, v1, v7, v2}, Landroidx/media3/container/h;->f([BII[Z)I

    .line 50
    move-result v2

    .line 51
    if-ne v2, v7, :cond_1

    .line 53
    invoke-direct {p0, v8, v1, v7}, Landroidx/media3/extractor/ts/q;->h([BII)V

    .line 56
    return-void

    .line 57
    :cond_1
    invoke-static {v8, v2}, Landroidx/media3/container/h;->j([BI)I

    .line 60
    move-result v10

    .line 61
    if-lez v2, :cond_2

    .line 63
    add-int/lit8 v3, v2, -0x1

    .line 65
    aget-byte v3, v8, v3

    .line 67
    if-nez v3, :cond_2

    .line 69
    add-int/lit8 v2, v2, -0x1

    .line 71
    const/4 v3, 0x4

    .line 72
    :goto_1
    move v11, v2

    .line 73
    move v12, v3

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    const/4 v3, 0x3

    .line 76
    goto :goto_1

    .line 77
    :goto_2
    sub-int v2, v11, v1

    .line 79
    if-lez v2, :cond_3

    .line 81
    invoke-direct {p0, v8, v1, v11}, Landroidx/media3/extractor/ts/q;->h([BII)V

    .line 84
    :cond_3
    sub-int v3, v7, v11

    .line 86
    iget-wide v4, p0, Landroidx/media3/extractor/ts/q;->m:J

    .line 88
    int-to-long v13, v3

    .line 89
    sub-long/2addr v4, v13

    .line 90
    if-gez v2, :cond_4

    .line 92
    neg-int v1, v2

    .line 93
    :goto_3
    move-wide v13, v4

    .line 94
    goto :goto_4

    .line 95
    :cond_4
    const/4 v1, 0x0

    .line 96
    goto :goto_3

    .line 97
    :goto_4
    iget-wide v5, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 99
    move-object v0, p0

    .line 100
    move v4, v1

    .line 101
    move-wide v1, v13

    .line 102
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/q;->g(JIIJ)V

    .line 105
    iget-wide v5, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 107
    move v4, v10

    .line 108
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/q;->j(JIIJ)V

    .line 111
    add-int v1, v11, v12

    .line 113
    goto :goto_0

    .line 114
    :cond_5
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/extractor/ts/q;->m:J

    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    iput-wide v0, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 12
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->g:[Z

    .line 14
    invoke-static {v0}, Landroidx/media3/container/h;->c([Z)V

    .line 17
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->h:Landroidx/media3/extractor/ts/w;

    .line 19
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 22
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->i:Landroidx/media3/extractor/ts/w;

    .line 24
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->j:Landroidx/media3/extractor/ts/w;

    .line 29
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 32
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->k:Landroidx/media3/extractor/ts/w;

    .line 34
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 37
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->l:Landroidx/media3/extractor/ts/w;

    .line 39
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 42
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 44
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/g0;->b()V

    .line 47
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 49
    if-eqz v0, :cond_0

    .line 51
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/q$a;->f()V

    .line 54
    :cond_0
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/ts/q;->c:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/media3/extractor/ts/q;->d:Landroidx/media3/extractor/a1;

    .line 21
    new-instance v1, Landroidx/media3/extractor/ts/q$a;

    .line 23
    invoke-direct {v1, v0}, Landroidx/media3/extractor/ts/q$a;-><init>(Landroidx/media3/extractor/a1;)V

    .line 26
    iput-object v1, p0, Landroidx/media3/extractor/ts/q;->e:Landroidx/media3/extractor/ts/q$a;

    .line 28
    iget-object v0, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 30
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/ts/g0;->d(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 33
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 14

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ts/q;->f()V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    iget-object p1, p0, Landroidx/media3/extractor/ts/q;->a:Landroidx/media3/extractor/ts/g0;

    .line 8
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/g0;->e()V

    .line 11
    iget-wide v1, p0, Landroidx/media3/extractor/ts/q;->m:J

    .line 13
    const/4 v4, 0x0

    .line 14
    iget-wide v5, p0, Landroidx/media3/extractor/ts/q;->n:J

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v0, p0

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/q;->g(JIIJ)V

    .line 21
    iget-wide v8, v0, Landroidx/media3/extractor/ts/q;->m:J

    .line 23
    const/16 v11, 0x30

    .line 25
    iget-wide v12, v0, Landroidx/media3/extractor/ts/q;->n:J

    .line 27
    const/4 v10, 0x0

    .line 28
    move-object v7, v0

    .line 29
    invoke-direct/range {v7 .. v13}, Landroidx/media3/extractor/ts/q;->j(JIIJ)V

    .line 32
    :cond_0
    return-void
.end method
