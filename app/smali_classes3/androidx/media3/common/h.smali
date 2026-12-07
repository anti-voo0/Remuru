.class public final Landroidx/media3/common/h;
.super Ljava/lang/Object;
.source "AudioAttributes.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/h$e;,
        Landroidx/media3/common/h$d;,
        Landroidx/media3/common/h$b;,
        Landroidx/media3/common/h$c;
    }
.end annotation


# static fields
.field public static final i:Landroidx/media3/common/h;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Z
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final g:Z
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field private h:Landroid/media/AudioAttributes;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/h$e;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/h$e;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroidx/media3/common/h$e;->a()Landroidx/media3/common/h;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {v0}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/common/h;->j:Ljava/lang/String;

    .line 19
    const/4 v0, 0x1

    .line 20
    const/16 v1, 0x24

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Landroidx/media3/common/h;->k:Ljava/lang/String;

    .line 28
    const/4 v0, 0x2

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Landroidx/media3/common/h;->l:Ljava/lang/String;

    .line 35
    const/4 v0, 0x3

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Landroidx/media3/common/h;->m:Ljava/lang/String;

    .line 42
    const/4 v0, 0x4

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Landroidx/media3/common/h;->n:Ljava/lang/String;

    .line 49
    const/4 v0, 0x5

    .line 50
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Landroidx/media3/common/h;->o:Ljava/lang/String;

    .line 56
    const/4 v0, 0x6

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Landroidx/media3/common/h;->p:Ljava/lang/String;

    .line 63
    return-void
.end method

