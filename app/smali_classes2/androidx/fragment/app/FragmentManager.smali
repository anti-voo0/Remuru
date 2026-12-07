.class public abstract Landroidx/fragment/app/FragmentManager;
.super Ljava/lang/Object;
.source "FragmentManager.java"

# interfaces
.implements Landroidx/fragment/app/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/FragmentManager$p;,
        Landroidx/fragment/app/FragmentManager$t;,
        Landroidx/fragment/app/FragmentManager$q;,
        Landroidx/fragment/app/FragmentManager$u;,
        Landroidx/fragment/app/FragmentManager$l;,
        Landroidx/fragment/app/FragmentManager$r;,
        Landroidx/fragment/app/FragmentManager$s;,
        Landroidx/fragment/app/FragmentManager$k;,
        Landroidx/fragment/app/FragmentManager$o;,
        Landroidx/fragment/app/FragmentManager$m;,
        Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;,
        Landroidx/fragment/app/FragmentManager$n;
    }
.end annotation


# static fields
.field private static final U:Ljava/lang/String;

.field private static final V:Ljava/lang/String;

.field private static final W:Ljava/lang/String;

.field private static final X:Ljava/lang/String;

.field private static Y:Z = false

.field public static final Z:Ljava/lang/String;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field static a0:Z = true

.field public static final b0:I = 0x1

.field private static final c0:Ljava/lang/String;


# instance fields
.field A:Landroidx/fragment/app/Fragment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private B:Landroidx/fragment/app/y;

.field private C:Landroidx/fragment/app/y;

.field private D:Landroidx/fragment/app/j1;

.field private E:Landroidx/fragment/app/j1;

.field private F:Landroidx/activity/result/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/i<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field private G:Landroidx/activity/result/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/i<",
            "Landroidx/activity/result/IntentSenderRequest;",
            ">;"
        }
    .end annotation
.end field

.field private H:Landroidx/activity/result/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/i<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field I:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;",
            ">;"
        }
    .end annotation
.end field

.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:Z

.field private O:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;"
        }
    .end annotation
.end field

.field private P:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private Q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private R:Landroidx/fragment/app/n0;

.field private S:Lc2/c$c;

.field private T:Ljava/lang/Runnable;

.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/FragmentManager$q;",
            ">;"
        }
    .end annotation
.end field

.field private b:Z

.field private final c:Landroidx/fragment/app/u0;

.field d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;"
        }
    .end annotation
.end field

.field private e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/fragment/app/c0;

.field private g:Landroidx/activity/j1;

.field h:Landroidx/fragment/app/b;

.field i:Z

.field private final j:Landroidx/activity/f1;

.field private final k:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/BackStackState;",
            ">;"
        }
    .end annotation
.end field

.field private final m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field private final n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/FragmentManager$o;",
            ">;"
        }
    .end annotation
.end field

.field o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/FragmentManager$p;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Landroidx/fragment/app/d0;

.field private final q:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/fragment/app/o0;",
            ">;"
        }
    .end annotation
.end field

.field private final r:Landroidx/core/util/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Landroid/content/res/Configuration;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Landroidx/core/util/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final t:Landroidx/core/util/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Landroidx/core/app/s;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Landroidx/core/util/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/e<",
            "Landroidx/core/app/l0;",
            ">;"
        }
    .end annotation
.end field

.field private final v:Landroidx/core/view/t0;

.field w:I

.field private x:Landroidx/fragment/app/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/fragment/app/z<",
            "*>;"
        }
    .end annotation
.end field

.field private y:Landroidx/fragment/app/w;

