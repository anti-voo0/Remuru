.class public Landroidx/media3/ui/i0;
.super Ljava/lang/Object;
.source "PlayerNotificationManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/ui/i0$d;,
        Landroidx/media3/ui/i0$e;,
        Landroidx/media3/ui/i0$h;,
        Landroidx/media3/ui/i0$i;,
        Landroidx/media3/ui/i0$g;,
        Landroidx/media3/ui/i0$f;,
        Landroidx/media3/ui/i0$b;,
        Landroidx/media3/ui/i0$j;,
        Landroidx/media3/ui/i0$k;,
        Landroidx/media3/ui/i0$c;
    }
.end annotation


# static fields
.field public static final P:Ljava/lang/String;

.field public static final Q:Ljava/lang/String;

.field public static final R:Ljava/lang/String;

.field public static final S:Ljava/lang/String;

.field public static final T:Ljava/lang/String;

.field public static final U:Ljava/lang/String;

.field public static final V:Ljava/lang/String;

.field public static final W:Ljava/lang/String;

.field private static final X:Ljava/lang/String;

.field private static final Y:I = 0x1

.field private static final Z:I = 0x2

.field private static a0:I


# instance fields
.field private A:Z

.field private B:Z

.field private C:Z

.field private D:Z

.field private E:Z

.field private F:Z

.field private G:I

.field private H:Z

.field private I:I

.field private J:I

.field private K:I
    .annotation build Landroidx/annotation/v;
    .end annotation
.end field

.field private L:I

.field private M:I

.field private N:Z

.field private O:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/String;

.field private final c:I

.field private final d:Landroidx/media3/ui/i0$e;

.field private final e:Landroidx/media3/ui/i0$h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Landroidx/media3/ui/i0$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final g:Landroid/os/Handler;

.field private final h:Landroidx/core/app/d0;

.field private final i:Landroid/content/IntentFilter;

.field private final j:Landroidx/media3/common/m1$g;

.field private final k:Landroidx/media3/ui/i0$g;

.field private final l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation
.end field

.field private final m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation
.end field

.field private final n:Landroid/app/PendingIntent;

.field private final o:I

.field private p:Landroidx/core/app/y$n;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation
.end field

.field private r:Landroidx/media3/common/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Z

.field private t:I

.field private u:Landroid/media/session/MediaSession$Token;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private v:Z

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "androidx.media3.ui.notification.play"

    sput-object v0, Landroidx/media3/ui/i0;->P:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.pause"

    sput-object v0, Landroidx/media3/ui/i0;->Q:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.prev"

    sput-object v0, Landroidx/media3/ui/i0;->R:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.next"

    sput-object v0, Landroidx/media3/ui/i0;->S:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.ffwd"

    sput-object v0, Landroidx/media3/ui/i0;->T:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.rewind"

    sput-object v0, Landroidx/media3/ui/i0;->U:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.stop"

    sput-object v0, Landroidx/media3/ui/i0;->V:Ljava/lang/String;

    const-string v0, "INSTANCE_ID"

    sput-object v0, Landroidx/media3/ui/i0;->W:Ljava/lang/String;

    const-string v0, "androidx.media3.ui.notification.dismiss"

    sput-object v0, Landroidx/media3/ui/i0;->X:Ljava/lang/String;

    return-void
.end method

