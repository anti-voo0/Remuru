.class public final Landroidx/media3/common/e0;
.super Ljava/lang/Object;
.source "DeviceInfo.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/e0$b;,
        Landroidx/media3/common/e0$c;
    }
.end annotation


# static fields
.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static final g:Landroidx/media3/common/e0;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation
.end field

.field public final c:I
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation
.end field

.field public final d:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/e0$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/media3/common/e0$b;-><init>(I)V

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/e0$b;->e()Landroidx/media3/common/e0;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Landroidx/media3/common/e0;->g:Landroidx/media3/common/e0;

    .line 13
    invoke-static {v1}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/common/e0;->h:Ljava/lang/String;

    .line 19
    const/4 v0, 0x1

    .line 20
    const/16 v1, 0x24

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Landroidx/media3/common/e0;->i:Ljava/lang/String;

    .line 28
    const/4 v0, 0x2

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Landroidx/media3/common/e0;->j:Ljava/lang/String;

    .line 35
    const/4 v0, 0x3

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Landroidx/media3/common/e0;->k:Ljava/lang/String;

    .line 42
    return-void
.end method

.method public constructor <init>(III)V
    .locals 1
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/common/e0$b;

    invoke-direct {v0, p1}, Landroidx/media3/common/e0$b;-><init>(I)V

    invoke-virtual {v0, p2}, Landroidx/media3/common/e0$b;->g(I)Landroidx/media3/common/e0$b;

    invoke-virtual {v0, p3}, Landroidx/media3/common/e0$b;->f(I)Landroidx/media3/common/e0$b;

    invoke-direct {p0, v0}, Landroidx/media3/common/e0;-><init>(Landroidx/media3/common/e0$b;)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/e0$b;)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Landroidx/media3/common/e0$b;->a(Landroidx/media3/common/e0$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/e0;->a:I

    .line 5
    invoke-static {p1}, Landroidx/media3/common/e0$b;->b(Landroidx/media3/common/e0$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/e0;->b:I

    .line 6
    invoke-static {p1}, Landroidx/media3/common/e0$b;->c(Landroidx/media3/common/e0$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/e0;->c:I

    .line 7
    invoke-static {p1}, Landroidx/media3/common/e0$b;->d(Landroidx/media3/common/e0$b;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/e0;->d:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/e0$b;Landroidx/media3/common/e0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/e0;-><init>(Landroidx/media3/common/e0$b;)V

    return-void
.end method

.method public static a(Landroid/os/Bundle;)Landroidx/media3/common/e0;
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/e0;->h:Ljava/lang/String;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 7
    move-result v0

    .line 8
    sget-object v2, Landroidx/media3/common/e0;->i:Ljava/lang/String;

    .line 10
    invoke-virtual {p0, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 13
    move-result v2

    .line 14
    sget-object v3, Landroidx/media3/common/e0;->j:Ljava/lang/String;

    .line 16
    invoke-virtual {p0, v3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    move-result v1

    .line 20
    sget-object v3, Landroidx/media3/common/e0;->k:Ljava/lang/String;

    .line 22
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    new-instance v3, Landroidx/media3/common/e0$b;

    .line 28
    invoke-direct {v3, v0}, Landroidx/media3/common/e0$b;-><init>(I)V

    .line 31
    invoke-virtual {v3, v2}, Landroidx/media3/common/e0$b;->g(I)Landroidx/media3/common/e0$b;

    .line 34
    invoke-virtual {v3, v1}, Landroidx/media3/common/e0$b;->f(I)Landroidx/media3/common/e0$b;

    .line 37
    invoke-virtual {v3, p0}, Landroidx/media3/common/e0$b;->h(Ljava/lang/String;)Landroidx/media3/common/e0$b;

    .line 40
    invoke-virtual {v3}, Landroidx/media3/common/e0$b;->e()Landroidx/media3/common/e0;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method


# virtual methods
.method public b()Landroid/os/Bundle;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget v1, p0, Landroidx/media3/common/e0;->a:I

    .line 8
    if-eqz v1, :cond_0

    .line 10
    sget-object v2, Landroidx/media3/common/e0;->h:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    :cond_0
    iget v1, p0, Landroidx/media3/common/e0;->b:I

    .line 17
    if-eqz v1, :cond_1

    .line 19
    sget-object v2, Landroidx/media3/common/e0;->i:Ljava/lang/String;

    .line 21
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    :cond_1
    iget v1, p0, Landroidx/media3/common/e0;->c:I

    .line 26
    if-eqz v1, :cond_2

    .line 28
    sget-object v2, Landroidx/media3/common/e0;->j:Ljava/lang/String;

    .line 30
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 33
    :cond_2
    iget-object v1, p0, Landroidx/media3/common/e0;->d:Ljava/lang/String;

    .line 35
    if-eqz v1, :cond_3

    .line 37
    sget-object v2, Landroidx/media3/common/e0;->k:Ljava/lang/String;

    .line 39
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    :cond_3
    return-object v0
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
    instance-of v1, p1, Landroidx/media3/common/e0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/common/e0;

    .line 13
    iget v1, p0, Landroidx/media3/common/e0;->a:I

    .line 15
    iget v3, p1, Landroidx/media3/common/e0;->a:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget v1, p0, Landroidx/media3/common/e0;->b:I

    .line 21
    iget v3, p1, Landroidx/media3/common/e0;->b:I

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget v1, p0, Landroidx/media3/common/e0;->c:I

    .line 27
    iget v3, p1, Landroidx/media3/common/e0;->c:I

    .line 29
    if-ne v1, v3, :cond_2

    .line 31
    iget-object v1, p0, Landroidx/media3/common/e0;->d:Ljava/lang/String;

    .line 33
    iget-object p1, p1, Landroidx/media3/common/e0;->d:Ljava/lang/String;

    .line 35
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 41
    return v0

    .line 42
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x20f

    .line 3
    iget v1, p0, Landroidx/media3/common/e0;->a:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    iget v1, p0, Landroidx/media3/common/e0;->b:I

    .line 10
    add-int/2addr v0, v1

    .line 11
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    iget v1, p0, Landroidx/media3/common/e0;->c:I

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    iget-object v1, p0, Landroidx/media3/common/e0;->d:Ljava/lang/String;

    .line 20
    if-nez v1, :cond_0

    .line 22
    const/4 v1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 27
    move-result v1

    .line 28
    :goto_0
    add-int/2addr v0, v1

    .line 29
    return v0
.end method
