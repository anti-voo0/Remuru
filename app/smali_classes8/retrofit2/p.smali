.class Lretrofit2/p;
.super Ljava/lang/Object;
.source "Platform.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lretrofit2/p$a;
    }
.end annotation


# static fields
.field private static final b:Lretrofit2/p;


# instance fields
.field private final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lretrofit2/p;->f()Lretrofit2/p;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lretrofit2/p;->b:Lretrofit2/p;

    .line 7
    return-void
.end method

.method constructor <init>(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lretrofit2/p;->a:Z

    .line 6
    return-void
.end method

.method private static f()Lretrofit2/p;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    const-string v1, "android.os.Build"

    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 7
    new-instance v1, Lretrofit2/p$a;

    .line 9
    invoke-direct {v1, v0}, Lretrofit2/p;-><init>(Z)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object v1

    .line 13
    :catch_0
    new-instance v1, Lretrofit2/p;

    .line 15
    invoke-direct {v1, v0}, Lretrofit2/p;-><init>(Z)V

    .line 18
    return-object v1
.end method

.method static g()Lretrofit2/p;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lretrofit2/p;->b:Lretrofit2/p;

    .line 3
    return-object v0
.end method


# virtual methods
.method a(Ljava/util/concurrent/Executor;)Ljava/util/List;
    .locals 3
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Ljava/util/List<",
            "+",
            "Lretrofit2/c$a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lretrofit2/g;

    .line 3
    invoke-direct {v0, p1}, Lretrofit2/g;-><init>(Ljava/util/concurrent/Executor;)V

    .line 6
    iget-boolean p1, p0, Lretrofit2/p;->a:Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 p1, 0x2

    .line 11
    new-array p1, p1, [Lretrofit2/c$a;

    .line 13
    sget-object v1, Lretrofit2/e;->a:Lretrofit2/c$a;

    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v1, p1, v2

    .line 18
    const/4 v1, 0x1

    .line 19
    aput-object v0, p1, v1

    .line 21
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method b()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lretrofit2/p;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x2

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    return v0
.end method

.method c()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lretrofit2/f$a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lretrofit2/p;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lretrofit2/n;->a:Lretrofit2/f$a;

    .line 7
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 14
    return-object v0
.end method

.method e()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lretrofit2/p;->a:Z

    .line 3
    return v0
.end method

.method varargs h(Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p4    # [Ljava/lang/Object;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Method;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    const-class v0, Ljava/lang/Class;

    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    const-class v1, Ljava/lang/invoke/MethodHandles$Lookup;

    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 19
    const/4 v1, -0x1

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v1

    .line 24
    filled-new-array {p2, v1}, [Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/invoke/MethodHandles$Lookup;

    .line 34
    invoke-virtual {v0, p1, p2}, Ljava/lang/invoke/MethodHandles$Lookup;->unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, p3}, Ljava/lang/invoke/MethodHandle;->bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p4}, Ljava/lang/invoke/MethodHandle;->invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method i(Ljava/lang/reflect/Method;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lretrofit2/p;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->isDefault()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method