.method protected constructor <init>(Landroid/content/Context;Ljava/lang/String;ILandroidx/media3/ui/i0$e;Landroidx/media3/ui/i0$h;Landroidx/media3/ui/i0$d;IIIIIIIILjava/lang/String;)V
    .locals 10
    .param p5    # Landroidx/media3/ui/i0$h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/ui/i0$d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p15    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object v1

    .line 10
    iput-object v1, p0, Landroidx/media3/ui/i0;->a:Landroid/content/Context;

    .line 12
    iput-object p2, p0, Landroidx/media3/ui/i0;->b:Ljava/lang/String;

    .line 14
    iput p3, p0, Landroidx/media3/ui/i0;->c:I

    .line 16
    iput-object p4, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 18
    iput-object p5, p0, Landroidx/media3/ui/i0;->e:Landroidx/media3/ui/i0$h;

    .line 20
    iput-object v0, p0, Landroidx/media3/ui/i0;->f:Landroidx/media3/ui/i0$d;

    .line 22
    move/from16 p1, p7

    .line 24
    iput p1, p0, Landroidx/media3/ui/i0;->K:I

    .line 26
    move-object/from16 p1, p15

    .line 28
    iput-object p1, p0, Landroidx/media3/ui/i0;->O:Ljava/lang/String;

    .line 30
    sget v2, Landroidx/media3/ui/i0;->a0:I

    .line 32
    add-int/lit8 p1, v2, 0x1

    .line 34
    sput p1, Landroidx/media3/ui/i0;->a0:I

    .line 36
    iput v2, p0, Landroidx/media3/ui/i0;->o:I

    .line 38
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 41
    move-result-object p1

    .line 42
    new-instance p2, Landroidx/media3/ui/h0;

    .line 44
    invoke-direct {p2, p0}, Landroidx/media3/ui/h0;-><init>(Landroidx/media3/ui/i0;)V

    .line 47
    invoke-static {p1, p2}, Landroidx/media3/common/util/r1;->I(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Landroidx/media3/ui/i0;->g:Landroid/os/Handler;

    .line 53
    invoke-static {v1}, Landroidx/core/app/d0;->q(Landroid/content/Context;)Landroidx/core/app/d0;

    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Landroidx/media3/ui/i0;->h:Landroidx/core/app/d0;

    .line 59
    new-instance p1, Landroidx/media3/ui/i0$i;

    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-direct {p1, p0, p2}, Landroidx/media3/ui/i0$i;-><init>(Landroidx/media3/ui/i0;Landroidx/media3/ui/i0$a;)V

    .line 65
    iput-object p1, p0, Landroidx/media3/ui/i0;->j:Landroidx/media3/common/m1$g;

    .line 67
    new-instance p1, Landroidx/media3/ui/i0$g;

    .line 69
    invoke-direct {p1, p0, p2}, Landroidx/media3/ui/i0$g;-><init>(Landroidx/media3/ui/i0;Landroidx/media3/ui/i0$a;)V

    .line 72
    iput-object p1, p0, Landroidx/media3/ui/i0;->k:Landroidx/media3/ui/i0$g;

    .line 74
    new-instance p1, Landroid/content/IntentFilter;

    .line 76
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 79
    iput-object p1, p0, Landroidx/media3/ui/i0;->i:Landroid/content/IntentFilter;

    .line 81
    const/4 p1, 0x1

    .line 82
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->v:Z

    .line 84
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->w:Z

    .line 86
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->D:Z

    .line 88
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->E:Z

    .line 90
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->z:Z

    .line 92
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->A:Z

    .line 94
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->H:Z

    .line 96
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->N:Z

    .line 98
    const/4 p2, 0x0

    .line 99
    iput p2, p0, Landroidx/media3/ui/i0;->J:I

    .line 101
    iput p2, p0, Landroidx/media3/ui/i0;->I:I

    .line 103
    const/4 p2, -0x1

    .line 104
    iput p2, p0, Landroidx/media3/ui/i0;->M:I

    .line 106
    iput p1, p0, Landroidx/media3/ui/i0;->G:I

    .line 108
    iput p1, p0, Landroidx/media3/ui/i0;->L:I

    .line 110
    move/from16 v3, p8

    .line 112
    move/from16 v4, p9

    .line 114
    move/from16 v5, p10

    .line 116
    move/from16 v6, p11

    .line 118
    move/from16 v7, p12

    .line 120
    move/from16 v8, p13

    .line 122
    move/from16 v9, p14

    .line 124
    invoke-static/range {v1 .. v9}, Landroidx/media3/ui/i0;->l(Landroid/content/Context;IIIIIIII)Ljava/util/Map;

    .line 127
    move-result-object p1

    .line 128
    iput-object p1, p0, Landroidx/media3/ui/i0;->l:Ljava/util/Map;

    .line 130
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 133
    move-result-object p1

    .line 134
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 137
    move-result-object p1

    .line 138
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    move-result p2

    .line 142
    if-eqz p2, :cond_0

    .line 144
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    move-result-object p2

    .line 148
    check-cast p2, Ljava/lang/String;

    .line 150
    iget-object p3, p0, Landroidx/media3/ui/i0;->i:Landroid/content/IntentFilter;

    .line 152
    invoke-virtual {p3, p2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 155
    goto :goto_0

    .line 156
    :cond_0
    if-eqz v0, :cond_1

    .line 158
    iget p1, p0, Landroidx/media3/ui/i0;->o:I

    .line 160
    invoke-interface {v0, v1, p1}, Landroidx/media3/ui/i0$d;->a(Landroid/content/Context;I)Ljava/util/Map;

    .line 163
    move-result-object p1

    .line 164
    goto :goto_1

    .line 165
    :cond_1
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 167
    :goto_1
    iput-object p1, p0, Landroidx/media3/ui/i0;->m:Ljava/util/Map;

    .line 169
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 172
    move-result-object p1

    .line 173
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 176
    move-result-object p1

    .line 177
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    move-result p2

    .line 181
    if-eqz p2, :cond_2

    .line 183
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    move-result-object p2

    .line 187
    check-cast p2, Ljava/lang/String;

    .line 189
    iget-object p3, p0, Landroidx/media3/ui/i0;->i:Landroid/content/IntentFilter;

    .line 191
    invoke-virtual {p3, p2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 194
    goto :goto_2

    .line 195
    :cond_2
    iget p1, p0, Landroidx/media3/ui/i0;->o:I

    .line 197
    const-string p2, "androidx.media3.ui.notification.dismiss"

    .line 199
    invoke-static {p2, v1, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 202
    move-result-object p1

    .line 203
    iput-object p1, p0, Landroidx/media3/ui/i0;->n:Landroid/app/PendingIntent;

    .line 205
    iget-object p1, p0, Landroidx/media3/ui/i0;->i:Landroid/content/IntentFilter;

    .line 207
    invoke-virtual {p1, p2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 210
    return-void
.end method

.method private P(Landroidx/media3/common/m1;Landroid/graphics/Bitmap;)V
    .locals 3
    .param p2    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/ui/i0;->o(Landroidx/media3/common/m1;)Z

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/ui/i0;->p:Landroidx/core/app/y$n;

    .line 7
    invoke-virtual {p0, p1, v1, v0, p2}, Landroidx/media3/ui/i0;->k(Landroidx/media3/common/m1;Landroidx/core/app/y$n;ZLandroid/graphics/Bitmap;)Landroidx/core/app/y$n;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/media3/ui/i0;->p:Landroidx/core/app/y$n;

    .line 13
    if-nez p1, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, Landroidx/media3/ui/i0;->Q(Z)V

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroidx/core/app/y$n;->h()Landroid/app/Notification;

    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Landroidx/media3/ui/i0;->h:Landroidx/core/app/d0;

    .line 26
    iget v1, p0, Landroidx/media3/ui/i0;->c:I

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p2, v2, v1, p1}, Landroidx/core/app/d0;->G(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 32
    iget-boolean p1, p0, Landroidx/media3/ui/i0;->s:Z

    .line 34
    if-nez p1, :cond_1

    .line 36
    iget-object p1, p0, Landroidx/media3/ui/i0;->a:Landroid/content/Context;

    .line 38
    iget-object p2, p0, Landroidx/media3/ui/i0;->k:Landroidx/media3/ui/i0$g;

    .line 40
    iget-object v1, p0, Landroidx/media3/ui/i0;->i:Landroid/content/IntentFilter;

    .line 42
    invoke-static {p1, p2, v1}, Landroidx/media3/common/util/r1;->g2(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 45
    :cond_1
    iget-object p1, p0, Landroidx/media3/ui/i0;->e:Landroidx/media3/ui/i0$h;

    .line 47
    if-eqz p1, :cond_2

    .line 49
    if-nez v0, :cond_2

    .line 51
    iget-boolean p1, p0, Landroidx/media3/ui/i0;->s:Z

    .line 53
    :cond_2
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->s:Z

    .line 56
    return-void
.end method

.method private Q(Z)V
    .locals 2

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/ui/i0;->s:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->s:Z

    .line 8
    iget-object p1, p0, Landroidx/media3/ui/i0;->g:Landroid/os/Handler;

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    iget-object p1, p0, Landroidx/media3/ui/i0;->h:Landroidx/core/app/d0;

    .line 16
    iget v0, p0, Landroidx/media3/ui/i0;->c:I

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1, v0}, Landroidx/core/app/d0;->d(Ljava/lang/String;I)V

    .line 22
    iget-object p1, p0, Landroidx/media3/ui/i0;->a:Landroid/content/Context;

    .line 24
    iget-object v0, p0, Landroidx/media3/ui/i0;->k:Landroidx/media3/ui/i0$g;

    .line 26
    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 29
    :cond_0
    return-void
.end method

.method public static synthetic a(Landroidx/media3/ui/i0;Landroid/os/Message;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/ui/i0;->p(Landroid/os/Message;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic b(Landroidx/media3/ui/i0;Landroid/graphics/Bitmap;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/ui/i0;->s(Landroid/graphics/Bitmap;I)V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/ui/i0;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/ui/i0;->m:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/ui/i0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/ui/i0;->r()V

    .line 4
    return-void
.end method

.method static synthetic e(Landroidx/media3/ui/i0;)Landroidx/media3/common/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/ui/i0;->r:Landroidx/media3/common/m1;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/ui/i0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/ui/i0;->s:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/ui/i0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/ui/i0;->o:I

    .line 3
    return p0
.end method

.method static synthetic h(Landroidx/media3/ui/i0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/ui/i0;->Q(Z)V

    .line 4
    return-void
.end method

.method static synthetic i(Landroidx/media3/ui/i0;)Landroidx/media3/ui/i0$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/ui/i0;->f:Landroidx/media3/ui/i0$d;

    .line 3
    return-object p0
.end method

.method private static j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    invoke-direct {v0, p0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    move-result-object p0

    .line 14
    const-string v0, "INSTANCE_ID"

    .line 16
    invoke-virtual {p0, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 19
    const/high16 v0, 0xc000000

    .line 21
    invoke-static {p1, p2, p0, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private static l(Landroid/content/Context;IIIIIIII)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "IIIIIIII)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v1, Landroidx/core/app/y$b;

    .line 8
    sget v2, Landroidx/media3/ui/u0$k;->l:I

    .line 10
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    move-result-object v2

    .line 14
    const-string v3, "androidx.media3.ui.notification.play"

    .line 16
    invoke-static {v3, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 19
    move-result-object v4

    .line 20
    invoke-direct {v1, p2, v2, v4}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 23
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    new-instance p2, Landroidx/core/app/y$b;

    .line 28
    sget v1, Landroidx/media3/ui/u0$k;->k:I

    .line 30
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    const-string v2, "androidx.media3.ui.notification.pause"

    .line 36
    invoke-static {v2, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 39
    move-result-object v3

    .line 40
    invoke-direct {p2, p3, v1, v3}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 43
    invoke-virtual {v0, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    new-instance p2, Landroidx/core/app/y$b;

    .line 48
    sget p3, Landroidx/media3/ui/u0$k;->x:I

    .line 50
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    move-result-object p3

    .line 54
    const-string v1, "androidx.media3.ui.notification.stop"

    .line 56
    invoke-static {v1, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 59
    move-result-object v2

    .line 60
    invoke-direct {p2, p4, p3, v2}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 63
    invoke-virtual {v0, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    new-instance p2, Landroidx/core/app/y$b;

    .line 68
    sget p3, Landroidx/media3/ui/u0$k;->r:I

    .line 70
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    move-result-object p3

    .line 74
    const-string p4, "androidx.media3.ui.notification.rewind"

    .line 76
    invoke-static {p4, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 79
    move-result-object v1

    .line 80
    invoke-direct {p2, p5, p3, v1}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 83
    invoke-virtual {v0, p4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    new-instance p2, Landroidx/core/app/y$b;

    .line 88
    sget p3, Landroidx/media3/ui/u0$k;->d:I

    .line 90
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    move-result-object p3

    .line 94
    const-string p4, "androidx.media3.ui.notification.ffwd"

    .line 96
    invoke-static {p4, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 99
    move-result-object p5

    .line 100
    invoke-direct {p2, p6, p3, p5}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 103
    invoke-virtual {v0, p4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    new-instance p2, Landroidx/core/app/y$b;

    .line 108
    sget p3, Landroidx/media3/ui/u0$k;->n:I

    .line 110
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    move-result-object p3

    .line 114
    const-string p4, "androidx.media3.ui.notification.prev"

    .line 116
    invoke-static {p4, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 119
    move-result-object p5

    .line 120
    invoke-direct {p2, p7, p3, p5}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 123
    invoke-virtual {v0, p4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    new-instance p2, Landroidx/core/app/y$b;

    .line 128
    sget p3, Landroidx/media3/ui/u0$k;->h:I

    .line 130
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    move-result-object p3

    .line 134
    const-string p4, "androidx.media3.ui.notification.next"

    .line 136
    invoke-static {p4, p0, p1}, Landroidx/media3/ui/i0;->j(Ljava/lang/String;Landroid/content/Context;I)Landroid/app/PendingIntent;

    .line 139
    move-result-object p0

    .line 140
    invoke-direct {p2, p8, p3, p0}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 143
    invoke-virtual {v0, p4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    return-object v0
.end method

.method private p(Landroid/os/Message;)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/ui/i0;->r:Landroidx/media3/common/m1;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    iget-boolean v2, p0, Landroidx/media3/ui/i0;->s:Z

    .line 17
    if-eqz v2, :cond_2

    .line 19
    iget v2, p0, Landroidx/media3/ui/i0;->t:I

    .line 21
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroid/graphics/Bitmap;

    .line 29
    invoke-direct {p0, v0, p1}, Landroidx/media3/ui/i0;->P(Landroidx/media3/common/m1;Landroid/graphics/Bitmap;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Landroidx/media3/ui/i0;->r:Landroidx/media3/common/m1;

    .line 35
    if-eqz p1, :cond_2

    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-direct {p0, p1, v0}, Landroidx/media3/ui/i0;->P(Landroidx/media3/common/m1;Landroid/graphics/Bitmap;)V

    .line 41
    :cond_2
    :goto_0
    return v1
.end method

.method private r()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/i0;->g:Landroid/os/Handler;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/ui/i0;->g:Landroid/os/Handler;

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 15
    :cond_0
    return-void
.end method

.method private s(Landroid/graphics/Bitmap;I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/i0;->g:Landroid/os/Handler;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, -0x1

    .line 5
    invoke-virtual {v0, v1, p2, v2, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 12
    return-void
.end method

.method private static x(Landroidx/core/app/y$n;Landroid/graphics/Bitmap;)V
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/core/app/y$n;->b0(Landroid/graphics/Bitmap;)Landroidx/core/app/y$n;

    .line 4
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->M:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, -0x2

    .line 7
    if-eq p1, v0, :cond_2

    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 12
    if-eqz p1, :cond_2

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 26
    throw p1

    .line 27
    :cond_2
    :goto_0
    iput p1, p0, Landroidx/media3/ui/i0;->M:I

    .line 29
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 32
    return-void
.end method

.method public B(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->E:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->E:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final C(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->K:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Landroidx/media3/ui/i0;->K:I

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final D(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->N:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->N:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final E(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->A:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->A:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final F(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->C:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->C:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->y:Z

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 15
    :cond_1
    return-void
.end method

.method public final G(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->w:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->w:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final H(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->y:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->y:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->C:Z

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 15
    :cond_1
    return-void
.end method

.method public final I(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->D:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->D:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final J(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->v:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->v:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final K(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->x:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->x:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->B:Z

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 15
    :cond_1
    return-void
.end method

.method public final L(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->z:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->z:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final M(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->B:Z

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->B:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->x:Z

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 15
    :cond_1
    return-void
.end method

.method public final N(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->F:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->F:Z

    .line 8
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 11
    return-void
.end method

.method public final O(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->L:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, -0x1

    .line 7
    if-eq p1, v0, :cond_2

    .line 9
    if-eqz p1, :cond_2

    .line 11
    const/4 v0, 0x1

    .line 12
    if-ne p1, v0, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 20
    throw p1

    .line 21
    :cond_2
    :goto_0
    iput p1, p0, Landroidx/media3/ui/i0;->L:I

    .line 23
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 26
    return-void
.end method

.method protected k(Landroidx/media3/common/m1;Landroidx/core/app/y$n;ZLandroid/graphics/Bitmap;)Landroidx/core/app/y$n;
    .locals 9
    .param p2    # Landroidx/core/app/y$n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 9
    const/16 v0, 0x11

    .line 11
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->b0(I)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-interface {p1}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iput-object v1, p0, Landroidx/media3/ui/i0;->q:Ljava/util/List;

    .line 29
    return-object v1

    .line 30
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/ui/i0;->n(Landroidx/media3/common/m1;)Ljava/util/List;

    .line 33
    move-result-object v0

    .line 34
    new-instance v3, Ljava/util/ArrayList;

    .line 36
    move-object v4, v0

    .line 37
    check-cast v4, Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result v5

    .line 43
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    const/4 v5, 0x0

    .line 47
    move v6, v5

    .line 48
    :goto_0
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 51
    move-result v7

    .line 52
    if-ge v6, v7, :cond_3

    .line 54
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Ljava/lang/String;

    .line 60
    iget-object v8, p0, Landroidx/media3/ui/i0;->l:Ljava/util/Map;

    .line 62
    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_1

    .line 68
    iget-object v8, p0, Landroidx/media3/ui/i0;->l:Ljava/util/Map;

    .line 70
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Landroidx/core/app/y$b;

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    iget-object v8, p0, Landroidx/media3/ui/i0;->m:Ljava/util/Map;

    .line 79
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Landroidx/core/app/y$b;

    .line 85
    :goto_1
    if-eqz v7, :cond_2

    .line 87
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    if-eqz p2, :cond_4

    .line 95
    iget-object v4, p0, Landroidx/media3/ui/i0;->q:Ljava/util/List;

    .line 97
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_5

    .line 103
    :cond_4
    new-instance p2, Landroidx/core/app/y$n;

    .line 105
    iget-object v4, p0, Landroidx/media3/ui/i0;->a:Landroid/content/Context;

    .line 107
    iget-object v6, p0, Landroidx/media3/ui/i0;->b:Ljava/lang/String;

    .line 109
    invoke-direct {p2, v4, v6}, Landroidx/core/app/y$n;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 112
    iput-object v3, p0, Landroidx/media3/ui/i0;->q:Ljava/util/List;

    .line 114
    move v4, v5

    .line 115
    :goto_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 118
    move-result v6

    .line 119
    if-ge v4, v6, :cond_5

    .line 121
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 124
    move-result-object v6

    .line 125
    check-cast v6, Landroidx/core/app/y$b;

    .line 127
    invoke-virtual {p2, v6}, Landroidx/core/app/y$n;->b(Landroidx/core/app/y$b;)Landroidx/core/app/y$n;

    .line 130
    add-int/lit8 v4, v4, 0x1

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    invoke-virtual {p0, v0, p1}, Landroidx/media3/ui/i0;->m(Ljava/util/List;Landroidx/media3/common/m1;)[I

    .line 136
    move-result-object v0

    .line 137
    new-instance v3, Landroidx/media3/ui/i0$f;

    .line 139
    iget-object v4, p0, Landroidx/media3/ui/i0;->u:Landroid/media/session/MediaSession$Token;

    .line 141
    invoke-direct {v3, v4, v0}, Landroidx/media3/ui/i0$f;-><init>(Landroid/media/session/MediaSession$Token;[I)V

    .line 144
    invoke-virtual {p2, v3}, Landroidx/core/app/y$n;->z0(Landroidx/core/app/y$y;)Landroidx/core/app/y$n;

    .line 147
    iget-object v0, p0, Landroidx/media3/ui/i0;->n:Landroid/app/PendingIntent;

    .line 149
    invoke-virtual {p2, v0}, Landroidx/core/app/y$n;->T(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;

    .line 152
    iget v0, p0, Landroidx/media3/ui/i0;->G:I

    .line 154
    invoke-virtual {p2, v0}, Landroidx/core/app/y$n;->D(I)Landroidx/core/app/y$n;

    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0, p3}, Landroidx/core/app/y$n;->i0(Z)Landroidx/core/app/y$n;

    .line 161
    move-result-object p3

    .line 162
    iget v0, p0, Landroidx/media3/ui/i0;->J:I

    .line 164
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->I(I)Landroidx/core/app/y$n;

    .line 167
    move-result-object p3

    .line 168
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->H:Z

    .line 170
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->J(Z)Landroidx/core/app/y$n;

    .line 173
    move-result-object p3

    .line 174
    iget v0, p0, Landroidx/media3/ui/i0;->K:I

    .line 176
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->t0(I)Landroidx/core/app/y$n;

    .line 179
    move-result-object p3

    .line 180
    iget v0, p0, Landroidx/media3/ui/i0;->L:I

    .line 182
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->G0(I)Landroidx/core/app/y$n;

    .line 185
    move-result-object p3

    .line 186
    iget v0, p0, Landroidx/media3/ui/i0;->M:I

    .line 188
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->k0(I)Landroidx/core/app/y$n;

    .line 191
    move-result-object p3

    .line 192
    iget v0, p0, Landroidx/media3/ui/i0;->I:I

    .line 194
    invoke-virtual {p3, v0}, Landroidx/core/app/y$n;->S(I)Landroidx/core/app/y$n;

    .line 197
    iget-boolean p3, p0, Landroidx/media3/ui/i0;->N:Z

    .line 199
    if-eqz p3, :cond_6

    .line 201
    const/16 p3, 0x10

    .line 203
    invoke-interface {p1, p3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 206
    move-result p3

    .line 207
    if-eqz p3, :cond_6

    .line 209
    invoke-interface {p1}, Landroidx/media3/common/m1;->l()Z

    .line 212
    move-result p3

    .line 213
    if-eqz p3, :cond_6

    .line 215
    invoke-interface {p1}, Landroidx/media3/common/m1;->w()Z

    .line 218
    move-result p3

    .line 219
    if-nez p3, :cond_6

    .line 221
    invoke-interface {p1}, Landroidx/media3/common/m1;->K1()Z

    .line 224
    move-result p3

    .line 225
    if-nez p3, :cond_6

    .line 227
    invoke-interface {p1}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 230
    move-result-object p3

    .line 231
    iget p3, p3, Landroidx/media3/common/l1;->a:F

    .line 233
    const/high16 v0, 0x3f800000    # 1.0f

    .line 235
    cmpl-float p3, p3, v0

    .line 237
    if-nez p3, :cond_6

    .line 239
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 242
    move-result-wide v3

    .line 243
    invoke-interface {p1}, Landroidx/media3/common/m1;->h2()J

    .line 246
    move-result-wide v5

    .line 247
    sub-long/2addr v3, v5

    .line 248
    invoke-virtual {p2, v3, v4}, Landroidx/core/app/y$n;->H0(J)Landroidx/core/app/y$n;

    .line 251
    move-result-object p3

    .line 252
    invoke-virtual {p3, v2}, Landroidx/core/app/y$n;->r0(Z)Landroidx/core/app/y$n;

    .line 255
    move-result-object p3

    .line 256
    invoke-virtual {p3, v2}, Landroidx/core/app/y$n;->E0(Z)Landroidx/core/app/y$n;

    .line 259
    goto :goto_3

    .line 260
    :cond_6
    invoke-virtual {p2, v5}, Landroidx/core/app/y$n;->r0(Z)Landroidx/core/app/y$n;

    .line 263
    move-result-object p3

    .line 264
    invoke-virtual {p3, v5}, Landroidx/core/app/y$n;->E0(Z)Landroidx/core/app/y$n;

    .line 267
    :goto_3
    iget-object p3, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 269
    invoke-interface {p3, p1}, Landroidx/media3/ui/i0$e;->d(Landroidx/media3/common/m1;)Ljava/lang/CharSequence;

    .line 272
    move-result-object p3

    .line 273
    invoke-virtual {p2, p3}, Landroidx/core/app/y$n;->O(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    .line 276
    iget-object p3, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 278
    invoke-interface {p3, p1}, Landroidx/media3/ui/i0$e;->c(Landroidx/media3/common/m1;)Ljava/lang/CharSequence;

    .line 281
    move-result-object p3

    .line 282
    invoke-virtual {p2, p3}, Landroidx/core/app/y$n;->N(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    .line 285
    iget-object p3, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 287
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    invoke-virtual {p2, v1}, Landroidx/core/app/y$n;->A0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    .line 293
    if-nez p4, :cond_7

    .line 295
    iget-object p3, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 297
    new-instance p4, Landroidx/media3/ui/i0$b;

    .line 299
    iget v0, p0, Landroidx/media3/ui/i0;->t:I

    .line 301
    add-int/2addr v0, v2

    .line 302
    iput v0, p0, Landroidx/media3/ui/i0;->t:I

    .line 304
    invoke-direct {p4, p0, v0, v1}, Landroidx/media3/ui/i0$b;-><init>(Landroidx/media3/ui/i0;ILandroidx/media3/ui/i0$a;)V

    .line 307
    invoke-interface {p3, p1, p4}, Landroidx/media3/ui/i0$e;->a(Landroidx/media3/common/m1;Landroidx/media3/ui/i0$b;)Landroid/graphics/Bitmap;

    .line 310
    move-result-object p4

    .line 311
    :cond_7
    invoke-virtual {p2, p4}, Landroidx/core/app/y$n;->b0(Landroid/graphics/Bitmap;)Landroidx/core/app/y$n;

    .line 314
    iget-object p3, p0, Landroidx/media3/ui/i0;->d:Landroidx/media3/ui/i0$e;

    .line 316
    invoke-interface {p3, p1}, Landroidx/media3/ui/i0$e;->e(Landroidx/media3/common/m1;)Landroid/app/PendingIntent;

    .line 319
    move-result-object p1

    .line 320
    invoke-virtual {p2, p1}, Landroidx/core/app/y$n;->M(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;

    .line 323
    iget-object p1, p0, Landroidx/media3/ui/i0;->O:Ljava/lang/String;

    .line 325
    if-eqz p1, :cond_8

    .line 327
    invoke-virtual {p2, p1}, Landroidx/core/app/y$n;->Y(Ljava/lang/String;)Landroidx/core/app/y$n;

    .line 330
    :cond_8
    invoke-virtual {p2, v2}, Landroidx/core/app/y$n;->j0(Z)Landroidx/core/app/y$n;

    .line 333
    return-object p2
.end method

.method protected m(Ljava/util/List;Landroidx/media3/common/m1;)[I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/media3/common/m1;",
            ")[I"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "androidx.media3.ui.notification.pause"

    .line 3
    invoke-interface {p1, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 6
    move-result v0

    .line 7
    const-string v1, "androidx.media3.ui.notification.play"

    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 12
    move-result v1

    .line 13
    iget-boolean v2, p0, Landroidx/media3/ui/i0;->x:Z

    .line 15
    const/4 v3, -0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    const-string v2, "androidx.media3.ui.notification.prev"

    .line 20
    invoke-interface {p1, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 23
    move-result v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-boolean v2, p0, Landroidx/media3/ui/i0;->B:Z

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const-string v2, "androidx.media3.ui.notification.rewind"

    .line 31
    invoke-interface {p1, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 34
    move-result v2

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v2, v3

    .line 37
    :goto_0
    iget-boolean v4, p0, Landroidx/media3/ui/i0;->y:Z

    .line 39
    if-eqz v4, :cond_2

    .line 41
    const-string v4, "androidx.media3.ui.notification.next"

    .line 43
    invoke-interface {p1, v4}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 46
    move-result p1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-boolean v4, p0, Landroidx/media3/ui/i0;->C:Z

    .line 50
    if-eqz v4, :cond_3

    .line 52
    const-string v4, "androidx.media3.ui.notification.ffwd"

    .line 54
    invoke-interface {p1, v4}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 57
    move-result p1

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    move p1, v3

    .line 60
    :goto_1
    const/4 v4, 0x3

    .line 61
    new-array v4, v4, [I

    .line 63
    const/4 v5, 0x0

    .line 64
    if-eq v2, v3, :cond_4

    .line 66
    aput v2, v4, v5

    .line 68
    const/4 v5, 0x1

    .line 69
    :cond_4
    iget-boolean v2, p0, Landroidx/media3/ui/i0;->E:Z

    .line 71
    invoke-static {p2, v2}, Landroidx/media3/common/util/r1;->w2(Landroidx/media3/common/m1;Z)Z

    .line 74
    move-result p2

    .line 75
    if-eq v0, v3, :cond_5

    .line 77
    if-nez p2, :cond_5

    .line 79
    add-int/lit8 p2, v5, 0x1

    .line 81
    aput v0, v4, v5

    .line 83
    :goto_2
    move v5, p2

    .line 84
    goto :goto_3

    .line 85
    :cond_5
    if-eq v1, v3, :cond_6

    .line 87
    if-eqz p2, :cond_6

    .line 89
    add-int/lit8 p2, v5, 0x1

    .line 91
    aput v1, v4, v5

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    :goto_3
    if-eq p1, v3, :cond_7

    .line 96
    add-int/lit8 p2, v5, 0x1

    .line 98
    aput p1, v4, v5

    .line 100
    move v5, p2

    .line 101
    :cond_7
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([II)[I

    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method protected n(Landroidx/media3/common/m1;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m1;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->b0(I)Z

    .line 5
    move-result v0

    .line 6
    const/16 v1, 0xb

    .line 8
    invoke-interface {p1, v1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 11
    move-result v1

    .line 12
    const/16 v2, 0xc

    .line 14
    invoke-interface {p1, v2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 17
    move-result v2

    .line 18
    const/16 v3, 0x9

    .line 20
    invoke-interface {p1, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 23
    move-result v3

    .line 24
    new-instance v4, Ljava/util/ArrayList;

    .line 26
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 29
    iget-boolean v5, p0, Landroidx/media3/ui/i0;->v:Z

    .line 31
    if-eqz v5, :cond_0

    .line 33
    if-eqz v0, :cond_0

    .line 35
    const-string v0, "androidx.media3.ui.notification.prev"

    .line 37
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->z:Z

    .line 42
    if-eqz v0, :cond_1

    .line 44
    if-eqz v1, :cond_1

    .line 46
    const-string v0, "androidx.media3.ui.notification.rewind"

    .line 48
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->D:Z

    .line 53
    if-eqz v0, :cond_3

    .line 55
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->E:Z

    .line 57
    invoke-static {p1, v0}, Landroidx/media3/common/util/r1;->w2(Landroidx/media3/common/m1;Z)Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 63
    const-string v0, "androidx.media3.ui.notification.play"

    .line 65
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const-string v0, "androidx.media3.ui.notification.pause"

    .line 71
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    :cond_3
    :goto_0
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->A:Z

    .line 76
    if-eqz v0, :cond_4

    .line 78
    if-eqz v2, :cond_4

    .line 80
    const-string v0, "androidx.media3.ui.notification.ffwd"

    .line 82
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    :cond_4
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->w:Z

    .line 87
    if-eqz v0, :cond_5

    .line 89
    if-eqz v3, :cond_5

    .line 91
    const-string v0, "androidx.media3.ui.notification.next"

    .line 93
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    :cond_5
    iget-object v0, p0, Landroidx/media3/ui/i0;->f:Landroidx/media3/ui/i0$d;

    .line 98
    if-eqz v0, :cond_6

    .line 100
    invoke-interface {v0, p1}, Landroidx/media3/ui/i0$d;->c(Landroidx/media3/common/m1;)Ljava/util/List;

    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 107
    :cond_6
    iget-boolean p1, p0, Landroidx/media3/ui/i0;->F:Z

    .line 109
    if-eqz p1, :cond_7

    .line 111
    const-string p1, "androidx.media3.ui.notification.stop"

    .line 113
    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    :cond_7
    return-object v4
.end method

.method protected o(Landroidx/media3/common/m1;)Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_1

    .line 11
    :cond_0
    invoke-interface {p1}, Landroidx/media3/common/m1;->p0()Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public final q()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/media3/ui/i0;->r()V

    .line 8
    :cond_0
    return-void
.end method

.method public final t(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->G:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_2

    .line 8
    const/4 v0, 0x1

    .line 9
    if-eq p1, v0, :cond_2

    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p1, v0, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 20
    throw p1

    .line 21
    :cond_2
    :goto_0
    iput p1, p0, Landroidx/media3/ui/i0;->G:I

    .line 23
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 26
    return-void
.end method

.method public final u(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->J:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Landroidx/media3/ui/i0;->J:I

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final v(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/ui/i0;->H:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/ui/i0;->H:Z

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final w(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/i0;->I:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Landroidx/media3/ui/i0;->I:I

    .line 7
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 10
    :cond_0
    return-void
.end method

.method public final y(Landroid/media/session/MediaSession$Token;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/i0;->u:Landroid/media/session/MediaSession$Token;

    .line 3
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/media3/ui/i0;->u:Landroid/media/session/MediaSession$Token;

    .line 11
    invoke-virtual {p0}, Landroidx/media3/ui/i0;->q()V

    .line 14
    :cond_0
    return-void
.end method

.method public final z(Landroidx/media3/common/m1;)V
    .locals 4
    .param p1    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v3

    .line 16
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 19
    if-eqz p1, :cond_2

    .line 21
    invoke-interface {p1}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 28
    move-result-object v1

    .line 29
    if-ne v0, v1, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v2, v3

    .line 33
    :cond_2
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 36
    iget-object v0, p0, Landroidx/media3/ui/i0;->r:Landroidx/media3/common/m1;

    .line 38
    if-ne v0, p1, :cond_3

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    if-eqz v0, :cond_4

    .line 43
    iget-object v1, p0, Landroidx/media3/ui/i0;->j:Landroidx/media3/common/m1$g;

    .line 45
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->H1(Landroidx/media3/common/m1$g;)V

    .line 48
    if-nez p1, :cond_4

    .line 50
    invoke-direct {p0, v3}, Landroidx/media3/ui/i0;->Q(Z)V

    .line 53
    :cond_4
    iput-object p1, p0, Landroidx/media3/ui/i0;->r:Landroidx/media3/common/m1;

    .line 55
    if-eqz p1, :cond_5

    .line 57
    iget-object v0, p0, Landroidx/media3/ui/i0;->j:Landroidx/media3/common/m1$g;

    .line 59
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->L1(Landroidx/media3/common/m1$g;)V

    .line 62
    invoke-direct {p0}, Landroidx/media3/ui/i0;->r()V

    .line 65
    :cond_5
    :goto_2
    return-void
.end method
