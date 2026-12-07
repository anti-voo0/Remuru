.class public final Landroidx/media3/common/p;
.super Ljava/lang/Object;
.source "BundleableByteArray.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/p$b;,
        Landroidx/media3/common/p$c;,
        Landroidx/media3/common/p$d;
    }
.end annotation


# static fields
.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;


# instance fields
.field private final a:[B

.field private final b:Landroidx/media3/common/p$b;

.field c:Landroidx/media3/common/p$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field d:Landroidx/media3/common/p$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "BundleableByteArray"

    sput-object v0, Landroidx/media3/common/p;->e:Ljava/lang/String;

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Landroidx/media3/common/p;->f:Ljava/lang/String;

    .line 8
    const/4 v0, 0x1

    .line 9
    const/16 v1, 0x24

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/common/p;->g:Ljava/lang/String;

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/media3/common/p;->h:Ljava/lang/String;

    .line 24
    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/p;->a:[B

    .line 6
    new-instance p1, Landroidx/media3/common/p$b;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, p0, v0}, Landroidx/media3/common/p$b;-><init>(Landroidx/media3/common/p;Landroidx/media3/common/p$a;)V

    .line 12
    iput-object p1, p0, Landroidx/media3/common/p;->b:Landroidx/media3/common/p$b;

    .line 14
    return-void
.end method

.method static synthetic a(Landroidx/media3/common/p;)[B
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/p;->a:[B

    .line 3
    return-object p0
.end method

.method static synthetic b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/p;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/p;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public static d(Landroid/os/Bundle;)[B
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/p;->f:Ljava/lang/String;

    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    instance-of v1, v0, Landroidx/media3/common/p$b;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    check-cast v0, Landroidx/media3/common/p$b;

    .line 17
    invoke-static {v0}, Landroidx/media3/common/p$b;->a(Landroidx/media3/common/p$b;)[B

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    const/16 v1, 0x1b

    .line 26
    if-lt v0, v1, :cond_2

    .line 28
    invoke-static {p0}, Landroidx/media3/common/p$c;->c(Landroid/os/Bundle;)[B

    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_2

    .line 34
    return-object v0

    .line 35
    :cond_2
    invoke-static {p0}, Landroidx/media3/common/p$d;->b(Landroid/os/Bundle;)[B

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method


# virtual methods
.method public e()Landroid/os/Bundle;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget-object v1, Landroidx/media3/common/p;->f:Ljava/lang/String;

    .line 8
    iget-object v2, p0, Landroidx/media3/common/p;->b:Landroidx/media3/common/p$b;

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 13
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    const/16 v2, 0x1b

    .line 17
    if-lt v1, v2, :cond_1

    .line 19
    iget-object v1, p0, Landroidx/media3/common/p;->a:[B

    .line 21
    array-length v2, v1

    .line 22
    if-lez v2, :cond_1

    .line 24
    iget-object v2, p0, Landroidx/media3/common/p;->c:Landroidx/media3/common/p$c;

    .line 26
    if-nez v2, :cond_0

    .line 28
    invoke-static {v1}, Landroidx/media3/common/p$c;->a([B)Landroidx/media3/common/p$c;

    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Landroidx/media3/common/p;->c:Landroidx/media3/common/p$c;

    .line 34
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/p;->c:Landroidx/media3/common/p$c;

    .line 36
    if-eqz v1, :cond_1

    .line 38
    invoke-static {v1, v0}, Landroidx/media3/common/p$c;->b(Landroidx/media3/common/p$c;Landroid/os/Bundle;)V

    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v1, p0, Landroidx/media3/common/p;->d:Landroidx/media3/common/p$d;

    .line 44
    if-nez v1, :cond_2

    .line 46
    new-instance v1, Landroidx/media3/common/p$d;

    .line 48
    iget-object v2, p0, Landroidx/media3/common/p;->a:[B

    .line 50
    const/4 v3, 0x0

    .line 51
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/p$d;-><init>([BLandroidx/media3/common/p$a;)V

    .line 54
    iput-object v1, p0, Landroidx/media3/common/p;->d:Landroidx/media3/common/p$d;

    .line 56
    :cond_2
    iget-object v1, p0, Landroidx/media3/common/p;->d:Landroidx/media3/common/p$d;

    .line 58
    invoke-static {v1, v0}, Landroidx/media3/common/p$d;->a(Landroidx/media3/common/p$d;Landroid/os/Bundle;)V

    .line 61
    return-object v0
.end method