.method private constructor <init>(IIIIIZZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/media3/common/h;->a:I

    .line 4
    iput p2, p0, Landroidx/media3/common/h;->b:I

    .line 5
    iput p3, p0, Landroidx/media3/common/h;->c:I

    .line 6
    iput p4, p0, Landroidx/media3/common/h;->d:I

    .line 7
    iput p5, p0, Landroidx/media3/common/h;->e:I

    .line 8
    iput-boolean p6, p0, Landroidx/media3/common/h;->f:Z

    .line 9
    iput-boolean p7, p0, Landroidx/media3/common/h;->g:Z

    return-void
.end method

.method synthetic constructor <init>(IIIIIZZLandroidx/media3/common/h$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/media3/common/h;-><init>(IIIIIZZ)V

    return-void
.end method

.method public static a(Landroid/os/Bundle;)Landroidx/media3/common/h;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/h$e;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/h$e;-><init>()V

    .line 6
    sget-object v1, Landroidx/media3/common/h;->j:Ljava/lang/String;

    .line 8
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->c(I)Landroidx/media3/common/h$e;

    .line 21
    :cond_0
    sget-object v1, Landroidx/media3/common/h;->k:Ljava/lang/String;

    .line 23
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->d(I)Landroidx/media3/common/h$e;

    .line 36
    :cond_1
    sget-object v1, Landroidx/media3/common/h;->l:Ljava/lang/String;

    .line 38
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 44
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->h(I)Landroidx/media3/common/h$e;

    .line 51
    :cond_2
    sget-object v1, Landroidx/media3/common/h;->m:Ljava/lang/String;

    .line 53
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 59
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 62
    move-result v1

    .line 63
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->b(I)Landroidx/media3/common/h$e;

    .line 66
    :cond_3
    sget-object v1, Landroidx/media3/common/h;->n:Ljava/lang/String;

    .line 68
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_4

    .line 74
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 77
    move-result v1

    .line 78
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->g(I)Landroidx/media3/common/h$e;

    .line 81
    :cond_4
    sget-object v1, Landroidx/media3/common/h;->o:Ljava/lang/String;

    .line 83
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_5

    .line 89
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 92
    move-result v1

    .line 93
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->f(Z)Landroidx/media3/common/h$e;

    .line 96
    :cond_5
    sget-object v1, Landroidx/media3/common/h;->p:Ljava/lang/String;

    .line 98
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_6

    .line 104
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 107
    move-result p0

    .line 108
    invoke-virtual {v0, p0}, Landroidx/media3/common/h$e;->e(Z)Landroidx/media3/common/h$e;

    .line 111
    :cond_6
    invoke-virtual {v0}, Landroidx/media3/common/h$e;->a()Landroidx/media3/common/h;

    .line 114
    move-result-object p0

    .line 115
    return-object p0
.end method

.method public static b(Landroid/media/AudioAttributes;)Landroidx/media3/common/h;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/h$e;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/h$e;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroid/media/AudioAttributes;->getContentType()I

    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->c(I)Landroidx/media3/common/h$e;

    .line 13
    invoke-virtual {p0}, Landroid/media/AudioAttributes;->getFlags()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->d(I)Landroidx/media3/common/h$e;

    .line 20
    invoke-virtual {p0}, Landroid/media/AudioAttributes;->getUsage()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->h(I)Landroidx/media3/common/h$e;

    .line 27
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    const/16 v2, 0x1d

    .line 31
    if-lt v1, v2, :cond_0

    .line 33
    invoke-static {p0}, Landroidx/media3/common/d;->a(Landroid/media/AudioAttributes;)I

    .line 36
    move-result v2

    .line 37
    invoke-virtual {v0, v2}, Landroidx/media3/common/h$e;->b(I)Landroidx/media3/common/h$e;

    .line 40
    invoke-static {p0}, Landroidx/media3/common/e;->a(Landroid/media/AudioAttributes;)Z

    .line 43
    move-result v2

    .line 44
    invoke-virtual {v0, v2}, Landroidx/media3/common/h$e;->e(Z)Landroidx/media3/common/h$e;

    .line 47
    :cond_0
    const/16 v2, 0x20

    .line 49
    if-lt v1, v2, :cond_1

    .line 51
    invoke-static {p0}, Landroidx/media3/common/f;->a(Landroid/media/AudioAttributes;)I

    .line 54
    move-result v1

    .line 55
    invoke-virtual {v0, v1}, Landroidx/media3/common/h$e;->g(I)Landroidx/media3/common/h$e;

    .line 58
    invoke-static {p0}, Landroidx/media3/common/g;->a(Landroid/media/AudioAttributes;)Z

    .line 61
    move-result p0

    .line 62
    invoke-virtual {v0, p0}, Landroidx/media3/common/h$e;->f(Z)Landroidx/media3/common/h$e;

    .line 65
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/h$e;->a()Landroidx/media3/common/h;

    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method private f()I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Landroid/media/AudioAttributes;->getVolumeControlStream()I

    .line 9
    move-result v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    return v0

    .line 15
    :cond_0
    return v1

    .line 16
    :catch_0
    return v0
.end method


# virtual methods
.method public c()Landroidx/media3/common/h$d;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/h$d;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, Landroidx/media3/common/h$d;-><init>(Landroid/media/AudioAttributes;Landroidx/media3/common/h$a;)V

    .line 11
    return-object v0
.end method

.method public d()Landroid/media/AudioAttributes;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/h;->h:Landroid/media/AudioAttributes;

    .line 3
    if-nez v0, :cond_2

    .line 5
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    .line 7
    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 10
    iget v1, p0, Landroidx/media3/common/h;->a:I

    .line 12
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Landroidx/media3/common/h;->b:I

    .line 18
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    .line 21
    move-result-object v0

    .line 22
    iget v1, p0, Landroidx/media3/common/h;->c:I

    .line 24
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 27
    move-result-object v0

    .line 28
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    const/16 v2, 0x1d

    .line 32
    if-lt v1, v2, :cond_0

    .line 34
    iget v2, p0, Landroidx/media3/common/h;->d:I

    .line 36
    invoke-static {v0, v2}, Landroidx/media3/common/j;->a(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 39
    iget-boolean v2, p0, Landroidx/media3/common/h;->g:Z

    .line 41
    invoke-static {v0, v2}, Landroidx/media3/common/i;->a(Landroid/media/AudioAttributes$Builder;Z)Landroid/media/AudioAttributes$Builder;

    .line 44
    :cond_0
    const/16 v2, 0x20

    .line 46
    if-lt v1, v2, :cond_1

    .line 48
    iget v1, p0, Landroidx/media3/common/h;->e:I

    .line 50
    invoke-static {v0, v1}, Landroidx/media3/common/l;->a(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 53
    iget-boolean v1, p0, Landroidx/media3/common/h;->f:Z

    .line 55
    invoke-static {v0, v1}, Landroidx/media3/common/k;->a(Landroid/media/AudioAttributes$Builder;Z)Landroid/media/AudioAttributes$Builder;

    .line 58
    :cond_1
    invoke-virtual {v0}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Landroidx/media3/common/h;->h:Landroid/media/AudioAttributes;

    .line 64
    :cond_2
    iget-object v0, p0, Landroidx/media3/common/h;->h:Landroid/media/AudioAttributes;

    .line 66
    return-object v0
.end method

.method public e()I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/h;->f()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    const-class v3, Landroidx/media3/common/h;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/common/h;

    .line 19
    iget v2, p0, Landroidx/media3/common/h;->a:I

    .line 21
    iget v3, p1, Landroidx/media3/common/h;->a:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget v2, p0, Landroidx/media3/common/h;->b:I

    .line 27
    iget v3, p1, Landroidx/media3/common/h;->b:I

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    iget v2, p0, Landroidx/media3/common/h;->c:I

    .line 33
    iget v3, p1, Landroidx/media3/common/h;->c:I

    .line 35
    if-ne v2, v3, :cond_2

    .line 37
    iget v2, p0, Landroidx/media3/common/h;->d:I

    .line 39
    iget v3, p1, Landroidx/media3/common/h;->d:I

    .line 41
    if-ne v2, v3, :cond_2

    .line 43
    iget v2, p0, Landroidx/media3/common/h;->e:I

    .line 45
    iget v3, p1, Landroidx/media3/common/h;->e:I

    .line 47
    if-ne v2, v3, :cond_2

    .line 49
    iget-boolean v2, p0, Landroidx/media3/common/h;->f:Z

    .line 51
    iget-boolean v3, p1, Landroidx/media3/common/h;->f:Z

    .line 53
    if-ne v2, v3, :cond_2

    .line 55
    iget-boolean v2, p0, Landroidx/media3/common/h;->g:Z

    .line 57
    iget-boolean p1, p1, Landroidx/media3/common/h;->g:Z

    .line 59
    if-ne v2, p1, :cond_2

    .line 61
    return v0

    .line 62
    :cond_2
    :goto_0
    return v1
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/h;->f()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public h()Landroid/os/Bundle;
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget v1, p0, Landroidx/media3/common/h;->a:I

    .line 8
    if-eqz v1, :cond_0

    .line 10
    sget-object v2, Landroidx/media3/common/h;->j:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    :cond_0
    iget v1, p0, Landroidx/media3/common/h;->b:I

    .line 17
    if-eqz v1, :cond_1

    .line 19
    sget-object v2, Landroidx/media3/common/h;->k:Ljava/lang/String;

    .line 21
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    :cond_1
    iget v1, p0, Landroidx/media3/common/h;->c:I

    .line 26
    const/4 v2, 0x1

    .line 27
    if-eq v1, v2, :cond_2

    .line 29
    sget-object v3, Landroidx/media3/common/h;->l:Ljava/lang/String;

    .line 31
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    :cond_2
    iget v1, p0, Landroidx/media3/common/h;->d:I

    .line 36
    if-eq v1, v2, :cond_3

    .line 38
    sget-object v2, Landroidx/media3/common/h;->m:Ljava/lang/String;

    .line 40
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 43
    :cond_3
    iget v1, p0, Landroidx/media3/common/h;->e:I

    .line 45
    if-eqz v1, :cond_4

    .line 47
    sget-object v2, Landroidx/media3/common/h;->n:Ljava/lang/String;

    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 52
    :cond_4
    iget-boolean v1, p0, Landroidx/media3/common/h;->f:Z

    .line 54
    if-eqz v1, :cond_5

    .line 56
    sget-object v2, Landroidx/media3/common/h;->o:Ljava/lang/String;

    .line 58
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 61
    :cond_5
    iget-boolean v1, p0, Landroidx/media3/common/h;->g:Z

    .line 63
    if-nez v1, :cond_6

    .line 65
    sget-object v2, Landroidx/media3/common/h;->p:Ljava/lang/String;

    .line 67
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 70
    :cond_6
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x20f

    .line 3
    iget v1, p0, Landroidx/media3/common/h;->a:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    iget v1, p0, Landroidx/media3/common/h;->b:I

    .line 10
    add-int/2addr v0, v1

    .line 11
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    iget v1, p0, Landroidx/media3/common/h;->c:I

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    iget v1, p0, Landroidx/media3/common/h;->d:I

    .line 20
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    iget v1, p0, Landroidx/media3/common/h;->e:I

    .line 25
    add-int/2addr v0, v1

    .line 26
    mul-int/lit8 v0, v0, 0x1f

    .line 28
    iget-boolean v1, p0, Landroidx/media3/common/h;->f:Z

    .line 30
    add-int/2addr v0, v1

    .line 31
    mul-int/lit8 v0, v0, 0x1f

    .line 33
    iget-boolean v1, p0, Landroidx/media3/common/h;->g:Z

    .line 35
    add-int/2addr v0, v1

    .line 36
    return v0
.end method
