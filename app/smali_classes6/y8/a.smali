.class public final Ly8/a;
.super Ljava/lang/Object;
.source "AirDroidAccountDao.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0016\n\u0002\u0010\u0008\n\u0002\u0008\"\u0008\u0087\u0008\u0018\u00002\u00020\u0001Bc\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0080\u0001\u0010 \u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000cH\u00c6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\"\u0010\u0013J\u0010\u0010$\u001a\u00020#H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u001a\u0010\'\u001a\u00020\u000c2\u0008\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\'\u0010(R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010)\u001a\u0004\u0008*\u0010\u0013\"\u0004\u0008+\u0010,R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010)\u001a\u0004\u0008-\u0010\u0013\"\u0004\u0008.\u0010,R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010)\u001a\u0004\u0008/\u0010\u0013\"\u0004\u00080\u0010,R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010)\u001a\u0004\u00081\u0010\u0013\"\u0004\u00082\u0010,R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010)\u001a\u0004\u00083\u0010\u0013\"\u0004\u00084\u0010,R\"\u0010\u0008\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010)\u001a\u0004\u00085\u0010\u0013\"\u0004\u00086\u0010,R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010)\u001a\u0004\u00087\u0010\u0013\"\u0004\u00088\u0010,R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u00109\u001a\u0004\u0008:\u0010\u001b\"\u0004\u0008;\u0010<R\"\u0010\r\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010=\u001a\u0004\u0008>\u0010\u001d\"\u0004\u0008?\u0010@R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010)\u001a\u0004\u0008A\u0010\u0013\"\u0004\u0008B\u0010,R\"\u0010\u000f\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010=\u001a\u0004\u0008C\u0010\u001d\"\u0004\u0008D\u0010@\u00a8\u0006E"
    }
    d2 = {
        "Ly8/a;",
        "",
        "",
        "mail",
        "nickname",
        "accountId",
        "deviceId",
        "channelToken",
        "logicKey",
        "dataUrl",
        "Lcom/sand/airdroidkid/common/push/api/PushSubConfig;",
        "pushConfig",
        "",
        "isAccountBound",
        "avatarUrl",
        "hasParentOpenedAfterFirstBind",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)V",
        "a",
        "()Ljava/lang/String;",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
        "()Lcom/sand/airdroidkid/common/push/api/PushSubConfig;",
        "k",
        "()Z",
        "b",
        "c",
        "l",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)Ly8/a;",
        "toString",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "u",
        "G",
        "(Ljava/lang/String;)V",
        "v",
        "H",
        "n",
        "z",
        "r",
        "D",
        "p",
        "B",
        "t",
        "F",
        "q",
        "C",
        "Lcom/sand/airdroidkid/common/push/api/PushSubConfig;",
        "w",
        "I",
        "(Lcom/sand/airdroidkid/common/push/api/PushSubConfig;)V",
        "Z",
        "x",
        "y",
        "(Z)V",
        "o",
        "A",
        "s",
        "E",
        "common_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Z

.field private j:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "nickname"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accountId"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceId"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "channelToken"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logicKey"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataUrl"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pushConfig"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "avatarUrl"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Ly8/a;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Ly8/a;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Ly8/a;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Ly8/a;->e:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Ly8/a;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Ly8/a;->g:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 10
    iput-boolean p9, p0, Ly8/a;->i:Z

    .line 11
    iput-object p10, p0, Ly8/a;->j:Ljava/lang/String;

    .line 12
    iput-boolean p11, p0, Ly8/a;->k:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 13

    .prologue
    move/from16 v0, p12

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move v12, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    goto :goto_1

    :cond_0
    move/from16 v12, p11

    goto :goto_0

    .line 13
    :goto_1
    invoke-direct/range {v1 .. v12}, Ly8/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)V

    return-void
.end method

