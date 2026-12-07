.class public final Landroidx/media3/exoplayer/h$a;
.super Ljava/lang/Object;
.source "DefaultLoadControl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/upstream/i;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:I

.field private l:Z

.field private m:Z

.field private n:I

.field private o:Z

.field private p:Z

.field private q:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/h$a;->a:Ljava/util/HashMap;

    .line 11
    sget-object v1, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 13
    iget-object v1, v1, Landroidx/media3/exoplayer/analytics/j4;->a:Ljava/lang/String;

    .line 15
    const/high16 v2, 0x8980000

    .line 17
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    const v0, 0xc350

    .line 27
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->c:I

    .line 29
    const/16 v1, 0x3e8

    .line 31
    iput v1, p0, Landroidx/media3/exoplayer/h$a;->d:I

    .line 33
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->e:I

    .line 35
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->f:I

    .line 37
    iput v1, p0, Landroidx/media3/exoplayer/h$a;->g:I

    .line 39
    iput v1, p0, Landroidx/media3/exoplayer/h$a;->h:I

    .line 41
    const/16 v0, 0x7d0

    .line 43
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->i:I

    .line 45
    iput v1, p0, Landroidx/media3/exoplayer/h$a;->j:I

    .line 47
    const/4 v0, -0x1

    .line 48
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->k:I

    .line 50
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->l:Z

    .line 53
    const/4 v1, 0x1

    .line 54
    iput-boolean v1, p0, Landroidx/media3/exoplayer/h$a;->m:Z

    .line 56
    iput v0, p0, Landroidx/media3/exoplayer/h$a;->n:I

    .line 58
    iput-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->o:Z

    .line 60
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/h;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 5
    const/4 v2, 0x1

    .line 6
    xor-int/2addr v1, v2

    .line 7
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 10
    iput-boolean v2, v0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 12
    iget-object v1, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/upstream/i;

    .line 14
    if-nez v1, :cond_0

    .line 16
    new-instance v1, Landroidx/media3/exoplayer/upstream/i;

    .line 18
    const/4 v3, 0x0

    .line 19
    const/high16 v4, 0x10000

    .line 21
    invoke-direct {v1, v2, v4, v3}, Landroidx/media3/exoplayer/upstream/i;-><init>(ZII)V

    .line 24
    iput-object v1, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/upstream/i;

    .line 26
    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 36
    iget v1, v0, Landroidx/media3/exoplayer/h$a;->c:I

    .line 38
    iput v1, v0, Landroidx/media3/exoplayer/h$a;->d:I

    .line 40
    iget v1, v0, Landroidx/media3/exoplayer/h$a;->e:I

    .line 42
    iput v1, v0, Landroidx/media3/exoplayer/h$a;->f:I

    .line 44
    iget v1, v0, Landroidx/media3/exoplayer/h$a;->g:I

    .line 46
    iput v1, v0, Landroidx/media3/exoplayer/h$a;->h:I

    .line 48
    iget v1, v0, Landroidx/media3/exoplayer/h$a;->i:I

    .line 50
    iput v1, v0, Landroidx/media3/exoplayer/h$a;->j:I

    .line 52
    iget-boolean v1, v0, Landroidx/media3/exoplayer/h$a;->l:Z

    .line 54
    iput-boolean v1, v0, Landroidx/media3/exoplayer/h$a;->m:Z

    .line 56
    :cond_1
    new-instance v2, Landroidx/media3/exoplayer/h;

    .line 58
    iget-object v3, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/upstream/i;

    .line 60
    iget v4, v0, Landroidx/media3/exoplayer/h$a;->c:I

    .line 62
    iget v5, v0, Landroidx/media3/exoplayer/h$a;->d:I

    .line 64
    iget v6, v0, Landroidx/media3/exoplayer/h$a;->e:I

    .line 66
    iget v7, v0, Landroidx/media3/exoplayer/h$a;->f:I

    .line 68
    iget v8, v0, Landroidx/media3/exoplayer/h$a;->g:I

    .line 70
    iget v9, v0, Landroidx/media3/exoplayer/h$a;->h:I

    .line 72
    iget v10, v0, Landroidx/media3/exoplayer/h$a;->i:I

    .line 74
    iget v11, v0, Landroidx/media3/exoplayer/h$a;->j:I

    .line 76
    iget v12, v0, Landroidx/media3/exoplayer/h$a;->k:I

    .line 78
    iget-boolean v13, v0, Landroidx/media3/exoplayer/h$a;->l:Z

    .line 80
    iget-boolean v14, v0, Landroidx/media3/exoplayer/h$a;->m:Z

    .line 82
    iget v15, v0, Landroidx/media3/exoplayer/h$a;->n:I

    .line 84
    iget-boolean v1, v0, Landroidx/media3/exoplayer/h$a;->o:Z

    .line 86
    move/from16 v16, v1

    .line 88
    iget-object v1, v0, Landroidx/media3/exoplayer/h$a;->a:Ljava/util/HashMap;

    .line 90
    move-object/from16 v17, v1

    .line 92
    invoke-direct/range {v2 .. v17}, Landroidx/media3/exoplayer/h;-><init>(Landroidx/media3/exoplayer/upstream/i;IIIIIIIIIZZIZLjava/util/Map;)V

    .line 95
    return-object v2
