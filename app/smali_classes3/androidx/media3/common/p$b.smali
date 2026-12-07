.class final Landroidx/media3/common/p$b;
.super Landroid/os/Binder;
.source "BundleableByteArray.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/common/p;


# direct methods
.method private constructor <init>(Landroidx/media3/common/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/p$b;->a:Landroidx/media3/common/p;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/p;Landroidx/media3/common/p$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/common/p$b;-><init>(Landroidx/media3/common/p;)V

    return-void
.end method

.method static a(Landroidx/media3/common/p$b;)[B
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/p$b;->a:Landroidx/media3/common/p;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/p;->a(Landroidx/media3/common/p;)[B

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private b()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/p$b;->a:Landroidx/media3/common/p;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/p;->a(Landroidx/media3/common/p;)[B

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
