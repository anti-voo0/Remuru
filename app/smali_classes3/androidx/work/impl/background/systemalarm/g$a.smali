.class Landroidx/work/impl/background/systemalarm/g$a;
.super Ljava/lang/Object;
.source "SystemAlarmDispatcher.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/background/systemalarm/g;->l()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/work/impl/background/systemalarm/g;


# direct methods
.method constructor <init>(Landroidx/work/impl/background/systemalarm/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            "this$0"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 3
    iget-object v0, v0, Landroidx/work/impl/background/systemalarm/g;->g:Ljava/util/List;

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 8
    iget-object v2, v1, Landroidx/work/impl/background/systemalarm/g;->g:Ljava/util/List;

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroid/content/Intent;

    .line 17
    iput-object v2, v1, Landroidx/work/impl/background/systemalarm/g;->h:Landroid/content/Intent;

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 20
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 22
    iget-object v0, v0, Landroidx/work/impl/background/systemalarm/g;->h:Landroid/content/Intent;

    .line 24
    if-eqz v0, :cond_0

    .line 26
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 32
    iget-object v1, v1, Landroidx/work/impl/background/systemalarm/g;->h:Landroid/content/Intent;

    .line 34
    const-string v2, "KEY_START_ID"

    .line 36
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 39
    move-result v1

    .line 40
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 43
    move-result-object v2

    .line 44
    sget-object v3, Landroidx/work/impl/background/systemalarm/g;->l:Ljava/lang/String;

    .line 46
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 48
    iget-object v3, v3, Landroidx/work/impl/background/systemalarm/g;->h:Landroid/content/Intent;

    .line 50
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 58
    iget-object v2, v2, Landroidx/work/impl/background/systemalarm/g;->a:Landroid/content/Context;

    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    const-string v0, " ("

    .line 70
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    const-string v0, ")"

    .line 78
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object v0

    .line 85
    invoke-static {v2, v0}, Landroidx/work/impl/utils/p0;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 88
    move-result-object v0

    .line 89
    :try_start_1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 102
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 104
    iget-object v3, v2, Landroidx/work/impl/background/systemalarm/g;->f:Landroidx/work/impl/background/systemalarm/b;

    .line 106
    iget-object v4, v2, Landroidx/work/impl/background/systemalarm/g;->h:Landroid/content/Intent;

    .line 108
    invoke-virtual {v3, v4, v1, v2}, Landroidx/work/impl/background/systemalarm/b;->q(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/g;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 124
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 126
    iget-object v0, v0, Landroidx/work/impl/background/systemalarm/g;->b:Landroidx/work/impl/utils/taskexecutor/b;

    .line 128
    invoke-interface {v0}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 131
    move-result-object v0

    .line 132
    new-instance v1, Landroidx/work/impl/background/systemalarm/g$d;

    .line 134
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 136
    invoke-direct {v1, v2}, Landroidx/work/impl/background/systemalarm/g$d;-><init>(Landroidx/work/impl/background/systemalarm/g;)V

    .line 139
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 142
    return-void

    .line 143
    :catchall_0
    :try_start_2
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 146
    move-result-object v1

    .line 147
    sget-object v2, Landroidx/work/impl/background/systemalarm/g;->l:Ljava/lang/String;

    .line 149
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 152
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 159
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 165
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 167
    iget-object v0, v0, Landroidx/work/impl/background/systemalarm/g;->b:Landroidx/work/impl/utils/taskexecutor/b;

    .line 169
    invoke-interface {v0}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 172
    move-result-object v0

    .line 173
    new-instance v1, Landroidx/work/impl/background/systemalarm/g$d;

    .line 175
    iget-object v2, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 177
    invoke-direct {v1, v2}, Landroidx/work/impl/background/systemalarm/g$d;-><init>(Landroidx/work/impl/background/systemalarm/g;)V

    .line 180
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 183
    goto :goto_0

    .line 184
    :catchall_1
    move-exception v1

    .line 185
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 188
    move-result-object v2

    .line 189
    sget-object v3, Landroidx/work/impl/background/systemalarm/g;->l:Ljava/lang/String;

    .line 191
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 194
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 200
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 202
    iget-object v0, v0, Landroidx/work/impl/background/systemalarm/g;->b:Landroidx/work/impl/utils/taskexecutor/b;

    .line 204
    invoke-interface {v0}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 207
    move-result-object v0

    .line 208
    new-instance v2, Landroidx/work/impl/background/systemalarm/g$d;

    .line 210
    iget-object v3, p0, Landroidx/work/impl/background/systemalarm/g$a;->a:Landroidx/work/impl/background/systemalarm/g;

    .line 212
    invoke-direct {v2, v3}, Landroidx/work/impl/background/systemalarm/g$d;-><init>(Landroidx/work/impl/background/systemalarm/g;)V

    .line 215
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 218
    throw v1

    .line 219
    :cond_0
    :goto_0
    return-void

    .line 220
    :catchall_2
    move-exception v1

    .line 221
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 222
    throw v1
.end method
