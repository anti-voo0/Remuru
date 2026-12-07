.class public abstract Landroidx/activity/result/m;
.super Ljava/lang/Object;
.source "ActivityResultRegistry.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/result/m$a;,
        Landroidx/activity/result/m$b;,
        Landroidx/activity/result/m$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,422:1\n127#2,2:423\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n*L\n380#1:423,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010%\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0008\u0008&\u0018\u0000 \u000e2\u00020\u0001:\u00037=:B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r\"\u0004\u0008\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JI\u0010\u001e\u001a\u00020\r\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u001b\u001a\u00028\u00002\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\'\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJQ\u0010%\u001a\u0008\u0012\u0004\u0012\u00028\u00000$\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00028\u00010\"\u00a2\u0006\u0004\u0008%\u0010&JI\u0010\'\u001a\u0008\u0012\u0004\u0012\u00028\u00000$\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00028\u00010\"\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008)\u0010\u0011J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020\r2\u0008\u0010.\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u0008/\u0010-J)\u00101\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0007\u00a2\u0006\u0004\u00081\u00102J%\u00104\u001a\u000200\"\u0004\u0008\u0000\u0010\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u00103\u001a\u00028\u0000H\u0007\u00a2\u0006\u0004\u00084\u00105R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u00108R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020<068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u00108R\u001a\u0010B\u001a\u0008\u0012\u0004\u0012\u00020\u00050?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR$\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000b068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u00108R\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00108R\u0014\u0010F\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u0010E\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/activity/result/m;",
        "",
        "<init>",
        "()V",
        "O",
        "",
        "key",
        "",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "Landroidx/activity/result/m$a;",
        "callbackAndContract",
        "",
        "h",
        "(Ljava/lang/String;ILandroid/content/Intent;Landroidx/activity/result/m$a;)V",
        "q",
        "(Ljava/lang/String;)V",
        "i",
        "()I",
        "rc",
        "e",
        "(ILjava/lang/String;)V",
        "I",
        "requestCode",
        "Lb/a;",
        "contract",
        "input",
        "Landroidx/core/app/g;",
        "options",
        "k",
        "(ILb/a;Ljava/lang/Object;Landroidx/core/app/g;)V",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "Landroidx/activity/result/a;",
        "callback",
        "Landroidx/activity/result/i;",
        "n",
        "(Ljava/lang/String;Landroidx/lifecycle/o0;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;",
        "o",
        "(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;",
        "r",
        "Landroid/os/Bundle;",
        "outState",
        "m",
        "(Landroid/os/Bundle;)V",
        "savedInstanceState",
        "l",
        "",
        "f",
        "(IILandroid/content/Intent;)Z",
        "result",
        "g",
        "(ILjava/lang/Object;)Z",
        "",
        "a",
        "Ljava/util/Map;",
        "rcToKey",
        "b",
        "keyToRc",
        "Landroidx/activity/result/m$c;",
        "c",
        "keyToLifecycleContainers",
        "",
        "d",
        "Ljava/util/List;",
        "launchedKeys",
        "keyToCallback",
        "parsedPendingResults",
        "Landroid/os/Bundle;",
        "pendingResults",
        "activity"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,422:1\n127#2,2:423\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n*L\n380#1:423,2\n*E\n"
    }
.end annotation


# static fields
.field private static final h:Landroidx/activity/result/m$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final j:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final k:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final l:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final m:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final n:I = 0x10000


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/activity/result/m$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final transient e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/activity/result/m$a<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroid/os/Bundle;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS"

    sput-object v0, Landroidx/activity/result/m;->i:Ljava/lang/String;

    const-string v0, "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS"

    sput-object v0, Landroidx/activity/result/m;->j:Ljava/lang/String;

    const-string v0, "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS"

    sput-object v0, Landroidx/activity/result/m;->k:Ljava/lang/String;

    const-string v0, "KEY_COMPONENT_ACTIVITY_PENDING_RESULT"

    sput-object v0, Landroidx/activity/result/m;->l:Ljava/lang/String;

    const-string v0, "ActivityResultRegistry"

    sput-object v0, Landroidx/activity/result/m;->m:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/activity/result/m$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/activity/result/m;->h:Landroidx/activity/result/m$b;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 18
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/activity/result/m;->c:Ljava/util/Map;

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    iput-object v0, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 32
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 34
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 37
    iput-object v0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 39
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 41
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 44
    iput-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 46
    new-instance v0, Landroid/os/Bundle;

    .line 48
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 51
    iput-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 53
    return-void
.end method

