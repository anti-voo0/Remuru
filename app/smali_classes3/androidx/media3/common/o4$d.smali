.class public final Landroidx/media3/common/o4$d;
.super Ljava/lang/Object;
.source "Timeline.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/o4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# static fields
.field private static final A:Ljava/lang/String;

.field private static final B:Ljava/lang/String;

.field private static final C:Ljava/lang/String;

.field private static final D:Ljava/lang/String;

.field private static final E:Ljava/lang/String;

.field private static final F:Ljava/lang/String;

.field public static final q:Ljava/lang/Object;

.field private static final r:Ljava/lang/Object;

.field private static final s:Landroidx/media3/common/z0;

.field private static final t:Ljava/lang/String;

.field private static final u:Ljava/lang/String;

.field private static final v:Ljava/lang/String;

.field private static final w:Ljava/lang/String;

.field private static final x:Ljava/lang/String;

.field private static final y:Ljava/lang/String;

.field private static final z:Ljava/lang/String;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public c:Landroidx/media3/common/z0;

.field public d:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public e:J

.field public f:J

.field public g:J

.field public h:Z

.field public i:Z

.field public j:Landroidx/media3/common/z0$g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public k:Z

.field public l:J
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public m:J
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public n:I

.field public o:I

.field public p:J
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/common/o4$d;->q:Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/media3/common/o4$d;->r:Ljava/lang/Object;

    .line 15
    new-instance v0, Landroidx/media3/common/z0$c;

    .line 17
    invoke-direct {v0}, Landroidx/media3/common/z0$c;-><init>()V

    .line 20
    const-string v1, "androidx.media3.common.Timeline"

    .line 22
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->E(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 25
    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 27
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->M(Landroid/net/Uri;)Landroidx/media3/common/z0$c;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Landroidx/media3/common/o4$d;->s:Landroidx/media3/common/z0;

    .line 36
    const/4 v0, 0x1

    .line 37
    const/16 v1, 0x24

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Landroidx/media3/common/o4$d;->t:Ljava/lang/String;

    .line 45
    const/4 v0, 0x2

    .line 46
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Landroidx/media3/common/o4$d;->u:Ljava/lang/String;

    .line 52
    const/4 v0, 0x3

    .line 53
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Landroidx/media3/common/o4$d;->v:Ljava/lang/String;

    .line 59
    const/4 v0, 0x4

    .line 60
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    sput-object v0, Landroidx/media3/common/o4$d;->w:Ljava/lang/String;

    .line 66
    const/4 v0, 0x5

    .line 67
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Landroidx/media3/common/o4$d;->x:Ljava/lang/String;

    .line 73
    const/4 v0, 0x6

    .line 74
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    sput-object v0, Landroidx/media3/common/o4$d;->y:Ljava/lang/String;

    .line 80
    const/4 v0, 0x7

    .line 81
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Landroidx/media3/common/o4$d;->z:Ljava/lang/String;

    .line 87
    const/16 v0, 0x8

    .line 89
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Landroidx/media3/common/o4$d;->A:Ljava/lang/String;

    .line 95
    const/16 v0, 0x9

    .line 97
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    sput-object v0, Landroidx/media3/common/o4$d;->B:Ljava/lang/String;

    .line 103
    const/16 v0, 0xa

    .line 105
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 108
    move-result-object v0

    .line 109
    sput-object v0, Landroidx/media3/common/o4$d;->C:Ljava/lang/String;

    .line 111
    const/16 v0, 0xb

    .line 113
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    sput-object v0, Landroidx/media3/common/o4$d;->D:Ljava/lang/String;

    .line 119
    const/16 v0, 0xc

    .line 121
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 124
    move-result-object v0

    .line 125
    sput-object v0, Landroidx/media3/common/o4$d;->E:Ljava/lang/String;

    .line 127
    const/16 v0, 0xd

    .line 129
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    sput-object v0, Landroidx/media3/common/o4$d;->F:Ljava/lang/String;

    .line 135
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/media3/common/o4$d;->q:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 8
    sget-object v0, Landroidx/media3/common/o4$d;->s:Landroidx/media3/common/z0;

    .line 10
    iput-object v0, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 12
    return-void
.end method

.method public static a(Landroid/os/Bundle;)Landroidx/media3/common/o4$d;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/o4$d;->b(Landroid/os/Bundle;I)Landroidx/media3/common/o4$d;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static b(Landroid/os/Bundle;I)Landroidx/media3/common/o4$d;
    .locals 26
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Landroidx/media3/common/o4$d;->t:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    move/from16 v2, p1

    .line 13
    invoke-static {v1, v2}, Landroidx/media3/common/z0;->c(Landroid/os/Bundle;I)Landroidx/media3/common/z0;

    .line 16
    move-result-object v1

    .line 17
    :goto_0
    move-object v4, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    sget-object v1, Landroidx/media3/common/z0;->j:Landroidx/media3/common/z0;

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    sget-object v1, Landroidx/media3/common/o4$d;->u:Ljava/lang/String;

    .line 24
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 32
    move-result-wide v6

    .line 33
    sget-object v1, Landroidx/media3/common/o4$d;->v:Ljava/lang/String;

    .line 35
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 38
    move-result-wide v8

    .line 39
    sget-object v1, Landroidx/media3/common/o4$d;->w:Ljava/lang/String;

    .line 41
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 44
    move-result-wide v10

    .line 45
    sget-object v1, Landroidx/media3/common/o4$d;->x:Ljava/lang/String;

    .line 47
    const/4 v5, 0x0

    .line 48
    invoke-virtual {v0, v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 51
    move-result v12

    .line 52
    sget-object v1, Landroidx/media3/common/o4$d;->y:Ljava/lang/String;

    .line 54
    invoke-virtual {v0, v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 57
    move-result v13

    .line 58
    sget-object v1, Landroidx/media3/common/o4$d;->z:Ljava/lang/String;

    .line 60
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_1

    .line 66
    invoke-static {v1}, Landroidx/media3/common/z0$g;->b(Landroid/os/Bundle;)Landroidx/media3/common/z0$g;

    .line 69
    move-result-object v1

    .line 70
    :goto_2
    move-object v14, v1

    .line 71
    goto :goto_3

    .line 72
    :cond_1
    const/4 v1, 0x0

    .line 73
    goto :goto_2

    .line 74
    :goto_3
    sget-object v1, Landroidx/media3/common/o4$d;->A:Ljava/lang/String;

    .line 76
    invoke-virtual {v0, v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 79
    move-result v1

    .line 80
    sget-object v15, Landroidx/media3/common/o4$d;->B:Ljava/lang/String;

    .line 82
    move-wide/from16 v16, v6

    .line 84
    const-wide/16 v5, 0x0

    .line 86
    invoke-virtual {v0, v15, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 89
    move-result-wide v18

    .line 90
    sget-object v7, Landroidx/media3/common/o4$d;->C:Ljava/lang/String;

    .line 92
    invoke-virtual {v0, v7, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 95
    move-result-wide v2

    .line 96
    sget-object v7, Landroidx/media3/common/o4$d;->D:Ljava/lang/String;

    .line 98
    const/4 v15, 0x0

    .line 99
    invoke-virtual {v0, v7, v15}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 102
    move-result v7

    .line 103
    sget-object v5, Landroidx/media3/common/o4$d;->E:Ljava/lang/String;

    .line 105
    invoke-virtual {v0, v5, v15}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 108
    move-result v5

    .line 109
    sget-object v6, Landroidx/media3/common/o4$d;->F:Ljava/lang/String;

    .line 111
    move-wide/from16 v22, v2

    .line 113
    const-wide/16 v2, 0x0

    .line 115
    invoke-virtual {v0, v6, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 118
    move-result-wide v2

    .line 119
    move-wide/from16 v24, v18

    .line 121
    move/from16 v19, v7

    .line 123
    move-wide/from16 v6, v16

    .line 125
    move-wide/from16 v15, v24

    .line 127
    move-wide/from16 v17, v22

    .line 129
    move-wide/from16 v21, v2

    .line 131
    new-instance v2, Landroidx/media3/common/o4$d;

    .line 133
    invoke-direct {v2}, Landroidx/media3/common/o4$d;-><init>()V

    .line 136
    sget-object v3, Landroidx/media3/common/o4$d;->r:Ljava/lang/Object;

    .line 138
    move/from16 v20, v5

    .line 140
    const/4 v5, 0x0

    .line 141
    invoke-virtual/range {v2 .. v22}, Landroidx/media3/common/o4$d;->k(Ljava/lang/Object;Landroidx/media3/common/z0;Ljava/lang/Object;JJJZZLandroidx/media3/common/z0$g;JJIIJ)Landroidx/media3/common/o4$d;

    .line 144
    iput-boolean v1, v2, Landroidx/media3/common/o4$d;->k:Z

    .line 146
    return-object v2
.end method


# virtual methods
.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->g:J

    .line 3
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->G0(J)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->l:J

    .line 3
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->l:J

    .line 3
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/common/o4$d;

    .line 14
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 20
    goto/16 :goto_0

    .line 22
    :cond_1
    check-cast p1, Landroidx/media3/common/o4$d;

    .line 24
    iget-object v2, p0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 26
    iget-object v3, p1, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 28
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    iget-object v2, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 36
    iget-object v3, p1, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 38
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 44
    iget-object v2, p0, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 46
    iget-object v3, p1, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 48
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_2

    .line 54
    iget-object v2, p0, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 56
    iget-object v3, p1, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 58
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_2

    .line 64
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->e:J

    .line 66
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->e:J

    .line 68
    cmp-long v2, v2, v4

    .line 70
    if-nez v2, :cond_2

    .line 72
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->f:J

    .line 74
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->f:J

    .line 76
    cmp-long v2, v2, v4

    .line 78
    if-nez v2, :cond_2

    .line 80
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->g:J

    .line 82
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->g:J

    .line 84
    cmp-long v2, v2, v4

    .line 86
    if-nez v2, :cond_2

    .line 88
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->h:Z

    .line 90
    iget-boolean v3, p1, Landroidx/media3/common/o4$d;->h:Z

    .line 92
    if-ne v2, v3, :cond_2

    .line 94
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->i:Z

    .line 96
    iget-boolean v3, p1, Landroidx/media3/common/o4$d;->i:Z

    .line 98
    if-ne v2, v3, :cond_2

    .line 100
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->k:Z

    .line 102
    iget-boolean v3, p1, Landroidx/media3/common/o4$d;->k:Z

    .line 104
    if-ne v2, v3, :cond_2

    .line 106
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->l:J

    .line 108
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->l:J

    .line 110
    cmp-long v2, v2, v4

    .line 112
    if-nez v2, :cond_2

    .line 114
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->m:J

    .line 116
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->m:J

    .line 118
    cmp-long v2, v2, v4

    .line 120
    if-nez v2, :cond_2

    .line 122
    iget v2, p0, Landroidx/media3/common/o4$d;->n:I

    .line 124
    iget v3, p1, Landroidx/media3/common/o4$d;->n:I

    .line 126
    if-ne v2, v3, :cond_2

    .line 128
    iget v2, p0, Landroidx/media3/common/o4$d;->o:I

    .line 130
    iget v3, p1, Landroidx/media3/common/o4$d;->o:I

    .line 132
    if-ne v2, v3, :cond_2

    .line 134
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->p:J

    .line 136
    iget-wide v4, p1, Landroidx/media3/common/o4$d;->p:J

    .line 138
    cmp-long p1, v2, v4

    .line 140
    if-nez p1, :cond_2

    .line 142
    return v0

    .line 143
    :cond_2
    :goto_0
    return v1
.end method

.method public f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->m:J

    .line 3
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->m:J

    .line 3
    return-wide v0
.end method

.method public h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->p:J

    .line 3
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 11
    iget-object v1, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 13
    invoke-virtual {v1}, Landroidx/media3/common/z0;->hashCode()I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 20
    iget-object v0, p0, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 25
    move v0, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 30
    move-result v0

    .line 31
    :goto_0
    add-int/2addr v1, v0

    .line 32
    mul-int/lit8 v1, v1, 0x1f

    .line 34
    iget-object v0, p0, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 36
    if-nez v0, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/z0$g;->hashCode()I

    .line 42
    move-result v2

    .line 43
    :goto_1
    add-int/2addr v1, v2

    .line 44
    mul-int/lit8 v1, v1, 0x1f

    .line 46
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->e:J

    .line 48
    const/16 v0, 0x20

    .line 50
    ushr-long v4, v2, v0

    .line 52
    xor-long/2addr v2, v4

    .line 53
    long-to-int v2, v2

    .line 54
    add-int/2addr v1, v2

    .line 55
    mul-int/lit8 v1, v1, 0x1f

    .line 57
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->f:J

    .line 59
    ushr-long v4, v2, v0

    .line 61
    xor-long/2addr v2, v4

    .line 62
    long-to-int v2, v2

    .line 63
    add-int/2addr v1, v2

    .line 64
    mul-int/lit8 v1, v1, 0x1f

    .line 66
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->g:J

    .line 68
    ushr-long v4, v2, v0

    .line 70
    xor-long/2addr v2, v4

    .line 71
    long-to-int v2, v2

    .line 72
    add-int/2addr v1, v2

    .line 73
    mul-int/lit8 v1, v1, 0x1f

    .line 75
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->h:Z

    .line 77
    add-int/2addr v1, v2

    .line 78
    mul-int/lit8 v1, v1, 0x1f

    .line 80
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->i:Z

    .line 82
    add-int/2addr v1, v2

    .line 83
    mul-int/lit8 v1, v1, 0x1f

    .line 85
    iget-boolean v2, p0, Landroidx/media3/common/o4$d;->k:Z

    .line 87
    add-int/2addr v1, v2

    .line 88
    mul-int/lit8 v1, v1, 0x1f

    .line 90
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->l:J

    .line 92
    ushr-long v4, v2, v0

    .line 94
    xor-long/2addr v2, v4

    .line 95
    long-to-int v2, v2

    .line 96
    add-int/2addr v1, v2

    .line 97
    mul-int/lit8 v1, v1, 0x1f

    .line 99
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->m:J

    .line 101
    ushr-long v4, v2, v0

    .line 103
    xor-long/2addr v2, v4

    .line 104
    long-to-int v2, v2

    .line 105
    add-int/2addr v1, v2

    .line 106
    mul-int/lit8 v1, v1, 0x1f

    .line 108
    iget v2, p0, Landroidx/media3/common/o4$d;->n:I

    .line 110
    add-int/2addr v1, v2

    .line 111
    mul-int/lit8 v1, v1, 0x1f

    .line 113
    iget v2, p0, Landroidx/media3/common/o4$d;->o:I

    .line 115
    add-int/2addr v1, v2

    .line 116
    mul-int/lit8 v1, v1, 0x1f

    .line 118
    iget-wide v2, p0, Landroidx/media3/common/o4$d;->p:J

    .line 120
    ushr-long v4, v2, v0

    .line 122
    xor-long/2addr v2, v4

    .line 123
    long-to-int v0, v2

    .line 124
    add-int/2addr v1, v0

    .line 125
    return v1
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/o4$d;->p:J

    .line 3
    return-wide v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public k(Ljava/lang/Object;Landroidx/media3/common/z0;Ljava/lang/Object;JJJZZLandroidx/media3/common/z0$g;JJIIJ)Landroidx/media3/common/o4$d;
    .locals 0
    .param p2    # Landroidx/media3/common/z0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p12    # Landroidx/media3/common/z0$g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move-object p1, p2

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object p1, Landroidx/media3/common/o4$d;->s:Landroidx/media3/common/z0;

    .line 9
    :goto_0
    iput-object p1, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 11
    if-eqz p2, :cond_1

    .line 13
    iget-object p1, p2, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 15
    if-eqz p1, :cond_1

    .line 17
    iget-object p1, p1, Landroidx/media3/common/z0$h;->i:Ljava/lang/Object;

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_1
    iput-object p1, p0, Landroidx/media3/common/o4$d;->b:Ljava/lang/Object;

    .line 23
    iput-object p3, p0, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 25
    iput-wide p4, p0, Landroidx/media3/common/o4$d;->e:J

    .line 27
    iput-wide p6, p0, Landroidx/media3/common/o4$d;->f:J

    .line 29
    iput-wide p8, p0, Landroidx/media3/common/o4$d;->g:J

    .line 31
    iput-boolean p10, p0, Landroidx/media3/common/o4$d;->h:Z

    .line 33
    iput-boolean p11, p0, Landroidx/media3/common/o4$d;->i:Z

    .line 35
    iput-object p12, p0, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 37
    iput-wide p13, p0, Landroidx/media3/common/o4$d;->l:J

    .line 39
    move-wide p1, p15

    .line 40
    iput-wide p1, p0, Landroidx/media3/common/o4$d;->m:J

    .line 42
    move/from16 p1, p17

    .line 44
    iput p1, p0, Landroidx/media3/common/o4$d;->n:I

    .line 46
    move/from16 p1, p18

    .line 48
    iput p1, p0, Landroidx/media3/common/o4$d;->o:I

    .line 50
    move-wide/from16 p1, p19

    .line 52
    iput-wide p1, p0, Landroidx/media3/common/o4$d;->p:J

    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, Landroidx/media3/common/o4$d;->k:Z

    .line 57
    return-object p0
.end method

.method public l()Landroid/os/Bundle;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/o4$d;->m(I)Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m(I)Landroid/os/Bundle;
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget-object v1, Landroidx/media3/common/z0;->j:Landroidx/media3/common/z0;

    .line 8
    iget-object v2, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 10
    invoke-virtual {v1, v2}, Landroidx/media3/common/z0;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    sget-object v1, Landroidx/media3/common/o4$d;->t:Ljava/lang/String;

    .line 18
    iget-object v2, p0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 20
    invoke-virtual {v2, p1}, Landroidx/media3/common/z0;->g(I)Landroid/os/Bundle;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 27
    :cond_0
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->e:J

    .line 29
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    cmp-long p1, v1, v3

    .line 36
    if-eqz p1, :cond_1

    .line 38
    sget-object p1, Landroidx/media3/common/o4$d;->u:Ljava/lang/String;

    .line 40
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 43
    :cond_1
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->f:J

    .line 45
    cmp-long p1, v1, v3

    .line 47
    if-eqz p1, :cond_2

    .line 49
    sget-object p1, Landroidx/media3/common/o4$d;->v:Ljava/lang/String;

    .line 51
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 54
    :cond_2
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->g:J

    .line 56
    cmp-long p1, v1, v3

    .line 58
    if-eqz p1, :cond_3

    .line 60
    sget-object p1, Landroidx/media3/common/o4$d;->w:Ljava/lang/String;

    .line 62
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 65
    :cond_3
    iget-boolean p1, p0, Landroidx/media3/common/o4$d;->h:Z

    .line 67
    if-eqz p1, :cond_4

    .line 69
    sget-object v1, Landroidx/media3/common/o4$d;->x:Ljava/lang/String;

    .line 71
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 74
    :cond_4
    iget-boolean p1, p0, Landroidx/media3/common/o4$d;->i:Z

    .line 76
    if-eqz p1, :cond_5

    .line 78
    sget-object v1, Landroidx/media3/common/o4$d;->y:Ljava/lang/String;

    .line 80
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 83
    :cond_5
    iget-object p1, p0, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 85
    if-eqz p1, :cond_6

    .line 87
    sget-object v1, Landroidx/media3/common/o4$d;->z:Ljava/lang/String;

    .line 89
    invoke-virtual {p1}, Landroidx/media3/common/z0$g;->c()Landroid/os/Bundle;

    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 96
    :cond_6
    iget-boolean p1, p0, Landroidx/media3/common/o4$d;->k:Z

    .line 98
    if-eqz p1, :cond_7

    .line 100
    sget-object v1, Landroidx/media3/common/o4$d;->A:Ljava/lang/String;

    .line 102
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 105
    :cond_7
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->l:J

    .line 107
    const-wide/16 v5, 0x0

    .line 109
    cmp-long p1, v1, v5

    .line 111
    if-eqz p1, :cond_8

    .line 113
    sget-object p1, Landroidx/media3/common/o4$d;->B:Ljava/lang/String;

    .line 115
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 118
    :cond_8
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->m:J

    .line 120
    cmp-long p1, v1, v3

    .line 122
    if-eqz p1, :cond_9

    .line 124
    sget-object p1, Landroidx/media3/common/o4$d;->C:Ljava/lang/String;

    .line 126
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 129
    :cond_9
    iget p1, p0, Landroidx/media3/common/o4$d;->n:I

    .line 131
    if-eqz p1, :cond_a

    .line 133
    sget-object v1, Landroidx/media3/common/o4$d;->D:Ljava/lang/String;

    .line 135
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 138
    :cond_a
    iget p1, p0, Landroidx/media3/common/o4$d;->o:I

    .line 140
    if-eqz p1, :cond_b

    .line 142
    sget-object v1, Landroidx/media3/common/o4$d;->E:Ljava/lang/String;

    .line 144
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 147
    :cond_b
    iget-wide v1, p0, Landroidx/media3/common/o4$d;->p:J

    .line 149
    cmp-long p1, v1, v5

    .line 151
    if-eqz p1, :cond_c

    .line 153
    sget-object p1, Landroidx/media3/common/o4$d;->F:Ljava/lang/String;

    .line 155
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 158
    :cond_c
    return-object v0
.end method