.end method

.method public b(Landroidx/media3/exoplayer/upstream/i;)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/upstream/i;

    .line 10
    return-object p0
.end method

.method public c(IZ)Landroidx/media3/exoplayer/h$a;
    .locals 3
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    const-string v0, "backBufferDurationMs"

    .line 10
    const-string v1, "0"

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p1, v2, v0, v1}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->n:I

    .line 18
    iput-boolean p2, p0, Landroidx/media3/exoplayer/h$a;->o:Z

    .line 20
    return-object p0
.end method

.method public d(IIII)Landroidx/media3/exoplayer/h$a;
    .locals 4
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    const/4 v0, 0x0

    .line 9
    const-string v1, "bufferForPlaybackMs"

    .line 11
    const-string v2, "0"

    .line 13
    invoke-static {p3, v0, v1, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 16
    const-string v3, "bufferForPlaybackAfterRebufferMs"

    .line 18
    invoke-static {p4, v0, v3, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 21
    const-string v0, "minBufferMs"

    .line 23
    invoke-static {p1, p3, v0, v1}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 26
    invoke-static {p1, p4, v0, v3}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 29
    const-string v1, "maxBufferMs"

    .line 31
    invoke-static {p2, p1, v1, v0}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 34
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->c:I

    .line 36
    iput p2, p0, Landroidx/media3/exoplayer/h$a;->e:I

    .line 38
    iput p3, p0, Landroidx/media3/exoplayer/h$a;->g:I

    .line 40
    iput p4, p0, Landroidx/media3/exoplayer/h$a;->i:I

    .line 42
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->d:I

    .line 44
    iput p2, p0, Landroidx/media3/exoplayer/h$a;->f:I

    .line 46
    iput p3, p0, Landroidx/media3/exoplayer/h$a;->h:I

    .line 48
    iput p4, p0, Landroidx/media3/exoplayer/h$a;->j:I

    .line 50
    iget-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 52
    if-nez p1, :cond_0

    .line 54
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 58
    :cond_0
    return-object p0
.end method

.method public e(IIII)Landroidx/media3/exoplayer/h$a;
    .locals 4
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    const/4 v0, 0x0

    .line 9
    const-string v1, "bufferForPlaybackMs"

    .line 11
    const-string v2, "0"

    .line 13
    invoke-static {p3, v0, v1, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 16
    const-string v3, "bufferForPlaybackAfterRebufferMs"

    .line 18
    invoke-static {p4, v0, v3, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 21
    const-string v0, "minBufferMs"

    .line 23
    invoke-static {p1, p3, v0, v1}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 26
    invoke-static {p1, p4, v0, v3}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 29
    const-string v1, "maxBufferMs"

    .line 31
    invoke-static {p2, p1, v1, v0}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 34
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->d:I

    .line 36
    iput p2, p0, Landroidx/media3/exoplayer/h$a;->f:I

    .line 38
    iput p3, p0, Landroidx/media3/exoplayer/h$a;->h:I

    .line 40
    iput p4, p0, Landroidx/media3/exoplayer/h$a;->j:I

    .line 42
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 46
    return-object p0
.end method

.method public f(IIII)Landroidx/media3/exoplayer/h$a;
    .locals 4
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    const/4 v0, 0x0

    .line 9
    const-string v1, "bufferForPlaybackMs"

    .line 11
    const-string v2, "0"

    .line 13
    invoke-static {p3, v0, v1, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 16
    const-string v3, "bufferForPlaybackAfterRebufferMs"

    .line 18
    invoke-static {p4, v0, v3, v2}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 21
    const-string v0, "minBufferMs"

    .line 23
    invoke-static {p1, p3, v0, v1}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 26
    invoke-static {p1, p4, v0, v3}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 29
    const-string v1, "maxBufferMs"

    .line 31
    invoke-static {p2, p1, v1, v0}, Landroidx/media3/exoplayer/h;->a(IILjava/lang/String;Ljava/lang/String;)V

    .line 34
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->c:I

    .line 36
    iput p2, p0, Landroidx/media3/exoplayer/h$a;->e:I

    .line 38
    iput p3, p0, Landroidx/media3/exoplayer/h$a;->g:I

    .line 40
    iput p4, p0, Landroidx/media3/exoplayer/h$a;->i:I

    .line 42
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 46
    return-object p0
.end method

.method public g(Ljava/lang/String;I)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/h$a;->a:Ljava/util/HashMap;

    .line 10
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    return-object p0
.end method

.method public h(Z)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/h$a;->l:Z

    .line 10
    iput-boolean p1, p0, Landroidx/media3/exoplayer/h$a;->m:Z

    .line 12
    iget-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 14
    if-nez p1, :cond_0

    .line 16
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 20
    :cond_0
    return-object p0
.end method

.method public i(Z)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/h$a;->m:Z

    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 14
    return-object p0
.end method

.method public j(Z)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/h$a;->l:Z

    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->q:Ljava/lang/Boolean;

    .line 14
    return-object p0
.end method

.method public k(I)Landroidx/media3/exoplayer/h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/h$a;->p:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput p1, p0, Landroidx/media3/exoplayer/h$a;->k:I

    .line 10
    return-object p0
.end method
