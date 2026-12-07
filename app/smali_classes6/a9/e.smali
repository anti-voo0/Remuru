.class public final La9/e;
.super Ljava/lang/Object;
.source "MessageEntity.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/room/w;
    tableName = "Message"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0010\u0008\n\u0002\u0008+\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u00a7\u0001\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u0017J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u0019J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010\u0019J\u0010\u0010#\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010\u0019J\u00b0\u0001\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u0010\u0010+\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008+\u0010\u0019J\u0010\u0010-\u001a\u00020,H\u00d6\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u001a\u00100\u001a\u00020\u000e2\u0008\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00080\u00101R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u00102\u001a\u0004\u00083\u0010\u0017\"\u0004\u00084\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u00106\u001a\u0004\u00087\u0010\u0019\"\u0004\u00088\u00109R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u00106\u001a\u0004\u0008:\u0010\u0019\"\u0004\u0008;\u00109R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u00106\u001a\u0004\u0008<\u0010\u0019\"\u0004\u0008=\u00109R$\u0010\u0008\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u00106\u001a\u0004\u0008>\u0010\u0019\"\u0004\u0008?\u00109R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u00102\u001a\u0004\u0008@\u0010\u0017\"\u0004\u0008A\u00105R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u00106\u001a\u0004\u0008B\u0010\u0019\"\u0004\u0008C\u00109R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u00106\u001a\u0004\u0008D\u0010\u0019\"\u0004\u0008E\u00109R$\u0010\u000c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010F\u001a\u0004\u0008G\u0010!\"\u0004\u0008H\u0010IR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u00106\u001a\u0004\u0008J\u0010\u0019\"\u0004\u0008K\u00109R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010L\u001a\u0004\u0008M\u0010$\"\u0004\u00082\u0010NR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010L\u001a\u0004\u0008O\u0010$\"\u0004\u0008P\u0010NR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010Q\u001a\u0004\u0008R\u0010\'\"\u0004\u0008S\u0010TR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u00106\u001a\u0004\u0008U\u0010\u0019\"\u0004\u0008V\u00109\u00a8\u0006W"
    }
    d2 = {
        "La9/e;",
        "",
        "",
        "id",
        "",
        "type",
        "to",
        "from",
        "chatId",
        "createdTime",
        "chatType",
        "uuid",
        "seq",
        "msgId",
        "",
        "ignoreInHistory",
        "ignoreInUnread",
        "La9/g;",
        "payload",
        "messageTimeStampHeader",
        "<init>",
        "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V",
        "a",
        "()J",
        "g",
        "()Ljava/lang/String;",
        "h",
        "i",
        "j",
        "k",
        "l",
        "m",
        "n",
        "()Ljava/lang/Long;",
        "b",
        "c",
        "()Z",
        "d",
        "e",
        "()La9/g;",
        "f",
        "o",
        "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)La9/e;",
        "toString",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "u",
        "I",
        "(J)V",
        "Ljava/lang/String;",
        "C",
        "Q",
        "(Ljava/lang/String;)V",
        "B",
        "P",
        "t",
        "H",
        "q",
        "E",
        "s",
        "G",
        "r",
        "F",
        "D",
        "R",
        "Ljava/lang/Long;",
        "A",
        "O",
        "(Ljava/lang/Long;)V",
        "y",
        "M",
        "Z",
        "v",
        "(Z)V",
        "w",
        "K",
        "La9/g;",
        "z",
        "N",
        "(La9/g;)V",
        "x",
        "L",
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
.field public static final o:I = 0x8


# instance fields
.field private a:J
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:J

.field private g:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Ljava/lang/Long;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Z

.field private l:Z

.field private m:La9/g;
    .annotation build Landroidx/room/l0;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Ljava/lang/String;
    .annotation build Landroidx/room/l0;
    .end annotation

    .annotation build Lqd/m;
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
    .locals 19

    .prologue
    const/16 v17, 0x3fff

    const/16 v18, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {v0 .. v18}, La9/e;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V
    .locals 0
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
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
    .param p11    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # La9/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, La9/e;->a:J

    .line 4
    iput-object p3, p0, La9/e;->b:Ljava/lang/String;

    .line 5
    iput-object p4, p0, La9/e;->c:Ljava/lang/String;

    .line 6
    iput-object p5, p0, La9/e;->d:Ljava/lang/String;

    .line 7
    iput-object p6, p0, La9/e;->e:Ljava/lang/String;

    .line 8
    iput-wide p7, p0, La9/e;->f:J

    .line 9
    iput-object p9, p0, La9/e;->g:Ljava/lang/String;

    .line 10
    iput-object p10, p0, La9/e;->h:Ljava/lang/String;

    .line 11
    iput-object p11, p0, La9/e;->i:Ljava/lang/Long;

    .line 12
    iput-object p12, p0, La9/e;->j:Ljava/lang/String;

    .line 13
    iput-boolean p13, p0, La9/e;->k:Z

    .line 14
    iput-boolean p14, p0, La9/e;->l:Z

    .line 15
    iput-object p15, p0, La9/e;->m:La9/g;

    move-object/from16 p1, p16

    .line 16
    iput-object p1, p0, La9/e;->n:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    .prologue
    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const-wide/16 v1, 0x0

    goto :goto_0

    :cond_0
    move-wide/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v3, p3

    :goto_1
    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_2

    const/4 v5, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v5, p4

    :goto_2
    and-int/lit8 v6, v0, 0x8

    if-eqz v6, :cond_3

    const/4 v6, 0x0

    goto :goto_3

    :cond_3
    move-object/from16 v6, p5

    :goto_3
    and-int/lit8 v7, v0, 0x10

    if-eqz v7, :cond_4

    const/4 v7, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v7, p6

    :goto_4
    and-int/lit8 v8, v0, 0x20

    if-eqz v8, :cond_5

    .line 17
    sget-object v8, Lcom/sand/airdroidkid/common/base/i5;->d:Lcom/sand/airdroidkid/common/base/i5$a;

    invoke-virtual {v8}, Lcom/sand/airdroidkid/common/base/i5$a;->d()J

    move-result-wide v8

    goto :goto_5

    :cond_5
    move-wide/from16 v8, p7

    :goto_5
    and-int/lit8 v10, v0, 0x40

    if-eqz v10, :cond_6

    const/4 v10, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v10, p9

    :goto_6
    and-int/lit16 v11, v0, 0x80

    if-eqz v11, :cond_7

    const/4 v11, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v11, p10

    :goto_7
    and-int/lit16 v12, v0, 0x100

    if-eqz v12, :cond_8

    const/4 v12, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v12, p11

    :goto_8
    and-int/lit16 v13, v0, 0x200

    if-eqz v13, :cond_9

    const/4 v13, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v13, p12

    :goto_9
    and-int/lit16 v14, v0, 0x400

    const/4 v15, 0x0

    if-eqz v14, :cond_a

    move v14, v15

    goto :goto_a

    :cond_a
    move/from16 v14, p13

    :goto_a
    and-int/lit16 v4, v0, 0x800

    if-eqz v4, :cond_b

    goto :goto_b

    :cond_b
    move/from16 v15, p14

    :goto_b
    and-int/lit16 v4, v0, 0x1000

    if-eqz v4, :cond_c

    const/4 v4, 0x0

    goto :goto_c

    :cond_c
    move-object/from16 v4, p15

    :goto_c
    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_d

    const/16 p17, 0x0

    :goto_d
    move-object/from16 p1, p0

    move-wide/from16 p2, v1

    move-object/from16 p4, v3

    move-object/from16 p16, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-wide/from16 p8, v8

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move/from16 p14, v14

    move/from16 p15, v15

    goto :goto_e

    :cond_d
    move-object/from16 p17, p16

    goto :goto_d

    .line 18
    :goto_e
    invoke-direct/range {p1 .. p17}, La9/e;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V

    return-void
.end method

.method public static p(La9/e;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;ILjava/lang/Object;)La9/e;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p17

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, La9/e;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-object v4, v0, La9/e;->b:Ljava/lang/String;

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v5, v1, 0x4

    .line 25
    if-eqz v5, :cond_2

    .line 27
    iget-object v5, v0, La9/e;->c:Ljava/lang/String;

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-object/from16 v5, p4

    .line 32
    :goto_2
    and-int/lit8 v6, v1, 0x8

    .line 34
    if-eqz v6, :cond_3

    .line 36
    iget-object v6, v0, La9/e;->d:Ljava/lang/String;

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-object/from16 v6, p5

    .line 41
    :goto_3
    and-int/lit8 v7, v1, 0x10

    .line 43
    if-eqz v7, :cond_4

    .line 45
    iget-object v7, v0, La9/e;->e:Ljava/lang/String;

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v7, p6

    .line 50
    :goto_4
    and-int/lit8 v8, v1, 0x20

    .line 52
    if-eqz v8, :cond_5

    .line 54
    iget-wide v8, v0, La9/e;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v8, p7

    .line 59
    :goto_5
    and-int/lit8 v10, v1, 0x40

    .line 61
    if-eqz v10, :cond_6

    .line 63
    iget-object v10, v0, La9/e;->g:Ljava/lang/String;

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-object/from16 v10, p9

    .line 68
    :goto_6
    and-int/lit16 v11, v1, 0x80

    .line 70
    if-eqz v11, :cond_7

    .line 72
    iget-object v11, v0, La9/e;->h:Ljava/lang/String;

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move-object/from16 v11, p10

    .line 77
    :goto_7
    and-int/lit16 v12, v1, 0x100

    .line 79
    if-eqz v12, :cond_8

    .line 81
    iget-object v12, v0, La9/e;->i:Ljava/lang/Long;

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move-object/from16 v12, p11

    .line 86
    :goto_8
    and-int/lit16 v13, v1, 0x200

    .line 88
    if-eqz v13, :cond_9

    .line 90
    iget-object v13, v0, La9/e;->j:Ljava/lang/String;

    .line 92
    goto :goto_9

    .line 93
    :cond_9
    move-object/from16 v13, p12

    .line 95
    :goto_9
    and-int/lit16 v14, v1, 0x400

    .line 97
    if-eqz v14, :cond_a

    .line 99
    iget-boolean v14, v0, La9/e;->k:Z

    .line 101
    goto :goto_a

    .line 102
    :cond_a
    move/from16 v14, p13

    .line 104
    :goto_a
    and-int/lit16 v15, v1, 0x800

    .line 106
    if-eqz v15, :cond_b

    .line 108
    iget-boolean v15, v0, La9/e;->l:Z

    .line 110
    goto :goto_b

    .line 111
    :cond_b
    move/from16 v15, p14

    .line 113
    :goto_b
    move-wide/from16 p1, v2

    .line 115
    and-int/lit16 v2, v1, 0x1000

    .line 117
    if-eqz v2, :cond_c

    .line 119
    iget-object v2, v0, La9/e;->m:La9/g;

    .line 121
    goto :goto_c

    .line 122
    :cond_c
    move-object/from16 v2, p15

    .line 124
    :goto_c
    and-int/lit16 v1, v1, 0x2000

    .line 126
    if-eqz v1, :cond_d

    .line 128
    iget-object v1, v0, La9/e;->n:Ljava/lang/String;

    .line 130
    goto :goto_d

    .line 131
    :cond_d
    move-object/from16 v1, p16

    .line 133
    :goto_d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    new-instance v0, La9/e;

    .line 138
    move-object/from16 p0, v0

    .line 140
    move-object/from16 p16, v1

    .line 142
    move-object/from16 p15, v2

    .line 144
    move-object/from16 p3, v4

    .line 146
    move-object/from16 p4, v5

    .line 148
    move-object/from16 p5, v6

    .line 150
    move-object/from16 p6, v7

    .line 152
    move-wide/from16 p7, v8

    .line 154
    move-object/from16 p9, v10

    .line 156
    move-object/from16 p10, v11

    .line 158
    move-object/from16 p11, v12

    .line 160
    move-object/from16 p12, v13

    .line 162
    move/from16 p13, v14

    .line 164
    move/from16 p14, v15

    .line 166
    invoke-direct/range {p0 .. p16}, La9/e;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V

    .line 169
    return-object v0
.end method


# virtual methods
.method public final A()Ljava/lang/Long;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->i:Ljava/lang/Long;

    .line 3
    return-object v0
.end method

.method public final B()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final C()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final E(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->e:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->g:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final G(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, La9/e;->f:J

    .line 3
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->d:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final I(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, La9/e;->a:J

    .line 3
    return-void
.end method

.method public final J(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, La9/e;->k:Z

    .line 3
    return-void
.end method

.method public final K(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, La9/e;->l:Z

    .line 3
    return-void
.end method

.method public final L(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->n:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final M(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->j:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final N(La9/g;)V
    .locals 0
    .param p1    # La9/g;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->m:La9/g;

    .line 3
    return-void
.end method

.method public final O(Ljava/lang/Long;)V
    .locals 0
    .param p1    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->i:Ljava/lang/Long;

    .line 3
    return-void
.end method

.method public final P(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->c:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final Q(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->b:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final R(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, La9/e;->h:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/e;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, La9/e;->k:Z

    .line 3
    return v0
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, La9/e;->l:Z

    .line 3
    return v0
.end method

.method public final e()La9/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->m:La9/g;

    .line 3
    return-object v0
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
    instance-of v1, p1, La9/e;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, La9/e;

    .line 13
    iget-wide v3, p0, La9/e;->a:J

    .line 15
    iget-wide v5, p1, La9/e;->a:J

    .line 17
    cmp-long v1, v3, v5

    .line 19
    if-eqz v1, :cond_2

    .line 21
    return v2

    .line 22
    :cond_2
    iget-object v1, p0, La9/e;->b:Ljava/lang/String;

    .line 24
    iget-object v3, p1, La9/e;->b:Ljava/lang/String;

    .line 26
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-object v1, p0, La9/e;->c:Ljava/lang/String;

    .line 35
    iget-object v3, p1, La9/e;->c:Ljava/lang/String;

    .line 37
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_4

    .line 43
    return v2

    .line 44
    :cond_4
    iget-object v1, p0, La9/e;->d:Ljava/lang/String;

    .line 46
    iget-object v3, p1, La9/e;->d:Ljava/lang/String;

    .line 48
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_5

    .line 54
    return v2

    .line 55
    :cond_5
    iget-object v1, p0, La9/e;->e:Ljava/lang/String;

    .line 57
    iget-object v3, p1, La9/e;->e:Ljava/lang/String;

    .line 59
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_6

    .line 65
    return v2

    .line 66
    :cond_6
    iget-wide v3, p0, La9/e;->f:J

    .line 68
    iget-wide v5, p1, La9/e;->f:J

    .line 70
    cmp-long v1, v3, v5

    .line 72
    if-eqz v1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    iget-object v1, p0, La9/e;->g:Ljava/lang/String;

    .line 77
    iget-object v3, p1, La9/e;->g:Ljava/lang/String;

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
    iget-object v1, p0, La9/e;->h:Ljava/lang/String;

    .line 88
    iget-object v3, p1, La9/e;->h:Ljava/lang/String;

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
    iget-object v1, p0, La9/e;->i:Ljava/lang/Long;

    .line 99
    iget-object v3, p1, La9/e;->i:Ljava/lang/Long;

    .line 101
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_a

    .line 107
    return v2

    .line 108
    :cond_a
    iget-object v1, p0, La9/e;->j:Ljava/lang/String;

    .line 110
    iget-object v3, p1, La9/e;->j:Ljava/lang/String;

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
    iget-boolean v1, p0, La9/e;->k:Z

    .line 121
    iget-boolean v3, p1, La9/e;->k:Z

    .line 123
    if-eq v1, v3, :cond_c

    .line 125
    return v2

    .line 126
    :cond_c
    iget-boolean v1, p0, La9/e;->l:Z

    .line 128
    iget-boolean v3, p1, La9/e;->l:Z

    .line 130
    if-eq v1, v3, :cond_d

    .line 132
    return v2

    .line 133
    :cond_d
    iget-object v1, p0, La9/e;->m:La9/g;

    .line 135
    iget-object v3, p1, La9/e;->m:La9/g;

    .line 137
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    move-result v1

    .line 141
    if-nez v1, :cond_e

    .line 143
    return v2

    .line 144
    :cond_e
    iget-object v1, p0, La9/e;->n:Ljava/lang/String;

    .line 146
    iget-object p1, p1, La9/e;->n:Ljava/lang/String;

    .line 148
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    move-result p1

    .line 152
    if-nez p1, :cond_f

    .line 154
    return v2

    .line 155
    :cond_f
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, La9/e;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, La9/e;->b:Ljava/lang/String;

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v2, :cond_0

    .line 15
    move v2, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 20
    move-result v2

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget-object v2, p0, La9/e;->c:Ljava/lang/String;

    .line 25
    if-nez v2, :cond_1

    .line 27
    move v2, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 32
    move-result v2

    .line 33
    :goto_1
    add-int/2addr v0, v2

    .line 34
    mul-int/2addr v0, v1

    .line 35
    iget-object v2, p0, La9/e;->d:Ljava/lang/String;

    .line 37
    if-nez v2, :cond_2

    .line 39
    move v2, v3

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 44
    move-result v2

    .line 45
    :goto_2
    add-int/2addr v0, v2

    .line 46
    mul-int/2addr v0, v1

    .line 47
    iget-object v2, p0, La9/e;->e:Ljava/lang/String;

    .line 49
    if-nez v2, :cond_3

    .line 51
    move v2, v3

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 56
    move-result v2

    .line 57
    :goto_3
    add-int/2addr v0, v2

    .line 58
    mul-int/2addr v0, v1

    .line 59
    iget-wide v4, p0, La9/e;->f:J

    .line 61
    invoke-static {v4, v5, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 64
    move-result v0

    .line 65
    iget-object v2, p0, La9/e;->g:Ljava/lang/String;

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
    iget-object v2, p0, La9/e;->h:Ljava/lang/String;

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
    iget-object v2, p0, La9/e;->i:Ljava/lang/Long;

    .line 91
    if-nez v2, :cond_6

    .line 93
    move v2, v3

    .line 94
    goto :goto_6

    .line 95
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 98
    move-result v2

    .line 99
    :goto_6
    add-int/2addr v0, v2

    .line 100
    mul-int/2addr v0, v1

    .line 101
    iget-object v2, p0, La9/e;->j:Ljava/lang/String;

    .line 103
    if-nez v2, :cond_7

    .line 105
    move v2, v3

    .line 106
    goto :goto_7

    .line 107
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 110
    move-result v2

    .line 111
    :goto_7
    add-int/2addr v0, v2

    .line 112
    mul-int/2addr v0, v1

    .line 113
    iget-boolean v2, p0, La9/e;->k:Z

    .line 115
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 118
    move-result v0

    .line 119
    iget-boolean v2, p0, La9/e;->l:Z

    .line 121
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 124
    move-result v0

    .line 125
    iget-object v2, p0, La9/e;->m:La9/g;

    .line 127
    if-nez v2, :cond_8

    .line 129
    move v2, v3

    .line 130
    goto :goto_8

    .line 131
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 134
    move-result v2

    .line 135
    :goto_8
    add-int/2addr v0, v2

    .line 136
    mul-int/2addr v0, v1

    .line 137
    iget-object v1, p0, La9/e;->n:Ljava/lang/String;

    .line 139
    if-nez v1, :cond_9

    .line 141
    goto :goto_9

    .line 142
    :cond_9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 145
    move-result v3

    .line 146
    :goto_9
    add-int/2addr v0, v3

    .line 147
    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/e;->f:J

    .line 3
    return-wide v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/Long;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->i:Ljava/lang/Long;

    .line 3
    return-object v0
.end method

.method public final o(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)La9/e;
    .locals 17
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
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
    .param p11    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # La9/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, La9/e;

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-object/from16 v3, p3

    .line 7
    move-object/from16 v4, p4

    .line 9
    move-object/from16 v5, p5

    .line 11
    move-object/from16 v6, p6

    .line 13
    move-wide/from16 v7, p7

    .line 15
    move-object/from16 v9, p9

    .line 17
    move-object/from16 v10, p10

    .line 19
    move-object/from16 v11, p11

    .line 21
    move-object/from16 v12, p12

    .line 23
    move/from16 v13, p13

    .line 25
    move/from16 v14, p14

    .line 27
    move-object/from16 v15, p15

    .line 29
    move-object/from16 v16, p16

    .line 31
    invoke-direct/range {v0 .. v16}, La9/e;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V

    .line 34
    return-object v0
.end method

.method public final q()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final s()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/e;->f:J

    .line 3
    return-wide v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, La9/e;->a:J

    .line 5
    iget-object v3, v0, La9/e;->b:Ljava/lang/String;

    .line 7
    iget-object v4, v0, La9/e;->c:Ljava/lang/String;

    .line 9
    iget-object v5, v0, La9/e;->d:Ljava/lang/String;

    .line 11
    iget-object v6, v0, La9/e;->e:Ljava/lang/String;

    .line 13
    iget-wide v7, v0, La9/e;->f:J

    .line 15
    iget-object v9, v0, La9/e;->g:Ljava/lang/String;

    .line 17
    iget-object v10, v0, La9/e;->h:Ljava/lang/String;

    .line 19
    iget-object v11, v0, La9/e;->i:Ljava/lang/Long;

    .line 21
    iget-object v12, v0, La9/e;->j:Ljava/lang/String;

    .line 23
    iget-boolean v13, v0, La9/e;->k:Z

    .line 25
    iget-boolean v14, v0, La9/e;->l:Z

    .line 27
    iget-object v15, v0, La9/e;->m:La9/g;

    .line 29
    move-object/from16 v16, v15

    .line 31
    iget-object v15, v0, La9/e;->n:Ljava/lang/String;

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    move-object/from16 v17, v15

    .line 37
    const-string v15, "MessageEntity(id="

    .line 39
    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ", type="

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", to="

    .line 55
    const-string v2, ", from="

    .line 57
    invoke-static {v0, v1, v4, v2, v5}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    const-string v1, ", chatId="

    .line 62
    const-string v2, ", createdTime="

    .line 64
    invoke-static {v0, v1, v6, v2}, Landroidx/concurrent/futures/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    const-string v1, ", chatType="

    .line 69
    invoke-static {v0, v7, v8, v1, v9}, Landroidx/constraintlayout/core/parser/d;->a(Ljava/lang/StringBuilder;JLjava/lang/String;Ljava/lang/String;)V

    .line 72
    const-string v1, ", uuid="

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    const-string v1, ", seq="

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    const-string v1, ", msgId="

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    const-string v1, ", ignoreInHistory="

    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 104
    const-string v1, ", ignoreInUnread="

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 112
    const-string v1, ", payload="

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    move-object/from16 v1, v16

    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    const-string v1, ", messageTimeStampHeader="

    .line 124
    const-string v2, ")"

    .line 126
    move-object/from16 v3, v17

    .line 128
    invoke-static {v0, v1, v3, v2}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, La9/e;->a:J

    .line 3
    return-wide v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, La9/e;->k:Z

    .line 3
    return v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, La9/e;->l:Z

    .line 3
    return v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final y()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final z()La9/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/e;->m:La9/g;

    .line 3
    return-object v0
.end method
