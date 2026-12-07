.class Landroidx/media3/ui/i0$g;
.super Landroid/content/BroadcastReceiver;
.source "PlayerNotificationManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/ui/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "g"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/ui/i0;


# direct methods
.method private constructor <init>(Landroidx/media3/ui/i0;)V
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
    iput-object p1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/ui/i0;Landroidx/media3/ui/i0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/ui/i0$g;-><init>(Landroidx/media3/ui/i0;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 3
    invoke-static {p1}, Landroidx/media3/ui/i0;->e(Landroidx/media3/ui/i0;)Landroidx/media3/common/m1;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_a

    .line 9
    iget-object v0, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 11
    invoke-static {v0}, Landroidx/media3/ui/i0;->f(Landroidx/media3/ui/i0;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_a

    .line 17
    iget-object v0, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 19
    invoke-static {v0}, Landroidx/media3/ui/i0;->g(Landroidx/media3/ui/i0;)I

    .line 22
    move-result v0

    .line 23
    const-string v1, "INSTANCE_ID"

    .line 25
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 31
    invoke-static {v1}, Landroidx/media3/ui/i0;->g(Landroidx/media3/ui/i0;)I

    .line 34
    move-result v1

    .line 35
    if-eq v0, v1, :cond_0

    .line 37
    goto/16 :goto_0

    .line 39
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    const-string v1, "androidx.media3.ui.notification.play"

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 51
    invoke-static {p1}, Landroidx/media3/common/util/r1;->b1(Landroidx/media3/common/m1;)Z

    .line 54
    return-void

    .line 55
    :cond_1
    const-string v1, "androidx.media3.ui.notification.pause"

    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 63
    invoke-static {p1}, Landroidx/media3/common/util/r1;->a1(Landroidx/media3/common/m1;)Z

    .line 66
    return-void

    .line 67
    :cond_2
    const-string v1, "androidx.media3.ui.notification.prev"

    .line 69
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 75
    const/4 p2, 0x7

    .line 76
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_a

    .line 82
    invoke-interface {p1}, Landroidx/media3/common/m1;->x1()V

    .line 85
    return-void

    .line 86
    :cond_3
    const-string v1, "androidx.media3.ui.notification.rewind"

    .line 88
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_4

    .line 94
    const/16 p2, 0xb

    .line 96
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 99
    move-result p2

    .line 100
    if-eqz p2, :cond_a

    .line 102
    invoke-interface {p1}, Landroidx/media3/common/m1;->D2()V

    .line 105
    return-void

    .line 106
    :cond_4
    const-string v1, "androidx.media3.ui.notification.ffwd"

    .line 108
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_5

    .line 114
    const/16 p2, 0xc

    .line 116
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_a

    .line 122
    invoke-interface {p1}, Landroidx/media3/common/m1;->X0()V

    .line 125
    return-void

    .line 126
    :cond_5
    const-string v1, "androidx.media3.ui.notification.next"

    .line 128
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 134
    const/16 p2, 0x9

    .line 136
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_a

    .line 142
    invoke-interface {p1}, Landroidx/media3/common/m1;->Q1()V

    .line 145
    return-void

    .line 146
    :cond_6
    const-string v1, "androidx.media3.ui.notification.stop"

    .line 148
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_8

    .line 154
    const/4 p2, 0x3

    .line 155
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 158
    move-result p2

    .line 159
    if-eqz p2, :cond_7

    .line 161
    invoke-interface {p1}, Landroidx/media3/common/m1;->stop()V

    .line 164
    :cond_7
    const/16 p2, 0x14

    .line 166
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 169
    move-result p2

    .line 170
    if-eqz p2, :cond_a

    .line 172
    invoke-interface {p1}, Landroidx/media3/common/m1;->f1()V

    .line 175
    return-void

    .line 176
    :cond_8
    const-string v1, "androidx.media3.ui.notification.dismiss"

    .line 178
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_9

    .line 184
    iget-object p1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 186
    const/4 p2, 0x1

    .line 187
    invoke-static {p1, p2}, Landroidx/media3/ui/i0;->h(Landroidx/media3/ui/i0;Z)V

    .line 190
    return-void

    .line 191
    :cond_9
    if-eqz v0, :cond_a

    .line 193
    iget-object v1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 195
    invoke-static {v1}, Landroidx/media3/ui/i0;->i(Landroidx/media3/ui/i0;)Landroidx/media3/ui/i0$d;

    .line 198
    move-result-object v1

    .line 199
    if-eqz v1, :cond_a

    .line 201
    iget-object v1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 203
    invoke-static {v1}, Landroidx/media3/ui/i0;->c(Landroidx/media3/ui/i0;)Ljava/util/Map;

    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_a

    .line 213
    iget-object v1, p0, Landroidx/media3/ui/i0$g;->a:Landroidx/media3/ui/i0;

    .line 215
    invoke-static {v1}, Landroidx/media3/ui/i0;->i(Landroidx/media3/ui/i0;)Landroidx/media3/ui/i0$d;

    .line 218
    move-result-object v1

    .line 219
    invoke-interface {v1, p1, v0, p2}, Landroidx/media3/ui/i0$d;->b(Landroidx/media3/common/m1;Ljava/lang/String;Landroid/content/Intent;)V

    .line 222
    :cond_a
    :goto_0
    return-void
.end method