.method public static synthetic m(Ly8/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;ZILjava/lang/Object;)Ly8/a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p13, p12, 0x1

    .line 3
    if-eqz p13, :cond_0

    .line 5
    iget-object p1, p0, Ly8/a;->a:Ljava/lang/String;

    .line 7
    :cond_0
    and-int/lit8 p13, p12, 0x2

    .line 9
    if-eqz p13, :cond_1

    .line 11
    iget-object p2, p0, Ly8/a;->b:Ljava/lang/String;

    .line 13
    :cond_1
    and-int/lit8 p13, p12, 0x4

    .line 15
    if-eqz p13, :cond_2

    .line 17
    iget-object p3, p0, Ly8/a;->c:Ljava/lang/String;

    .line 19
    :cond_2
    and-int/lit8 p13, p12, 0x8

    .line 21
    if-eqz p13, :cond_3

    .line 23
    iget-object p4, p0, Ly8/a;->d:Ljava/lang/String;

    .line 25
    :cond_3
    and-int/lit8 p13, p12, 0x10

    .line 27
    if-eqz p13, :cond_4

    .line 29
    iget-object p5, p0, Ly8/a;->e:Ljava/lang/String;

    .line 31
    :cond_4
    and-int/lit8 p13, p12, 0x20

    .line 33
    if-eqz p13, :cond_5

    .line 35
    iget-object p6, p0, Ly8/a;->f:Ljava/lang/String;

    .line 37
    :cond_5
    and-int/lit8 p13, p12, 0x40

    .line 39
    if-eqz p13, :cond_6

    .line 41
    iget-object p7, p0, Ly8/a;->g:Ljava/lang/String;

    .line 43
    :cond_6
    and-int/lit16 p13, p12, 0x80

    .line 45
    if-eqz p13, :cond_7

    .line 47
    iget-object p8, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 49
    :cond_7
    and-int/lit16 p13, p12, 0x100

    .line 51
    if-eqz p13, :cond_8

    .line 53
    iget-boolean p9, p0, Ly8/a;->i:Z

    .line 55
    :cond_8
    and-int/lit16 p13, p12, 0x200

    .line 57
    if-eqz p13, :cond_9

    .line 59
    iget-object p10, p0, Ly8/a;->j:Ljava/lang/String;

    .line 61
    :cond_9
    and-int/lit16 p12, p12, 0x400

    .line 63
    if-eqz p12, :cond_a

    .line 65
    iget-boolean p11, p0, Ly8/a;->k:Z

    .line 67
    :cond_a
    move-object p12, p10

    .line 68
    move p13, p11

    .line 69
    move-object p10, p8

    .line 70
    move p11, p9

    .line 71
    move-object p8, p6

    .line 72
    move-object p9, p7

    .line 73
    move-object p6, p4

    .line 74
    move-object p7, p5

    .line 75
    move-object p4, p2

    .line 76
    move-object p5, p3

    .line 77
    move-object p2, p0

    .line 78
    move-object p3, p1

    .line 79
    invoke-virtual/range {p2 .. p13}, Ly8/a;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)Ly8/a;

    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->j:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final B(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->e:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->g:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final D(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->d:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final E(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Ly8/a;->k:Z

    .line 3
    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->f:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final G(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->b:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public final I(Lcom/sand/airdroidkid/common/push/api/PushSubConfig;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 8
    return-void
.end method

.method public final a()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Ly8/a;->k:Z

    .line 3
    return v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ly8/a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Ly8/a;

    .line 13
    iget-object v1, p0, Ly8/a;->a:Ljava/lang/String;

    .line 15
    iget-object v3, p1, Ly8/a;->a:Ljava/lang/String;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Ly8/a;->b:Ljava/lang/String;

    .line 26
    iget-object v3, p1, Ly8/a;->b:Ljava/lang/String;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Ly8/a;->c:Ljava/lang/String;

    .line 37
    iget-object v3, p1, Ly8/a;->c:Ljava/lang/String;

    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Ly8/a;->d:Ljava/lang/String;

    .line 48
    iget-object v3, p1, Ly8/a;->d:Ljava/lang/String;

    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Ly8/a;->e:Ljava/lang/String;

    .line 59
    iget-object v3, p1, Ly8/a;->e:Ljava/lang/String;

    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, Ly8/a;->f:Ljava/lang/String;

    .line 70
    iget-object v3, p1, Ly8/a;->f:Ljava/lang/String;

    .line 72
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, Ly8/a;->g:Ljava/lang/String;

    .line 81
    iget-object v3, p1, Ly8/a;->g:Ljava/lang/String;

    .line 83
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 89
    return v2

    .line 90
    :cond_8
    iget-object v1, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 92
    iget-object v3, p1, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 94
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 100
    return v2

    .line 101
    :cond_9
    iget-boolean v1, p0, Ly8/a;->i:Z

    .line 103
    iget-boolean v3, p1, Ly8/a;->i:Z

    .line 105
    if-eq v1, v3, :cond_a

    .line 107
    return v2

    .line 108
    :cond_a
    iget-object v1, p0, Ly8/a;->j:Ljava/lang/String;

    .line 110
    iget-object v3, p1, Ly8/a;->j:Ljava/lang/String;

    .line 112
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_b

    .line 118
    return v2

    .line 119
    :cond_b
    iget-boolean v1, p0, Ly8/a;->k:Z

    .line 121
    iget-boolean p1, p1, Ly8/a;->k:Z

    .line 123
    if-eq v1, p1, :cond_c

    .line 125
    return v2

    .line 126
    :cond_c
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 10
    move-result v0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 13
    mul-int/2addr v0, v1

    .line 14
    iget-object v2, p0, Ly8/a;->b:Ljava/lang/String;

    .line 16
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 19
    move-result v0

    .line 20
    iget-object v2, p0, Ly8/a;->c:Ljava/lang/String;

    .line 22
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 25
    move-result v0

    .line 26
    iget-object v2, p0, Ly8/a;->d:Ljava/lang/String;

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 31
    move-result v0

    .line 32
    iget-object v2, p0, Ly8/a;->e:Ljava/lang/String;

    .line 34
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 37
    move-result v0

    .line 38
    iget-object v2, p0, Ly8/a;->f:Ljava/lang/String;

    .line 40
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 43
    move-result v0

    .line 44
    iget-object v2, p0, Ly8/a;->g:Ljava/lang/String;

    .line 46
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 49
    move-result v0

    .line 50
    iget-object v2, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 55
    move-result v2

    .line 56
    add-int/2addr v2, v0

    .line 57
    mul-int/2addr v2, v1

    .line 58
    iget-boolean v0, p0, Ly8/a;->i:Z

    .line 60
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 63
    move-result v0

    .line 64
    iget-object v2, p0, Ly8/a;->j:Ljava/lang/String;

    .line 66
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 69
    move-result v0

    .line 70
    iget-boolean v1, p0, Ly8/a;->k:Z

    .line 72
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 75
    move-result v1

    .line 76
    add-int/2addr v1, v0

    .line 77
    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Ly8/a;->i:Z

    .line 3
    return v0
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)Ly8/a;
    .locals 13
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "nickname"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "accountId"

    .line 8
    move-object/from16 v4, p3

    .line 10
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "deviceId"

    .line 15
    move-object/from16 v5, p4

    .line 17
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "channelToken"

    .line 22
    move-object/from16 v6, p5

    .line 24
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    const-string v0, "logicKey"

    .line 29
    move-object/from16 v7, p6

    .line 31
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    const-string v0, "dataUrl"

    .line 36
    move-object/from16 v8, p7

    .line 38
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    const-string v0, "pushConfig"

    .line 43
    move-object/from16 v9, p8

    .line 45
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    const-string v0, "avatarUrl"

    .line 50
    move-object/from16 v11, p10

    .line 52
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    new-instance v1, Ly8/a;

    .line 57
    move-object v2, p1

    .line 58
    move-object v3, p2

    .line 59
    move/from16 v10, p9

    .line 61
    move/from16 v12, p11

    .line 63
    invoke-direct/range {v1 .. v12}, Ly8/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)V

    .line 66
    return-object v1
.end method

.method public final n()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final q()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Ly8/a;->k:Z

    .line 3
    return v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 14
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Ly8/a;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Ly8/a;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Ly8/a;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Ly8/a;->e:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Ly8/a;->f:Ljava/lang/String;

    .line 13
    iget-object v6, p0, Ly8/a;->g:Ljava/lang/String;

    .line 15
    iget-object v7, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 17
    iget-boolean v8, p0, Ly8/a;->i:Z

    .line 19
    iget-object v9, p0, Ly8/a;->j:Ljava/lang/String;

    .line 21
    iget-boolean v10, p0, Ly8/a;->k:Z

    .line 23
    const-string v11, "AirDroidAccountDao(mail="

    .line 25
    const-string v12, ", nickname="

    .line 27
    const-string v13, ", accountId="

    .line 29
    invoke-static {v11, v0, v12, v1, v13}, Landroidx/constraintlayout/core/parser/b;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    move-result-object v0

    .line 33
    const-string v1, ", deviceId="

    .line 35
    const-string v11, ", channelToken="

    .line 37
    invoke-static {v0, v2, v1, v3, v11}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    const-string v1, ", logicKey="

    .line 42
    const-string v2, ", dataUrl="

    .line 44
    invoke-static {v0, v4, v1, v5, v2}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    const-string v1, ", pushConfig="

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    const-string v1, ", isAccountBound="

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 66
    const-string v1, ", avatarUrl="

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    const-string v1, ", hasParentOpenedAfterFirstBind="

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    const-string v1, ")"

    .line 81
    invoke-static {v0, v10, v1}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 84
    move-result-object v0

    .line 85
    return-object v0
.end method

.method public final u()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final w()Lcom/sand/airdroidkid/common/push/api/PushSubConfig;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ly8/a;->h:Lcom/sand/airdroidkid/common/push/api/PushSubConfig;

    .line 3
    return-object v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Ly8/a;->i:Z

    .line 3
    return v0
.end method

.method public final y(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Ly8/a;->i:Z

    .line 3
    return-void
.end method

.method public final z(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Ly8/a;->c:Ljava/lang/String;

    .line 8
    return-void
.end method
