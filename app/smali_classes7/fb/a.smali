.class public final Lfb/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Leb/b;


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Landroid/content/Context;)Leb/b;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lfb/c;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_10

    .line 7
    invoke-static {}, Lfb/c;->l()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto/16 :goto_3

    .line 15
    :cond_0
    invoke-static {}, Lfb/c;->j()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    new-instance v0, Lcom/sand/oaid/impl/p;

    .line 23
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/p;-><init>(Landroid/content/Context;)V

    .line 26
    return-object v0

    .line 27
    :cond_1
    invoke-static {}, Lfb/c;->m()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 33
    new-instance v0, Lcom/sand/oaid/impl/s;

    .line 35
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/s;-><init>(Landroid/content/Context;)V

    .line 38
    return-object v0

    .line 39
    :cond_2
    invoke-static {}, Lfb/c;->s()Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_f

    .line 45
    invoke-static {}, Lfb/c;->k()Z

    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_f

    .line 51
    invoke-static {}, Lfb/c;->b()Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 57
    goto/16 :goto_2

    .line 59
    :cond_3
    invoke-static {}, Lfb/c;->q()Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 65
    new-instance v0, Lcom/sand/oaid/impl/v;

    .line 67
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/v;-><init>(Landroid/content/Context;)V

    .line 70
    return-object v0

    .line 71
    :cond_4
    invoke-static {}, Lfb/c;->r()Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_5

    .line 77
    new-instance v0, Lcom/sand/oaid/impl/x;

    .line 79
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/x;-><init>(Landroid/content/Context;)V

    .line 82
    return-object v0

    .line 83
    :cond_5
    invoke-static {}, Lfb/c;->a()Z

    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_6

    .line 89
    new-instance v0, Lcom/sand/oaid/impl/a;

    .line 91
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/a;-><init>(Landroid/content/Context;)V

    .line 94
    return-object v0

    .line 95
    :cond_6
    invoke-static {}, Lfb/c;->g()Z

    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_7

    .line 101
    new-instance v0, Lcom/sand/oaid/impl/k;

    .line 103
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/k;-><init>(Landroid/content/Context;)V

    .line 106
    invoke-virtual {v0}, Lcom/sand/oaid/impl/k;->a()Z

    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_7

    .line 112
    return-object v0

    .line 113
    :cond_7
    invoke-static {}, Lfb/c;->h()Z

    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_e

    .line 119
    invoke-static {}, Lfb/c;->e()Z

    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_8

    .line 125
    goto :goto_1

    .line 126
    :cond_8
    invoke-static {}, Lfb/c;->o()Z

    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_d

    .line 132
    invoke-static {}, Lfb/c;->n()Z

    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_9

    .line 138
    goto :goto_0

    .line 139
    :cond_9
    invoke-static {p0}, Lfb/c;->c(Landroid/content/Context;)Z

    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_a

    .line 145
    new-instance v0, Lcom/sand/oaid/impl/c;

    .line 147
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/c;-><init>(Landroid/content/Context;)V

    .line 150
    return-object v0

    .line 151
    :cond_a
    invoke-static {}, Lfb/c;->d()Z

    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_b

    .line 157
    new-instance v0, Lcom/sand/oaid/impl/e;

    .line 159
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/e;-><init>(Landroid/content/Context;)V

    .line 162
    return-object v0

    .line 163
    :cond_b
    invoke-static {}, Lfb/c;->f()Z

    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_c

    .line 169
    new-instance v0, Lcom/sand/oaid/impl/h;

    .line 171
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/h;-><init>(Landroid/content/Context;)V

    .line 174
    return-object v0

    .line 175
    :cond_c
    const/4 p0, 0x0

    .line 176
    return-object p0

    .line 177
    :cond_d
    :goto_0
    new-instance v0, Lcom/sand/oaid/impl/t;

    .line 179
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/t;-><init>(Landroid/content/Context;)V

    .line 182
    return-object v0

    .line 183
    :cond_e
    :goto_1
    new-instance v0, Lcom/sand/oaid/impl/l;

    .line 185
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/l;-><init>(Landroid/content/Context;)V

    .line 188
    return-object v0

    .line 189
    :cond_f
    :goto_2
    new-instance v0, Lcom/sand/oaid/impl/y;

    .line 191
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/y;-><init>(Landroid/content/Context;)V

    .line 194
    return-object v0

    .line 195
    :cond_10
    :goto_3
    new-instance v0, Lcom/sand/oaid/impl/n;

    .line 197
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/n;-><init>(Landroid/content/Context;)V

    .line 200
    return-object v0
.end method

.method private static b(Landroid/content/Context;)Leb/b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/sand/oaid/impl/q;

    .line 3
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/q;-><init>(Landroid/content/Context;)V

    .line 6
    invoke-virtual {v0}, Lcom/sand/oaid/impl/q;->a()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    const-class p0, Lcom/sand/oaid/impl/q;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    const-string v1, "Mobile Security Alliance has been found: "

    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 27
    return-object v0

    .line 28
    :cond_0
    new-instance v0, Lcom/sand/oaid/impl/i;

    .line 30
    invoke-direct {v0, p0}, Lcom/sand/oaid/impl/i;-><init>(Landroid/content/Context;)V

    .line 33
    invoke-virtual {v0}, Lcom/sand/oaid/impl/i;->a()Z

    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 39
    const-class p0, Lcom/sand/oaid/impl/i;

    .line 41
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    const-string v1, "Google Play Service has been found: "

    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    invoke-static {p0}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 54
    return-object v0

    .line 55
    :cond_1
    new-instance p0, Lcom/sand/oaid/impl/f;

    .line 57
    invoke-direct {p0}, Lcom/sand/oaid/impl/f;-><init>()V

    .line 60
    const-class v0, Lcom/sand/oaid/impl/f;

    .line 62
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    const-string v1, "OAID/AAID was not supported: "

    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 75
    return-object p0
.end method

.method public static c(Landroid/content/Context;)Leb/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lfb/a;->a:Leb/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    if-eqz p0, :cond_1

    .line 8
    instance-of v0, p0, Landroid/app/Application;

    .line 10
    if-nez v0, :cond_1

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    move-result-object p0

    .line 16
    :cond_1
    invoke-static {p0}, Lfb/a;->a(Landroid/content/Context;)Leb/b;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lfb/a;->a:Leb/b;

    .line 22
    if-eqz v0, :cond_2

    .line 24
    invoke-interface {v0}, Leb/b;->a()Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    sget-object p0, Lfb/a;->a:Leb/b;

    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    const-string v0, "Manufacturer interface has been found: "

    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 49
    sget-object p0, Lfb/a;->a:Leb/b;

    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-static {p0}, Lfb/a;->b(Landroid/content/Context;)Leb/b;

    .line 55
    move-result-object p0

    .line 56
    sput-object p0, Lfb/a;->a:Leb/b;

    .line 58
    return-object p0
.end method
