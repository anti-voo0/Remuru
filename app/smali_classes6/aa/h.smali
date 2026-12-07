.class public final Laa/h;
.super Ljava/lang/Object;
.source "KidCapturedLocationEntity.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/room/w;
    indices = {
        .subannotation Landroidx/room/m0;
            value = {
                "ReceivedAtMillis"
            }
        .end subannotation,
        .subannotation Landroidx/room/m0;
            value = {
                "CaptureSource"
            }
        .end subannotation,
        .subannotation Landroidx/room/m0;
            value = {
                "TripSessionId"
            }
        .end subannotation
    }
    tableName = "CapturedLocation"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008%\n\u0002\u0010\u0008\n\u0002\u0008\u001d\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u00bd\u0001\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0008\u0012\u0006\u0010\r\u001a\u00020\u0008\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0008\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u0015\u0012\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0013\u0012\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010!J\u0010\u0010#\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010!J\u0010\u0010$\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010%J\u0010\u0010\'\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010%J\u0010\u0010(\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010%J\u0010\u0010)\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010%J\u0010\u0010*\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010%J\u0010\u0010+\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010\u001fJ\u0010\u0010,\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010%J\u0010\u0010-\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008-\u0010\u001fJ\u0010\u0010.\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010\u001fJ\u0010\u0010/\u001a\u00020\u0013H\u00c6\u0003\u00a2\u0006\u0004\u0008/\u00100J\u0010\u00101\u001a\u00020\u0015H\u00c6\u0003\u00a2\u0006\u0004\u00081\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0004\u00083\u00100J\u0012\u00104\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0004\u00084\u00100J\u0010\u00105\u001a\u00020\u0015H\u00c6\u0003\u00a2\u0006\u0004\u00085\u00102J\u0010\u00106\u001a\u00020\u0013H\u00c6\u0003\u00a2\u0006\u0004\u00086\u00100J\u0010\u00107\u001a\u00020\u0013H\u00c6\u0003\u00a2\u0006\u0004\u00087\u00100J\u00e6\u0001\u00108\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00082\u0008\u0008\u0002\u0010\r\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0013H\u00c6\u0001\u00a2\u0006\u0004\u00088\u00109J\u0010\u0010:\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u0008:\u00100J\u0010\u0010<\u001a\u00020;H\u00d6\u0001\u00a2\u0006\u0004\u0008<\u0010=J\u001a\u0010?\u001a\u00020\u00152\u0008\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010A\u001a\u0004\u0008B\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010C\u001a\u0004\u0008D\u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010C\u001a\u0004\u0008E\u0010!R\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010C\u001a\u0004\u0008F\u0010!R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010G\u001a\u0004\u0008H\u0010%R\u0017\u0010\n\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010G\u001a\u0004\u0008I\u0010%R\u0017\u0010\u000b\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010G\u001a\u0004\u0008J\u0010%R\u0017\u0010\u000c\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010G\u001a\u0004\u0008K\u0010%R\u0017\u0010\r\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010G\u001a\u0004\u0008L\u0010%R\u0017\u0010\u000e\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00084\u0010G\u001a\u0004\u0008M\u0010%R\u0017\u0010\u000f\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00085\u0010A\u001a\u0004\u0008N\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010G\u001a\u0004\u0008G\u0010%R\u0017\u0010\u0011\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00086\u0010A\u001a\u0004\u0008O\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00087\u0010A\u001a\u0004\u0008P\u0010\u001fR\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010Q\u001a\u0004\u0008R\u00100R\u0017\u0010\u0016\u001a\u00020\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010S\u001a\u0004\u0008T\u00102R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010Q\u001a\u0004\u0008U\u00100R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010Q\u001a\u0004\u0008V\u00100R\u001a\u0010\u0019\u001a\u00020\u00158\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\'\u0010S\u001a\u0004\u0008A\u00102R\u001a\u0010\u001a\u001a\u00020\u00138\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010Q\u001a\u0004\u0008C\u00100R\u001a\u0010\u001b\u001a\u00020\u00138\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010Q\u001a\u0004\u0008W\u00100\u00a8\u0006X"
    }
    d2 = {
        "Laa/h;",
        "",
        "",
        "Id",
        "",
        "Latitude",
        "Longitude",
        "Altitude",
        "",
        "Speed",
        "Bearing",
        "Accuracy",
        "VerticalAccuracy",
        "BearingAccuracy",
        "SpeedAccuracy",
        "ElapsedRealtimeNanos",
        "ElapsedRealtimeUncertaintyNanos",
        "ReceivedAtMillis",
        "LocationTimeMillis",
        "",
        "CaptureSource",
        "",
        "IsFromMockProvider",
        "Extras",
        "TripSessionId",
        "IsPreTrip",
        "CoordType",
        "Address",
        "<init>",
        "(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V",
        "a",
        "()J",
        "l",
        "()D",
        "o",
        "p",
        "q",
        "()F",
        "r",
        "s",
        "t",
        "u",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "()Ljava/lang/String;",
        "h",
        "()Z",
        "i",
        "j",
        "k",
        "m",
        "n",
        "v",
        "(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Laa/h;",
        "toString",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "H",
        "D",
        "K",
        "M",
        "z",
        "F",
        "O",
        "A",
        "x",
        "R",
        "B",
        "P",
        "E",
        "N",
        "L",
        "Ljava/lang/String;",
        "C",
        "Z",
        "I",
        "G",
        "Q",
        "y",
        "AirDroid_Kids_1.8.7.0_intlRelease"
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
.field public static final v:I


# instance fields
.field private final a:J
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation
.end field

.field private final b:D

.field private final c:D

.field private final d:D

.field private final e:F

.field private final f:F

.field private final g:F

.field private final h:F

.field private final i:F

.field private final j:F

.field private final k:J

.field private final l:F

.field private final m:J

.field private final n:J

.field private final o:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Z

.field private final q:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final r:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final s:Z
    .annotation build Landroidx/room/j;
        defaultValue = "0"
    .end annotation
.end field

.field private final t:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        defaultValue = "COORD_TYPE_WGS84"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        defaultValue = ""
    .end annotation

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

.method public constructor <init>(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 4
    .param p22    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p25    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p27    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p28    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    move-object/from16 v0, p22

    move-object/from16 v1, p27

    move-object/from16 v2, p28

    const-string v3, "CaptureSource"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "CoordType"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "Address"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Laa/h;->a:J

    .line 3
    iput-wide p3, p0, Laa/h;->b:D

    .line 4
    iput-wide p5, p0, Laa/h;->c:D

    .line 5
    iput-wide p7, p0, Laa/h;->d:D

    .line 6
    iput p9, p0, Laa/h;->e:F

    .line 7
    iput p10, p0, Laa/h;->f:F

    .line 8
    iput p11, p0, Laa/h;->g:F

    move/from16 p1, p12

    .line 9
    iput p1, p0, Laa/h;->h:F

    move/from16 p1, p13

    .line 10
    iput p1, p0, Laa/h;->i:F

    move/from16 p1, p14

    .line 11
    iput p1, p0, Laa/h;->j:F

    move-wide/from16 p1, p15

    .line 12
    iput-wide p1, p0, Laa/h;->k:J

    move/from16 p1, p17

    .line 13
    iput p1, p0, Laa/h;->l:F

    move-wide/from16 p1, p18

    .line 14
    iput-wide p1, p0, Laa/h;->m:J

    move-wide/from16 p1, p20

    .line 15
    iput-wide p1, p0, Laa/h;->n:J

    .line 16
    iput-object v0, p0, Laa/h;->o:Ljava/lang/String;

    move/from16 p1, p23

    .line 17
    iput-boolean p1, p0, Laa/h;->p:Z

    move-object/from16 p1, p24

    .line 18
    iput-object p1, p0, Laa/h;->q:Ljava/lang/String;

    move-object/from16 p1, p25

    .line 19
    iput-object p1, p0, Laa/h;->r:Ljava/lang/String;

    move/from16 p1, p26

    .line 20
    iput-boolean p1, p0, Laa/h;->s:Z

    .line 21
    iput-object v1, p0, Laa/h;->t:Ljava/lang/String;

    .line 22
    iput-object v2, p0, Laa/h;->u:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 31

    .prologue
    and-int/lit8 v0, p29, 0x1

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v3, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v3, p1

    :goto_0
    const/high16 v0, 0x20000

    and-int v0, p29, v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move-object/from16 v27, v0

    goto :goto_1

    :cond_1
    move-object/from16 v27, p25

    :goto_1
    const/high16 v0, 0x40000

    and-int v0, p29, v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    move/from16 v28, v0

    goto :goto_2

    :cond_2
    move/from16 v28, p26

    :goto_2
    const/high16 v0, 0x80000

    and-int v0, p29, v0

    if-eqz v0, :cond_3

    .line 23
    const-string v0, "COORD_TYPE_WGS84"

    move-object/from16 v29, v0

    goto :goto_3

    :cond_3
    move-object/from16 v29, p27

    :goto_3
    const/high16 v0, 0x100000

    and-int v0, p29, v0

    if-eqz v0, :cond_4

    .line 24
    const-string v0, ""

    move-object/from16 v30, v0

    :goto_4
    move-object/from16 v2, p0

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move-wide/from16 v9, p7

    move/from16 v11, p9

    move/from16 v12, p10

    move/from16 v13, p11

    move/from16 v14, p12

    move/from16 v15, p13

    move/from16 v16, p14

    move-wide/from16 v17, p15

    move/from16 v19, p17

    move-wide/from16 v20, p18

    move-wide/from16 v22, p20

    move-object/from16 v24, p22

    move/from16 v25, p23

    move-object/from16 v26, p24

    goto :goto_5

    :cond_4
    move-object/from16 v30, p28

    goto :goto_4

    .line 25
    :goto_5
    invoke-direct/range {v2 .. v30}, Laa/h;-><init>(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic w(Laa/h;JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Laa/h;
    .locals 19

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p29

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    .line 1
    iget-wide v2, v0, Laa/h;->a:J

    goto :goto_0

    :cond_0
    move-wide/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    iget-wide v4, v0, Laa/h;->b:D

    goto :goto_1

    :cond_1
    move-wide/from16 v4, p3

    :goto_1
    and-int/lit8 v6, v1, 0x4

    if-eqz v6, :cond_2

    iget-wide v6, v0, Laa/h;->c:D

    goto :goto_2

    :cond_2
    move-wide/from16 v6, p5

    :goto_2
    and-int/lit8 v8, v1, 0x8

    if-eqz v8, :cond_3

    iget-wide v8, v0, Laa/h;->d:D

    goto :goto_3

    :cond_3
    move-wide/from16 v8, p7

    :goto_3
    and-int/lit8 v10, v1, 0x10

    if-eqz v10, :cond_4

    iget v10, v0, Laa/h;->e:F

    goto :goto_4

    :cond_4
    move/from16 v10, p9

    :goto_4
    and-int/lit8 v11, v1, 0x20

    if-eqz v11, :cond_5

    iget v11, v0, Laa/h;->f:F

    goto :goto_5

    :cond_5
    move/from16 v11, p10

    :goto_5
    and-int/lit8 v12, v1, 0x40

    if-eqz v12, :cond_6

    iget v12, v0, Laa/h;->g:F

    goto :goto_6

    :cond_6
    move/from16 v12, p11

    :goto_6
    and-int/lit16 v13, v1, 0x80

    if-eqz v13, :cond_7

    iget v13, v0, Laa/h;->h:F

    goto :goto_7

    :cond_7
    move/from16 v13, p12

    :goto_7
    and-int/lit16 v14, v1, 0x100

    if-eqz v14, :cond_8

    iget v14, v0, Laa/h;->i:F

    goto :goto_8

    :cond_8
    move/from16 v14, p13

    :goto_8
    and-int/lit16 v15, v1, 0x200

    if-eqz v15, :cond_9

    iget v15, v0, Laa/h;->j:F

    goto :goto_9

    :cond_9
    move/from16 v15, p14

    :goto_9
    move-wide/from16 v16, v2

    and-int/lit16 v2, v1, 0x400

    if-eqz v2, :cond_a

    iget-wide v2, v0, Laa/h;->k:J

    goto :goto_a

    :cond_a
    move-wide/from16 v2, p15

    :goto_a
    move-wide/from16 p1, v2

    and-int/lit16 v2, v1, 0x800

    if-eqz v2, :cond_b

    iget v2, v0, Laa/h;->l:F

    goto :goto_b

    :cond_b
    move/from16 v2, p17

    :goto_b
    and-int/lit16 v3, v1, 0x1000

    move/from16 p3, v2

    if-eqz v3, :cond_c

    iget-wide v2, v0, Laa/h;->m:J

    goto :goto_c

    :cond_c
    move-wide/from16 v2, p18

    :goto_c
    move-wide/from16 p4, v2

    and-int/lit16 v2, v1, 0x2000

    if-eqz v2, :cond_d

    iget-wide v2, v0, Laa/h;->n:J

    goto :goto_d

    :cond_d
    move-wide/from16 v2, p20

    :goto_d
    move-wide/from16 p6, v2

    and-int/lit16 v2, v1, 0x4000

    if-eqz v2, :cond_e

    iget-object v2, v0, Laa/h;->o:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 v2, p22

    :goto_e
    const v3, 0x8000

    and-int/2addr v3, v1

    if-eqz v3, :cond_f

    iget-boolean v3, v0, Laa/h;->p:Z

    goto :goto_f

    :cond_f
    move/from16 v3, p23

    :goto_f
    const/high16 v18, 0x10000

    and-int v18, v1, v18

    if-eqz v18, :cond_10

    iget-object v1, v0, Laa/h;->q:Ljava/lang/String;

    goto :goto_10

    :cond_10
    move-object/from16 v1, p24

    :goto_10
    const/high16 v18, 0x20000

    and-int v18, p29, v18

    move-object/from16 p8, v1

    if-eqz v18, :cond_11

    iget-object v1, v0, Laa/h;->r:Ljava/lang/String;

    goto :goto_11

    :cond_11
    move-object/from16 v1, p25

    :goto_11
    const/high16 v18, 0x40000

    and-int v18, p29, v18

    move-object/from16 p9, v1

    if-eqz v18, :cond_12

    iget-boolean v1, v0, Laa/h;->s:Z

    goto :goto_12

    :cond_12
    move/from16 v1, p26

    :goto_12
    const/high16 v18, 0x80000

    and-int v18, p29, v18

    move/from16 p10, v1

    if-eqz v18, :cond_13

    iget-object v1, v0, Laa/h;->t:Ljava/lang/String;

    goto :goto_13

    :cond_13
    move-object/from16 v1, p27

    :goto_13
    const/high16 v18, 0x100000

    and-int v18, p29, v18

    if-eqz v18, :cond_14

    move-object/from16 p11, v1

    iget-object v1, v0, Laa/h;->u:Ljava/lang/String;

    move-object/from16 p28, p11

    move-object/from16 p29, v1

    :goto_14
    move-wide/from16 p16, p1

    move/from16 p18, p3

    move-wide/from16 p19, p4

    move-wide/from16 p21, p6

    move-object/from16 p25, p8

    move-object/from16 p26, p9

    move/from16 p27, p10

    move-object/from16 p1, v0

    move-object/from16 p23, v2

    move/from16 p24, v3

    move-wide/from16 p4, v4

    move-wide/from16 p6, v6

    move-wide/from16 p8, v8

    move/from16 p10, v10

    move/from16 p11, v11

    move/from16 p12, v12

    move/from16 p13, v13

    move/from16 p14, v14

    move/from16 p15, v15

    move-wide/from16 p2, v16

    goto :goto_15

    :cond_14
    move-object/from16 p29, p28

    move-object/from16 p28, v1

    goto :goto_14

    :goto_15
    invoke-virtual/range {p1 .. p29}, Laa/h;->v(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Laa/h;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final A()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->f:F

    .line 3
    return v0
.end method

.method public final B()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->i:F

    .line 3
    return v0
.end method

.method public final C()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->t:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final E()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->k:J

    .line 3
    return-wide v0
.end method

.method public final F()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->l:F

    .line 3
    return v0
.end method

.method public final G()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->q:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final H()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->a:J

    .line 3
    return-wide v0
.end method

.method public final I()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/h;->p:Z

    .line 3
    return v0
.end method

.method public final J()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/h;->s:Z

    .line 3
    return v0
.end method

.method public final K()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->b:D

    .line 3
    return-wide v0
.end method

.method public final L()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->n:J

    .line 3
    return-wide v0
.end method

.method public final M()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->c:D

    .line 3
    return-wide v0
.end method

.method public final N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->m:J

    .line 3
    return-wide v0
.end method

.method public final O()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->e:F

    .line 3
    return v0
.end method

.method public final P()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->j:F

    .line 3
    return v0
.end method

.method public final Q()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->r:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final R()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->h:F

    .line 3
    return v0
.end method

.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->j:F

    .line 3
    return v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->k:J

    .line 3
    return-wide v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->l:F

    .line 3
    return v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->m:J

    .line 3
    return-wide v0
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
    instance-of v1, p1, Laa/h;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Laa/h;

    .line 13
    iget-wide v3, p0, Laa/h;->a:J

    .line 15
    iget-wide v5, p1, Laa/h;->a:J

    .line 17
    cmp-long v1, v3, v5

    .line 19
    if-eqz v1, :cond_2

    .line 21
    return v2

    .line 22
    :cond_2
    iget-wide v3, p0, Laa/h;->b:D

    .line 24
    iget-wide v5, p1, Laa/h;->b:D

    .line 26
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-wide v3, p0, Laa/h;->c:D

    .line 35
    iget-wide v5, p1, Laa/h;->c:D

    .line 37
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_4

    .line 43
    return v2

    .line 44
    :cond_4
    iget-wide v3, p0, Laa/h;->d:D

    .line 46
    iget-wide v5, p1, Laa/h;->d:D

    .line 48
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_5

    .line 54
    return v2

    .line 55
    :cond_5
    iget v1, p0, Laa/h;->e:F

    .line 57
    iget v3, p1, Laa/h;->e:F

    .line 59
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_6

    .line 65
    return v2

    .line 66
    :cond_6
    iget v1, p0, Laa/h;->f:F

    .line 68
    iget v3, p1, Laa/h;->f:F

    .line 70
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_7

    .line 76
    return v2

    .line 77
    :cond_7
    iget v1, p0, Laa/h;->g:F

    .line 79
    iget v3, p1, Laa/h;->g:F

    .line 81
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_8

    .line 87
    return v2

    .line 88
    :cond_8
    iget v1, p0, Laa/h;->h:F

    .line 90
    iget v3, p1, Laa/h;->h:F

    .line 92
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_9

    .line 98
    return v2

    .line 99
    :cond_9
    iget v1, p0, Laa/h;->i:F

    .line 101
    iget v3, p1, Laa/h;->i:F

    .line 103
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_a

    .line 109
    return v2

    .line 110
    :cond_a
    iget v1, p0, Laa/h;->j:F

    .line 112
    iget v3, p1, Laa/h;->j:F

    .line 114
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_b

    .line 120
    return v2

    .line 121
    :cond_b
    iget-wide v3, p0, Laa/h;->k:J

    .line 123
    iget-wide v5, p1, Laa/h;->k:J

    .line 125
    cmp-long v1, v3, v5

    .line 127
    if-eqz v1, :cond_c

    .line 129
    return v2

    .line 130
    :cond_c
    iget v1, p0, Laa/h;->l:F

    .line 132
    iget v3, p1, Laa/h;->l:F

    .line 134
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_d

    .line 140
    return v2

    .line 141
    :cond_d
    iget-wide v3, p0, Laa/h;->m:J

    .line 143
    iget-wide v5, p1, Laa/h;->m:J

    .line 145
    cmp-long v1, v3, v5

    .line 147
    if-eqz v1, :cond_e

    .line 149
    return v2

    .line 150
    :cond_e
    iget-wide v3, p0, Laa/h;->n:J

    .line 152
    iget-wide v5, p1, Laa/h;->n:J

    .line 154
    cmp-long v1, v3, v5

    .line 156
    if-eqz v1, :cond_f

    .line 158
    return v2

    .line 159
    :cond_f
    iget-object v1, p0, Laa/h;->o:Ljava/lang/String;

    .line 161
    iget-object v3, p1, Laa/h;->o:Ljava/lang/String;

    .line 163
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_10

    .line 169
    return v2

    .line 170
    :cond_10
    iget-boolean v1, p0, Laa/h;->p:Z

    .line 172
    iget-boolean v3, p1, Laa/h;->p:Z

    .line 174
    if-eq v1, v3, :cond_11

    .line 176
    return v2

    .line 177
    :cond_11
    iget-object v1, p0, Laa/h;->q:Ljava/lang/String;

    .line 179
    iget-object v3, p1, Laa/h;->q:Ljava/lang/String;

    .line 181
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    move-result v1

    .line 185
    if-nez v1, :cond_12

    .line 187
    return v2

    .line 188
    :cond_12
    iget-object v1, p0, Laa/h;->r:Ljava/lang/String;

    .line 190
    iget-object v3, p1, Laa/h;->r:Ljava/lang/String;

    .line 192
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    move-result v1

    .line 196
    if-nez v1, :cond_13

    .line 198
    return v2

    .line 199
    :cond_13
    iget-boolean v1, p0, Laa/h;->s:Z

    .line 201
    iget-boolean v3, p1, Laa/h;->s:Z

    .line 203
    if-eq v1, v3, :cond_14

    .line 205
    return v2

    .line 206
    :cond_14
    iget-object v1, p0, Laa/h;->t:Ljava/lang/String;

    .line 208
    iget-object v3, p1, Laa/h;->t:Ljava/lang/String;

    .line 210
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    move-result v1

    .line 214
    if-nez v1, :cond_15

    .line 216
    return v2

    .line 217
    :cond_15
    iget-object v1, p0, Laa/h;->u:Ljava/lang/String;

    .line 219
    iget-object p1, p1, Laa/h;->u:Ljava/lang/String;

    .line 221
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    move-result p1

    .line 225
    if-nez p1, :cond_16

    .line 227
    return v2

    .line 228
    :cond_16
    return v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->n:J

    .line 3
    return-wide v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/h;->p:Z

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Laa/h;->b:D

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Laa/h;->c:D

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Laa/h;->d:D

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 27
    move-result v0

    .line 28
    iget v2, p0, Laa/h;->e:F

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 33
    move-result v0

    .line 34
    iget v2, p0, Laa/h;->f:F

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 39
    move-result v0

    .line 40
    iget v2, p0, Laa/h;->g:F

    .line 42
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 45
    move-result v0

    .line 46
    iget v2, p0, Laa/h;->h:F

    .line 48
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 51
    move-result v0

    .line 52
    iget v2, p0, Laa/h;->i:F

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 57
    move-result v0

    .line 58
    iget v2, p0, Laa/h;->j:F

    .line 60
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Laa/h;->k:J

    .line 66
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 69
    move-result v0

    .line 70
    iget v2, p0, Laa/h;->l:F

    .line 72
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 75
    move-result v0

    .line 76
    iget-wide v2, p0, Laa/h;->m:J

    .line 78
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 81
    move-result v0

    .line 82
    iget-wide v2, p0, Laa/h;->n:J

    .line 84
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 87
    move-result v0

    .line 88
    iget-object v2, p0, Laa/h;->o:Ljava/lang/String;

    .line 90
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 93
    move-result v0

    .line 94
    iget-boolean v2, p0, Laa/h;->p:Z

    .line 96
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 99
    move-result v0

    .line 100
    iget-object v2, p0, Laa/h;->q:Ljava/lang/String;

    .line 102
    const/4 v3, 0x0

    .line 103
    if-nez v2, :cond_0

    .line 105
    move v2, v3

    .line 106
    goto :goto_0

    .line 107
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 110
    move-result v2

    .line 111
    :goto_0
    add-int/2addr v0, v2

    .line 112
    mul-int/2addr v0, v1

    .line 113
    iget-object v2, p0, Laa/h;->r:Ljava/lang/String;

    .line 115
    if-nez v2, :cond_1

    .line 117
    goto :goto_1

    .line 118
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 121
    move-result v3

    .line 122
    :goto_1
    add-int/2addr v0, v3

    .line 123
    mul-int/2addr v0, v1

    .line 124
    iget-boolean v2, p0, Laa/h;->s:Z

    .line 126
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 129
    move-result v0

    .line 130
    iget-object v2, p0, Laa/h;->t:Ljava/lang/String;

    .line 132
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 135
    move-result v0

    .line 136
    iget-object v1, p0, Laa/h;->u:Ljava/lang/String;

    .line 138
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 141
    move-result v1

    .line 142
    add-int/2addr v1, v0

    .line 143
    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->q:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->r:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/h;->s:Z

    .line 3
    return v0
.end method

.method public final l()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->b:D

    .line 3
    return-wide v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->t:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final o()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->c:D

    .line 3
    return-wide v0
.end method

.method public final p()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->d:D

    .line 3
    return-wide v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->e:F

    .line 3
    return v0
.end method

.method public final r()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->f:F

    .line 3
    return v0
.end method

.method public final s()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->g:F

    .line 3
    return v0
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->h:F

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 30
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Laa/h;->a:J

    .line 5
    iget-wide v3, v0, Laa/h;->b:D

    .line 7
    iget-wide v5, v0, Laa/h;->c:D

    .line 9
    iget-wide v7, v0, Laa/h;->d:D

    .line 11
    iget v9, v0, Laa/h;->e:F

    .line 13
    iget v10, v0, Laa/h;->f:F

    .line 15
    iget v11, v0, Laa/h;->g:F

    .line 17
    iget v12, v0, Laa/h;->h:F

    .line 19
    iget v13, v0, Laa/h;->i:F

    .line 21
    iget v14, v0, Laa/h;->j:F

    .line 23
    move/from16 v16, v14

    .line 25
    iget-wide v14, v0, Laa/h;->k:J

    .line 27
    move-wide/from16 v17, v14

    .line 29
    iget v14, v0, Laa/h;->l:F

    .line 31
    move/from16 v19, v14

    .line 33
    iget-wide v14, v0, Laa/h;->m:J

    .line 35
    move-wide/from16 v20, v14

    .line 37
    iget-wide v14, v0, Laa/h;->n:J

    .line 39
    move-wide/from16 v22, v14

    .line 41
    iget-object v14, v0, Laa/h;->o:Ljava/lang/String;

    .line 43
    iget-boolean v15, v0, Laa/h;->p:Z

    .line 45
    move/from16 v24, v15

    .line 47
    iget-object v15, v0, Laa/h;->q:Ljava/lang/String;

    .line 49
    move-object/from16 v25, v15

    .line 51
    iget-object v15, v0, Laa/h;->r:Ljava/lang/String;

    .line 53
    move-object/from16 v26, v15

    .line 55
    iget-boolean v15, v0, Laa/h;->s:Z

    .line 57
    move/from16 v27, v15

    .line 59
    iget-object v15, v0, Laa/h;->t:Ljava/lang/String;

    .line 61
    move-object/from16 v28, v15

    .line 63
    iget-object v15, v0, Laa/h;->u:Ljava/lang/String;

    .line 65
    const-string v0, "KidCapturedLocationEntity(Id="

    .line 67
    move-object/from16 v29, v15

    .line 69
    const-string v15, ", Latitude="

    .line 71
    invoke-static {v0, v1, v2, v15}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 78
    const-string v1, ", Longitude="

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 86
    const-string v1, ", Altitude="

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 94
    const-string v1, ", Speed="

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 102
    const-string v1, ", Bearing="

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 110
    const-string v1, ", Accuracy="

    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 118
    const-string v1, ", VerticalAccuracy="

    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 126
    const-string v1, ", BearingAccuracy="

    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 134
    const-string v1, ", SpeedAccuracy="

    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    move/from16 v1, v16

    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 144
    const-string v1, ", ElapsedRealtimeNanos="

    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    move-wide/from16 v1, v17

    .line 151
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 154
    const-string v1, ", ElapsedRealtimeUncertaintyNanos="

    .line 156
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    move/from16 v1, v19

    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 164
    const-string v1, ", ReceivedAtMillis="

    .line 166
    const-string v2, ", LocationTimeMillis="

    .line 168
    move-wide/from16 v3, v20

    .line 170
    invoke-static {v0, v1, v3, v4, v2}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 173
    const-string v1, ", CaptureSource="

    .line 175
    move-wide/from16 v2, v22

    .line 177
    invoke-static {v0, v2, v3, v1, v14}, Landroidx/constraintlayout/core/parser/d;->a(Ljava/lang/StringBuilder;JLjava/lang/String;Ljava/lang/String;)V

    .line 180
    const-string v1, ", IsFromMockProvider="

    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    move/from16 v1, v24

    .line 187
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 190
    const-string v1, ", Extras="

    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    move-object/from16 v1, v25

    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    const-string v1, ", TripSessionId="

    .line 202
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    move-object/from16 v1, v26

    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    const-string v1, ", IsPreTrip="

    .line 212
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    move/from16 v1, v27

    .line 217
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 220
    const-string v1, ", CoordType="

    .line 222
    const-string v2, ", Address="

    .line 224
    move-object/from16 v3, v28

    .line 226
    move-object/from16 v4, v29

    .line 228
    invoke-static {v0, v1, v3, v2, v4}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    const-string v1, ")"

    .line 233
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    move-result-object v0

    .line 240
    return-object v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->i:F

    .line 3
    return v0
.end method

.method public final v(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Laa/h;
    .locals 30
    .param p22    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p25    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p27    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p28    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CaptureSource"

    .line 3
    move-object/from16 v1, p22

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "CoordType"

    .line 10
    move-object/from16 v2, p27

    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "Address"

    .line 17
    move-object/from16 v3, p28

    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance v1, Laa/h;

    .line 24
    move-wide/from16 v4, p3

    .line 26
    move-wide/from16 v6, p5

    .line 28
    move-wide/from16 v8, p7

    .line 30
    move/from16 v10, p9

    .line 32
    move/from16 v11, p10

    .line 34
    move/from16 v12, p11

    .line 36
    move/from16 v13, p12

    .line 38
    move/from16 v14, p13

    .line 40
    move/from16 v15, p14

    .line 42
    move-wide/from16 v16, p15

    .line 44
    move/from16 v18, p17

    .line 46
    move-wide/from16 v19, p18

    .line 48
    move-wide/from16 v21, p20

    .line 50
    move-object/from16 v23, p22

    .line 52
    move/from16 v24, p23

    .line 54
    move-object/from16 v25, p24

    .line 56
    move-object/from16 v26, p25

    .line 58
    move/from16 v27, p26

    .line 60
    move-object/from16 v28, v2

    .line 62
    move-object/from16 v29, v3

    .line 64
    move-wide/from16 v2, p1

    .line 66
    invoke-direct/range {v1 .. v29}, Laa/h;-><init>(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 69
    return-object v1
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/h;->g:F

    .line 3
    return v0
.end method

.method public final y()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/h;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final z()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/h;->d:D

    .line 3
    return-wide v0
.end method
