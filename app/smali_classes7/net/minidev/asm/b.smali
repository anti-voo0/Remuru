.class public Lnet/minidev/asm/b;
.super Ljava/lang/Object;
.source "Accessor.java"


# instance fields
.field protected a:Ljava/lang/reflect/Field;

.field protected b:Ljava/lang/reflect/Method;

.field protected c:Ljava/lang/reflect/Method;

.field protected d:I

.field protected e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field protected f:Ljava/lang/reflect/Type;

.field protected g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/reflect/Field;Lnet/minidev/asm/j;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "Lnet/minidev/asm/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lnet/minidev/asm/b;->g:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 13
    move-result v0

    .line 14
    and-int/lit16 v1, v0, 0x88

    .line 16
    if-lez v1, :cond_0

    .line 18
    goto/16 :goto_1

    .line 20
    :cond_0
    and-int/lit8 v0, v0, 0x1

    .line 22
    if-lez v0, :cond_1

    .line 24
    iput-object p2, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 26
    :cond_1
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lnet/minidev/asm/a;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 37
    move-result-object v1

    .line 38
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p1, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    :catch_0
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 51
    move-result-object v0

    .line 52
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 60
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lnet/minidev/asm/a;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    move-result-object v1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, Lnet/minidev/asm/a;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    :goto_0
    const/4 v2, 0x0

    .line 78
    :try_start_1
    invoke-virtual {p1, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 84
    :catch_1
    iget-object v1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 86
    if-nez v1, :cond_3

    .line 88
    if-eqz v0, :cond_3

    .line 90
    :try_start_2
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0}, Lnet/minidev/asm/a;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p1, v0, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 101
    move-result-object p1

    .line 102
    iput-object p1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 104
    :catch_2
    :cond_3
    iget-object p1, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 106
    if-nez p1, :cond_4

    .line 108
    iget-object p1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 110
    if-nez p1, :cond_4

    .line 112
    iget-object p1, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 114
    if-nez p1, :cond_4

    .line 116
    goto :goto_1

    .line 117
    :cond_4
    iget-object p1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 119
    if-eqz p1, :cond_5

    .line 121
    invoke-interface {p3, p2, p1}, Lnet/minidev/asm/j;->a(Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)Z

    .line 124
    move-result p1

    .line 125
    if-nez p1, :cond_5

    .line 127
    iput-object v2, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 129
    :cond_5
    iget-object p1, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 131
    if-eqz p1, :cond_6

    .line 133
    invoke-interface {p3, p2, p1}, Lnet/minidev/asm/j;->a(Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;)Z

    .line 136
    move-result p1

    .line 137
    if-nez p1, :cond_6

    .line 139
    iput-object v2, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 141
    :cond_6
    iget-object p1, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 143
    if-nez p1, :cond_7

    .line 145
    iget-object p1, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 147
    if-nez p1, :cond_7

    .line 149
    iget-object p1, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 151
    if-nez p1, :cond_7

    .line 153
    :goto_1
    return-void

    .line 154
    :cond_7
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 157
    move-result-object p1

    .line 158
    iput-object p1, p0, Lnet/minidev/asm/b;->e:Ljava/lang/Class;

    .line 160
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 163
    move-result-object p1

    .line 164
    iput-object p1, p0, Lnet/minidev/asm/b;->f:Ljava/lang/reflect/Type;

    .line 166
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/reflect/Type;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->f:Ljava/lang/reflect/Type;

    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/minidev/asm/b;->d:I

    .line 3
    return v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->e:Ljava/lang/Class;

    .line 3
    return-object v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->e:Ljava/lang/Class;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lnet/minidev/asm/b;->c:Ljava/lang/reflect/Method;

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/minidev/asm/b;->a:Ljava/lang/reflect/Field;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lnet/minidev/asm/b;->b:Ljava/lang/reflect/Method;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method
