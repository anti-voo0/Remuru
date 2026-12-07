.class public final enum Ln8/a;
.super Ljava/lang/Enum;
.source "VideoCodecs.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ln8/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Ln8/a;",
        "",
        "",
        "codecName",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "b",
        "()Ljava/lang/String;",
        "VIDEO_CODEC_VP8",
        "VIDEO_CODEC_VP9",
        "VIDEO_CODEC_H264",
        "VIDEO_CODEC_H264_BASELINE",
        "VIDEO_CODEC_H264_HIGH",
        "VIDEO_CODEC_AV1",
        "libjingle_peerconnection_release"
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
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Ln8/a;

.field public static final enum VIDEO_CODEC_AV1:Ln8/a;

.field public static final enum VIDEO_CODEC_H264:Ln8/a;

.field public static final enum VIDEO_CODEC_H264_BASELINE:Ln8/a;

.field public static final enum VIDEO_CODEC_H264_HIGH:Ln8/a;

.field public static final enum VIDEO_CODEC_VP8:Ln8/a;

.field public static final enum VIDEO_CODEC_VP9:Ln8/a;


# instance fields
.field private final codecName:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ln8/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "VP8"

    .line 6
    const-string v3, "VIDEO_CODEC_VP8"

    .line 8
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 11
    sput-object v0, Ln8/a;->VIDEO_CODEC_VP8:Ln8/a;

    .line 13
    new-instance v0, Ln8/a;

    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "VP9"

    .line 18
    const-string v3, "VIDEO_CODEC_VP9"

    .line 20
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 23
    sput-object v0, Ln8/a;->VIDEO_CODEC_VP9:Ln8/a;

    .line 25
    new-instance v0, Ln8/a;

    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "H264"

    .line 30
    const-string v3, "VIDEO_CODEC_H264"

    .line 32
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 35
    sput-object v0, Ln8/a;->VIDEO_CODEC_H264:Ln8/a;

    .line 37
    new-instance v0, Ln8/a;

    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "H264 Baseline"

    .line 42
    const-string v3, "VIDEO_CODEC_H264_BASELINE"

    .line 44
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    sput-object v0, Ln8/a;->VIDEO_CODEC_H264_BASELINE:Ln8/a;

    .line 49
    new-instance v0, Ln8/a;

    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "H264 High"

    .line 54
    const-string v3, "VIDEO_CODEC_H264_HIGH"

    .line 56
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 59
    sput-object v0, Ln8/a;->VIDEO_CODEC_H264_HIGH:Ln8/a;

    .line 61
    new-instance v0, Ln8/a;

    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "AV1"

    .line 66
    const-string v3, "VIDEO_CODEC_AV1"

    .line 68
    invoke-direct {v0, v3, v1, v2}, Ln8/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 71
    sput-object v0, Ln8/a;->VIDEO_CODEC_AV1:Ln8/a;

    .line 73
    invoke-static {}, Ln8/a;->a()[Ln8/a;

    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Ln8/a;->$VALUES:[Ln8/a;

    .line 79
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Ln8/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 85
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Ln8/a;->codecName:Ljava/lang/String;

    .line 6
    return-void
.end method

.method private static final synthetic a()[Ln8/a;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Ln8/a;->VIDEO_CODEC_VP8:Ln8/a;

    .line 3
    sget-object v1, Ln8/a;->VIDEO_CODEC_VP9:Ln8/a;

    .line 5
    sget-object v2, Ln8/a;->VIDEO_CODEC_H264:Ln8/a;

    .line 7
    sget-object v3, Ln8/a;->VIDEO_CODEC_H264_BASELINE:Ln8/a;

    .line 9
    sget-object v4, Ln8/a;->VIDEO_CODEC_H264_HIGH:Ln8/a;

    .line 11
    sget-object v5, Ln8/a;->VIDEO_CODEC_AV1:Ln8/a;

    .line 13
    filled-new-array/range {v0 .. v5}, [Ln8/a;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static c()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Ln8/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ln8/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ln8/a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Ln8/a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ln8/a;

    .line 9
    return-object p0
.end method

.method public static values()[Ln8/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ln8/a;->$VALUES:[Ln8/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ln8/a;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ln8/a;->codecName:Ljava/lang/String;

    .line 3
    return-object v0
.end method
