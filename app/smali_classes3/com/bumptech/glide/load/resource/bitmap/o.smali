.class public abstract Lcom/bumptech/glide/load/resource/bitmap/o;
.super Ljava/lang/Object;
.source "DownsampleStrategy.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/load/resource/bitmap/o$g;,
        Lcom/bumptech/glide/load/resource/bitmap/o$c;,
        Lcom/bumptech/glide/load/resource/bitmap/o$f;,
        Lcom/bumptech/glide/load/resource/bitmap/o$b;,
        Lcom/bumptech/glide/load/resource/bitmap/o$a;,
        Lcom/bumptech/glide/load/resource/bitmap/o$d;,
        Lcom/bumptech/glide/load/resource/bitmap/o$e;
    }
.end annotation


# static fields
.field public static final a:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final b:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final c:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final d:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final e:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final f:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final g:Lcom/bumptech/glide/load/resource/bitmap/o;

.field public static final h:Lcom/bumptech/glide/load/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/h<",
            "Lcom/bumptech/glide/load/resource/bitmap/o;",
            ">;"
        }
    .end annotation
.end field

.field static final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$a;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 6
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->a:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 8
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$b;

    .line 10
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 13
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->b:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 15
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$e;

    .line 17
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 20
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->c:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 22
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$c;

    .line 24
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 27
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->d:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 29
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$d;

    .line 31
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 34
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->e:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 36
    new-instance v1, Lcom/bumptech/glide/load/resource/bitmap/o$f;

    .line 38
    invoke-direct {v1}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 41
    sput-object v1, Lcom/bumptech/glide/load/resource/bitmap/o;->f:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 43
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->g:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 45
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"

    .line 47
    invoke-static {v1, v0}, Lcom/bumptech/glide/load/h;->g(Ljava/lang/String;Ljava/lang/Object;)Lcom/bumptech/glide/load/h;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->h:Lcom/bumptech/glide/load/h;

    .line 53
    const/4 v0, 0x1

    .line 54
    sput-boolean v0, Lcom/bumptech/glide/load/resource/bitmap/o;->i:Z

    .line 56
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(IIII)Lcom/bumptech/glide/load/resource/bitmap/o$g;
.end method

.method public abstract b(IIII)F
.end method
