.class Lorg/greenrobot/eventbus/o$a;
.super Ljava/lang/Object;
.source "SubscriberMethodFinder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/greenrobot/eventbus/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/greenrobot/eventbus/n;",
            ">;"
        }
    .end annotation
.end field

.field final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation
.end field

.field final d:Ljava/lang/StringBuilder;

.field e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field f:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field g:Z

.field h:Lorg/greenrobot/eventbus/meta/c;


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->a:Ljava/util/List;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->b:Ljava/util/Map;

    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->c:Ljava/util/Map;

    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    const/16 v1, 0x80

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 32
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 34
    return-void
.end method

.method private b(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Method;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 7
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 18
    const/16 v2, 0x3e

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget-object p2, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->c:Ljava/util/Map;

    .line 42
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/lang/Class;

    .line 48
    if-eqz v0, :cond_1

    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p1, p0, Lorg/greenrobot/eventbus/o$a;->c:Ljava/util/Map;

    .line 59
    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    return v1

    .line 63
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 64
    return p1
.end method


# virtual methods
.method a(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Method;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->b:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    instance-of v1, v0, Ljava/lang/reflect/Method;

    .line 13
    if-eqz v1, :cond_2

    .line 15
    check-cast v0, Ljava/lang/reflect/Method;

    .line 17
    invoke-direct {p0, v0, p2}, Lorg/greenrobot/eventbus/o$a;->b(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->b:Ljava/util/Map;

    .line 25
    invoke-interface {v0, p2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 34
    throw p1

    .line 35
    :cond_2
    :goto_0
    invoke-direct {p0, p1, p2}, Lorg/greenrobot/eventbus/o$a;->b(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method c(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lorg/greenrobot/eventbus/o$a;->e:Ljava/lang/Class;

    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lorg/greenrobot/eventbus/o$a;->g:Z

    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lorg/greenrobot/eventbus/o$a;->h:Lorg/greenrobot/eventbus/meta/c;

    .line 11
    return-void
.end method

.method d()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lorg/greenrobot/eventbus/o$a;->g:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-object v1, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    const-string v2, "java."

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_2

    .line 29
    const-string v2, "javax."

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 37
    const-string v2, "android."

    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_2

    .line 45
    const-string v2, "androidx."

    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return-void

    .line 55
    :cond_2
    :goto_0
    iput-object v1, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 57
    return-void
.end method

.method e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->b:Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 11
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->c:Ljava/util/Map;

    .line 13
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 16
    iget-object v0, p0, Lorg/greenrobot/eventbus/o$a;->d:Ljava/lang/StringBuilder;

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->e:Ljava/lang/Class;

    .line 25
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->f:Ljava/lang/Class;

    .line 27
    iput-boolean v1, p0, Lorg/greenrobot/eventbus/o$a;->g:Z

    .line 29
    iput-object v0, p0, Lorg/greenrobot/eventbus/o$a;->h:Lorg/greenrobot/eventbus/meta/c;

    .line 31
    return-void
.end method
