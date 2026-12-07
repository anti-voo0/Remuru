.class public final La9/i;
.super Ljava/lang/Object;
.source "VoipMessage.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/room/w;
    tableName = "voip_messages"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La9/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0010\u000b\n\u0002\u0008\u0015\u0008\u0087\u0008\u0018\u00002\u00020\u0001:\u0001\u001eB\u00c7\u0001\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\"J\u0012\u0010\'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010\"J\u0010\u0010(\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010\"J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010\"J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010\"J\u0010\u0010-\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u0008-\u0010)J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008/\u0010\"J\u0010\u00100\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u00080\u0010\u001fJ\u0010\u00101\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u00081\u0010\"J\u00d0\u0001\u00102\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000c2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\u00082\u00103J\u0010\u00104\u001a\u00020\u0005H\u00d6\u0001\u00a2\u0006\u0004\u00084\u0010\"J\u0010\u00105\u001a\u00020\u000cH\u00d6\u0001\u00a2\u0006\u0004\u00085\u0010)J\u001a\u00108\u001a\u0002072\u0008\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00088\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010:\u001a\u0004\u0008;\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010:\u001a\u0004\u0008<\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010=\u001a\u0004\u0008>\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010=\u001a\u0004\u0008?\u0010\"R\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010=\u001a\u0004\u0008@\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010=\u001a\u0004\u0008A\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010=\u001a\u0004\u0008:\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u00080\u0010=\u001a\u0004\u0008B\u0010\"R\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010C\u001a\u0004\u0008C\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010=\u001a\u0004\u0008D\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010=\u001a\u0004\u0008E\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010=\u001a\u0004\u0008F\u0010\"R\u0017\u0010\u0011\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010C\u001a\u0004\u0008G\u0010)R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010=\u001a\u0004\u0008H\u0010\"R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010=\u001a\u0004\u0008I\u0010\"R\u0017\u0010\u0014\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010:\u001a\u0004\u0008J\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010=\u001a\u0004\u0008K\u0010\"\u00a8\u0006L"
    }
    d2 = {
        "La9/i;",
        "",
        "",
        "id",
        "messageId",
        "",
        "payloadId",
        "dataWss",
        "dataRoomId",
        "dataToken",
        "senderUserId",
        "senderDeviceId",
        "",
        "senderDeviceType",
        "senderDataRole",
        "receiverUserId",
        "receiverDeviceId",
        "receiverDeviceType",
        "receiverDataRole",
        "status",
        "duration",
        "prefersSignalingType",
        "<init>",
        "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V",
        "Lcom/sand/airdroidkid/common/im/l2;",
        "L",
        "()Lcom/sand/airdroidkid/common/im/l2;",
        "im",
        "t",
        "(Lcom/sand/airdroidkid/common/im/l2;)La9/i;",
        "a",
        "()J",
        "j",
        "k",
        "()Ljava/lang/String;",
        "l",
        "m",
        "n",
        "o",
        "p",
        "q",
        "()I",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
        "r",
        "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)La9/i;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "y",
        "z",
        "Ljava/lang/String;",
        "A",
        "w",
        "u",
        "v",
        "H",
        "I",
        "G",
        "F",
        "D",
        "E",
        "C",
        "K",
        "x",
        "B",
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
.field public static final r:I


# instance fields
.field private final a:J
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation
.end field

.field private final b:J

.field private final c:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:I

.field private final j:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:I

.field private final n:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final o:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p:J

.field private final q:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 23

    .prologue
    const v21, 0x1ffff

    const/16 v22, 0x0

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {v0 .. v22}, La9/i;-><init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 2
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    move-object/from16 v0, p20

    const-string v1, "prefersSignalingType"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, La9/i;->a:J

    .line 4
    iput-wide p3, p0, La9/i;->b:J

    .line 5
    iput-object p5, p0, La9/i;->c:Ljava/lang/String;

    .line 6
    iput-object p6, p0, La9/i;->d:Ljava/lang/String;

    .line 7
    iput-object p7, p0, La9/i;->e:Ljava/lang/String;

    .line 8
    iput-object p8, p0, La9/i;->f:Ljava/lang/String;

    .line 9
    iput-object p9, p0, La9/i;->g:Ljava/lang/String;

    .line 10
    iput-object p10, p0, La9/i;->h:Ljava/lang/String;

    .line 11
    iput p11, p0, La9/i;->i:I

    .line 12
    iput-object p12, p0, La9/i;->j:Ljava/lang/String;

    .line 13
    iput-object p13, p0, La9/i;->k:Ljava/lang/String;

    move-object/from16 p1, p14

    .line 14
    iput-object p1, p0, La9/i;->l:Ljava/lang/String;

    move/from16 p1, p15

    .line 15
    iput p1, p0, La9/i;->m:I

    move-object/from16 p1, p16

    .line 16
    iput-object p1, p0, La9/i;->n:Ljava/lang/String;

    move-object/from16 p1, p17

    .line 17
    iput-object p1, p0, La9/i;->o:Ljava/lang/String;

    move-wide/from16 p1, p18

    .line 18
    iput-wide p1, p0, La9/i;->p:J

    .line 19
    iput-object v0, p0, La9/i;->q:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 19

    .prologue
    move/from16 v0, p21

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const-wide/16 v4, 0x0

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    const-wide/16 v6, 0x0

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p3

    :goto_1
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v1, p5

    :goto_2
    and-int/lit8 v9, v0, 0x8

    if-eqz v9, :cond_3

    const/4 v9, 0x0

    goto :goto_3

    :cond_3
    move-object/from16 v9, p6

    :goto_3
    and-int/lit8 v10, v0, 0x10

    if-eqz v10, :cond_4

    const/4 v10, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v10, p7

    :goto_4
    and-int/lit8 v11, v0, 0x20

    if-eqz v11, :cond_5

    const/4 v11, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v11, p8

    :goto_5
    and-int/lit8 v12, v0, 0x40

    if-eqz v12, :cond_6

    const/4 v12, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v12, p9

    :goto_6
    and-int/lit16 v13, v0, 0x80

    if-eqz v13, :cond_7

    const/4 v13, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v13, p10

    :goto_7
    and-int/lit16 v14, v0, 0x100

    if-eqz v14, :cond_8

    const/4 v14, 0x0

    goto :goto_8

    :cond_8
    move/from16 v14, p11

    :goto_8
    and-int/lit16 v2, v0, 0x200

    if-eqz v2, :cond_9

    const/4 v2, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v2, p12

    :goto_9
    and-int/lit16 v3, v0, 0x400

    if-eqz v3, :cond_a

    const/4 v3, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v3, p13

    :goto_a
    and-int/lit16 v8, v0, 0x800

    if-eqz v8, :cond_b

    const/4 v8, 0x0

    goto :goto_b

    :cond_b
    move-object/from16 v8, p14

    :goto_b
    and-int/lit16 v15, v0, 0x1000

    if-eqz v15, :cond_c

    const/4 v15, 0x0

    goto :goto_c

    :cond_c
    move/from16 v15, p15

    :goto_c
    move-object/from16 p2, v1

    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_d

    const/4 v1, 0x0

    goto :goto_d

    :cond_d
    move-object/from16 v1, p16

    :goto_d
    move-object/from16 p3, v1

    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_e

    const/4 v1, 0x0

    goto :goto_e

    :cond_e
    move-object/from16 v1, p17

    :goto_e
    const v18, 0x8000

    and-int v18, v0, v18

    if-eqz v18, :cond_f

    const-wide/16 v16, 0x0

    goto :goto_f

    :cond_f
    move-wide/from16 v16, p18

    :goto_f
    const/high16 v18, 0x10000

    and-int v0, v0, v18

    if-eqz v0, :cond_10

    .line 20
    const-string v0, "mqtt"

    move-object/from16 p21, v0

    :goto_10
    move-object/from16 p1, p0

    move-object/from16 p6, p2

    move-object/from16 p17, p3

    move-object/from16 p18, v1

    move-object/from16 p13, v2

    move-object/from16 p14, v3

    move-wide/from16 p2, v4

    move-wide/from16 p4, v6

    move-object/from16 p15, v8

    move-object/from16 p7, v9

    move-object/from16 p8, v10

    move-object/from16 p9, v11

    move-object/from16 p10, v12

    move-object/from16 p11, v13

    move/from16 p12, v14

    move/from16 p16, v15

    move-wide/from16 p19, v16

    goto :goto_11

    :cond_10
    move-object/from16 p21, p20

    goto :goto_10

    .line 21
    :goto_11
    invoke-direct/range {p1 .. p21}, La9/i;-><init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    return-void
.end method

.method public static synthetic s(La9/i;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/lang/Object;)La9/i;
    .locals 19

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p21

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    .line 1
    iget-wide v2, v0, La9/i;->a:J

    goto :goto_0

    :cond_0
    move-wide/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    iget-wide v4, v0, La9/i;->b:J

    goto :goto_1

    :cond_1
    move-wide/from16 v4, p3

    :goto_1
    and-int/lit8 v6, v1, 0x4

    if-eqz v6, :cond_2

    iget-object v6, v0, La9/i;->c:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v6, p5

    :goto_2
    and-int/lit8 v7, v1, 0x8

    if-eqz v7, :cond_3

    iget-object v7, v0, La9/i;->d:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v7, p6

    :goto_3
    and-int/lit8 v8, v1, 0x10

    if-eqz v8, :cond_4

    iget-object v8, v0, La9/i;->e:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v8, p7

    :goto_4
    and-int/lit8 v9, v1, 0x20

    if-eqz v9, :cond_5

    iget-object v9, v0, La9/i;->f:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v9, p8

    :goto_5
    and-int/lit8 v10, v1, 0x40

    if-eqz v10, :cond_6

    iget-object v10, v0, La9/i;->g:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v10, p9

    :goto_6
    and-int/lit16 v11, v1, 0x80

    if-eqz v11, :cond_7

    iget-object v11, v0, La9/i;->h:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v11, p10

    :goto_7
    and-int/lit16 v12, v1, 0x100

    if-eqz v12, :cond_8

    iget v12, v0, La9/i;->i:I

    goto :goto_8

    :cond_8
    move/from16 v12, p11

    :goto_8
    and-int/lit16 v13, v1, 0x200

    if-eqz v13, :cond_9

    iget-object v13, v0, La9/i;->j:Ljava/lang/String;

    goto :goto_9

    :cond_9
    move-object/from16 v13, p12

    :goto_9
    and-int/lit16 v14, v1, 0x400

    if-eqz v14, :cond_a

    iget-object v14, v0, La9/i;->k:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v14, p13

    :goto_a
    and-int/lit16 v15, v1, 0x800

    if-eqz v15, :cond_b

    iget-object v15, v0, La9/i;->l:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v15, p14

    :goto_b
    move-wide/from16 v16, v2

    and-int/lit16 v2, v1, 0x1000

    if-eqz v2, :cond_c

    iget v2, v0, La9/i;->m:I

    goto :goto_c

    :cond_c
    move/from16 v2, p15

    :goto_c
    and-int/lit16 v3, v1, 0x2000

    if-eqz v3, :cond_d

    iget-object v3, v0, La9/i;->n:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 v3, p16

    :goto_d
    move/from16 p1, v2

    and-int/lit16 v2, v1, 0x4000

    if-eqz v2, :cond_e

    iget-object v2, v0, La9/i;->o:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 v2, p17

    :goto_e
    const v18, 0x8000

    and-int v18, v1, v18

    move-object/from16 p2, v2

    if-eqz v18, :cond_f

    iget-wide v1, v0, La9/i;->p:J

    goto :goto_f

    :cond_f
    move-wide/from16 v1, p18

    :goto_f
    const/high16 v18, 0x10000

    and-int v18, p21, v18

    if-eqz v18, :cond_10

    move-wide/from16 p3, v1

    iget-object v1, v0, La9/i;->q:Ljava/lang/String;

    move-wide/from16 p19, p3

    move-object/from16 p21, v1

    :goto_10
    move/from16 p16, p1

    move-object/from16 p18, p2

    move-object/from16 p1, v0

    move-object/from16 p17, v3

    move-wide/from16 p4, v4

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-wide/from16 p2, v16

    goto :goto_11

    :cond_10
    move-object/from16 p21, p20

    move-wide/from16 p19, v1

    goto :goto_10

    :goto_11
    invoke-virtual/range {p1 .. p21}, La9/i;->r(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)La9/i;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final B()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->q:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final C()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->l:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final E()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, La9/i;->m:I

    .line 3
    return v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->k:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final G()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final H()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final I()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, La9/i;->i:I

    .line 3
    return v0
.end method

.method public final J()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final K()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final L()Lcom/sand/airdroidkid/common/im/l2;
    .locals 20
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, La9/i;->c:Ljava/lang/String;

    .line 5
    const-string v2, ""

    .line 7
    if-nez v1, :cond_0

    .line 9
    move-object v4, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v4, v1

    .line 12
    :goto_0
    iget-object v1, v0, La9/i;->d:Ljava/lang/String;

    .line 14
    if-nez v1, :cond_1

    .line 16
    move-object v5, v2

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-object v5, v1

    .line 19
    :goto_1
    iget-object v1, v0, La9/i;->e:Ljava/lang/String;

    .line 21
    if-nez v1, :cond_2

    .line 23
    move-object v6, v2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move-object v6, v1

    .line 26
    :goto_2
    iget-object v1, v0, La9/i;->f:Ljava/lang/String;

    .line 28
    if-nez v1, :cond_3

    .line 30
    move-object v7, v2

    .line 31
    goto :goto_3

    .line 32
    :cond_3
    move-object v7, v1

    .line 33
    :goto_3
    iget-object v1, v0, La9/i;->h:Ljava/lang/String;

    .line 35
    if-nez v1, :cond_4

    .line 37
    move-object v9, v2

    .line 38
    goto :goto_4

    .line 39
    :cond_4
    move-object v9, v1

    .line 40
    :goto_4
    iget v10, v0, La9/i;->i:I

    .line 42
    iget-object v1, v0, La9/i;->j:Ljava/lang/String;

    .line 44
    if-nez v1, :cond_5

    .line 46
    move-object v11, v2

    .line 47
    goto :goto_5

    .line 48
    :cond_5
    move-object v11, v1

    .line 49
    :goto_5
    iget-object v1, v0, La9/i;->l:Ljava/lang/String;

    .line 51
    if-nez v1, :cond_6

    .line 53
    move-object v13, v2

    .line 54
    goto :goto_6

    .line 55
    :cond_6
    move-object v13, v1

    .line 56
    :goto_6
    iget v14, v0, La9/i;->m:I

    .line 58
    iget-object v1, v0, La9/i;->n:Ljava/lang/String;

    .line 60
    if-nez v1, :cond_7

    .line 62
    move-object v15, v2

    .line 63
    goto :goto_7

    .line 64
    :cond_7
    move-object v15, v1

    .line 65
    :goto_7
    iget-object v1, v0, La9/i;->o:Ljava/lang/String;

    .line 67
    if-nez v1, :cond_8

    .line 69
    move-object v3, v2

    .line 70
    move-object/from16 v16, v3

    .line 72
    goto :goto_8

    .line 73
    :cond_8
    move-object/from16 v16, v1

    .line 75
    move-object v3, v2

    .line 76
    :goto_8
    iget-wide v1, v0, La9/i;->p:J

    .line 78
    iget-object v8, v0, La9/i;->q:Ljava/lang/String;

    .line 80
    iget-object v12, v0, La9/i;->g:Ljava/lang/String;

    .line 82
    if-nez v12, :cond_9

    .line 84
    move-object v12, v3

    .line 85
    :cond_9
    move-wide/from16 v17, v1

    .line 87
    iget-object v1, v0, La9/i;->k:Ljava/lang/String;

    .line 89
    if-nez v1, :cond_a

    .line 91
    move-object v2, v3

    .line 92
    goto :goto_9

    .line 93
    :cond_a
    move-object v2, v1

    .line 94
    :goto_9
    new-instance v3, Lcom/sand/airdroidkid/common/im/l2;

    .line 96
    move-object/from16 v19, v8

    .line 98
    move-object v8, v12

    .line 99
    move-object v12, v2

    .line 100
    invoke-direct/range {v3 .. v19}, Lcom/sand/airdroidkid/common/im/l2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    .line 103
    return-object v3
.end method

.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->k:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->l:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, La9/i;->m:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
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
    instance-of v1, p1, La9/i;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, La9/i;

    .line 13
    iget-wide v3, p0, La9/i;->a:J

    .line 15
    iget-wide v5, p1, La9/i;->a:J

    .line 17
    cmp-long v1, v3, v5

    .line 19
    if-eqz v1, :cond_2

    .line 21
    return v2

    .line 22
    :cond_2
    iget-wide v3, p0, La9/i;->b:J

    .line 24
    iget-wide v5, p1, La9/i;->b:J

    .line 26
    cmp-long v1, v3, v5

    .line 28
    if-eqz v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, La9/i;->c:Ljava/lang/String;

    .line 33
    iget-object v3, p1, La9/i;->c:Ljava/lang/String;

    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, La9/i;->d:Ljava/lang/String;

    .line 44
    iget-object v3, p1, La9/i;->d:Ljava/lang/String;

    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, La9/i;->e:Ljava/lang/String;

    .line 55
    iget-object v3, p1, La9/i;->e:Ljava/lang/String;

    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    iget-object v1, p0, La9/i;->f:Ljava/lang/String;

    .line 66
    iget-object v3, p1, La9/i;->f:Ljava/lang/String;

    .line 68
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    iget-object v1, p0, La9/i;->g:Ljava/lang/String;

    .line 77
    iget-object v3, p1, La9/i;->g:Ljava/lang/String;

    .line 79
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_8

    .line 85
    return v2

    .line 86
    :cond_8
    iget-object v1, p0, La9/i;->h:Ljava/lang/String;

    .line 88
    iget-object v3, p1, La9/i;->h:Ljava/lang/String;

    .line 90
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 96
    return v2

    .line 97
    :cond_9
    iget v1, p0, La9/i;->i:I

    .line 99
    iget v3, p1, La9/i;->i:I

    .line 101
    if-eq v1, v3, :cond_a

    .line 103
    return v2

    .line 104
    :cond_a
    iget-object v1, p0, La9/i;->j:Ljava/lang/String;

    .line 106
    iget-object v3, p1, La9/i;->j:Ljava/lang/String;

    .line 108
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_b

    .line 114
    return v2

    .line 115
    :cond_b
    iget-object v1, p0, La9/i;->k:Ljava/lang/String;

    .line 117
    iget-object v3, p1, La9/i;->k:Ljava/lang/String;

    .line 119
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    move-result v1

    .line 123
    if-nez v1, :cond_c

    .line 125
    return v2

    .line 126
    :cond_c
    iget-object v1, p0, La9/i;->l:Ljava/lang/String;

    .line 128
    iget-object v3, p1, La9/i;->l:Ljava/lang/String;

    .line 130
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    move-result v1

    .line 134
    if-nez v1, :cond_d

    .line 136
    return v2

    .line 137
    :cond_d
    iget v1, p0, La9/i;->m:I

    .line 139
    iget v3, p1, La9/i;->m:I

    .line 141
    if-eq v1, v3, :cond_e

    .line 143
    return v2

    .line 144
    :cond_e
    iget-object v1, p0, La9/i;->n:Ljava/lang/String;

    .line 146
    iget-object v3, p1, La9/i;->n:Ljava/lang/String;

    .line 148
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    move-result v1

    .line 152
    if-nez v1, :cond_f

    .line 154
    return v2

    .line 155
    :cond_f
    iget-object v1, p0, La9/i;->o:Ljava/lang/String;

    .line 157
    iget-object v3, p1, La9/i;->o:Ljava/lang/String;

    .line 159
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_10

    .line 165
    return v2

    .line 166
    :cond_10
    iget-wide v3, p0, La9/i;->p:J

    .line 168
    iget-wide v5, p1, La9/i;->p:J

    .line 170
    cmp-long v1, v3, v5

    .line 172
    if-eqz v1, :cond_11

    .line 174
    return v2

    .line 175
    :cond_11
    iget-object v1, p0, La9/i;->q:Ljava/lang/String;

    .line 177
    iget-object p1, p1, La9/i;->q:Ljava/lang/String;

    .line 179
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    move-result p1

    .line 183
    if-nez p1, :cond_12

    .line 185
    return v2

    .line 186
    :cond_12
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->p:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, La9/i;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, La9/i;->c:Ljava/lang/String;

    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v2, :cond_0

    .line 21
    move v2, v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 26
    move-result v2

    .line 27
    :goto_0
    add-int/2addr v0, v2

    .line 28
    mul-int/2addr v0, v1

    .line 29
    iget-object v2, p0, La9/i;->d:Ljava/lang/String;

    .line 31
    if-nez v2, :cond_1

    .line 33
    move v2, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 38
    move-result v2

    .line 39
    :goto_1
    add-int/2addr v0, v2

    .line 40
    mul-int/2addr v0, v1

    .line 41
    iget-object v2, p0, La9/i;->e:Ljava/lang/String;

    .line 43
    if-nez v2, :cond_2

    .line 45
    move v2, v3

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 50
    move-result v2

    .line 51
    :goto_2
    add-int/2addr v0, v2

    .line 52
    mul-int/2addr v0, v1

    .line 53
    iget-object v2, p0, La9/i;->f:Ljava/lang/String;

    .line 55
    if-nez v2, :cond_3

    .line 57
    move v2, v3

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 62
    move-result v2

    .line 63
    :goto_3
    add-int/2addr v0, v2

    .line 64
    mul-int/2addr v0, v1

    .line 65
    iget-object v2, p0, La9/i;->g:Ljava/lang/String;

    .line 67
    if-nez v2, :cond_4

    .line 69
    move v2, v3

    .line 70
    goto :goto_4

    .line 71
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 74
    move-result v2

    .line 75
    :goto_4
    add-int/2addr v0, v2

    .line 76
    mul-int/2addr v0, v1

    .line 77
    iget-object v2, p0, La9/i;->h:Ljava/lang/String;

    .line 79
    if-nez v2, :cond_5

    .line 81
    move v2, v3

    .line 82
    goto :goto_5

    .line 83
    :cond_5
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 86
    move-result v2

    .line 87
    :goto_5
    add-int/2addr v0, v2

    .line 88
    mul-int/2addr v0, v1

    .line 89
    iget v2, p0, La9/i;->i:I

    .line 91
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 94
    move-result v0

    .line 95
    iget-object v2, p0, La9/i;->j:Ljava/lang/String;

    .line 97
    if-nez v2, :cond_6

    .line 99
    move v2, v3

    .line 100
    goto :goto_6

    .line 101
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 104
    move-result v2

    .line 105
    :goto_6
    add-int/2addr v0, v2

    .line 106
    mul-int/2addr v0, v1

    .line 107
    iget-object v2, p0, La9/i;->k:Ljava/lang/String;

    .line 109
    if-nez v2, :cond_7

    .line 111
    move v2, v3

    .line 112
    goto :goto_7

    .line 113
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 116
    move-result v2

    .line 117
    :goto_7
    add-int/2addr v0, v2

    .line 118
    mul-int/2addr v0, v1

    .line 119
    iget-object v2, p0, La9/i;->l:Ljava/lang/String;

    .line 121
    if-nez v2, :cond_8

    .line 123
    move v2, v3

    .line 124
    goto :goto_8

    .line 125
    :cond_8
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 128
    move-result v2

    .line 129
    :goto_8
    add-int/2addr v0, v2

    .line 130
    mul-int/2addr v0, v1

    .line 131
    iget v2, p0, La9/i;->m:I

    .line 133
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 136
    move-result v0

    .line 137
    iget-object v2, p0, La9/i;->n:Ljava/lang/String;

    .line 139
    if-nez v2, :cond_9

    .line 141
    move v2, v3

    .line 142
    goto :goto_9

    .line 143
    :cond_9
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 146
    move-result v2

    .line 147
    :goto_9
    add-int/2addr v0, v2

    .line 148
    mul-int/2addr v0, v1

    .line 149
    iget-object v2, p0, La9/i;->o:Ljava/lang/String;

    .line 151
    if-nez v2, :cond_a

    .line 153
    goto :goto_a

    .line 154
    :cond_a
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 157
    move-result v3

    .line 158
    :goto_a
    add-int/2addr v0, v3

    .line 159
    mul-int/2addr v0, v1

    .line 160
    iget-wide v2, p0, La9/i;->p:J

    .line 162
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 165
    move-result v0

    .line 166
    iget-object v1, p0, La9/i;->q:Ljava/lang/String;

    .line 168
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 171
    move-result v1

    .line 172
    add-int/2addr v1, v0

    .line 173
    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->q:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->b:J

    .line 3
    return-wide v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, La9/i;->i:I

    .line 3
    return v0
.end method

.method public final r(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)La9/i;
    .locals 22
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "prefersSignalingType"

    .line 3
    move-object/from16 v1, p20

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v1, La9/i;

    .line 10
    move-wide/from16 v2, p1

    .line 12
    move-wide/from16 v4, p3

    .line 14
    move-object/from16 v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    move-object/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move-object/from16 v10, p9

    .line 24
    move-object/from16 v11, p10

    .line 26
    move/from16 v12, p11

    .line 28
    move-object/from16 v13, p12

    .line 30
    move-object/from16 v14, p13

    .line 32
    move-object/from16 v15, p14

    .line 34
    move/from16 v16, p15

    .line 36
    move-object/from16 v17, p16

    .line 38
    move-object/from16 v18, p17

    .line 40
    move-wide/from16 v19, p18

    .line 42
    move-object/from16 v21, p20

    .line 44
    invoke-direct/range {v1 .. v21}, La9/i;-><init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    .line 47
    return-object v1
.end method

.method public final t(Lcom/sand/airdroidkid/common/im/l2;)La9/i;
    .locals 24
    .param p1    # Lcom/sand/airdroidkid/common/im/l2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "im"

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v1, La9/i;

    .line 10
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->v()Ljava/lang/String;

    .line 13
    move-result-object v6

    .line 14
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->t()Ljava/lang/String;

    .line 17
    move-result-object v7

    .line 18
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->r()Ljava/lang/String;

    .line 21
    move-result-object v8

    .line 22
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->s()Ljava/lang/String;

    .line 25
    move-result-object v9

    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->E()Ljava/lang/String;

    .line 29
    move-result-object v10

    .line 30
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->C()Ljava/lang/String;

    .line 33
    move-result-object v11

    .line 34
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->D()I

    .line 37
    move-result v12

    .line 38
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->B()Ljava/lang/String;

    .line 41
    move-result-object v13

    .line 42
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->A()Ljava/lang/String;

    .line 45
    move-result-object v14

    .line 46
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->y()Ljava/lang/String;

    .line 49
    move-result-object v15

    .line 50
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->z()I

    .line 53
    move-result v16

    .line 54
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->x()Ljava/lang/String;

    .line 57
    move-result-object v17

    .line 58
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->F()Ljava/lang/String;

    .line 61
    move-result-object v18

    .line 62
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->u()J

    .line 65
    move-result-wide v19

    .line 66
    invoke-virtual/range {p1 .. p1}, Lcom/sand/airdroidkid/common/im/l2;->w()Ljava/lang/String;

    .line 69
    move-result-object v21

    .line 70
    const/16 v22, 0x3

    .line 72
    const/16 v23, 0x0

    .line 74
    const-wide/16 v2, 0x0

    .line 76
    const-wide/16 v4, 0x0

    .line 78
    invoke-direct/range {v1 .. v23}, La9/i;-><init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 81
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 22
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, La9/i;->a:J

    .line 5
    iget-wide v3, v0, La9/i;->b:J

    .line 7
    iget-object v5, v0, La9/i;->c:Ljava/lang/String;

    .line 9
    iget-object v6, v0, La9/i;->d:Ljava/lang/String;

    .line 11
    iget-object v7, v0, La9/i;->e:Ljava/lang/String;

    .line 13
    iget-object v8, v0, La9/i;->f:Ljava/lang/String;

    .line 15
    iget-object v9, v0, La9/i;->g:Ljava/lang/String;

    .line 17
    iget-object v10, v0, La9/i;->h:Ljava/lang/String;

    .line 19
    iget v11, v0, La9/i;->i:I

    .line 21
    iget-object v12, v0, La9/i;->j:Ljava/lang/String;

    .line 23
    iget-object v13, v0, La9/i;->k:Ljava/lang/String;

    .line 25
    iget-object v14, v0, La9/i;->l:Ljava/lang/String;

    .line 27
    iget v15, v0, La9/i;->m:I

    .line 29
    move/from16 v16, v15

    .line 31
    iget-object v15, v0, La9/i;->n:Ljava/lang/String;

    .line 33
    move-object/from16 v17, v15

    .line 35
    iget-object v15, v0, La9/i;->o:Ljava/lang/String;

    .line 37
    move-object/from16 v18, v14

    .line 39
    move-object/from16 v19, v15

    .line 41
    iget-wide v14, v0, La9/i;->p:J

    .line 43
    move-wide/from16 v20, v14

    .line 45
    iget-object v14, v0, La9/i;->q:Ljava/lang/String;

    .line 47
    const-string v15, "VoipMessage(id="

    .line 49
    const-string v0, ", messageId="

    .line 51
    invoke-static {v15, v1, v2, v0}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    move-result-object v0

    .line 55
    const-string v1, ", payloadId="

    .line 57
    invoke-static {v0, v3, v4, v1, v5}, Landroidx/constraintlayout/core/parser/d;->a(Ljava/lang/StringBuilder;JLjava/lang/String;Ljava/lang/String;)V

    .line 60
    const-string v1, ", dataWss="

    .line 62
    const-string v2, ", dataRoomId="

    .line 64
    invoke-static {v0, v1, v6, v2, v7}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    const-string v1, ", dataToken="

    .line 69
    const-string v2, ", senderUserId="

    .line 71
    invoke-static {v0, v1, v8, v2, v9}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    const-string v1, ", senderDeviceId="

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    const-string v1, ", senderDeviceType="

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    const-string v1, ", senderDataRole="

    .line 92
    const-string v2, ", receiverUserId="

    .line 94
    invoke-static {v0, v1, v12, v2, v13}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    const-string v1, ", receiverDeviceId="

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    move-object/from16 v1, v18

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    const-string v1, ", receiverDeviceType="

    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    move/from16 v1, v16

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    const-string v1, ", receiverDataRole="

    .line 119
    const-string v2, ", status="

    .line 121
    move-object/from16 v3, v17

    .line 123
    move-object/from16 v4, v19

    .line 125
    invoke-static {v0, v1, v3, v2, v4}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    const-string v1, ", duration="

    .line 130
    const-string v2, ", prefersSignalingType="

    .line 132
    move-wide/from16 v3, v20

    .line 134
    invoke-static {v0, v1, v3, v4, v2}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 137
    const-string v1, ")"

    .line 139
    invoke-static {v0, v14, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    move-result-object v0

    .line 143
    return-object v0
.end method

.method public final u()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final w()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final x()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->p:J

    .line 3
    return-wide v0
.end method

.method public final y()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->a:J

    .line 3
    return-wide v0
.end method

.method public final z()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/i;->b:J

    .line 3
    return-wide v0
.end method