.method public static synthetic a()Ljava/lang/Integer;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/activity/result/m;->j()Ljava/lang/Integer;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/activity/result/m;->p(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/activity/result/m;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/activity/result/m;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method private final e(ILjava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object v0, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    return-void
.end method

.method private final h(Ljava/lang/String;ILandroid/content/Intent;Landroidx/activity/result/m$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<O:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "I",
            "Landroid/content/Intent;",
            "Landroidx/activity/result/m$a<",
            "TO;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    invoke-virtual {p4}, Landroidx/activity/result/m$a;->a()Landroidx/activity/result/a;

    .line 6
    move-result-object v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {p4}, Landroidx/activity/result/m$a;->a()Landroidx/activity/result/a;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p4}, Landroidx/activity/result/m$a;->b()Lb/a;

    .line 26
    move-result-object p4

    .line 27
    invoke-virtual {p4, p2, p3}, Lb/a;->c(ILandroid/content/Intent;)Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    invoke-interface {v0, p2}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 34
    iget-object p2, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 36
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 39
    return-void

    .line 40
    :cond_1
    iget-object p4, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 42
    invoke-interface {p4, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    iget-object p4, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 47
    new-instance v0, Landroidx/activity/result/ActivityResult;

    .line 49
    invoke-direct {v0, p2, p3}, Landroidx/activity/result/ActivityResult;-><init>(ILandroid/content/Intent;)V

    .line 52
    invoke-virtual {p4, p1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 55
    return-void
.end method

.method private final i()I
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/activity/result/l;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->u(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object v0

    .line 14
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Number;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 29
    move-result v2

    .line 30
    iget-object v3, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 42
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 45
    move-result v0

    .line 46
    return v0

    .line 47
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 49
    const-string v1, "Sequence contains no element matching the predicate."

    .line 51
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 54
    throw v0
.end method

.method private static final j()Ljava/lang/Integer;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lkotlin/random/Random;->a:Lkotlin/random/Random$Default;

    .line 3
    const/high16 v1, 0x7fff0000

    .line 5
    invoke-virtual {v0, v1}, Lkotlin/random/Random$Default;->m(I)I

    .line 8
    move-result v0

    .line 9
    const/high16 v1, 0x10000

    .line 11
    add-int/2addr v0, v1

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method private static final p(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "<unused var>"

    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p4, "event"

    .line 8
    invoke-static {p5, p4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object p4, Landroidx/lifecycle/d0$a;->ON_START:Landroidx/lifecycle/d0$a;

    .line 13
    if-ne p4, p5, :cond_1

    .line 15
    iget-object p4, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 17
    new-instance p5, Landroidx/activity/result/m$a;

    .line 19
    invoke-direct {p5, p2, p3}, Landroidx/activity/result/m$a;-><init>(Landroidx/activity/result/a;Lb/a;)V

    .line 22
    invoke-interface {p4, p1, p5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    iget-object p4, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 27
    invoke-interface {p4, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 30
    move-result p4

    .line 31
    if-eqz p4, :cond_0

    .line 33
    iget-object p4, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 35
    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object p4

    .line 39
    iget-object p5, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 41
    invoke-interface {p5, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    invoke-interface {p2, p4}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 47
    :cond_0
    iget-object p4, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 49
    const-class p5, Landroidx/activity/result/ActivityResult;

    .line 51
    invoke-static {p4, p1, p5}, Landroidx/core/os/d;->b(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    move-result-object p4

    .line 55
    check-cast p4, Landroidx/activity/result/ActivityResult;

    .line 57
    if-eqz p4, :cond_3

    .line 59
    iget-object p0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 61
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 64
    invoke-virtual {p4}, Landroidx/activity/result/ActivityResult;->b()I

    .line 67
    move-result p0

    .line 68
    invoke-virtual {p4}, Landroidx/activity/result/ActivityResult;->a()Landroid/content/Intent;

    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p3, p0, p1}, Lb/a;->c(ILandroid/content/Intent;)Ljava/lang/Object;

    .line 75
    move-result-object p0

    .line 76
    invoke-interface {p2, p0}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 79
    return-void

    .line 80
    :cond_1
    sget-object p2, Landroidx/lifecycle/d0$a;->ON_STOP:Landroidx/lifecycle/d0$a;

    .line 82
    if-ne p2, p5, :cond_2

    .line 84
    iget-object p0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 86
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    return-void

    .line 90
    :cond_2
    sget-object p2, Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;

    .line 92
    if-ne p2, p5, :cond_3

    .line 94
    invoke-virtual {p0, p1}, Landroidx/activity/result/m;->r(Ljava/lang/String;)V

    .line 97
    :cond_3
    return-void
.end method

.method private final q(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/activity/result/m;->i()I

    .line 15
    move-result v0

    .line 16
    invoke-direct {p0, v0, p1}, Landroidx/activity/result/m;->e(ILjava/lang/String;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final f(IILandroid/content/Intent;)Z
    .locals 1
    .param p3    # Landroid/content/Intent;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 13
    if-nez p1, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/activity/result/m$a;

    .line 25
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/activity/result/m;->h(Ljava/lang/String;ILandroid/content/Intent;Landroidx/activity/result/m$a;)V

    .line 28
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method public final g(ILjava/lang/Object;)Z
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<O:",
            "Ljava/lang/Object;",
            ">(ITO;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 13
    if-nez p1, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/activity/result/m$a;

    .line 25
    if-eqz v0, :cond_1

    .line 27
    invoke-virtual {v0}, Landroidx/activity/result/m$a;->a()Landroidx/activity/result/a;

    .line 30
    move-result-object v1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x0

    .line 33
    :goto_0
    if-nez v1, :cond_2

    .line 35
    iget-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 37
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 40
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 42
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroidx/activity/result/m$a;->a()Landroidx/activity/result/a;

    .line 49
    move-result-object v0

    .line 50
    const-string v1, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>"

    .line 52
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    iget-object v1, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 57
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 63
    invoke-interface {v0, p2}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 66
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 67
    return p1
.end method

.method public abstract k(ILb/a;Ljava/lang/Object;Landroidx/core/app/g;)V
    .param p2    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/core/app/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(I",
            "Lb/a<",
            "TI;TO;>;TI;",
            "Landroidx/core/app/g;",
            ")V"
        }
    .end annotation
.end method

.method public final l(Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    const-string v0, "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS"

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS"

    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_5

    .line 19
    if-nez v0, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const-string v2, "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS"

    .line 24
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_2

    .line 30
    iget-object v3, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 32
    invoke-interface {v3, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    :cond_2
    const-string v2, "KEY_COMPONENT_ACTIVITY_PENDING_RESULT"

    .line 37
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_3

    .line 43
    iget-object v2, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 45
    invoke-virtual {v2, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 48
    :cond_3
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 51
    move-result p1

    .line 52
    const/4 v2, 0x0

    .line 53
    :goto_0
    if-ge v2, p1, :cond_5

    .line 55
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ljava/lang/String;

    .line 61
    iget-object v4, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 63
    invoke-interface {v4, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_4

    .line 69
    iget-object v4, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 71
    invoke-interface {v4, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object v4

    .line 75
    check-cast v4, Ljava/lang/Integer;

    .line 77
    iget-object v5, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 79
    invoke-virtual {v5, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_4

    .line 85
    iget-object v3, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 87
    invoke-static {v3}, Lkotlin/jvm/internal/TypeIntrinsics;->k(Ljava/lang/Object;)Ljava/util/Map;

    .line 90
    move-result-object v3

    .line 91
    invoke-interface {v3, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    :cond_4
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 97
    move-result-object v3

    .line 98
    const-string v4, "get(...)"

    .line 100
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    check-cast v3, Ljava/lang/Number;

    .line 105
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 108
    move-result v3

    .line 109
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v5

    .line 113
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    check-cast v5, Ljava/lang/String;

    .line 118
    invoke-direct {p0, v3, v5}, Landroidx/activity/result/m;->e(ILjava/lang/String;)V

    .line 121
    add-int/lit8 v2, v2, 0x1

    .line 123
    goto :goto_0

    .line 124
    :cond_5
    :goto_1
    return-void
.end method

.method public final m(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "outState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    iget-object v1, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 10
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 17
    const-string v1, "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS"

    .line 19
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    iget-object v1, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 26
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/util/Collection;

    .line 32
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 35
    const-string v1, "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS"

    .line 37
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 40
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    iget-object v1, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 44
    check-cast v1, Ljava/util/Collection;

    .line 46
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 49
    const-string v1, "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS"

    .line 51
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 54
    new-instance v0, Landroid/os/Bundle;

    .line 56
    iget-object v1, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 58
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 61
    const-string v1, "KEY_COMPONENT_ACTIVITY_PENDING_RESULT"

    .line 63
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 66
    return-void
.end method

.method public final n(Ljava/lang/String;Landroidx/lifecycle/o0;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/activity/result/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Landroidx/lifecycle/o0;",
            "Lb/a<",
            "TI;TO;>;",
            "Landroidx/activity/result/a<",
            "TO;>;)",
            "Landroidx/activity/result/i<",
            "TI;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lifecycleOwner"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "contract"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "callback"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 31
    invoke-virtual {v1, v2}, Landroidx/lifecycle/d0$b;->c(Landroidx/lifecycle/d0$b;)Z

    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 37
    invoke-direct {p0, p1}, Landroidx/activity/result/m;->q(Ljava/lang/String;)V

    .line 40
    iget-object p2, p0, Landroidx/activity/result/m;->c:Ljava/util/Map;

    .line 42
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroidx/activity/result/m$c;

    .line 48
    if-nez p2, :cond_0

    .line 50
    new-instance p2, Landroidx/activity/result/m$c;

    .line 52
    invoke-direct {p2, v0}, Landroidx/activity/result/m$c;-><init>(Landroidx/lifecycle/d0;)V

    .line 55
    :cond_0
    new-instance v0, Landroidx/activity/result/k;

    .line 57
    invoke-direct {v0, p0, p1, p4, p3}, Landroidx/activity/result/k;-><init>(Landroidx/activity/result/m;Ljava/lang/String;Landroidx/activity/result/a;Lb/a;)V

    .line 60
    invoke-virtual {p2, v0}, Landroidx/activity/result/m$c;->a(Landroidx/lifecycle/j0;)V

    .line 63
    iget-object p4, p0, Landroidx/activity/result/m;->c:Ljava/util/Map;

    .line 65
    invoke-interface {p4, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    new-instance p2, Landroidx/activity/result/m$d;

    .line 70
    invoke-direct {p2, p0, p1, p3}, Landroidx/activity/result/m$d;-><init>(Landroidx/activity/result/m;Ljava/lang/String;Lb/a;)V

    .line 73
    return-object p2

    .line 74
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 76
    const-string p3, "LifecycleOwner "

    .line 78
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    const-string p2, " is attempting to register while current state is "

    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    const-string p2, ". LifecycleOwners must call register before they are STARTED."

    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    move-result-object p1

    .line 105
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    move-result-object p1

    .line 111
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    throw p2
.end method

.method public final o(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/activity/result/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lb/a<",
            "TI;TO;>;",
            "Landroidx/activity/result/a<",
            "TO;>;)",
            "Landroidx/activity/result/i<",
            "TI;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "contract"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "callback"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0, p1}, Landroidx/activity/result/m;->q(Ljava/lang/String;)V

    .line 19
    iget-object v0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 21
    new-instance v1, Landroidx/activity/result/m$a;

    .line 23
    invoke-direct {v1, p3, p2}, Landroidx/activity/result/m$a;-><init>(Landroidx/activity/result/a;Lb/a;)V

    .line 26
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 31
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 39
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 45
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-interface {p3, v0}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 51
    :cond_0
    iget-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 53
    const-class v1, Landroidx/activity/result/ActivityResult;

    .line 55
    invoke-static {v0, p1, v1}, Landroidx/core/os/d;->b(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroidx/activity/result/ActivityResult;

    .line 61
    if-eqz v0, :cond_1

    .line 63
    iget-object v1, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 65
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 68
    invoke-virtual {v0}, Landroidx/activity/result/ActivityResult;->b()I

    .line 71
    move-result v1

    .line 72
    invoke-virtual {v0}, Landroidx/activity/result/ActivityResult;->a()Landroid/content/Intent;

    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p2, v1, v0}, Lb/a;->c(ILandroid/content/Intent;)Ljava/lang/Object;

    .line 79
    move-result-object v0

    .line 80
    invoke-interface {p3, v0}, Landroidx/activity/result/a;->a(Ljava/lang/Object;)V

    .line 83
    :cond_1
    new-instance p3, Landroidx/activity/result/m$e;

    .line 85
    invoke-direct {p3, p0, p1, p2}, Landroidx/activity/result/m$e;-><init>(Landroidx/activity/result/m;Ljava/lang/String;Lb/a;)V

    .line 88
    return-object p3
.end method

.method public final r(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/activity/result/m;->d:Ljava/util/List;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/activity/result/m;->b:Ljava/util/Map;

    .line 16
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/Integer;

    .line 22
    if-eqz v0, :cond_0

    .line 24
    iget-object v1, p0, Landroidx/activity/result/m;->a:Ljava/util/Map;

    .line 26
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/activity/result/m;->e:Ljava/util/Map;

    .line 31
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 36
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 44
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    iget-object v0, p0, Landroidx/activity/result/m;->f:Ljava/util/Map;

    .line 53
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    :cond_1
    iget-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 58
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 64
    iget-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 66
    const-class v1, Landroidx/activity/result/ActivityResult;

    .line 68
    invoke-static {v0, p1, v1}, Landroidx/core/os/d;->b(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroidx/activity/result/ActivityResult;

    .line 74
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    iget-object v0, p0, Landroidx/activity/result/m;->g:Landroid/os/Bundle;

    .line 79
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 82
    :cond_2
    iget-object v0, p0, Landroidx/activity/result/m;->c:Ljava/util/Map;

    .line 84
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroidx/activity/result/m$c;

    .line 90
    if-eqz v0, :cond_3

    .line 92
    invoke-virtual {v0}, Landroidx/activity/result/m$c;->b()V

    .line 95
    iget-object v0, p0, Landroidx/activity/result/m;->c:Ljava/util/Map;

    .line 97
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    :cond_3
    return-void
.end method