.field private z:Landroidx/fragment/app/Fragment;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "android:support:fragments"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->U:Ljava/lang/String;

    const-string v0, "state"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->V:Ljava/lang/String;

    const-string v0, "result_"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->W:Ljava/lang/String;

    const-string v0, "fragment_"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->X:Ljava/lang/String;

    const-string v0, "FragmentManager"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->Z:Ljava/lang/String;

    const-string v0, "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE"

    sput-object v0, Landroidx/fragment/app/FragmentManager;->c0:Ljava/lang/String;

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 11
    new-instance v0, Landroidx/fragment/app/u0;

    .line 13
    invoke-direct {v0}, Landroidx/fragment/app/u0;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 25
    new-instance v0, Landroidx/fragment/app/c0;

    .line 27
    invoke-direct {v0, p0}, Landroidx/fragment/app/c0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 30
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->f:Landroidx/fragment/app/c0;

    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 38
    new-instance v2, Landroidx/fragment/app/FragmentManager$b;

    .line 40
    invoke-direct {v2, p0, v1}, Landroidx/fragment/app/FragmentManager$b;-><init>(Landroidx/fragment/app/FragmentManager;Z)V

    .line 43
    iput-object v2, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 45
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 50
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 52
    new-instance v1, Ljava/util/HashMap;

    .line 54
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 57
    invoke-static {v1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 60
    move-result-object v1

    .line 61
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 63
    new-instance v1, Ljava/util/HashMap;

    .line 65
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 68
    invoke-static {v1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 71
    move-result-object v1

    .line 72
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 74
    new-instance v1, Ljava/util/HashMap;

    .line 76
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 79
    invoke-static {v1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->n:Ljava/util/Map;

    .line 85
    new-instance v1, Ljava/util/ArrayList;

    .line 87
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 90
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 92
    new-instance v1, Landroidx/fragment/app/d0;

    .line 94
    invoke-direct {v1, p0}, Landroidx/fragment/app/d0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 97
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 99
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 101
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 104
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 106
    new-instance v1, Landroidx/fragment/app/e0;

    .line 108
    invoke-direct {v1, p0}, Landroidx/fragment/app/e0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 111
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->r:Landroidx/core/util/e;

    .line 113
    new-instance v1, Landroidx/fragment/app/f0;

    .line 115
    invoke-direct {v1, p0}, Landroidx/fragment/app/f0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 118
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->s:Landroidx/core/util/e;

    .line 120
    new-instance v1, Landroidx/fragment/app/g0;

    .line 122
    invoke-direct {v1, p0}, Landroidx/fragment/app/g0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 125
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->t:Landroidx/core/util/e;

    .line 127
    new-instance v1, Landroidx/fragment/app/h0;

    .line 129
    invoke-direct {v1, p0}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 132
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->u:Landroidx/core/util/e;

    .line 134
    new-instance v1, Landroidx/fragment/app/FragmentManager$c;

    .line 136
    invoke-direct {v1, p0}, Landroidx/fragment/app/FragmentManager$c;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 139
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->v:Landroidx/core/view/t0;

    .line 141
    const/4 v1, -0x1

    .line 142
    iput v1, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 144
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->B:Landroidx/fragment/app/y;

    .line 146
    new-instance v1, Landroidx/fragment/app/FragmentManager$d;

    .line 148
    invoke-direct {v1, p0}, Landroidx/fragment/app/FragmentManager$d;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 151
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->C:Landroidx/fragment/app/y;

    .line 153
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->D:Landroidx/fragment/app/j1;

    .line 155
    new-instance v0, Landroidx/fragment/app/FragmentManager$e;

    .line 157
    invoke-direct {v0, p0}, Landroidx/fragment/app/FragmentManager$e;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 160
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->E:Landroidx/fragment/app/j1;

    .line 162
    new-instance v0, Ljava/util/ArrayDeque;

    .line 164
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 167
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 169
    new-instance v0, Landroidx/fragment/app/FragmentManager$f;

    .line 171
    invoke-direct {v0, p0}, Landroidx/fragment/app/FragmentManager$f;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 174
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->T:Ljava/lang/Runnable;

    .line 176
    return-void
.end method

.method private A()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 14
    return-void
.end method

.method private A0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->E()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/HashSet;

    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/fragment/app/i1;

    .line 23
    invoke-virtual {v1}, Landroidx/fragment/app/i1;->r()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private C0(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .locals 5
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    return v2

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    :try_start_1
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 22
    move-result v1

    .line 23
    move v3, v2

    .line 24
    :goto_0
    if-ge v2, v1, :cond_1

    .line 26
    iget-object v4, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 28
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Landroidx/fragment/app/FragmentManager$q;

    .line 34
    invoke-interface {v4, p1, p2}, Landroidx/fragment/app/FragmentManager$q;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 37
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    or-int/2addr v3, v4

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :try_start_2
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 46
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 49
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 51
    invoke-virtual {p1}, Landroidx/fragment/app/z;->h()Landroid/os/Handler;

    .line 54
    move-result-object p1

    .line 55
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->T:Ljava/lang/Runnable;

    .line 57
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 60
    monitor-exit v0

    .line 61
    return v3

    .line 62
    :goto_1
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 64
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 67
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 69
    invoke-virtual {p2}, Landroidx/fragment/app/z;->h()Landroid/os/Handler;

    .line 72
    move-result-object p2

    .line 73
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->T:Ljava/lang/Runnable;

    .line 75
    invoke-virtual {p2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 78
    throw p1

    .line 79
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw p1
.end method

.method private D()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    instance-of v1, v0, Landroidx/lifecycle/o2;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->q()Landroidx/fragment/app/n0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/n0;->l()Z

    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 21
    move-result-object v0

    .line 22
    instance-of v0, v0, Landroid/app/Activity;

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eqz v0, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 29
    invoke-virtual {v0}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/app/Activity;

    .line 35
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 38
    move-result v0

    .line 39
    xor-int/2addr v0, v1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v0, v1

    .line 42
    :goto_0
    if-eqz v0, :cond_3

    .line 44
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 46
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object v0

    .line 54
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroidx/fragment/app/BackStackState;

    .line 66
    iget-object v1, v1, Landroidx/fragment/app/BackStackState;->a:Ljava/util/List;

    .line 68
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 71
    move-result-object v1

    .line 72
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_2

    .line 78
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Ljava/lang/String;

    .line 84
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 86
    invoke-virtual {v3}, Landroidx/fragment/app/u0;->q()Landroidx/fragment/app/n0;

    .line 89
    move-result-object v3

    .line 90
    const/4 v4, 0x0

    .line 91
    invoke-virtual {v3, v2, v4}, Landroidx/fragment/app/n0;->d(Ljava/lang/String;Z)V

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    return-void
.end method

.method private E()Ljava/util/Set;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/fragment/app/i1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 8
    invoke-virtual {v1}, Landroidx/fragment/app/u0;->l()Ljava/util/List;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_1

    .line 21
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    check-cast v4, Landroidx/fragment/app/s0;

    .line 29
    invoke-virtual {v4}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 32
    move-result-object v4

    .line 33
    iget-object v4, v4, Landroidx/fragment/app/Fragment;->mContainer:Landroid/view/ViewGroup;

    .line 35
    if-eqz v4, :cond_0

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->T0()Landroidx/fragment/app/j1;

    .line 40
    move-result-object v5

    .line 41
    sget-object v6, Landroidx/fragment/app/i1;->g:Landroidx/fragment/app/i1$a;

    .line 43
    invoke-virtual {v6, v4, v5}, Landroidx/fragment/app/i1$a;->b(Landroid/view/ViewGroup;Landroidx/fragment/app/j1;)Landroidx/fragment/app/i1;

    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-object v0
.end method

.method private H0(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/n0;
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/n0;->g(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/n0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method private H1(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_6

    .line 18
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    move v2, v1

    .line 24
    :goto_0
    if-ge v1, v0, :cond_4

    .line 26
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/fragment/app/b;

    .line 32
    iget-boolean v3, v3, Landroidx/fragment/app/w0;->r:Z

    .line 34
    if-nez v3, :cond_3

    .line 36
    if-eq v2, v1, :cond_1

    .line 38
    invoke-direct {p0, p1, p2, v2, v1}, Landroidx/fragment/app/FragmentManager;->q0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 41
    :cond_1
    add-int/lit8 v2, v1, 0x1

    .line 43
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/Boolean;

    .line 49
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_2

    .line 55
    :goto_1
    if-ge v2, v0, :cond_2

    .line 57
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/Boolean;

    .line 63
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_2

    .line 69
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Landroidx/fragment/app/b;

    .line 75
    iget-boolean v3, v3, Landroidx/fragment/app/w0;->r:Z

    .line 77
    if-nez v3, :cond_2

    .line 79
    add-int/lit8 v2, v2, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-direct {p0, p1, p2, v1, v2}, Landroidx/fragment/app/FragmentManager;->q0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 85
    add-int/lit8 v1, v2, -0x1

    .line 87
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    if-eq v2, v0, :cond_5

    .line 92
    invoke-direct {p0, p1, p2, v2, v0}, Landroidx/fragment/app/FragmentManager;->q0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 95
    :cond_5
    :goto_2
    return-void

    .line 96
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 98
    const-string p2, "Internal error with the back stack records"

    .line 100
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    throw p1
.end method

.method private J1()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/fragment/app/FragmentManager$p;

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method private K0(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mContainer:Landroid/view/ViewGroup;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget v0, p1, Landroidx/fragment/app/Fragment;->mContainerId:I

    .line 8
    const/4 v1, 0x0

    .line 9
    if-gtz v0, :cond_1

    .line 11
    return-object v1

    .line 12
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/w;->d()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 20
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 22
    iget p1, p1, Landroidx/fragment/app/Fragment;->mContainerId:I

    .line 24
    invoke-virtual {v0, p1}, Landroidx/fragment/app/w;->c(I)Landroid/view/View;

    .line 27
    move-result-object p1

    .line 28
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 30
    if-eqz v0, :cond_2

    .line 32
    check-cast p1, Landroid/view/ViewGroup;

    .line 34
    return-object p1

    .line 35
    :cond_2
    return-object v1
.end method

.method static Q1(I)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x2002

    .line 3
    const/16 v1, 0x1001

    .line 5
    if-eq p0, v1, :cond_4

    .line 7
    if-eq p0, v0, :cond_3

    .line 9
    const/16 v0, 0x1004

    .line 11
    const/16 v1, 0x2005

    .line 13
    if-eq p0, v1, :cond_2

    .line 15
    const/16 v2, 0x1003

    .line 17
    if-eq p0, v2, :cond_1

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_0
    return v1

    .line 24
    :cond_1
    return v2

    .line 25
    :cond_2
    return v0

    .line 26
    :cond_3
    return v1

    .line 27
    :cond_4
    return v0
.end method

.method static V0(Landroid/view/View;)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    sget v0, Lb2/a$c;->a:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Landroidx/fragment/app/Fragment;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p0, Landroidx/fragment/app/Fragment;

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method private W(Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 5
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->performPrimaryNavigationFragmentChanged()V

    .line 18
    :cond_0
    return-void
.end method

.method public static b1(I)Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Landroidx/fragment/app/FragmentManager;->Y:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const-string v0, "FragmentManager"

    .line 7
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private c1(Landroidx/fragment/app/Fragment;)Z
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHasMenu:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mMenuVisible:Z

    .line 7
    if-nez v0, :cond_1

    .line 9
    :cond_0
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->y()Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 17
    :cond_1
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_2
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method private d0(I)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 7
    invoke-virtual {v2, p1}, Landroidx/fragment/app/u0;->d(I)V

    .line 10
    invoke-virtual {p0, p1, v1}, Landroidx/fragment/app/FragmentManager;->m1(IZ)V

    .line 13
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->E()Ljava/util/Set;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/util/HashSet;

    .line 19
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroidx/fragment/app/i1;

    .line 35
    invoke-virtual {v2}, Landroidx/fragment/app/i1;->q()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 43
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 46
    return-void

    .line 47
    :goto_1
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 49
    throw p1
.end method

.method private d1()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getParentFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 18
    move-result-object v0

    .line 19
    invoke-direct {v0}, Landroidx/fragment/app/FragmentManager;->d1()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    return v1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method

.method private d2(Landroidx/fragment/app/Fragment;)V
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->K0(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getEnterAnim()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getExitAnim()I

    .line 14
    move-result v2

    .line 15
    add-int/2addr v1, v2

    .line 16
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getPopEnterAnim()I

    .line 19
    move-result v2

    .line 20
    add-int/2addr v1, v2

    .line 21
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getPopExitAnim()I

    .line 24
    move-result v2

    .line 25
    add-int/2addr v1, v2

    .line 26
    if-lez v1, :cond_1

    .line 28
    sget v1, Lb2/a$c;->c:I

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_0

    .line 36
    sget v1, Lb2/a$c;->c:I

    .line 38
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 41
    :cond_0
    sget v1, Lb2/a$c;->c:I

    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 49
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getPopDirection()Z

    .line 52
    move-result p1

    .line 53
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->setPopDirection(Z)V

    .line 56
    :cond_1
    return-void
.end method

.method public static synthetic e(Landroidx/fragment/app/FragmentManager;Ljava/lang/Integer;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->d1()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p1

    .line 11
    const/16 v0, 0x50

    .line 13
    if-ne p1, v0, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->Q(Z)V

    .line 19
    :cond_0
    return-void
.end method

.method public static synthetic f(Landroidx/fragment/app/FragmentManager;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->S1()Landroid/os/Bundle;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private f2()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->l()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    check-cast v3, Landroidx/fragment/app/s0;

    .line 24
    invoke-virtual {p0, v3}, Landroidx/fragment/app/FragmentManager;->q1(Landroidx/fragment/app/s0;)V

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public static synthetic g(Landroidx/fragment/app/FragmentManager;)V
    .locals 3

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 10
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    check-cast v2, Landroidx/fragment/app/FragmentManager$p;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method private g0()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->N:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->N:Z

    .line 8
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->f2()V

    .line 11
    :cond_0
    return-void
.end method

.method private g2(Ljava/lang/RuntimeException;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    new-instance v0, Landroidx/fragment/app/e1;

    .line 6
    const-string v1, "FragmentManager"

    .line 8
    invoke-direct {v0, v1}, Landroidx/fragment/app/e1;-><init>(Ljava/lang/String;)V

    .line 11
    new-instance v1, Ljava/io/PrintWriter;

    .line 13
    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 16
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const-string v4, "  "

    .line 22
    if-eqz v0, :cond_0

    .line 24
    :try_start_0
    new-array v2, v2, [Ljava/lang/String;

    .line 26
    invoke-virtual {v0, v4, v3, v1, v2}, Landroidx/fragment/app/z;->i(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-array v0, v2, [Ljava/lang/String;

    .line 32
    invoke-virtual {p0, v4, v3, v1, v0}, Landroidx/fragment/app/FragmentManager;->h0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    :catch_0
    :goto_0
    throw p1
.end method

.method public static synthetic h(Landroidx/fragment/app/FragmentManager;Landroidx/core/app/l0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->d1()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/core/app/l0;->b()Z

    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/FragmentManager;->Y(ZZ)V

    .line 15
    :cond_0
    return-void
.end method

.method public static synthetic i(Landroidx/fragment/app/FragmentManager;Landroidx/core/app/s;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->d1()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/core/app/s;->b()Z

    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/FragmentManager;->R(ZZ)V

    .line 15
    :cond_0
    return-void
.end method

.method public static i0(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sput-boolean p0, Landroidx/fragment/app/FragmentManager;->Y:Z

    .line 3
    return-void
.end method

.method private i2()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x3

    .line 11
    const/4 v3, 0x1

    .line 12
    if-nez v1, :cond_1

    .line 14
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 16
    invoke-virtual {v1, v3}, Landroidx/activity/f1;->setEnabled(Z)V

    .line 19
    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->toString()Ljava/lang/String;

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto :goto_2

    .line 31
    :cond_0
    :goto_0
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->G0()I

    .line 37
    move-result v0

    .line 38
    if-lez v0, :cond_2

    .line 40
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 42
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->g1(Landroidx/fragment/app/Fragment;)Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v3, 0x0

    .line 50
    :goto_1
    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->toString()Ljava/lang/String;

    .line 59
    :cond_3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 61
    invoke-virtual {v0, v3}, Landroidx/activity/f1;->setEnabled(Z)V

    .line 64
    return-void

    .line 65
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw v1
.end method

.method public static synthetic j(Landroidx/fragment/app/FragmentManager;Landroid/content/res/Configuration;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->d1()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/FragmentManager;->K(Landroid/content/res/Configuration;Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public static j0(Z)V
    .locals 0
    .annotation build Landroidx/fragment/app/f1;
    .end annotation

    .prologue
    .line 1
    sput-boolean p0, Landroidx/fragment/app/FragmentManager;->a0:Z

    .line 3
    return-void
.end method

.method static synthetic k(Landroidx/fragment/app/FragmentManager;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->k0()V

    .line 4
    return-void
.end method

.method private k0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->E()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/HashSet;

    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/fragment/app/i1;

    .line 23
    invoke-virtual {v1}, Landroidx/fragment/app/i1;->q()V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method static synthetic l(Landroidx/fragment/app/FragmentManager;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method static synthetic m(Landroidx/fragment/app/FragmentManager;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/fragment/app/FragmentManager;->n:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method private m0(Z)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 3
    if-nez v0, :cond_5

    .line 5
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 11
    if-eqz p1, :cond_0

    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    const-string v0, "FragmentManager has been destroyed"

    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v0, "FragmentManager has not been attached to a host."

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 35
    invoke-virtual {v1}, Landroidx/fragment/app/z;->h()Landroid/os/Handler;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 42
    move-result-object v1

    .line 43
    if-ne v0, v1, :cond_4

    .line 45
    if-nez p1, :cond_2

    .line 47
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->z()V

    .line 50
    :cond_2
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 52
    if-nez p1, :cond_3

    .line 54
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 61
    new-instance p1, Ljava/util/ArrayList;

    .line 63
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 66
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 68
    :cond_3
    return-void

    .line 69
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 71
    const-string v0, "Must be called from main thread of fragment host"

    .line 73
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p1

    .line 77
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 79
    const-string v0, "FragmentManager is already executing transactions"

    .line 81
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    throw p1
.end method

.method static synthetic n(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/u0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    return-object p0
.end method

.method private static p0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V
    .locals 2
    .param p0    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-ge p2, p3, :cond_1

    .line 3
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/fragment/app/b;

    .line 9
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    const/4 v1, -0x1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b;->V(I)V

    .line 25
    invoke-virtual {v0}, Landroidx/fragment/app/b;->b0()V

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b;->V(I)V

    .line 33
    invoke-virtual {v0}, Landroidx/fragment/app/b;->a0()V

    .line 36
    :goto_1
    add-int/lit8 p2, p2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-void
.end method

.method private q0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V
    .locals 11
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/fragment/app/b;

    .line 7
    iget-boolean v0, v0, Landroidx/fragment/app/w0;->r:Z

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 11
    if-nez v1, :cond_0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    iput-object v1, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 24
    :goto_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 26
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 28
    invoke-virtual {v2}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->S0()Landroidx/fragment/app/Fragment;

    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x0

    .line 40
    move v3, p3

    .line 41
    move v4, v2

    .line 42
    :goto_1
    const/4 v5, 0x1

    .line 43
    if-ge v3, p4, :cond_4

    .line 45
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Landroidx/fragment/app/b;

    .line 51
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v7

    .line 55
    check-cast v7, Ljava/lang/Boolean;

    .line 57
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    move-result v7

    .line 61
    if-nez v7, :cond_1

    .line 63
    iget-object v7, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 65
    invoke-virtual {v6, v7, v1}, Landroidx/fragment/app/b;->c0(Ljava/util/ArrayList;Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment;

    .line 68
    move-result-object v1

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    iget-object v7, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 72
    invoke-virtual {v6, v7, v1}, Landroidx/fragment/app/b;->e0(Ljava/util/ArrayList;Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment;

    .line 75
    move-result-object v1

    .line 76
    :goto_2
    if-nez v4, :cond_3

    .line 78
    iget-boolean v4, v6, Landroidx/fragment/app/w0;->i:Z

    .line 80
    if-eqz v4, :cond_2

    .line 82
    goto :goto_3

    .line 83
    :cond_2
    move v4, v2

    .line 84
    goto :goto_4

    .line 85
    :cond_3
    :goto_3
    move v4, v5

    .line 86
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->Q:Ljava/util/ArrayList;

    .line 91
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 94
    if-nez v0, :cond_7

    .line 96
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 98
    if-lt v0, v5, :cond_7

    .line 100
    move v0, p3

    .line 101
    :goto_5
    if-ge v0, p4, :cond_7

    .line 103
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Landroidx/fragment/app/b;

    .line 109
    iget-object v1, v1, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 111
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 114
    move-result v3

    .line 115
    move v6, v2

    .line 116
    :cond_5
    :goto_6
    if-ge v6, v3, :cond_6

    .line 118
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v7

    .line 122
    add-int/lit8 v6, v6, 0x1

    .line 124
    check-cast v7, Landroidx/fragment/app/w0$a;

    .line 126
    iget-object v7, v7, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 128
    if-eqz v7, :cond_5

    .line 130
    iget-object v8, v7, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 132
    if-eqz v8, :cond_5

    .line 134
    invoke-virtual {p0, v7}, Landroidx/fragment/app/FragmentManager;->G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;

    .line 137
    move-result-object v7

    .line 138
    iget-object v8, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 140
    invoke-virtual {v8, v7}, Landroidx/fragment/app/u0;->s(Landroidx/fragment/app/s0;)V

    .line 143
    goto :goto_6

    .line 144
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 146
    goto :goto_5

    .line 147
    :cond_7
    invoke-static {p1, p2, p3, p4}, Landroidx/fragment/app/FragmentManager;->p0(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 150
    add-int/lit8 v0, p4, -0x1

    .line 152
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Ljava/lang/Boolean;

    .line 158
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    move-result v0

    .line 162
    if-eqz v4, :cond_c

    .line 164
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 166
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_c

    .line 172
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 174
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 177
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 180
    move-result v3

    .line 181
    move v6, v2

    .line 182
    :goto_7
    if-ge v6, v3, :cond_8

    .line 184
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 187
    move-result-object v7

    .line 188
    add-int/lit8 v6, v6, 0x1

    .line 190
    check-cast v7, Landroidx/fragment/app/b;

    .line 192
    invoke-virtual {p0, v7}, Landroidx/fragment/app/FragmentManager;->B0(Landroidx/fragment/app/b;)Ljava/util/Set;

    .line 195
    move-result-object v7

    .line 196
    invoke-interface {v1, v7}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 199
    goto :goto_7

    .line 200
    :cond_8
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 202
    if-nez v3, :cond_c

    .line 204
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 206
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 209
    move-result v6

    .line 210
    move v7, v2

    .line 211
    :cond_9
    if-ge v7, v6, :cond_a

    .line 213
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 216
    move-result-object v8

    .line 217
    add-int/lit8 v7, v7, 0x1

    .line 219
    check-cast v8, Landroidx/fragment/app/FragmentManager$p;

    .line 221
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 224
    move-result-object v9

    .line 225
    :goto_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    move-result v10

    .line 229
    if-eqz v10, :cond_9

    .line 231
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    move-result-object v10

    .line 235
    check-cast v10, Landroidx/fragment/app/Fragment;

    .line 237
    invoke-interface {v8, v10, v0}, Landroidx/fragment/app/FragmentManager$p;->a(Landroidx/fragment/app/Fragment;Z)V

    .line 240
    goto :goto_8

    .line 241
    :cond_a
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 243
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 246
    move-result v6

    .line 247
    move v7, v2

    .line 248
    :cond_b
    if-ge v7, v6, :cond_c

    .line 250
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 253
    move-result-object v8

    .line 254
    add-int/lit8 v7, v7, 0x1

    .line 256
    check-cast v8, Landroidx/fragment/app/FragmentManager$p;

    .line 258
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 261
    move-result-object v9

    .line 262
    :goto_9
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 265
    move-result v10

    .line 266
    if-eqz v10, :cond_b

    .line 268
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 271
    move-result-object v10

    .line 272
    check-cast v10, Landroidx/fragment/app/Fragment;

    .line 274
    invoke-interface {v8, v10, v0}, Landroidx/fragment/app/FragmentManager$p;->e(Landroidx/fragment/app/Fragment;Z)V

    .line 277
    goto :goto_9

    .line 278
    :cond_c
    move v1, p3

    .line 279
    :goto_a
    if-ge v1, p4, :cond_11

    .line 281
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 284
    move-result-object v3

    .line 285
    check-cast v3, Landroidx/fragment/app/b;

    .line 287
    if-eqz v0, :cond_e

    .line 289
    iget-object v6, v3, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 291
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 294
    move-result v6

    .line 295
    sub-int/2addr v6, v5

    .line 296
    :goto_b
    if-ltz v6, :cond_10

    .line 298
    iget-object v7, v3, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 300
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 303
    move-result-object v7

    .line 304
    check-cast v7, Landroidx/fragment/app/w0$a;

    .line 306
    iget-object v7, v7, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 308
    if-eqz v7, :cond_d

    .line 310
    invoke-virtual {p0, v7}, Landroidx/fragment/app/FragmentManager;->G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;

    .line 313
    move-result-object v7

    .line 314
    invoke-virtual {v7}, Landroidx/fragment/app/s0;->m()V

    .line 317
    :cond_d
    add-int/lit8 v6, v6, -0x1

    .line 319
    goto :goto_b

    .line 320
    :cond_e
    iget-object v3, v3, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 322
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 325
    move-result v6

    .line 326
    move v7, v2

    .line 327
    :cond_f
    :goto_c
    if-ge v7, v6, :cond_10

    .line 329
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 332
    move-result-object v8

    .line 333
    add-int/lit8 v7, v7, 0x1

    .line 335
    check-cast v8, Landroidx/fragment/app/w0$a;

    .line 337
    iget-object v8, v8, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 339
    if-eqz v8, :cond_f

    .line 341
    invoke-virtual {p0, v8}, Landroidx/fragment/app/FragmentManager;->G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;

    .line 344
    move-result-object v8

    .line 345
    invoke-virtual {v8}, Landroidx/fragment/app/s0;->m()V

    .line 348
    goto :goto_c

    .line 349
    :cond_10
    add-int/lit8 v1, v1, 0x1

    .line 351
    goto :goto_a

    .line 352
    :cond_11
    iget v1, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 354
    invoke-virtual {p0, v1, v5}, Landroidx/fragment/app/FragmentManager;->m1(IZ)V

    .line 357
    invoke-virtual {p0, p1, p3, p4}, Landroidx/fragment/app/FragmentManager;->F(Ljava/util/ArrayList;II)Ljava/util/Set;

    .line 360
    move-result-object v1

    .line 361
    check-cast v1, Ljava/util/HashSet;

    .line 363
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 366
    move-result-object v1

    .line 367
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_12

    .line 373
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    move-result-object v2

    .line 377
    check-cast v2, Landroidx/fragment/app/i1;

    .line 379
    invoke-virtual {v2, v0}, Landroidx/fragment/app/i1;->D(Z)V

    .line 382
    invoke-virtual {v2}, Landroidx/fragment/app/i1;->z()V

    .line 385
    invoke-virtual {v2}, Landroidx/fragment/app/i1;->n()V

    .line 388
    goto :goto_d

    .line 389
    :cond_12
    :goto_e
    if-ge p3, p4, :cond_14

    .line 391
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 394
    move-result-object v0

    .line 395
    check-cast v0, Landroidx/fragment/app/b;

    .line 397
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 400
    move-result-object v1

    .line 401
    check-cast v1, Ljava/lang/Boolean;

    .line 403
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 406
    move-result v1

    .line 407
    if-eqz v1, :cond_13

    .line 409
    iget v1, v0, Landroidx/fragment/app/b;->P:I

    .line 411
    if-ltz v1, :cond_13

    .line 413
    const/4 v1, -0x1

    .line 414
    iput v1, v0, Landroidx/fragment/app/b;->P:I

    .line 416
    :cond_13
    invoke-virtual {v0}, Landroidx/fragment/app/b;->d0()V

    .line 419
    add-int/lit8 p3, p3, 0x1

    .line 421
    goto :goto_e

    .line 422
    :cond_14
    if-eqz v4, :cond_15

    .line 424
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->J1()V

    .line 427
    :cond_15
    return-void
.end method

.method private t0(Ljava/lang/String;IZ)I
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    if-nez p1, :cond_2

    .line 13
    if-gez p2, :cond_2

    .line 15
    if-eqz p3, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result p1

    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 27
    return p1

    .line 28
    :cond_2
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 33
    move-result v0

    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 36
    :goto_0
    if-ltz v0, :cond_5

    .line 38
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroidx/fragment/app/b;

    .line 46
    if-eqz p1, :cond_3

    .line 48
    iget-object v3, v2, Landroidx/fragment/app/w0;->k:Ljava/lang/String;

    .line 50
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    if-ltz p2, :cond_4

    .line 59
    iget v2, v2, Landroidx/fragment/app/b;->P:I

    .line 61
    if-ne p2, v2, :cond_4

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    add-int/lit8 v0, v0, -0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_5
    :goto_1
    if-gez v0, :cond_6

    .line 69
    return v0

    .line 70
    :cond_6
    if-eqz p3, :cond_a

    .line 72
    :goto_2
    if-lez v0, :cond_9

    .line 74
    iget-object p3, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 76
    add-int/lit8 v1, v0, -0x1

    .line 78
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object p3

    .line 82
    check-cast p3, Landroidx/fragment/app/b;

    .line 84
    if-eqz p1, :cond_7

    .line 86
    iget-object v1, p3, Landroidx/fragment/app/w0;->k:Ljava/lang/String;

    .line 88
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_8

    .line 94
    :cond_7
    if-ltz p2, :cond_9

    .line 96
    iget p3, p3, Landroidx/fragment/app/b;->P:I

    .line 98
    if-ne p2, p3, :cond_9

    .line 100
    :cond_8
    add-int/lit8 v0, v0, -0x1

    .line 102
    goto :goto_2

    .line 103
    :cond_9
    return v0

    .line 104
    :cond_a
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 106
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 109
    move-result p1

    .line 110
    add-int/lit8 p1, p1, -0x1

    .line 112
    if-ne v0, p1, :cond_b

    .line 114
    return v1

    .line 115
    :cond_b
    add-int/lit8 v0, v0, 0x1

    .line 117
    return v0
.end method

.method public static u0(Landroid/view/View;)Landroidx/fragment/app/Fragment;
    .locals 3
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Landroidx/fragment/app/Fragment;",
            ">(",
            "Landroid/view/View;",
            ")TF;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/fragment/app/FragmentManager;->z0(Landroid/view/View;)Landroidx/fragment/app/Fragment;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    const-string v2, "View "

    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    const-string p0, " does not have a Fragment set"

    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0
.end method

.method public static y0(Landroid/view/View;)Landroidx/fragment/app/FragmentManager;
    .locals 4
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/fragment/app/FragmentManager;->z0(Landroid/view/View;)Landroidx/fragment/app/Fragment;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    const-string v3, "The Fragment "

    .line 24
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    const-string v0, " that owns View "

    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    const-string p0, " has already been destroyed. Nested fragments should always use the child FragmentManager."

    .line 40
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw v1

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    move-result-object v0

    .line 55
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 57
    if-eqz v1, :cond_3

    .line 59
    instance-of v1, v0, Landroidx/fragment/app/FragmentActivity;

    .line 61
    if-eqz v1, :cond_2

    .line 63
    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    check-cast v0, Landroid/content/ContextWrapper;

    .line 68
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    const/4 v0, 0x0

    .line 74
    :goto_1
    if-eqz v0, :cond_4

    .line 76
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    const-string v2, "View "

    .line 87
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    const-string p0, " is not within a subclass of FragmentActivity."

    .line 95
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    move-result-object p0

    .line 102
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    throw v0
.end method

.method private y1(Ljava/lang/String;II)Z
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->m0(Z)V

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    if-gez p2, :cond_0

    .line 15
    if-nez p1, :cond_0

    .line 17
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentManager;->v1()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    return v0

    .line 28
    :cond_0
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 30
    iget-object v4, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 32
    move-object v2, p0

    .line 33
    move-object v5, p1

    .line 34
    move v6, p2

    .line 35
    move v7, p3

    .line 36
    invoke-virtual/range {v2 .. v7}, Landroidx/fragment/app/FragmentManager;->z1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    iput-boolean v0, v2, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 44
    :try_start_0
    iget-object p2, v2, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 46
    iget-object p3, v2, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 48
    invoke-direct {p0, p2, p3}, Landroidx/fragment/app/FragmentManager;->H1(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p1, v0

    .line 57
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 60
    throw p1

    .line 61
    :cond_1
    :goto_0
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 64
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->g0()V

    .line 67
    iget-object p2, v2, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 69
    invoke-virtual {p2}, Landroidx/fragment/app/u0;->b()V

    .line 72
    return p1
.end method

.method private z()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->i1()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    const-string v1, "Can not perform this action after onSaveInstanceState"

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method static z0(Landroid/view/View;)Landroidx/fragment/app/Fragment;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    :goto_0
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 4
    invoke-static {p0}, Landroidx/fragment/app/FragmentManager;->V0(Landroid/view/View;)Landroidx/fragment/app/Fragment;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    return-object v1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    move-result-object p0

    .line 15
    instance-of v1, p0, Landroid/view/View;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    check-cast p0, Landroid/view/View;

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object p0, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    return-object v0
.end method


# virtual methods
.method A1(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .locals 11
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 10
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    return v1

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-static {v0, v2}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroidx/fragment/app/b;

    .line 32
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 34
    iget-object v0, v0, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v3

    .line 40
    :cond_2
    :goto_0
    if-ge v1, v3, :cond_3

    .line 42
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    check-cast v4, Landroidx/fragment/app/w0$a;

    .line 50
    iget-object v4, v4, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 52
    if-eqz v4, :cond_2

    .line 54
    iput-boolean v2, v4, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const/4 v9, -0x1

    .line 58
    const/4 v10, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    move-object v5, p0

    .line 61
    move-object v6, p1

    .line 62
    move-object v7, p2

    .line 63
    invoke-virtual/range {v5 .. v10}, Landroidx/fragment/app/FragmentManager;->z1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    .line 66
    move-result p1

    .line 67
    return p1
.end method

.method public B(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$l;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/fragment/app/FragmentManager$l;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 10
    return-void
.end method

.method B0(Landroidx/fragment/app/b;)Ljava/util/Set;
    .locals 4
    .param p1    # Landroidx/fragment/app/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/b;",
            ")",
            "Ljava/util/Set<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p1, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 15
    iget-object v2, p1, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/fragment/app/w0$a;

    .line 23
    iget-object v2, v2, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 25
    if-eqz v2, :cond_0

    .line 27
    iget-boolean v3, p1, Landroidx/fragment/app/w0;->i:Z

    .line 29
    if-eqz v3, :cond_0

    .line 31
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v0
.end method

.method B1()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$s;

    .line 3
    invoke-direct {v0, p0}, Landroidx/fragment/app/FragmentManager$s;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 10
    return-void
.end method

.method C(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z
    .locals 6
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentManager;->M1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 v4, -0x1

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Landroidx/fragment/app/FragmentManager;->z1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public C1(Landroid/os/Bundle;Ljava/lang/String;Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p3, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 3
    if-ne v0, p0, :cond_0

    .line 5
    iget-object p3, p3, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 7
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    const-string p2, "Fragment "

    .line 15
    const-string v0, " is not currently in the FragmentManager"

    .line 17
    invoke-static {p2, p3, v0}, Landroidx/fragment/app/q;->a(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object p2

    .line 21
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 27
    const/4 p1, 0x0

    .line 28
    throw p1
.end method

.method D0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->k()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D1(Landroidx/fragment/app/FragmentManager$n;Z)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager$n;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/d0;->o(Landroidx/fragment/app/FragmentManager$n;Z)V

    .line 6
    return-void
.end method

.method E0()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->m()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method E1(Landroidx/fragment/app/Fragment;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    iget v0, p1, Landroidx/fragment/app/Fragment;->mBackStackNesting:I

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isInBackStack()Z

    .line 16
    move-result v0

    .line 17
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 19
    if-eqz v1, :cond_2

    .line 21
    if-nez v0, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-void

    .line 25
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 27
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->v(Landroidx/fragment/app/Fragment;)V

    .line 30
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x1

    .line 35
    if-eqz v0, :cond_3

    .line 37
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 39
    :cond_3
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->mRemoving:Z

    .line 41
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->d2(Landroidx/fragment/app/Fragment;)V

    .line 44
    return-void
.end method

.method F(Ljava/util/ArrayList;II)Ljava/util/Set;
    .locals 6
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;II)",
            "Ljava/util/Set<",
            "Landroidx/fragment/app/i1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    :goto_0
    if-ge p2, p3, :cond_2

    .line 8
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/fragment/app/b;

    .line 14
    iget-object v1, v1, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :cond_0
    :goto_1
    if-ge v3, v2, :cond_1

    .line 23
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 29
    check-cast v4, Landroidx/fragment/app/w0$a;

    .line 31
    iget-object v4, v4, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 33
    if-eqz v4, :cond_0

    .line 35
    iget-object v4, v4, Landroidx/fragment/app/Fragment;->mContainer:Landroid/view/ViewGroup;

    .line 37
    if-eqz v4, :cond_0

    .line 39
    sget-object v5, Landroidx/fragment/app/i1;->g:Landroidx/fragment/app/i1$a;

    .line 41
    invoke-virtual {v5, v4, p0}, Landroidx/fragment/app/i1$a;->a(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/i1;

    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-object v0
.end method

.method public F0(I)Landroidx/fragment/app/FragmentManager$k;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    if-ne p1, v0, :cond_1

    .line 9
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 16
    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 19
    throw p1

    .line 20
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroidx/fragment/app/FragmentManager$k;

    .line 28
    return-object p1
.end method

.method public F1(Landroidx/fragment/app/o0;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/o0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    iget-object v1, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/fragment/app/u0;->o(Ljava/lang/String;)Landroidx/fragment/app/s0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Landroidx/fragment/app/s0;

    .line 14
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 16
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 18
    invoke-direct {v0, v1, v2, p1}, Landroidx/fragment/app/s0;-><init>(Landroidx/fragment/app/d0;Landroidx/fragment/app/u0;Landroidx/fragment/app/Fragment;)V

    .line 21
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 23
    invoke-virtual {p1}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Landroidx/fragment/app/s0;->o(Ljava/lang/ClassLoader;)V

    .line 34
    iget p1, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 36
    invoke-virtual {v0, p1}, Landroidx/fragment/app/s0;->t(I)V

    .line 39
    return-object v0
.end method

.method public G0()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    add-int/2addr v0, v1

    .line 15
    return v0
.end method

.method public G1(Landroidx/fragment/app/FragmentManager$p;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager$p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method H(Landroidx/fragment/app/Fragment;)V
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    :cond_0
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 13
    if-nez v1, :cond_3

    .line 15
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 18
    iget-boolean v2, p1, Landroidx/fragment/app/Fragment;->mAdded:Z

    .line 20
    if-eqz v2, :cond_3

    .line 22
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->v(Landroidx/fragment/app/Fragment;)V

    .line 36
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 42
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 44
    :cond_2
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->d2(Landroidx/fragment/app/Fragment;)V

    .line 47
    :cond_3
    return-void
.end method

.method I()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 15
    return-void
.end method

.method I0()Landroidx/fragment/app/w;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 3
    return-object v0
.end method

.method I1(Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/n0;->m(Landroidx/fragment/app/Fragment;)V

    .line 6
    return-void
.end method

.method J()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 11
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 14
    return-void
.end method

.method public J0(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 4
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    return-object v1

    .line 16
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 18
    const-string v2, "Fragment no longer exists for key "

    .line 20
    const-string v3, ": unique id "

    .line 22
    invoke-static {v2, p2, v3, p1}, Landroidx/camera/core/impl/utils/m;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-direct {p0, v1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 32
    throw v0
.end method

.method K(Landroid/content/res/Configuration;Z)V
    .locals 3
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    instance-of v0, v0, Landroidx/core/content/d0;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string p2, "Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."

    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->performConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 49
    if-eqz p2, :cond_2

    .line 51
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/FragmentManager;->K(Landroid/content/res/Configuration;Z)V

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    return-void
.end method

.method K1(Landroid/os/Parcelable;Landroidx/fragment/app/m0;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    instance-of v0, v0, Landroidx/lifecycle/o2;

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 9
    invoke-virtual {v0, p2}, Landroidx/fragment/app/n0;->n(Landroidx/fragment/app/m0;)V

    .line 12
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->O1(Landroid/os/Parcelable;)V

    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    const-string p2, "You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    throw p1
.end method

.method L(Landroid/view/MenuItem;)Z
    .locals 4
    .param p1    # Landroid/view/MenuItem;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 30
    if-eqz v3, :cond_1

    .line 32
    invoke-virtual {v3, p1}, Landroidx/fragment/app/Fragment;->performContextItemSelected(Landroid/view/MenuItem;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    return v2

    .line 39
    :cond_2
    return v1
.end method

.method public L0()Landroidx/fragment/app/y;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->B:Landroidx/fragment/app/y;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, v0, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->L0()Landroidx/fragment/app/y;

    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->C:Landroidx/fragment/app/y;

    .line 19
    return-object v0
.end method

.method public L1(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$t;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/fragment/app/FragmentManager$t;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 10
    return-void
.end method

.method M()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 15
    return-void
.end method

.method M0()Landroidx/fragment/app/u0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    return-object v0
.end method

.method M1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z
    .locals 9
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Landroidx/fragment/app/BackStackState;

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p3, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 15
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 18
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v2

    .line 22
    move v3, v0

    .line 23
    :cond_1
    if-ge v3, v2, :cond_3

    .line 25
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 31
    check-cast v4, Landroidx/fragment/app/b;

    .line 33
    iget-boolean v5, v4, Landroidx/fragment/app/b;->Q:Z

    .line 35
    if-eqz v5, :cond_1

    .line 37
    iget-object v4, v4, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result v5

    .line 43
    move v6, v0

    .line 44
    :cond_2
    :goto_0
    if-ge v6, v5, :cond_1

    .line 46
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v7

    .line 50
    add-int/lit8 v6, v6, 0x1

    .line 52
    check-cast v7, Landroidx/fragment/app/w0$a;

    .line 54
    iget-object v7, v7, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 56
    if-eqz v7, :cond_2

    .line 58
    iget-object v8, v7, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 60
    invoke-virtual {v1, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {p3, p0, v1}, Landroidx/fragment/app/BackStackState;->a(Landroidx/fragment/app/FragmentManager;Ljava/util/Map;)Ljava/util/List;

    .line 67
    move-result-object p3

    .line 68
    check-cast p3, Ljava/util/ArrayList;

    .line 70
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 73
    move-result v1

    .line 74
    move v2, v0

    .line 75
    :goto_1
    if-ge v2, v1, :cond_4

    .line 77
    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 83
    check-cast v0, Landroidx/fragment/app/b;

    .line 85
    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/b;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 88
    const/4 v0, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    return v0
.end method

.method N(Landroid/view/Menu;Landroid/view/MenuInflater;)Z
    .locals 7
    .param p1    # Landroid/view/Menu;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v1

    .line 20
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_3

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Landroidx/fragment/app/Fragment;

    .line 32
    if-eqz v5, :cond_1

    .line 34
    invoke-virtual {p0, v5}, Landroidx/fragment/app/FragmentManager;->f1(Landroidx/fragment/app/Fragment;)Z

    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_1

    .line 40
    invoke-virtual {v5, p1, p2}, Landroidx/fragment/app/Fragment;->performCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_1

    .line 46
    if-nez v3, :cond_2

    .line 48
    new-instance v3, Ljava/util/ArrayList;

    .line 50
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 53
    :cond_2
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    move v4, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 60
    if-eqz p1, :cond_6

    .line 62
    :goto_1
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 64
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 67
    move-result p1

    .line 68
    if-ge v1, p1, :cond_6

    .line 70
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 72
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 78
    if-eqz v3, :cond_4

    .line 80
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_5

    .line 86
    :cond_4
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->onDestroyOptionsMenu()V

    .line 89
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_6
    iput-object v3, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 94
    return v4
.end method

.method public N0()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method N1(Landroid/os/Parcelable;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    instance-of v0, v0, Landroidx/savedstate/m;

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->O1(Landroid/os/Parcelable;)V

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    const-string v0, "You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."

    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 21
    const/4 p1, 0x0

    .line 22
    throw p1
.end method

.method O()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 7
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->k0()V

    .line 10
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->D()V

    .line 13
    const/4 v0, -0x1

    .line 14
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 17
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 19
    instance-of v1, v0, Landroidx/core/content/e0;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    check-cast v0, Landroidx/core/content/e0;

    .line 25
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->s:Landroidx/core/util/e;

    .line 27
    invoke-interface {v0, v1}, Landroidx/core/content/e0;->removeOnTrimMemoryListener(Landroidx/core/util/e;)V

    .line 30
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 32
    instance-of v1, v0, Landroidx/core/content/d0;

    .line 34
    if-eqz v1, :cond_1

    .line 36
    check-cast v0, Landroidx/core/content/d0;

    .line 38
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->r:Landroidx/core/util/e;

    .line 40
    invoke-interface {v0, v1}, Landroidx/core/content/d0;->removeOnConfigurationChangedListener(Landroidx/core/util/e;)V

    .line 43
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 45
    instance-of v1, v0, Landroidx/core/app/e0;

    .line 47
    if-eqz v1, :cond_2

    .line 49
    check-cast v0, Landroidx/core/app/e0;

    .line 51
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->t:Landroidx/core/util/e;

    .line 53
    invoke-interface {v0, v1}, Landroidx/core/app/e0;->removeOnMultiWindowModeChangedListener(Landroidx/core/util/e;)V

    .line 56
    :cond_2
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 58
    instance-of v1, v0, Landroidx/core/app/g0;

    .line 60
    if-eqz v1, :cond_3

    .line 62
    check-cast v0, Landroidx/core/app/g0;

    .line 64
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->u:Landroidx/core/util/e;

    .line 66
    invoke-interface {v0, v1}, Landroidx/core/app/g0;->removeOnPictureInPictureModeChangedListener(Landroidx/core/util/e;)V

    .line 69
    :cond_3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 71
    instance-of v1, v0, Landroidx/core/view/n0;

    .line 73
    if-eqz v1, :cond_4

    .line 75
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 77
    if-nez v1, :cond_4

    .line 79
    check-cast v0, Landroidx/core/view/n0;

    .line 81
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->v:Landroidx/core/view/t0;

    .line 83
    invoke-interface {v0, v1}, Landroidx/core/view/n0;->removeMenuProvider(Landroidx/core/view/t0;)V

    .line 86
    :cond_4
    const/4 v0, 0x0

    .line 87
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 89
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 91
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 93
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->g:Landroidx/activity/j1;

    .line 95
    if-eqz v1, :cond_5

    .line 97
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 99
    invoke-virtual {v1}, Landroidx/activity/f1;->remove()V

    .line 102
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->g:Landroidx/activity/j1;

    .line 104
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->F:Landroidx/activity/result/i;

    .line 106
    if-eqz v0, :cond_6

    .line 108
    invoke-virtual {v0}, Landroidx/activity/result/i;->d()V

    .line 111
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->G:Landroidx/activity/result/i;

    .line 113
    invoke-virtual {v0}, Landroidx/activity/result/i;->d()V

    .line 116
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->H:Landroidx/activity/result/i;

    .line 118
    invoke-virtual {v0}, Landroidx/activity/result/i;->d()V

    .line 121
    :cond_6
    return-void
.end method

.method public O0()Landroidx/fragment/app/z;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/fragment/app/z<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    return-object v0
.end method

.method O1(Landroid/os/Parcelable;)V
    .locals 17
    .param p1    # Landroid/os/Parcelable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    if-nez p1, :cond_0

    .line 5
    goto/16 :goto_2

    .line 7
    :cond_0
    move-object/from16 v1, p1

    .line 9
    check-cast v1, Landroid/os/Bundle;

    .line 11
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object v2

    .line 19
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_2

    .line 25
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/String;

    .line 31
    const-string v4, "result_"

    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 42
    move-result-object v4

    .line 43
    if-eqz v4, :cond_1

    .line 45
    iget-object v5, v0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 47
    invoke-virtual {v5}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 58
    const/4 v5, 0x7

    .line 59
    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 62
    move-result-object v3

    .line 63
    iget-object v5, v0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 65
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    new-instance v2, Ljava/util/HashMap;

    .line 71
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 74
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 81
    move-result-object v3

    .line 82
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_4

    .line 88
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Ljava/lang/String;

    .line 94
    const-string v5, "fragment_"

    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_3

    .line 102
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_3

    .line 108
    iget-object v6, v0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 110
    invoke-virtual {v6}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v6}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 117
    move-result-object v6

    .line 118
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 121
    const/16 v6, 0x9

    .line 123
    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    iget-object v3, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 133
    invoke-virtual {v3, v2}, Landroidx/fragment/app/u0;->y(Ljava/util/HashMap;)V

    .line 136
    const-string v2, "state"

    .line 138
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 141
    move-result-object v1

    .line 142
    check-cast v1, Landroidx/fragment/app/FragmentManagerState;

    .line 144
    if-nez v1, :cond_5

    .line 146
    :goto_2
    return-void

    .line 147
    :cond_5
    iget-object v3, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 149
    invoke-virtual {v3}, Landroidx/fragment/app/u0;->w()V

    .line 152
    iget-object v3, v1, Landroidx/fragment/app/FragmentManagerState;->a:Ljava/util/ArrayList;

    .line 154
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 157
    move-result v4

    .line 158
    const/4 v5, 0x0

    .line 159
    move v6, v5

    .line 160
    :cond_6
    :goto_3
    const/4 v7, 0x2

    .line 161
    if-ge v6, v4, :cond_a

    .line 163
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    move-result-object v8

    .line 167
    add-int/lit8 v6, v6, 0x1

    .line 169
    check-cast v8, Ljava/lang/String;

    .line 171
    iget-object v9, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 173
    const/4 v10, 0x0

    .line 174
    invoke-virtual {v9, v8, v10}, Landroidx/fragment/app/u0;->C(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 177
    move-result-object v8

    .line 178
    if-eqz v8, :cond_6

    .line 180
    invoke-virtual {v8, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 183
    move-result-object v9

    .line 184
    check-cast v9, Landroidx/fragment/app/FragmentState;

    .line 186
    iget-object v10, v0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 188
    iget-object v9, v9, Landroidx/fragment/app/FragmentState;->b:Ljava/lang/String;

    .line 190
    invoke-virtual {v10, v9}, Landroidx/fragment/app/n0;->f(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 193
    move-result-object v9

    .line 194
    if-eqz v9, :cond_8

    .line 196
    invoke-static {v7}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 199
    move-result v10

    .line 200
    if-eqz v10, :cond_7

    .line 202
    invoke-virtual {v9}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 205
    :cond_7
    new-instance v10, Landroidx/fragment/app/s0;

    .line 207
    iget-object v11, v0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 209
    iget-object v12, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 211
    invoke-direct {v10, v11, v12, v9, v8}, Landroidx/fragment/app/s0;-><init>(Landroidx/fragment/app/d0;Landroidx/fragment/app/u0;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V

    .line 214
    goto :goto_4

    .line 215
    :cond_8
    new-instance v11, Landroidx/fragment/app/s0;

    .line 217
    iget-object v12, v0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 219
    iget-object v13, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 221
    iget-object v9, v0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 223
    invoke-virtual {v9}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 226
    move-result-object v9

    .line 227
    invoke-virtual {v9}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 230
    move-result-object v14

    .line 231
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->L0()Landroidx/fragment/app/y;

    .line 234
    move-result-object v15

    .line 235
    move-object/from16 v16, v8

    .line 237
    invoke-direct/range {v11 .. v16}, Landroidx/fragment/app/s0;-><init>(Landroidx/fragment/app/d0;Landroidx/fragment/app/u0;Ljava/lang/ClassLoader;Landroidx/fragment/app/y;Landroid/os/Bundle;)V

    .line 240
    move-object v10, v11

    .line 241
    :goto_4
    invoke-virtual {v10}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 244
    move-result-object v9

    .line 245
    iput-object v8, v9, Landroidx/fragment/app/Fragment;->mSavedFragmentState:Landroid/os/Bundle;

    .line 247
    iput-object v0, v9, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 249
    invoke-static {v7}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 252
    move-result v7

    .line 253
    if-eqz v7, :cond_9

    .line 255
    invoke-virtual {v9}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 258
    :cond_9
    iget-object v7, v0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 260
    invoke-virtual {v7}, Landroidx/fragment/app/z;->f()Landroid/content/Context;

    .line 263
    move-result-object v7

    .line 264
    invoke-virtual {v7}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 267
    move-result-object v7

    .line 268
    invoke-virtual {v10, v7}, Landroidx/fragment/app/s0;->o(Ljava/lang/ClassLoader;)V

    .line 271
    iget-object v7, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 273
    invoke-virtual {v7, v10}, Landroidx/fragment/app/u0;->s(Landroidx/fragment/app/s0;)V

    .line 276
    iget v7, v0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 278
    invoke-virtual {v10, v7}, Landroidx/fragment/app/s0;->t(I)V

    .line 281
    goto :goto_3

    .line 282
    :cond_a
    iget-object v2, v0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 284
    invoke-virtual {v2}, Landroidx/fragment/app/n0;->i()Ljava/util/Collection;

    .line 287
    move-result-object v2

    .line 288
    check-cast v2, Ljava/util/ArrayList;

    .line 290
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 293
    move-result v3

    .line 294
    move v4, v5

    .line 295
    :cond_b
    :goto_5
    if-ge v4, v3, :cond_d

    .line 297
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 300
    move-result-object v6

    .line 301
    add-int/lit8 v4, v4, 0x1

    .line 303
    check-cast v6, Landroidx/fragment/app/Fragment;

    .line 305
    iget-object v8, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 307
    iget-object v9, v6, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 309
    invoke-virtual {v8, v9}, Landroidx/fragment/app/u0;->c(Ljava/lang/String;)Z

    .line 312
    move-result v8

    .line 313
    if-nez v8, :cond_b

    .line 315
    invoke-static {v7}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 318
    move-result v8

    .line 319
    if-eqz v8, :cond_c

    .line 321
    invoke-virtual {v6}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 324
    iget-object v8, v1, Landroidx/fragment/app/FragmentManagerState;->a:Ljava/util/ArrayList;

    .line 326
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 329
    :cond_c
    iget-object v8, v0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 331
    invoke-virtual {v8, v6}, Landroidx/fragment/app/n0;->m(Landroidx/fragment/app/Fragment;)V

    .line 334
    iput-object v0, v6, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 336
    new-instance v8, Landroidx/fragment/app/s0;

    .line 338
    iget-object v9, v0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 340
    iget-object v10, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 342
    invoke-direct {v8, v9, v10, v6}, Landroidx/fragment/app/s0;-><init>(Landroidx/fragment/app/d0;Landroidx/fragment/app/u0;Landroidx/fragment/app/Fragment;)V

    .line 345
    const/4 v9, 0x1

    .line 346
    invoke-virtual {v8, v9}, Landroidx/fragment/app/s0;->t(I)V

    .line 349
    invoke-virtual {v8}, Landroidx/fragment/app/s0;->m()V

    .line 352
    iput-boolean v9, v6, Landroidx/fragment/app/Fragment;->mRemoving:Z

    .line 354
    invoke-virtual {v8}, Landroidx/fragment/app/s0;->m()V

    .line 357
    goto :goto_5

    .line 358
    :cond_d
    iget-object v2, v0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 360
    iget-object v3, v1, Landroidx/fragment/app/FragmentManagerState;->b:Ljava/util/ArrayList;

    .line 362
    invoke-virtual {v2, v3}, Landroidx/fragment/app/u0;->x(Ljava/util/List;)V

    .line 365
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->c:[Landroidx/fragment/app/BackStackRecordState;

    .line 367
    if-eqz v2, :cond_f

    .line 369
    new-instance v2, Ljava/util/ArrayList;

    .line 371
    iget-object v3, v1, Landroidx/fragment/app/FragmentManagerState;->c:[Landroidx/fragment/app/BackStackRecordState;

    .line 373
    array-length v3, v3

    .line 374
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 377
    iput-object v2, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 379
    move v2, v5

    .line 380
    :goto_6
    iget-object v3, v1, Landroidx/fragment/app/FragmentManagerState;->c:[Landroidx/fragment/app/BackStackRecordState;

    .line 382
    array-length v4, v3

    .line 383
    if-ge v2, v4, :cond_10

    .line 385
    aget-object v3, v3, v2

    .line 387
    invoke-virtual {v3, v0}, Landroidx/fragment/app/BackStackRecordState;->b(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/b;

    .line 390
    move-result-object v3

    .line 391
    invoke-static {v7}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 394
    move-result v4

    .line 395
    if-eqz v4, :cond_e

    .line 397
    invoke-virtual {v3}, Landroidx/fragment/app/b;->toString()Ljava/lang/String;

    .line 400
    new-instance v4, Landroidx/fragment/app/e1;

    .line 402
    const-string v6, "FragmentManager"

    .line 404
    invoke-direct {v4, v6}, Landroidx/fragment/app/e1;-><init>(Ljava/lang/String;)V

    .line 407
    new-instance v6, Ljava/io/PrintWriter;

    .line 409
    invoke-direct {v6, v4}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 412
    const-string v4, "  "

    .line 414
    invoke-virtual {v3, v4, v6, v5}, Landroidx/fragment/app/b;->Z(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    .line 417
    invoke-virtual {v6}, Ljava/io/PrintWriter;->close()V

    .line 420
    :cond_e
    iget-object v4, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 422
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    add-int/lit8 v2, v2, 0x1

    .line 427
    goto :goto_6

    .line 428
    :cond_f
    new-instance v2, Ljava/util/ArrayList;

    .line 430
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 433
    iput-object v2, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 435
    :cond_10
    iget-object v2, v0, Landroidx/fragment/app/FragmentManager;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 437
    iget v3, v1, Landroidx/fragment/app/FragmentManagerState;->d:I

    .line 439
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 442
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->e:Ljava/lang/String;

    .line 444
    if-eqz v2, :cond_11

    .line 446
    invoke-virtual {v0, v2}, Landroidx/fragment/app/FragmentManager;->s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 449
    move-result-object v2

    .line 450
    iput-object v2, v0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 452
    invoke-direct {v0, v2}, Landroidx/fragment/app/FragmentManager;->W(Landroidx/fragment/app/Fragment;)V

    .line 455
    :cond_11
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->f:Ljava/util/ArrayList;

    .line 457
    if-eqz v2, :cond_12

    .line 459
    :goto_7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 462
    move-result v3

    .line 463
    if-ge v5, v3, :cond_12

    .line 465
    iget-object v3, v0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 467
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 470
    move-result-object v4

    .line 471
    check-cast v4, Ljava/lang/String;

    .line 473
    iget-object v6, v1, Landroidx/fragment/app/FragmentManagerState;->g:Ljava/util/ArrayList;

    .line 475
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 478
    move-result-object v6

    .line 479
    check-cast v6, Landroidx/fragment/app/BackStackState;

    .line 481
    invoke-interface {v3, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 484
    add-int/lit8 v5, v5, 0x1

    .line 486
    goto :goto_7

    .line 487
    :cond_12
    new-instance v2, Ljava/util/ArrayDeque;

    .line 489
    iget-object v1, v1, Landroidx/fragment/app/FragmentManagerState;->h:Ljava/util/ArrayList;

    .line 491
    invoke-direct {v2, v1}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    .line 494
    iput-object v2, v0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 496
    return-void
.end method

.method P()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 5
    return-void
.end method

.method P0()Landroid/view/LayoutInflater$Factory2;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->f:Landroidx/fragment/app/c0;

    .line 3
    return-object v0
.end method

.method P1()Landroidx/fragment/app/m0;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    instance-of v0, v0, Landroidx/lifecycle/o2;

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/n0;->j()Landroidx/fragment/app/m0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 24
    const/4 v0, 0x0

    .line 25
    throw v0
.end method

.method Q(Z)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    instance-of v0, v0, Landroidx/core/content/e0;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string v0, "Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->performLowMemory()V

    .line 49
    if-eqz p1, :cond_2

    .line 51
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v1, v2}, Landroidx/fragment/app/FragmentManager;->Q(Z)V

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    return-void
.end method

.method Q0()Landroidx/fragment/app/d0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 3
    return-object v0
.end method

.method R(ZZ)V
    .locals 3

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    instance-of v0, v0, Landroidx/core/app/e0;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string p2, "Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."

    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->performMultiWindowModeChanged(Z)V

    .line 49
    if-eqz p2, :cond_2

    .line 51
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/FragmentManager;->R(ZZ)V

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    return-void
.end method

.method R0()Landroidx/fragment/app/Fragment;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 3
    return-object v0
.end method

.method R1()Landroid/os/Parcelable;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    instance-of v0, v0, Landroidx/savedstate/m;

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->S1()Landroid/os/Bundle;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    return-object v1

    .line 19
    :cond_0
    return-object v0

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    const-string v2, "You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."

    .line 24
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 30
    throw v1
.end method

.method S(Landroidx/fragment/app/Fragment;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/fragment/app/o0;

    .line 19
    invoke-interface {v1, p0, p1}, Landroidx/fragment/app/o0;->a(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public S0()Landroidx/fragment/app/Fragment;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 3
    return-object v0
.end method

.method S1()Landroid/os/Bundle;
    .locals 10
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A0()V

    .line 9
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->k0()V

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 16
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 18
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 20
    invoke-virtual {v2, v1}, Landroidx/fragment/app/n0;->o(Z)V

    .line 23
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 25
    invoke-virtual {v1}, Landroidx/fragment/app/u0;->z()Ljava/util/ArrayList;

    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 31
    invoke-virtual {v2}, Landroidx/fragment/app/u0;->n()Ljava/util/HashMap;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x2

    .line 40
    if-eqz v3, :cond_0

    .line 42
    invoke-static {v4}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 45
    return-object v0

    .line 46
    :cond_0
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 48
    invoke-virtual {v3}, Landroidx/fragment/app/u0;->A()Ljava/util/ArrayList;

    .line 51
    move-result-object v3

    .line 52
    iget-object v5, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 54
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 57
    move-result v5

    .line 58
    if-lez v5, :cond_2

    .line 60
    new-array v6, v5, [Landroidx/fragment/app/BackStackRecordState;

    .line 62
    const/4 v7, 0x0

    .line 63
    :goto_0
    if-ge v7, v5, :cond_3

    .line 65
    new-instance v8, Landroidx/fragment/app/BackStackRecordState;

    .line 67
    iget-object v9, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 69
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v9

    .line 73
    check-cast v9, Landroidx/fragment/app/b;

    .line 75
    invoke-direct {v8, v9}, Landroidx/fragment/app/BackStackRecordState;-><init>(Landroidx/fragment/app/b;)V

    .line 78
    aput-object v8, v6, v7

    .line 80
    invoke-static {v4}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 83
    move-result v8

    .line 84
    if-eqz v8, :cond_1

    .line 86
    iget-object v8, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 88
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v8

    .line 92
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    const/4 v6, 0x0

    .line 99
    :cond_3
    new-instance v4, Landroidx/fragment/app/FragmentManagerState;

    .line 101
    invoke-direct {v4}, Landroidx/fragment/app/FragmentManagerState;-><init>()V

    .line 104
    iput-object v1, v4, Landroidx/fragment/app/FragmentManagerState;->a:Ljava/util/ArrayList;

    .line 106
    iput-object v3, v4, Landroidx/fragment/app/FragmentManagerState;->b:Ljava/util/ArrayList;

    .line 108
    iput-object v6, v4, Landroidx/fragment/app/FragmentManagerState;->c:[Landroidx/fragment/app/BackStackRecordState;

    .line 110
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 112
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 115
    move-result v1

    .line 116
    iput v1, v4, Landroidx/fragment/app/FragmentManagerState;->d:I

    .line 118
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 120
    if-eqz v1, :cond_4

    .line 122
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 124
    iput-object v1, v4, Landroidx/fragment/app/FragmentManagerState;->e:Ljava/lang/String;

    .line 126
    :cond_4
    iget-object v1, v4, Landroidx/fragment/app/FragmentManagerState;->f:Ljava/util/ArrayList;

    .line 128
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 130
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 137
    iget-object v1, v4, Landroidx/fragment/app/FragmentManagerState;->g:Ljava/util/ArrayList;

    .line 139
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 141
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 148
    new-instance v1, Ljava/util/ArrayList;

    .line 150
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 152
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 155
    iput-object v1, v4, Landroidx/fragment/app/FragmentManagerState;->h:Ljava/util/ArrayList;

    .line 157
    const-string v1, "state"

    .line 159
    invoke-virtual {v0, v1, v4}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 162
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 164
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 167
    move-result-object v1

    .line 168
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 171
    move-result-object v1

    .line 172
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    move-result v3

    .line 176
    if-eqz v3, :cond_5

    .line 178
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    move-result-object v3

    .line 182
    check-cast v3, Ljava/lang/String;

    .line 184
    const-string v4, "result_"

    .line 186
    invoke-static {v4, v3}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 189
    move-result-object v4

    .line 190
    iget-object v5, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 192
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    move-result-object v3

    .line 196
    check-cast v3, Landroid/os/Bundle;

    .line 198
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 201
    goto :goto_1

    .line 202
    :cond_5
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 205
    move-result-object v1

    .line 206
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 209
    move-result-object v1

    .line 210
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_6

    .line 216
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Ljava/lang/String;

    .line 222
    const-string v4, "fragment_"

    .line 224
    invoke-static {v4, v3}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 227
    move-result-object v4

    .line 228
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    move-result-object v3

    .line 232
    check-cast v3, Landroid/os/Bundle;

    .line 234
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 237
    goto :goto_2

    .line 238
    :cond_6
    return-object v0
.end method

.method T()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->m()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 24
    if-eqz v3, :cond_0

    .line 26
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->isHidden()Z

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 33
    iget-object v3, v3, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 35
    invoke-virtual {v3}, Landroidx/fragment/app/FragmentManager;->T()V

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-void
.end method

.method T0()Landroidx/fragment/app/j1;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->D:Landroidx/fragment/app/j1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, v0, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->T0()Landroidx/fragment/app/j1;

    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->E:Landroidx/fragment/app/j1;

    .line 19
    return-object v0
.end method

.method public T1(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$u;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/fragment/app/FragmentManager$u;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 10
    return-void
.end method

.method U(Landroid/view/MenuItem;)Z
    .locals 4
    .param p1    # Landroid/view/MenuItem;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 30
    if-eqz v3, :cond_1

    .line 32
    invoke-virtual {v3, p1}, Landroidx/fragment/app/Fragment;->performOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    return v2

    .line 39
    :cond_2
    return v1
.end method

.method public U0()Lc2/c$c;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->S:Lc2/c$c;

    .line 3
    return-object v0
.end method

.method U1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z
    .locals 19
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Landroidx/fragment/app/FragmentManager;->t0(Ljava/lang/String;IZ)I

    .line 10
    move-result v2

    .line 11
    const/4 v4, 0x0

    .line 12
    if-gez v2, :cond_0

    .line 14
    return v4

    .line 15
    :cond_0
    move v5, v2

    .line 16
    :goto_0
    iget-object v6, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v6

    .line 22
    const/4 v7, 0x0

    .line 23
    const-string v8, "saveBackStack(\""

    .line 25
    if-ge v5, v6, :cond_2

    .line 27
    iget-object v6, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Landroidx/fragment/app/b;

    .line 35
    iget-boolean v9, v6, Landroidx/fragment/app/w0;->r:Z

    .line 37
    if-eqz v9, :cond_1

    .line 39
    add-int/lit8 v5, v5, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 46
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    const-string v1, "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found "

    .line 54
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    const-string v1, " that did not use setReorderingAllowed(true)."

    .line 62
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    invoke-direct {v0, v2}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 75
    throw v7

    .line 76
    :cond_2
    new-instance v5, Ljava/util/HashSet;

    .line 78
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 81
    move v6, v2

    .line 82
    :goto_1
    iget-object v9, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 84
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 87
    move-result v9

    .line 88
    if-ge v6, v9, :cond_c

    .line 90
    iget-object v9, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 92
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    move-result-object v9

    .line 96
    check-cast v9, Landroidx/fragment/app/b;

    .line 98
    new-instance v10, Ljava/util/HashSet;

    .line 100
    invoke-direct {v10}, Ljava/util/HashSet;-><init>()V

    .line 103
    new-instance v11, Ljava/util/HashSet;

    .line 105
    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 108
    iget-object v12, v9, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 110
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 113
    move-result v13

    .line 114
    move v14, v4

    .line 115
    :goto_2
    if-ge v14, v13, :cond_9

    .line 117
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    move-result-object v15

    .line 121
    add-int/lit8 v14, v14, 0x1

    .line 123
    check-cast v15, Landroidx/fragment/app/w0$a;

    .line 125
    iget-object v4, v15, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 127
    if-nez v4, :cond_3

    .line 129
    :goto_3
    const/4 v4, 0x0

    .line 130
    goto :goto_2

    .line 131
    :cond_3
    move-object/from16 v16, v7

    .line 133
    iget-boolean v7, v15, Landroidx/fragment/app/w0$a;->c:Z

    .line 135
    const/4 v3, 0x2

    .line 136
    if-eqz v7, :cond_4

    .line 138
    iget v7, v15, Landroidx/fragment/app/w0$a;->a:I

    .line 140
    move/from16 v18, v6

    .line 142
    const/4 v6, 0x1

    .line 143
    if-eq v7, v6, :cond_5

    .line 145
    if-eq v7, v3, :cond_5

    .line 147
    const/16 v6, 0x8

    .line 149
    if-ne v7, v6, :cond_6

    .line 151
    goto :goto_4

    .line 152
    :cond_4
    move/from16 v18, v6

    .line 154
    :cond_5
    :goto_4
    invoke-virtual {v5, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 157
    invoke-virtual {v10, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 160
    :cond_6
    iget v6, v15, Landroidx/fragment/app/w0$a;->a:I

    .line 162
    const/4 v7, 0x1

    .line 163
    if-eq v6, v7, :cond_7

    .line 165
    if-ne v6, v3, :cond_8

    .line 167
    :cond_7
    invoke-virtual {v11, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 170
    :cond_8
    move-object/from16 v7, v16

    .line 172
    move/from16 v6, v18

    .line 174
    const/4 v3, 0x1

    .line 175
    goto :goto_3

    .line 176
    :cond_9
    move/from16 v18, v6

    .line 178
    move-object/from16 v16, v7

    .line 180
    invoke-virtual {v10, v11}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 183
    invoke-virtual {v10}, Ljava/util/HashSet;->isEmpty()Z

    .line 186
    move-result v3

    .line 187
    if-nez v3, :cond_b

    .line 189
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 191
    const-string v3, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment"

    .line 193
    invoke-static {v8, v1, v3}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v10}, Ljava/util/HashSet;->size()I

    .line 200
    move-result v3

    .line 201
    const/4 v6, 0x1

    .line 202
    if-ne v3, v6, :cond_a

    .line 204
    new-instance v3, Ljava/lang/StringBuilder;

    .line 206
    const-string v4, " "

    .line 208
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    invoke-virtual {v10}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 214
    move-result-object v4

    .line 215
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 218
    move-result-object v4

    .line 219
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    move-result-object v3

    .line 226
    goto :goto_5

    .line 227
    :cond_a
    new-instance v3, Ljava/lang/StringBuilder;

    .line 229
    const-string v4, "s "

    .line 231
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 234
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    move-result-object v3

    .line 241
    :goto_5
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    const-string v3, " in "

    .line 246
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 252
    const-string v3, " that were previously added to the FragmentManager through a separate FragmentTransaction."

    .line 254
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    move-result-object v1

    .line 261
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 264
    invoke-direct {v0, v2}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 267
    throw v16

    .line 268
    :cond_b
    add-int/lit8 v6, v18, 0x1

    .line 270
    move-object/from16 v7, v16

    .line 272
    const/4 v3, 0x1

    .line 273
    const/4 v4, 0x0

    .line 274
    goto/16 :goto_1

    .line 276
    :cond_c
    move-object/from16 v16, v7

    .line 278
    new-instance v3, Ljava/util/ArrayDeque;

    .line 280
    invoke-direct {v3, v5}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    .line 283
    :cond_d
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 286
    move-result v4

    .line 287
    if-nez v4, :cond_11

    .line 289
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 292
    move-result-object v4

    .line 293
    check-cast v4, Landroidx/fragment/app/Fragment;

    .line 295
    iget-boolean v6, v4, Landroidx/fragment/app/Fragment;->mRetainInstance:Z

    .line 297
    if-eqz v6, :cond_f

    .line 299
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 301
    const-string v3, "\") must not contain retained fragments. Found "

    .line 303
    invoke-static {v8, v1, v3}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    move-result-object v1

    .line 307
    invoke-virtual {v5, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 310
    move-result v3

    .line 311
    if-eqz v3, :cond_e

    .line 313
    const-string v3, "direct reference to retained "

    .line 315
    goto :goto_6

    .line 316
    :cond_e
    const-string v3, "retained child "

    .line 318
    :goto_6
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    const-string v3, "fragment "

    .line 323
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 329
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    move-result-object v1

    .line 333
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 336
    invoke-direct {v0, v2}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 339
    throw v16

    .line 340
    :cond_f
    iget-object v4, v4, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 342
    invoke-virtual {v4}, Landroidx/fragment/app/FragmentManager;->E0()Ljava/util/List;

    .line 345
    move-result-object v4

    .line 346
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 349
    move-result-object v4

    .line 350
    :cond_10
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 353
    move-result v6

    .line 354
    if-eqz v6, :cond_d

    .line 356
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 359
    move-result-object v6

    .line 360
    check-cast v6, Landroidx/fragment/app/Fragment;

    .line 362
    if-eqz v6, :cond_10

    .line 364
    invoke-virtual {v3, v6}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 367
    goto :goto_7

    .line 368
    :cond_11
    new-instance v3, Ljava/util/ArrayList;

    .line 370
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 373
    invoke-virtual {v5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 376
    move-result-object v4

    .line 377
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 380
    move-result v5

    .line 381
    if-eqz v5, :cond_12

    .line 383
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 386
    move-result-object v5

    .line 387
    check-cast v5, Landroidx/fragment/app/Fragment;

    .line 389
    iget-object v5, v5, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 391
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 394
    goto :goto_8

    .line 395
    :cond_12
    new-instance v4, Ljava/util/ArrayList;

    .line 397
    iget-object v5, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 399
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 402
    move-result v5

    .line 403
    sub-int/2addr v5, v2

    .line 404
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 407
    move v5, v2

    .line 408
    :goto_9
    iget-object v6, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 410
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 413
    move-result v6

    .line 414
    if-ge v5, v6, :cond_13

    .line 416
    move-object/from16 v6, v16

    .line 418
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 421
    add-int/lit8 v5, v5, 0x1

    .line 423
    goto :goto_9

    .line 424
    :cond_13
    new-instance v5, Landroidx/fragment/app/BackStackState;

    .line 426
    invoke-direct {v5, v3, v4}, Landroidx/fragment/app/BackStackState;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 429
    iget-object v3, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 431
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 434
    move-result v3

    .line 435
    const/16 v17, 0x1

    .line 437
    add-int/lit8 v3, v3, -0x1

    .line 439
    :goto_a
    if-lt v3, v2, :cond_14

    .line 441
    iget-object v6, v0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 443
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 446
    move-result-object v6

    .line 447
    check-cast v6, Landroidx/fragment/app/b;

    .line 449
    new-instance v7, Landroidx/fragment/app/b;

    .line 451
    invoke-direct {v7, v6}, Landroidx/fragment/app/b;-><init>(Landroidx/fragment/app/b;)V

    .line 454
    invoke-virtual {v7}, Landroidx/fragment/app/b;->W()V

    .line 457
    new-instance v8, Landroidx/fragment/app/BackStackRecordState;

    .line 459
    invoke-direct {v8, v7}, Landroidx/fragment/app/BackStackRecordState;-><init>(Landroidx/fragment/app/b;)V

    .line 462
    sub-int v7, v3, v2

    .line 464
    invoke-virtual {v4, v7, v8}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 467
    const/4 v7, 0x1

    .line 468
    iput-boolean v7, v6, Landroidx/fragment/app/b;->Q:Z

    .line 470
    move-object/from16 v8, p1

    .line 472
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 475
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 477
    move-object/from16 v9, p2

    .line 479
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 482
    add-int/lit8 v3, v3, -0x1

    .line 484
    goto :goto_a

    .line 485
    :cond_14
    const/4 v7, 0x1

    .line 486
    iget-object v2, v0, Landroidx/fragment/app/FragmentManager;->l:Ljava/util/Map;

    .line 488
    invoke-interface {v2, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    return v7
.end method

.method V(Landroid/view/Menu;)V
    .locals 2
    .param p1    # Landroid/view/Menu;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v0

    .line 17
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 29
    if-eqz v1, :cond_1

    .line 31
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->performOptionsMenuClosed(Landroid/view/Menu;)V

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_1
    return-void
.end method

.method public V1(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment$SavedState;
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    iget-object v1, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/fragment/app/u0;->o(Ljava/lang/String;)Landroidx/fragment/app/s0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-virtual {v0}, Landroidx/fragment/app/s0;->q()Landroidx/fragment/app/Fragment$SavedState;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    const-string v1, "Fragment "

    .line 30
    const-string v2, " is not currently in the FragmentManager"

    .line 32
    invoke-static {v1, p1, v2}, Landroidx/fragment/app/q;->a(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 42
    const/4 p1, 0x0

    .line 43
    throw p1
.end method

.method W0(Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/n2;
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/n0;->k(Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/n2;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method W1()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 15
    invoke-virtual {v1}, Landroidx/fragment/app/z;->h()Landroid/os/Handler;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->T:Ljava/lang/Runnable;

    .line 21
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 26
    invoke-virtual {v1}, Landroidx/fragment/app/z;->h()Landroid/os/Handler;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->T:Ljava/lang/Runnable;

    .line 32
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 35
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    throw v1
.end method

.method X()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 5
    return-void
.end method

.method X0()V
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 10
    sget-boolean v2, Landroidx/fragment/app/FragmentManager;->a0:Z

    .line 12
    const/4 v3, 0x3

    .line 13
    if-eqz v2, :cond_8

    .line 15
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 17
    if-eqz v2, :cond_8

    .line 19
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 27
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 29
    iget-object v4, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 31
    invoke-virtual {p0, v4}, Landroidx/fragment/app/FragmentManager;->B0(Landroidx/fragment/app/b;)Ljava/util/Set;

    .line 34
    move-result-object v4

    .line 35
    invoke-direct {v2, v4}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 38
    iget-object v4, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 43
    move-result v5

    .line 44
    move v6, v1

    .line 45
    :cond_0
    if-ge v6, v5, :cond_1

    .line 47
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v7

    .line 51
    add-int/lit8 v6, v6, 0x1

    .line 53
    check-cast v7, Landroidx/fragment/app/FragmentManager$p;

    .line 55
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 58
    move-result-object v8

    .line 59
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_0

    .line 65
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Landroidx/fragment/app/Fragment;

    .line 71
    invoke-interface {v7, v9, v0}, Landroidx/fragment/app/FragmentManager$p;->e(Landroidx/fragment/app/Fragment;Z)V

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 77
    iget-object v2, v2, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 79
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 82
    move-result v4

    .line 83
    move v5, v1

    .line 84
    :cond_2
    :goto_1
    if-ge v5, v4, :cond_3

    .line 86
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object v6

    .line 90
    add-int/lit8 v5, v5, 0x1

    .line 92
    check-cast v6, Landroidx/fragment/app/w0$a;

    .line 94
    iget-object v6, v6, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 96
    if-eqz v6, :cond_2

    .line 98
    iput-boolean v1, v6, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    new-instance v2, Ljava/util/ArrayList;

    .line 103
    iget-object v4, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 105
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 108
    move-result-object v4

    .line 109
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 112
    invoke-virtual {p0, v2, v1, v0}, Landroidx/fragment/app/FragmentManager;->F(Ljava/util/ArrayList;II)Ljava/util/Set;

    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Ljava/util/HashSet;

    .line 118
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 121
    move-result-object v0

    .line 122
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_4

    .line 128
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Landroidx/fragment/app/i1;

    .line 134
    invoke-virtual {v2}, Landroidx/fragment/app/i1;->f()V

    .line 137
    goto :goto_2

    .line 138
    :cond_4
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 140
    iget-object v0, v0, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 142
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 145
    move-result v2

    .line 146
    :cond_5
    :goto_3
    if-ge v1, v2, :cond_6

    .line 148
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    move-result-object v4

    .line 152
    add-int/lit8 v1, v1, 0x1

    .line 154
    check-cast v4, Landroidx/fragment/app/w0$a;

    .line 156
    iget-object v4, v4, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 158
    if-eqz v4, :cond_5

    .line 160
    iget-object v5, v4, Landroidx/fragment/app/Fragment;->mContainer:Landroid/view/ViewGroup;

    .line 162
    if-nez v5, :cond_5

    .line 164
    invoke-virtual {p0, v4}, Landroidx/fragment/app/FragmentManager;->G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;

    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v4}, Landroidx/fragment/app/s0;->m()V

    .line 171
    goto :goto_3

    .line 172
    :cond_6
    const/4 v0, 0x0

    .line 173
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 175
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 178
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_7

    .line 184
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 186
    invoke-virtual {v0}, Landroidx/activity/f1;->isEnabled()Z

    .line 189
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->toString()Ljava/lang/String;

    .line 192
    :cond_7
    return-void

    .line 193
    :cond_8
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 195
    invoke-virtual {v0}, Landroidx/activity/f1;->isEnabled()Z

    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_9

    .line 201
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 204
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->v1()Z

    .line 207
    return-void

    .line 208
    :cond_9
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 211
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->g:Landroidx/activity/j1;

    .line 213
    invoke-virtual {v0}, Landroidx/activity/j1;->n()V

    .line 216
    return-void
.end method

.method X1(Landroidx/fragment/app/Fragment;Z)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->K0(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    instance-of v0, p1, Landroidx/fragment/app/FragmentContainerView;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p1, Landroidx/fragment/app/FragmentContainerView;

    .line 13
    xor-int/lit8 p2, p2, 0x1

    .line 15
    invoke-virtual {p1, p2}, Landroidx/fragment/app/FragmentContainerView;->c(Z)V

    .line 18
    :cond_0
    return-void
.end method

.method Y(ZZ)V
    .locals 3

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    instance-of v0, v0, Landroidx/core/app/g0;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    const-string p2, "Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."

    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->g2(Ljava/lang/RuntimeException;)V

    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->performPictureInPictureModeChanged(Z)V

    .line 49
    if-eqz p2, :cond_2

    .line 51
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->mChildFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/FragmentManager;->Y(ZZ)V

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    return-void
.end method

.method Y0(Landroidx/fragment/app/Fragment;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    :cond_0
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHidden:Z

    .line 13
    if-nez v0, :cond_1

    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHidden:Z

    .line 18
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mHiddenChanged:Z

    .line 20
    xor-int/2addr v0, v1

    .line 21
    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHiddenChanged:Z

    .line 23
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->d2(Landroidx/fragment/app/Fragment;)V

    .line 26
    :cond_1
    return-void
.end method

.method public Y1(Landroidx/fragment/app/y;)V
    .locals 0
    .param p1    # Landroidx/fragment/app/y;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->B:Landroidx/fragment/app/y;

    .line 3
    return-void
.end method

.method Z(Landroid/view/Menu;)Z
    .locals 5
    .param p1    # Landroid/view/Menu;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 30
    if-eqz v3, :cond_1

    .line 32
    invoke-virtual {p0, v3}, Landroidx/fragment/app/FragmentManager;->f1(Landroidx/fragment/app/Fragment;)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    invoke-virtual {v3, p1}, Landroidx/fragment/app/Fragment;->performPrepareOptionsMenu(Landroid/view/Menu;)Z

    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 44
    move v1, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return v1
.end method

.method Z0(Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mAdded:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 14
    :cond_0
    return-void
.end method

.method Z1(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mHost:Landroidx/fragment/app/z;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 19
    if-ne v0, p0, :cond_1

    .line 21
    :cond_0
    iput-object p2, p1, Landroidx/fragment/app/Fragment;->mMaxState:Landroidx/lifecycle/d0$b;

    .line 23
    return-void

    .line 24
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    const-string v1, "Fragment "

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    const-string p1, " is not an active fragment of FragmentManager "

    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p2
.end method

.method public final a(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->n:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/fragment/app/FragmentManager$o;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object v1, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentManager$o;->b(Landroidx/lifecycle/d0$b;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/FragmentManager$o;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 25
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    :goto_0
    const/4 p1, 0x2

    .line 29
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    :cond_1
    return-void
.end method

.method a0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 6
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->W(Landroidx/fragment/app/Fragment;)V

    .line 9
    return-void
.end method

.method public a1()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 3
    return v0
.end method

.method a2(Landroidx/fragment/app/Fragment;)V
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 5
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mHost:Landroidx/fragment/app/z;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 21
    if-ne v0, p0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    const-string v2, "Fragment "

    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    const-string p1, " is not an active fragment of FragmentManager "

    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    throw v0

    .line 52
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 54
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 56
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->W(Landroidx/fragment/app/Fragment;)V

    .line 59
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->A:Landroidx/fragment/app/Fragment;

    .line 61
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->W(Landroidx/fragment/app/Fragment;)V

    .line 64
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->n:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/fragment/app/FragmentManager$o;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager$o;->c()V

    .line 14
    :cond_0
    const/4 p1, 0x2

    .line 15
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 18
    return-void
.end method

.method b0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 11
    const/4 v0, 0x7

    .line 12
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 15
    return-void
.end method

.method b2(Landroidx/fragment/app/j1;)V
    .locals 0
    .param p1    # Landroidx/fragment/app/j1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->D:Landroidx/fragment/app/j1;

    .line 3
    return-void
.end method

.method public final c(Ljava/lang/String;Landroidx/lifecycle/o0;Landroidx/fragment/app/q0;)V
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/o0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/q0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Landroidx/fragment/app/FragmentManager$g;

    .line 16
    invoke-direct {v0, p0, p1, p3, p2}, Landroidx/fragment/app/FragmentManager$g;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Landroidx/fragment/app/q0;Landroidx/lifecycle/d0;)V

    .line 19
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->n:Ljava/util/Map;

    .line 21
    new-instance v2, Landroidx/fragment/app/FragmentManager$o;

    .line 23
    invoke-direct {v2, p2, p3, v0}, Landroidx/fragment/app/FragmentManager$o;-><init>(Landroidx/lifecycle/d0;Landroidx/fragment/app/q0;Landroidx/lifecycle/j0;)V

    .line 26
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/fragment/app/FragmentManager$o;

    .line 32
    if-eqz p1, :cond_1

    .line 34
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager$o;->c()V

    .line 37
    :cond_1
    const/4 p1, 0x2

    .line 38
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    :cond_2
    invoke-virtual {p2, v0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 53
    return-void
.end method

.method c0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 11
    const/4 v0, 0x5

    .line 12
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 15
    return-void
.end method

.method public c2(Lc2/c$c;)V
    .locals 0
    .param p1    # Lc2/c$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->S:Lc2/c$c;

    .line 3
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->m:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    const/4 p1, 0x2

    .line 7
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 10
    return-void
.end method

.method e0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 6
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 13
    return-void
.end method

.method e1(Landroidx/fragment/app/Fragment;)Z
    .locals 0
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isHidden()Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method e2(Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    :cond_0
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHidden:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHidden:Z

    .line 18
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHiddenChanged:Z

    .line 20
    xor-int/lit8 v0, v0, 0x1

    .line 22
    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->mHiddenChanged:Z

    .line 24
    :cond_1
    return-void
.end method

.method f0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/fragment/app/FragmentManager;->d0(I)V

    .line 5
    return-void
.end method

.method f1(Landroidx/fragment/app/Fragment;)Z
    .locals 0
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isMenuVisible()Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method g1(Landroidx/fragment/app/Fragment;)Z
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->S0()Landroidx/fragment/app/Fragment;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 16
    iget-object p1, v0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 18
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->g1(Landroidx/fragment/app/Fragment;)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method public h0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/io/FileDescriptor;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/io/PrintWriter;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # [Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "    "

    .line 3
    invoke-static {p1, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 9
    invoke-virtual {v1, p1, p2, p3, p4}, Landroidx/fragment/app/u0;->e(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 12
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 14
    const/4 p4, 0x0

    .line 15
    if-eqz p2, :cond_0

    .line 17
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result p2

    .line 21
    if-lez p2, :cond_0

    .line 23
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 26
    const-string v1, "Fragments Created Menus:"

    .line 28
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 31
    move v1, p4

    .line 32
    :goto_0
    if-ge v1, p2, :cond_0

    .line 34
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->e:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Landroidx/fragment/app/Fragment;

    .line 42
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 45
    const-string v3, "  #"

    .line 47
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 50
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    .line 53
    const-string v3, ": "

    .line 55
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 58
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 70
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 73
    move-result p2

    .line 74
    if-lez p2, :cond_1

    .line 76
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 79
    const-string v1, "Back Stack:"

    .line 81
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 84
    move v1, p4

    .line 85
    :goto_1
    if-ge v1, p2, :cond_1

    .line 87
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 89
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroidx/fragment/app/b;

    .line 95
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 98
    const-string v3, "  #"

    .line 100
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 103
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    .line 106
    const-string v3, ": "

    .line 108
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 111
    invoke-virtual {v2}, Landroidx/fragment/app/b;->toString()Ljava/lang/String;

    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 118
    const/4 v3, 0x1

    .line 119
    invoke-virtual {v2, v0, p3, v3}, Landroidx/fragment/app/b;->Z(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 124
    goto :goto_1

    .line 125
    :cond_1
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 128
    new-instance p2, Ljava/lang/StringBuilder;

    .line 130
    const-string v0, "Back Stack Index: "

    .line 132
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 137
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 140
    move-result v0

    .line 141
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 151
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 153
    monitor-enter p2

    .line 154
    :try_start_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 156
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 159
    move-result v0

    .line 160
    if-lez v0, :cond_2

    .line 162
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 165
    const-string v1, "Pending Actions:"

    .line 167
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 170
    :goto_2
    if-ge p4, v0, :cond_2

    .line 172
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 174
    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Landroidx/fragment/app/FragmentManager$q;

    .line 180
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 183
    const-string v2, "  #"

    .line 185
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 188
    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    .line 191
    const-string v2, ": "

    .line 193
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 196
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 199
    add-int/lit8 p4, p4, 0x1

    .line 201
    goto :goto_2

    .line 202
    :catchall_0
    move-exception p1

    .line 203
    goto :goto_3

    .line 204
    :cond_2
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 205
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 208
    const-string p2, "FragmentManager misc state:"

    .line 210
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 213
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 216
    const-string p2, "  mHost="

    .line 218
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 221
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 223
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 226
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 229
    const-string p2, "  mContainer="

    .line 231
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 234
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 236
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 239
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 241
    if-eqz p2, :cond_3

    .line 243
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 246
    const-string p2, "  mParent="

    .line 248
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 251
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 253
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 256
    :cond_3
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 259
    const-string p2, "  mCurState="

    .line 261
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 264
    iget p2, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 266
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(I)V

    .line 269
    const-string p2, " mStateSaved="

    .line 271
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 274
    iget-boolean p2, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 276
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 279
    const-string p2, " mStopped="

    .line 281
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 284
    iget-boolean p2, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 286
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 289
    const-string p2, " mDestroyed="

    .line 291
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 294
    iget-boolean p2, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 296
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Z)V

    .line 299
    iget-boolean p2, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 301
    if-eqz p2, :cond_4

    .line 303
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 306
    const-string p1, "  mNeedMenuInvalidate="

    .line 308
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 311
    iget-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 313
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->println(Z)V

    .line 316
    :cond_4
    return-void

    .line 317
    :goto_3
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 318
    throw p1
.end method

.method h1(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 3
    if-lt v0, p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method public h2(Landroidx/fragment/app/FragmentManager$n;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager$n;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->p:Landroidx/fragment/app/d0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/d0;->p(Landroidx/fragment/app/FragmentManager$n;)V

    .line 6
    return-void
.end method

.method public i1()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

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

.method j1(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->H:Landroidx/activity/result/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;

    .line 7
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 9
    invoke-direct {v0, p1, p3}, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;-><init>(Ljava/lang/String;I)V

    .line 12
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 14
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 17
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->H:Landroidx/activity/result/i;

    .line 19
    invoke-virtual {p1, p2}, Landroidx/activity/result/i;->b(Ljava/lang/Object;)V

    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 25
    invoke-virtual {v0, p1, p2, p3}, Landroidx/fragment/app/z;->n(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V

    .line 28
    return-void
.end method

.method k1(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->F:Landroidx/activity/result/i;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v0, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;

    .line 7
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 9
    invoke-direct {v0, p1, p3}, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;-><init>(Ljava/lang/String;I)V

    .line 12
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 14
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 17
    if-eqz p4, :cond_0

    .line 19
    const-string p1, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 21
    invoke-virtual {p2, p1, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 24
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->F:Landroidx/activity/result/i;

    .line 26
    invoke-virtual {p1, p2}, Landroidx/activity/result/i;->b(Ljava/lang/Object;)V

    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 32
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/z;->r(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 35
    return-void
.end method

.method l0(Landroidx/fragment/app/FragmentManager$q;Z)V
    .locals 2
    .param p1    # Landroidx/fragment/app/FragmentManager$q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p2, :cond_2

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    const-string p2, "FragmentManager has been destroyed"

    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    const-string p2, "FragmentManager has not been attached to a host."

    .line 23
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->z()V

    .line 30
    :cond_2
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 32
    monitor-enter v0

    .line 33
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 35
    if-nez v1, :cond_4

    .line 37
    if-eqz p2, :cond_3

    .line 39
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "Activity has been destroyed"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_4
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 53
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->W1()V

    .line 59
    monitor-exit v0

    .line 60
    return-void

    .line 61
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    throw p1
.end method

.method l1(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 9
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/IntentSender;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p8

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->G:Landroidx/activity/result/i;

    .line 5
    if-eqz v0, :cond_4

    .line 7
    const/4 v0, 0x2

    .line 8
    if-eqz v8, :cond_2

    .line 10
    if-nez p4, :cond_0

    .line 12
    new-instance p4, Landroid/content/Intent;

    .line 14
    invoke-direct {p4}, Landroid/content/Intent;-><init>()V

    .line 17
    const-string v1, "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p4, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 23
    :cond_0
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    :cond_1
    const-string v1, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 40
    invoke-virtual {p4, v1, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 43
    :cond_2
    new-instance v1, Landroidx/activity/result/IntentSenderRequest$a;

    .line 45
    invoke-direct {v1, p2}, Landroidx/activity/result/IntentSenderRequest$a;-><init>(Landroid/content/IntentSender;)V

    .line 48
    invoke-virtual {v1, p4}, Landroidx/activity/result/IntentSenderRequest$a;->b(Landroid/content/Intent;)Landroidx/activity/result/IntentSenderRequest$a;

    .line 51
    invoke-virtual {v1, p6, p5}, Landroidx/activity/result/IntentSenderRequest$a;->c(II)Landroidx/activity/result/IntentSenderRequest$a;

    .line 54
    invoke-virtual {v1}, Landroidx/activity/result/IntentSenderRequest$a;->a()Landroidx/activity/result/IntentSenderRequest;

    .line 57
    move-result-object p2

    .line 58
    new-instance p4, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;

    .line 60
    iget-object p5, p1, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 62
    invoke-direct {p4, p5, p3}, Landroidx/fragment/app/FragmentManager$LaunchedFragmentInfo;-><init>(Ljava/lang/String;I)V

    .line 65
    iget-object p3, p0, Landroidx/fragment/app/FragmentManager;->I:Ljava/util/ArrayDeque;

    .line 67
    invoke-virtual {p3, p4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 70
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 73
    move-result p3

    .line 74
    if-eqz p3, :cond_3

    .line 76
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 79
    :cond_3
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->G:Landroidx/activity/result/i;

    .line 81
    invoke-virtual {p1, p2}, Landroidx/activity/result/i;->b(Ljava/lang/Object;)V

    .line 84
    return-void

    .line 85
    :cond_4
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 87
    move-object v1, p1

    .line 88
    move-object v2, p2

    .line 89
    move v3, p3

    .line 90
    move-object v4, p4

    .line 91
    move v5, p5

    .line 92
    move v6, p6

    .line 93
    move/from16 v7, p7

    .line 95
    invoke-virtual/range {v0 .. v8}, Landroidx/fragment/app/z;->s(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    .line 98
    return-void
.end method

.method m1(IZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    const-string p2, "No activity"

    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1

    .line 17
    :cond_1
    :goto_0
    if-nez p2, :cond_2

    .line 19
    iget p2, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 21
    if-ne p1, p2, :cond_2

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iput p1, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 26
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 28
    invoke-virtual {p1}, Landroidx/fragment/app/u0;->u()V

    .line 31
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->f2()V

    .line 34
    iget-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 36
    if-eqz p1, :cond_3

    .line 38
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 40
    if-eqz p1, :cond_3

    .line 42
    iget p2, p0, Landroidx/fragment/app/FragmentManager;->w:I

    .line 44
    const/4 v0, 0x7

    .line 45
    if-ne p2, v0, :cond_3

    .line 47
    invoke-virtual {p1}, Landroidx/fragment/app/z;->t()V

    .line 50
    const/4 p1, 0x0

    .line 51
    iput-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 53
    :cond_3
    :goto_1
    return-void
.end method

.method n0(Z)Z
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->m0(Z)V

    .line 4
    iget-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 6
    const/4 v0, 0x0

    .line 7
    if-nez p1, :cond_3

    .line 9
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 11
    if-eqz p1, :cond_3

    .line 13
    iput-boolean v0, p1, Landroidx/fragment/app/b;->O:Z

    .line 15
    invoke-virtual {p1}, Landroidx/fragment/app/b;->W()V

    .line 18
    const/4 p1, 0x3

    .line 19
    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 27
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 32
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 37
    invoke-virtual {p1, v0, v0}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 40
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->a:Ljava/util/ArrayList;

    .line 42
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 44
    invoke-virtual {p1, v0, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 47
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 49
    iget-object p1, p1, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 54
    move-result v1

    .line 55
    move v2, v0

    .line 56
    :cond_1
    :goto_0
    if-ge v2, v1, :cond_2

    .line 58
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v3

    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 64
    check-cast v3, Landroidx/fragment/app/w0$a;

    .line 66
    iget-object v3, v3, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 68
    if-eqz v3, :cond_1

    .line 70
    iput-boolean v0, v3, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const/4 p1, 0x0

    .line 74
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 76
    :cond_3
    :goto_1
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 78
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 80
    invoke-direct {p0, p1, v1}, Landroidx/fragment/app/FragmentManager;->C0(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 86
    const/4 v0, 0x1

    .line 87
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 89
    :try_start_0
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 91
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 93
    invoke-direct {p0, p1, v1}, Landroidx/fragment/app/FragmentManager;->H1(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception p1

    .line 101
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 104
    throw p1

    .line 105
    :cond_4
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 108
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->g0()V

    .line 111
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 113
    invoke-virtual {p1}, Landroidx/fragment/app/u0;->b()V

    .line 116
    return v0
.end method

.method n1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->K:Z

    .line 9
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->L:Z

    .line 11
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 13
    invoke-virtual {v1, v0}, Landroidx/fragment/app/n0;->o(Z)V

    .line 16
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->p()Ljava/util/List;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object v0

    .line 26
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->noteStateNotSaved()V

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method o(Landroidx/fragment/app/b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method o0(Landroidx/fragment/app/FragmentManager$q;Z)V
    .locals 5
    .param p1    # Landroidx/fragment/app/FragmentManager$q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->M:Z

    .line 9
    if-eqz v0, :cond_1

    .line 11
    :cond_0
    return-void

    .line 12
    :cond_1
    invoke-direct {p0, p2}, Landroidx/fragment/app/FragmentManager;->m0(Z)V

    .line 15
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 17
    const/4 v0, 0x1

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz p2, :cond_5

    .line 21
    iput-boolean v1, p2, Landroidx/fragment/app/b;->O:Z

    .line 23
    invoke-virtual {p2}, Landroidx/fragment/app/b;->W()V

    .line 26
    const/4 p2, 0x3

    .line 27
    invoke-static {p2}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 33
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 35
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    :cond_2
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 43
    invoke-virtual {p2, v1, v1}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 46
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 48
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 50
    iget-object v3, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 52
    invoke-virtual {p2, v2, v3}, Landroidx/fragment/app/b;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 55
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 57
    iget-object p2, p2, Landroidx/fragment/app/w0;->c:Ljava/util/ArrayList;

    .line 59
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 62
    move-result v2

    .line 63
    move v3, v1

    .line 64
    :cond_3
    :goto_0
    if-ge v3, v2, :cond_4

    .line 66
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v4

    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 72
    check-cast v4, Landroidx/fragment/app/w0$a;

    .line 74
    iget-object v4, v4, Landroidx/fragment/app/w0$a;->b:Landroidx/fragment/app/Fragment;

    .line 76
    if-eqz v4, :cond_3

    .line 78
    iput-boolean v1, v4, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 80
    goto :goto_0

    .line 81
    :cond_4
    const/4 p2, 0x0

    .line 82
    iput-object p2, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 84
    move v1, v0

    .line 85
    :cond_5
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 87
    iget-object v2, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 89
    invoke-interface {p1, p2, v2}, Landroidx/fragment/app/FragmentManager$q;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 92
    move-result p1

    .line 93
    if-nez v1, :cond_6

    .line 95
    if-eqz p1, :cond_7

    .line 97
    :cond_6
    iput-boolean v0, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 99
    :try_start_0
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->O:Ljava/util/ArrayList;

    .line 101
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->P:Ljava/util/ArrayList;

    .line 103
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/FragmentManager;->H1(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 109
    :cond_7
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 112
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->g0()V

    .line 115
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 117
    invoke-virtual {p1}, Landroidx/fragment/app/u0;->b()V

    .line 120
    return-void

    .line 121
    :catchall_0
    move-exception p1

    .line 122
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A()V

    .line 125
    throw p1
.end method

.method public final o1(Landroidx/fragment/app/FragmentContainerView;)V
    .locals 7
    .param p1    # Landroidx/fragment/app/FragmentContainerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->l()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    check-cast v3, Landroidx/fragment/app/s0;

    .line 24
    invoke-virtual {v3}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 27
    move-result-object v4

    .line 28
    iget v5, v4, Landroidx/fragment/app/Fragment;->mContainerId:I

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 33
    move-result v6

    .line 34
    if-ne v5, v6, :cond_0

    .line 36
    iget-object v5, v4, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 38
    if-eqz v5, :cond_0

    .line 40
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 43
    move-result-object v5

    .line 44
    if-nez v5, :cond_0

    .line 46
    iput-object p1, v4, Landroidx/fragment/app/Fragment;->mContainer:Landroid/view/ViewGroup;

    .line 48
    invoke-virtual {v3}, Landroidx/fragment/app/s0;->b()V

    .line 51
    invoke-virtual {v3}, Landroidx/fragment/app/s0;->m()V

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method p(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;
    .locals 3
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->mPreviousWho:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1, v0}, Lc2/c;->i(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 8
    :cond_0
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 18
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->G(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/s0;

    .line 21
    move-result-object v0

    .line 22
    iput-object p0, p1, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 24
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 26
    invoke-virtual {v1, v0}, Landroidx/fragment/app/u0;->s(Landroidx/fragment/app/s0;)V

    .line 29
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 31
    if-nez v1, :cond_3

    .line 33
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 35
    invoke-virtual {v1, p1}, Landroidx/fragment/app/u0;->a(Landroidx/fragment/app/Fragment;)V

    .line 38
    const/4 v1, 0x0

    .line 39
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->mRemoving:Z

    .line 41
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 43
    if-nez v2, :cond_2

    .line 45
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->mHiddenChanged:Z

    .line 47
    :cond_2
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 53
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 56
    :cond_3
    return-object v0
.end method

.method public p1()Landroidx/fragment/app/w0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q(Landroidx/fragment/app/o0;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/o0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method q1(Landroidx/fragment/app/s0;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/s0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, v0, Landroidx/fragment/app/Fragment;->mDeferStart:Z

    .line 7
    if-eqz v1, :cond_1

    .line 9
    iget-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->b:Z

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->N:Z

    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->mDeferStart:Z

    .line 20
    invoke-virtual {p1}, Landroidx/fragment/app/s0;->m()V

    .line 23
    :cond_1
    return-void
.end method

.method public r(Landroidx/fragment/app/FragmentManager$p;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager$p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->o:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public r0()Z
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/fragment/app/FragmentManager;->n0(Z)Z

    .line 5
    move-result v0

    .line 6
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->A0()V

    .line 9
    return v0
.end method

.method public r1()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$r;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, p0, v1, v2, v3}, Landroidx/fragment/app/FragmentManager$r;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;II)V

    .line 9
    invoke-virtual {p0, v0, v3}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 12
    return-void
.end method

.method s(Landroidx/fragment/app/Fragment;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/n0;->b(Landroidx/fragment/app/Fragment;)V

    .line 6
    return-void
.end method

.method s0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->f(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public s1(II)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/fragment/app/FragmentManager;->t1(IIZ)V

    .line 5
    return-void
.end method

.method t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method t1(IIZ)V
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    new-instance v0, Landroidx/fragment/app/FragmentManager$r;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1, p1, p2}, Landroidx/fragment/app/FragmentManager$r;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;II)V

    .line 9
    invoke-virtual {p0, v0, p3}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 15
    const-string p3, "Bad id: "

    .line 17
    invoke-static {p3, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p2
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    const-string v1, "FragmentManager{"

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, " in "

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 27
    const-string v2, "}"

    .line 29
    const-string v3, "{"

    .line 31
    if-eqz v1, :cond_0

    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 49
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 52
    move-result v1

    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 66
    if-eqz v1, :cond_1

    .line 68
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 84
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 87
    move-result v1

    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    goto :goto_0

    .line 99
    :cond_1
    const-string v1, "null"

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    :goto_0
    const-string v1, "}}"

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method

.method u(Landroidx/fragment/app/z;Landroidx/fragment/app/w;Landroidx/fragment/app/Fragment;)V
    .locals 3
    .param p1    # Landroidx/fragment/app/z;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/z<",
            "*>;",
            "Landroidx/fragment/app/w;",
            "Landroidx/fragment/app/Fragment;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 3
    if-nez v0, :cond_f

    .line 5
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 7
    iput-object p2, p0, Landroidx/fragment/app/FragmentManager;->y:Landroidx/fragment/app/w;

    .line 9
    iput-object p3, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 11
    if-eqz p3, :cond_0

    .line 13
    new-instance p2, Landroidx/fragment/app/FragmentManager$h;

    .line 15
    invoke-direct {p2, p0, p3}, Landroidx/fragment/app/FragmentManager$h;-><init>(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V

    .line 18
    invoke-virtual {p0, p2}, Landroidx/fragment/app/FragmentManager;->q(Landroidx/fragment/app/o0;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    instance-of p2, p1, Landroidx/fragment/app/o0;

    .line 24
    if-eqz p2, :cond_1

    .line 26
    move-object p2, p1

    .line 27
    check-cast p2, Landroidx/fragment/app/o0;

    .line 29
    invoke-virtual {p0, p2}, Landroidx/fragment/app/FragmentManager;->q(Landroidx/fragment/app/o0;)V

    .line 32
    :cond_1
    :goto_0
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->z:Landroidx/fragment/app/Fragment;

    .line 34
    if-eqz p2, :cond_2

    .line 36
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager;->i2()V

    .line 39
    :cond_2
    instance-of p2, p1, Landroidx/activity/l1;

    .line 41
    if-eqz p2, :cond_4

    .line 43
    move-object p2, p1

    .line 44
    check-cast p2, Landroidx/activity/l1;

    .line 46
    invoke-interface {p2}, Landroidx/activity/l1;->getOnBackPressedDispatcher()Landroidx/activity/j1;

    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->g:Landroidx/activity/j1;

    .line 52
    if-eqz p3, :cond_3

    .line 54
    move-object p2, p3

    .line 55
    :cond_3
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->j:Landroidx/activity/f1;

    .line 57
    invoke-virtual {v0, p2, v1}, Landroidx/activity/j1;->f(Landroidx/lifecycle/o0;Landroidx/activity/f1;)V

    .line 60
    :cond_4
    if-eqz p3, :cond_5

    .line 62
    iget-object p1, p3, Landroidx/fragment/app/Fragment;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 64
    iget-object p1, p1, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 66
    invoke-virtual {p1, p3}, Landroidx/fragment/app/n0;->g(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/n0;

    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    instance-of p2, p1, Landroidx/lifecycle/o2;

    .line 75
    if-eqz p2, :cond_6

    .line 77
    check-cast p1, Landroidx/lifecycle/o2;

    .line 79
    invoke-interface {p1}, Landroidx/lifecycle/o2;->getViewModelStore()Landroidx/lifecycle/n2;

    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Landroidx/fragment/app/n0;->h(Landroidx/lifecycle/n2;)Landroidx/fragment/app/n0;

    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 89
    goto :goto_1

    .line 90
    :cond_6
    new-instance p1, Landroidx/fragment/app/n0;

    .line 92
    const/4 p2, 0x0

    .line 93
    invoke-direct {p1, p2}, Landroidx/fragment/app/n0;-><init>(Z)V

    .line 96
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 98
    :goto_1
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 100
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->i1()Z

    .line 103
    move-result p2

    .line 104
    invoke-virtual {p1, p2}, Landroidx/fragment/app/n0;->o(Z)V

    .line 107
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 109
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->R:Landroidx/fragment/app/n0;

    .line 111
    invoke-virtual {p1, p2}, Landroidx/fragment/app/u0;->B(Landroidx/fragment/app/n0;)V

    .line 114
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 116
    instance-of p2, p1, Landroidx/savedstate/m;

    .line 118
    if-eqz p2, :cond_7

    .line 120
    if-nez p3, :cond_7

    .line 122
    check-cast p1, Landroidx/savedstate/m;

    .line 124
    invoke-interface {p1}, Landroidx/savedstate/m;->getSavedStateRegistry()Landroidx/savedstate/j;

    .line 127
    move-result-object p1

    .line 128
    new-instance p2, Landroidx/fragment/app/i0;

    .line 130
    invoke-direct {p2, p0}, Landroidx/fragment/app/i0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 133
    const-string v0, "android:support:fragments"

    .line 135
    invoke-virtual {p1, v0, p2}, Landroidx/savedstate/j;->d(Ljava/lang/String;Landroidx/savedstate/j$b;)V

    .line 138
    invoke-virtual {p1, v0}, Landroidx/savedstate/j;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_7

    .line 144
    invoke-virtual {p0, p1}, Landroidx/fragment/app/FragmentManager;->O1(Landroid/os/Parcelable;)V

    .line 147
    :cond_7
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 149
    instance-of p2, p1, Landroidx/activity/result/n;

    .line 151
    if-eqz p2, :cond_9

    .line 153
    check-cast p1, Landroidx/activity/result/n;

    .line 155
    invoke-interface {p1}, Landroidx/activity/result/n;->getActivityResultRegistry()Landroidx/activity/result/m;

    .line 158
    move-result-object p1

    .line 159
    if-eqz p3, :cond_8

    .line 161
    new-instance p2, Ljava/lang/StringBuilder;

    .line 163
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    iget-object v0, p3, Landroidx/fragment/app/Fragment;->mWho:Ljava/lang/String;

    .line 168
    const-string v1, ":"

    .line 170
    invoke-static {p2, v0, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 173
    move-result-object p2

    .line 174
    goto :goto_2

    .line 175
    :cond_8
    const-string p2, ""

    .line 177
    :goto_2
    const-string v0, "FragmentManager:"

    .line 179
    invoke-static {v0, p2}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    move-result-object p2

    .line 183
    const-string v0, "StartActivityForResult"

    .line 185
    invoke-static {p2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    move-result-object v0

    .line 189
    new-instance v1, Lb/b$m;

    .line 191
    invoke-direct {v1}, Lb/a;-><init>()V

    .line 194
    new-instance v2, Landroidx/fragment/app/FragmentManager$i;

    .line 196
    invoke-direct {v2, p0}, Landroidx/fragment/app/FragmentManager$i;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 199
    invoke-virtual {p1, v0, v1, v2}, Landroidx/activity/result/m;->o(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;

    .line 202
    move-result-object v0

    .line 203
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->F:Landroidx/activity/result/i;

    .line 205
    const-string v0, "StartIntentSenderForResult"

    .line 207
    invoke-static {p2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 210
    move-result-object v0

    .line 211
    new-instance v1, Landroidx/fragment/app/FragmentManager$m;

    .line 213
    invoke-direct {v1}, Lb/a;-><init>()V

    .line 216
    new-instance v2, Landroidx/fragment/app/FragmentManager$j;

    .line 218
    invoke-direct {v2, p0}, Landroidx/fragment/app/FragmentManager$j;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 221
    invoke-virtual {p1, v0, v1, v2}, Landroidx/activity/result/m;->o(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;

    .line 224
    move-result-object v0

    .line 225
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->G:Landroidx/activity/result/i;

    .line 227
    const-string v0, "RequestPermissions"

    .line 229
    invoke-static {p2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 232
    move-result-object p2

    .line 233
    new-instance v0, Lb/b$k;

    .line 235
    invoke-direct {v0}, Lb/a;-><init>()V

    .line 238
    new-instance v1, Landroidx/fragment/app/FragmentManager$a;

    .line 240
    invoke-direct {v1, p0}, Landroidx/fragment/app/FragmentManager$a;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 243
    invoke-virtual {p1, p2, v0, v1}, Landroidx/activity/result/m;->o(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;

    .line 246
    move-result-object p1

    .line 247
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager;->H:Landroidx/activity/result/i;

    .line 249
    :cond_9
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 251
    instance-of p2, p1, Landroidx/core/content/d0;

    .line 253
    if-eqz p2, :cond_a

    .line 255
    check-cast p1, Landroidx/core/content/d0;

    .line 257
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->r:Landroidx/core/util/e;

    .line 259
    invoke-interface {p1, p2}, Landroidx/core/content/d0;->addOnConfigurationChangedListener(Landroidx/core/util/e;)V

    .line 262
    :cond_a
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 264
    instance-of p2, p1, Landroidx/core/content/e0;

    .line 266
    if-eqz p2, :cond_b

    .line 268
    check-cast p1, Landroidx/core/content/e0;

    .line 270
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->s:Landroidx/core/util/e;

    .line 272
    invoke-interface {p1, p2}, Landroidx/core/content/e0;->addOnTrimMemoryListener(Landroidx/core/util/e;)V

    .line 275
    :cond_b
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 277
    instance-of p2, p1, Landroidx/core/app/e0;

    .line 279
    if-eqz p2, :cond_c

    .line 281
    check-cast p1, Landroidx/core/app/e0;

    .line 283
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->t:Landroidx/core/util/e;

    .line 285
    invoke-interface {p1, p2}, Landroidx/core/app/e0;->addOnMultiWindowModeChangedListener(Landroidx/core/util/e;)V

    .line 288
    :cond_c
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 290
    instance-of p2, p1, Landroidx/core/app/g0;

    .line 292
    if-eqz p2, :cond_d

    .line 294
    check-cast p1, Landroidx/core/app/g0;

    .line 296
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->u:Landroidx/core/util/e;

    .line 298
    invoke-interface {p1, p2}, Landroidx/core/app/g0;->addOnPictureInPictureModeChangedListener(Landroidx/core/util/e;)V

    .line 301
    :cond_d
    iget-object p1, p0, Landroidx/fragment/app/FragmentManager;->x:Landroidx/fragment/app/z;

    .line 303
    instance-of p2, p1, Landroidx/core/view/n0;

    .line 305
    if-eqz p2, :cond_e

    .line 307
    if-nez p3, :cond_e

    .line 309
    check-cast p1, Landroidx/core/view/n0;

    .line 311
    iget-object p2, p0, Landroidx/fragment/app/FragmentManager;->v:Landroidx/core/view/t0;

    .line 313
    invoke-interface {p1, p2}, Landroidx/core/view/n0;->addMenuProvider(Landroidx/core/view/t0;)V

    .line 316
    :cond_e
    return-void

    .line 317
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 319
    const-string p2, "Already attached"

    .line 321
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 324
    throw p1
.end method

.method public u1(Ljava/lang/String;I)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/FragmentManager$r;

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, p0, p1, v1, p2}, Landroidx/fragment/app/FragmentManager$r;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;II)V

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/FragmentManager;->l0(Landroidx/fragment/app/FragmentManager$q;Z)V

    .line 11
    return-void
.end method

.method v(Landroidx/fragment/app/Fragment;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    :cond_0
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 13
    if-eqz v1, :cond_2

    .line 15
    const/4 v1, 0x0

    .line 16
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->mDetached:Z

    .line 18
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->mAdded:Z

    .line 20
    if-nez v1, :cond_2

    .line 22
    iget-object v1, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 24
    invoke-virtual {v1, p1}, Landroidx/fragment/app/u0;->a(Landroidx/fragment/app/Fragment;)V

    .line 27
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 36
    :cond_1
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 42
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, p0, Landroidx/fragment/app/FragmentManager;->J:Z

    .line 45
    :cond_2
    return-void
.end method

.method public v0(I)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->g(I)Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public v1()Z
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v0, v1}, Landroidx/fragment/app/FragmentManager;->y1(Ljava/lang/String;II)Z

    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public w()Landroidx/fragment/app/w0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/fragment/app/b;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 6
    return-object v0
.end method

.method public w0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->h(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public w1(II)Z
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0, p1, p2}, Landroidx/fragment/app/FragmentManager;->y1(Ljava/lang/String;II)Z

    .line 7
    move-result p1

    .line 8
    return p1

    .line 9
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 11
    const-string v0, "Bad id: "

    .line 13
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p2
.end method

.method x()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 10
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, Landroidx/fragment/app/b;->O:Z

    .line 20
    invoke-virtual {v0}, Landroidx/fragment/app/b;->W()V

    .line 23
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 25
    new-instance v2, Landroidx/fragment/app/j0;

    .line 27
    invoke-direct {v2, p0}, Landroidx/fragment/app/j0;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-virtual {v0, v3, v2}, Landroidx/fragment/app/w0;->H(ZLjava/lang/Runnable;)Landroidx/fragment/app/w0;

    .line 34
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 36
    invoke-virtual {v0}, Landroidx/fragment/app/b;->q()I

    .line 39
    iput-boolean v3, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->r0()Z

    .line 44
    iput-boolean v1, p0, Landroidx/fragment/app/FragmentManager;->i:Z

    .line 46
    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, Landroidx/fragment/app/FragmentManager;->h:Landroidx/fragment/app/b;

    .line 49
    :cond_1
    return-void
.end method

.method x0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/fragment/app/u0;->i(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public x1(Ljava/lang/String;I)Z
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, p1, v0, p2}, Landroidx/fragment/app/FragmentManager;->y1(Ljava/lang/String;II)Z

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method y()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager;->c:Landroidx/fragment/app/u0;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/u0;->m()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    move v4, v3

    .line 16
    :cond_0
    if-ge v4, v1, :cond_2

    .line 18
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v5

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    check-cast v5, Landroidx/fragment/app/Fragment;

    .line 26
    if-eqz v5, :cond_1

    .line 28
    invoke-direct {p0, v5}, Landroidx/fragment/app/FragmentManager;->c1(Landroidx/fragment/app/Fragment;)Z

    .line 31
    move-result v3

    .line 32
    :cond_1
    if-eqz v3, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_2
    return v2
.end method

.method z1(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z
    .locals 2
    .param p1    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "II)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p5, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    move p5, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p5, v1

    .line 9
    :goto_0
    invoke-direct {p0, p3, p4, p5}, Landroidx/fragment/app/FragmentManager;->t0(Ljava/lang/String;IZ)I

    .line 12
    move-result p3

    .line 13
    if-gez p3, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    iget-object p4, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result p4

    .line 22
    sub-int/2addr p4, v0

    .line 23
    :goto_1
    if-lt p4, p3, :cond_2

    .line 25
    iget-object p5, p0, Landroidx/fragment/app/FragmentManager;->d:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 30
    move-result-object p5

    .line 31
    check-cast p5, Landroidx/fragment/app/b;

    .line 33
    invoke-virtual {p1, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    sget-object p5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    invoke-virtual {p2, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    add-int/lit8 p4, p4, -0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    return v0
.end method
