.class public Lorg/webrtc/CameraEnumerationAndroid;
.super Ljava/lang/Object;
.source "CameraEnumerationAndroid.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat;,
        Lorg/webrtc/CameraEnumerationAndroid$ClosestComparator;
    }
.end annotation


# static fields
.field static final COMMON_RESOLUTIONS:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lorg/webrtc/Size;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .prologue
    const-string v0, "CameraEnumerationAndroid"

    sput-object v0, Lorg/webrtc/CameraEnumerationAndroid;->TAG:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    new-instance v1, Lorg/webrtc/Size;

    .line 5
    const/16 v2, 0x78

    .line 7
    const/16 v3, 0xa0

    .line 9
    invoke-direct {v1, v3, v2}, Lorg/webrtc/Size;-><init>(II)V

    .line 12
    new-instance v2, Lorg/webrtc/Size;

    .line 14
    const/16 v4, 0xf0

    .line 16
    invoke-direct {v2, v4, v3}, Lorg/webrtc/Size;-><init>(II)V

    .line 19
    new-instance v3, Lorg/webrtc/Size;

    .line 21
    const/16 v5, 0x140

    .line 23
    invoke-direct {v3, v5, v4}, Lorg/webrtc/Size;-><init>(II)V

    .line 26
    new-instance v6, Lorg/webrtc/Size;

    .line 28
    const/16 v7, 0x190

    .line 30
    invoke-direct {v6, v7, v4}, Lorg/webrtc/Size;-><init>(II)V

    .line 33
    new-instance v4, Lorg/webrtc/Size;

    .line 35
    const/16 v7, 0x1e0

    .line 37
    invoke-direct {v4, v7, v5}, Lorg/webrtc/Size;-><init>(II)V

    .line 40
    move-object v5, v4

    .line 41
    move-object v4, v6

    .line 42
    new-instance v6, Lorg/webrtc/Size;

    .line 44
    const/16 v8, 0x168

    .line 46
    const/16 v9, 0x280

    .line 48
    invoke-direct {v6, v9, v8}, Lorg/webrtc/Size;-><init>(II)V

    .line 51
    new-instance v8, Lorg/webrtc/Size;

    .line 53
    invoke-direct {v8, v9, v7}, Lorg/webrtc/Size;-><init>(II)V

    .line 56
    move-object v10, v8

    .line 57
    new-instance v8, Lorg/webrtc/Size;

    .line 59
    const/16 v11, 0x300

    .line 61
    invoke-direct {v8, v11, v7}, Lorg/webrtc/Size;-><init>(II)V

    .line 64
    new-instance v11, Lorg/webrtc/Size;

    .line 66
    const/16 v12, 0x356

    .line 68
    invoke-direct {v11, v12, v7}, Lorg/webrtc/Size;-><init>(II)V

    .line 71
    move-object v7, v10

    .line 72
    new-instance v10, Lorg/webrtc/Size;

    .line 74
    const/16 v12, 0x320

    .line 76
    const/16 v13, 0x258

    .line 78
    invoke-direct {v10, v12, v13}, Lorg/webrtc/Size;-><init>(II)V

    .line 81
    move-object v12, v11

    .line 82
    new-instance v11, Lorg/webrtc/Size;

    .line 84
    const/16 v14, 0x21c

    .line 86
    const/16 v15, 0x3c0

    .line 88
    invoke-direct {v11, v15, v14}, Lorg/webrtc/Size;-><init>(II)V

    .line 91
    move-object v14, v12

    .line 92
    new-instance v12, Lorg/webrtc/Size;

    .line 94
    invoke-direct {v12, v15, v9}, Lorg/webrtc/Size;-><init>(II)V

    .line 97
    new-instance v9, Lorg/webrtc/Size;

    .line 99
    const/16 v15, 0x240

    .line 101
    const/16 v13, 0x400

    .line 103
    invoke-direct {v9, v13, v15}, Lorg/webrtc/Size;-><init>(II)V

    .line 106
    move-object v15, v9

    .line 107
    move-object v9, v14

    .line 108
    new-instance v14, Lorg/webrtc/Size;

    .line 110
    move-object/from16 v17, v1

    .line 112
    const/16 v1, 0x258

    .line 114
    invoke-direct {v14, v13, v1}, Lorg/webrtc/Size;-><init>(II)V

    .line 117
    move-object v1, v15

    .line 118
    new-instance v15, Lorg/webrtc/Size;

    .line 120
    const/16 v13, 0x2d0

    .line 122
    move-object/from16 v18, v1

    .line 124
    const/16 v1, 0x500

    .line 126
    invoke-direct {v15, v1, v13}, Lorg/webrtc/Size;-><init>(II)V

    .line 129
    new-instance v13, Lorg/webrtc/Size;

    .line 131
    move-object/from16 v19, v2

    .line 133
    const/16 v2, 0x400

    .line 135
    invoke-direct {v13, v1, v2}, Lorg/webrtc/Size;-><init>(II)V

    .line 138
    new-instance v1, Lorg/webrtc/Size;

    .line 140
    const/16 v2, 0x438

    .line 142
    move-object/from16 v16, v3

    .line 144
    const/16 v3, 0x780

    .line 146
    invoke-direct {v1, v3, v2}, Lorg/webrtc/Size;-><init>(II)V

    .line 149
    new-instance v2, Lorg/webrtc/Size;

    .line 151
    move-object/from16 v20, v1

    .line 153
    const/16 v1, 0x5a0

    .line 155
    invoke-direct {v2, v3, v1}, Lorg/webrtc/Size;-><init>(II)V

    .line 158
    new-instance v3, Lorg/webrtc/Size;

    .line 160
    move-object/from16 v21, v2

    .line 162
    const/16 v2, 0xa00

    .line 164
    invoke-direct {v3, v2, v1}, Lorg/webrtc/Size;-><init>(II)V

    .line 167
    new-instance v1, Lorg/webrtc/Size;

    .line 169
    const/16 v2, 0xf00

    .line 171
    move-object/from16 v22, v3

    .line 173
    const/16 v3, 0x870

    .line 175
    invoke-direct {v1, v2, v3}, Lorg/webrtc/Size;-><init>(II)V

    .line 178
    move-object/from16 v2, v20

    .line 180
    move-object/from16 v20, v1

    .line 182
    move-object/from16 v1, v17

    .line 184
    move-object/from16 v17, v2

    .line 186
    move-object/from16 v3, v16

    .line 188
    move-object/from16 v2, v19

    .line 190
    move-object/from16 v19, v22

    .line 192
    move-object/from16 v16, v13

    .line 194
    move-object/from16 v13, v18

    .line 196
    move-object/from16 v18, v21

    .line 198
    filled-new-array/range {v1 .. v20}, [Lorg/webrtc/Size;

    .line 201
    move-result-object v1

    .line 202
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 205
    move-result-object v1

    .line 206
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 209
    sput-object v0, Lorg/webrtc/CameraEnumerationAndroid;->COMMON_RESOLUTIONS:Ljava/util/ArrayList;

    .line 211
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static getClosestSupportedFramerateRange(Ljava/util/List;I)Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat$FramerateRange;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat$FramerateRange;",
            ">;I)",
            "Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat$FramerateRange;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lorg/webrtc/CameraEnumerationAndroid$1;

    .line 3
    invoke-direct {v0, p1}, Lorg/webrtc/CameraEnumerationAndroid$1;-><init>(I)V

    .line 6
    invoke-static {p0, v0}, Ljava/util/Collections;->min(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat$FramerateRange;

    .line 12
    return-object p0
.end method

.method public static getClosestSupportedSize(Ljava/util/List;II)Lorg/webrtc/Size;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/webrtc/Size;",
            ">;II)",
            "Lorg/webrtc/Size;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lorg/webrtc/CameraEnumerationAndroid$2;

    .line 3
    invoke-direct {v0, p1, p2}, Lorg/webrtc/CameraEnumerationAndroid$2;-><init>(II)V

    .line 6
    invoke-static {p0, v0}, Ljava/util/Collections;->min(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lorg/webrtc/Size;

    .line 12
    return-object p0
.end method

.method static reportCameraResolution(Lorg/webrtc/Histogram;Lorg/webrtc/Size;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/webrtc/CameraEnumerationAndroid;->COMMON_RESOLUTIONS:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    invoke-virtual {p0, p1}, Lorg/webrtc/Histogram;->addSample(I)V

    .line 12
    return-void
.end method
