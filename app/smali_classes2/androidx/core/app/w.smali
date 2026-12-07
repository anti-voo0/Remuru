.class public Landroidx/core/app/w;
.super Ljava/lang/Object;
.source "NotificationChannelGroupCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/w$a;,
        Landroidx/core/app/w$b;,
        Landroidx/core/app/w$c;
    }
.end annotation


# instance fields
.field final a:Ljava/lang/String;

.field b:Ljava/lang/CharSequence;

.field c:Ljava/lang/String;

.field private d:Z

.field private e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/core/app/v;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/app/NotificationChannelGroup;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1c
    .end annotation

    .prologue
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {p0, p1, v0}, Landroidx/core/app/w;-><init>(Landroid/app/NotificationChannelGroup;Ljava/util/List;)V

    return-void
.end method

.method constructor <init>(Landroid/app/NotificationChannelGroup;Ljava/util/List;)V
    .locals 3
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/NotificationChannelGroup;",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannel;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 6
    invoke-virtual {p1}, Landroid/app/NotificationChannelGroup;->getId()Ljava/lang/String;

    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/core/app/w;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1}, Landroid/app/NotificationChannelGroup;->getName()Ljava/lang/CharSequence;

    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    .line 11
    invoke-static {p1}, Landroidx/core/app/w$b;->a(Landroid/app/NotificationChannelGroup;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Landroidx/core/app/w;->c:Ljava/lang/String;

    :cond_0
    if-lt v0, v1, :cond_1

    .line 12
    invoke-static {p1}, Landroidx/core/app/w$b;->b(Landroid/app/NotificationChannelGroup;)Z

    move-result p2

    iput-boolean p2, p0, Landroidx/core/app/w;->d:Z

    .line 13
    invoke-virtual {p1}, Landroid/app/NotificationChannelGroup;->getChannels()Ljava/util/List;

    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Landroidx/core/app/w;->b(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/core/app/w;->e:Ljava/util/List;

    return-void

    .line 15
    :cond_1
    invoke-direct {p0, p2}, Landroidx/core/app/w;->b(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/core/app/w;->e:Ljava/util/List;

    return-void
.end method

.method constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Landroidx/core/app/w;->e:Ljava/util/List;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/core/app/w;->a:Ljava/lang/String;

    return-void
.end method

.method private b(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannel;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/core/app/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/app/NotificationChannel;

    .line 22
    iget-object v2, p0, Landroidx/core/app/w;->a:Ljava/lang/String;

    .line 24
    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getGroup()Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 34
    new-instance v2, Landroidx/core/app/v;

    .line 36
    invoke-direct {v2, v1}, Landroidx/core/app/v;-><init>(Landroid/app/NotificationChannel;)V

    .line 39
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-object v0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/core/app/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w;->e:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method f()Landroid/app/NotificationChannelGroup;
    .locals 4

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    iget-object v1, p0, Landroidx/core/app/w;->a:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 7
    new-instance v3, Landroid/app/NotificationChannelGroup;

    .line 9
    invoke-direct {v3, v1, v2}, Landroid/app/NotificationChannelGroup;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 12
    const/16 v1, 0x1c

    .line 14
    if-lt v0, v1, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/core/app/w;->c:Ljava/lang/String;

    .line 18
    invoke-static {v3, v0}, Landroidx/core/app/w$b;->c(Landroid/app/NotificationChannelGroup;Ljava/lang/String;)V

    .line 21
    :cond_0
    return-object v3
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/w;->d:Z

    .line 3
    return v0
.end method

.method public h()Landroidx/core/app/w$c;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/w$c;

    .line 3
    iget-object v1, p0, Landroidx/core/app/w;->a:Ljava/lang/String;

    .line 5
    invoke-direct {v0, v1}, Landroidx/core/app/w$c;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 10
    iget-object v2, v0, Landroidx/core/app/w$c;->a:Landroidx/core/app/w;

    .line 12
    iput-object v1, v2, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 14
    iget-object v1, p0, Landroidx/core/app/w;->c:Ljava/lang/String;

    .line 16
    iput-object v1, v2, Landroidx/core/app/w;->c:Ljava/lang/String;

    .line 18
    return-object v0
.end method
