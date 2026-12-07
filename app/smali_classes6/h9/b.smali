.class public final Lh9/b;
.super Lcom/sand/airdroidkid/common/components/o;
.source "PushStatMmkvManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0015\n\u0002\u0010\t\n\u0002\u0008\u0017\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u000eR\u0014\u0010!\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u000eR$\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0007\u0010$\"\u0004\u0008 \u0010%R$\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010$\"\u0004\u0008\u001e\u0010%R$\u0010*\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010$\"\u0004\u0008\u001c\u0010%R$\u0010,\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010$\"\u0004\u0008\u001a\u0010%R$\u0010.\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010$\"\u0004\u0008-\u0010%R$\u00100\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0016\u0010$\"\u0004\u0008/\u0010%R$\u00102\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010$\"\u0004\u00081\u0010%R$\u00104\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010$\"\u0004\u00083\u0010%R$\u00106\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0010\u0010$\"\u0004\u00085\u0010%R$\u00108\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\r\u0010$\"\u0004\u00087\u0010%\u00a8\u00069"
    }
    d2 = {
        "Lh9/b;",
        "Lcom/sand/airdroidkid/common/components/o;",
        "<init>",
        "()V",
        "",
        "c",
        "Lcom/tencent/mmkv/MMKV;",
        "n",
        "Lcom/tencent/mmkv/MMKV;",
        "d",
        "()Lcom/tencent/mmkv/MMKV;",
        "mmkv",
        "",
        "o",
        "Ljava/lang/String;",
        "KEY_MSG_SEND_TOTAL",
        "p",
        "KEY_MSG_SEND_FAILED",
        "q",
        "KEY_MSG_RECV_TOTAL",
        "r",
        "KEY_MSG_DECODE_FAILED",
        "s",
        "KEY_TEXT_MSG_SEND_TOTAL",
        "t",
        "KEY_TEXT_MSG_SEND_FAILED",
        "u",
        "KEY_TEXT_MSG_RECV_TOTAL",
        "v",
        "KEY_TEXT_MSG_DECODE_FAILED",
        "w",
        "KEY_NOTIFY_MSG_SEND_TOTAL",
        "x",
        "KEY_NOTIFY_MSG_SEND_FAILED",
        "",
        "value",
        "()J",
        "(J)V",
        "msgSendTotal",
        "m",
        "msgSendFailed",
        "l",
        "msgRecvTotal",
        "k",
        "msgDecodeFailed",
        "D",
        "textMsgSendTotal",
        "C",
        "textMsgSendFailed",
        "B",
        "textMsgRecvTotal",
        "A",
        "textMsgDecodeFailed",
        "z",
        "notifyMsgSendTotal",
        "y",
        "notifyMsgSendFailed",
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
.field public static final m:Lh9/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final n:Lcom/tencent/mmkv/MMKV;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final o:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final p:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final q:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final r:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final s:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final t:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final u:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final v:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final w:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final x:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final y:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "msg_send_failed"

    sput-object v0, Lh9/b;->p:Ljava/lang/String;

    const-string v0, "msg_recv_total"

    sput-object v0, Lh9/b;->q:Ljava/lang/String;

    const-string v0, "msg_decode_failed"

    sput-object v0, Lh9/b;->r:Ljava/lang/String;

    const-string v0, "text_msg_send_total"

    sput-object v0, Lh9/b;->s:Ljava/lang/String;

    const-string v0, "text_msg_send_failed"

    sput-object v0, Lh9/b;->t:Ljava/lang/String;

    const-string v0, "text_msg_recv_total"

    sput-object v0, Lh9/b;->u:Ljava/lang/String;

    const-string v0, "text_msg_decode_failed"

    sput-object v0, Lh9/b;->v:Ljava/lang/String;

    const-string v0, "notify_msg_send_total"

    sput-object v0, Lh9/b;->w:Ljava/lang/String;

    const-string v0, "notify_msg_send_failed"

    sput-object v0, Lh9/b;->x:Ljava/lang/String;

    const-string v0, "msg_send_total"

    sput-object v0, Lh9/b;->o:Ljava/lang/String;

    .line 1
    new-instance v0, Lh9/b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lh9/b;->m:Lh9/b;

    .line 8
    const-string v0, "pushstat"

    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-static {v0, v1}, Lcom/tencent/mmkv/MMKV;->A0(Ljava/lang/String;I)Lcom/tencent/mmkv/MMKV;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 17
    const/16 v0, 0x8

    .line 19
    sput v0, Lh9/b;->y:I

    .line 21
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final A(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "text_msg_decode_failed"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final B(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "text_msg_recv_total"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final C(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "text_msg_send_failed"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final D(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "text_msg_send_total"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/sand/airdroidkid/common/components/o;->c()V

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, v1}, Lh9/b;->x(J)V

    .line 9
    invoke-virtual {p0, v0, v1}, Lh9/b;->w(J)V

    .line 12
    invoke-virtual {p0, v0, v1}, Lh9/b;->v(J)V

    .line 15
    invoke-virtual {p0, v0, v1}, Lh9/b;->u(J)V

    .line 18
    invoke-virtual {p0, v0, v1}, Lh9/b;->D(J)V

    .line 21
    invoke-virtual {p0, v0, v1}, Lh9/b;->C(J)V

    .line 24
    invoke-virtual {p0, v0, v1}, Lh9/b;->B(J)V

    .line 27
    invoke-virtual {p0, v0, v1}, Lh9/b;->A(J)V

    .line 30
    invoke-virtual {p0, v0, v1}, Lh9/b;->z(J)V

    .line 33
    invoke-virtual {p0, v0, v1}, Lh9/b;->y(J)V

    .line 36
    return-void
.end method

.method public d()Lcom/tencent/mmkv/MMKV;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    return-object v0
.end method

.method public final k()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "msg_decode_failed"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final l()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "msg_recv_total"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final m()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "msg_send_failed"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final n()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "msg_send_total"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final o()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "notify_msg_send_failed"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final p()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "notify_msg_send_total"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final q()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "text_msg_decode_failed"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final r()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "text_msg_recv_total"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final s()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "text_msg_send_failed"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final t()J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lh9/b;->n:Lcom/tencent/mmkv/MMKV;

    .line 3
    const-string v1, "text_msg_send_total"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->v(Ljava/lang/String;J)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final u(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "msg_decode_failed"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final v(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "msg_recv_total"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final w(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "msg_send_failed"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final x(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "msg_send_total"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final y(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "notify_msg_send_failed"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final z(J)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    const-string p2, "notify_msg_send_total"

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/sand/airdroidkid/common/components/o;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    return-void
.end method
