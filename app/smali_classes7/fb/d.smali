.class public Lfb/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Leb/a;

.field private final c:Leb/c;


# direct methods
.method private constructor <init>(Landroid/content/Context;Leb/a;Leb/c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    instance-of v0, p1, Landroid/app/Application;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iput-object p1, p0, Lfb/d;->a:Landroid/content/Context;

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lfb/d;->a:Landroid/content/Context;

    .line 17
    :goto_0
    iput-object p2, p0, Lfb/d;->b:Leb/a;

    .line 19
    iput-object p3, p0, Lfb/d;->c:Leb/c;

    .line 21
    return-void
.end method

.method private a(Landroid/content/Intent;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "Service has been bound: "

    .line 3
    :try_start_0
    iget-object v1, p0, Lfb/d;->a:Landroid/content/Context;

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v1, p1, p0, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 27
    return-void

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Lcom/sand/oaid/tool/OAIDException;

    .line 32
    const-string v0, "Service binding failed"

    .line 34
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    :goto_0
    iget-object v0, p0, Lfb/d;->b:Leb/a;

    .line 40
    invoke-interface {v0, p1}, Leb/a;->b(Ljava/lang/Exception;)V

    .line 43
    return-void
.end method

.method public static b(Landroid/content/Context;Landroid/content/Intent;Leb/a;Leb/c;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lfb/d;

    .line 3
    invoke-direct {v0, p0, p2, p3}, Lfb/d;-><init>(Landroid/content/Context;Leb/a;Leb/c;)V

    .line 6
    invoke-direct {v0, p1}, Lfb/d;->a(Landroid/content/Intent;)V

    .line 9
    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 6

    .prologue
    .line 1
    const-string v0, "Service has been unbound: "

    .line 3
    const-string v1, "AAID acquire success: "

    .line 5
    const-string v2, "VAID acquire success: "

    .line 7
    const-string v3, "OAID acquire success: "

    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    .line 11
    const-string v5, "Service has been connected: "

    .line 13
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v4

    .line 27
    invoke-static {v4}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 30
    :try_start_0
    iget-object v4, p0, Lfb/d;->c:Leb/c;

    .line 32
    invoke-interface {v4, p2}, Leb/c;->c(Landroid/os/IBinder;)Ljava/lang/String;

    .line 35
    move-result-object v4

    .line 36
    invoke-static {v4}, Lfb/e;->a(Ljava/lang/String;)Z

    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 44
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object v3

    .line 54
    invoke-static {v3}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 57
    iget-object v3, p0, Lfb/d;->b:Leb/a;

    .line 59
    invoke-interface {v3, v4}, Leb/a;->a(Ljava/lang/String;)V

    .line 62
    goto :goto_1

    .line 63
    :catch_0
    move-exception v3

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    new-instance v3, Lcom/sand/oaid/tool/OAIDException;

    .line 67
    const-string v4, "OAID acquire failed"

    .line 69
    invoke-direct {v3, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 72
    throw v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    :goto_0
    invoke-static {v3}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 76
    iget-object v4, p0, Lfb/d;->b:Leb/a;

    .line 78
    invoke-interface {v4, v3}, Leb/a;->b(Ljava/lang/Exception;)V

    .line 81
    :goto_1
    :try_start_1
    iget-object v3, p0, Lfb/d;->c:Leb/c;

    .line 83
    invoke-interface {v3, p2}, Leb/c;->a(Landroid/os/IBinder;)Ljava/lang/String;

    .line 86
    move-result-object v3

    .line 87
    if-eqz v3, :cond_1

    .line 89
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_1

    .line 95
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    move-result-object v2

    .line 99
    invoke-static {v2}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 102
    iget-object v2, p0, Lfb/d;->b:Leb/a;

    .line 104
    invoke-interface {v2, v3}, Leb/a;->e(Ljava/lang/String;)V

    .line 107
    goto :goto_3

    .line 108
    :catch_1
    move-exception v2

    .line 109
    goto :goto_2

    .line 110
    :cond_1
    new-instance v2, Lcom/sand/oaid/tool/OAIDException;

    .line 112
    const-string v3, "VAID acquire failed"

    .line 114
    invoke-direct {v2, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 117
    throw v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 118
    :goto_2
    invoke-static {v2}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 121
    iget-object v3, p0, Lfb/d;->b:Leb/a;

    .line 123
    invoke-interface {v3, v2}, Leb/a;->d(Ljava/lang/Exception;)V

    .line 126
    :goto_3
    :try_start_2
    iget-object v2, p0, Lfb/d;->c:Leb/c;

    .line 128
    invoke-interface {v2, p2}, Leb/c;->b(Landroid/os/IBinder;)Ljava/lang/String;

    .line 131
    move-result-object p2

    .line 132
    if-eqz p2, :cond_2

    .line 134
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_2

    .line 140
    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    move-result-object v1

    .line 144
    invoke-static {v1}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 147
    iget-object v1, p0, Lfb/d;->b:Leb/a;

    .line 149
    invoke-interface {v1, p2}, Leb/a;->c(Ljava/lang/String;)V

    .line 152
    goto :goto_5

    .line 153
    :catch_2
    move-exception p2

    .line 154
    goto :goto_4

    .line 155
    :cond_2
    new-instance p2, Lcom/sand/oaid/tool/OAIDException;

    .line 157
    const-string v1, "AAID acquire failed"

    .line 159
    invoke-direct {p2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 162
    throw p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 163
    :goto_4
    invoke-static {p2}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 166
    iget-object v1, p0, Lfb/d;->b:Leb/a;

    .line 168
    invoke-interface {v1, p2}, Leb/a;->f(Ljava/lang/Exception;)V

    .line 171
    :goto_5
    :try_start_3
    iget-object p2, p0, Lfb/d;->a:Landroid/content/Context;

    .line 173
    invoke-virtual {p2, p0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 176
    new-instance p2, Ljava/lang/StringBuilder;

    .line 178
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    move-result-object p1

    .line 192
    invoke-static {p1}, Lfb/b;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 195
    goto :goto_6

    .line 196
    :catch_3
    move-exception p1

    .line 197
    invoke-static {p1}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 200
    :goto_6
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Service has been disconnected: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lfb/b;->b(Ljava/lang/Object;)V

    .line 22
    return-void
.end method
