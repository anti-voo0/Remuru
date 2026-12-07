.class Landroidx/dynamicanimation/animation/c$b;
.super Ljava/lang/Object;
.source "AnimationHandler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/dynamicanimation/animation/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Landroidx/dynamicanimation/animation/c;


# direct methods
.method private constructor <init>(Landroidx/dynamicanimation/animation/c;)V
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
    iput-object p1, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/dynamicanimation/animation/c;Landroidx/dynamicanimation/animation/c$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/c$b;-><init>(Landroidx/dynamicanimation/animation/c;)V

    return-void
.end method


# virtual methods
.method a()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 6
    move-result-wide v1

    .line 7
    iput-wide v1, v0, Landroidx/dynamicanimation/animation/c;->f:J

    .line 9
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    .line 11
    iget-wide v1, v0, Landroidx/dynamicanimation/animation/c;->f:J

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/dynamicanimation/animation/c;->f(J)V

    .line 16
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    .line 18
    iget-object v0, v0, Landroidx/dynamicanimation/animation/c;->b:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_0

    .line 26
    iget-object v0, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    .line 28
    invoke-static {v0}, Landroidx/dynamicanimation/animation/c;->c(Landroidx/dynamicanimation/animation/c;)Landroidx/dynamicanimation/animation/m;

    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Landroidx/dynamicanimation/animation/c$b;->a:Landroidx/dynamicanimation/animation/c;

    .line 34
    invoke-static {v1}, Landroidx/dynamicanimation/animation/c;->b(Landroidx/dynamicanimation/animation/c;)Ljava/lang/Runnable;

    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Landroidx/dynamicanimation/animation/m;->a(Ljava/lang/Runnable;)V

    .line 41
    :cond_0
    return-void
.end method
